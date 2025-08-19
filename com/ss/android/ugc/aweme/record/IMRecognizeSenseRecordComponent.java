package com.ss.android.ugc.aweme.record;

import X.AbstractC2274651Dts;
import X.C0QP8;
import X.C0R1H;
import X.C680160QfL;
import X.C680170QfM;
import X.C694950R7q;
import X.C701330RWe;
import X.C703930Rca;
import X.C706770RhA;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC681950QiE;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.FacialGuessShootInfo;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.lens.VELumaDetectParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS28S0100001_16;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class IMRecognizeSenseRecordComponent extends LogicComponent<C0QP8> implements C0QP8, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final IMRecognizeSenseRecordComponent c;
    public final C680160QfL d;
    public final ShortVideoContext e;
    public final Lazy f;
    public DuxTextView g;
    public DuxTextView h;
    public final Lazy i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IMRecognizeSenseRecordComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        IMRecognizeSenseEntryData recognizeSenseData;
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0;
        IEffectController effectController;
        FrameLayout.LayoutParams layoutParams;
        C703930Rca c703930RcaOf1;
        super.onCreate();
        try {
            View viewInflate = LayoutInflater.from(this.a.getActivity()).inflate(R.layout.__res_0x7f0d20a4, (ViewGroup) null);
            InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) this.d.getValue(this, j[0]);
            if (interfaceC687550QrG != null && (c703930RcaOf1 = interfaceC687550QrG.Of1()) != null) {
                Intrinsics.checkNotNull(viewInflate);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams2.gravity = 17;
                layoutParams2.topMargin = C706770RhA.LJIILIIL(this.a.getActivity());
                layoutParams2.bottomMargin = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null);
                C694950R7q.LIZ(c703930RcaOf1, viewInflate, layoutParams2);
            }
            ViewGroup.MarginLayoutParams marginLayoutParamsLJIILIIL = AVScreenAdaptPresenter.LIZ.LJIILIIL(9, 16, null);
            ViewGroup.LayoutParams layoutParams3 = viewInflate.getLayoutParams();
            if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams3;
                if (layoutParams != null) {
                    layoutParams.width = marginLayoutParamsLJIILIIL.width;
                    layoutParams.height = marginLayoutParamsLJIILIIL.height;
                }
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
            this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0q5_res_0x7f0aae15);
            this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zgw);
            DuxTextView duxTextView = this.g;
            if (duxTextView != null) {
                duxTextView.setText(((FacialGuessShootInfo) this.i.getValue()).getShootPageNormalTitle());
            }
            DuxTextView duxTextView2 = this.h;
            if (duxTextView2 != null) {
                duxTextView2.setText(((FacialGuessShootInfo) this.i.getValue()).getShootPageSubTitle());
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewInflate.getContext(), R.color.__res_0x7f061b8a);
            DuxTextView duxTextView3 = this.g;
            if (duxTextView3 != null) {
                duxTextView3.setShadowLayer(8.0f, 0.0f, 1.0f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            DuxTextView duxTextView4 = this.h;
            if (duxTextView4 != null) {
                duxTextView4.setShadowLayer(8.0f, 0.0f, 1.0f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec.imr16", "s", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMRecognizeSenseRecordComponent show error ");
            sb.append(e);
            IMRecognizeSenseLogger.LIZ(StringBuilderCache.release(sb));
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS843S0100000_12(this, 291));
        VERecorder.VERecorderLensCallback vERecorderLensCallback = new VERecorder.VERecorderLensCallback() { // from class: com.ss.android.ugc.aweme.record.IMRecognizeSenseRecordComponent$detectLuma$callback$1
            @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
            public final void onError(int i, int i2, String str) {
            }

            @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
            public final void onInfo(int i, int i2, int i3, String str) {
            }

            @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
            public final void onSuccess(int i, float f, int i2) {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS28S0100001_16(f, this.LIZ, 1));
            }
        };
        VELumaDetectParams vELumaDetectParams = new VELumaDetectParams();
        vELumaDetectParams.algorithmFlag = 27;
        vELumaDetectParams.detectFrames = 0;
        C0R1H c0r1h = (C0R1H) this.d.getValue(this, j[0]);
        if (c0r1h != null && (iCaptureSessionProtoServiceL0 = c0r1h.l0()) != null && (effectController = iCaptureSessionProtoServiceL0.getEffectController()) != null) {
            effectController.setLensParams(vELumaDetectParams, vERecorderLensCallback);
        }
        InfiniIMShareModel infiniIMShareModelLJIIJJI = C701330RWe.LJIIJJI(this.e);
        if (infiniIMShareModelLJIIJJI != null && (recognizeSenseData = infiniIMShareModelLJIIJJI.getRecognizeSenseData()) != null) {
            whenReady(this, InterfaceC692890Qzs.class, new ALambdaS485S0200000_12(this, recognizeSenseData, 261));
            whenReady(this, InterfaceC681950QiE.class, new ALambdaS900S0100000_16(recognizeSenseData, 350));
        }
        IMRecognizeSenseLogger.LJFF("open_camera", "", "", null, null, null, null, 120);
    }

    public IMRecognizeSenseRecordComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.c = this;
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC687550QrG.class);
        this.e = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 408));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(567));
    }
}
