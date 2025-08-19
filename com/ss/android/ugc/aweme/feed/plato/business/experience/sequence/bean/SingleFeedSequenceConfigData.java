package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean;

import X.C03TP;
import X.C03TT;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.ItemFilterHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SingleFeedSequenceConfigData {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("max_length")
    public final int LIZJ;

    @SerializedName("type")
    public final String LIZLLL;

    @SerializedName("cross_session")
    public int LJ;

    @SerializedName("filter")
    public final Map<String, String[]> LJFF;

    @SerializedName("custom")
    public final String[] LJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String[] LJII;

    @SerializedName("feature_list")
    public final String[] LJIIIIZZ;

    @SerializedName("order")
    public int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleFeedSequenceConfigData)) {
            return false;
        }
        SingleFeedSequenceConfigData singleFeedSequenceConfigData = (SingleFeedSequenceConfigData) obj;
        return this.LIZ == singleFeedSequenceConfigData.LIZ && Intrinsics.areEqual(this.LIZIZ, singleFeedSequenceConfigData.LIZIZ) && this.LIZJ == singleFeedSequenceConfigData.LIZJ && Intrinsics.areEqual(this.LIZLLL, singleFeedSequenceConfigData.LIZLLL) && this.LJ == singleFeedSequenceConfigData.LJ && Intrinsics.areEqual(this.LJFF, singleFeedSequenceConfigData.LJFF) && Intrinsics.areEqual(this.LJI, singleFeedSequenceConfigData.LJI) && Intrinsics.areEqual(this.LJII, singleFeedSequenceConfigData.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, singleFeedSequenceConfigData.LJIIIIZZ) && this.LJIIIZ == singleFeedSequenceConfigData.LJIIIZ;
    }

    public final int hashCode() {
        return (((((((((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + Arrays.hashCode(this.LJI)) * 31) + Arrays.hashCode(this.LJII)) * 31) + Arrays.hashCode(this.LJIIIIZZ)) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleFeedSequenceConfigData(enable=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", maxLength=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", persistent=");
        sb.append(this.LJ);
        sb.append(", filter=");
        sb.append(this.LJFF);
        sb.append(", customFeatures=");
        sb.append(Arrays.toString(this.LJI));
        sb.append(", extraFeatures=");
        sb.append(Arrays.toString(this.LJII));
        sb.append(", featureList=");
        sb.append(Arrays.toString(this.LJIIIIZZ));
        sb.append(", order=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String[]> LIZ() {
        return this.LJFF;
    }

    public SingleFeedSequenceConfigData() {
        this(0, "", 0, "read", 0, MapsKt__MapsKt.emptyMap(), new String[]{"live_preview_time_sum", "live_first_inner_time_sum", "live_inner_time_sum", "live_dislike", "live_user_report", "live_follow", "live_gift_diamond", "live_draw_to_next"}, new String[]{"distance", "poi_act", "v_t", "user_act", "type", "score_infos", "aid", "mid", "biz"}, new String[0], 0);
    }

    public final C03TT LIZIZ() {
        int i;
        if (this.LIZ > 0 && (i = this.LIZJ) > 0 && this.LJIIIIZZ.length != 0) {
            return new C03TT(this.LIZIZ, i, this.LJ, new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.SingleFeedSequenceConfigData$toSequenceConfig$1
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Boolean invoke(C03TP c03tp, String str, Aweme aweme, Map<String, ? extends Object> map) {
                    C03TP sequenceItem = c03tp;
                    String tab = str;
                    Aweme aweme2 = aweme;
                    Intrinsics.checkNotNullParameter(sequenceItem, "sequenceItem");
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    Map<String, Function1<Aweme, Integer>> map2 = ItemFilterHelper.LIZ;
                    return Boolean.valueOf(ItemFilterHelper.LIZ(sequenceItem, tab, aweme2, this.this$0.LIZ(), null));
                }
            }, ArraysKt___ArraysKt.toSet(this.LJI), ArraysKt___ArraysKt.toSet(this.LJII), ArraysKt___ArraysKt.toSet(this.LJIIIIZZ), this.LIZLLL, this.LJFF, this.LJIIIZ, 1024);
        }
        return null;
    }

    public SingleFeedSequenceConfigData(int i, String name, int i2, String type, int i3, Map<String, String[]> filter, String[] customFeatures, String[] extraFeatures, String[] featureList, int i4) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(customFeatures, "customFeatures");
        Intrinsics.checkNotNullParameter(extraFeatures, "extraFeatures");
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = i2;
        this.LIZLLL = type;
        this.LJ = i3;
        this.LJFF = filter;
        this.LJI = customFeatures;
        this.LJII = extraFeatures;
        this.LJIIIIZZ = featureList;
        this.LJIIIZ = i4;
    }
}
