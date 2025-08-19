package com.ss.android.ugc.gamora.recorder.dockbar.v3;

import X.AbstractC2274651Dts;
import X.AbstractC682440Qj1;
import X.C0R04;
import X.C0R0N;
import X.C0R0O;
import X.C0R0T;
import X.C0RBW;
import X.C0RBX;
import X.C0RQX;
import X.C680160QfL;
import X.C680170QfM;
import X.C687490QrA;
import X.C687760Qrb;
import X.C692300Qyv;
import X.C694510R5y;
import X.C701330RWe;
import X.C817760Vvn;
import X.InterfaceC419010GOi;
import X.InterfaceC684500QmL;
import X.InterfaceC684770Qmm;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import X.InterfaceC695870RBe;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aigc.AIGCSyncEffectRecordState;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyAIGCEffectState;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyAIGCSyncEffectState;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordDockBarHandsFreeSlotItem extends AbstractC682440Qj1 implements RecordDockBarSlotItemStyle.SingleSlotItemStyle {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts c;
    public final ObjectContainer d;
    public final C680160QfL e;
    public final C680160QfL f;
    public SimpleDraweeView g;
    public ViewGroup h;
    public boolean i;

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZJ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final void LJFF(DuxTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
    }

    @Override // X.AbstractC682440Qj1
    public final RecordDockBarSlotItemStyle LJI() {
        return this;
    }

    @Override // X.AbstractC682440Qj1
    public final RecordDockBarSlotItemId LJIIJJI() {
        return RecordDockBarSlotItemId.HANDS_FREE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final RecordDockBarSlotItemStyle.LOCATION getLocation() {
        return RecordDockBarSlotItemStyle.LOCATION.LEFT;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE getSize() {
        return RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.LARGE_56_56;
    }

    public final ShortVideoContext LJIILIIL() {
        return (ShortVideoContext) this.e.getValue(this, j[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordDockBarHandsFreeSlotItem.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordDockBarHandsFreeSlotItem.class, "dockBarSlotApiComponent", "getDockBarSlotApiComponent()Lcom/ss/android/ugc/gamora/recorder/dockbar/v3/RecordDockBarSlotApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.AbstractC682500Qj7
    public final void onCreate() {
        Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1269));
        Object objLJII2 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(C0RBX.class, new ALambdaS900S0100000_16(this, 1270));
        Object objLJII3 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII3).IE0(InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 1271));
        Object objLJII4 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII4).IE0(C0R04.class, new ALambdaS900S0100000_16(this, 1272));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC682440Qj1
    public final boolean LJIIL() {
        String strP1;
        CameraShootMode cameraShootModeD2;
        boolean z;
        boolean z2;
        C0R0T c0r0t;
        C692300Qyv c692300QyvIsRecording;
        ShortVideoContext shortVideoContextLJIILIIL;
        MutableLiveData mutableLiveDataYt;
        Effect currentEffect;
        C0R0N c0r0n;
        C694510R5y c694510R5yP2;
        T tLIZLLL;
        C692300Qyv c692300QyvIsRecording2;
        C0R0O c0r0o;
        C694510R5y c694510R5yP22;
        T tLIZLLL2;
        C692300Qyv c692300QyvIsRecording3;
        InterfaceC695870RBe interfaceC695870RBe;
        C694510R5y c694510R5yP23;
        T tLIZLLL3;
        C692300Qyv c692300QyvIsRecording4;
        MutableLiveData mutableLiveDataJC;
        C694510R5y c694510R5yGp;
        Effect currentEffect2 = null;
        Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
        Object objLJII2 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC689590QuY.class);
        Object objLJII3 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) ((InterfaceC419010GOi) objLJII3).B41(InterfaceC687510QrC.class);
        Object objLJII4 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0R04 c0r04 = (C0R04) ((InterfaceC419010GOi) objLJII4).B41(C0R04.class);
        if (interfaceC689590QuY == null || (strP1 = interfaceC689590QuY.P1()) == null) {
            strP1 = "";
        }
        if (interfaceC689590QuY != null) {
            if (C687760Qrb.LJ(strP1) || C687760Qrb.LIZLLL(strP1) || (interfaceC689590QuY.l11() && C701330RWe.LJJLI(LJIILIIL()))) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (interfaceC687510QrC != null) {
                if (!interfaceC687510QrC.V91(null)) {
                    cameraShootModeD2 = interfaceC687510QrC.d2();
                }
                z = true;
            } else {
                cameraShootModeD2 = null;
            }
            if (cameraShootModeD2 != CameraShootMode.SHOOT_MODE_QUICK) {
                if (interfaceC687510QrC != null) {
                    CameraShootMode cameraShootModeD22 = interfaceC687510QrC.d2();
                    if (cameraShootModeD22 == null || !C687490QrA.LIZ(cameraShootModeD22)) {
                        if (interfaceC687510QrC.MS0()) {
                            IMProxy.get().getExperimentService().LJLIIL();
                            if (C701330RWe.LJJLI(LJIILIIL())) {
                            }
                        }
                    }
                }
                z = false;
            }
            z = true;
        }
        ShortVideoContext shortVideoContextLJIILIIL2 = LJIILIIL();
        if (shortVideoContextLJIILIIL2 != null && shortVideoContextLJIILIIL2.S5 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        Object objLJII5 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII5, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RBW c0rbw = (C0RBW) ((InterfaceC419010GOi) objLJII5).B41(C0RBW.class);
        if (interfaceC692890Qzs != null && (c694510R5yGp = interfaceC692890Qzs.Gp()) != null) {
            c0r0t = (C0R0T) c694510R5yGp.LIZLLL();
        } else {
            c0r0t = null;
        }
        if (c0r04 != null && (mutableLiveDataJC = c0r04.JC()) != null) {
            mutableLiveDataJC.getValue();
        }
        ObjectContainer objectContainer = this.d;
        if (objectContainer != null) {
            Object objLJII6 = objectContainer.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII6, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0RBX c0rbx = (C0RBX) ((InterfaceC419010GOi) objLJII6).B41(C0RBX.class);
            if (c0rbx != null) {
                Object objLJII7 = this.d.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII7, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII7).B41(InterfaceC688630Qt0.class);
                if (interfaceC688630Qt0 != null) {
                    currentEffect = interfaceC688630Qt0.getCurrentEffect();
                } else {
                    currentEffect = null;
                }
                if (!C0RQX.LJJIII(currentEffect)) {
                    C0RBX c0rbxYL = c0rbx.YL("RecordAIGCSyncStickerComponent");
                    if ((c0rbxYL instanceof InterfaceC695870RBe) && (interfaceC695870RBe = (InterfaceC695870RBe) c0rbxYL) != null && (c694510R5yP23 = interfaceC695870RBe.P2()) != null && (tLIZLLL3 = c694510R5yP23.LIZLLL()) != 0 && tLIZLLL3 != AIGCSyncEffectRecordState.DEFAULT && interfaceC692890Qzs != null && (c692300QyvIsRecording4 = interfaceC692890Qzs.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording4.getValue(), Boolean.TRUE)) {
                        return false;
                    }
                } else {
                    Object objLJII8 = this.d.LJII(null, InterfaceC419010GOi.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII8, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                    InterfaceC688630Qt0 interfaceC688630Qt02 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII8).B41(InterfaceC688630Qt0.class);
                    if (interfaceC688630Qt02 != null) {
                        currentEffect2 = interfaceC688630Qt02.getCurrentEffect();
                    }
                    if (C0RQX.LJJJ(currentEffect2)) {
                        C0RBX c0rbxYL2 = c0rbx.YL("UnifyRecordAIGCSyncEffectComponent");
                        if ((c0rbxYL2 instanceof C0R0O) && (c0r0o = (C0R0O) c0rbxYL2) != null && (c694510R5yP22 = c0r0o.P2()) != null && (tLIZLLL2 = c694510R5yP22.LIZLLL()) != 0 && tLIZLLL2 != UnifyAIGCSyncEffectState.DEFAULT && interfaceC692890Qzs != null && (c692300QyvIsRecording3 = interfaceC692890Qzs.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording3.getValue(), Boolean.TRUE)) {
                            return false;
                        }
                    } else {
                        C0RBX c0rbxYL3 = c0rbx.YL("UnifyRecordAIGCEffectComponent");
                        if ((c0rbxYL3 instanceof C0R0N) && (c0r0n = (C0R0N) c0rbxYL3) != null && (c694510R5yP2 = c0r0n.P2()) != null && (tLIZLLL = c694510R5yP2.LIZLLL()) != 0 && tLIZLLL != UnifyAIGCEffectState.DEFAULT && interfaceC692890Qzs != null && (c692300QyvIsRecording2 = interfaceC692890Qzs.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording2.getValue(), Boolean.TRUE)) {
                            return false;
                        }
                    }
                }
            }
        }
        if (z && interfaceC692890Qzs != null && (c692300QyvIsRecording = interfaceC692890Qzs.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.TRUE) && c0r0t != null && c0r0t.LIZ == 2 && !Intrinsics.areEqual(c0r0t.LIZLLL, "prop_panel") && !z2 && (shortVideoContextLJIILIIL = LJIILIIL()) != null && !shortVideoContextLJIILIIL.l6 && ((c0rbw == null || !c0rbw.OW()) && (c0r04 == null || (mutableLiveDataYt = c0r04.Yt()) == null || !Intrinsics.areEqual(mutableLiveDataYt.getValue(), Boolean.TRUE)))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final void LIZ(SimpleDraweeView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setImageResource(R.drawable.__res_0x7f080ce6);
        this.g = imageView;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZLLL(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.h = container;
        container.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f113857));
        Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(C0R04.class, new ALambdaS900S0100000_16(this, 1268));
    }

    public RecordDockBarHandsFreeSlotItem(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = parentScene;
        this.d = diContainer;
        this.e = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC684770Qmm.class);
    }
}
