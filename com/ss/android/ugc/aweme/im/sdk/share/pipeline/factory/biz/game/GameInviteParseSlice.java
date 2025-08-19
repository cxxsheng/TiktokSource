package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.game;

import X.AbstractC579460MhJ;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GameInviteParseSlice extends AbstractC579460MhJ<IMGameInviteContent> {
    public static volatile GameInviteParseSlice LIZIZ;

    public static GameInviteParseSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (GameInviteParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GameInviteParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("game_invite", input.getItemType());
    }

    @Override // X.AbstractC579460MhJ
    public final BaseContent LJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return IMGameInviteContent.Companion.fromSharePackage(input);
    }
}
