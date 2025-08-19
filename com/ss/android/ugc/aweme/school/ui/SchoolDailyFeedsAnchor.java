package com.ss.android.ugc.aweme.school.ui;

import X.C1031790cqc;
import android.app.Activity;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class SchoolDailyFeedsAnchor extends BaseFeedsAnchor {
    public final Activity x;
    public final String y;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", LJJI(), "com.ss.android.ugc.aweme.school.ui.SchoolDailyFeedsAnchor", "com.ss.android.ugc.aweme.school.ui.SchoolDailyFeedsAnchor", "mobAnchorShowRealImpl", "()V", "0");
    }

    public final Map<String, String> LJJI() {
        String groupIdForMob;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("anchor_type", "school");
        Aweme aweme = this.l;
        String str = "";
        if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        String str2 = this.y;
        if (str2 != null) {
            str = str2;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        return eventMapBuilderNewBuilder.builder();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", LJJI(), "com.ss.android.ugc.aweme.school.ui.SchoolDailyFeedsAnchor", "com.ss.android.ugc.aweme.school.ui.SchoolDailyFeedsAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0092  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r13) {
        /*
            r12 = this;
            super.onClick(r13)
            if (r13 != 0) goto L6
            return
        L6:
            android.app.Activity r6 = r12.x
            if (r6 != 0) goto Lb
            return
        Lb:
            com.ss.android.ugc.aweme.school.api.SchoolService r5 = com.ss.android.ugc.aweme.school.api.SchoolService.INSTANCE
            java.lang.String r7 = r12.y
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.l
            r10 = 0
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L94
            java.lang.String r8 = r0.getId()
        L1e:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.l
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L56
            java.lang.Integer r2 = r0.getType()
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType r0 = com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType.SCHOOL_DAILY
            int r1 = r0.getTYPE()
            if (r2 == 0) goto L56
            int r0 = r2.intValue()
            if (r0 != r1) goto L56
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.l
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L92
            java.lang.String r11 = r0.getTitle()
        L48:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.l
            if (r0 == 0) goto L50
            java.lang.String r10 = r0.getAid()
        L50:
            java.lang.String r9 = "click_anchor"
            r5.LJIJI(r6, r7, r8, r9, r10, r11)
            return
        L56:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.l
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.getExtra()
            if (r0 == 0) goto L92
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L75
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = "poi_name"
            java.lang.String r11 = r1.optString(r0)     // Catch: java.lang.Throwable -> L75
            kotlin.Result.m1866constructorimpl(r11)     // Catch: java.lang.Throwable -> L75
            goto L88
        L75:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sch.ui.sch17"
            java.lang.String r0 = "ocl"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r11)
        L88:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r11)
            if (r0 == 0) goto L8f
            r11 = r10
        L8f:
            java.lang.String r11 = (java.lang.String) r11
            goto L48
        L92:
            r11 = r10
            goto L48
        L94:
            r8 = r10
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.school.ui.SchoolDailyFeedsAnchor.onClick(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws JSONException, Resources.NotFoundException {
        String aid;
        String strOptString;
        AnchorInfo anchorInfo;
        UrlModel icon;
        super.LJIILLIIL(jSONObject, aweme);
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                String str = "";
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                jSONObject2.put("aid", aid);
                JSONObject jSONObject3 = this.f8671m;
                if (jSONObject3 != null && (strOptString = jSONObject3.optString("request_id")) != null) {
                    str = strOptString;
                }
                jSONObject2.put("log_id", str);
                jSONObject2.put("enter_from", "school_anchor");
                ApmAgent.monitorEvent("school_daily_entrance_show_unexpected", jSONObject2, null, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.ui.sch17", "mper5rec2e", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e.toString());
            }
        }
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (icon = anchorInfo.getIcon()) != null) {
            FrescoHelper.LJIIJJI(icon, this.c);
        } else {
            this.c.setImageResource(R.drawable.__res_0x7f0875eb);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolDailyFeedsAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
    }
}
