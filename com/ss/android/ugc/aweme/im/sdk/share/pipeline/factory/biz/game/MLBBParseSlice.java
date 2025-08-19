package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.game;

import X.AbstractC579460MhJ;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MLBBParseSlice extends AbstractC579460MhJ<IMGameShareInviteContent> {
    public static volatile MLBBParseSlice LIZIZ;

    public static MLBBParseSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (MLBBParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MLBBParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("game_share_invite", input.getItemType());
    }

    @Override // X.AbstractC579460MhJ
    public final BaseContent LJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return IMGameShareInviteContent.Companion.fromSharePackage(input);
    }
}
