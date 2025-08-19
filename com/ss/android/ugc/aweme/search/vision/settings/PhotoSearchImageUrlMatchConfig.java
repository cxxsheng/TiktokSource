package com.ss.android.ugc.aweme.search.vision.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes20.dex */
public final class PhotoSearchImageUrlMatchConfig {

    @SerializedName("patterns")
    public List<String> regex = CollectionsKt__CollectionsKt.mutableListOf("^(\\/(img|obj))?\\/(lab-vc-front|tos-cn-i-lgni0yg6nh|tos-cn-i-5mmsx3fupr|ecom-shop-material|arthur|tos-cn-i-hf2m9xxmck|tos-cn-i-4hbkft44bm|(web\\.business\\.image)|tos-cn-i-dy|cmp-ecom-alliance|temai|lab-vc-vgraph)?\\/[^\\/?]+$");

    @SerializedName("tips")
    public String tip = "跳转链接不合法，请修正后重试";

    public final List<String> getRegex() {
        return this.regex;
    }

    public final String getTip() {
        return this.tip;
    }

    public final void setRegex(List<String> list) {
        this.regex = list;
    }

    public final void setTip(String str) {
        this.tip = str;
    }
}
