package com.bytedance.android.shopping.gallery2;

import X.C334730CxY;
import X.C343520DRz;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.gallery2.IndexIndicator;
import com.bytedance.android.ec.core.gallery2.TitleIndicator;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class GalleryViewer extends PhotoViewerDialog implements TransitionListener {
    public final C343520DRz galleyAdapter;
    public final IndexIndicator indexIndicator;
    public final TitleIndicator titleIndicator;

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void onTransitionBegin(int i) {
    }

    public void onTransitionChanged(int i, float f) {
    }

    public void onTransitionEnd(int i) {
    }

    public final C343520DRz getGalleyAdapter() {
        return this.galleyAdapter;
    }

    public final IndexIndicator getIndexIndicator() {
        return this.indexIndicator;
    }

    public final TitleIndicator getTitleIndicator() {
        return this.titleIndicator;
    }

    public void setOpenLocation(int i) {
        this.galleyAdapter.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryViewer(Context context, C343520DRz galleyAdapter) {
        super(context, galleyAdapter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(galleyAdapter, "galleyAdapter");
        this.galleyAdapter = galleyAdapter;
        galleyAdapter.addTransitionListener(this);
        IndexIndicator indexIndicator = new IndexIndicator(context, null, 0);
        this.indexIndicator = indexIndicator;
        TitleIndicator titleIndicator = new TitleIndicator(context, null, 0);
        this.titleIndicator = titleIndicator;
        addIndicatorView(indexIndicator);
        addIndicatorView(titleIndicator);
    }

    public void setMedias(List<? extends GalleryModel> medias, boolean z) {
        C334730CxY c334730CxY;
        Intrinsics.checkNotNullParameter(medias, "medias");
        C343520DRz c343520DRz = this.galleyAdapter;
        c343520DRz.b = medias;
        if (c343520DRz instanceof C334730CxY) {
            c334730CxY = (C334730CxY) c343520DRz;
        } else {
            c334730CxY = null;
        }
        boolean z2 = false;
        if (c334730CxY != null && c334730CxY.LLLLLIL()) {
            z2 = true;
        }
        if (z && z2) {
            this.indexIndicator.setCount(medias.size() + 1);
        } else {
            this.indexIndicator.setCount(medias.size());
        }
    }

    public static /* synthetic */ void setMedias$default(GalleryViewer galleryViewer, List list, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            galleryViewer.setMedias(list, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setMedias");
    }
}
