package com.ss.android.ugc.aweme.tools.imagetemplate.widget;

import X.C0UBN;
import X.C0XNL;
import X.C1381220lwD;
import X.C1G2S;
import X.C1G59;
import X.C1H26;
import X.C1H2A;
import X.C1H2B;
import X.C1IGF;
import X.C20845416av;
import X.C2220441Bod;
import X.C2370411Hjw;
import X.C719870S5m;
import X.C762600Tp1;
import X.InterfaceC1381230lwE;
import X.InterfaceC2316321Fet;
import X.InterfaceC2384541IGb;
import Y.ATListenerS656S0100000_52;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.ImageLayer;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.LayerVector;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageRender;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editor.nle.utils.NLEImageRenderHolder;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.TemplateData;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ugc.android.davinciresource.jni.AlgorithmResourceFinder;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class NLEImagePreviewView extends FrameLayout {
    public String a;
    public NLEImage b;
    public final ResourceManager c;
    public final NLEImageRenderHolder d;
    public final SurfaceView e;
    public final C2220441Bod f;
    public final C1H2B g;
    public final C1381220lwD h;
    public final C2370411Hjw i;
    public TemplateData j;
    public InterfaceC1381230lwE k;
    public InterfaceC2384541IGb l;

    public final TemplateData getCurTemplateData() {
        return this.j;
    }

    public final InterfaceC2384541IGb getOnLayerGestureCallback() {
        return this.l;
    }

    public final InterfaceC1381230lwE getOnPreviewPreparedCallback() {
        return this.k;
    }

    public final class GestureListener implements C1H2A {
        @Override // X.C1H2A
        public final void LIZJ() {
            C2370411Hjw c2370411Hjw = NLEImagePreviewView.this.i;
            Disposable disposable = c2370411Hjw.LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            c2370411Hjw.LIZ = null;
        }

        public GestureListener() {
        }

        @Override // X.C1H2A
        public final void LIZLLL(C1H26 data) {
            String strLIZJ;
            Intrinsics.checkNotNullParameter(data, "data");
            if (NLEImagePreviewView.this.LIZLLL()) {
                NLEImagePreviewView nLEImagePreviewView = NLEImagePreviewView.this;
                C1381220lwD c1381220lwD = nLEImagePreviewView.h;
                ALambdaS524S0200000_52 aLambdaS524S0200000_52 = new ALambdaS524S0200000_52(nLEImagePreviewView, data, 135);
                c1381220lwD.getClass();
                Layer layer = c1381220lwD.LIZ;
                if (layer != null) {
                    aLambdaS524S0200000_52.invoke(layer);
                }
            }
            InterfaceC2384541IGb onLayerGestureCallback = NLEImagePreviewView.this.getOnLayerGestureCallback();
            if (onLayerGestureCallback != null) {
                Layer layer2 = NLEImagePreviewView.this.h.LIZ;
                if (layer2 != null) {
                    strLIZJ = layer2.LIZJ();
                } else {
                    strLIZJ = null;
                }
                onLayerGestureCallback.LIZJ(strLIZJ);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
        @Override // X.C1H2A
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(android.view.MotionEvent r11) {
            /*
                r10 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView r0 = com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView.this
                boolean r0 = r0.LIZLLL()
                r3 = 0
                r2 = 0
                if (r0 == 0) goto L86
                com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView r0 = com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView.this
                com.bytedance.ies.nleimage.jni.NLEImage r5 = r0.b
                if (r5 == 0) goto L86
                X.0lwD r4 = r0.h
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                float r1 = r11.getX()
                float r0 = r11.getY()
                r4.getClass()
                X.1IGH r6 = X.C1IGG.LIZIZ(r5, r1, r0)
                if (r6 == 0) goto L84
                float r9 = r6.LIZ
                float r7 = r6.LIZIZ
                int r0 = r5.LJIIIIZZ()
                int r0 = -r0
                float r1 = (float) r0
                r8 = 1073741824(0x40000000, float:2.0)
                float r1 = r1 / r8
                int r0 = r5.LJIIIIZZ()
                float r0 = (float) r0
                float r0 = r0 / r8
                int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r0 > 0) goto L84
                int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
                if (r0 > 0) goto L84
                int r0 = r5.LIZJ()
                int r0 = -r0
                float r1 = (float) r0
                float r1 = r1 / r8
                int r0 = r5.LIZJ()
                float r0 = (float) r0
                float r0 = r0 / r8
                int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r0 > 0) goto L84
                int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
                if (r0 > 0) goto L84
                float r1 = r6.LIZ
                float r0 = r6.LIZIZ
                com.bytedance.ies.nleimage.jni.Layer r0 = r5.LJIIIZ(r1, r0)
            L63:
                r4.LIZ = r0
            L65:
                com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView r1 = com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView.this
                X.1Bod r0 = r1.f
                r1.LJFF(r0, r3)
                com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView r0 = com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView.this
                X.1IGb r1 = r0.getOnLayerGestureCallback()
                if (r1 == 0) goto L83
                com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView r0 = com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView.this
                X.0lwD r0 = r0.h
                com.bytedance.ies.nleimage.jni.Layer r0 = r0.LIZ
                if (r0 == 0) goto L80
                java.lang.String r2 = r0.LIZJ()
            L80:
                r1.LIZIZ(r2, r11)
            L83:
                return
            L84:
                r0 = r2
                goto L63
            L86:
                com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView r0 = com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView.this
                X.0lwD r0 = r0.h
                r0.LIZ = r2
                goto L65
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView.GestureListener.LIZIZ(android.view.MotionEvent):void");
        }

        @Override // X.C1H2A
        public final void LIZ(boolean z, boolean z2, boolean z3) {
            String strLIZJ;
            NLEImagePreviewView nLEImagePreviewView = NLEImagePreviewView.this;
            final C2370411Hjw c2370411Hjw = nLEImagePreviewView.i;
            final ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(nLEImagePreviewView, 191);
            c2370411Hjw.getClass();
            Disposable disposable = c2370411Hjw.LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            c2370411Hjw.LIZIZ = 0;
            c2370411Hjw.LIZ = AndroidSchedulers.mainThread().schedulePeriodicallyDirect(new Runnable() { // from class: X.1Hjv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS883S0100000_52.invoke();
                    C2370411Hjw c2370411Hjw2 = c2370411Hjw;
                    int i = c2370411Hjw2.LIZIZ + 1;
                    c2370411Hjw2.LIZIZ = i;
                    if (i >= 3) {
                        Disposable disposable2 = c2370411Hjw2.LIZ;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                        c2370411Hjw2.LIZ = null;
                    }
                }
            }, 0L, 60L, TimeUnit.MILLISECONDS);
            InterfaceC2384541IGb onLayerGestureCallback = NLEImagePreviewView.this.getOnLayerGestureCallback();
            if (onLayerGestureCallback != null) {
                Layer layer = NLEImagePreviewView.this.h.LIZ;
                if (layer != null) {
                    strLIZJ = layer.LIZJ();
                } else {
                    strLIZJ = null;
                }
                onLayerGestureCallback.LIZ(strLIZJ, z, z2, z3);
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes11.dex */
    public static final class LayerType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LayerType[] $VALUES;
        public static final LayerType BACKGROUND;
        public static final LayerType IMAGE;
        public static final LayerType TEXT;
        public static final LayerType UNKNOWN;

        public static EnumEntries<LayerType> getEntries() {
            return $ENTRIES;
        }

        public static LayerType[] values() {
            return (LayerType[]) $VALUES.clone();
        }

        static {
            LayerType layerType = new LayerType("UNKNOWN", 0);
            UNKNOWN = layerType;
            LayerType layerType2 = new LayerType("TEXT", 1);
            TEXT = layerType2;
            LayerType layerType3 = new LayerType("IMAGE", 2);
            IMAGE = layerType3;
            LayerType layerType4 = new LayerType("BACKGROUND", 3);
            BACKGROUND = layerType4;
            LayerType[] layerTypeArr = {layerType, layerType2, layerType3, layerType4};
            $VALUES = layerTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(layerTypeArr);
        }

        public static LayerType valueOf(String str) {
            return (LayerType) Enum.valueOf(LayerType.class, str);
        }

        public LayerType(String str, int i) {
        }
    }

    public final void LIZ() {
        this.h.LIZ = null;
        LJFF(this.f, false);
    }

    public final boolean LIZLLL() {
        NLEImageRenderHolder nLEImageRenderHolder = this.d;
        if (nLEImageRenderHolder.LIZJ && nLEImageRenderHolder.LIZLLL && this.b != null && this.a != null) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C762600Tp1.LIZ = false;
        this.d.LIZJ(this.b);
        NLEImageRender nLEImageRenderLIZLLL = this.d.LIZLLL();
        NLEImageSwigJNI.NLEImageRender_destroy(nLEImageRenderLIZLLL.LIZ, nLEImageRenderLIZLLL);
    }

    public final void setOnLayerGestureCallback(InterfaceC2384541IGb interfaceC2384541IGb) {
        this.l = interfaceC2384541IGb;
    }

    public final void setOnPreviewPreparedCallback(InterfaceC1381230lwE interfaceC1381230lwE) {
        this.k = interfaceC1381230lwE;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.w.nle2", "com_ss_android_ugc_aweme_tools_imagetemplate_widget_NLEImagePreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZIZ(C0UBN paths) {
        NLEImage nLEImage;
        Intrinsics.checkNotNullParameter(paths, "paths");
        if (!LIZLLL() || (nLEImage = this.b) == null) {
            return false;
        }
        if (NLEImageSwigJNI.NLEImage_exportImage(nLEImage.LIZ, nLEImage, paths.LIZ) != 0) {
            return false;
        }
        ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(paths, 597);
        String strNLEImage_save = NLEImageSwigJNI.NLEImage_save(nLEImage.LIZ, nLEImage);
        if (strNLEImage_save == null) {
            aLambdaS879S0100000_48.invoke();
            return false;
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(paths.LIZIZ)));
            Throwable th = null;
            try {
                bufferedWriter.write(strNLEImage_save);
                CloseableKt.closeFinally(bufferedWriter, null);
                return true;
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.w.nle2", "exp4", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C20845416av.LIZIZ, e);
            aLambdaS879S0100000_48.invoke();
            return false;
        }
    }

    public final LayerType LIZJ(String layerId) {
        Layer layerPrevious;
        Intrinsics.checkNotNullParameter(layerId, "layerId");
        if (!LIZLLL()) {
            return LayerType.UNKNOWN;
        }
        NLEImage nLEImage = this.b;
        if (nLEImage != null) {
            LayerVector layerVectorLJFF = nLEImage.LJFF();
            ListIterator<Layer> listIterator = layerVectorLJFF.listIterator(layerVectorLJFF.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    layerPrevious = listIterator.previous();
                    if (TextUtils.equals(layerPrevious.LIZJ(), layerId)) {
                        break;
                    }
                } else {
                    layerPrevious = null;
                    break;
                }
            }
            Layer layer = layerPrevious;
            if (layer != null) {
                String strLJIIIIZZ = layer.LJIIIIZZ();
                if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.TextLayer_typeName_get())) {
                    return LayerType.TEXT;
                }
                if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.ImageLayer_typeName_get())) {
                    ImageLayer imageLayerLJIILIIL = ImageLayer.LJIILIIL(layer);
                    String strImageLayer_getPath = NLEImageSwigJNI.ImageLayer_getPath(imageLayerLJIILIIL.LIZJ, imageLayerLJIILIIL);
                    String str = this.a;
                    Intrinsics.checkNotNull(str);
                    if (TextUtils.equals(strImageLayer_getPath, str)) {
                        return LayerType.BACKGROUND;
                    }
                    return LayerType.IMAGE;
                }
                return LayerType.UNKNOWN;
            }
        }
        return LayerType.UNKNOWN;
    }

    public final boolean LJ(String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.d.LIZJ(this.b);
        ImageTemplateUtils.LIZ.getClass();
        Pair pairLJIIIIZZ = ImageTemplateUtils.LJIIIIZZ(imagePath);
        if (pairLJIIIIZZ == null) {
            return false;
        }
        int[] iArr = {((Number) pairLJIIIIZZ.getFirst()).intValue(), ((Number) pairLJIIIIZZ.getSecond()).intValue()};
        this.d.LIZIZ(iArr);
        NLEImage nLEImageLJIIJ = NLEImage.LJIIJ(iArr[0], iArr[1], imagePath);
        if (nLEImageLJIIJ == null) {
            return false;
        }
        this.b = nLEImageLJIIJ;
        if (this.d.LIZ(nLEImageLJIIJ)) {
            NLEImage nLEImage = this.b;
            Intrinsics.checkNotNull(nLEImage);
            if (nLEImage.LJIIL() == 0) {
                LIZ();
                this.a = imagePath;
                return true;
            }
        }
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openImage cost = ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
        return false;
    }

    public final void LJFF(C2220441Bod c2220441Bod, boolean z) {
        Layer layer = this.h.LIZ;
        NLEImage nLEImage = this.b;
        if (layer != null && nLEImage != null) {
            c2220441Bod.setShouldRuleShow(z);
            if (c2220441Bod.getShouldRuleShow()) {
                c2220441Bod.getPreviewCenterPoint()[0] = 0.0f;
                c2220441Bod.getPreviewCenterPoint()[1] = 0.0f;
                float[] targetArray = c2220441Bod.getPreviewCenterPoint();
                Intrinsics.checkNotNullParameter(targetArray, "targetArray");
                C1IGF.LJI(Integer.valueOf(NLEImageSwigJNI.NLEImage_convertToSurfacePoint(nLEImage.LIZ, nLEImage, targetArray)));
            }
            nLEImage.LJ(layer.LIZJ(), c2220441Bod.getElementBounds());
            c2220441Bod.invalidate();
            return;
        }
        c2220441Bod.a = false;
        float[] fArr = c2220441Bod.c;
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            fArr[i] = 0.0f;
        }
        c2220441Bod.invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEImagePreviewView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        C1G2S.LIZ.LIZ();
        ResourceManager resourceManager = new ResourceManager();
        resourceManager.LIZ = "video_edit_page";
        this.c = resourceManager;
        this.d = new NLEImageRenderHolder(resourceManager);
        SurfaceView surfaceView = new SurfaceView(context);
        this.e = surfaceView;
        C2220441Bod c2220441Bod = new C2220441Bod(context);
        this.f = c2220441Bod;
        this.g = new C1H2B(context, new GestureListener());
        this.h = new C1381220lwD();
        this.i = new C2370411Hjw();
        C762600Tp1.LIZ = true;
        AlgorithmResourceManager companion = AlgorithmResourceManager.Companion.getInstance();
        InterfaceC2316321Fet interfaceC2316321Fet = new InterfaceC2316321Fet() { // from class: X.0fCp
            @Override // X.InterfaceC2316321Fet
            public final String LIZ(String nameStr) {
                Intrinsics.checkNotNullParameter(nameStr, "nameStr");
                String strResourceFinder = AlgorithmResourceFinder.resourceFinder(null, "", nameStr);
                Intrinsics.checkNotNullExpressionValue(strResourceFinder, "resourceFinder(...)");
                return strResourceFinder;
            }
        };
        companion.getClass();
        synchronized (companion) {
            companion.LJI = interfaceC2316321Fet;
        }
        addView(surfaceView, new FrameLayout.LayoutParams(-1, -1));
        SurfaceHolder holder = surfaceView.getHolder();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.1IGK
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder2) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
                NLEImagePreviewView nLEImagePreviewView = this.a;
                nLEImagePreviewView.d.LIZJ(nLEImagePreviewView.b);
                NLEImageRenderHolder nLEImageRenderHolder = this.a.d;
                Surface surface = holder2.getSurface();
                Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                nLEImageRenderHolder.getClass();
                nLEImageRenderHolder.LIZJ = false;
                NLEImageRender nLEImageRenderLIZLLL = nLEImageRenderHolder.LIZLLL();
                NLEImageSwigJNI.NLEImageRender_detachNativeSurface(nLEImageRenderLIZLLL.LIZ, nLEImageRenderLIZLLL, surface);
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
                NLEImageRenderHolder nLEImageRenderHolder = this.a.d;
                Surface surface = holder2.getSurface();
                Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                nLEImageRenderHolder.getClass();
                nLEImageRenderHolder.LIZJ = true;
                NLEImageRender nLEImageRenderLIZLLL = nLEImageRenderHolder.LIZLLL();
                NLEImageSwigJNI.NLEImageRender_attachNativeSurface(nLEImageRenderLIZLLL.LIZ, nLEImageRenderLIZLLL, surface);
                NLEImagePreviewView nLEImagePreviewView = this.a;
                NLEImage nLEImage = nLEImagePreviewView.b;
                if (nLEImage != null && nLEImagePreviewView.d.LIZ(nLEImage)) {
                    NLEImage nLEImage2 = this.a.b;
                    Intrinsics.checkNotNull(nLEImage2);
                    if (nLEImage2.LJIIL() == 0) {
                        return;
                    }
                }
                InterfaceC1381230lwE onPreviewPreparedCallback = this.a.getOnPreviewPreparedCallback();
                if (onPreviewPreparedCallback == null) {
                    return;
                }
                onPreviewPreparedCallback.LIZ();
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(surfaceView, new ATListenerS656S0100000_52(this, 0));
        addView(c2220441Bod, new FrameLayout.LayoutParams(-1, -1));
    }
}
