package com.bytedance.android.shopping.gallery2.newgallery;

import X.C0DS0;
import X.C334730CxY;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.gallery2.IndexIndicator;
import com.bytedance.android.ec.core.gallery2.TitleIndicator;
import com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class NewGalleryViewer extends CommentPagePhotoViewerDialog implements TransitionListener {
    public final C0DS0 galleyAdapter;
    public final IndexIndicator indexIndicator;
    public final TitleIndicator titleIndicator;

    @Override // com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionBegin(int i) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionChanged(int i, float f) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
    }

    public final C0DS0 getGalleyAdapter() {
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

    public final TransitionViewHolder getHolder(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = getPager().findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition instanceof TransitionViewHolder) {
            return (TransitionViewHolder) viewHolderFindViewHolderForAdapterPosition;
        }
        return null;
    }

    @Override // com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog
    public void onPageSelected(final int i) {
        super.onPageSelected(i);
        TransitionViewHolder holder = getHolder(i);
        if (holder != null) {
            this.galleyAdapter.LLLLLIL(holder);
        } else {
            TimonTransmit.android_view_View_post(getPager(), new Runnable() { // from class: X.0DRF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TransitionViewHolder holder2 = this.a.getHolder(i);
                    if (holder2 != null) {
                        this.a.getGalleyAdapter().LLLLLIL(holder2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog
    public void onPageUnSelected(final int i) {
        super.onPageUnSelected(i);
        TransitionViewHolder holder = getHolder(i);
        if (holder != null) {
            this.galleyAdapter.LLLLLILLIL(holder);
        } else {
            TimonTransmit.android_view_View_post(getPager(), new Runnable() { // from class: X.0DRG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TransitionViewHolder holder2 = this.a.getHolder(i);
                    if (holder2 != null) {
                        this.a.getGalleyAdapter().LLLLLILLIL(holder2);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewGalleryViewer(Context context, C0DS0 galleyAdapter) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public void setMedias(List<? extends GalleryModel> medias, boolean z) {
        C334730CxY c334730CxY;
        Intrinsics.checkNotNullParameter(medias, "medias");
        C0DS0 c0ds0 = this.galleyAdapter;
        c0ds0.b = medias;
        if (c0ds0 instanceof C334730CxY) {
            c334730CxY = (C334730CxY) c0ds0;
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

    public static /* synthetic */ void setMedias$default(NewGalleryViewer newGalleryViewer, List list, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            newGalleryViewer.setMedias(list, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setMedias");
    }
}
