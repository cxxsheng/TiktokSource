package com.ss.android.ugc.aweme.live_ad.room;

import X.C19GG;
import X.C19H6;
import X.C936340aMf;
import X.InterfaceC1447630nfK;
import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live_ad.experiment.LiveAdControllerProviderEvictAB;
import com.ss.android.ugc.aweme.live_ad.room.controller.LiveAdRoomController;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class LiveAdControllerProvider implements ILiveMergeRoomControllerProvider {
    public static final LiveAdControllerProvider INSTANCE = new LiveAdControllerProvider();
    public static final C19H6 roomControllerCache = new LruCache<String, ILiveRoomController>() { // from class: X.19H6
        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, String str, ILiveRoomController iLiveRoomController, ILiveRoomController iLiveRoomController2) {
            String str2 = str;
            super.entryRemoved(z, str2, iLiveRoomController, iLiveRoomController2);
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("out of cache capacity, roomId = ");
                sb.append(str2);
                C936340aMf.LIZ("Provider", StringBuilderCache.release(sb));
            }
        }
    };

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public String businessType() {
        return "LiveAdControllerProvider";
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public InterfaceC1447630nfK getStartLivePreviewController() {
        return new InterfaceC1447630nfK() { // from class: X.19H8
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

    public final void clearRoomControllerCache() {
        if (((Boolean) LiveAdControllerProviderEvictAB.LIZ.getValue()).booleanValue()) {
            C936340aMf.LIZ("Provider", "clear all cache");
            roomControllerCache.evictAll();
        }
    }

    public final ILiveRoomController catchController(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return roomControllerCache.get(uniqueKey);
    }

    public final void removeController(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy => uniqueKey =");
        sb.append(uniqueKey);
        sb.append(" removeController");
        C936340aMf.LIZ("Provider", StringBuilderCache.release(sb));
        roomControllerCache.remove(uniqueKey);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public ILiveRoomController getController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return getController(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public void substituteClearLiveRoomController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("substituteClearLiveRoomController, uniqueKey = ");
        sb.append(uniqueKey);
        sb.append(", roomId =");
        sb.append(roomId);
        sb.append(" removeController");
        C936340aMf.LIZ("Provider", StringBuilderCache.release(sb));
        substituteClearLiveRoomController(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public void substituteClearLiveRoomController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (bool = (Boolean) liveService.getLiveSettingValue("live_room_controller_remove_switch", Boolean.TRUE)) == null || bool.booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("substituteClearLiveRoomController, remove uniqueKey = ");
            sb.append(uniqueKey);
            C936340aMf.LIZ("Provider", StringBuilderCache.release(sb));
            roomControllerCache.remove(uniqueKey);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public ILiveRoomController getController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!TextUtils.equals(uniqueKey, C19GG.LIZJ)) {
            C19GG.LIZJ = uniqueKey;
        }
        C19H6 c19h6 = roomControllerCache;
        ILiveRoomController iLiveRoomController = c19h6.get(uniqueKey);
        if (iLiveRoomController != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hit cache, roomId = ");
            sb.append(roomId);
            sb.append(", uniqueKey = ");
            sb.append(uniqueKey);
            C936340aMf.LIZ("Provider", StringBuilderCache.release(sb));
            return iLiveRoomController;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("miss cache, generate new controller, roomId = ");
        sb2.append(roomId);
        sb2.append(", uniqueKey = ");
        sb2.append(uniqueKey);
        C936340aMf.LIZ("Provider", StringBuilderCache.release(sb2));
        LiveAdRoomController liveAdRoomController = new LiveAdRoomController(roomId, uniqueKey);
        if (!StringsKt__StringsKt.isBlank(uniqueKey)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("new controller put into cache, uniqueKey = ");
            sb3.append(uniqueKey);
            C936340aMf.LIZ("Provider", StringBuilderCache.release(sb3));
            c19h6.put(uniqueKey, liveAdRoomController);
            return liveAdRoomController;
        }
        C936340aMf.LIZ("Provider", "illegal uniqueKey");
        return liveAdRoomController;
    }
}
