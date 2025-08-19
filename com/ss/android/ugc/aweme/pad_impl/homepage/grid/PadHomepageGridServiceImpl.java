package com.ss.android.ugc.aweme.pad_impl.homepage.grid;

import X.C03FC;
import X.C1068910doU;
import X.C10G1;
import X.C10G3;
import X.C1681970tlI;
import X.C192419109m;
import X.C815570VsG;
import X.C817380VvB;
import Y.AObserverS396S0200000_29;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.TypedValue;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.PadHomepageGridStyle;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerSplitExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class PadHomepageGridServiceImpl implements IPadHomepageGridService {
    public static volatile PadHomepageGridServiceImpl LIZIZ;
    public final Map<Integer, C192419109m> LIZ = new LinkedHashMap();

    public static PadHomepageGridServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (PadHomepageGridServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PadHomepageGridServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final boolean LJ() {
        return true;
    }

    public PadHomepageGridServiceImpl() {
        new C192419109m();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final boolean LIZJ() {
        if (IPadCommonServiceDelegate.INSTANCE.isPad() || (!C1068910doU.LIZIZ.LJ() && CommentContainerSplitExperiment.LIZ())) {
            return true;
        }
        return false;
    }

    public final int LJI() {
        if (LJII().LJII) {
            return UnitUtils.px2dp(r1.LJFF);
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        return UnitUtils.px2dp(DuxWindowAdaptManager.LJI(null).LIZJ);
    }

    public final C192419109m LJII() {
        int iHashCode;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            iHashCode = topActivity.hashCode();
        } else {
            iHashCode = -1;
        }
        if (((LinkedHashMap) this.LIZ).get(Integer.valueOf(iHashCode)) != null) {
            Object obj = ((LinkedHashMap) this.LIZ).get(Integer.valueOf(iHashCode));
            Intrinsics.checkNotNull(obj);
            return (C192419109m) obj;
        }
        C192419109m c192419109m = new C192419109m();
        this.LIZ.put(Integer.valueOf(iHashCode), c192419109m);
        return c192419109m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final void LIZ(Fragment fragment, String eventType, Function1 listener) {
        QViewModel qViewModel;
        MutableLiveData<C1681970tlI> mutableLiveDataLJJIII;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!LIZJ()) {
            return;
        }
        try {
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
            qViewModel = (QViewModel) new ViewModelProvider(fragment, ((QViewModelOwner) fragment).getFactory()).get(FeedItemFragmentVM.class);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ho.gri.pad58", "vmoffr", "java/lang/IllegalStateException", ProfileManager.VERSION);
            qViewModel = null;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qViewModel;
        if (feedItemFragmentVM == null) {
            return;
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) fragment);
        breakPointConfig.setOrientation(3);
        C10G1 c10g1 = new C10G1(feedItemFragmentVM, this, listener);
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LIZ(breakPointConfig, c10g1);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (mutableLiveDataLJJIII = IPadMultiScreenDelegate.INSTANCE.LJJIII(activity)) != null) {
            mutableLiveDataLJJIII.observe(activity, new C03FC(new ALambdaS261S0300000_38(feedItemFragmentVM, (FeedItemFragmentVM) this, (PadHomepageGridServiceImpl) listener, (Function1<? super Integer, Unit>) 21)));
        }
        FragmentActivity activity2 = fragment.getActivity();
        if (activity2 == null) {
            return;
        }
        feedItemFragmentVM.b.observe(activity2, new AObserverS396S0200000_29(listener, this, 4));
        feedItemFragmentVM.K4.observe(activity2, new AObserverS396S0200000_29(listener, this, 5));
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final void LIZLLL(QContext qContext, Fragment fragment, String eventType, boolean z, Function1<? super Integer, Unit> listener) {
        MutableLiveData<C1681970tlI> mutableLiveDataLJJIII;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!LIZJ()) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (z) {
            listener.invoke(Integer.valueOf(LJI()));
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) fragment);
        breakPointConfig.setOrientation(3);
        C10G1 c10g1 = new C10G1(feedItemFragmentVM, this, listener);
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LIZ(breakPointConfig, c10g1);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (mutableLiveDataLJJIII = IPadMultiScreenDelegate.INSTANCE.LJJIII(activity)) != null) {
            mutableLiveDataLJJIII.observe(activity, new C03FC(new ALambdaS261S0300000_38(feedItemFragmentVM, (FeedItemFragmentVM) this, (PadHomepageGridServiceImpl) listener, (Function1<? super Integer, Unit>) 21)));
        }
        feedItemFragmentVM.b.observe(qContext.lifecycleOwner(), new AObserverS396S0200000_29(listener, this, 2));
        feedItemFragmentVM.K4.observe(qContext.lifecycleOwner(), new AObserverS396S0200000_29(listener, this, 3));
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final C817380VvB LIZIZ(PadHomepageGridStyle gridStyle, int i, boolean z, Context context, BreakPointClass breakPointClass) {
        int i2;
        BreakPointClass breakPointClassLJIILIIL;
        Integer orDefault;
        int i3;
        BreakPointClass windowSizeClass;
        int iRoundToInt;
        Object objCreateFailure;
        int iIntValue;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(gridStyle, "gridStyle");
        C192419109m c192419109mLJII = LJII();
        c192419109mLJII.getClass();
        int i6 = 0;
        if (!C10G3.LIZIZ.LJ() && breakPointClass != null) {
            BreakPointClass breakPointClass2 = BreakPointClass.LIZJ;
            if (Intrinsics.areEqual(breakPointClass, breakPointClass2)) {
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                BreakPointConfig breakPointConfig = new BreakPointConfig(context);
                duxWindowAdaptManager.getClass();
                windowSizeClass = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
            } else {
                windowSizeClass = breakPointClass;
            }
            if (Intrinsics.areEqual(breakPointClass, breakPointClass2)) {
                DuxWindowAdaptManager.INSTANCE.getClass();
                iRoundToInt = DuxWindowAdaptManager.LJII(context).LIZJ;
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, breakPointClass.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            int iLIZ = C192419109m.LIZ(gridStyle, windowSizeClass);
            Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
            try {
                C815570VsG c815570VsG = windowSizeClass.LIZIZ;
                int i7 = c815570VsG.LIZJ;
                objCreateFailure = Integer.valueOf((int) (((iRoundToInt - (i7 * 2)) - ((r5 - 1) * c815570VsG.LIZIZ)) / c815570VsG.LIZ));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.ho.gri.pad15", "gtotwid1ne", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            C815570VsG c815570VsG2 = windowSizeClass.LIZIZ;
            int i8 = (iIntValue * iLIZ) + (c815570VsG2.LIZIZ * (iLIZ - 1));
            if (i > 0) {
                if (i > 1) {
                    i4 = (i8 - ((i - 1) * c192419109mLJII.LIZIZ)) / i;
                } else {
                    i4 = i8;
                }
                int i9 = windowSizeClass.LIZ;
                if (z) {
                    i5 = c815570VsG2.LIZJ;
                } else {
                    i5 = c192419109mLJII.LIZ;
                }
                if (i > 1) {
                    i6 = c192419109mLJII.LIZIZ;
                }
                return new C817380VvB(i9, i8, i5, i6, i4);
            }
            throw new IllegalArgumentException("element num must > 0");
        }
        if (c192419109mLJII.LJII) {
            i2 = c192419109mLJII.LJFF;
        } else {
            DuxWindowAdaptManager.INSTANCE.getClass();
            i2 = DuxWindowAdaptManager.LJII(context).LIZJ;
        }
        if (c192419109mLJII.LJII) {
            breakPointClassLJIILIIL = c192419109mLJII.LJI;
        } else {
            DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig2 = new BreakPointConfig(context);
            duxWindowAdaptManager2.getClass();
            breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig2);
        }
        int iLIZ2 = C192419109m.LIZ(gridStyle, breakPointClassLJIILIIL);
        Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(i2), Integer.valueOf(iLIZ2));
        if (Build.VERSION.SDK_INT >= 24) {
            orDefault = c192419109mLJII.LIZLLL.getOrDefault(pair, Integer.valueOf(c192419109mLJII.LIZIZ(i2, breakPointClassLJIILIIL, iLIZ2, context)));
        } else {
            if (!c192419109mLJII.LIZLLL.keySet().contains(pair)) {
                c192419109mLJII.LIZLLL.put(pair, Integer.valueOf(c192419109mLJII.LIZIZ(i2, breakPointClassLJIILIIL, iLIZ2, context)));
            }
            orDefault = c192419109mLJII.LIZLLL.get(pair);
        }
        Intrinsics.checkNotNull(orDefault);
        int iIntValue2 = orDefault.intValue();
        if (i > 0) {
            if (i > 1) {
                iIntValue2 = (iIntValue2 - ((i - 1) * c192419109mLJII.LIZIZ)) / i;
            }
            int i10 = breakPointClassLJIILIIL.LIZ;
            int iIntValue3 = orDefault.intValue();
            if (z) {
                i3 = breakPointClassLJIILIIL.LIZIZ.LIZJ;
            } else {
                i3 = c192419109mLJII.LIZ;
            }
            if (i > 1) {
                i6 = c192419109mLJII.LIZIZ;
            }
            return new C817380VvB(i10, iIntValue3, i3, i6, iIntValue2);
        }
        throw new IllegalArgumentException("element num must > 0");
    }
}
