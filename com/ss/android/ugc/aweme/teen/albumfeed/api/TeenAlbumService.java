package com.ss.android.ugc.aweme.teen.albumfeed.api;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.teen.base.model.TeenCollectAlbumsResponse;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TeenAlbumService implements ITeenAlbumService {
    public static final TeenAlbumService INSTANCE = new TeenAlbumService();
    public final /* synthetic */ ITeenAlbumService LIZ;

    @Override // com.ss.android.ugc.aweme.teen.albumfeed.api.ITeenAlbumService
    public Observable<TeenCollectAlbumsResponse> getCollectedAlbums(long j, int i, String str) {
        return this.LIZ.getCollectedAlbums(j, i, str);
    }

    public TeenAlbumService() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        this.LIZ = (ITeenAlbumService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ITeenAlbumService.class));
    }
}
