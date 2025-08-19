package com.ss.ugc.android.cachalot.api;

import X.InterfaceC898080Z4x;
import com.google.gson.Gson;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotInnerDefault implements ICachalotInner {
    @Override // com.ss.ugc.android.cachalot.api.ICachalotInner
    public final Gson getGson() {
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.api.ICachalotInner
    public final InterfaceC898080Z4x LIZ(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        return new InterfaceC898080Z4x() { // from class: X.0Z6n
            public boolean a;

            @Override // X.InterfaceC898080Z4x
            public final void LIZIZ(FeedModel nextPageModel) {
                Intrinsics.checkNotNullParameter(nextPageModel, "nextPageModel");
            }

            @Override // X.InterfaceC898080Z4x
            public final boolean LJFF() {
                return this.a;
            }

            @Override // X.InterfaceC898080Z4x
            public final List<FeedStructModel> LJI() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC898080Z4x
            public final void LIZJ(boolean z) {
                this.a = z;
            }
        };
    }
}
