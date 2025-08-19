package com.ss.android.ugc.aweme.search.common;

import X.C21629519e6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.CardBtm;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import java.util.Map;

/* loaded from: classes15.dex */
public final class SearchBtmProvider {
    public static final SearchBtmProvider INSTANCE = new SearchBtmProvider();

    public final String getCardCollectButtonBtm(Aweme aweme) {
        if (C21629519e6.LJJJIL(aweme)) {
            return "a1128.b9768.c009510.d20406";
        }
        if (aweme != null && !aweme.isAd() && !aweme.isAwemeFromXiGua()) {
            return "a1128.b9768.c58056.d20406";
        }
        return "";
    }

    public final String getCardCommentButtonBtm(Aweme aweme) {
        if (C21629519e6.LJJJIL(aweme)) {
            return "a1128.b9768.c009510.d17579";
        }
        if (aweme != null && !aweme.isAd() && !aweme.isAwemeFromXiGua()) {
            return "a1128.b9768.c58056.d17579";
        }
        return "";
    }

    public final String getCardDiggButtonBtm(Aweme aweme) {
        if (C21629519e6.LJJJIL(aweme)) {
            return "a1128.b9768.c009510.d78522";
        }
        if (aweme != null && !aweme.isAd() && !aweme.isAwemeFromXiGua()) {
            return "a1128.b9768.c58056.d78522";
        }
        return "";
    }

    public final String getCardExposedCommentAvatarBtm(Aweme aweme) {
        if (C21629519e6.LJJJIL(aweme)) {
            return "a1128.b9768.c009510.d781045";
        }
        if (aweme != null && !aweme.isAd() && !aweme.isAwemeFromXiGua()) {
            return "a1128.b9768.c58056.d781045";
        }
        return "";
    }

    public final String getCardExposedCommentBtm(Aweme aweme) {
        if (C21629519e6.LJJJIL(aweme)) {
            return "a1128.b9768.c009510.d31471";
        }
        if (aweme != null && !aweme.isAd() && !aweme.isAwemeFromXiGua()) {
            return "a1128.b9768.c58056.d31471";
        }
        return "";
    }

    public final String getCardMoreButtonBtm(Aweme aweme) {
        if (C21629519e6.LJJJIL(aweme)) {
            return "a1128.b9768.c009510.d817495";
        }
        if (aweme != null && !aweme.isAd() && !aweme.isAwemeFromXiGua()) {
            return "a1128.b9768.c58056.d817495";
        }
        return "";
    }

    public static String LIZIZ(Aweme aweme) {
        boolean z;
        CardBtm cardBtm;
        Map<String, String> areaBtm;
        String str;
        SearchExtraStruct searchExtraStruct;
        CardBtm cardBtm2;
        Map<String, String> areaBtm2;
        String str2;
        if (aweme != null && aweme.isAd()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return LIZ(aweme, "video_area");
        }
        if (C21629519e6.LJJJIL(aweme)) {
            if (aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (cardBtm2 = searchExtraStruct.getCardBtm()) == null || (areaBtm2 = cardBtm2.getAreaBtm()) == null || (str2 = areaBtm2.get("video_area")) == null) {
                return "a1128.b9768.c524002.d270200";
            }
            return str2;
        }
        if (aweme != null && !aweme.isAd() && !aweme.isAwemeFromXiGua()) {
            SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
            if (searchExtraStruct2 == null || (cardBtm = searchExtraStruct2.getCardBtm()) == null || (areaBtm = cardBtm.getAreaBtm()) == null || (str = areaBtm.get("video_area")) == null) {
                return "a1128.b9768.c094390.d270200";
            }
            return str;
        }
        return "";
    }

