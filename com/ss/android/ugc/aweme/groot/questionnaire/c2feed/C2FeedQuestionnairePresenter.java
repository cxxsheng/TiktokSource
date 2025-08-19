package com.ss.android.ugc.aweme.groot.questionnaire.c2feed;

import X.AbstractC2204171B8i;
import X.C1230170i0a;
import X.C1B63;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class C2FeedQuestionnairePresenter extends AbstractC2204171B8i {
    public HunterContainerView a;
    public Aweme b;
    public long c;

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindData: bid = ");
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo != null) {
            str = feedEventCardInfo.businessId;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
        if (feedEventCardInfo2 != null) {
            str2 = feedEventCardInfo2.businessId;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, "fall_feed_douyin_questionnaire")) {
            return;
        }
        this.a = (HunterContainerView) findViewById(R.id.cw6);
        this.b = null;
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1230170i0a.class), new ALambdaS499S0200000_26(aweme, this, 40));
    }

    public final void LIZ(final String str, final Aweme aweme, final int i) {
        final StaggeredGridLayoutManager staggeredGridLayoutManager;
        HunterContainerView hunterContainerView;
        RecyclerView recyclerView;
        if (this.b == null && System.currentTimeMillis() - this.c > 50) {
            this.c = System.currentTimeMillis();
            C1B63 c1b63 = getPageContext().getViewContext().LIZ;
            RecyclerView.LayoutManager layoutManager = null;
            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                layoutManager = recyclerView.getLayoutManager();
            }
            if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null && (hunterContainerView = this.a) != null) {
                TimonTransmit.android_view_View_post(hunterContainerView, new Runnable() { // from class: X.0i0X
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
                    
                        r0 = r2.getPageContext().getDataContext().get(r3);
                        r2.b = r0;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
                    
                        if (r0 == null) goto L43;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
                    
                        r3 = r0.getAid();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
                    
                        if (r3 == null) goto L44;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
                    
                        r2 = r2.a;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
                    
                        if (r2 == null) goto L45;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
                    
                        r2.LJIIZILJ("sendAwemeAboveQuestionJSBEvent", com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONObject(kotlin.collections.MapsKt__MapsJVMKt.mapOf(kotlin.TuplesKt.to("itemRealGid", r3))));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
                    
                        return;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
                    
                        return;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
                    
                        return;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
                    
                        return;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r6 = this;
                            com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnairePresenter r0 = r6.a     // Catch: java.lang.Exception -> L93
                            com.bytedance.ies.hunter.base.HunterContainerView r0 = r0.a     // Catch: java.lang.Exception -> L93
                            r2 = 0
                            if (r0 == 0) goto L12
                            android.view.ViewParent r1 = r0.getParent()     // Catch: java.lang.Exception -> L93
                        Lb:
                            boolean r0 = r1 instanceof android.view.View     // Catch: java.lang.Exception -> L93
                            if (r0 == 0) goto L17
                            android.view.View r1 = (android.view.View) r1     // Catch: java.lang.Exception -> L93
                            goto L14
                        L12:
                            r1 = r2
                            goto Lb
                        L14:
                            if (r1 == 0) goto L17
                            goto L19
                        L17:
                            r1 = r2
                            goto L1d
                        L19:
                            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()     // Catch: java.lang.Exception -> L93
                        L1d:
                            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams     // Catch: java.lang.Exception -> L93
                            if (r0 == 0) goto L92
                            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r1     // Catch: java.lang.Exception -> L93
                            if (r1 == 0) goto L92
                            int r5 = r1.getSpanIndex()     // Catch: java.lang.Exception -> L93
                            androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r2     // Catch: java.lang.Exception -> L93
                            int[] r0 = r0.findFirstVisibleItemPositions(r2)     // Catch: java.lang.Exception -> L93
                            if (r0 == 0) goto L92
                            r4 = r0[r5]     // Catch: java.lang.Exception -> L93
                            com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnairePresenter r0 = r6.a     // Catch: java.lang.Exception -> L93
                            com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r0 = r0.getCardContext()     // Catch: java.lang.Exception -> L93
                            int r0 = r0.LIZ()     // Catch: java.lang.Exception -> L93
                            int r3 = r0 + (-1)
                            if (r4 > r3) goto L9f
                        L41:
                            androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r2     // Catch: java.lang.Exception -> L93
                            android.view.View r0 = r0.findViewByPosition(r3)     // Catch: java.lang.Exception -> L93
                            if (r0 == 0) goto L6d
                            com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnairePresenter r2 = r6.a     // Catch: java.lang.Exception -> L93
                            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()     // Catch: java.lang.Exception -> L93
                            java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Exception -> L93
                            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r1     // Catch: java.lang.Exception -> L93
                            int r0 = r1.getSpanIndex()     // Catch: java.lang.Exception -> L93
                            if (r0 != r5) goto L6d
                            X.0ME3 r0 = r2.getPageContext()     // Catch: java.lang.Exception -> L93
                            X.1B4h r0 = r0.getDataContext()     // Catch: java.lang.Exception -> L93
                            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Exception -> L93
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0     // Catch: java.lang.Exception -> L93
                            r2.b = r0     // Catch: java.lang.Exception -> L93
                            goto L72
                        L6d:
                            if (r3 == r4) goto L9f
                            int r3 = r3 + (-1)
                            goto L41
                        L72:
                            if (r0 == 0) goto L91
                            java.lang.String r3 = r0.getAid()     // Catch: java.lang.Exception -> L93
                            if (r3 == 0) goto L91
                            com.bytedance.ies.hunter.base.HunterContainerView r2 = r2.a     // Catch: java.lang.Exception -> L93
                            if (r2 == 0) goto L91
                            java.lang.String r1 = "sendAwemeAboveQuestionJSBEvent"
                            java.lang.String r0 = "itemRealGid"
                            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r3)     // Catch: java.lang.Exception -> L93
                            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)     // Catch: java.lang.Exception -> L93
                            org.json.JSONObject r0 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONObject(r0)     // Catch: java.lang.Exception -> L93
                            r2.LJIIZILJ(r1, r0)     // Catch: java.lang.Exception -> L93
                        L91:
                            return
                        L92:
                            return
                        L93:
                            r4 = move-exception
                            java.lang.String r3 = "java/lang/Exception"
                            java.lang.String r2 = "1"
                            java.lang.String r1 = "c.s.a.u.aw.gro1.que.c2.C2FeedQuestionnairePresenter$itemAboveQuestionnaire$1"
                            java.lang.String r0 = "ru"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        L9f:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1230140i0X.run():void");
                    }
                });
            }
            HunterContainerView hunterContainerView2 = this.a;
            if (hunterContainerView2 != null) {
                TimonTransmit.android_view_View_post(hunterContainerView2, new Runnable() { // from class: X.0i0Z
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        Aweme surveyAweme = aweme;
                        Aweme aweme2 = this.b;
                        int i2 = i;
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(surveyAweme, "surveyAweme");
                        JSONObject jSONObjectLIZIZ = C03AR.LIZIZ(surveyAweme);
                        if (aweme2 != null) {
                            jSONObjectLIZIZ.put("item_real_gid", aweme2.getAid());
                        }
                        jSONObjectLIZIZ.put("error_code", i2);
                        jSONObjectLIZIZ.put("error_msg", str2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_try_show", jSONObjectLIZIZ, "com.ss.android.ugc.aweme.groot.questionnaire.common.QuestionnaireAppLog", "com.ss.android.ugc.aweme.groot.questionnaire.common.QuestionnaireAppLog", "onSurveyShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;)V", "0");
                    }
                });
            }
        }
    }
}
