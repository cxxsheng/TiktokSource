package com.ss.android.ugc.aweme.rank.impl.feature;

import X.C13EB;
import X.C13EC;
import X.InterfaceC19932112s0;
import Y.ACallableS24S1100000_40;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.commercialize.ab.AdQuickSlideExpII;
import com.ss.android.ugc.aweme.feed.experiment.DolphinFeatureSetting;
import com.ss.android.ugc.aweme.rank.impl.common.PitayaTaskDepend;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class AdFeatureDelegate {
    public static final AdFeatureDelegate LIZ = new AdFeatureDelegate();
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"ml_first_industry_v3", "ml_second_industry_v3", "ml_third_industry_v3", "cid", "ad_id"});
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(806));
    public static InterfaceC19932112s0 LIZLLL;

    public final void LIZ() {
        DolphinFeatureProducer.INSTANCE.registerDolphinFeatureProducer();
        if (AdQuickSlideExpII.LIZ()) {
            C13EC.LIZIZ.registerSeqFeatureMessageHandler(PitayaTaskDepend.LIZ, String.valueOf(AppContextManager.INSTANCE.getAppId()), "douyin_ad_video_playtime_predict");
        }
        if (((C13EB) DolphinFeatureSetting.LIZIZ.getValue()).LIZIZ()) {
            C13EC.LIZIZ.registerSeqFeatureMessageHandler(PitayaTaskDepend.LIZ, String.valueOf(AppContextManager.INSTANCE.getAppId()), "douyin_commerce_feature_center");
        }
    }

    public final void LIZIZ(String str, List list) {
        Task.callInBackground(new ACallableS24S1100000_40(list, str, 1));
    }
}
