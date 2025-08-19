package com.ss.android.ugc.aweme.feedliveshare.setting;

import X.C959840ayZ;
import X.C965520b7j;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedShareDefaultPlaceHolderSettings {
    public static final C965520b7j Companion = new C965520b7j();
    public static final FeedShareDefaultPlaceHolderSettings DEFAULT = new FeedShareDefaultPlaceHolderSettings(CollectionsKt__CollectionsKt.arrayListOf(new C959840ayZ(0, "当前视频无法查看"), new C959840ayZ(101, "当前直播无法查看")), "当前内容无法查看");

    @SerializedName("default_des")
    public final String defaultDes;

    @SerializedName("infos")
    public List<C959840ayZ> placeHolderInfos;

    public final String getDefaultDes() {
        return this.defaultDes;
    }

    public final List<C959840ayZ> getPlaceHolderInfos() {
        return this.placeHolderInfos;
    }

    @JvmStatic
    public static final synchronized FeedShareDefaultPlaceHolderSettings get() {
        return Companion.LIZ();
    }

    public FeedShareDefaultPlaceHolderSettings() {
        this(CollectionsKt__CollectionsKt.arrayListOf(new C959840ayZ(0, "当前视频无法查看"), new C959840ayZ(101, "当前直播无法查看")), "当前内容无法查看");
    }

    public final void setPlaceHolderInfos(List<C959840ayZ> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.placeHolderInfos = list;
    }

    public FeedShareDefaultPlaceHolderSettings(List<C959840ayZ> placeHolderInfos, String defaultDes) {
        Intrinsics.checkNotNullParameter(placeHolderInfos, "placeHolderInfos");
        Intrinsics.checkNotNullParameter(defaultDes, "defaultDes");
        this.placeHolderInfos = placeHolderInfos;
        this.defaultDes = defaultDes;
    }
}
