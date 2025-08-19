package com.bytedance.ies.ugc.aweme;

import com.bytedance.ies.ugc.aweme.slides.ab.AWEPadAlbumDetailAdapt2;
import com.ss.android.ugc.aweme.search.api.IPhotoDetailService;

/* loaded from: classes18.dex */
public final class PhotoSearchServiceImpl implements IPhotoDetailService {
    public static volatile PhotoSearchServiceImpl LIZ;

    public static PhotoSearchServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PhotoSearchServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PhotoSearchServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.IPhotoDetailService
    public final boolean LIZ() {
        return AWEPadAlbumDetailAdapt2.LIZ();
    }
}
