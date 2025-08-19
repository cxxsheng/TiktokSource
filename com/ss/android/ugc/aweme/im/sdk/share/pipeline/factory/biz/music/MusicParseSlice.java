package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.music;

import X.AbstractC579110Mgk;
import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicParseSlice implements ParserSliceFactory<ShareMusicContent> {
    public static volatile MusicParseSlice LIZ;

    public static MusicParseSlice LJ() {
        if (LIZ == null) {
            synchronized (MusicParseSlice.class) {
                if (LIZ == null) {
                    LIZ = new MusicParseSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<ShareMusicContent>> LIZLLL() {
        return new AbstractC579110Mgk<ShareMusicContent>() { // from class: X.0Mgh
            @Override // X.AbstractC579110Mgk
            public final BaseContent LJ(SharePackage input, C1847130y3g shareContext) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                return ShareMusicContent.fromSharePackage(input);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("music", input.getItemType());
    }
}
