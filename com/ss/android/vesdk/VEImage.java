package com.ss.android.vesdk;

import X.C02P1;
import X.C0SDS;
import X.C1777580wFV;
import X.C721660SCj;
import X.C721750SCs;
import X.InterfaceC1777640wFb;
import X.InterfaceC1777650wFc;
import X.InterfaceC1777660wFd;
import X.InterfaceC1777710wFi;
import X.InterfaceC1777720wFj;
import X.InterfaceC1777730wFk;
import X.InterfaceC1777740wFl;
import Y.ARunnableS9S0210000_35;
import Y.ARunnableS9S1201000_35;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.vesdk.VESurfaceCallback;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class VEImage {
    public static final /* synthetic */ int LJIIJ = 0;
    public SurfaceView LIZ;
    public InterfaceC1777640wFb LIZIZ;
    public VESurfaceCallback LIZJ;
    public InterfaceC1777650wFc LIZLLL;
    public InterfaceC1777740wFl LJ;
    public InterfaceC1777720wFj LJFF;
    public InterfaceC1777730wFk LJI;
    public InterfaceC1777710wFi LJII;
    public final List<Runnable> LJIIIIZZ;
    public TEImageInterface LJIIIZ;

    /* loaded from: classes10.dex */
    public enum VEImageInstanceType {
        VEImageInstanceTypeUnknown,
        VEImageInstanceTypeNormalDisplay,
        VEImageInstanceTypeNormalPublish
    }

    static {
        new C0SDS();
    }

    public VEImage() {
        this(null, null, 7);
    }

    public final void LIZJ() {
        TEImageInterface tEImageInterface = this.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.confrimOriginalLayerParams();
        }
    }

    public final void LIZLLL() {
        SurfaceHolder holder;
        TEImageInterface tEImageInterface = this.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.destoryVEImage();
        }
        SurfaceView surfaceView = this.LIZ;
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            holder.removeCallback(this.LIZJ);
        }
        this.LIZ = null;
        this.LJIIIZ = null;
    }

    public final void LJ(InterfaceC1777650wFc interfaceC1777650wFc, boolean z) {
        if (this.LIZJ.d != VESurfaceCallback.SurfaceState.Changed) {
            ((ArrayList) this.LJIIIIZZ).add(new ARunnableS9S0210000_35(this, z, interfaceC1777650wFc, 1));
        } else {
            TEImageInterface tEImageInterface = this.LJIIIZ;
            if (tEImageInterface != null) {
                tEImageInterface.renderLayerQueue(z);
            }
            if (interfaceC1777650wFc == null) {
                return;
            }
            interfaceC1777650wFc.LIZ();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final C721660SCj LJIIIIZZ(boolean z, boolean z2) {
        String strQueryLayerParams;
        TEImageInterface tEImageInterface = this.LJIIIZ;
        if (tEImageInterface == null || (strQueryLayerParams = tEImageInterface.queryLayerParams(z, z2)) == null) {
            return null;
        }
        C721660SCj c721660SCj = new C721660SCj();
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) strQueryLayerParams, new String[]{";"}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (Intrinsics.areEqual(listSplit$default.get(1), "nan")) {
                return null;
            }
            String str = (String) listSplit$default.get(0);
            switch (str.hashCode()) {
                case -1221029593:
                    if (str.equals("height")) {
                        c721660SCj.LJII = Float.parseFloat((String) listSplit$default.get(1));
                    } else {
                        continue;
                    }
                case -400605432:
                    if (str.equals("pointld")) {
                        break;
                    } else {
                        continue;
                    }
                case -400605415:
                    if (str.equals("pointlu")) {
                        break;
                    } else {
                        continue;
                    }
                case -400605246:
                    if (str.equals("pointrd")) {
                        break;
                    } else {
                        continue;
                    }
                case -400605229:
                    if (str.equals("pointru")) {
                        break;
                    } else {
                        continue;
                    }
                case -41955764:
                    if (str.equals("layerId")) {
                        c721660SCj.LJIIIZ = (String) listSplit$default.get(1);
                    } else {
                        continue;
                    }
                case -40300674:
                    if (str.equals("rotation")) {
                        c721660SCj.LJIIIIZZ = Float.parseFloat((String) listSplit$default.get(1));
                    } else {
                        continue;
                    }
                case 113126854:
                    if (str.equals("width")) {
                        c721660SCj.LJI = Float.parseFloat((String) listSplit$default.get(1));
                    } else {
                        continue;
                    }
                case 747804969:
                    if (str.equals("position")) {
                        break;
                    } else {
                        continue;
                    }
                case 1910893003:
                    if (str.equals("scaleXY")) {
                        break;
                    } else {
                        continue;
                    }
            }
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            if (Intrinsics.areEqual(listSplit$default2.get(0), "nan") || Intrinsics.areEqual(listSplit$default2.get(1), "nan")) {
                return null;
            }
            C721750SCs c721750SCs = new C721750SCs();
            c721750SCs.LIZ = Float.parseFloat((String) listSplit$default2.get(0));
            c721750SCs.LIZIZ = Float.parseFloat((String) listSplit$default2.get(1));
            String str2 = (String) listSplit$default.get(0);
            switch (str2.hashCode()) {
                case -400605432:
                    if (!str2.equals("pointld")) {
                        break;
                    } else {
                        c721660SCj.LIZIZ = c721750SCs;
                        break;
                    }
                case -400605415:
                    if (!str2.equals("pointlu")) {
                        break;
                    } else {
                        c721660SCj.LIZ = c721750SCs;
                        break;
                    }
                case -400605246:
                    if (!str2.equals("pointrd")) {
                        break;
                    } else {
                        c721660SCj.LIZJ = c721750SCs;
                        break;
                    }
                case -400605229:
                    if (!str2.equals("pointru")) {
                        break;
                    } else {
                        c721660SCj.LIZLLL = c721750SCs;
                        break;
                    }
                case 747804969:
                    if (!str2.equals("position")) {
                        break;
                    } else {
                        c721660SCj.LJ = c721750SCs;
                        break;
                    }
                case 1910893003:
                    if (!str2.equals("scaleXY")) {
                        break;
                    } else {
                        c721660SCj.LJFF = c721750SCs;
                        break;
                    }
            }
        }
        return c721660SCj;
    }

    public final void LIZIZ(String path, int i, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        TEImageInterface tEImageInterface = this.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.addNewLayer(path, i, true);
        }
        addNewLayer.LJFF();
        LIZJ();
        TEImageInterface tEImageInterface2 = this.LJIIIZ;
        if (tEImageInterface2 != null) {
            tEImageInterface2.renderLayerQueue(true);
        }
    }

    public VEImage(SurfaceView surfaceView, C1777580wFV c1777580wFV, int i) {
        SurfaceHolder holder;
        surfaceView = (i & 1) != 0 ? null : surfaceView;
        c1777580wFV = (i & 2) != 0 ? null : c1777580wFV;
        this.LIZ = surfaceView;
        this.LIZIZ = c1777580wFV;
        this.LIZJ = new VESurfaceCallback(this, c1777580wFV, null);
        this.LJIIIIZZ = new ArrayList();
        SurfaceView surfaceView2 = this.LIZ;
        if (surfaceView2 != null && (holder = surfaceView2.getHolder()) != null) {
            VESurfaceCallback vESurfaceCallback = this.LIZJ;
            if (vESurfaceCallback != null) {
                CallbackContextCarrier.captureAndSet(vESurfaceCallback);
            }
            holder.addCallback(vESurfaceCallback);
        }
    }

    public final void LIZ(String path, int i, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        if (this.LIZJ.d != VESurfaceCallback.SurfaceState.Changed) {
            ((ArrayList) this.LJIIIIZZ).add(new ARunnableS9S1201000_35(i, path, this, addNewLayer, 0));
        } else {
            TEImageInterface tEImageInterface = this.LJIIIZ;
            if (tEImageInterface != null) {
                tEImageInterface.addNewLayer(path, i, false);
            }
            addNewLayer.LJFF();
            LIZJ();
            LJ(this.LIZLLL, false);
        }
    }

    public static int LJI(VEImage vEImage, String path, boolean z, boolean z2, int i) {
        int iSaveCurrentImage;
        int i2 = 0;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            i2 = 100;
        }
        vEImage.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        System.currentTimeMillis();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            iSaveCurrentImage = -1;
        } else {
            iSaveCurrentImage = tEImageInterface.saveCurrentImage(path, z, z2, i2);
        }
        System.currentTimeMillis();
        return iSaveCurrentImage;
    }

    public static void LJII(VEImage vEImage, int i, int i2, boolean z, VEImageInstanceType veImageInstanceType, VEImageCacheManager vEImageCacheManager, int i3) {
        VEImageCacheManager vEImageCacheManager2 = vEImageCacheManager;
        boolean z2 = z;
        int i4 = i2;
        int i5 = i;
        if ((i3 & 1) != 0) {
            i5 = 0;
        }
        if ((i3 & 2) != 0) {
            i4 = 0;
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        if ((i3 & 16) != 0) {
            veImageInstanceType = VEImageInstanceType.VEImageInstanceTypeNormalPublish;
        }
        if ((i3 & 32) != 0) {
            vEImageCacheManager2 = null;
        }
        Intrinsics.checkNotNullParameter(veImageInstanceType, "veImageInstanceType");
        vEImage.LJIIIZ = TEImageInterface.createVEImage(i5, i4, z2, false, veImageInstanceType.ordinal(), vEImageCacheManager2);
        vEImage.LJ = (InterfaceC1777740wFl) C02P1.LIZLLL("com.ss.android.vesdk.VEImageVectorInvoker", new Class[]{VEImage.class}, vEImage);
        vEImage.LJFF = (InterfaceC1777720wFj) C02P1.LIZLLL("com.ss.android.vesdk.VEImageBrushInvoker", new Class[]{VEImage.class}, vEImage);
        vEImage.LJI = (InterfaceC1777730wFk) C02P1.LIZLLL("com.ss.android.vesdk.VEImageUndoRedoInvoker", new Class[]{VEImage.class}, vEImage);
        vEImage.LJII = (InterfaceC1777710wFi) C02P1.LIZLLL("com.ss.android.vesdk.VEImageALGCallbackInvoker", new Class[]{VEImage.class}, vEImage);
    }
}
