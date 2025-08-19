package com.ss.android.ugc.aweme.sticker.utils;

import X.C0RBG;
import X.C699860RQn;
import X.InterfaceC1357850lKW;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class StickerTools {
    public static final StickerTools LIZ = new StickerTools();

    public final boolean isDownLoadIgnored(Effect effect, boolean z, IStickerDownloader downloader, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        if (C699860RQn.LJIL(effect)) {
            String effectId = effect.getEffect_id();
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            InterfaceC1357850lKW interfaceC1357850lKW = C0RBG.LIZ.get(effectId);
            if (z2) {
                List<String> music = effect.getMusic();
                if ((music == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music)) == null || (interfaceC1357850lKW != null && StickerBindMusicKeva.LIZIZ(str) != null)) && IStickerDownloader.DefaultImpls.checkEffectDownloaded$default(downloader, effect, true, false, 4, null)) {
                    return z;
                }
            } else if (interfaceC1357850lKW == null && IStickerDownloader.DefaultImpls.checkEffectDownloaded$default(downloader, effect, false, false, 4, null)) {
                return z;
            }
            return false;
        }
        return z;
    }
}
