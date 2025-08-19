package com.ss.android.ugc.aweme.feed.helper;

import X.C098S;
import X.C1020003s3;
import X.C1051100dLl;
import X.C1084110eD0;
import X.C1232400i4B;
import X.C1676600tcd;
import X.C16EO;
import X.C19512111Fk;
import X.C1975507hm;
import X.C199871132c;
import X.C199875132g;
import X.C1G11;
import X.C2329611G0u;
import X.C2329631G0w;
import X.C2329641G0x;
import X.InterfaceC19386410mB;
import X.InterfaceC199870132b;
import Y.AConsumerS137S0100000_50;
import Y.AObjectS144S0100000_4;
import android.content.ComponentCallbacks2;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.feed.helper.ProfilePreloadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.UserProfileInitInfo;
import com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService;
import com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService;
import com.ss.android.ugc.aweme.profile.experiment.OtherProfilePredictOpt;
import com.ss.android.ugc.aweme.profile.preload.PreloadScene;
import com.ss.android.ugc.aweme.profile.preload.PreloadType;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes47.dex */
public final class ProfilePreloadHelper {
    public static AObjectS144S0100000_4 LIZJ;
    public static Disposable LIZLLL;
    public static Aweme LJI;
    public static Aweme LJII;
    public static final TransmitHandler LJIIIIZZ;
    public static String LJIIIZ;
    public static int LJIIJ;
    public static final boolean LJIIJJI;
    public static String LJIIL;
    public static String LJIILIIL;
    public static boolean LJIILJJIL;
    public static final Lazy LJIILL;
    public static final Lazy LJIILLIIL;
    public static Disposable LJIIZILJ;
    public static final Lazy LJIJ;
    public static final Lazy LJIJI;
    public static final Lazy LJIJJ;
    public static final Lazy LJIJJLI;
    public static final ProfilePreloadHelper LIZ = new ProfilePreloadHelper();
    public static final PreloadScene LIZIZ = PreloadScene.FEED;
    public static boolean LJ = true;
    public static boolean LJFF = true;

    public static InterfaceC19386410mB LIZJ() {
        return (InterfaceC19386410mB) LJIILLIIL.getValue();
    }

    @JvmStatic
    public static final FeedItemList LIZLLL() {
        InterfaceC19386410mB interfaceC19386410mBLIZJ = LIZJ();
        String strLJJIJIL = C16EO.LJJIJIL(LJI);
        String strLJJIJIIJI = C16EO.LJJIJIIJI(LJI);
        PreloadScene preloadScene = LIZIZ;
        C2329641G0x c2329641G0x = C1975507hm.LIZ;
        FeedItemList feedItemListLJ = interfaceC19386410mBLIZJ.LJ(strLJJIJIL, strLJJIJIIJI, preloadScene, c2329641G0x.LJIIIIZZ(), c2329641G0x.LJIIIZ());
        LIZJ().LIZLLL(preloadScene, PreloadType.POST);
        return feedItemListLJ;
    }

    @JvmStatic
    public static final UserResponse LJ() {
        InterfaceC19386410mB interfaceC19386410mBLIZJ = LIZJ();
        String strLJJIJIL = C16EO.LJJIJIL(LJI);
        String strLJJIJIIJI = C16EO.LJJIJIIJI(LJI);
        PreloadScene preloadScene = LIZIZ;
        C2329641G0x c2329641G0x = C1975507hm.LIZ;
        UserResponse userResponseLJII = interfaceC19386410mBLIZJ.LJII(strLJJIJIL, strLJJIJIIJI, preloadScene, c2329641G0x.LJIIIIZZ(), c2329641G0x.LJIIIZ());
        LIZJ().LIZLLL(preloadScene, PreloadType.USER);
        return userResponseLJII;
    }

