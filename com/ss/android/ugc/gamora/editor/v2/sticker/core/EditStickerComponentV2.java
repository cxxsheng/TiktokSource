package com.ss.android.ugc.gamora.editor.v2.sticker.core;

import X.AbstractC2274651Dts;
import X.C2268221DjV;
import X.C732860Si9;
import X.C743850Szs;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.sticker.info.MobClickUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerComponentV2;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditStickerComponentV2 extends UiComponent<EditStickerViewModelV2> implements InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Function1<C732860Si9, Unit> j;
    public final C732860Si9 k;
    public final Function1<Lifecycle, EditStickerViewModelV2> l;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f13916m;
    public final Lazy n;
    public final String o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.o;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditStickerViewModelV2> x0() {
        return this.l;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        D0(new Runnable() { // from class: X.0Sqm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EditStickerComponentV2 editStickerComponentV2 = this.a;
                editStickerComponentV2.h.hide((Scene) editStickerComponentV2.n.getValue());
            }
        }, "uiOff");
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        C743850Szs.LIZJ.LJIIJJI("EditStickerComponentV2", "component uiOn");
        D0(new Runnable() { // from class: X.0Sql
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EditStickerComponentV2 editStickerComponentV2 = this.a;
                if (!editStickerComponentV2.h.isShowing((Scene) editStickerComponentV2.n.getValue())) {
                    C743850Szs.LIZJ.LJIIJJI("EditStickerComponentV2", "show when uiOn");
                    EditStickerComponentV2 editStickerComponentV22 = this.a;
                    editStickerComponentV22.h.show((Scene) editStickerComponentV22.n.getValue());
                }
            }
        }, "uiOn show");
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C2268221DjV.LIZ().LJIIZILJ().LJJIJIL();
        MobClickUtils.LIZ();
    }

    public final void D0(Runnable runnable, String str) {
        try {
            runnable.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.v2.st.co.edi29", "exeope1saf1", "java/lang/Throwable", ProfileManager.VERSION);
            CreativeMonitorExperiment.LIZLLL(null, 1, "EditStickerComponentV2.kt: 重复注册异常, from=" + str + ", parentScene=" + this.h + ", message=" + th.getMessage());
            this.f13916m.post(new Runnable() { // from class: X.0Sqn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    throw th;
                }
            });
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EditStickerComponentV2(ObjectContainer diContainer, AbstractC2274651Dts parentScene, int i, Function1<? super C732860Si9, Unit> config) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = config;
        C732860Si9 c732860Si9 = new C732860Si9(0);
        config.invoke(c732860Si9);
        this.k = c732860Si9;
        this.l = new ALambdaS901S0100000_17(this, 896);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EditStickerComponentV2_<init>_mHandler");
        this.f13916m = transmitHandler;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1066));
        this.o = "EditStickerComponentV2";
    }
}
