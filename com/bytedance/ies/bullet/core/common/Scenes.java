package com.bytedance.ies.bullet.core.common;

import kotlin.Deprecated;

@Deprecated(message = "use Components instead")
/* loaded from: classes26.dex */
public enum Scenes {
    AbsActivity("page"),
    PopupFragment("popup"),
    ContainerFragment("fragment"),
    Container("card"),
    Card("card"),
    LitePage("lite_page"),
    AnnieXPage("annie_x_page");

    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    Scenes(String str) {
        this.tag = str;
    }
}
