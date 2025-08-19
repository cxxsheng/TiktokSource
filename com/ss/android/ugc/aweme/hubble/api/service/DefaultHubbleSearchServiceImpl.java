package com.ss.android.ugc.aweme.hubble.api.service;

import android.content.Context;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DefaultHubbleSearchServiceImpl implements IHubbleSearchService {
    public static DefaultHubbleSearchServiceImpl LJIILIIL() {
        return new DefaultHubbleSearchServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LJII(JsonObject clientExtraParams) {
        Intrinsics.checkNotNullParameter(clientExtraParams, "clientExtraParams");
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LJIIIIZZ(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.hubble.api.service.IHubbleSearchService
    public void onLaunchLogEvent(String str, String str2) {
    }

    public static IHubbleSearchService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHubbleSearchService.class, false);
        if (serviceFromMap != null) {
            return (IHubbleSearchService) serviceFromMap;
        }
        return new DefaultHubbleSearchServiceImpl();
    }
}
