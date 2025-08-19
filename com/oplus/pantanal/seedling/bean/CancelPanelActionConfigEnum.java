package com.oplus.pantanal.seedling.bean;

import kotlin.jvm.JvmStatic;

/* loaded from: classes43.dex */
public enum CancelPanelActionConfigEnum {
    Unknown(-1, "无效的面板事件目的配置"),
    Retract(1, "收起面板为胶囊"),
    Disappear(2, "让面板消失"),
    NoAction(3, "不做任何响应");

    public static final a Companion = new a();
    public final int action;
    public final String desc;

    public static final class a {
        @JvmStatic
        public static CancelPanelActionConfigEnum LIZ(int i) {
            CancelPanelActionConfigEnum cancelPanelActionConfigEnum = CancelPanelActionConfigEnum.Retract;
            if (i == cancelPanelActionConfigEnum.getAction()) {
                return cancelPanelActionConfigEnum;
            }
            CancelPanelActionConfigEnum cancelPanelActionConfigEnum2 = CancelPanelActionConfigEnum.Disappear;
            if (i == cancelPanelActionConfigEnum2.getAction()) {
                return cancelPanelActionConfigEnum2;
            }
            CancelPanelActionConfigEnum cancelPanelActionConfigEnum3 = CancelPanelActionConfigEnum.NoAction;
            return i != cancelPanelActionConfigEnum3.getAction() ? CancelPanelActionConfigEnum.Unknown : cancelPanelActionConfigEnum3;
        }
    }

    CancelPanelActionConfigEnum(int i, String str) {
        this.action = i;
        this.desc = str;
    }

    @JvmStatic
    public static final CancelPanelActionConfigEnum create(int i) {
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
