package com.bytedance.ies.ugc.aweme.photos.service;

import X.InterfaceC1395540mJJ;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotosProgressService implements IPhotosProgressService {
    public static final PhotosProgressService INSTANCE = new PhotosProgressService();
    public final /* synthetic */ IPhotosProgressService LIZ = PhotosService.LIZIZ.getPhotosProgressService();

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
    public final InterfaceC1395540mJJ LIZ(View view, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.LIZ.LIZ(view, attributeSet);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
    public final int LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
    public final boolean LIZLLL(boolean z) {
        return this.LIZ.LIZLLL(z);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
    public boolean checkShowNotesDotLineIndicator(Aweme aweme) {
        return this.LIZ.checkShowNotesDotLineIndicator(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
    public ICustomProgressBar getNotesPhotosProgressBar(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return this.LIZ.getNotesPhotosProgressBar(container);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
    public int getNotesPhotosProgressLayout() {
        return this.LIZ.getNotesPhotosProgressLayout();
    }
}
