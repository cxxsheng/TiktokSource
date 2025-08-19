package com.ss.android.ugc.aweme.tools.infini.im;

import X.C0KVG;
import X.C243000q1;
import X.C504640Jjv;
import X.C533880Kpz;
import X.C539340Kyn;
import X.C542590L9q;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680170QfM;
import X.C765500Tth;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC533860Kpx;
import X.InterfaceC533870Kpy;
import X.InterfaceC680210QfQ;
import X.RunnableC542560L9n;
import X.RunnableC542570L9o;
import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.FaceFeatureData;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.FacialGuessShootInfo;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.services.composer.tools.CheckResult;
import com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS4S0110001_12;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS57S0200100_12;
import kotlin.jvm.internal.ALambdaS82S1300000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes5.dex */
public final class IMRecognizeSenseEditComponent extends LogicComponent<InterfaceC533870Kpy> implements InterfaceC533870Kpy, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final ObjectContainer a;
    public final String b;
    public final IMRecognizeSenseEditComponent c;
    public final C680150QfK d;
    public final C680150QfK e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public final MutableLiveData<C539340Kyn> k;
    public final MutableLiveData<C533880Kpz> l;

    /* renamed from: m, reason: collision with root package name */
    public FaceFeaturePickMessage f13385m;
    public C0KVG n;
    public final Lazy o;
    public final RunnableC542560L9n p;
    public final RunnableC542570L9o q;
    public Disposable r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13386t;
    public String u;

    @Override // X.InterfaceC533870Kpy
    public final MutableLiveData Wm0() {
        return this.l;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC533870Kpy
    public final MutableLiveData uj1() {
        return this.k;
    }

    @Override // X.InterfaceC533870Kpy
    public final void Hy0() {
        this.s = true;
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, v[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC533860Kpx.class, new ALambdaS896S0100000_12(this, 1052));
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, v[0]);
    }

    public final FacialGuessShootInfo t0() {
        return (FacialGuessShootInfo) this.o.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IMRecognizeSenseEditComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(IMRecognizeSenseEditComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void B0() {
        Context contextLIZIZ = C765500Tth.LIZIZ();
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = "服务器出小差了，请重试";
        c677850Qbc.LIZ(new C676260QXt(17, 0.0d, 6));
        CreativeStyleToastFactory.LIZ(contextLIZIZ, c677850Qbc).show();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.f13385m = null;
        this.n = null;
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), this.q);
        QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), this.p);
    }

    public final void A0(Function0 function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.imr4", "saf2ru", "java/lang/Exception", ProfileManager.VERSION);
            IMRecognizeSenseLogger.LIZ("IMRecognizeSenseEditComponent safe run e: " + e);
        }
    }

    public final void z0(C0KVG c0kvg) {
        A0(new ALambdaS4S0110001_12(this, true, 0.8f, 1));
        A0(new ALambdaS286S0300000_12(this, new C504640Jjv(c0kvg.LJ, c0kvg.LJFF, null), c0kvg, 31));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0L9n] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0L9o] */
    public IMRecognizeSenseEditComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "IMRecognizeSenseComponent";
        this.c = this;
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>(new C533880Kpz(0));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(669));
        this.p = new Runnable() { // from class: X.0L9n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMRecognizeSenseLogger.LIZIZ("face check timeout");
                IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent = this.a;
                iMRecognizeSenseEditComponent.f13386t = true;
                iMRecognizeSenseEditComponent.B0();
                this.a.k.setValue(new C539340Kyn(false, 2, 4));
                IMRecognizeSenseLogger.LJFF("face_detect", "after_shoot", "timeout", null, null, null, null, 120);
            }
        };
        this.q = new Runnable() { // from class: X.0L9o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMRecognizeSenseLogger.LIZIZ("split face timeout");
                this.a.B0();
                if (StringExtKt.isNotNullOrEmpty(this.a.u)) {
                    this.a.s0().r5().getEditor().LJI().LJIILLIIL(new String[]{this.a.u});
                }
                this.a.k.setValue(new C539340Kyn(false, 2, 4));
                IMRecognizeSenseLogger.LJFF("split", "after_shoot", "timeout", null, null, null, null, 120);
            }
        };
        this.u = "";
    }

    @Override // X.InterfaceC533870Kpy
    public final void oY(String imagePath) {
        FaceFeatureData data;
        String optionCollectionImage;
        FaceFeatureData data2;
        String faceAlignImage;
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.s = false;
        ArrayList arrayList = new ArrayList();
        FaceFeaturePickMessage faceFeaturePickMessage = this.f13385m;
        if (faceFeaturePickMessage != null && (data2 = faceFeaturePickMessage.getData()) != null && (faceAlignImage = data2.getFaceAlignImage()) != null) {
            arrayList.add(faceAlignImage);
        }
        FaceFeaturePickMessage faceFeaturePickMessage2 = this.f13385m;
        if (faceFeaturePickMessage2 != null && (data = faceFeaturePickMessage2.getData()) != null && (optionCollectionImage = data.getOptionCollectionImage()) != null) {
            arrayList.add(optionCollectionImage);
        }
        if (arrayList.size() != 2) {
            IMRecognizeSenseLogger.LIZIZ("generateQuestion pathList size error");
            A0(new ALambdaS4S0110001_12(this, false, 0.0f, 1));
            A0(new ALambdaS57S0200100_12(this, 100L, new C539340Kyn(false, 2, 4), 2));
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            A0(new ALambdaS4S0110001_12(this, true, 0.2f, 1));
            A0(new ALambdaS57S0200100_12(this, (IMRecognizeSenseEditComponent) arrayList, (List<String>) jCurrentTimeMillis, 1L));
        }
    }

    @Override // X.InterfaceC533870Kpy
    public final void vF0(final String imagePath) {
        Effect effect;
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.f = System.currentTimeMillis();
        IMRecognizeSenseLogger.LIZIZ("check face start");
        if (CreationReviewerExtKt.y(getCreationData())) {
            IMRecognizeSenseLogger.LIZIZ("from album start split face");
            QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), this.q);
            Handler mainThreadHandler = ThreadUtils.getMainThreadHandler();
            RunnableC542570L9o runnableC542570L9o = this.q;
            Number faceSplitTimeOutThreshold = t0().getFaceSplitTimeOutThreshold();
            if (faceSplitTimeOutThreshold == null) {
                faceSplitTimeOutThreshold = 20;
            }
            mainThreadHandler.postDelayed(runnableC542570L9o, faceSplitTimeOutThreshold.longValue() * 1000);
            String splitFaceEffectId = t0().getSplitFaceEffectId();
            if (splitFaceEffectId == null) {
                splitFaceEffectId = "";
            }
            C542590L9q.LIZ(splitFaceEffectId, new ALambdaS137S1100000_12(this, imagePath, 98));
            return;
        }
        String effectId = C243000q1.LIZ();
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        HashMap<String, Effect> map = C542590L9q.LIZ;
        if (map != null) {
            effect = map.get(effectId);
        } else {
            effect = null;
        }
        QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), this.p);
        Handler mainThreadHandler2 = ThreadUtils.getMainThreadHandler();
        RunnableC542560L9n runnableC542560L9n = this.p;
        Number faceSplitTimeOutThreshold2 = t0().getFaceSplitTimeOutThreshold();
        if (faceSplitTimeOutThreshold2 == null) {
            faceSplitTimeOutThreshold2 = 10;
        }
        mainThreadHandler2.postDelayed(runnableC542560L9n, faceSplitTimeOutThreshold2.longValue() * 1000);
        this.f13386t = false;
        IMRecognizeSenseLogger.LJFF("face_detect", "after_shoot", "invoke", null, null, null, null, 120);
        IComposerToolsService.DefaultImpls.checkFaceImage$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().toolsService(), effect, imagePath, null, new IEffectCheckerResult() { // from class: com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent$checkImage$2
            @Override // com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult
            public final void onStart() {
            }

            @Override // com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult
            public final void onError(Exception exc, Integer num) {
                if (this.LIZ.f13386t) {
                    return;
                }
                QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), this.LIZ.p);
                IMRecognizeSenseLogger.LIZIZ("face check error");
                IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent = this.LIZ;
                String editFaceRecognizeFail = iMRecognizeSenseEditComponent.t0().getEditFaceRecognizeFail();
                if (editFaceRecognizeFail == null) {
                    editFaceRecognizeFail = "";
                }
                iMRecognizeSenseEditComponent.A0(new ALambdaS57S0200100_12(iMRecognizeSenseEditComponent, 0L, new C539340Kyn(false, 1, editFaceRecognizeFail), 2));
                IMRecognizeSenseLogger.LJFF("face_detect", "after_shoot", "fail", null, null, null, Long.valueOf(System.currentTimeMillis() - this.LIZ.f), 56);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult
            public final void onResult(List<Integer> validIndices, List<Integer> invalidIndices, List<? extends CheckResult> results) {
                Intrinsics.checkNotNullParameter(validIndices, "validIndices");
                Intrinsics.checkNotNullParameter(invalidIndices, "invalidIndices");
                Intrinsics.checkNotNullParameter(results, "results");
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS82S1300000_12(this.LIZ, (IMRecognizeSenseEditComponent) validIndices, (List<Integer>) results, (List<? extends CheckResult>) imagePath, (String) 5));
            }
        }, null, 20, null);
    }

    public final void u0(Effect effect, String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(effect, "effect");
        IMRecognizeSenseLogger.LJFF("split", "after_shoot", "invoke", null, null, null, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("split facial add effect， imagePath = ");
        sb.append(imagePath);
        IMRecognizeSenseLogger.LIZIZ(StringBuilderCache.release(sb));
        A0(new ALambdaS542S0200000_17(effect, this, 71));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    public final void x0(int r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent.x0(int, java.lang.String):void");
    }
}
