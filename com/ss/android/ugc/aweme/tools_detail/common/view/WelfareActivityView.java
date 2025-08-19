package com.ss.android.ugc.aweme.tools_detail.common.view;

import X.C0XNL;
import X.C1340540ksb;
import X.C1343340kx7;
import X.C1HGI;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sticker.model.WelfareActivity;
import com.ss.android.ugc.aweme.tools_detail.common.view.WelfareActivityView;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import defpackage.v2;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class WelfareActivityView extends LinearLayout {
    public Map<Integer, View> a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WelfareActivityView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.too2.com.v.wel5", "com_ss_android_ugc_aweme_tools_detail_common_view_WelfareActivityView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static EventMapBuilder LIZIZ(WelfareActivity welfareActivity, C1343340kx7 c1343340kx7) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("project_id", welfareActivity.getProjectId());
        eventMapBuilderNewBuilder.appendParam("project_name", welfareActivity.getProjectName());
        String str = c1343340kx7.LIZJ;
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("aweme_activity_type", c1343340kx7.LIZ);
        eventMapBuilderNewBuilder.appendParam("aweme_activity_id", c1343340kx7.LIZIZ);
        return eventMapBuilderNewBuilder;
    }

    public final void LIZJ(final WelfareActivity welfareActivity, final C1343340kx7 mobData) {
        long jLongValue;
        long jLongValue2;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(mobData, "mobData");
        if (welfareActivity != null) {
            setVisibility(0);
            ((TextView) LIZ(R.id.u3o)).setText(welfareActivity.getProjectName());
            ((TextView) LIZ(R.id.u3n)).setText(welfareActivity.getDescription());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new DebounceOnClickListener() { // from class: X.0kxx
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    WelfareActivityView welfareActivityView = this.a;
                    WelfareActivity welfareActivity2 = welfareActivity;
                    C1343340kx7 c1343340kx7 = mobData;
                    welfareActivityView.getClass();
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("page_detail_welfare_project_click", WelfareActivityView.LIZIZ(welfareActivity2, c1343340kx7).builder(), "com.ss.android.ugc.aweme.tools_detail.common.view.WelfareActivityView", "com.ss.android.ugc.aweme.tools_detail.common.view.WelfareActivityView$render$1$1", "doClick", "(Landroid/view/View;)V", "0");
                    String projectSchema = welfareActivity.getProjectSchema();
                    if (projectSchema != null && projectSchema.length() != 0) {
                        SmartRouter.buildRoute(this.a.getContext(), projectSchema).open();
                    }
                }
            });
            if (!welfareActivity.isMatchDonateEnable()) {
                LIZ(R.id.qka).setVisibility(8);
                return;
            }
            EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(welfareActivity, mobData);
            eventMapBuilderLIZIZ.appendParam("is_matching_used_up", welfareActivity.isWelfareActivityFinish() ? 1 : 0);
            eventMapBuilderLIZIZ.appendParam("is_already_received_matching", !Intrinsics.areEqual(welfareActivity.getNewMatchDonateUser(), Boolean.TRUE) ? 1 : 0);
            eventMapBuilderLIZIZ.appendParam("total_matching_money", welfareActivity.getDonateMoney());
            eventMapBuilderLIZIZ.appendParam("used_matching_money", welfareActivity.getUsedDonateMoney());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("page_detail_welfare_project_matching_show", eventMapBuilderLIZIZ.builder(), "com.ss.android.ugc.aweme.tools_detail.common.view.WelfareActivityView", "com.ss.android.ugc.aweme.tools_detail.common.view.WelfareActivityView", "render", "(Lcom/ss/android/ugc/aweme/sticker/model/WelfareActivity;Lcom/ss/android/ugc/aweme/tools_detail/common/view/WelfareMobData;)V", "0");
            LIZ(R.id.qka).setVisibility(0);
            ((TextView) LIZ(R.id.yut)).setText(getContext().getString(R.string.__res_0x7f11224b, welfareActivity.getDonateSponsor()));
            if (welfareActivity.isWelfareActivityFinish()) {
                ((TextView) LIZ(R.id.u2f)).setText(R.string.__res_0x7f11224d);
                ((TextView) LIZ(R.id.u2f)).setEnabled(false);
            } else if (welfareActivity.isWelfareActivityExpired()) {
                ((TextView) LIZ(R.id.u2f)).setText(R.string.__res_0x7f11224c);
                ((TextView) LIZ(R.id.u2f)).setEnabled(false);
            } else {
                ((TextView) LIZ(R.id.u2f)).setText(R.string.__res_0x7f11224e);
                ((TextView) LIZ(R.id.u2f)).setEnabled(true);
            }
            TextView textView = (TextView) LIZ(R.id.f_4_res_0x7f0a2d03);
            Long donateUserCount = welfareActivity.getDonateUserCount();
            long jLongValue3 = 0;
            if (donateUserCount != null) {
                jLongValue = donateUserCount.longValue();
            } else {
                jLongValue = 0;
            }
            textView.setText(C1HGI.LIZIZ(jLongValue));
            Long usedDonateMoney = welfareActivity.getUsedDonateMoney();
            if (usedDonateMoney != null) {
                jLongValue2 = usedDonateMoney.longValue();
            } else {
                jLongValue2 = 0;
            }
            String strValueOf = String.valueOf(jLongValue2 / 100.0d);
            if (strValueOf != null && strValueOf.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                NumberFormat numberFormat = NumberFormat.getInstance();
                try {
                    str = "¥ " + new DecimalFormat("#,##0.0").format(numberFormat.parse(strValueOf));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.too2.com.v.wel5", "mon4dis1te", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                str = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("¥ ");
            Long donateMoney = welfareActivity.getDonateMoney();
            if (donateMoney != null) {
                jLongValue3 = donateMoney.longValue();
            }
            sb.append(C1HGI.LIZIZ(jLongValue3 / 100));
            String strRelease = StringBuilderCache.release(sb);
            TextView textView2 = (TextView) LIZ(R.id.qkb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("/ ");
            sb2.append(strRelease);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb2));
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C1340540ksb.LIZJ(R.color.__res_0x7f060156, context)), 0, str.length() + 1, 34);
            textView2.setText(spannableStringBuilder);
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WelfareActivityView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = new LinkedHashMap();
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3755, this, true), "inflate(...)");
    }
}
