package com.bytedance.android.shopping.anchorv4.voavhs.detailimages;

import X.C0BO7;
import X.C0DRK;
import X.C0DVH;
import X.C0DVN;
import X.C334730CxY;
import X.C343520DRz;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.shopping.gallery2.GalleryViewer;
import java.util.List;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4DetailImageGalleryViewer extends GalleryViewer {
    public final C0BO7 detailImageIndicator;

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionBegin(int i) {
    }

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionChanged(int i, float f) {
    }

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
    }

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer
    public void setOpenLocation(int i) {
        getGalleyAdapter().a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4DetailImageGalleryViewer(Context context) {
        C0DVH c0dvh;
        C0DVH c0dvh2;
        super(context, new C0DVH(context));
        Intrinsics.checkNotNullParameter(context, "context");
        removeIndicatorView(getIndexIndicator());
        C0BO7 c0bo7 = new C0BO7(context, null, 0);
        this.detailImageIndicator = c0bo7;
        addIndicatorView(c0bo7);
        c0bo7.setCloseListener(new ALambdaS838S0100000_7(this, 436));
        C343520DRz galleyAdapter = getGalleyAdapter();
        if ((galleyAdapter instanceof C0DVH) && (c0dvh2 = (C0DVH) galleyAdapter) != null) {
            c0dvh2.h = new C0DVN() { // from class: X.0DRI
                @Override // X.C0DVN
                public final void LIZIZ() {
                    this.LIZ.dismiss();
                }

                @Override // X.C0DVN
                public final void LIZ() {
                    this.LIZ.detailImageIndicator.setVisibility(8);
                }

                @Override // X.C0DVN
                public final void onMoveEnd() {
                    this.LIZ.detailImageIndicator.setVisibility(0);
                }
            };
        }
        C343520DRz galleyAdapter2 = getGalleyAdapter();
        if ((galleyAdapter2 instanceof C0DVH) && (c0dvh = (C0DVH) galleyAdapter2) != null) {
            c0dvh.i = new C0DRK() { // from class: X.0DRJ
                @Override // X.C0DRK
                public final void setVisible(boolean z) {
                    this.LIZ.detailImageIndicator.setIndexVisible(z);
                }
            };
        }
    }

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer
    public void setMedias(List<? extends GalleryModel> medias, boolean z) {
        C334730CxY c334730CxY;
        Intrinsics.checkNotNullParameter(medias, "medias");
        getGalleyAdapter().b = medias;
        C343520DRz galleyAdapter = getGalleyAdapter();
        if (galleyAdapter instanceof C334730CxY) {
            c334730CxY = (C334730CxY) galleyAdapter;
        } else {
            c334730CxY = null;
        }
        boolean z2 = false;
        if (c334730CxY != null && c334730CxY.LLLLLIL()) {
            z2 = true;
        }
        if (z && z2) {
            this.detailImageIndicator.setCount(medias.size() + 1);
        } else {
            this.detailImageIndicator.setCount(medias.size());
        }
    }
}
