package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.closefriend;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CloseFriendsParseSlice extends AbstractC579130Mgm<ShareCloseFriendContent> {
    public static volatile CloseFriendsParseSlice LIZIZ;

    public static CloseFriendsParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (CloseFriendsParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CloseFriendsParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("close_friend", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return ShareCloseFriendContent.Companion.fromSharePackage(input);
    }
}
