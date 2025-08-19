package com.ss.android.ugc.aweme.shortvideo.shootmode.text;

import X.AbstractC2274651Dts;
import X.AbstractC682460Qj3;
import X.AbstractC687310Qqs;
import X.C0R23;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C687530QrE;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC682130QiW;
import X.InterfaceC684770Qmm;
import X.InterfaceC685800QoR;
import X.InterfaceC686030Qoo;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688340QsX;
import X.InterfaceC688380Qsb;
import X.InterfaceC688630Qt0;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.servicimpl.TextEnterExitAction;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemId;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class TextShootModeComponent extends BaseShootModeComponent<InterfaceC686030Qoo> implements InterfaceC686030Qoo {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer c;
    public final AbstractC2274651Dts d;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12545m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.e;
    }

    public final AbstractC687310Qqs u0() {
        return (AbstractC687310Qqs) this.o.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextShootModeComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TextShootModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TextShootModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TextShootModeComponent.class, "filterModule", "getFilterModule()Lcom/bytedance/creativex/recorder/filter/api/FilterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TextShootModeComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TextShootModeComponent.class, "textApiComponent", "getTextApiComponent()Lcom/ss/android/ugc/aweme/text/TextApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(TextShootModeComponent.class, "dockerApi", "getDockerApi()Lcom/ss/android/ugc/gamora/recorder/dockbar/DockBarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC688340QsX.class, new ALambdaS900S0100000_16(this, 655));
        whenReady(this, InterfaceC685800QoR.class, new ALambdaS900S0100000_16(this, 654));
        Object objLJII = this.c.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC684770Qmm interfaceC684770Qmm = (InterfaceC684770Qmm) ((InterfaceC419010GOi) objLJII).B41(InterfaceC684770Qmm.class);
        if (interfaceC684770Qmm != null) {
            interfaceC684770Qmm.TM0(new AbstractC682460Qj3<RecordDockBarSlotItemId>() { // from class: X.0QsU
                @Override // X.AbstractC682460Qj3
                public final boolean LIZ(RecordDockBarSlotItemId params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (((C688360QsZ) this.LIZIZ.n.getValue()).i) {
                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "DualCamera", "TextBottomTabModule can not open albumPage when originTextScene is showing");
                        return true;
                    }
                    ToolsLogUtil.i(C1339120kqJ.LIZIZ, "DualCamera", "TextBottomTabModule open albumPage is not in transaction");
                    return false;
                }
            });
        }
        InterfaceC688380Qsb interfaceC688380Qsb = (InterfaceC688380Qsb) this.l.getValue(this, q[6]);
        if (interfaceC688380Qsb != null) {
            interfaceC688380Qsb.Ds0(new InterfaceC682130QiW() { // from class: X.0QsW
                @Override // X.InterfaceC682130QiW
                public final boolean intercept() {
                    if (((C688360QsZ) this.LIZ.n.getValue()).i) {
                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "DualCamera", "TextBottomTabModule can not open albumPage when originTextScene is showing");
                        return true;
                    }
                    ToolsLogUtil.i(C1339120kqJ.LIZIZ, "DualCamera", "TextBottomTabModule open albumPage is not in transaction");
                    return false;
                }
            });
        }
    }

    @Override // X.InterfaceC687500QrB
    public final void LLLZIIL(C687530QrE switchEvent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        ((TextEnterExitAction) this.f12545m.getValue()).LIZ();
        LIZ(true);
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        ((TextEnterExitAction) this.f12545m.getValue()).LIZIZ();
        LIZ(false);
    }

    public final void LIZ(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.d.isAdded(u0())) {
                this.d.add(R.id.von, u0(), "TextRecorderScene");
                u0().show();
                return;
            } else {
                this.d.show(u0());
                u0().show();
                return;
            }
        }
        if (!this.d.isAdded(u0())) {
            return;
        }
        this.d.hide(u0());
        u0().hide();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextShootModeComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, CameraShootMode shootMode, Function2 registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = parentScene;
        this.e = registerShootMode;
        this.f = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0R23.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC688340QsX.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC688380Qsb.class);
        this.f12545m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 695));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 694));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 697));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 696));
    }
}
