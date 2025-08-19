package com.ss.android.ugc.aweme.feed.model.poi;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes17.dex */
public final class FeedShopCardStructKt {
    public static final int LIZ(FeedShopCardStruct feedShopCardStruct) {
        FeedShopCardExtraInfo serverControlParam;
        String cardStyle;
        Integer intOrNull;
        if (feedShopCardStruct == null || (serverControlParam = feedShopCardStruct.getServerControlParam()) == null || (cardStyle = serverControlParam.getCardStyle()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(cardStyle)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public static final boolean LIZIZ(FeedShopCardStruct feedShopCardStruct) {
        String structModule;
        if (feedShopCardStruct == null) {
            return false;
        }
        FeedShopCardExtraInfo serverControlParam = feedShopCardStruct.getServerControlParam();
        if (serverControlParam != null) {
            structModule = serverControlParam.getStructModule();
        } else {
            structModule = null;
        }
        return Intrinsics.areEqual(structModule, ProfileManager.VERSION);
    }
}
