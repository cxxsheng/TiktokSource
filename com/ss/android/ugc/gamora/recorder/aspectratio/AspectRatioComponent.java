package com.ss.android.ugc.gamora.recorder.aspectratio;

import X.AbstractC692340Qyz;
import X.AbstractC696340RCz;
import X.C0R66;
import X.C0RD2;
import X.C0RD4;
import X.C0RGX;
import X.C0UCM;
import X.C2317371Fga;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680560Qfz;
import X.C694510R5y;
import X.C696010RBs;
import X.C696220RCn;
import X.C696230RCo;
import X.C696330RCy;
import X.C704590Rde;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC685160QnP;
import X.InterfaceC685340Qnh;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC690730QwO;
import X.InterfaceC691960QyN;
import X.InterfaceC692890Qzs;
import X.InterfaceC696300RCv;
import X.InterfaceC700130RRo;
import X.InterfaceC703850RcS;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS286S0100000_16;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aspectratio.AspectRatioComponent;
import com.ss.android.vesdk.VESize;
import com.ss.ugc.aweme.creative.AspectRatioData;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AspectRatioComponent extends LogicComponent<InterfaceC685160QnP> implements InterfaceC685160QnP, InterfaceC680210QfQ {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13970J;
    public boolean A;
    public boolean B;
    public ICameraController C;
    public IMediaController D;
    public PreviewSize E;
    public VESize F;
    public boolean G;
    public Disposable H;
    public boolean I;
    public final ObjectContainer a;
    public final AspectRatioComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680560Qfz f;
    public final C680150QfK g;
    public final ShortVideoContext h;
    public final C680160QfL i;
    public final FragmentActivity j;
    public final MutableLiveData<Integer> k;
    public final MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<Pair<Integer, Boolean>> f13971m;
    public AbstractC696340RCz n;
    public final C696230RCo o;
    public int p;
    public int q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f13972t;
    public int u;
    public float v;
    public int w;
    public int x;
    public boolean y;
    public C696220RCn z;

    @Override // X.InterfaceC685160QnP
    public final MutableLiveData BV() {
        return this.k;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.c.getValue(this, f13970J[0]);
    }

    public final InterfaceC688630Qt0 t0() {
        return (InterfaceC688630Qt0) this.f.getValue(this, f13970J[3]);
    }

    public final void u0() {
        this.p = 0;
        this.f13972t = 0;
        this.f13971m.LJI(new Pair<>(0, Boolean.FALSE));
        this.k.setValue(Integer.valueOf(this.f13972t));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AspectRatioComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AspectRatioComponent.class, "recordControlComponent", "getRecordControlComponent()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AspectRatioComponent.class, "toolbarComponent", "getToolbarComponent()Lcom/ss/android/ugc/gamora/recorder/toolbar/refactory/ToolbarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AspectRatioComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AspectRatioComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AspectRatioComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        f13970J = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    /* JADX WARN: Type inference failed for: r0v44, types: [X.0RCn] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        boolean z;
        Object objFromJson;
        int iLIZIZ;
        InterfaceC700130RRo interfaceC700130RRoB;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        IStickerDownloader iStickerDownloaderLJIJI;
        Observable observableObserveDownloadEvent;
        InterfaceC691960QyN interfaceC691960QyNZ;
        InterfaceC696300RCv interfaceC696300RCvK6;
        super.onCreate();
        this.D = getCameraApiComponent().l0().getMediaController();
        this.C = getCameraApiComponent().l0().getCameraController();
        Gson GSON = C2317371Fga.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(GSON, "GSON");
        String stringValue = ABManager.getInstance().getStringValue(true, "ve_camera_preview_size", 31744, "");
        if (stringValue != null && stringValue.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                objFromJson = GSON.fromJson(stringValue, PreviewSize.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.asp1.asp2", "ind", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            objFromJson = null;
        }
        PreviewSize previewSize = (PreviewSize) objFromJson;
        if (previewSize != null) {
            this.E = previewSize;
        }
        int[] iArrLJIIJJI = C704590Rde.LJIIJJI();
        if (iArrLJIIJJI != null && iArrLJIIJJI.length >= 2) {
            this.F = new VESize(iArrLJIIJJI[0], iArrLJIIJJI[1]);
        }
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = f13970J;
        ((InterfaceC692890Qzs) c680150QfK.getValue(this, kPropertyArr[1])).nA().observe(this, new AObjectS286S0100000_16(this, 620));
        this.f13971m.observe(this, new AObjectS286S0100000_16(this, 621));
        this.l.observe(this, new AObjectS286S0100000_16(this, 622));
        ((InterfaceC685340Qnh) this.e.getValue(this, kPropertyArr[2])).vM().observe(this, new AObjectS286S0100000_16(this, 623));
        getCameraApiComponent().l0().getCameraController().LLLILZ(new InterfaceC703850RcS() { // from class: X.0RAe
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC703850RcS
            public final void LIZJ() {
                Integer num = (Integer) this.LIZ.getCameraApiComponent().Go().LIZLLL();
                if (num == null || num.intValue() != 0) {
                    this.LIZ.getCameraApiComponent().NM0(this.LIZ.getCameraApiComponent().i0());
                }
                AspectRatioComponent aspectRatioComponent = this.LIZ;
                aspectRatioComponent.G = true;
                Disposable disposable = aspectRatioComponent.H;
                if (disposable != null) {
                    disposable.dispose();
                }
                aspectRatioComponent.s0(false);
            }
        });
        AspectRatioData aspectRatioData = this.h.l5;
        PreviewSize previewSizeLIZ = C696330RCy.LIZ(C0RD4.LIZIZ());
        if (aspectRatioData != null) {
            iLIZIZ = aspectRatioData.getAspectRatioRatioTag();
            Pair pair = new Pair(Integer.valueOf(aspectRatioData.getAspectRatioPreviewWidth()), Integer.valueOf(aspectRatioData.getAspectRatioPreviewWidth()));
            previewSizeLIZ = new PreviewSize(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        } else if (C0RD4.LIZIZ()) {
            iLIZIZ = C696330RCy.LIZIZ("camera_aspect_ratio_index", 0);
        } else {
            iLIZIZ = 0;
        }
        this.p = iLIZIZ;
        this.v = previewSizeLIZ.getWidth() / previewSizeLIZ.getHeight();
        if (this.h.u1) {
            if (aspectRatioData == null) {
                this.p = 0;
            }
            int i = this.p;
            PreviewSize previewSize2 = this.E;
            VESize vESize = this.F;
            ICameraController iCameraController = this.C;
            if (iCameraController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraController");
                iCameraController = null;
            }
            IMediaController iMediaController = this.D;
            if (iMediaController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaController");
                iMediaController = null;
            }
            this.n = C0RGX.LIZ(i, previewSize2, vESize, iCameraController, iMediaController);
            s0(false);
        }
        this.o.LIZ(this.p);
        C696230RCo c696230RCo = this.o;
        ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(this, 1223);
        c696230RCo.getClass();
        c696230RCo.LJIIJ = aLambdaS900S0100000_16;
        InterfaceC688630Qt0 interfaceC688630Qt0T0 = t0();
        if (interfaceC688630Qt0T0 != null && (interfaceC696300RCvK6 = interfaceC688630Qt0T0.K6()) != null) {
            interfaceC696300RCvK6.LIZIZ(new ALambdaS847S0100000_16(this, 1181));
        }
        final FragmentActivity fragmentActivity = this.j;
        final ALambdaS900S0100000_16 aLambdaS900S0100000_162 = new ALambdaS900S0100000_16(this, 1224);
        this.z = new AbstractC692340Qyz(fragmentActivity, aLambdaS900S0100000_162) { // from class: X.0RCn
            @Override // X.AbstractC692340Qyz
            public final void LIZJ() {
                CreativeStyleToastFactory.LIZJ(this.LIZ, C739390Ssg.LIZJ(R.string.__res_0x7f115e89));
            }

            @Override // X.AbstractC692340Qyz
            public final boolean LIZIZ(C700680RTr request) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(request, "request");
                IMediaController iMediaController2 = this.LJFF.D;
                if (iMediaController2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaController");
                    iMediaController2 = null;
                }
                Effect effect = request.LIZ;
                Integer value = this.LJFF.k.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                return !C696010RBs.LIZ(iMediaController2, effect, iIntValue, this.LJFF.p);
            }
        };
        InterfaceC688630Qt0 interfaceC688630Qt0T02 = t0();
        if (interfaceC688630Qt0T02 != null && (interfaceC691960QyNZ = interfaceC688630Qt0T02.z()) != null) {
            C696220RCn c696220RCn = this.z;
            if (c696220RCn == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interceptor");
                c696220RCn = null;
            }
            interfaceC691960QyNZ.LIZ(c696220RCn);
        }
        InterfaceC688630Qt0 interfaceC688630Qt0T03 = t0();
        if (interfaceC688630Qt0T03 != null && (interfaceC700130RRoB = interfaceC688630Qt0T03.B()) != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRoB.LJJIJIIJIL()) != null && (iStickerDownloaderLJIJI = iStickerRepositoryLJJIJIIJIL.LJIJI()) != null && (observableObserveDownloadEvent = iStickerDownloaderLJIJI.observeDownloadEvent()) != null) {
            final ALambdaS900S0100000_16 aLambdaS900S0100000_163 = new ALambdaS900S0100000_16(this, 1225);
            Observable observableFilter = observableObserveDownloadEvent.filter(new Predicate(aLambdaS900S0100000_163) { // from class: X.0RCu
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS900S0100000_163, "function");
                    this.a = aLambdaS900S0100000_163;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null) {
                final ALambdaS900S0100000_16 aLambdaS900S0100000_164 = new ALambdaS900S0100000_16(this, 1226);
                Observable observableFilter2 = observableFilter.filter(new Predicate(aLambdaS900S0100000_164) { // from class: X.0RCu
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS900S0100000_164, "function");
                        this.a = aLambdaS900S0100000_164;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                });
                if (observableFilter2 != null) {
                    observableFilter2.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 1227), 76));
                }
            }
        }
    }

    @Override // X.InterfaceC685160QnP
    public final void enable(boolean z) {
        int i;
        int i2;
        InterfaceC700130RRo interfaceC700130RRoB;
        if (this.r == z) {
            return;
        }
        this.r = z;
        if (z) {
            IMediaController iMediaController = this.D;
            Effect currentEffect = null;
            if (iMediaController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaController");
                iMediaController = null;
            }
            InterfaceC688630Qt0 interfaceC688630Qt0T0 = t0();
            if (interfaceC688630Qt0T0 != null && (interfaceC700130RRoB = interfaceC688630Qt0T0.B()) != null) {
                currentEffect = interfaceC700130RRoB.getCurrentEffect();
            }
            boolean zLIZ = C696010RBs.LIZ(iMediaController, currentEffect, this.u, this.s);
            int i3 = 0;
            if (zLIZ) {
                i = this.u;
            } else {
                i = 0;
            }
            this.f13972t = i;
            C694510R5y<Pair<Integer, Boolean>> c694510R5y = this.f13971m;
            if (zLIZ) {
                i2 = this.s;
            } else {
                i2 = 0;
            }
            c694510R5y.LJI(new Pair<>(Integer.valueOf(i2), Boolean.FALSE));
            C696230RCo c696230RCo = this.o;
            if (zLIZ) {
                i3 = this.s;
            }
            c696230RCo.LIZ(i3);
            this.y = true;
            this.l.setValue(Integer.valueOf(this.f13972t));
            return;
        }
        this.s = this.p;
        this.u = this.f13972t;
        this.w = -1;
        u0();
    }

    public AspectRatioComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.d = c680150QfKLIZ;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC685340Qnh.class);
        this.f = new C680560Qfz(diContainer);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.h = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        FragmentActivity fragmentActivity = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.j = fragmentActivity;
        C0RD2 c0rd2 = new C0RD2(fragmentActivity, C0R66.LJIIIIZZ(diContainer, fragmentActivity), ((InterfaceC692890Qzs) c680150QfKLIZ.getValue(this, f13970J[1])).isRecording());
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.k = new MutableLiveData<>();
        this.l = c0rd2.LIZIZ;
        C694510R5y<Pair<Integer, Boolean>> c694510R5y = new C694510R5y<>();
        this.f13971m = c694510R5y;
        this.o = new C696230RCo(fragmentActivity, c694510R5y, mutableLiveData);
        this.q = -1;
        this.r = true;
        this.v = 0.5625f;
        this.w = -1;
        this.x = -1;
        this.y = true;
        this.E = new PreviewSize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        this.F = new VESize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        this.G = true;
        this.I = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        if (r8 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        r2 = new com.ss.android.vesdk.VESize(r8.b, r8.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
    
        if (r12.G != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009c, code lost:
    
        r12.G = false;
        r3.LIZLLL(r12.h, r12.f13972t, true);
        getCameraApiComponent().yi(r2);
        r12.v = r2.width / r2.height;
        r3.LIZJ.startZoom(0.0f);
        r0 = r12.H;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bd, code lost:
    
        if (r0 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bf, code lost:
    
        r0.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c2, code lost:
    
        r12.H = io.reactivex.Observable.timer(2, java.util.concurrent.TimeUnit.SECONDS).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new Y.AConsumerS103S0100000_16((kotlin.jvm.functions.Function1) new kotlin.jvm.internal.ALambdaS900S0100000_16(r12, 1222), 76));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e6, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s0(boolean r13) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aspectratio.AspectRatioComponent.s0(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01eb  */
    @Override // X.InterfaceC685160QnP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F60(long r22, android.view.View r24) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aspectratio.AspectRatioComponent.F60(long, android.view.View):void");
    }
}
