package com.ss.android.ugc.aweme.sticker.repository.api;

import X.C1357880lKZ;
import X.C701120RVj;
import X.InterfaceC1357640lKB;
import X.InterfaceC1358270lLC;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;

/* loaded from: classes9.dex */
public interface IStickerDownloader extends InterfaceC1357640lKB<C701120RVj, Effect, C1357880lKZ> {
    boolean LIZ(Effect effect, boolean z, boolean z2);

    /* synthetic */ void addDownloadObserver(InterfaceC1358270lLC interfaceC1358270lLC);

    /* synthetic */ Observable observeDownloadEvent();

    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ boolean checkEffectDownloaded$default(IStickerDownloader iStickerDownloader, Effect effect, boolean z, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                if ((i & 4) != 0) {
                    z2 = false;
                }
                return iStickerDownloader.LIZ(effect, z, z2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkEffectDownloaded");
        }
    }
}
