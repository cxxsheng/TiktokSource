package com.bytedance.kmp.krouter;

import X.AnonymousClass0974;
import X.C0F5S;
import X.C0F5X;
import X.C0F5Y;
import X.C0FT4;
import X.C1IOV;
import X.C385290Ewu;
import X.C385950Exy;
import X.C388910F6o;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PlatformFeature_androidKt {
    public static final void LIZ(Function0<Boolean> onBack, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1549698978);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onBack)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            LIZIZ(onBack, composerImplLJIJJLI, i2 & 14);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(onBack, (Function0<Boolean>) i, 9);
        }
    }

    public static final void LIZIZ(Function0<Boolean> onBack, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1992384546);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onBack)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            final AnonymousClass0974 anonymousClass0974LJIIJJI = C388910F6o.LJIIJJI(onBack, composerImplLJIJJLI);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) composerImplLJIJJLI.LJIILLIIL(LocalLifecycleOwnerKt.LIZ);
            C385950Exy c385950Exy = LocalOnBackPressedDispatcherOwner.LIZ;
            composerImplLJIJJLI.LJIILJJIL(-2068013981);
            OnBackPressedDispatcherOwner onBackPressedDispatcherOwnerLIZ = (OnBackPressedDispatcherOwner) composerImplLJIJJLI.LJIILLIIL(LocalOnBackPressedDispatcherOwner.LIZ);
            composerImplLJIJJLI.LJIILJJIL(1680121597);
            if (onBackPressedDispatcherOwnerLIZ == null) {
                onBackPressedDispatcherOwnerLIZ = ViewTreeOnBackPressedDispatcherOwner.LIZ((View) composerImplLJIJJLI.LJIILLIIL(AndroidCompositionLocals_androidKt.LJFF));
            }
            composerImplLJIJJLI.LJJJJ(false);
            if (onBackPressedDispatcherOwnerLIZ == null) {
                Object baseContext = (Context) composerImplLJIJJLI.LJIILLIIL(AndroidCompositionLocals_androidKt.LIZIZ);
                while (true) {
                    if (baseContext instanceof ContextWrapper) {
                        if (baseContext instanceof OnBackPressedDispatcherOwner) {
                            break;
                        }
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        Intrinsics.checkNotNullExpressionValue(baseContext, "innerContext.baseContext");
                    } else {
                        baseContext = null;
                        break;
                    }
                }
                onBackPressedDispatcherOwnerLIZ = (OnBackPressedDispatcherOwner) baseContext;
            }
            composerImplLJIJJLI.LJJJJ(false);
            if (onBackPressedDispatcherOwnerLIZ != null) {
                final OnBackPressedDispatcher onBackPressedDispatcher = onBackPressedDispatcherOwnerLIZ.getOnBackPressedDispatcher();
                composerImplLJIJJLI.LJIILJJIL(253621958);
                Object objLJII = composerImplLJIJJLI.LJII();
                C0F5S.LIZ.getClass();
                C0F5Y c0f5y = C0F5X.LIZIZ;
                if (objLJII == c0f5y) {
                    objLJII = new OnBackPressedCallback() { // from class: X.0FT4
                        @Override // androidx.activity.OnBackPressedCallback
                        public final void handleOnBackPressed() {
                            if (!anonymousClass0974LJIIJJI.getValue().invoke().booleanValue()) {
                                setEnabled(false);
                                try {
                                    onBackPressedDispatcher.onBackPressed();
                                } finally {
                                    setEnabled(true);
                                }
                            }
                            try {
                                C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.km.krouter.PlatformFeature_androidKt$SmartBackHandler$callback$1$1", "com_bytedance_kmp_krouter_PlatformFeature_androidKt$SmartBackHandler$callback$1$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(true);
                        }
                    };
                    composerImplLJIJJLI.LJIILIIL(objLJII);
                }
                C0FT4 c0ft4 = (C0FT4) objLJII;
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJIILJJIL(253639780);
                boolean zLIZLLL = composerImplLJIJJLI.LIZLLL(onBackPressedDispatcher) | composerImplLJIJJLI.LIZLLL(lifecycleOwner);
                Object objLJII2 = composerImplLJIJJLI.LJII();
                if (zLIZLLL || objLJII2 == c0f5y) {
                    objLJII2 = new ALambdaS231S0300000_8(onBackPressedDispatcher, lifecycleOwner, c0ft4, 13);
                    composerImplLJIJJLI.LJIILIIL(objLJII2);
                }
                composerImplLJIJJLI.LJJJJ(false);
                C385290Ewu.LIZ(lifecycleOwner, onBackPressedDispatcher, (Function1) objLJII2, composerImplLJIJJLI);
            } else {
                "No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString();
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(onBack, (Function0<Boolean>) i, 10);
        }
    }
}
