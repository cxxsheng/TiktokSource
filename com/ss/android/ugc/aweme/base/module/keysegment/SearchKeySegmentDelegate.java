package com.ss.android.ugc.aweme.base.module.keysegment;

import X.C501060Je9;
import X.C871440Y0l;
import X.C871480Y0p;
import X.InterfaceC871450Y0m;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoKeySegment;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS295S0300000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchKeySegmentDelegate implements InterfaceC871450Y0m {
    public SearchKeySegmentBubbleHelper LIZ;

    @Override // X.InterfaceC871450Y0m
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC871450Y0m
    public final String LIZJ(SearchCardParams searchCardParams) {
        return null;
    }

    @Override // X.InterfaceC871450Y0m
    public final C501060Je9 LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC871450Y0m
    public final void LIZ(SearchCardParams searchCardParams) {
        LJI(searchCardParams, true);
    }

    @Override // X.InterfaceC871450Y0m
    public final C871440Y0l LJFF(SearchCardParams searchCardParams, Function0<? extends IPlayerManager> playerProvider) {
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        VideoKeySegment videoKeySegment;
        String desc;
        Intrinsics.checkNotNullParameter(playerProvider, "playerProvider");
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoKeySegment = searchExtraStruct.getVideoKeySegment()) != null && (desc = videoKeySegment.getDesc()) != null) {
            return new C871440Y0l(desc, new ALambdaS295S0300000_21(this, (SearchKeySegmentDelegate) searchCardParams, (SearchCardParams) playerProvider, (Function0<? extends IPlayerManager>) 1), true);
        }
        return null;
    }

    @Override // X.InterfaceC871450Y0m
    public final C871480Y0p LJ(SearchCardParams searchCardParams, Function0<? extends IPlayerManager> playerProvider) {
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        VideoKeySegment videoKeySegment;
        VideoKeySegment videoKeySegment2;
        String title;
        Intrinsics.checkNotNullParameter(playerProvider, "playerProvider");
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        int i = R.color.TextPrimary;
        String str = "片段";
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoKeySegment = searchExtraStruct.getVideoKeySegment()) != null) {
            Integer displayStyle = videoKeySegment.getDisplayStyle();
            if (displayStyle != null && displayStyle.intValue() == 2) {
                i = R.color.__res_0x7f0601f2;
            }
            SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
            if (searchExtraStruct2 != null && (videoKeySegment2 = searchExtraStruct2.getVideoKeySegment()) != null && (title = videoKeySegment2.getTitle()) != null) {
                str = title;
            }
            return new C871480Y0p(i, str, new ALambdaS295S0300000_21(this, (SearchKeySegmentDelegate) searchCardParams, (SearchCardParams) playerProvider, (Function0<? extends IPlayerManager>) 2));
        }
        return new C871480Y0p(R.color.TextPrimary, "片段", null);
    }

    public final void LJII(SearchCardParams searchCardParams, Function0<? extends IPlayerManager> function0) {
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        VideoKeySegment videoKeySegment;
        Integer displayStyle;
        VideoKeySegment videoKeySegment2;
        Long startTime;
        Function0<Unit> function02;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoKeySegment = searchExtraStruct.getVideoKeySegment()) != null && (displayStyle = videoKeySegment.getDisplayStyle()) != null && displayStyle.intValue() == 2) {
            IPlayerManager iPlayerManagerInvoke = function0.invoke();
            SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
            if (searchExtraStruct2 != null && (videoKeySegment2 = searchExtraStruct2.getVideoKeySegment()) != null && (startTime = videoKeySegment2.getStartTime()) != null && startTime.longValue() >= 0) {
                if (iPlayerManagerInvoke != null) {
                    iPlayerManagerInvoke.seek((startTime.longValue() * 100.0f) / iPlayerManagerInvoke.getDuration());
                }
                SearchKeySegmentBubbleHelper searchKeySegmentBubbleHelper = searchCardParams.Q;
                if (searchKeySegmentBubbleHelper != null) {
                    searchKeySegmentBubbleHelper.LJIIL();
                }
                LJI(searchCardParams, false);
                SearchKeySegmentBubbleHelper searchKeySegmentBubbleHelper2 = this.LIZ;
                if (searchKeySegmentBubbleHelper2 != null && (function02 = searchKeySegmentBubbleHelper2.f8624m) != null) {
                    function02.invoke();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(com.ss.android.ugc.aweme.base.SearchCardParams r7, boolean r8) {
        /*
            r4 = 0
            if (r7 == 0) goto L9a
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r5 = r7.LIZJ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.f8617m
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r0.getSearchExtraStruct()
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.feed.model.search.VideoKeySegment r0 = r0.getVideoKeySegment()
        L15:
            if (r8 == 0) goto L97
            java.lang.String r6 = "key_part_show"
        L19:
            if (r0 == 0) goto L94
            java.lang.Integer r0 = r0.getDisplayStyle()
            if (r0 == 0) goto L94
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L94
            java.lang.String r3 = "text"
        L2a:
            com.ss.android.ugc.aweme.base.module.keysegment.VideoKeySegmentMobEvent r2 = new com.ss.android.ugc.aweme.base.module.keysegment.VideoKeySegmentMobEvent
            r2.<init>(r6)
            if (r5 == 0) goto L92
            java.lang.String r0 = r5.LJIIL
        L33:
            r2.LJIL(r0)
            if (r5 == 0) goto L90
            java.lang.String r0 = r5.LJFF
        L3a:
            r2.searchKeyword(r0)
            if (r7 == 0) goto L8e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.f8617m
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.getAid()
        L47:
            r2.LJJ(r0)
            if (r5 == 0) goto L8c
            int r0 = r5.LJIIZILJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L52:
            r2.rank(r0)
            if (r7 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.f8617m
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getAid()
        L5f:
            r2.groupId(r0)
            if (r5 == 0) goto L88
            java.lang.String r0 = r5.LJII
        L66:
            r2.enterFrom(r0)
            com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent r2 = (com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent) r2
            if (r5 == 0) goto L86
            java.lang.String r0 = r5.LJIILJJIL
        L6f:
            r2.imprId(r0)
            if (r5 == 0) goto L76
            java.lang.String r4 = r5.LJIILJJIL
        L76:
            java.lang.String r0 = "request_id"
            r2.appendCustomParams(r0, r4)
            X.039t r1 = X.InterfaceC1992507kW.LIZ
            java.lang.String r0 = "part_type"
            r2.LJ(r0, r3, r1)
            r2.post()
            return
        L86:
            r0 = r4
            goto L6f
        L88:
            r0 = r4
            goto L66
        L8a:
            r0 = r4
            goto L5f
        L8c:
            r0 = r4
            goto L52
        L8e:
            r0 = r4
            goto L47
        L90:
            r0 = r4
            goto L3a
        L92:
            r0 = r4
            goto L33
        L94:
            java.lang.String r3 = "timestamp"
            goto L2a
        L97:
            java.lang.String r6 = "key_part_click"
            goto L19
        L9a:
            r5 = r4
        L9b:
            r0 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.keysegment.SearchKeySegmentDelegate.LJI(com.ss.android.ugc.aweme.base.SearchCardParams, boolean):void");
    }
}
