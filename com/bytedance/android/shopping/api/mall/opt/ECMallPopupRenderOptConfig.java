package com.bytedance.android.shopping.api.mall.opt;

import X.C583670Mo6;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class ECMallPopupRenderOptConfig implements Serializable {
    public static final C583670Mo6 Companion = new C583670Mo6();
    public static final Lazy<ECMallPopupRenderOptConfig> config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(207));

    @SerializedName("enabled_pages")
    public List<String> enabledPages;

    @SerializedName("page_card_strategy")
    public int pageCardStrategy;

    @SerializedName("strategy")
    public int strategy;

    public final List<String> getEnabledPages() {
        return this.enabledPages;
    }

    public final int getPageCardStrategy() {
        return this.pageCardStrategy;
    }

    public final int getStrategy() {
        return this.strategy;
    }

    public final void setEnabledPages(List<String> list) {
        this.enabledPages = list;
    }

    public final void setPageCardStrategy(int i) {
        this.pageCardStrategy = i;
    }

    public final void setStrategy(int i) {
        this.strategy = i;
    }
}
