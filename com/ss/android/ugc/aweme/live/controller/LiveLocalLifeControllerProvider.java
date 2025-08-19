package com.ss.android.ugc.aweme.live.controller;

import X.InterfaceC1447630nfK;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveLocalLifeControllerProvider implements ILiveMergeRoomControllerProvider {
    public static final LiveLocalLifeControllerProvider LIZ = new LiveLocalLifeControllerProvider();
    public static final LiveLocalLifeControllerProvider$roomControllerCache$1 LIZIZ = new LiveLocalLifeControllerProvider$roomControllerCache$1();

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final String businessType() {
        return "LiveLocalLifeControllerProvider";
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final InterfaceC1447630nfK getStartLivePreviewController() {
        return new InterfaceC1447630nfK() { // from class: X.1GdM
            @Override // X.InterfaceC1447630nfK
            public final void LIZ(C2344331Giy handler) {
                Intrinsics.checkNotNullParameter(handler, "handler");
            }

            @Override // X.InterfaceC1447630nfK
            public final void LIZIZ(UserState userState) {
                Intrinsics.checkNotNullParameter(userState, "userState");
            }

            @Override // X.InterfaceC1447630nfK
            public final void onContextAttached(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1447630nfK
            public final void onCreate() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onDestroy() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onDestroyView() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onStart() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onStop() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onViewCreated() {
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final /* bridge */ /* synthetic */ ILiveRoomController getController(String str, String str2) {
        return LIZ(str, str2);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final void substituteClearLiveRoomController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        substituteClearLiveRoomController(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    public static LiveLocalLifeControllerManager LIZ(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return LIZJ(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public final /* bridge */ /* synthetic */ ILiveRoomController getController(String str, String str2, ILiveRoomControllerProvider.ProviderSource providerSource) {
        return LIZJ(str, str2, providerSource);
    }

    public static LiveLocalLifeControllerManager LIZJ(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        LiveLocalLifeControllerProvider$roomControllerCache$1 liveLocalLifeControllerProvider$roomControllerCache$1 = LIZIZ;
        Object liveLocalLifeControllerManager = liveLocalLifeControllerProvider$roomControllerCache$1.get((Object) uniqueKey);
        if (liveLocalLifeControllerManager == null) {
            liveLocalLifeControllerManager = new LiveLocalLifeControllerManager(roomId, uniqueKey);
            liveLocalLifeControllerProvider$roomControllerCache$1.put(uniqueKey, liveLocalLifeControllerManager);
        }
        return (LiveLocalLifeControllerManager) liveLocalLifeControllerManager;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public final void substituteClearLiveRoomController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomId =");
        sb.append(roomId);
        sb.append(" removeController}");
        ALogger.i("LiveLocalLifeControllerProvider", StringBuilderCache.release(sb));
        LIZIZ.remove((Object) uniqueKey);
    }
}
