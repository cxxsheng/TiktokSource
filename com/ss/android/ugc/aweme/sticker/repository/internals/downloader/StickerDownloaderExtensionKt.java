package com.ss.android.ugc.aweme.sticker.repository.internals.downloader;

import X.C1357650lKC;
import X.C700680RTr;
import X.C701120RVj;
import X.InterfaceC700130RRo;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerDownloaderExtensionKt {
    public static final boolean isEffectDownloaded(InterfaceC700130RRo interfaceC700130RRo, Effect effect, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        Intrinsics.checkNotNullParameter(effect, "effect");
        return interfaceC700130RRo.LJJIJIIJIL().LJIJI().LIZ(effect, z, z2);
    }

    public static final Observable<C1357650lKC<C701120RVj, Effect>> LIZ(IStickerDownloader iStickerDownloader, Effect effect, boolean z, boolean z2, C700680RTr c700680RTr) {
        Intrinsics.checkNotNullParameter(iStickerDownloader, "<this>");
        Intrinsics.checkNotNullParameter(effect, "effect");
        return iStickerDownloader.LIZIZ(new C701120RVj(effect, z, c700680RTr), z2);
    }
}
