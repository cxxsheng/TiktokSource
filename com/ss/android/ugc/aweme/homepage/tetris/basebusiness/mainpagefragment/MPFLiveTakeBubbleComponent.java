package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.AbstractC21633419ej;
import X.C039G;
import X.C0O4K;
import X.C1259950imc;
import X.C19343610fH;
import X.C21626919dg;
import X.C997103oM;
import X.InterfaceC2209291BSa;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.notice.api.LiveInnerPushManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;

/* loaded from: classes42.dex */
public final class MPFLiveTakeBubbleComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 294));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 811));

    static {
        ArrayList arrayList = new ArrayList(1);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFLiveTakeBubbleComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Intent intent;
        Aweme aweme;
        boolean z2;
        FragmentActivity activity;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (((AbstractC21633419ej) this.a.getValue()).Yk1() instanceof InterfaceC2209291BSa)) {
            if (!ComplianceServiceProvider.teenModeService().isInTeenagerModeNewVersion() && !C19343610fH.LIZIZ.LIZ().LJIIIZ()) {
                ((MainTabPreferences) HomeSpManager.getSP(AppContextManager.INSTANCE.getApplicationContext(), MainTabPreferences.class)).shouldCloseLiveSquareGuide(true);
            }
            String strLJII = SplashAdServices.getSplashAdService().getPreloadManager().LJII();
            Fragment fragment = getFragment();
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                intent = activity.getIntent();
            } else {
                intent = null;
            }
            if ((intent != null && TextUtils.equals(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.LAUNCHER") && !TextUtils.isEmpty(strLJII)) || ((aweme = ((C21626919dg) this.b.getValue()).i) != null && AwemeRawAdExtensions.LIZIZ(aweme) != null)) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LIZLLL("method_init_live_take_guide", false);
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            Fragment fragment2 = getFragment();
            if (fragment2 != null) {
                fragment2.getView();
            }
            getFragment();
            iLiveOuterServiceLLLLLLIL.LJLILLLLZI();
            c1259950imc.LJI("method_init_live_take_guide", false);
            if (z2) {
                LiveInnerPushManager.LIZ.getClass();
                LiveInnerPushManager.LIZ().setCanShowLiveInnerPush(false);
                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInnerPushService().LJJIIJZLJL(true);
            }
        }
    }
}
