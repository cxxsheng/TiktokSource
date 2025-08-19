package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.AbstractC197518129p;
import X.AnonymousClass1268;
import X.AnonymousClass1290;
import X.AnonymousClass1292;
import X.C0PLD;
import X.C0X5S;
import X.C123Y;
import X.C126B;
import X.C126C;
import X.C127V;
import X.C12AE;
import X.C197347123a;
import X.C197460127j;
import X.C19758012Bz;
import X.C406960Fql;
import X.InterfaceC197466127p;
import X.InterfaceC197516129n;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLevel;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxDialog;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxDismissReason;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.ExciteVideoEvent;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.QueueEventType;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGInitProvider;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@CloudGameRuntimeProvider(isLazyInit = false, priority = -2147483646)
/* loaded from: classes35.dex */
public final class CGLynxDialogProvider extends C123Y implements C0X5S, C127V {
    public static final /* synthetic */ int e = 0;
    public WeakReference<C126C> b;
    public WeakReference<C126C> c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 331));

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
        LJJJJZI(true);
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C127V
    public final void LJJJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJJJLIIL(context, false);
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        LJJJJZI(false);
        LJJJJZI(true);
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
            LJJJLIIL(context, true);
        }
    }

    @Override // X.C127V
    public final void LJIILJJIL(Context context) {
        C126C c126c;
        Intrinsics.checkNotNullParameter(context, "context");
        WeakReference<C126C> weakReference = this.b;
        Context context2 = null;
        if (weakReference != null && (c126c = weakReference.get()) != null) {
            context2 = c126c.getContext();
        }
        if (Intrinsics.areEqual(C0PLD.LIZ(context2), C0PLD.LIZ(context))) {
            LJJJJZI(false);
        }
    }

    public final void LJJJJZI(boolean z) {
        C126C c126c;
        AnonymousClass1268 anonymousClass1268;
        C126C c126c2;
        AnonymousClass1268 anonymousClass12682;
        if (z) {
            WeakReference<C126C> weakReference = this.c;
            if (weakReference != null && (c126c2 = weakReference.get()) != null && (anonymousClass12682 = (AnonymousClass1268) this.d.getValue()) != null) {
                anonymousClass12682.LIZIZ(c126c2);
            }
            this.c = null;
            return;
        }
        WeakReference<C126C> weakReference2 = this.b;
        if (weakReference2 != null && (c126c = weakReference2.get()) != null && (anonymousClass1268 = (AnonymousClass1268) this.d.getValue()) != null) {
            anonymousClass1268.LIZIZ(c126c);
        }
        this.b = null;
    }

    @Override // X.C127V
    public void onExciteVideoEvent(ExciteVideoEvent exciteVideoEvent, AbstractC197518129p abstractC197518129p) {
        C197460127j.onExciteVideoEvent(this, exciteVideoEvent, abstractC197518129p);
    }

    @Override // X.C127V
    public void onQueueEvent(QueueEventType queueEventType, AnonymousClass1292 anonymousClass1292) {
        C197460127j.onQueueEvent(this, queueEventType, anonymousClass1292);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X.126K] */
    public final void LJJJLIIL(Context context, boolean z) {
        if (!C406960Fql.LIZ.getValue().booleanValue()) {
            C197347123a.LIZLLL("CGLynxDialogProvider", "cloud lynx dialog is disabled");
            return;
        }
        String str = "";
        C126C c126cLIZJ = null;
        if (z) {
            AnonymousClass1268 anonymousClass1268 = (AnonymousClass1268) this.d.getValue();
            if (anonymousClass1268 != null) {
                String value = new SettingKey<String>() { // from class: X.0zzJ
                }.getValue();
                if (value != null) {
                    str = value;
                }
                c126cLIZJ = anonymousClass1268.LIZJ(context, new C126B(str, null, false, MapsKt__MapsKt.emptyMap(), CGLynxContainerLevel.CLOUD_CONTAINER_TOP_LAYER, null, null, true, null, false, true, true, null, 4966), null);
            }
            this.c = new WeakReference<>(c126cLIZJ);
            return;
        }
        AnonymousClass1268 anonymousClass12682 = (AnonymousClass1268) this.d.getValue();
        if (anonymousClass12682 != null) {
            String value2 = new SettingKey<String>() { // from class: X.0zzJ
            }.getValue();
            if (value2 != null) {
                str = value2;
            }
            c126cLIZJ = anonymousClass12682.LIZJ(context, new C126B(str, null, false, MapsKt__MapsKt.emptyMap(), CGLynxContainerLevel.INIT_CONTAINER_TOP_LAYER, null, null, true, null, false, true, true, new AnonymousClass1290() { // from class: X.126K
                @Override // X.AnonymousClass1290
                public final void onDetach() {
                }

                @Override // X.AnonymousClass1290
                public final void onShow() {
                }

                @Override // X.AnonymousClass1290
                public final void LIZ(CGLynxDismissReason reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                }

                @Override // X.AnonymousClass1290
                public final void LIZIZ(CGLynxDialog cGLynxDialog) {
                    CGInitProvider cGInitProvider;
                    WeakReference<C12A2> weakReference;
                    C12A2 c12a2;
                    if (cGLynxDialog != null) {
                        C122J.LIZIZ(cGLynxDialog);
                    }
                    C19758012Bz c19758012Bz = this.LIZ.a;
                    if (c19758012Bz != null && (cGInitProvider = (CGInitProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGInitProvider.class))) != null && (weakReference = cGInitProvider.d) != null && (c12a2 = weakReference.get()) != null) {
                        c12a2.D();
                    }
                }
            }, 870), null);
        }
        this.b = new WeakReference<>(c126cLIZJ);
    }

    public final void LJJJLL(boolean z, boolean z2, final Function0<Unit> function0, final C12AE c12ae) {
        WeakReference<C126C> weakReference;
        if (!C406960Fql.LIZ.getValue().booleanValue()) {
            C197347123a.LIZLLL("CGLynxDialogProvider", "cloud lynx dialog is disabled");
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (!z2) {
            C197347123a.LIZLLL("CGLynxDialogProvider", "don't need  switch to  cloud lynx dialog");
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (!z ? (weakReference = this.b) != null : (weakReference = this.c) != null) {
            C126C c126c = weakReference.get();
            if (c126c != null) {
                if (c12ae != null) {
                    c12ae.LIZ();
                }
                c126c.LIZ(new InterfaceC197516129n() { // from class: X.128A
                    @Override // X.InterfaceC197516129n
                    public final String getTag() {
                        return null;
                    }

                    @Override // X.InterfaceC197516129n
                    public final void onLoadSuccess() {
                        C12AE c12ae2 = c12ae;
                        if (c12ae2 != null) {
                            c12ae2.LIZIZ();
                        }
                    }

                    @Override // X.InterfaceC197516129n
                    public final void LIZIZ(Integer num, String str) {
                        C12AE c12ae2 = c12ae;
                        if (c12ae2 != null) {
                            c12ae2.LIZIZ();
                        }
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
                return;
            }
        }
        C197347123a.LIZLLL("CGLynxDialogProvider", "cloud lynx dialog is null");
        if (function0 != null) {
            function0.invoke();
        }
    }
}
