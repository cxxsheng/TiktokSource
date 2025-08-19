package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.game;

import X.AbstractC579460MhJ;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteV2Content;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GameInvite2ParseSlice extends AbstractC579460MhJ<IMGameInviteV2Content> {
    public static volatile GameInvite2ParseSlice LIZIZ;

    public static GameInvite2ParseSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (GameInvite2ParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GameInvite2ParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("game_invite_v2", input.getItemType());
    }

    @Override // X.AbstractC579460MhJ
    public final BaseContent LJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return IMGameInviteV2Content.Companion.fromSharePackage(input);
    }
}
