package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.live;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveChannelShareContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LiveChannelInviteSlice extends AbstractC579130Mgm<LiveChannelShareContent> {
    public static volatile LiveChannelInviteSlice LIZIZ;

    public static LiveChannelInviteSlice LJI() {
        if (LIZIZ == null) {
            synchronized (LiveChannelInviteSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LiveChannelInviteSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("invite_live_chat", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return LiveChannelShareContent.Companion.fromSharePackage(input);
    }
}