    public final String getCardAuthorInfoAreaBtm(Aweme aweme) {
        boolean z;
        CardBtm cardBtm;
        Map<String, String> areaBtm;
        String str;
        SearchExtraStruct searchExtraStruct;
        CardBtm cardBtm2;
        Map<String, String> areaBtm2;
        String str2;
        if (aweme != null && aweme.isAd()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return LIZ(aweme, "author_area");
        }
        if (C21629519e6.LJJJIL(aweme)) {
            if (aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (cardBtm2 = searchExtraStruct.getCardBtm()) == null || (areaBtm2 = cardBtm2.getAreaBtm()) == null || (str2 = areaBtm2.get("author_area")) == null) {
                return "a1128.b9768.c009510.d04158";
            }
            return str2;
        }
        if (aweme != null && !aweme.isAd() && !aweme.isAwemeFromXiGua()) {
            SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
            if (searchExtraStruct2 == null || (cardBtm = searchExtraStruct2.getCardBtm()) == null || (areaBtm = cardBtm.getAreaBtm()) == null || (str = areaBtm.get("author_area")) == null) {
                return "a1128.b9768.c58056.d04158";
            }
            return str;
        }
        return "";
    }

    public final String getCardAvatarLiveCircleBtm(Aweme aweme) {
        boolean z;
        CardBtm cardBtm;
        Map<String, String> areaBtm;
        String str;
        SearchExtraStruct searchExtraStruct;
        CardBtm cardBtm2;
        Map<String, String> areaBtm2;
        String str2;
        if (aweme != null && aweme.isAd()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return LIZ(aweme, "author_avatar_living_area");
        }
        if (C21629519e6.LJJJIL(aweme)) {
            if (aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (cardBtm2 = searchExtraStruct.getCardBtm()) == null || (areaBtm2 = cardBtm2.getAreaBtm()) == null || (str2 = areaBtm2.get("author_avatar_living_area")) == null) {
                return "a1128.b9768.c009510.d30934";
            }
            return str2;
        }
        if (aweme != null && !aweme.isAd() && !aweme.isAwemeFromXiGua()) {
            SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
            if (searchExtraStruct2 == null || (cardBtm = searchExtraStruct2.getCardBtm()) == null || (areaBtm = cardBtm.getAreaBtm()) == null || (str = areaBtm.get("author_avatar_living_area")) == null) {
                return "a1128.b9768.c58056.d30934";
            }
            return str;
        }
        return "";
    }

    public final String getCardBtm(Aweme aweme) {
        CardBtm cardBtm;
        String btm;
        SearchExtraStruct searchExtraStruct;
        CardBtm cardBtm2;
        String btm2;
        if (C21629519e6.LJJJIL(aweme)) {
            if (aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (cardBtm2 = searchExtraStruct.getCardBtm()) == null || (btm2 = cardBtm2.getBtm()) == null) {
                return "a1128.b9768.c009510.d0";
            }
            return btm2;
        }
        if (aweme != null && !aweme.isAd() && !aweme.isAwemeFromXiGua()) {
            SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
            if (searchExtraStruct2 == null || (cardBtm = searchExtraStruct2.getCardBtm()) == null || (btm = cardBtm.getBtm()) == null) {
                return "a1128.b9768.c58056.d0";
            }
            return btm;
        }
        return "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r3, java.lang.String r4) {
        /*
            if (r3 == 0) goto Lb
            boolean r0 = r3.isAd()
            if (r0 != 0) goto Lb
            java.lang.String r0 = ""
            return r0
        Lb:
            boolean r0 = X.C21629519e6.LJJJIL(r3)
            if (r0 == 0) goto L69
            java.lang.String r3 = "c398372"
        L13:
            if (r4 == 0) goto L1c
            int r0 = r4.hashCode()
            switch(r0) {
                case -1773920748: goto L5e;
                case -1648936700: goto L53;
                case -1618409007: goto L48;
                case 712615617: goto L3d;
                case 1536972209: goto L32;
                default: goto L1c;
            }
        L1c:
            java.lang.String r2 = "d0"
        L1e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r0 = 46
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L32:
            java.lang.String r0 = "author_avatar_living_area"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r2 = "d30934"
            goto L1e
        L3d:
            java.lang.String r0 = "author_area"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r2 = "d04158"
            goto L1e
        L48:
            java.lang.String r0 = "video_area"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r2 = "d60920"
            goto L1e
        L53:
            java.lang.String r0 = "shopping_area"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r2 = "d278936"
            goto L1e
        L5e:
            java.lang.String r0 = "title_area"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r2 = "d34519"
            goto L1e
        L69:
            java.lang.String r3 = "c310721"
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.SearchBtmProvider.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.lang.String");
    }
}