    @JvmStatic
    public static final void LJFF() {
        LifecycleOwner lifecycleOwner;
        LIZLLL = C1232400i4B.LIZ.observe((Consumer) LJIJJ.getValue());
        if (!Intrinsics.areEqual(OtherProfilePredictOpt.LIZ(), (Object) null)) {
            EventBusWrapper.register(LIZ);
            ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
            if ((mainActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) mainActivity) != null) {
                AwemeCollectEventDispatcherServiceImp.LIZJ().LIZ((C2329611G0u) LJIJJLI.getValue(), lifecycleOwner);
            }
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ() {
        LJFF = false;
        if (LJII != null) {
            QmiHandler.removeCallbacks2(LJIIIIZZ, (Runnable) LJIJ.getValue());
            LJII = null;
        }
        LIZJ().LIZIZ(LIZIZ);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProfilePreloadHelper_<clinit>_uiHandler");
        LJIIIIZZ = transmitHandler;
        LJIIJJI = C1975507hm.LIZ.LJFF();
        new ArrayList();
        LJIIL = "";
        LJIILIIL = "";
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LJIILL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS348S0000000_50.get$arr$(332));
        LJIILLIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(291));
        LJIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS348S0000000_50.get$arr$(331));
        LJIJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS348S0000000_50.get$arr$(329));
        LJIJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS331S0000000_33.get$arr$(273));
        LJIJJLI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS348S0000000_50.get$arr$(330));
    }

    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        C1676600tcd c1676600tcdLIZ = OtherProfilePredictOpt.LIZ();
        if (c1676600tcdLIZ != null) {
            boolValueOf = Boolean.valueOf(c1676600tcdLIZ.LIZJ());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && event.LIZ == 3) {
            Object obj = event.LIZIZ;
            Aweme aweme = LJI;
            if ((obj instanceof Object[]) && aweme != null && Intrinsics.areEqual(aweme.getAid(), ((Object[]) obj)[0])) {
                LJIIIZ(6, aweme);
            }
        }
    }

    @Subscribe
    public final void onShareDialogEvent(C1084110eD0 event) {
        Boolean boolValueOf;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        C1676600tcd c1676600tcdLIZ = OtherProfilePredictOpt.LIZ();
        if (c1676600tcdLIZ != null) {
            boolValueOf = Boolean.valueOf(c1676600tcdLIZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf) || (aweme = event.LIZ) == null) {
            return;
        }
        LJIIIZ(7, aweme);
    }

    @JvmStatic
    public static final void LJIIJ(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        String strLJJIJIL = C16EO.LJJIJIL(aweme);
        String str = "";
        if (strLJJIJIL == null) {
            strLJJIJIL = "";
        }
        String strLJJIJIIJI = C16EO.LJJIJIIJI(aweme);
        if (strLJJIJIIJI != null) {
            str = strLJJIJIIJI;
        }
        if (strLJJIJIL.length() == 0 && str.length() == 0) {
            return;
        }
        if (LJIIL.length() <= 0 || !C1020003s3.LIZ(strLJJIJIL, LJIIL)) {
            if (LJIILIIL.length() > 0 && C1020003s3.LIZ(str, LJIILIIL)) {
                return;
            }
            LJIIL = strLJJIJIL;
            LJIILIIL = str;
            if (!LJII(str, strLJJIJIL)) {
                LIZJ().LJI(strLJJIJIL, str, aweme, LJIIIZ, LIZIZ);
            }
            if (!LJI(str, strLJJIJIL)) {
                LIZJ().LIZ(strLJJIJIL, str, 12, 0, aweme.getAid(), LIZIZ);
            }
        }
    }

    @JvmStatic
    public static final void LIZ(Aweme aweme) {
        Aweme aweme2 = LJI;
        if (aweme2 != null && Intrinsics.areEqual(aweme2, aweme) && LJFF) {
            Aweme aweme3 = LJII;
            if (aweme3 == null || !Intrinsics.areEqual(aweme3, aweme)) {
                if (!Intrinsics.areEqual(OtherProfilePredictOpt.LIZ(), (Object) null)) {
                    C1676600tcd c1676600tcdLIZ = OtherProfilePredictOpt.LIZ();
                    if (c1676600tcdLIZ != null) {
                        LJIIZILJ = Observable.intervalRange(0L, c1676600tcdLIZ.LJI(), c1676600tcdLIZ.LJIIIIZZ(), c1676600tcdLIZ.LJIIIIZZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(aweme, 148), 35), new AConsumerS137S0100000_50((Function1) AFLambdaS356S0000000_4.get$arr$(296), 35));
                    }
                } else {
                    LJIIIIZZ.postDelayed((Runnable) LJIJ.getValue(), C1975507hm.LIZ.LIZIZ());
                }
                LJII = aweme;
            }
        }
    }

    @JvmStatic
    public static final void LJIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!LJFF) {
            return;
        }
        int iLJI = 0;
        LJFF = false;
        String strLJJIJIL = C16EO.LJJIJIL(aweme);
        String strLJJIJIIJI = C16EO.LJJIJIIJI(aweme);
        if ((strLJJIJIL == null || strLJJIJIL.length() == 0) && (strLJJIJIIJI == null || strLJJIJIIJI.length() == 0)) {
            return;
        }
        synchronized (C2329631G0w.class) {
            C2329631G0w.LIZ = new C1G11(aweme.getAid(), C16EO.LJJIJIL(aweme), C16EO.LJJIJIIJI(aweme));
        }
        boolean zIsSlideSceneRequestOptEnable = C19512111Fk.LIZIZ.isSlideSceneRequestOptEnable();
        C2329641G0x c2329641G0x = C1975507hm.LIZ;
        if ((c2329641G0x.LIZ() & 1) > 0) {
            C2329631G0w.LIZ(strLJJIJIL, strLJJIJIIJI);
            if (!zIsSlideSceneRequestOptEnable || !LJII(strLJJIJIIJI, strLJJIJIL)) {
                LIZJ().LJI(strLJJIJIL, strLJJIJIIJI, aweme, LJIIIZ, LIZIZ);
            }
        }
        if ((c2329641G0x.LIZ() & 2) > 0) {
            if (zIsSlideSceneRequestOptEnable && LJI(strLJJIJIIJI, strLJJIJIL)) {
                return;
            }
            InterfaceC19386410mB interfaceC19386410mBLIZJ = LIZJ();
            int iLIZ = (c2329641G0x.LIZ() & 65280) >> 8;
            if ((c2329641G0x.LJI() & 128) > 0) {
                iLJI = c2329641G0x.LJI() & NitaOptAB.OPEN_ALL;
            }
            interfaceC19386410mBLIZJ.LIZ(strLJJIJIL, strLJJIJIIJI, iLIZ, iLJI, aweme.getAid(), LIZIZ);
            if (zIsSlideSceneRequestOptEnable) {
                LJIILJJIL = true;
            }
        }
    }

    @JvmStatic
    public static final void LJIIIZ(final int i, final Aweme aweme) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LJIIIIZZ.post(new Runnable() { // from class: X.1G12
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ProfilePreloadHelper.LIZIZ(i, aweme);
                }
            });
        } else {
            LIZIZ(i, aweme);
        }
    }

    @JvmStatic
    public static final void LIZIZ(int i, Aweme aweme) {
        Aweme aweme2;
        if ((!LJIIJJI || (!Intrinsics.areEqual(OtherProfilePredictOpt.LIZ(), (Object) null))) && !LJ && LJI != null && (aweme2 = LJII) != null && Intrinsics.areEqual(aweme, aweme2) && LJFF) {
            LJIIJJI(i, aweme);
        }
    }

    @JvmStatic
    public static final boolean LJI(String str, String str2) {
        Aweme aweme = LJI;
        if (aweme == null) {
            return false;
        }
        String strLJJIJIL = C16EO.LJJIJIL(aweme);
        String strLJJIJIIJI = C16EO.LJJIJIIJI(LJI);
        if (!C1020003s3.LIZ(str2, strLJJIJIL) || !C1020003s3.LIZ(str, strLJJIJIIJI)) {
            return false;
        }
        return LIZJ().LJFF(str2, str, LIZIZ, PreloadType.POST);
    }

    @JvmStatic
    public static final boolean LJII(String str, String str2) {
        Aweme aweme = LJI;
        if (aweme == null) {
            return false;
        }
        String strLJJIJIL = C16EO.LJJIJIL(aweme);
        String strLJJIJIIJI = C16EO.LJJIJIIJI(LJI);
        if (!C1020003s3.LIZ(str2, strLJJIJIL) || !C1020003s3.LIZ(str, strLJJIJIIJI)) {
            return false;
        }
        return LIZJ().LJFF(str2, str, LIZIZ, PreloadType.USER);
    }

    @JvmStatic
    public static final void LJIIJJI(int i, Aweme aweme) {
        UserProfileInitInfo userProfileInitInfo;
        if (LJFF) {
            if (LJ) {
                C2329641G0x c2329641G0x = C1975507hm.LIZ;
                if (c2329641G0x.LIZLLL() && (userProfileInitInfo = aweme.getUserProfileInitInfo()) != null) {
                    double headModelScore = userProfileInitInfo.getHeadModelScore();
                    if (0.0d <= headModelScore && headModelScore <= 1.0d && headModelScore >= c2329641G0x.LJ()) {
                        LJIIL(aweme);
                        return;
                    }
                }
            }
            if (C1975507hm.LIZ.LIZJ()) {
                SmartProfilePreloadService.Companion.getClass();
                ISmartProfilePreloadService iSmartProfilePreloadService = C199871132c.LIZ;
                if (iSmartProfilePreloadService.enable()) {
                    SmartInputData smartInputDataLJFF = C199875132g.LJFF(aweme, LJIIIZ);
                    smartInputDataLJFF.importantMap().put("eventType", Integer.valueOf(i));
                    iSmartProfilePreloadService.startSmartPreloadJudge(smartInputDataLJFF, new InterfaceC199870132b() { // from class: X.1G0y
                        @Override // X.InterfaceC199870132b
                        public final void LIZ(final Aweme aweme2, boolean z) {
                            if (aweme2 != null && z) {
                                ProfilePreloadHelper.LJIIIIZZ.post(new Runnable() { // from class: X.1G0z
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (!Intrinsics.areEqual(aweme2, ProfilePreloadHelper.LJI)) {
                                            return;
                                        }
                                        ProfilePreloadHelper.LJIIL(aweme2);
                                    }
                                });
                            }
                        }
                    });
                }
            }
            LJ = false;
        }
    }
}
