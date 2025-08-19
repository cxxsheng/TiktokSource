package com.ss.android.ugc.aweme.compliance.business.recommend;

import X.C0FPH;
import X.C18NV;
import X.C18NZ;
import X.C1D5L;
import X.C807920Vfv;
import X.InterfaceC21315518Na;
import Y.AConsumerS131S0100000_44;
import Y.AFunctionS476S0100000_44;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.business.recommend.model.IPrivacySettingApi;
import com.ss.android.ugc.aweme.feed.experiment.FeedPersonalRecommendBeat;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS110S0110000_44;
import kotlin.jvm.internal.ALambdaS48S0010000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RecommendSwitchManager {
    public static final C18NV LIZLLL = new C18NV();
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RecommendSwitchManager$kevaRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.compliance.business.recommend.RecommendSwitchManager$kevaRepo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("personal_recommend_config");
        }
    });
    public final CopyOnWriteArrayList<C18NZ> LIZIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<InterfaceC21315518Na> LIZJ = new CopyOnWriteArrayList<>();

    public static boolean LIZ() {
        String strLIZ;
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            strLIZ = C807920Vfv.LIZ.LIZ("teen_personal_recommend", ProfileManager.VERSION);
            Intrinsics.checkNotNull(strLIZ);
        } else {
            strLIZ = C807920Vfv.LIZ.LIZ("need_personal_recommend", ProfileManager.VERSION);
            Intrinsics.checkNotNull(strLIZ);
        }
        return TextUtils.equals(strLIZ, ProfileManager.VERSION);
    }

    public final void LIZLLL(boolean z) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && !z) {
            C807920Vfv.LIZ.LIZLLL("teen_personal_recommend", "0");
            LIZJ(false);
        } else {
            C807920Vfv.LIZ.LIZLLL("need_personal_recommend", "0");
            LIZIZ(false);
        }
        HomepageCommonService.LJII().LJJJJIZL();
    }

    public final void LIZIZ(boolean z) {
        ArrayList arrayList = new ArrayList(this.LIZIZ);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C18NZ) it.next()).LJJLL(z);
        }
        HomepageCommonService.LJII().LJJIFFI(z);
        C18NV c18nv = LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notify status changed ");
        sb.append(z);
        sb.append(", size = ");
        sb.append(arrayList.size());
        String strRelease = StringBuilderCache.release(sb);
        c18nv.getClass();
        C18NV.LIZIZ(strRelease);
    }

    public final void LIZJ(boolean z) {
        ArrayList arrayList = new ArrayList(this.LIZJ);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC21315518Na) it.next()).LJJLL(z);
        }
        HomepageCommonService.LJII().LJJIFFI(z);
        C18NV c18nv = LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notify teen status changed ");
        sb.append(z);
        sb.append(", size = ");
        sb.append(arrayList.size());
        String strRelease = StringBuilderCache.release(sb);
        c18nv.getClass();
        C18NV.LIZIZ(strRelease);
    }

    public final void LJ(boolean z) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && !z) {
            C807920Vfv.LIZ.LIZLLL("teen_personal_recommend", ProfileManager.VERSION);
            LIZJ(true);
            return;
        }
        if (!LIZ()) {
            FeedPersonalRecommendBeat.LJ.getClass();
            ((C1D5L) FeedPersonalRecommendBeat.LJFF.getValue()).reset();
            ((C1D5L) FeedPersonalRecommendBeat.LJI.getValue()).reset();
        }
        C807920Vfv.LIZ.LIZLLL("need_personal_recommend", ProfileManager.VERSION);
        LIZIZ(true);
    }

    public final Observable LJFF(IBDNetworkTagContextProvider provider, boolean z) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        IPrivacySettingApi.LIZ.getClass();
        Observable observableDoOnNext = C0FPH.LIZ(provider, z, 10).flatMap(new AFunctionS476S0100000_44(new ALambdaS48S0010000_44(z, 1), 1)).doOnNext(new AConsumerS131S0100000_44((Function1) new ALambdaS110S0110000_44(z, this, 7), 29));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
