package com.leapauto.app

object AppReleaseInfo {
    val currentVersion: String
        get() = BuildConfig.VERSION_NAME

    // Update this text together with apkVersionName before each delivery package.
    const val currentReleaseNotes = "1. 行驶记录按每日日期二级归类折叠，默认收纳历史日期并自动展开当天行程\n2. 修复行驶记录中途驻车后时间误记、出发时刻失真的对账问题\n3. 家充单价与充电记录慢充默认单价双向同步，明确家充/快充单价区分\n4. 空调与定时空调界面 UI 全面重构，新增机械触感震动反馈\n5. 充电记录增加月度与年度充电金额展示\n6. 桌面小组件优化交互状态色彩、控车转圈动效、车内温度与充电功率展示\n7. 新增充电记录与行驶记录，可查看历史充电明细与油电行程\n8. 驻车实景弹窗展示车辆位置中文地址与小地图，支持一键复制、失败重试\n9. 无实景照片时自动隐藏照片区域，适配无环视相机的车型"
}
