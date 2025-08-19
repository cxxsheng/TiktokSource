package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosProgressService;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public /* synthetic */ class SearchMixVideoViewHolder$bindPhotoAlbumProgressBar$1$1 extends FunctionReferenceImpl implements Function1<ViewGroup, ICustomProgressBar> {
    public SearchMixVideoViewHolder$bindPhotoAlbumProgressBar$1$1(Object obj) {
        super(1, obj, PhotosProgressService.class, "getNotesPhotosProgressBar", "getNotesPhotosProgressBar(Landroid/view/ViewGroup;)Lcom/ss/android/ugc/aweme/familiar/feed/api/ui/ICustomProgressBar;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ICustomProgressBar invoke(ViewGroup p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((PhotosProgressService) this.receiver).getNotesPhotosProgressBar(p0);
    }
}
