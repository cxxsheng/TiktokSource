package com.bytedance.android.xr.mvp.presenter.impl;

import X.AbstractC1816050xFY;
import X.AbstractC1816060xFZ;
import X.C1814820xDZ;
import X.C1816080xFb;
import X.C1822620xQ9;
import X.InterfaceC1814730xDQ;
import X.InterfaceC1816140xFh;
import X.InterfaceC1816260xFt;
import X.InterfaceC969410bE0;
import android.hardware.SensorEvent;
import android.os.PowerManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.xrsdk_api.business.IRtcEffectPanelInterface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class AbsBaseAVCallPresenter<V extends InterfaceC969410bE0<?>> extends AbstractC1816060xFZ<V> implements InterfaceC1816260xFt {
    public PowerManager.WakeLock c;
    public int d;
    public XrRoomInfo e;
    public final C1816080xFb f;
    public final Lazy g;

    public void LJ(boolean z) {
    }

    public abstract InterfaceC1814730xDQ LJIIIIZZ();

    public abstract C1814820xDZ LJIIIZ();

    @Override // X.InterfaceC1818240xJ5
    public final void LJIJ() {
    }

    public void LJJI(int i, int i2, Boolean bool, boolean z) {
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJJIFFI() {
    }

    @Override // X.AbstractC1816060xFZ, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        new Object() { // from class: X.0xFd
        };
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LIZJ() {
        C1822620xQ9.LIZLLL(new Function0<Unit>(this) { // from class: com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter$onEffectInitFinish$1
            public final /* synthetic */ AbsBaseAVCallPresenter<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC1814730xDQ interfaceC1814730xDQLJIIIIZZ = this.this$0.LJIIIIZZ();
                if (interfaceC1814730xDQLJIIIIZZ != null) {
                    interfaceC1814730xDQLJIIIIZZ.LIZJ();
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJI() {
        C1822620xQ9.LIZLLL(new ALambdaS867S0100000_36(this, 208));
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJIIL() {
        C1822620xQ9.LIZLLL(new Function0<Unit>(this) { // from class: com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter$updateOnTheCallState$1
            public final /* synthetic */ AbsBaseAVCallPresenter<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC1814730xDQ interfaceC1814730xDQLJIIIIZZ = this.this$0.LJIIIIZZ();
                if (interfaceC1814730xDQLJIIIIZZ != null) {
                    interfaceC1814730xDQLJIIIIZZ.LJIIL();
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJJIIJZLJL() {
        C1822620xQ9.LIZLLL(new Function0<Unit>(this) { // from class: com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter$updateOnCallingState$1
            public final /* synthetic */ AbsBaseAVCallPresenter<V> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC1814730xDQ interfaceC1814730xDQLJIIIIZZ = this.this$0.LJIIIIZZ();
                if (interfaceC1814730xDQLJIIIIZZ != null) {
                    interfaceC1814730xDQLJIIIIZZ.LIZIZ();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIIJ() {
        PowerManager.WakeLock wakeLock = this.c;
        if (wakeLock != null && wakeLock.isHeld()) {
            PowerManager.WakeLock wakeLock2 = this.c;
            if (wakeLock2 != null) {
                wakeLock2.setReferenceCounted(false);
            }
            PowerManager.WakeLock wakeLock3 = this.c;
            if (wakeLock3 != null) {
                wakeLock3.release();
            }
            this.c = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0xFb] */
    public AbsBaseAVCallPresenter(AvCallViewDelegate view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = -1;
        this.f = new InterfaceC1816140xFh(this) { // from class: X.0xFb
            public final /* synthetic */ AbsBaseAVCallPresenter<InterfaceC969410bE0<?>> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1816140xFh
            public final void LIZ(boolean z, boolean z2, SensorEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (z2 && !z) {
                    AbsBaseAVCallPresenter<InterfaceC969410bE0<?>> absBaseAVCallPresenter = this.LIZ;
                    if (absBaseAVCallPresenter.c == null || (!r0.isHeld())) {
                        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                        SystemInteractManager systemInteractManagerLIZ = C1812620xA1.LIZ();
                        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemInteractManagerLIZ.LIZ.getValue()).newWakeLock(32, systemInteractManagerLIZ.LJFF);
                        Intrinsics.checkNotNullExpressionValue(wakeLockNewWakeLock, "newWakeLock(...)");
                        absBaseAVCallPresenter.c = wakeLockNewWakeLock;
                        wakeLockNewWakeLock.acquire(600000L);
                        return;
                    }
                    return;
                }
                this.LIZ.LJIIJ();
            }
        };
        this.g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<Runnable>(this) { // from class: com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter$finishActivityJob$2
            public final /* synthetic */ AbsBaseAVCallPresenter<InterfaceC969410bE0<?>> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Runnable invoke() {
                final AbsBaseAVCallPresenter<InterfaceC969410bE0<?>> absBaseAVCallPresenter = this.this$0;
                return new Runnable() { // from class: X.0xFa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("finishActivityJob ");
                        sb.append(absBaseAVCallPresenter.LJIIIIZZ());
                        sb.append(" start");
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AbsBaseAvCallPresenter", StringBuilderCache.release(sb), 1);
                        InterfaceC1814730xDQ interfaceC1814730xDQLJIIIIZZ = absBaseAVCallPresenter.LJIIIIZZ();
                        if (interfaceC1814730xDQLJIIIIZZ != null) {
                            interfaceC1814730xDQLJIIIIZZ.LJIJJ();
                        }
                    }
                };
            }
        });
    }

    public final void LIZIZ(List<String> paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        C1814820xDZ c1814820xDZLJIIIZ = LJIIIZ();
        if (c1814820xDZLJIIIZ != null) {
            c1814820xDZLJIIIZ.LIZ((String[]) paths.toArray(new String[0]));
        }
    }

    public final void LJII(List<String> paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        C1814820xDZ c1814820xDZLJIIIZ = LJIIIZ();
        if (c1814820xDZLJIIIZ != null) {
            c1814820xDZLJIIIZ.LIZIZ(((ArrayList) paths).size(), (String[]) paths.toArray(new String[0]));
        }
    }

    public void LJFF(UpdateAction updateAction, long j) {
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJJIIJ(Function0 function0, boolean z, boolean z2) {
        ((AbstractC1816050xFY) this).LJIIJJI(function0, z, z2);
        IRtcEffectPanelInterface iRtcEffectPanelInterface = (IRtcEffectPanelInterface) ServiceManager.get().getService(IRtcEffectPanelInterface.class);
        if (iRtcEffectPanelInterface != null) {
            iRtcEffectPanelInterface.cleanStickerData();
        }
    }
}
