package com.ss.android.ugc.aweme.familiar.snackbar;

import X.C082800Cp;
import X.C0HHR;
import X.C11AN;
import X.C19320510bY;
import X.C19362110iG;
import X.C19362210iH;
import X.C19440110uq;
import X.C194945118q;
import X.C194946118r;
import X.C788130Up6;
import X.C817760Vvn;
import X.C858760Xfj;
import X.InterfaceC19375910kU;
import X.InterfaceC194947118s;
import X.InterfaceC2209471BSs;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SupportRevertSnackBar implements InterfaceC19375910kU, ByteXGenericLifecycleObserver {
    public static final String i = C817760Vvn.LJFF(R.string.__res_0x7f1184bd);
    public final C19362110iG a;
    public C194946118r b;
    public Disposable d;
    public final Lazy g;
    public final Lazy h;
    public final List<Function0<Unit>> c = new ArrayList();
    public final ConcurrentHashMap<Object, Pair<C19320510bY, Function4<Integer, String, Object, List<String>, Unit>>> e = new ConcurrentHashMap<>();
    public final String f = "SupportRevertSnackBar";

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // X.InterfaceC19375910kU
    public final C19362110iG getInfo() {
        return this.a;
    }

    @Override // X.InterfaceC19375910kU
    public final void LJ() {
        Function0<Unit> function0;
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        C19362110iG c19362110iG = this.a;
        if (c19362110iG != null && (function0 = c19362110iG.LJFF) != null) {
            function0.invoke();
        }
        LIZIZ();
    }

    public static boolean LJFF() {
        LifecycleOwner mainActivityLifecycleOwner;
        C858760Xfj adapter;
        if (!Intrinsics.areEqual(ActivityStack.getMainActivity(), ActivityStack.getTopActivity()) || (mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner()) == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, mainActivityLifecycleOwner);
        if (iScrollSwitchAbility == null || (adapter = iScrollSwitchAbility.getAdapter()) == null || !adapter.LJJIJIIJIL("page_feed")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19375910kU
    public final void LIZIZ() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            TabChangeServiceImpl.LIZJ().LIZ(fragmentActivity).Wh((InterfaceC2209471BSs) this.h.getValue());
        }
        C194946118r c194946118r = this.b;
        if (c194946118r != null) {
            c194946118r.LIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C19362110iG c19362110iG;
        Function0<Unit> function0;
        Disposable disposable = this.d;
        if (disposable != null && !disposable.isDisposed() && (c19362110iG = this.a) != null && (function0 = c19362110iG.LJFF) != null) {
            function0.invoke();
        }
        Disposable disposable2 = this.d;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        SnackbarQueueManager.a.LJ(this, false);
        LIZIZ();
    }

    @Override // X.InterfaceC19375910kU
    public final void LIZ() {
        String str;
        String str2;
        String str3;
        Integer numValueOf;
        String str4;
        FragmentActivity fragmentActivity;
        C19440110uq c19440110uq;
        C19440110uq c19440110uq2;
        C19440110uq c19440110uq3;
        C19440110uq c19440110uq4;
        C19440110uq c19440110uq5;
        C19440110uq c19440110uq6;
        C19440110uq c19440110uq7;
        Function1<? super Integer, Unit> function1;
        int iIntValue;
        Integer num;
        C19362110iG c19362110iG = this.a;
        if (c19362110iG != null && (function1 = c19362110iG.LIZLLL) != null) {
            C19320510bY c19320510bY = c19362110iG.LJI;
            if (c19320510bY != null && (num = c19320510bY.LIZJ) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            function1.invoke(Integer.valueOf(iIntValue));
        }
        C19362110iG c19362110iG2 = this.a;
        Integer numValueOf2 = null;
        if (c19362110iG2 != null && (c19440110uq7 = c19362110iG2.LIZJ) != null) {
            str = c19440110uq7.LIZ;
        } else {
            str = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C19362110iG c19362110iG3 = this.a;
        if (c19362110iG3 != null && (c19440110uq6 = c19362110iG3.LIZJ) != null) {
            str2 = c19440110uq6.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("event_type", "show");
        C19362110iG c19362110iG4 = this.a;
        if (c19362110iG4 != null && (c19440110uq5 = c19362110iG4.LIZJ) != null) {
            str3 = c19440110uq5.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str3);
        C19362110iG c19362110iG5 = this.a;
        if (c19362110iG5 != null && (c19440110uq4 = c19362110iG5.LIZJ) != null) {
            numValueOf = Integer.valueOf(c19440110uq4.LIZLLL);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_private_account", numValueOf);
        C19362110iG c19362110iG6 = this.a;
        if (c19362110iG6 != null && (c19440110uq3 = c19362110iG6.LIZJ) != null) {
            str4 = c19440110uq3.LJ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str4);
        C19362110iG c19362110iG7 = this.a;
        if (c19362110iG7 != null && (c19440110uq = c19362110iG7.LIZJ) != null && c19440110uq.LJFF >= 0) {
            if (c19362110iG7 != null && (c19440110uq2 = c19362110iG7.LIZJ) != null) {
                numValueOf2 = Integer.valueOf(c19440110uq2.LJFF);
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.snackbar.SupportRevertSnackBar", "com.ss.android.ugc.aweme.familiar.snackbar.SupportRevertSnackBar", "mobShow", "()V", "0");
        C194946118r c194946118r = this.b;
        if (c194946118r != null && c194946118r.LIZIZ.isShowing()) {
            return;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof IMainActivity) && (topActivity instanceof FragmentActivity)) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
                TabChangeServiceImpl.LIZJ().LIZ(fragmentActivity).x7((InterfaceC2209471BSs) this.h.getValue());
            }
        }
        this.d = Observable.timer(C082800Cp.LIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 286), 40), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 287), 40));
        C194946118r c194946118r2 = this.b;
        if (c194946118r2 != null) {
            c194946118r2.LIZIZ();
        }
        SnackbarQueueManager.a.LIZLLL(new C11AN() { // from class: X.118t
            @Override // X.C11AN
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C11AN
            public final LifecycleOwner getLifecycleOwner() {
                return null;
            }

            @Override // X.C11AN
            public final Object LIZ() {
                return this.LIZ;
            }

            @Override // X.C11AN
            public final void hide() {
                this.LIZ.LJ();
            }
        });
    }

    @Override // X.InterfaceC19375910kU
    public final void LIZLLL(Integer num) {
        int width;
        C194946118r c194946118r = this.b;
        PopupWindow popupWindow = null;
        if (c194946118r != null) {
            popupWindow = c194946118r.LIZIZ;
        }
        if ((popupWindow instanceof PopupWindow) && popupWindow != null) {
            if (num != null) {
                width = num.intValue();
            } else {
                width = popupWindow.getWidth();
            }
            popupWindow.update(width, popupWindow.getHeight());
        }
    }

    public SupportRevertSnackBar(C19362110iG c19362110iG) {
        C19362210iH c19362210iH;
        View view;
        C19362210iH c19362210iH2;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        this.a = c19362110iG;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(507));
        this.g = lazy;
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS869S0100000_38(this, 188));
        if (c19362110iG != null && (lifecycleOwner = c19362110iG.LIZ) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            C194945118q c194945118q = new C194945118q(currentActivity);
            c194945118q.LJIJI = UIUtils.getScreenWidth(currentActivity);
            c194945118q.LJIJJ = (int) FunctoolsKt.LIZJ(78);
            c194945118q.LJIIZILJ = C082800Cp.LIZ * 1000;
            c194945118q.LIZIZ(R.drawable.__res_0x7f085c40);
            String title = (c19362110iG == null || (c19362210iH2 = c19362110iG.LIZIZ) == null || (title = c19362210iH2.LIZ) == null) ? i : title;
            Intrinsics.checkNotNull(title);
            Intrinsics.checkNotNullParameter(title, "title");
            c194945118q.LJ = title;
            c194945118q.LJIIIIZZ = c194945118q.LIZ.getString(R.string.__res_0x7f1184c0);
            AFLambdaS371S0000000_16 attrs = AFLambdaS371S0000000_16.get$arr$(98);
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            c194945118q.LJFF = attrs;
            AFLambdaS371S0000000_16 attrs2 = AFLambdaS371S0000000_16.get$arr$(99);
            Intrinsics.checkNotNullParameter(attrs2, "attrs");
            c194945118q.LJIIIZ = attrs2;
            c194945118q.LIZJ = new ALambdaS922S0100000_38(this, 284);
            c194945118q.LJJ = Integer.valueOf(R.style.__res_0x7f120b16);
            c194945118q.LIZ(R.drawable.__res_0x7f085c3f);
            c194945118q.LJIIJJI = new ALambdaS922S0100000_38(this, 285);
            c194945118q.LJIJ = new InterfaceC194947118s() { // from class: com.ss.android.ugc.aweme.familiar.snackbar.SupportRevertSnackBar$1$builder$5
                @Override // X.InterfaceC194947118s
                public final void LIZJ(C194946118r obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC194947118s
                public final void LIZLLL(C194946118r obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC194947118s
                public final void LIZIZ(C194946118r obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    SupportRevertSnackBar supportRevertSnackBar = this.LIZ;
                    ((ArrayList) supportRevertSnackBar.c).add(new ALambdaS869S0100000_38(supportRevertSnackBar, 187));
                }

                @Override // X.InterfaceC194947118s
                public final void LIZ(C194946118r obj) {
                    Function0<Unit> function0;
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Iterator<Function0<Unit>> it = this.LIZ.c.iterator();
                    while (it.hasNext()) {
                        it.next().invoke();
                    }
                    this.LIZ.e.clear();
                    C19362110iG c19362110iG2 = this.LIZ.a;
                    if (c19362110iG2 != null && (function0 = c19362110iG2.LJII) != null) {
                        function0.invoke();
                    }
                }
            };
            if (LJFF()) {
                c194945118q.LJIILLIIL = ((Number) lazy.getValue()).intValue();
                c194945118q.LJIJJ = (int) FunctoolsKt.LIZJ(58);
            }
            if (c19362110iG != null && (c19362210iH = c19362110iG.LIZIZ) != null && (view = c19362210iH.LIZIZ) != null) {
                int i2 = c194945118q.LJIILL;
                int i3 = c194945118q.LJIILLIIL;
                int i4 = c194945118q.LJIILJJIL;
                c194945118q.LJIILIIL = view;
                c194945118q.LJIILL = i2;
                c194945118q.LJIILLIIL = i3;
                c194945118q.LJIILJJIL = i4;
            }
            C194946118r c194946118r = new C194946118r(c194945118q);
            this.b = c194946118r;
            PopupWindow popupWindow = c194946118r.LIZIZ;
            if ((popupWindow instanceof PopupWindow) && popupWindow != null) {
                popupWindow.setFocusable(C0HHR.LIZIZ(currentActivity));
                popupWindow.setOutsideTouchable(false);
            }
        }
    }

    @Override // X.InterfaceC19375910kU
    public final void LIZJ(Object revertScene, C19320510bY c19320510bY, Function4<? super Integer, ? super String, Object, ? super List<String>, Unit> revert) {
        Intrinsics.checkNotNullParameter(revertScene, "revertScene");
        Intrinsics.checkNotNullParameter(revert, "revert");
        this.e.put(revertScene, new Pair<>(c19320510bY, revert));
    }
}
