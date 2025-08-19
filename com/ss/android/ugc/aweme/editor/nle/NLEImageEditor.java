package com.ss.android.ugc.aweme.editor.nle;

import X.C0SD9;
import X.C0SDZ;
import X.C1G59;
import X.C1IG6;
import X.C1IG7;
import X.C1IGF;
import X.C1IGG;
import X.C1IGH;
import X.C1IGJ;
import X.C1IGL;
import X.C1IGO;
import X.C1IGQ;
import X.C719870S5m;
import X.C721630SCg;
import X.C721650SCi;
import X.C721660SCj;
import X.C721750SCs;
import X.C733960Sjv;
import X.C741020SvJ;
import X.C772520UBz;
import X.InterfaceC1777640wFb;
import X.InterfaceC1777650wFc;
import X.InterfaceC1777660wFd;
import X.InterfaceC1777670wFe;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.bytedance.ies.nleimage.jni.ImageLayer;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.LayerVector;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageRender;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.RedrawCallback;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceFilterLayer;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateParam;
import com.ss.android.ugc.aweme.editor.nle.utils.NLEImageRenderHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.vesdk.bean.VEInfoStickerParams;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class NLEImageEditor implements C0SD9 {
    public final C1IGL LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public volatile NLEImage LIZLLL;
    public SurfaceView LJ;
    public final NLEImageRenderHolder LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;

    @Override // X.C0SD9
    public final void LJJJ() {
        this.LIZJ = false;
    }

    @Override // X.C0SD9
    public final void LJJJJL() {
        this.LIZIZ = false;
    }

    @Override // X.C0SD9
    public final boolean LJJJJI() {
        return this.LIZJ;
    }

    @Override // X.C0SD9
    public final void LJJJJIZL() {
        C0SDZ.LIZ();
    }

    @Override // X.C0SD9
    public final boolean LJJJJZI() {
        return this.LIZIZ;
    }

    @Override // X.C0SD9
    public final Bitmap LJIILL() {
        C0SDZ.LIZ();
        return null;
    }

    @Override // X.C0SD9
    public final int[] LJJIJ() {
        C0SDZ.LIZ();
        return null;
    }

    @Override // X.C0SD9
    public final void LJJIZ() {
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            nLEImage.LJIIL();
        }
    }

    @Override // X.C0SD9
    public final void LJJJJZ() {
        LJJLIIIJ().LJJJJZ();
    }

    @Override // X.C0SD9
    public final LayerVector LJJJJLI() {
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            return nLEImage.LJFF();
        }
        return null;
    }

    @Override // X.C0SD9
    public final void LJJJLZIJ() {
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            NLEImageSwigJNI.NLEImage_setImageLayerTransformContent(nLEImage.LIZ, nLEImage, true, true);
        }
    }

    public final C1IGJ LJJLI() {
        return (C1IGJ) this.LJII.getValue();
    }

    public final C1IGO LJJLIIIJ() {
        return (C1IGO) this.LJI.getValue();
    }

    @Override // X.C0SD9
    public final boolean LJIIIIZZ() {
        NLEImageRenderHolder nLEImageRenderHolder = this.LJFF;
        if (nLEImageRenderHolder.LIZJ && nLEImageRenderHolder.LIZLLL && this.LIZLLL != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0SD9
    public final String save() {
        long j;
        if (this.LIZLLL == null) {
            return null;
        }
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage == null) {
            j = 0;
        } else {
            j = nLEImage.LIZ;
        }
        return NLEImageSwigJNI.NLEImage_save(j, nLEImage);
    }

    public final ResourceFilterLayer LJJLIIIIJ() {
        String str;
        Layer layerLIZLLL;
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null && (str = this.LJIIIIZZ) != null && (layerLIZLLL = nLEImage.LIZLLL(str)) != null) {
            long jResourceFilterLayer_dynamicCast = NLEImageSwigJNI.ResourceFilterLayer_dynamicCast(Layer.LIZIZ(layerLIZLLL), layerLIZLLL);
            if (jResourceFilterLayer_dynamicCast != 0) {
                return new ResourceFilterLayer(jResourceFilterLayer_dynamicCast);
            }
            return null;
        }
        return null;
    }

    @Override // X.C0SD9
    public final void releaseSurface() {
        SurfaceHolder holder;
        SurfaceView surfaceView = this.LJ;
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            holder.removeCallback(LJJLI());
        }
        this.LJ = null;
        C1IGJ c1igjLJJLI = LJJLI();
        c1igjLJJLI.a = null;
        c1igjLJJLI.b = null;
        c1igjLJJLI.c = null;
        C0SDZ.LIZ();
    }

    @Override // X.C0SD9
    public final void destory() {
        SurfaceHolder holder;
        this.LJFF.LIZJ(this.LIZLLL);
        NLEImageRender nLEImageRenderLIZLLL = this.LJFF.LIZLLL();
        NLEImageSwigJNI.NLEImageRender_destroy(nLEImageRenderLIZLLL.LIZ, nLEImageRenderLIZLLL);
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            synchronized (nLEImage) {
                long j = nLEImage.LIZ;
                if (j != 0) {
                    if (nLEImage.LIZIZ) {
                        nLEImage.LIZIZ = false;
                        NLEImageSwigJNI.delete_NLEImage(j);
                    }
                    nLEImage.LIZ = 0L;
                }
            }
        }
        LJJLIIIJ().destroy();
        LJJLIIIJJI(null);
        SurfaceView surfaceView = this.LJ;
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            holder.removeCallback(LJJLI());
        }
        this.LJ = null;
        C1IGJ c1igjLJJLI = LJJLI();
        c1igjLJJLI.a = null;
        c1igjLJJLI.b = null;
        c1igjLJJLI.c = null;
    }

    @Override // X.C0SD9
    public final void LIZ(int i) {
        LJJLIIIJ().LIZ(i);
    }

    @Override // X.C0SD9
    public final int LJIIJ(boolean z) {
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            return NLEImageSwigJNI.NLEImage_redraw__SWIG_1(nLEImage.LIZ, nLEImage, z);
        }
        return -1;
    }

    @Override // X.C0SD9
    public final int LJIILJJIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            return nLEImage.LIZIZ(id);
        }
        return -1;
    }

    @Override // X.C0SD9
    public final int LJJIJIIJIL(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            return nLEImage.LJIILJJIL(layer);
        }
        return -1;
    }

    @Override // X.C0SD9
    public final int LJJIL(float[] fArr) {
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            return NLEImageSwigJNI.NLEImage_convertToSurfacePoint(nLEImage.LIZ, nLEImage, fArr);
        }
        return -1;
    }

    @Override // X.C0SD9
    public final void LJJJJJ(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        C0SDZ.LIZ();
    }

    @Override // X.C0SD9
    public final int LJJJZ(float[] fArr) {
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            return NLEImageSwigJNI.NLEImage_convertToNLEPoint(nLEImage.LIZ, nLEImage, fArr);
        }
        return -1;
    }

    @Override // X.C0SD9
    public final void LJJIIZ(C772520UBz callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            NLEImageSwigJNI.NLEImage_setRedrawCallback(nLEImage.LIZ, nLEImage, RedrawCallback.getCPtr(callback), callback, "");
        }
    }

    @Override // X.C0SD9
    public final int LJJJIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (this.LIZLLL == null) {
            return -1;
        }
        NLEImage nLEImage = this.LIZLLL;
        Intrinsics.checkNotNull(nLEImage);
        return NLEImageSwigJNI.NLEImage_exportImage(nLEImage.LIZ, nLEImage, path);
    }

    public final void LJJLIIIJJI(NLEImage nLEImage) {
        if (!Intrinsics.areEqual(this.LIZLLL, nLEImage)) {
            this.LIZLLL = nLEImage;
            this.LJIIIZ = null;
            this.LJIIIIZZ = null;
            LJJLIIIJ().destroy();
        }
    }

    @Override // X.C0SD9
    public final boolean LJIIJJI(String templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        this.LJFF.LIZJ(this.LIZLLL);
        LJJLIIIJJI(NLEImage.LJIILIIL(templateData));
        if (this.LIZLLL != null && this.LJFF.LIZ(this.LIZLLL)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            NLEImage nLEImage = this.LIZLLL;
            Intrinsics.checkNotNull(nLEImage);
            boolean zLJI = C1IGF.LJI(Integer.valueOf(NLEImageSwigJNI.NLEImage_layout(nLEImage.LIZ, nLEImage)));
            C719870S5m c719870S5m = C719870S5m.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[NLEImage:layout]");
            sb.append(" cost time: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilderCache.release(sb);
            c719870S5m.LIZJ();
            if (zLJI) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0SD9
    public final boolean LJIILIIL(NLEImage nLEImage) {
        long j;
        NLEImage nLEImage2 = this.LIZLLL;
        if (nLEImage2 == null) {
            return false;
        }
        long j2 = nLEImage2.LIZ;
        if (nLEImage == null) {
            j = 0;
        } else {
            j = nLEImage.LIZ;
        }
        if (!C1IGF.LJI(Integer.valueOf(NLEImageSwigJNI.NLEImage_applyTemplate__SWIG_1(j2, nLEImage2, j, nLEImage)))) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zLJI = C1IGF.LJI(Integer.valueOf(NLEImageSwigJNI.NLEImage_layout(nLEImage2.LIZ, nLEImage2)));
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLEImage:layout]");
        sb.append(" cost time: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
        if (!zLJI) {
            return false;
        }
        return true;
    }

    @Override // X.C0SD9
    public final void LJJIJIL(String removePath) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(removePath, "removePath");
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            ResourceFilterLayer resourceFilterLayerLJJLIIIIJ = LJJLIIIIJ();
            if (resourceFilterLayerLJJLIIIIJ != null) {
                strLIZIZ = new Resource(NLEImageSwigJNI.ResourceFilterLayer_getResource(resourceFilterLayerLJJLIIIIJ.LIZJ, resourceFilterLayerLJJLIIIIJ), false).LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (Intrinsics.areEqual(strLIZIZ, removePath)) {
                Integer numValueOf = Integer.valueOf(nLEImage.LIZIZ(resourceFilterLayerLJJLIIIIJ.LIZJ()));
                if (C1IGF.LJI(numValueOf)) {
                    this.LJIIIIZZ = null;
                    return;
                }
                C719870S5m c719870S5m = C719870S5m.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeComposerWithoutUndo.deleteLayer");
                sb.append(", check NLE result failed with: ");
                sb.append(numValueOf);
                c719870S5m.LJ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.C0SD9
    public final void LJJL(boolean z) {
        String strLIZJ;
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            if (z) {
                if (this.LJIIIZ != null) {
                    C719870S5m c719870S5m = C719870S5m.LIZJ;
                    C1G59.LJIJI(c719870S5m.LIZ, c719870S5m.LIZIZ, "HDR has already been enabled!");
                    return;
                }
            } else if (this.LJIIIZ == null) {
                C719870S5m c719870S5m2 = C719870S5m.LIZJ;
                C1G59.LJIJI(c719870S5m2.LIZ, c719870S5m2.LIZIZ, "HDR hasn't been enabled yet!");
                return;
            }
            if (z) {
                final String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                final Resource resource = new Resource();
                resource.LJI(ResourceType.kResourceTypeAlgorithm);
                resource.LJ("lens_hdr");
                Layer layer = new Layer(string, resource) { // from class: X.1IGR
                    public transient long LIZJ;
                    public transient boolean LIZLLL;

                    @Override // com.bytedance.ies.nleimage.jni.Layer
                    public final void finalize() {
                        LIZ();
                    }

                    @Override // com.bytedance.ies.nleimage.jni.Layer
                    public final synchronized void LIZ() {
                        long j = this.LIZJ;
                        if (j != 0) {
                            if (this.LIZLLL) {
                                this.LIZLLL = false;
                                NLEImageSwigJNI.delete_HdrFilterLayer(j);
                            }
                            this.LIZJ = 0L;
                        }
                        super.LIZ();
                    }

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        long jNew_HdrFilterLayer = NLEImageSwigJNI.new_HdrFilterLayer(string, Resource.LIZ(resource), resource);
                        super(NLEImageSwigJNI.HdrFilterLayer_SWIGSmartPtrUpcast(jNew_HdrFilterLayer));
                        this.LIZLLL = true;
                        this.LIZJ = jNew_HdrFilterLayer;
                    }
                };
                ImageLayer imageLayerLJI = nLEImage.LJI();
                if (imageLayerLJI == null || (strLIZJ = imageLayerLJI.LIZJ()) == null) {
                    strLIZJ = "";
                }
                Integer numValueOf = Integer.valueOf(NLEImageSwigJNI.NLEImage_addLayer__SWIG_1(nLEImage.LIZ, nLEImage, Layer.LIZIZ(layer), layer, strLIZJ));
                if (C1IGF.LJI(numValueOf)) {
                    this.LJIIIZ = string;
                    return;
                }
                C719870S5m c719870S5m3 = C719870S5m.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enableLensHdr.addLayer");
                sb.append(", check NLE result failed with: ");
                sb.append(numValueOf);
                c719870S5m3.LJ(StringBuilderCache.release(sb));
                return;
            }
            Integer numValueOf2 = Integer.valueOf(nLEImage.LIZIZ(this.LJIIIZ));
            if (C1IGF.LJI(numValueOf2)) {
                this.LJIIIZ = null;
                return;
            }
            C719870S5m c719870S5m4 = C719870S5m.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enableLensHdr.deleteLayer");
            sb2.append(", check NLE result failed with: ");
            sb2.append(numValueOf2);
            c719870S5m4.LJ(StringBuilderCache.release(sb2));
        }
    }

    @Override // X.C0SD9
    public final void LJJIJIIJI(InterfaceC1777650wFc interfaceC1777650wFc, boolean z) {
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            nLEImage.LJIIL();
        }
    }

    @Override // X.C0SD9
    public final void LJJJI(InterfaceC1777650wFc interfaceC1777650wFc, boolean z) {
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            nLEImage.LJIIL();
        }
    }

    @Override // X.C0SD9
    public final int LIZIZ(int i, int i2) {
        return LJJLIIIJ().LIZIZ(i, i2);
    }

    @Override // X.C0SD9
    public final Layer LJJ(float f, float f2) {
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            return nLEImage.LJIIIZ(f, f2);
        }
        return null;
    }

    @Override // X.C0SD9
    public final int[] LJJIIZI(String srcPath, String localPath) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        C0SDZ.LIZ();
        return null;
    }

    @Override // X.C0SD9
    public final int LIZJ(String id, float[] bounds) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            return nLEImage.LJ(id, bounds);
        }
        return -1;
    }

    @Override // X.C0SD9
    public final int LJ(int i, float f) {
        C1IGQ c1igqLIZLLL = LJJLIIIJ().LIZLLL(i);
        if (c1igqLIZLLL == null || !(c1igqLIZLLL instanceof C1IG7)) {
            return -1;
        }
        c1igqLIZLLL.LJFF = f;
        return LJJLIIIJ().LIZJ((C1IG7) c1igqLIZLLL);
    }

    @Override // X.C0SD9
    public final void LJII(float f, float f2) {
        C0SDZ.LIZ();
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[doTranslate] diffX:");
        sb.append(f);
        sb.append(", diffY:");
        sb.append(f2);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
    }

    @Override // X.C0SD9
    public final int LJIIL(int i, float f) {
        C1IGQ c1igqLIZLLL = LJJLIIIJ().LIZLLL(i);
        if (c1igqLIZLLL == null || !(c1igqLIZLLL instanceof C1IG7)) {
            return -1;
        }
        C1IG7 c1ig7 = (C1IG7) c1igqLIZLLL;
        c1ig7.LJIIIZ = f;
        return LJJLIIIJ().LIZJ(c1ig7);
    }

    @Override // X.C0SD9
    public final int LJIJ(String path, String param) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(param, "param");
        return LJJLIIIJ().LJI(new C1IG6(path, param));
    }

    @Override // X.C0SD9
    public final void LJJJJ(String[] pathArray, int[] infoArray) {
        Intrinsics.checkNotNullParameter(pathArray, "pathArray");
        Intrinsics.checkNotNullParameter(infoArray, "infoArray");
        this.LIZ.LIZ("lens_hdr", (String) ArraysKt___ArraysKt.getOrNull(pathArray, 0));
    }

    @Override // X.C0SD9
    public final void LJJII(int i, int i2) {
        SurfaceHolder holder;
        Surface surface;
        C0SDZ.LIZ();
        SurfaceView surfaceView = this.LJ;
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null && (surface = holder.getSurface()) != null) {
            NLEImageRenderHolder nLEImageRenderHolder = this.LJFF;
            nLEImageRenderHolder.getClass();
            nLEImageRenderHolder.LIZJ = false;
            NLEImageRender nLEImageRenderLIZLLL = nLEImageRenderHolder.LIZLLL();
            NLEImageSwigJNI.NLEImageRender_detachNativeSurface(nLEImageRenderLIZLLL.LIZ, nLEImageRenderLIZLLL, surface);
        }
        this.LJ = null;
        NLEImageRenderHolder nLEImageRenderHolder2 = this.LJFF;
        nLEImageRenderHolder2.LIZJ = true;
        NLEImageRender nLEImageRenderLIZLLL2 = nLEImageRenderHolder2.LIZLLL();
        NLEImageSwigJNI.NLEImageRender_attachOffscreenSurface(nLEImageRenderLIZLLL2.LIZ, nLEImageRenderLIZLLL2, i, i2);
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage != null) {
            nLEImage.LJIIL();
        }
    }

    @Override // X.C0SD9
    public final int LJJIIJ(int i, float f) {
        C1IGQ c1igqLIZLLL = LJJLIIIJ().LIZLLL(i);
        if (c1igqLIZLLL == null || !(c1igqLIZLLL instanceof C1IG7)) {
            return -1;
        }
        c1igqLIZLLL.LIZLLL *= f;
        c1igqLIZLLL.LJ *= f;
        return LJJLIIIJ().LIZJ((C1IG7) c1igqLIZLLL);
    }

    @Override // X.C0SD9
    public final int LJIIZILJ(int i, String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage == null) {
            return -1;
        }
        C1IGQ c1igqLIZLLL = LJJLIIIJ().LIZLLL(i);
        if (c1igqLIZLLL instanceof C1IG6) {
            if (LJJLI().c != null && LJJLI().b != null) {
                Float f = LJJLI().b;
                Intrinsics.checkNotNull(f);
                float fFloatValue = f.floatValue();
                Float f2 = LJJLI().c;
                Intrinsics.checkNotNull(f2);
                C1IGF.LIZLLL(nLEImage, fFloatValue, f2.floatValue());
                float[] bounds = C1IGF.LIZIZ;
                C1IG6 c1ig6 = (C1IG6) c1igqLIZLLL;
                Intrinsics.checkNotNullParameter(c1ig6, "<this>");
                Intrinsics.checkNotNullParameter(bounds, "bounds");
                TextTemplateParam textTemplateParamLIZIZ = C741020SvJ.LIZIZ(json);
                if (textTemplateParamLIZIZ != null) {
                    c1ig6.LIZLLL = textTemplateParamLIZIZ.getScale().get(0).floatValue();
                    c1ig6.LJ = textTemplateParamLIZIZ.getScale().get(1).floatValue();
                    C1IGH c1ighLIZ = C1IGG.LIZ(nLEImage, C733960Sjv.LJIIIIZZ(textTemplateParamLIZIZ.getPosition().get(0).floatValue()), C733960Sjv.LJIIIZ(textTemplateParamLIZIZ.getPosition().get(1).floatValue()), bounds);
                    if (c1ighLIZ != null) {
                        c1ig6.LIZIZ = c1ighLIZ.LIZ;
                        c1ig6.LIZJ = c1ighLIZ.LIZIZ;
                    }
                    c1ig6.LJFF = textTemplateParamLIZIZ.getRotation();
                    textTemplateParamLIZIZ.getLayer();
                    List<TextContent> textList = textTemplateParamLIZIZ.getTextList();
                    Intrinsics.checkNotNullParameter(textList, "<set-?>");
                    c1ig6.LJIIIZ = textList;
                }
                return LJJLIIIJ().LJ(c1ig6);
            }
            C719870S5m.LIZJ.LIZJ();
            return -1;
        }
        C0SDZ.LIZ();
        return -1;
    }

    @Override // X.C0SD9
    public final void LJIJI(String leftpath, float f) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(leftpath, "leftpath");
        String str = "";
        if ("".length() == 0) {
            NLEImage nLEImage = this.LIZLLL;
            if (nLEImage != null) {
                this.LIZ.LIZ(leftpath, leftpath);
                ResourceFilterLayer resourceFilterLayerLJJLIIIIJ = LJJLIIIIJ();
                if (resourceFilterLayerLJJLIIIIJ == null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Resource resource = new Resource();
                    resource.LJI(ResourceType.kResourceTypeFile);
                    resource.LJ(leftpath);
                    ResourceFilterLayer resourceFilterLayer = new ResourceFilterLayer(NLEImageSwigJNI.new_ResourceFilterLayer(string, Resource.LIZ(resource), resource, f));
                    NLEImageSwigJNI.ResourceFilterLayer_setCompatibleSlide(resourceFilterLayer.LIZJ, resourceFilterLayer, true);
                    ImageLayer imageLayerLJI = nLEImage.LJI();
                    if (imageLayerLJI != null && (strLIZJ = imageLayerLJI.LIZJ()) != null) {
                        str = strLIZJ;
                    }
                    Integer numValueOf = Integer.valueOf(NLEImageSwigJNI.NLEImage_addLayer__SWIG_1(nLEImage.LIZ, nLEImage, Layer.LIZIZ(resourceFilterLayer), resourceFilterLayer, str));
                    if (C1IGF.LJI(numValueOf)) {
                        this.LJIIIIZZ = string;
                        return;
                    }
                    C719870S5m c719870S5m = C719870S5m.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setComposerSlideFilter.addLayer");
                    sb.append(", check NLE result failed with: ");
                    sb.append(numValueOf);
                    c719870S5m.LJ(StringBuilderCache.release(sb));
                    return;
                }
                new Resource(NLEImageSwigJNI.ResourceFilterLayer_getResource(resourceFilterLayerLJJLIIIIJ.LIZJ, resourceFilterLayerLJJLIIIIJ), false).LJ(leftpath);
                NLEImageSwigJNI.ResourceFilterLayer_setValue(resourceFilterLayerLJJLIIIIJ.LIZJ, resourceFilterLayerLJJLIIIIJ, f);
                Integer numValueOf2 = Integer.valueOf(nLEImage.LJIILJJIL(resourceFilterLayerLJJLIIIIJ));
                if (C1IGF.LJI(numValueOf2)) {
                    return;
                }
                C719870S5m c719870S5m2 = C719870S5m.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setComposerSlideFilter.updateLayer");
                sb2.append(", check NLE result failed with: ");
                sb2.append(numValueOf2);
                c719870S5m2.LJ(StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        "NLEImageEditor doesn't support rightpath now!".toString();
        throw new IllegalArgumentException("NLEImageEditor doesn't support rightpath now!");
    }

    @Override // X.C0SD9
    public final float[] LJIJJ(int i, boolean z) {
        C1IGQ c1igqLIZLLL;
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage == null || (c1igqLIZLLL = LJJLIIIJ().LIZLLL(i)) == null) {
            return null;
        }
        float[] fArr = new float[8];
        nLEImage.LJ(c1igqLIZLLL.LIZ, fArr);
        if (LJJLI().c != null && LJJLI().b != null) {
            Float f = LJJLI().b;
            Intrinsics.checkNotNull(f);
            float fFloatValue = f.floatValue();
            Float f2 = LJJLI().c;
            Intrinsics.checkNotNull(f2);
            C1IGF.LIZLLL(nLEImage, fFloatValue, f2.floatValue());
            float[] imageBounds = C1IGF.LIZIZ;
            Intrinsics.checkNotNullParameter(imageBounds, "imageBounds");
            float fLJFF = C1IGF.LJFF(fArr);
            float fLJ = C1IGF.LJ(fArr);
            int iLJFF = (int) C1IGF.LJFF(imageBounds);
            int iLJ = (int) C1IGF.LJ(imageBounds);
            float f3 = imageBounds[0];
            float f4 = imageBounds[3];
            float fLIZ = C1IGF.LIZ(fArr);
            float fLIZIZ = C1IGF.LIZIZ(fArr);
            float f5 = 2;
            float f6 = fLJFF / f5;
            float f7 = iLJFF;
            float f8 = fLJ / f5;
            float f9 = iLJ;
            float[] fArr2 = {((fLIZ - f6) - f3) / f7, ((fLIZIZ + f8) - f4) / f9, ((fLIZ + f6) - f3) / f7, ((fLIZIZ - f8) - f4) / f9};
            C719870S5m c719870S5m = C719870S5m.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[boundingBox]: ");
            sb.append(ArraysKt___ArraysKt.toList(fArr2));
            StringBuilderCache.release(sb);
            c719870S5m.LIZJ();
            return fArr2;
        }
        C719870S5m.LIZJ.LIZJ();
        return null;
    }

    @Override // X.C0SD9
    public final C721660SCj LJJJJJL(boolean z, boolean z2) {
        String strLIZJ;
        C0SDZ.LIZ();
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage == null) {
            return null;
        }
        if (LJJLI().c != null && LJJLI().b != null) {
            C721660SCj c721660SCj = new C721660SCj();
            Float f = LJJLI().b;
            Intrinsics.checkNotNull(f);
            float fFloatValue = f.floatValue();
            Float f2 = LJJLI().c;
            Intrinsics.checkNotNull(f2);
            float fFloatValue2 = f2.floatValue();
            float[] fArr = C1IGF.LIZ;
            NLEImageSwigJNI.NLEImage_getCanvasTransform(nLEImage.LIZ, nLEImage, fArr);
            C719870S5m c719870S5m = C719870S5m.LIZJ;
            ArrayList arrayList = new ArrayList(5);
            int i = 0;
            for (int i2 = 0; i2 < 5; i2++) {
                float f3 = fArr[i2];
                StringBuilder sb = StringBuilderCache.get();
                sb.append(f3);
                sb.append(' ');
                arrayList.add(StringBuilderCache.release(sb));
            }
            arrayList.toString();
            c719870S5m.LIZJ();
            c721660SCj.LJII = nLEImage.LIZJ() * fArr[3];
            float fLJIIIIZZ = nLEImage.LJIIIIZZ();
            float f4 = fArr[2];
            c721660SCj.LJI = fLJIIIIZZ * f4;
            c721660SCj.LJIIIIZZ = fArr[4];
            C721750SCs c721750SCs = new C721750SCs();
            c721750SCs.LIZ = f4;
            c721750SCs.LIZIZ = fArr[3];
            c721660SCj.LJFF = c721750SCs;
            ImageLayer imageLayerLJI = nLEImage.LJI();
            if (imageLayerLJI == null || (strLIZJ = imageLayerLJI.LIZJ()) == null) {
                strLIZJ = "";
            }
            c721660SCj.LJIIIZ = strLIZJ;
            C1IGF.LIZLLL(nLEImage, fFloatValue, fFloatValue2);
            float[] fArr2 = C1IGF.LIZIZ;
            C721750SCs c721750SCs2 = new C721750SCs();
            c721750SCs2.LIZ = fArr2[0];
            c721750SCs2.LIZIZ = fArr2[1];
            c721660SCj.LIZ = c721750SCs2;
            C721750SCs c721750SCs3 = new C721750SCs();
            c721750SCs3.LIZ = fArr2[2];
            c721750SCs3.LIZIZ = fArr2[3];
            c721660SCj.LIZIZ = c721750SCs3;
            C721750SCs c721750SCs4 = new C721750SCs();
            c721750SCs4.LIZ = fArr2[4];
            c721750SCs4.LIZIZ = fArr2[5];
            c721660SCj.LIZJ = c721750SCs4;
            C721750SCs c721750SCs5 = new C721750SCs();
            c721750SCs5.LIZ = fArr2[6];
            c721750SCs5.LIZIZ = fArr2[7];
            c721660SCj.LIZLLL = c721750SCs5;
            C721750SCs c721750SCs6 = new C721750SCs();
            c721750SCs6.LIZ = C1IGF.LIZ(fArr2);
            c721750SCs6.LIZIZ = C1IGF.LIZIZ(fArr2);
            c721660SCj.LJ = c721750SCs6;
            C719870S5m c719870S5m2 = C719870S5m.LIZJ;
            ArrayList arrayList2 = new ArrayList(8);
            do {
                float f5 = fArr2[i];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(f5);
                sb2.append(' ');
                arrayList2.add(StringBuilderCache.release(sb2));
                i++;
            } while (i < 8);
            arrayList2.toString();
            c719870S5m2.LIZJ();
            return c721660SCj;
        }
        C719870S5m.LIZJ.LIZJ();
        return null;
    }

    @Override // X.C0SD9
    public final Integer LJJI(int i, int i2, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        C0SDZ.LIZ();
        return -1;
    }

    @Override // X.C0SD9
    public final void LJJIFFI(String path, int i, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        C0SDZ.LIZ();
    }

    @Override // X.C0SD9
    public final void LJJIJL(String path, int i, InterfaceC1777670wFe replaceLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        C0SDZ.LIZ();
    }

    @Override // X.C0SD9
    public final void LJIIIZ(String path, int i, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        LJJLIIIJILLIZJL(path, C1IGF.LIZJ(i, path), addNewLayer);
        C0SDZ.LIZ();
    }

    @Override // X.C0SD9
    public final int LJJIII(String path, String[] strArr, VEInfoStickerParams vEInfoStickerParams) {
        Intrinsics.checkNotNullParameter(path, "path");
        return LJJLIIIJ().LJFF(new C1IG7(path, strArr));
    }

    @Override // X.C0SD9
    public final int LJJJLIIL(String path, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(path, "path");
        C0SDZ.LIZ();
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage == null) {
            return -1;
        }
        return NLEImageSwigJNI.NLEImage_exportImage(nLEImage.LIZ, nLEImage, path);
    }

    public NLEImageEditor(C1IGL c1igl, boolean z, boolean z2) {
        this.LIZ = c1igl;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LJFF = new NLEImageRenderHolder(c1igl);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 133));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 132));
    }

    @Override // X.C0SD9
    public final void LJFF(float f, float f2, float f3) {
        C0SDZ.LIZ();
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[doRotate] degree:");
        sb.append(f);
        sb.append(", anchorX:");
        sb.append(f2);
        sb.append(", anchorY:");
        sb.append(f3);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    @Override // X.C0SD9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILLIIL(int r8, int r9, java.lang.String r10) {
        /*
            r7 = this;
            java.lang.String r0 = "imageFile"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            long r5 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.editor.nle.utils.NLEImageRenderHolder r1 = r7.LJFF
            com.bytedance.ies.nleimage.jni.NLEImage r0 = r7.LIZLLL
            r1.LIZJ(r0)
            r0 = 2
            int[] r3 = new int[r0]
            r4 = 0
            r3[r4] = r8
            r2 = 1
            r3[r2] = r9
            com.ss.android.ugc.aweme.editor.nle.utils.NLEImageRenderHolder r0 = r7.LJFF
            r0.LIZIZ(r3)
            r1 = r3[r4]
            r0 = r3[r2]
            com.bytedance.ies.nleimage.jni.NLEImage r0 = com.bytedance.ies.nleimage.jni.NLEImage.LJIIJ(r1, r0, r10)
            r7.LJJLIIIJJI(r0)
            com.ss.android.ugc.aweme.editor.nle.utils.NLEImageRenderHolder r1 = r7.LJFF
            com.bytedance.ies.nleimage.jni.NLEImage r0 = r7.LIZLLL
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L62
            com.bytedance.ies.nleimage.jni.NLEImage r0 = r7.LIZLLL
            if (r0 == 0) goto L60
            int r0 = r0.LJIIL()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L3f:
            boolean r0 = X.C1IGF.LJI(r0)
            if (r0 == 0) goto L62
            r4 = 1
        L46:
            X.0S5m r3 = X.C719870S5m.LIZJ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "openImage cost = "
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r5
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.LIZJ()
            return r4
        L60:
            r0 = 0
            goto L3f
        L62:
            X.0S5m r0 = X.C719870S5m.LIZJ
            r0.LIZJ()
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editor.nle.NLEImageEditor.LJIILLIIL(int, int, java.lang.String):boolean");
    }

    @Override // X.C0SD9
    public final int LJIL(int i, float f, float f2) {
        C1IGQ c1igqLIZLLL;
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage == null || (c1igqLIZLLL = LJJLIIIJ().LIZLLL(i)) == null || !(c1igqLIZLLL instanceof C1IG7) || LJJLI().b == null || LJJLI().c == null) {
            return -1;
        }
        Float f3 = LJJLI().b;
        Intrinsics.checkNotNull(f3);
        float fFloatValue = f3.floatValue();
        Float f4 = LJJLI().c;
        Intrinsics.checkNotNull(f4);
        C1IGF.LIZLLL(nLEImage, fFloatValue, f4.floatValue());
        C1IGH c1ighLIZ = C1IGG.LIZ(nLEImage, f, f2, C1IGF.LIZIZ);
        if (c1ighLIZ == null) {
            return -1;
        }
        float f5 = c1ighLIZ.LIZ;
        float f6 = c1ighLIZ.LIZIZ;
        c1igqLIZLLL.LIZIZ = f5;
        c1igqLIZLLL.LIZJ = f6;
        return LJJLIIIJ().LIZJ((C1IG7) c1igqLIZLLL);
    }

    @Override // X.C0SD9
    public final void LJJJLL(String path, int i, InterfaceC1777670wFe replaceLayer) {
        ImageLayer imageLayerLJI;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        NLEImage nLEImage = this.LIZLLL;
        Integer numValueOf = null;
        if (nLEImage != null) {
            imageLayerLJI = nLEImage.LJI();
        } else {
            imageLayerLJI = null;
        }
        if (imageLayerLJI != null) {
            NLEImageSwigJNI.ImageLayer_setReplaceable(imageLayerLJI.LIZJ, imageLayerLJI, true);
        }
        this.LJFF.LIZJ(this.LIZLLL);
        int[] iArrLIZJ = C1IGF.LIZJ(i, path);
        this.LJFF.LIZIZ(iArrLIZJ);
        NLEImage nLEImageLJIIJ = NLEImage.LJIIJ(iArrLIZJ[0], iArrLIZJ[1], path);
        if (this.LJFF.LIZ(nLEImageLJIIJ)) {
            if (nLEImageLJIIJ != null) {
                numValueOf = Integer.valueOf(nLEImageLJIIJ.LJIIL());
            }
            if (C1IGF.LJI(numValueOf)) {
                LJJLIIIJJI(nLEImageLJIIJ);
                replaceLayer.LJLJLLL();
                return;
            }
        }
        C719870S5m.LIZJ.LIZJ();
    }

    public final void LJJLIIIJILLIZJL(String str, int[] iArr, InterfaceC1777660wFd interfaceC1777660wFd) {
        Integer numValueOf;
        this.LJFF.LIZJ(this.LIZLLL);
        this.LJFF.LIZIZ(iArr);
        LJJLIIIJJI(NLEImage.LJIIJ(iArr[0], iArr[1], str));
        if (this.LJFF.LIZ(this.LIZLLL)) {
            NLEImage nLEImage = this.LIZLLL;
            if (nLEImage != null) {
                numValueOf = Integer.valueOf(nLEImage.LJIIL());
            } else {
                numValueOf = null;
            }
            if (C1IGF.LJI(numValueOf)) {
                interfaceC1777660wFd.LJFF();
                return;
            }
        }
        C719870S5m.LIZJ.LJ("[openImage] attach render and redraw failed!");
    }

    @Override // X.C0SD9
    public final void LJIJJLI(float f, float f2, float f3, float f4) {
        C0SDZ.LIZ();
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage == null) {
            return;
        }
        float[] fArr = new float[5];
        NLEImageSwigJNI.NLEImage_getCanvasTransform(nLEImage.LIZ, nLEImage, fArr);
        NLEImageSwigJNI.NLEImage_scaleCanvas(nLEImage.LIZ, nLEImage, fArr[2] * f, fArr[3] * f2);
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        ArrayList arrayList = new ArrayList(5);
        int i = 0;
        do {
            float f5 = fArr[i];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f5);
            sb.append(' ');
            arrayList.add(StringBuilderCache.release(sb));
            i++;
        } while (i < 5);
        arrayList.toString();
        c719870S5m.LIZJ();
    }

    @Override // X.C0SD9
    public final void LJI(SurfaceView surfaceView, InterfaceC1777640wFb interfaceC1777640wFb, int i, int i2, Handler handler) {
        SurfaceHolder holder;
        LJJLI().a = interfaceC1777640wFb;
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            C1IGJ c1igjLJJLI = LJJLI();
            if (c1igjLJJLI != null) {
                CallbackContextCarrier.captureAndSet(c1igjLJJLI);
            }
            holder.addCallback(c1igjLJJLI);
        }
        this.LJ = surfaceView;
        if (surfaceView != null && i > 0 && i2 > 0) {
            C1IGJ c1igjLJJLI2 = LJJLI();
            SurfaceHolder holder2 = surfaceView.getHolder();
            Intrinsics.checkNotNullExpressionValue(holder2, "getHolder(...)");
            c1igjLJJLI2.surfaceCreated(holder2);
            C1IGJ c1igjLJJLI3 = LJJLI();
            SurfaceHolder holder3 = surfaceView.getHolder();
            Intrinsics.checkNotNullExpressionValue(holder3, "getHolder(...)");
            c1igjLJJLI3.surfaceChanged(holder3, 3, i, i2);
        }
    }

    @Override // X.C0SD9
    public final Integer addImageSticker(String path, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(path, "path");
        NLEImage nLEImage = this.LIZLLL;
        if (nLEImage == null) {
            return -1;
        }
        C1IG7 c1ig7 = new C1IG7(path, null);
        int iLJFF = LJJLIIIJ().LJFF(c1ig7);
        if (iLJFF <= 0) {
            return Integer.valueOf(iLJFF);
        }
        if (LJJLI().b != null && LJJLI().c != null) {
            Float f5 = LJJLI().b;
            Intrinsics.checkNotNull(f5);
            float fFloatValue = f5.floatValue();
            Float f6 = LJJLI().c;
            Intrinsics.checkNotNull(f6);
            C1IGF.LIZLLL(nLEImage, fFloatValue, f6.floatValue());
            float[] canvasBounds = C1IGF.LIZIZ;
            Intrinsics.checkNotNullParameter(canvasBounds, "canvasBounds");
            float[] fArr = new float[8];
            nLEImage.LJ(c1ig7.LIZ, fArr);
            float fLJFF = C1IGF.LJFF(fArr);
            float fLJ = C1IGF.LJ(fArr);
            float[] fArr2 = C1IGF.LIZ;
            NLEImageSwigJNI.NLEImage_getCanvasTransform(nLEImage.LIZ, nLEImage, fArr2);
            C719870S5m c719870S5m = C719870S5m.LIZJ;
            ArrayList arrayList = new ArrayList(5);
            int i = 0;
            do {
                float f7 = fArr2[i];
                StringBuilder sb = StringBuilderCache.get();
                sb.append(f7);
                sb.append(' ');
                arrayList.add(StringBuilderCache.release(sb));
                i++;
            } while (i < 5);
            arrayList.toString();
            c719870S5m.LIZJ();
            Pair pair = TuplesKt.to(Float.valueOf(nLEImage.LJIIIIZZ() * fArr2[2]), Float.valueOf(nLEImage.LIZJ() * fArr2[3]));
            float fFloatValue2 = ((Number) pair.getFirst()).floatValue();
            float fFloatValue3 = ((Number) pair.getSecond()).floatValue();
            float f8 = f3 * fFloatValue2;
            float f9 = f4 * fFloatValue3;
            c1ig7.LIZLLL = f8 / fLJFF;
            c1ig7.LJ = f9 / fLJ;
            float f10 = 2;
            float f11 = (fFloatValue3 * f2) + canvasBounds[3] + (f9 / f10);
            float f12 = (f * fFloatValue2) + canvasBounds[0] + (f8 / f10);
            C719870S5m c719870S5m2 = C719870S5m.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[fillImageStickerInfo] yOffset:");
            sb2.append(f11);
            sb2.append(" xOffset:");
            sb2.append(f12);
            StringBuilderCache.release(sb2);
            c719870S5m2.LIZJ();
            C1IGH c1ighLIZIZ = C1IGG.LIZIZ(nLEImage, f12, f11);
            if (c1ighLIZIZ != null) {
                float f13 = c1ighLIZIZ.LIZ;
                float f14 = c1ighLIZIZ.LIZIZ;
                c1ig7.LIZIZ = f13;
                c1ig7.LIZJ = f14;
            }
        }
        LJJLIIIJ().LIZJ(c1ig7);
        NLEImageSwigJNI.NLEImage_layout(nLEImage.LIZ, nLEImage);
        return Integer.valueOf(iLJFF);
    }

    @Override // X.C0SD9
    public final void LJJIJLIJ(String bufferPath, String filePath, int i, int i2, int i3, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        C0SDZ.LIZ();
    }

    @Override // X.C0SD9
    public final void LJJJJLL(String bufferPath, String filePath, int i, int i2, int i3, InterfaceC1777670wFe replaceLayer) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        C0SDZ.LIZ();
    }

    @Override // X.C0SD9
    public final void LJJIIJZLJL(String bufferPath, String filePath, int i, int i2, int i3, C721630SCg addNewLayer) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        if (i3 == 90 || i3 == 270) {
            i2 = i;
            i = i2;
        }
        LJJLIIIJILLIZJL(filePath, new int[]{i, i2}, addNewLayer);
        C0SDZ.LIZ();
    }

    @Override // X.C0SD9
    public final void LIZLLL(String bufferPath, String filePath, int i, int i2, int i3, C721650SCi replaceLayer, boolean z) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        LJJJLL(filePath, i3, replaceLayer);
    }
}
