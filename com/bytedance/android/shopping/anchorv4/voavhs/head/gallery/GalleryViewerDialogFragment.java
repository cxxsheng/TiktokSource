package com.bytedance.android.shopping.anchorv4.voavhs.head.gallery;

import X.C334730CxY;
import X.C343520DRz;
import android.content.Context;
import com.bytedance.android.ec.core.gallery2.IndexIndicator;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class GalleryViewerDialogFragment extends PhotoViewDialogFragment implements TransitionListener {
    public final C343520DRz galleryAdapter;
    public boolean includeVideo;
    public IndexIndicator indexIndicator;

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv4/voavhs/head/gallery/GalleryViewerDialogFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GalleryViewerDialogFragment";
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionBegin(int i) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionChanged(int i, float f) {
    }

    public void onTransitionEnd(int i) {
    }

    public final C343520DRz getGalleryAdapter() {
        return this.galleryAdapter;
    }

    public final IndexIndicator getIndexIndicator() {
        IndexIndicator indexIndicator = this.indexIndicator;
        if (indexIndicator != null) {
            return indexIndicator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("indexIndicator");
        return null;
    }

    public GalleryViewerDialogFragment() {
        this(new C343520DRz());
    }

    private final void initHostData() {
        C334730CxY c334730CxY;
        C343520DRz c343520DRz = this.galleryAdapter;
        List<? extends GalleryModel> list = c343520DRz.b;
        if (list == null) {
            return;
        }
        if (c343520DRz instanceof C334730CxY) {
            c334730CxY = (C334730CxY) c343520DRz;
        } else {
            c334730CxY = null;
        }
        boolean z = false;
        if (c334730CxY != null && c334730CxY.LLLLLIL()) {
            z = true;
        }
        if (this.includeVideo && z) {
            getIndexIndicator().setCount(list.size() + 1);
        } else {
            getIndexIndicator().setCount(list.size());
        }
    }

    public final void setIndexIndicator(IndexIndicator indexIndicator) {
        Intrinsics.checkNotNullParameter(indexIndicator, "<set-?>");
        this.indexIndicator = indexIndicator;
    }

    public void setOpenLocation(int i) {
        this.galleryAdapter.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryViewerDialogFragment(C343520DRz galleryAdapter) {
        super(galleryAdapter);
        Intrinsics.checkNotNullParameter(galleryAdapter, "galleryAdapter");
        this.galleryAdapter = galleryAdapter;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment
    public void initAllViews(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.initAllViews(context);
        this.galleryAdapter.addTransitionListener(this);
        setIndexIndicator(new IndexIndicator(context, null, 0));
        addIndicatorView(getIndexIndicator());
        initHostData();
    }

    public void setMedias(List<? extends GalleryModel> medias, boolean z) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        this.galleryAdapter.b = medias;
        this.includeVideo = z;
    }

    public static /* synthetic */ void setMedias$default(GalleryViewerDialogFragment galleryViewerDialogFragment, List list, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            galleryViewerDialogFragment.setMedias(list, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setMedias");
    }
}
