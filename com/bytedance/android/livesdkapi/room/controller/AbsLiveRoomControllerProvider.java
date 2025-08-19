package com.bytedance.android.livesdkapi.room.controller;

import X.C1461260o1J;
import X.C19701211vr;
import X.InterfaceC1447630nfK;
import X.InterfaceC1461290o1M;
import android.util.LruCache;
import com.bytedance.android.gamecp.live_impl.GamePromoteRoomController;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import com.bytedance.android.livesdkapi.room.controller.AbsLiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public abstract class AbsLiveRoomControllerProvider implements InterfaceC1461290o1M, ILiveMergeRoomControllerProvider {
    public final C19701211vr LIZ = new LruCache<String, ILiveRoomController>() { // from class: X.11vr
        {
            super(6);
        }

        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, String str, ILiveRoomController iLiveRoomController, ILiveRoomController iLiveRoomController2) {
            String strBusinessType;
            ILiveRoomController iLiveRoomController3 = iLiveRoomController;
            super.entryRemoved(z, str, iLiveRoomController3, iLiveRoomController2);
            if (z) {
                AbsLiveRoomControllerProvider absLiveRoomControllerProvider = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("entryRemoved is called. ");
                Integer numValueOf = null;
                if (iLiveRoomController3 != null) {
                    strBusinessType = iLiveRoomController3.businessType();
                } else {
                    strBusinessType = null;
                }
                sb.append(strBusinessType);
                sb.append('#');
                if (iLiveRoomController3 != null) {
                    numValueOf = Integer.valueOf(iLiveRoomController3.hashCode());
                }
                sb.append(numValueOf);
                absLiveRoomControllerProvider.LIZJ(StringBuilderCache.release(sb));
            }
        }
    };

    public abstract GamePromoteRoomController LIZ(String str, String str2, ILiveRoomControllerProvider.ProviderSource providerSource);

    @Override // X.InterfaceC1461290o1M
    public final void LIZIZ() {
    }

    public abstract void LIZJ(String str);

    @Override // X.InterfaceC1461290o1M
    public final String LJ() {
        return "";
    }

    @Override // X.InterfaceC1461290o1M, com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public InterfaceC1447630nfK getStartLivePreviewController() {
        return new C1461260o1J();
    }

    @Override // X.InterfaceC1461290o1M
    public final void LIZLLL(ExternalMessageInject injectionStub) {
        Intrinsics.checkNotNullParameter(injectionStub, "injectionStub");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final ILiveRoomController getController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return getController(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public final void substituteClearLiveRoomController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        remove(uniqueKey);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public ILiveRoomController getController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        ILiveRoomController iLiveRoomController = get(uniqueKey);
        if (iLiveRoomController == null) {
            GamePromoteRoomController gamePromoteRoomControllerLIZ = LIZ(roomId, uniqueKey, source);
            put(uniqueKey, gamePromoteRoomControllerLIZ);
            return gamePromoteRoomControllerLIZ;
        }
        return iLiveRoomController;
    }
}
