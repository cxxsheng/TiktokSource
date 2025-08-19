package com.ss.android.ugc.aweme.homepage.dialog;

import X.C12GR;
import X.C1790680wad;
import X.C1791160wbP;
import X.C1BUJ;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.pizza.HomeDialogStrategyEnable;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PizzaDialogHelper implements C12GR {
    public static final PizzaDialogHelper LIZ = new PizzaDialogHelper();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static Map LJ() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Map) value;
    }

    public static InterfaceC1791130wbM LJFF() {
        return (InterfaceC1791130wbM) LIZIZ.getValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS333S0000000_35.get$arr$(159));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS318S0000000_20.get$arr$(417));
    }

    @Override // X.C12GR
    public final void LIZ(InterfaceC1790950wb4 interfaceC1790950wb4) {
        InterfaceC1791130wbM interfaceC1791130wbMLJFF;
        if (interfaceC1790950wb4 == null) {
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDialog \tcomponentId:");
        sb.append(interfaceC1790950wb4.id());
        c1buj.LIZLLL("HomeDialog", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(interfaceC1790950wb4.state(), "show") && (interfaceC1791130wbMLJFF = LJFF()) != null) {
            interfaceC1791130wbMLJFF.ka(interfaceC1790950wb4);
        }
    }

    @Override // X.C12GR
    public final void LIZJ(InterfaceC1790950wb4 interfaceC1790950wb4) {
        InterfaceC1791130wbM interfaceC1791130wbMLJFF;
        if (interfaceC1790950wb4 == null) {
            return;
        }
        if (!Intrinsics.areEqual(interfaceC1790950wb4.state(), "none") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "added") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "consume") && (interfaceC1791130wbMLJFF = LJFF()) != null) {
            interfaceC1791130wbMLJFF.M7(interfaceC1790950wb4);
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("component \tcomponentId:");
        sb.append(interfaceC1790950wb4.id());
        c1buj.LIZLLL("HomeDialog", StringBuilderCache.release(sb));
    }

    @Override // X.C12GR
    public final void LIZLLL(InterfaceC1790950wb4 interfaceC1790950wb4) {
        InterfaceC1791130wbM interfaceC1791130wbMLJFF;
        if (interfaceC1790950wb4 == null) {
            return;
        }
        if (!Intrinsics.areEqual(interfaceC1790950wb4.state(), "none") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "added") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "hide") && (interfaceC1791130wbMLJFF = LJFF()) != null) {
            interfaceC1791130wbMLJFF.z9(interfaceC1790950wb4);
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideDialog \tcomponentId:");
        sb.append(interfaceC1790950wb4.id());
        c1buj.LIZLLL("HomeDialog", StringBuilderCache.release(sb));
        LJ().remove(interfaceC1790950wb4.id());
    }

    @Override // X.C12GR
    public final void LIZIZ(final String componentId, final Function3 callback, List locs) {
        Object objCreateFailure;
        boolean z;
        boolean z2;
        C1790680wad c1790680wadLIZ;
        InterfaceC1791130wbM interfaceC1791130wbMLJFF;
        boolean z3;
        final PzComponent pzComponentHd;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            C1791160wbP c1791160wbP = new C1791160wbP();
            c1791160wbP.LIZ = componentId;
            c1791160wbP.LIZIZ = locs;
            Lazy lazy = HomeDialogStrategyEnable.LIZ;
            c1791160wbP.LIZJ = ((Boolean) lazy.getValue()).booleanValue();
            z = false;
            if (!((Boolean) lazy.getValue()).booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1791160wbP.LJFF = z2;
            c1791160wbP.LIZLLL = true;
            c1790680wadLIZ = c1791160wbP.LIZ();
            interfaceC1791130wbMLJFF = LJFF();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.di.piz8", "verdi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (interfaceC1791130wbMLJFF != null && (pzComponentHd = interfaceC1791130wbMLJFF.hd(c1790680wadLIZ)) != null) {
            Function2<Boolean, String, Unit> function2 = new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogHelper$verifyDialog$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                    boolean zBooleanValue = bool.booleanValue();
                    String msg = str;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (zBooleanValue) {
                        PizzaDialogHelper pizzaDialogHelper = PizzaDialogHelper.LIZ;
                        if (PizzaDialogHelper.LJ().get(componentId) != null) {
                            pizzaDialogHelper.LIZLLL((InterfaceC1790950wb4) PizzaDialogHelper.LJ().get(componentId));
                        }
                        PizzaDialogHelper pizzaDialogHelper2 = PizzaDialogHelper.LIZ;
                        PizzaDialogHelper.LJ().put(componentId, pzComponentHd);
                    }
                    C1BUJ c1buj = C1BUJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dialog verify result:");
                    sb.append(zBooleanValue);
                    sb.append(".\tcomponentId:");
                    sb.append(componentId);
                    c1buj.LIZLLL("HomeDialog", StringBuilderCache.release(sb));
                    callback.invoke(Boolean.valueOf(zBooleanValue), pzComponentHd, msg);
                    return Unit.INSTANCE;
                }
            };
            InterfaceC1791130wbM interfaceC1791130wbMLJFF2 = LJFF();
            if (interfaceC1791130wbMLJFF2 != null) {
                interfaceC1791130wbMLJFF2.LIZLLL(pzComponentHd, new ALambdaS904S0100000_20(function2, (Function2<? super Boolean, ? super String, Unit>) 226));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1BUJ c1buj = C1BUJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dialog verify error:");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                sb.append(".\tcomponentId:");
                sb.append(componentId);
                c1buj.LIZLLL("HomeDialog", StringBuilderCache.release(sb));
                callback.invoke(Boolean.FALSE, null, thM1869exceptionOrNullimpl.getMessage());
                return;
            }
            return;
        }
        C1BUJ c1buj2 = C1BUJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dialog component create failed \tcomponentId:");
        sb2.append(componentId);
        sb2.append(" pzEngine null:");
        if (LJFF() == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb2.append(z3);
        c1buj2.LIZLLL("HomeDialog", StringBuilderCache.release(sb2));
        Boolean bool = Boolean.FALSE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("component create fail. pzEngine null:");
        if (LJFF() == null) {
            z = true;
        }
        sb3.append(z);
        callback.invoke(bool, null, StringBuilderCache.release(sb3));
    }
}
