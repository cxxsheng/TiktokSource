package com.bytedance.ies.ugc.aweme.commercialize.splash.core;

import X.C18UI;
import X.C18V3;
import X.C18VE;
import X.C18VF;
import X.C18VL;
import X.C18VP;
import X.C21335318Uq;
import X.C21336118Uy;
import X.C21336218Uz;
import X.InterfaceC21335518Us;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.DisableSplashAdTimeoutToEndSettings;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.InnerService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.DependProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes40.dex */
public final class SplashStateMachine implements InterfaceC21335518Us {
    public static final Lazy<SplashStateMachine> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(51));
    public final C21335318Uq LIZ = new C21335318Uq(this);
    public final C21336118Uy LIZIZ;
    public final DependProvider LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SplashState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SplashState[] $VALUES;
        public static final SplashState END;
        public static final SplashState IDLE;
        public static final SplashState INSERT;
        public static final SplashState PICK;
        public static final SplashState PREPARE;
        public static final SplashState SHOW;
        public static final SplashState TRANSIT;

        public static EnumEntries<SplashState> getEntries() {
            return $ENTRIES;
        }

        public static SplashState[] values() {
            return (SplashState[]) $VALUES.clone();
        }

        static {
            SplashState splashState = new SplashState("IDLE", 0);
            IDLE = splashState;
            SplashState splashState2 = new SplashState("PREPARE", 1);
            PREPARE = splashState2;
            SplashState splashState3 = new SplashState("PICK", 2);
            PICK = splashState3;
            SplashState splashState4 = new SplashState("INSERT", 3);
            INSERT = splashState4;
            SplashState splashState5 = new SplashState("SHOW", 4);
            SHOW = splashState5;
            SplashState splashState6 = new SplashState("TRANSIT", 5);
            TRANSIT = splashState6;
            SplashState splashState7 = new SplashState("END", 6);
            END = splashState7;
            SplashState[] splashStateArr = {splashState, splashState2, splashState3, splashState4, splashState5, splashState6, splashState7};
            $VALUES = splashStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(splashStateArr);
        }

        public static SplashState valueOf(String str) {
            return (SplashState) Enum.valueOf(SplashState.class, str);
        }

        public SplashState(String str, int i) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.18V7] */
    public SplashStateMachine() {
        C21336118Uy c21336118Uy = new C21336118Uy();
        this.LIZIZ = c21336118Uy;
        this.LIZJ = new DependProvider();
        SplashAdLogger.STATE.i("SSM", "init");
        c21336118Uy.LIZ = new C21336218Uz(this, new C18VE() { // from class: X.18V7
            @Override // X.C18VE
            public final C21336118Uy LIZ() {
                return this.LIZ.LIZIZ;
            }

            @Override // X.C18VE
            public final C1279030jHO LIZIZ() {
                return InnerService.LIZIZ.LIZ();
            }

            @Override // X.C18VE
            public final DependProvider LIZJ() {
                return this.LIZ.LIZJ;
            }

            @Override // X.C18VE
            public final C21335318Uq LIZLLL() {
                return this.LIZ.LIZ;
            }
        });
        c21336118Uy.LIZIZ = c21336118Uy.LIZLLL().LIZ(C18VL.class);
        c21336118Uy.LIZJ().LJIIJ(new C18VF("init"));
    }

    @Override // X.InterfaceC21335518Us
    public final void LIZ() {
        this.LIZIZ.LIZJ().LJII().name();
        C21336118Uy c21336118Uy = this.LIZIZ;
        c21336118Uy.getClass();
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSplashLifecycleTimeout: ");
        sb.append(c21336118Uy.LIZJ().LJII());
        splashAdLogger.e("SSM:StateController", StringBuilderCache.release(sb));
        if (((Boolean) DisableSplashAdTimeoutToEndSettings.LIZ.getValue()).booleanValue()) {
            C18VF c18vf = new C18VF("splash_lifecycle_timeout");
            if (c21336118Uy.LIZJ() instanceof C18VP) {
                if (c21336118Uy.LIZJ() != null) {
                    c21336118Uy.LIZJ().LJIILJJIL(C18V3.LIZ(C18VL.class));
                    AbsSplashState<? extends C18UI> absSplashStateLIZ = c21336118Uy.LIZLLL().LIZ(C18VL.class);
                    splashAdLogger.i("SSM:StateController", "changeState: from " + c21336118Uy.LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                    c21336118Uy.LIZIZ = absSplashStateLIZ;
                    if (c21336118Uy.LIZJ() instanceof C18VL) {
                        if (c21336118Uy.LIZJ() != null) {
                            absSplashStateLIZ.LJIIJ(c18vf);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IIdleState");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkCurrentState: current: ");
                    sb2.append(c21336118Uy.LIZJ().LJII());
                    sb2.append(" not: ");
                    sb2.append(Reflection.getOrCreateKotlinClass(C18VL.class).getSimpleName());
                    splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
                    c21336118Uy.LIZIZ();
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.ISplashState");
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkCurrentState: current: ");
            sb3.append(c21336118Uy.LIZJ().LJII());
            sb3.append(" not: ");
            sb3.append(Reflection.getOrCreateKotlinClass(C18VP.class).getSimpleName());
            splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb3));
            c21336118Uy.LIZIZ();
            return;
        }
        c21336118Uy.LIZ(11);
    }

    public final void LIZIZ(Activity activity) {
        if (!(activity instanceof FragmentActivity)) {
            return;
        }
        DependProvider dependProvider = this.LIZJ;
        FragmentActivity mainActivity = (FragmentActivity) activity;
        dependProvider.getClass();
        Intrinsics.checkNotNullParameter(mainActivity, "mainActivity");
        dependProvider.LIZJ = mainActivity;
    }
}
