package com.bytedance.android.livesdkapi;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LIVE_GROUP_COMPONENT_DRAG_EXPAND_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_GROUP_COMPONENT_DRAG_EXPAND_ENABLE INSTANCE = new LIVE_GROUP_COMPONENT_DRAG_EXPAND_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_GROUP_COMPONENT_DRAG_EXPAND_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_group_live_drag_rect_expand", "团播组件拓展到第三行展示", bool, bool);
    }
}
