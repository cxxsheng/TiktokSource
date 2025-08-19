package com.ss.android.ugc.aweme.shortvideo.ui.camera;

import X.C0RAX;
import X.C0RQX;
import X.C1339120kqJ;
import X.C418540GMn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C687710QrW;
import X.C691510Qxe;
import X.C695600RAd;
import X.C699860RQn;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC691100Qwz;
import X.InterfaceC704500RdV;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoFixMultiSwitch;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoSwitchByTiming;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHdPhotoIsoThreshold;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHdPhotoPreviewISO;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdBlockEffect;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdNotSupportEffectType;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.TakePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class TakePhotoModeComponent extends LogicComponent<InterfaceC691100Qwz> implements InterfaceC691100Qwz, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public boolean b;
    public TakePhotoMode c;
    public boolean d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC691100Qwz
    public final boolean hW0() {
        return this.b;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, h[0]);
    }

    public final InterfaceC690560Qw7 s0() {
        return (InterfaceC690560Qw7) this.f.getValue(this, h[1]);
    }

    @Override // X.InterfaceC691100Qwz
    public final TakePhotoMode Jd0() {
        return C695600RAd.LIZLLL(s0().getCameraFacing(), C695600RAd.LIZIZ(getShortVideoContext()));
    }

    @Override // X.InterfaceC691100Qwz
    public final void wG() {
        boolean z;
        if (!ToolsRecordHDPhotoSwitchByTiming.LIZ()) {
            return;
        }
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TakePhotoModeComponent", "switchCameraByTakePhotoMode before switchCamera");
        if (this.c == TakePhotoMode.TAKE_PHOTO_HD) {
            z = true;
        } else {
            z = false;
        }
        t0(z);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TakePhotoModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TakePhotoModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TakePhotoModeComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC691100Qwz
    public final boolean H41() {
        boolean z;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) findReadyComponent(this, InterfaceC689590QuY.class);
        if (interfaceC689590QuY != null) {
            String strP1 = interfaceC689590QuY.P1();
            FamiliarRecordPageUtil.LIZJ.getClass();
            String str = FamiliarRecordPageUtil.LIZLLL;
            boolean zAreEqual = Intrinsics.areEqual(strP1, str);
            if (interfaceC689590QuY.ck() || zAreEqual) {
                if ((Intrinsics.areEqual(str, interfaceC689590QuY.t8()) || zAreEqual) && C687710QrW.LIZ(getShortVideoContext())) {
                    return true;
                }
                return false;
            }
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) findReadyComponent(this, InterfaceC687510QrC.class);
        if (interfaceC687510QrC != null) {
            if (interfaceC687510QrC.d2() == CameraShootMode.SHOOT_MODE_PHOTO) {
                z = true;
            } else {
                z = false;
            }
            if (interfaceC687510QrC.Oc0(null) || z) {
                String uiTag = interfaceC687510QrC.d2().getUiTag();
                FamiliarRecordPageUtil.LIZJ.getClass();
                if ((Intrinsics.areEqual(FamiliarRecordPageUtil.LIZLLL, uiTag) || z) && C687710QrW.LIZ(getShortVideoContext())) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r4 = this;
            super.onCreate()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoSwitchByShootMode.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2e
            X.0Qw7 r0 = r4.s0()
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService r0 = r0.l0()
            io.reactivex.Observable r3 = r0.observeSessionContextChangeEvent()
            kotlin.jvm.internal.ALambdaS900S0100000_16 r2 = new kotlin.jvm.internal.ALambdaS900S0100000_16
            r0 = 720(0x2d0, float:1.009E-42)
            r2.<init>(r4, r0)
            Y.AConsumerS103S0100000_16 r1 = new Y.AConsumerS103S0100000_16
            r0 = 44
            r1.<init>(r2, r0)
            r3.subscribe(r1)
        L2e:
            boolean r0 = com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoSizeOpti.LIZ()
            if (r0 == 0) goto L46
            X.0Qw7 r0 = r4.s0()
            X.0R5y r2 = r0.rK0()
            Y.AObjectS286S0100000_16 r1 = new Y.AObjectS286S0100000_16
            r0 = 284(0x11c, float:3.98E-43)
            r1.<init>(r4, r0)
            r2.observe(r4, r1)
        L46:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoFixMultiSwitch.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6f
            X.0Qw7 r0 = r4.s0()
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService r0 = r0.l0()
            com.ss.android.ugc.asve.recorder.camera.ICameraController r0 = r0.getCameraController()
            com.ss.android.vesdk.VECameraSettings r0 = r0.LLLIILIL()
            if (r0 == 0) goto L70
            boolean r1 = r0.isEnableTakePicture4VideoMode()
            r0 = 1
            if (r1 != r0) goto L70
        L6d:
            r4.d = r0
        L6f:
            return
        L70:
            r0 = 0
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.camera.TakePhotoModeComponent.onCreate():void");
    }

    @Override // X.InterfaceC691100Qwz
    public final boolean WO() {
        boolean z;
        Effect currentEffect;
        boolean z2 = true;
        if (this.c == TakePhotoMode.TAKE_PHOTO_HD) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TakePhotoModeComponent", "is useTakePhotoHDConsiderEffect: switch not open");
            return false;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class);
        if (interfaceC688630Qt0 != null) {
            currentEffect = interfaceC688630Qt0.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        if (((Boolean) ToolsRecordTakePhotoHdBlockEffect.LIZ.getValue()).booleanValue()) {
            if (currentEffect != null) {
                ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TakePhotoModeComponent", "is useTakePhotoHDConsiderEffect: effect block exp");
                return false;
            }
        } else if (currentEffect != null) {
            if (C418540GMn.LJIIJ(currentEffect) == null && !C0RQX.LJJIJLIJ(currentEffect) && !C0RQX.LJIILL(currentEffect) && !C0RQX.LJJIII(currentEffect) && !C0RQX.LJIIIZ(currentEffect) && !C0RQX.LJIIJJI(currentEffect) && !C699860RQn.LJIIJJI(currentEffect)) {
                new C0RAX(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
                C0RAX c0rax = (C0RAX) ToolsRecordTakePhotoHdNotSupportEffectType.LIZIZ.getValue();
                List<String> listLIZIZ = c0rax.LIZIZ();
                if (listLIZIZ == null || !listLIZIZ.contains(currentEffect.getEffectId())) {
                    List<String> listLIZJ = c0rax.LIZJ();
                    if (listLIZJ != null) {
                        Iterator<String> it = listLIZJ.iterator();
                        while (it.hasNext()) {
                            if (C699860RQn.LJIIZILJ(currentEffect.getLabels(), it.next())) {
                                break;
                            }
                        }
                    }
                    List<String> listLJI = c0rax.LJI();
                    if (listLJI != null) {
                        Iterator<String> it2 = listLJI.iterator();
                        while (it2.hasNext()) {
                            if (currentEffect.getTypes().contains(it2.next())) {
                                break;
                            }
                        }
                    }
                    List<String> listLJFF = c0rax.LJFF();
                    if (listLJFF != null) {
                        for (String str : listLJFF) {
                            List<String> tags = currentEffect.getTags();
                            if (tags != null && tags.contains(str)) {
                                break;
                            }
                        }
                    }
                    List<String> listLIZLLL = c0rax.LIZLLL();
                    if (listLIZLLL != null) {
                        for (String str2 : listLIZLLL) {
                            String modelNames = currentEffect.getModelNames();
                            if (modelNames != null && StringsKt__StringsKt.contains$default((CharSequence) modelNames, (CharSequence) str2, false, 2, (Object) null)) {
                                break;
                            }
                        }
                    }
                    List<String> listLIZ = c0rax.LIZ();
                    if (listLIZ != null) {
                        for (String str3 : listLIZ) {
                            String extra = currentEffect.getExtra();
                            if (extra != null && StringsKt__StringsKt.contains$default((CharSequence) extra, (CharSequence) str3, false, 2, (Object) null)) {
                                break;
                            }
                        }
                    }
                    List<String> listLJ = c0rax.LJ();
                    if (listLJ != null) {
                        Iterator<String> it3 = listLJ.iterator();
                        while (it3.hasNext()) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) currentEffect.getSdk_extra(), (CharSequence) it3.next(), false, 2, (Object) null)) {
                            }
                        }
                    }
                }
                ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TakePhotoModeComponent", "is useTakePhotoHDConsiderEffect: effect not support");
                return false;
            }
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TakePhotoModeComponent", "is useTakePhotoHDConsiderEffect: ai effect not support");
            return false;
        }
        if (((Boolean) ToolsRecordHdPhotoPreviewISO.LIZ.getValue()).booleanValue()) {
            int iLLJJJJLIIL = s0().l0().getCameraController().LLJJJJLIIL();
            if (1 > iLLJJJJLIIL || iLLJJJJLIIL > ((Number) ToolsRecordHdPhotoIsoThreshold.LIZ.getValue()).intValue()) {
                z2 = false;
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is useTakePhotoHDConsiderEffect: inISOThreshold: ");
            sb.append(z2);
            sb.append(", isoValue: ");
            sb.append(iLLJJJJLIIL);
            ToolsLogUtil.i(c1339120kqJ, "TakePhotoModeComponent", StringBuilderCache.release(sb));
        }
        return z2;
    }

    @Override // X.InterfaceC691100Qwz
    public final void bj1(boolean z) {
        this.b = z;
    }

    public TakePhotoModeComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = TakePhotoMode.TAKE_PHOTO_FAST;
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
    }

    @Override // X.InterfaceC691100Qwz
    public final void iG(TakePhotoMode photoMode) {
        Intrinsics.checkNotNullParameter(photoMode, "photoMode");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updataPhotoMode: ");
        sb.append(photoMode);
        ToolsLogUtil.i(c1339120kqJ, "TakePhotoModeComponent", StringBuilderCache.release(sb));
        this.c = photoMode;
        int i = C691510Qxe.LIZ[photoMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                getShortVideoContext().P6 = false;
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        getShortVideoContext().P6 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0RAY] */
    public final void t0(boolean z) {
        if (((Boolean) ToolsRecordHDPhotoFixMultiSwitch.LIZ.getValue()).booleanValue() && this.d == z) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePhotoHDSetting ignore update lastSwitchPhotoHDMode:");
            sb.append(this.d);
            sb.append(", takePhotoHD:");
            sb.append(z);
            sb.append(", force:");
            sb.append(false);
            ToolsLogUtil.i(c1339120kqJ, "TakePhotoModeComponent", StringBuilderCache.release(sb));
            return;
        }
        this.d = z;
        s0().l0().getCameraController().LLLFFI(new ALambdaS26S0010000_16(z, 48));
        s0().l0().getCameraController().LLJ(new InterfaceC704500RdV() { // from class: X.0RAY
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updatePhotoHDSetting switchCamera onOpenSuccess cameraType:");
                sb2.append(i);
                ToolsLogUtil.i(c1339120kqJ2, "TakePhotoModeComponent", StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str) {
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updatePhotoHDSetting switchCamera onOpenFail cameraType:");
                sb2.append(i);
                sb2.append(", errorCode:");
                sb2.append(i2);
                sb2.append(", info:");
                sb2.append(str);
                ToolsLogUtil.i(c1339120kqJ2, "TakePhotoModeComponent", StringBuilderCache.release(sb2));
            }
        }, null);
    }
}
