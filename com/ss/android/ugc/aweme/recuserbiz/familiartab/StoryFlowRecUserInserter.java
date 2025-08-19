package com.ss.android.ugc.aweme.recuserbiz.familiartab;

import X.AnonymousClass1164;
import X.C118W;
import X.C19362310iI;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bigcard.mate.FamiliarFlowInsertRecHorizontalListFrequency;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.text.DateFormat;
import java.util.Date;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class StoryFlowRecUserInserter {
    public static volatile boolean LIZ;

    public static void LIZJ() {
        if (!LIZIZ()) {
            return;
        }
        LIZ = false;
        ToolsExtKt.runInUIThread(AFLambdaS336S0000000_38.get$arr$(635));
    }

    public static boolean LIZIZ() {
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            RelationLog.i("StoryFlowRecUserInserter", "isMatchInsertBaseCondition: 个性化推荐开关关闭，return");
        } else if (AnonymousClass1164.LIZIZ.LJIIIIZZ().getEnable()) {
            RelationLog.i("StoryFlowRecUserInserter", "isMatchInsertBaseCondition: 命中减少推人过滤，return");
        } else {
            Lazy lazy = FamiliarFlowInsertRecHorizontalListFrequency.LIZ;
            RelationLog.i("FamiliarFlowInsertRecHorizontalListFrequency", "canInsert: start");
            if (ABManager.getInstance().getBooleanValue(true, "insert_familiar_feed_mate_debug", 31744, false)) {
                RelationLog.i("FamiliarFlowInsertRecHorizontalListFrequency", "测试模式，无视天级别频控");
            } else {
                String string = FamiliarFlowInsertRecHorizontalListFrequency.LIZ().getString("rec_horizontal_list_shown_day", "");
                String str = ((DateFormat) FamiliarFlowInsertRecHorizontalListFrequency.LIZ.getValue()).format(new Date(System.currentTimeMillis()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("当天次数是否满足，上一次 = ");
                sb.append(string);
                sb.append("，今天 = ");
                sb.append(str);
                RelationLog.i("FamiliarFlowInsertRecHorizontalListFrequency", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(string, str)) {
                    int i = FamiliarFlowInsertRecHorizontalListFrequency.LIZ().getInt("rec_horizontal_list", 0);
                    int intValue = SettingsManager.getInstance().getIntValue("waterfall_rec_card_daily_show_count", 3);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("已记录的次数 = ");
                    sb2.append(i);
                    sb2.append("，最大次数 = ");
                    sb2.append(intValue);
                    RelationLog.i("FamiliarFlowInsertRecHorizontalListFrequency", StringBuilderCache.release(sb2));
                    if (i >= intValue) {
                        RelationLog.i("FamiliarFlowInsertRecHorizontalListFrequency", "一天展示次数不满足");
                        RelationLog.i("StoryFlowRecUserInserter", "不满足频控逻辑");
                        return false;
                    }
                }
                RelationLog.i("FamiliarFlowInsertRecHorizontalListFrequency", "canInsert: end, 可以插");
            }
            if (C19362310iI.LIZIZ.LJIIIIZZ() && StoryExpService.INSTANCE.isNewStoryListEnable() && C118W.LIZIZ.LJFF() && ABManager.getInstance().getBooleanValue(true, "familiar_feed_story_flow_insert_rec_list_card", 31744, true)) {
                return true;
            }
            return false;
        }
        RelationLog.i("StoryFlowRecUserInserter", "未命中基础条件");
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0081, code lost:
    
        if (r1 < 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
    
        if (r8.isEmpty() != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        r0 = ((com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r8.get(0)).getAweme();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        if (r0 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0095, code lost:
    
        r4 = r0.getAid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        r5 = kotlin.jvm.internal.Intrinsics.areEqual(r4, "STORY_FLOW_NEW_FRIENDS_VIEW_HOLDER");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
    
        return r3 + r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(java.util.List r8) {
        /*
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.recuser.service.RecUserVMWrapper> r0 = com.ss.android.ugc.aweme.recuser.service.RecUserDataPreloader.LIZ
            java.lang.String r1 = "story_waterfall_insert_rec_uer_horizontal_list"
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.recuser.service.RecUserVMWrapper> r0 = com.ss.android.ugc.aweme.recuser.service.RecUserDataPreloader.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            com.ss.android.ugc.aweme.recuser.service.RecUserVMWrapper r0 = (com.ss.android.ugc.aweme.recuser.service.RecUserVMWrapper) r0
            r4 = 0
            if (r0 != 0) goto L16
            r0 = r4
        L12:
            r7 = -1
            if (r0 != 0) goto L21
            return r7
        L16:
            com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel r0 = r0.LIZIZ()
            X.104E r0 = r0.c
            java.util.List r0 = r0.LIZLLL()
            goto L12
        L21:
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L28
            return r7
        L28:
            r6 = 1
            r5 = 0
            if (r8 == 0) goto La4
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto La4
            boolean r0 = LIZIZ()
            if (r0 == 0) goto La4
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r2 = "familiar_feed_story_flow_insert_rec_list_card_index"
            r1 = 31744(0x7c00, float:4.4483E-41)
            r0 = 5
            int r3 = r3.getIntValue(r6, r2, r1, r0)
            int r0 = r8.size()
            if (r3 <= r0) goto L66
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "没有插入，原因是familiarFeedItems的size < "
            r1.append(r0)
            r1.append(r3)
            r0 = 32
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "StoryFlowRecUserInserter"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r0, r1)
            return r7
        L66:
            java.util.Iterator r2 = r8.iterator()
            r1 = 0
        L6b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r0 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            boolean r0 = X.C19259510Gg.LIZIZ(r0)
            if (r0 == 0) goto La1
            if (r1 >= 0) goto La4
        L83:
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L9f
            java.lang.Object r0 = r8.get(r5)
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r0 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L99
            java.lang.String r4 = r0.getAid()
        L99:
            java.lang.String r0 = "STORY_FLOW_NEW_FRIENDS_VIEW_HOLDER"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
        L9f:
            int r3 = r3 + r5
            return r3
        La1:
            int r1 = r1 + 1
            goto L6b
        La4:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuserbiz.familiartab.StoryFlowRecUserInserter.LIZ(java.util.List):int");
    }
}
