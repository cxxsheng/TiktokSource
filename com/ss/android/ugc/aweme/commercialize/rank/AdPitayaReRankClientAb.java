package com.ss.android.ugc.aweme.commercialize.rank;

import android.os.Parcelable;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("feed_ad_pitaya_re_rank_client")
/* loaded from: classes36.dex */
public final class AdPitayaReRankClientAb {
    public static final AdPitayaReRankClientAb LIZ = new AdPitayaReRankClientAb();

    @Group(english = "Disable Pitaya Ad Rank Strategy", isDefault = true, value = "关闭")
    public static final AdPitayaReRankClientAbModel LIZIZ;
    public static final Lazy LIZJ;

    @JvmStatic
    public static final AdPitayaReRankClientAbModel LIZ() {
        LIZ.getClass();
        return (AdPitayaReRankClientAbModel) LIZJ.getValue();
    }

    static {
        Parcelable.Creator<AdPitayaReRankClientAbModel> creator = AdPitayaReRankClientAbModel.CREATOR;
        LIZIZ = AdPitayaReRankClientAbModel.H;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(231));
    }
}
