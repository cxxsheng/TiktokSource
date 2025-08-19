package com.ss.android.ugc.aweme.player.sdk.api;

import X.InterfaceC470030IOo;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;

/* loaded from: classes4.dex */
public interface IKVStorageProvider {
    public static final IKVStorageProvider def = new IKVStorageProvider() { // from class: com.ss.android.ugc.aweme.player.sdk.api.IKVStorageProvider.1
        @Override // com.ss.android.ugc.aweme.player.sdk.api.IKVStorageProvider
        public final InterfaceC470030IOo getKVStorage(String str, String str2) {
            return InterfaceC470030IOo.LIZ;
        }
    };

    InterfaceC470030IOo getKVStorage(String str, String str2);

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.IKVStorageProvider$-CC, reason: invalid class name */
    /* loaded from: classes36.dex */
    public final /* synthetic */ class CC {
        public static InterfaceC470030IOo $default$getKVStorage(IKVStorageProvider iKVStorageProvider, String str, String str2) {
            return null;
        }

        public static IKVStorageProvider get() {
            IKVStorageProvider iKVStorageProvider = (IKVStorageProvider) InjectedConfigManager.getConfig(IKVStorageProvider.class);
            if (iKVStorageProvider == null) {
                return IKVStorageProvider.def;
            }
            return iKVStorageProvider;
        }
    }
}
