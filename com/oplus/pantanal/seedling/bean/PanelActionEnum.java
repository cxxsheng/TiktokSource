package com.oplus.pantanal.seedling.bean;

import kotlin.jvm.JvmStatic;

/* loaded from: classes43.dex */
public enum PanelActionEnum {
    Unknown(-100, "无效的面板事件"),
    PANEL_SLIDE(100, "流体云面板内滑动事件"),
    OUTSIDE_CLICK(101, "流体云面板外点击空白区域事件");

    public static final a Companion = new a();
    public final int action;
    public final String desc;

    public static final class a {
        @JvmStatic
        public static PanelActionEnum LIZ(int i) {
            PanelActionEnum panelActionEnum = PanelActionEnum.PANEL_SLIDE;
            if (i == panelActionEnum.getAction()) {
                return panelActionEnum;
            }
            PanelActionEnum panelActionEnum2 = PanelActionEnum.OUTSIDE_CLICK;
            return i != panelActionEnum2.getAction() ? PanelActionEnum.Unknown : panelActionEnum2;
        }
    }

    PanelActionEnum(int i, String str) {
        this.action = i;
        this.desc = str;
    }

    @JvmStatic
    public static final PanelActionEnum create(int i) {
        Companion.getClass();
        return a.LIZ(i);
    }

    public final int getAction() {
        return this.action;
    }

    public final String getDesc() {
        return this.desc;
    }
}
