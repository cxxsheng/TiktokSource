package com.ss.android.ugc.aweme.splash;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C1302550jtK;
import X.C1321710kOE;
import X.C21626919dg;
import X.C800630VMc;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.SplashBgInflate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.mob.service.PadMobServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes3.dex */
public final class MainRedirectUtils {
    public static WeakReference<Activity> LIZ;

    public static boolean LIZ(Intent intent) {
        if (intent != null) {
            try {
                intent.setExtrasClassLoader(MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityClass().getClassLoader());
                if (intent.getBooleanExtra("start_from_anydoor", false)) {
                    return false;
                }
                if (intent.getBooleanExtra("key_is_start_main_activity", false)) {
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spl.mai24", "isstmaiacint1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
        return false;
    }

    /* loaded from: classes21.dex */
    public static class MainRedirectComponent extends BaseComponent<ViewModel> {
        public static final /* synthetic */ Collection a;

        static {
            ArrayList arrayList = new ArrayList(2);
            a = arrayList;
            arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
            arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
        }

        @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
        public final Collection<C0O4K<State>> getComponentMessages() {
            return a;
        }

        @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
        public final String key() {
            return "MainRedirectUtils$MainRedirectComponent";
        }

        @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
        public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) throws IllegalAccessException, InstantiationException {
            super.run(i, state, bundle, c039g, z);
            if (i == 101) {
                MainRedirectUtils.LIZ = new WeakReference<>(getActivity());
                C800630VMc.LIZ.getClass();
                if ((C800630VMc.LIZIZ & 2) == 2 && SplashAdServices.getSplashAdService().LIZJ()) {
                    Lego.Transaction transaction = Lego.INSTANCE.transaction();
                    transaction.addInflate(SplashBgInflate.class);
                    transaction.commit();
                }
            }
        }
    }

    /* loaded from: classes22.dex */
    public static class MainPadComponent extends BaseComponent<ViewModel> {
        public static final /* synthetic */ Collection a;

        static {
            ArrayList arrayList = new ArrayList(3);
            a = arrayList;
            arrayList.add(new C0O4K(101, 0, State.ON_START, false, "onStart"));
            arrayList.add(new C0O4K(102, 0, State.ON_CONFIGURATION_CHANGED, false, "onConfigurationChanged"));
            arrayList.add(new C0O4K(103, 0, State.ON_STOP, false, "onStop"));
        }

        @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
        public final Collection<C0O4K<State>> getComponentMessages() {
            return a;
        }

        @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
        public final String key() {
            return "MainRedirectUtils$MainPadComponent";
        }

        @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
        public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
            String authorUid;
            String str;
            super.run(i, state, bundle, c039g, z);
            if (i == 101) {
                PadMobServiceImpl.LJIIIIZZ().LIZJ();
                C1321710kOE.LIZ.LIZ();
                return;
            }
            if (i == 102) {
                Configuration configuration = ((C1302550jtK) c039g).LIZ;
                PadMobServiceImpl.LJIIIIZZ().LIZJ();
                C1321710kOE c1321710kOE = C1321710kOE.LIZ;
                if (c1321710kOE.LIZLLL(configuration) && getActivity().getClass().equals(MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityClass())) {
                    String strTl1 = AbstractC21647719h2.Ql1(getActivity()).Tl1();
                    C21626919dg c21626919dgLIZ = C0M4G.LIZ(getActivity());
                    Aweme aweme = c21626919dgLIZ.i;
                    String requestId = null;
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                        String aid = c21626919dgLIZ.i.getAid();
                        LogPbBean logPbBean = c21626919dgLIZ.i.logPb;
                        if (logPbBean != null) {
                            requestId = logPbBean.getImprId();
                        }
                        if (TextUtils.isEmpty(requestId)) {
                            requestId = c21626919dgLIZ.i.getRequestId();
                        }
                        str = requestId;
                        requestId = aid;
                    } else {
                        authorUid = null;
                        str = null;
                    }
                    PadMobServiceImpl.LJIIIIZZ().LIZJ();
                    c1321710kOE.LIZIZ(configuration, strTl1, requestId, authorUid, str);
                    PadMobServiceImpl.LJIIIIZZ().LJ(configuration, requestId);
                    return;
                }
                return;
            }
            if (i == 103 && PadCommonServiceImpl.LIZJ().LIZIZ() && getActivity().getClass().equals(MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityClass())) {
                PadMobServiceImpl.LJIIIIZZ().LIZJ();
                C1321710kOE.LIZ.LIZJ(AbstractC21647719h2.Ql1(getActivity()).Tl1());
            }
        }
    }
}
