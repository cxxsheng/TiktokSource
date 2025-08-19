package com.ss.android.ugc.aweme.teen.albumfeed.services;

import com.ss.android.ugc.aweme.teen.albumfeed.api.ITeenAlbumService;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumApi;
import com.ss.android.ugc.aweme.teen.base.model.TeenCollectAlbumsResponse;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public final class TeenAlbumServiceImpl implements ITeenAlbumService {
    public static volatile TeenAlbumServiceImpl LIZ;

    public static TeenAlbumServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenAlbumServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenAlbumServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.albumfeed.api.ITeenAlbumService
    public final Observable<TeenCollectAlbumsResponse> getCollectedAlbums(long j, int i, String str) {
        return ((TeenAlbumApi.ITeenAlbumApi) TeenAlbumApi.LIZ.getValue()).getCollectedAlbums(j, i, str);
    }
}
