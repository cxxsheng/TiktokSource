package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.game;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMCloudGameInviteContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CloudGameParseSlice extends AbstractC579130Mgm<IMCloudGameInviteContent> {
    public static volatile CloudGameParseSlice LIZIZ;

    public static CloudGameParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (CloudGameParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CloudGameParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("cloud_game_invite", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return IMCloudGameInviteContent.Companion.fromSharePackage(input);
    }
}
