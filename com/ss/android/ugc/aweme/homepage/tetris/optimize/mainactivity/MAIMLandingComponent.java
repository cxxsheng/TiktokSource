package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C1269780j2T;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.im.sdk.landing.IMLandingService;
import com.ss.android.ugc.aweme.im.service.IIMLandingService;
import com.ss.android.ugc.aweme.main.landing.boot.BootLandingServiceImpl;
import com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MAIMLandingComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAIMLandingComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        IIMLandingService iIMLandingServiceLJ;
        String stringExtra;
        Intent intent;
        Intent intent2;
        String stringExtra2;
        Uri data;
        String string;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (bundle != null) {
                bundle.getBoolean("savedInstanceState_exist", false);
            }
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMLandingService.class, false);
            if (serviceFromMap != null) {
                iIMLandingServiceLJ = (IIMLandingService) serviceFromMap;
            } else {
                iIMLandingServiceLJ = IMLandingService.LJ();
            }
            Intrinsics.checkNotNullExpressionValue(iIMLandingServiceLJ, "getService(...)");
            iIMLandingServiceLJ.LIZLLL(activity);
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNullParameter(activity2, "activity");
            Object obj = C1269780j2T.LIZ;
            synchronized (obj) {
                C1269780j2T.LIZIZ = true;
                C1269780j2T.LIZJ = new WeakReference<>(activity2);
                obj.notifyAll();
            }
            DefaultHomePageFlavorService.LJIJJ().LIZLLL();
            if (LiveInitOptNewAB.LJFF()) {
                Intent intent3 = getActivity().getIntent();
                if (intent3 != null) {
                    stringExtra = intent3.getStringExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB");
                } else {
                    stringExtra = null;
                }
                if (!BootLandingServiceImpl.LJIIIZ().LJII() || ((stringExtra != null && !Intrinsics.areEqual(stringExtra, "IFeedListType.RECOMMEND")) || (((intent = getActivity().getIntent()) != null && (data = intent.getData()) != null && (string = data.toString()) != null && string.length() > 0) || ((intent2 = getActivity().getIntent()) != null && (stringExtra2 = intent2.getStringExtra("uri_string")) != null && stringExtra2.length() > 0)))) {
                    LiveScenesInitManager.LIZIZ(2, null);
                }
            }
        }
    }
}
