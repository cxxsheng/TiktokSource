package kotlin.jvm.internal;

import X.AbstractC333320CvH;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryLayerItemStateManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS17S0100001_7 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S0100001_7 aLambdaS17S0100001_7, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        GalleryLayerItemStateManager galleryLayerItemStateManager = (GalleryLayerItemStateManager) aLambdaS17S0100001_7.l0;
        List<AbstractC333320CvH> list = galleryLayerItemStateManager.LJIIIZ;
        float f = aLambdaS17S0100001_7.f1;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            AbstractC333320CvH abstractC333320CvH = (AbstractC333320CvH) it.next();
            int i = galleryLayerItemStateManager.LJIILL;
            if (abstractC333320CvH.LIZIZ.LIZ && abstractC333320CvH.LIZ(i)) {
                GalleryLayerItemStateManager.LJIIIZ(abstractC333320CvH.LIZ, fFloatValue, f, abstractC333320CvH);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0100001_7 aLambdaS17S0100001_7, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        GalleryLayerItemStateManager galleryLayerItemStateManager = (GalleryLayerItemStateManager) aLambdaS17S0100001_7.l0;
        List<AbstractC333320CvH> list = galleryLayerItemStateManager.LJIIIZ;
        float f = aLambdaS17S0100001_7.f1;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            AbstractC333320CvH abstractC333320CvH = (AbstractC333320CvH) it.next();
            if (galleryLayerItemStateManager.LIZIZ) {
                int i = galleryLayerItemStateManager.LJIILL;
                if (abstractC333320CvH.LIZIZ.LIZJ && abstractC333320CvH.LIZ(i)) {
                    int i2 = galleryLayerItemStateManager.LJIILL;
                    if (!abstractC333320CvH.LIZIZ.LIZ || !abstractC333320CvH.LIZ(i2)) {
                        GalleryLayerItemStateManager.LJIIIZ(abstractC333320CvH.LIZ, fFloatValue, f, abstractC333320CvH);
                    }
                }
            } else {
                int i3 = galleryLayerItemStateManager.LJIILL;
                if (abstractC333320CvH.LIZIZ.LIZJ && abstractC333320CvH.LIZ(i3)) {
                    GalleryLayerItemStateManager.LJIIIZ(abstractC333320CvH.LIZ, fFloatValue, f, abstractC333320CvH);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0100001_7 aLambdaS17S0100001_7, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        GalleryLayerItemStateManager galleryLayerItemStateManager = (GalleryLayerItemStateManager) aLambdaS17S0100001_7.l0;
        List<AbstractC333320CvH> list = galleryLayerItemStateManager.LJIIIZ;
        float f = aLambdaS17S0100001_7.f1;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            AbstractC333320CvH abstractC333320CvH = (AbstractC333320CvH) it.next();
            if (galleryLayerItemStateManager.LIZIZ) {
                int i = galleryLayerItemStateManager.LJIILL;
                if (abstractC333320CvH.LIZIZ.LIZIZ && abstractC333320CvH.LIZ(i)) {
                    int i2 = galleryLayerItemStateManager.LJIILL;
                    if (!abstractC333320CvH.LIZIZ.LIZ || !abstractC333320CvH.LIZ(i2)) {
                        GalleryLayerItemStateManager.LJIIIZ(abstractC333320CvH.LIZ, fFloatValue, f, abstractC333320CvH);
                    }
                }
            } else {
                int i3 = galleryLayerItemStateManager.LJIILL;
                if (abstractC333320CvH.LIZIZ.LIZIZ && abstractC333320CvH.LIZ(i3)) {
                    GalleryLayerItemStateManager.LJIIIZ(abstractC333320CvH.LIZ, fFloatValue, f, abstractC333320CvH);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0100001_7(GalleryLayerItemStateManager galleryLayerItemStateManager, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = galleryLayerItemStateManager;
        this.f1 = f;
    }
}
