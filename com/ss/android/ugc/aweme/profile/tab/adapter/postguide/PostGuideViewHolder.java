package com.ss.android.ugc.aweme.profile.tab.adapter.postguide;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.enums.FragmentType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.PostGuideTasks;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PostGuideViewHolder extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostGuideViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        eventMapBuilderNewBuilder.appendParam("optimize_type", "edit_profile");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("optimize_profile", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder", "<init>", "(Landroid/view/View;)V", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uva), new View.OnClickListener() { // from class: X.08dN
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC2203008dN.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC2203008dN viewOnClickListenerC2203008dN, View view) {
                FragmentActivity fragmentActivity;
                viewOnClickListenerC2203008dN.getClass();
                Context context = view.getContext();
                FragmentManager supportFragmentManager = null;
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                }
                Bundle bundle = new Bundle();
                bundle.putString("show_type", "show_type_profile_post_guide");
                C19400110oO.LIZLLL(supportFragmentManager, bundle);
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
                eventMapBuilderNewBuilder2.appendParam("action_type", "click");
                eventMapBuilderNewBuilder2.appendParam("optimize_type", "edit_profile");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("optimize_profile", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder$1", "com_ss_android_ugc_aweme_profile_tab_adapter_postguide_PostGuideViewHolder$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC2203008dN.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.pos21.PostGuideViewHolder$1", "com_ss_android_ugc_aweme_profile_tab_adapter_postguide_PostGuideViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder2.appendParam("action_type", "show");
        eventMapBuilderNewBuilder2.appendParam("optimize_type", "find_friends");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("optimize_profile", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder", "<init>", "(Landroid/view/View;)V", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jbj), new View.OnClickListener() { // from class: X.08dO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC2203108dO.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC2203108dO viewOnClickListenerC2203108dO, View view) {
                viewOnClickListenerC2203108dO.getClass();
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "aweme://user/invite");
                smartRouteBuildRoute.withParam("enter_from", "personal_homepage");
                smartRouteBuildRoute.withParam("key_index", FragmentType.FIND_FRIEND.getType());
                smartRouteBuildRoute.open();
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("enter_from", "personal_homepage");
                eventMapBuilderNewBuilder3.appendParam("action_type", "click");
                eventMapBuilderNewBuilder3.appendParam("optimize_type", "find_friends");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("optimize_profile", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder$2", "com_ss_android_ugc_aweme_profile_tab_adapter_postguide_PostGuideViewHolder$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC2203108dO.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.pos21.PostGuideViewHolder$2", "com_ss_android_ugc_aweme_profile_tab_adapter_postguide_PostGuideViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder3.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder3.appendParam("action_type", "show");
        eventMapBuilderNewBuilder3.appendParam("optimize_type", "shoot");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("optimize_profile", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder", "<init>", "(Landroid/view/View;)V", "0");
    }

    public final void h2(PostGuideTasks tasks) {
        ViewGroup viewGroup;
        int i;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Resources resources = this.itemView.getResources();
        try {
            String string = resources.getString(R.string.__res_0x7f116e9f, Integer.valueOf(tasks.LJFF()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\d/\\d").matcher(string);
            if (!matcher.find()) {
                matcher = null;
            }
            if (matcher != null) {
                Pair pair = new Pair(Integer.valueOf(matcher.start()), Integer.valueOf(matcher.end()));
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.progress);
                SpannableString spannableString = new SpannableString(string);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextPrimary)), ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), 17);
                textView.setText(spannableString);
            } else {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.progress)).setText(string);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.ada.pos21.pos22", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Pattern matcher error, msg: ");
            sb.append(th.getMessage());
            PandaLog.LIZIZ("PostGuideViewHolder", StringBuilderCache.release(sb));
        }
        Pair[] pairArr = {TuplesKt.to(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uva), Boolean.valueOf(tasks.LIZLLL())), TuplesKt.to(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jbj), Boolean.valueOf(tasks.LIZJ())), TuplesKt.to(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.x7j), Boolean.valueOf(tasks.LJ()))};
        View view = this.itemView;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            int i2 = 0;
            do {
                Pair pair2 = pairArr[i2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) pair2.getFirst());
                Object first = pair2.getFirst();
                Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
                View view2 = (View) first;
                boolean zBooleanValue = ((Boolean) pair2.getSecond()).booleanValue();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dg8);
                int i3 = 4;
                if (zBooleanValue) {
                    i = 4;
                } else {
                    i = 0;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f_5_res_0x7f0a2d04);
                if (zBooleanValue) {
                    i3 = 0;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i3);
                i2++;
            } while (i2 < 3);
            int i4 = 0;
            do {
                Pair pair3 = pairArr[i4];
                if (!((Boolean) pair3.getSecond()).booleanValue()) {
                    viewGroup.addView((View) pair3.getFirst());
                }
                i4++;
            } while (i4 < 3);
            int i5 = 0;
            do {
                Pair pair4 = pairArr[i5];
                if (((Boolean) pair4.getSecond()).booleanValue()) {
                    viewGroup.addView((View) pair4.getFirst());
                }
                i5++;
            } while (i5 < 3);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jbj), R.id.uvg)).setText(resources.getString(R.string.__res_0x7f116e9a, Integer.valueOf(tasks.LIZ())));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.x7j), R.id.uvg)).setText(resources.getString(R.string.__res_0x7f116ea3));
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.x7j), R.id.image)).setImageDrawable(AppCompatResources.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f08515f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.x7j), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder$bind$6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ViewEventTracker.onViewClick(view3);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view3);
                } else {
                    OperateMonitor.onClick(view3, PostGuideViewHolder$bind$6.class.getName());
                    LIZ(this, view3);
                }
            }

            public static void LIZ(PostGuideViewHolder$bind$6 postGuideViewHolder$bind$6, View view3) {
                String simpleName;
                postGuideViewHolder$bind$6.getClass();
                IExternalService.Companion.loadPluginWithDouyinOS().then(new ALambdaS893S0100000_9(view3, 290));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(postGuideViewHolder$bind$6.toString());
                        sb2.append(',');
                        if (view3 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view3.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.pos21.PostGuideViewHolder$bind$6", "com_ss_android_ugc_aweme_profile_tab_adapter_postguide_PostGuideViewHolder$bind$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
