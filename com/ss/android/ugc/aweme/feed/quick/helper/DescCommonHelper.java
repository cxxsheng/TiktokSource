package com.ss.android.ugc.aweme.feed.quick.helper;

import X.C1679870thu;
import X.C1679880thv;
import X.C1679930ti0;
import X.C21620319cc;
import android.content.Context;
import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedTitleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes28.dex */
public final class DescCommonHelper {
    public static final DescCommonHelper LIZ = new DescCommonHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(388));

    @JvmStatic
    public static final float LIZJ() {
        int iIntValue;
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        C1679880thv c1679880thvLJI = c21620319cc.LIZJ().LJI();
        Integer numValueOf = null;
        if (c1679880thvLJI != null && Integer.valueOf(c1679880thvLJI.LIZ) != null) {
            C1679880thv c1679880thvLJI2 = c21620319cc.LIZJ().LJI();
            if (c1679880thvLJI2 != null) {
                numValueOf = Integer.valueOf(c1679880thvLJI2.LIZ);
            }
            Intrinsics.checkNotNull(numValueOf);
            iIntValue = numValueOf.intValue();
        } else if (FeedTitleLargeFontAdaption.LIZ()) {
            C1679870thu c1679870thuLJI = c21620319cc.dataService().LJI();
            if (c1679870thuLJI == null) {
                return 15.0f;
            }
            iIntValue = c1679870thuLJI.LIZ;
        } else {
            float fLIZ = FeedUiOptAB.LIZ(15.0f);
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ != null) {
                return iLargeFontModeServiceLIZ.getSpecialDipSize(fLIZ);
            }
            return fLIZ;
        }
        return iIntValue;
    }

    public static C1679930ti0 LIZLLL(boolean z) {
        C1679870thu c1679870thuLJI;
        if (!z) {
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            C1679880thv c1679880thvLJI = c21620319cc.LIZJ().LJI();
            if (c1679880thvLJI != null && c1679880thvLJI.LJFF != null) {
                C1679880thv c1679880thvLJI2 = c21620319cc.LIZJ().LJI();
                if (c1679880thvLJI2 == null) {
                    return null;
                }
                return c1679880thvLJI2.LJFF;
            }
        }
        if (!FeedTitleLargeFontAdaption.LIZ() || (c1679870thuLJI = C21620319cc.LIZIZ.dataService().LJI()) == null) {
            return null;
        }
        return c1679870thuLJI.LIZLLL;
    }

    public static CharSequence LJI(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        String strReplace = new Regex("\n( *\n)+").replace(text, "\n");
        int length = strReplace.length();
        for (int i = 0; i < length; i++) {
            while (true) {
                if ((spannableStringBuilder.charAt(i) == '\n' || spannableStringBuilder.charAt(i) == ' ') && strReplace.charAt(i) != spannableStringBuilder.charAt(i)) {
                    spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                }
            }
        }
        return spannableStringBuilder;
    }

    public static CharSequence LJIIIIZZ(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SpannableStringBuilder spannableStringBuilderLJII = FeedDescExternalKt.LJII(text, false);
        int length = spannableStringBuilderLJII.length();
        for (int i = 0; i < length; i++) {
            if (spannableStringBuilderLJII.charAt(i) == '\n' || spannableStringBuilderLJII.charAt(i) == '\t') {
                spannableStringBuilderLJII.replace(i, i + 1, (CharSequence) " ");
            }
        }
        String strReplace = new Regex("(\t+)|( +\n)| +|\n+").replace(new Regex("(\t+)|( +\n)| +|\n+").replace(text, " "), " ");
        int length2 = strReplace.length();
        for (int i2 = 0; i2 < length2; i2++) {
            while (spannableStringBuilderLJII.charAt(i2) == ' ' && strReplace.charAt(i2) != spannableStringBuilderLJII.charAt(i2)) {
                spannableStringBuilderLJII.replace(i2, i2 + 1, (CharSequence) "");
            }
        }
        return spannableStringBuilderLJII;
    }

    public static boolean LJFF(Aweme aweme, TextExtraStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (aweme != null && aweme.getDesc() != null && struct.getStart() >= 0 && struct.getEnd() >= 0) {
            int end = struct.getEnd();
            String desc = aweme.getDesc();
            Intrinsics.checkNotNull(desc);
            if (end <= desc.length()) {
                int start = struct.getStart();
                String desc2 = aweme.getDesc();
                Intrinsics.checkNotNull(desc2);
                if (start < desc2.length() && struct.getStart() < struct.getEnd()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJII(Context context, VideoItemParams videoItemParams) {
        Aweme aweme;
        String from;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null) {
            return false;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            if (context != null) {
                ComplianceServiceProvider.businessService().showExitGuestModeDialog(context);
            }
            return false;
        }
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        if (feedParamLJJ != null) {
            from = feedParamLJJ.getFrom();
        } else {
            from = null;
        }
        if (Intrinsics.areEqual(from, "following_recent_update") || !DetailPagePanelProxy.LIZJ(aweme, videoItemParams.getEventType())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0034 A[PHI: r5
      0x0034: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:21:0x0032, B:19:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038 A[PHI: r5
      0x0038: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:21:0x0032, B:23:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.String r16) {
        /*
            java.lang.String r8 = "title"
            if (r15 == 0) goto L92
            com.ss.ugc.aweme.ImageCommentStruct r0 = r15.getImageComemntStruct()
            r7 = 0
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.commentId
            if (r0 == 0) goto L92
            int r0 = r0.length()
            if (r0 == 0) goto L92
            com.ss.ugc.aweme.ImageCommentStruct r0 = r15.getImageComemntStruct()
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.itemId
            if (r0 == 0) goto L92
            int r0 = r0.length()
            if (r0 == 0) goto L92
            com.ss.ugc.aweme.ImageCommentStruct r0 = r15.getImageComemntStruct()
            java.lang.String r4 = ""
            if (r0 == 0) goto L31
            java.lang.String r5 = r0.itemId
            if (r5 != 0) goto L34
        L31:
            r5 = r4
            if (r0 == 0) goto L38
        L34:
            java.lang.String r3 = r0.commentId
            if (r3 != 0) goto L39
        L38:
            r3 = r4
        L39:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r6 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r2 = "enter_from"
            r0 = r16
            r6.appendParam(r2, r0)
            java.lang.String r1 = r15.getAid()
            if (r1 != 0) goto L4b
            r1 = r4
        L4b:
            java.lang.String r0 = "group_id"
            r6.appendParam(r0, r1)
            java.lang.String r0 = "click_type"
            r6.appendParam(r0, r8)
            com.ss.ugc.aweme.ImageCommentStruct r0 = r15.getImageComemntStruct()
            if (r0 == 0) goto L5d
            java.lang.String r7 = r0.commentId
        L5d:
            java.lang.String r0 = "comment_id"
            r6.appendParam(r0, r7)
            java.lang.String r7 = "cmt_item_click"
            java.util.Map r8 = r6.builder()
            java.lang.String r9 = "com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper"
            java.lang.String r10 = "com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper"
            java.lang.String r11 = "doImageCommentPublishChainClick"
            java.lang.String r12 = "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r13 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r0 = "aweme://aweme/detail/"
            com.bytedance.router.SmartRoute r1 = com.bytedance.router.SmartRouter.buildRoute(r14, r0)
            java.lang.String r0 = "id"
            r1.withParam(r0, r5)
            java.lang.String r0 = "refer"
            r1.withParam(r0, r4)
            java.lang.String r0 = "insert_cid"
            r1.withParam(r0, r3)
            java.lang.String r0 = "is_comment_image_publish"
            r1.withParam(r2, r0)
            r1.open()
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper.LIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(android.content.Context r18, com.ss.android.ugc.aweme.feed.model.Aweme r19, java.lang.String r20, int r21) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, int):void");
    }
}
