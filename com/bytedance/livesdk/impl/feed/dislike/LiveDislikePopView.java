package com.bytedance.livesdk.impl.feed.dislike;

import X.C1220130hkO;
import X.C14HE;
import X.C920003bv;
import X.InterfaceC2285111EPq;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.livesdk.impl.feed.LiveHostDislikeUtils;
import com.bytedance.livesdk.impl.feed.dislike.LiveDislikePopView;
import com.bytedance.livesdk.impl.feed.dislike.LiveDislikePopView$openSchema$newUrlQuery$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes16.dex */
public final class LiveDislikePopView {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS342S0000000_44.get$arr$(81));

    public static EventMapBuilder LIZ(Room room, String eventType, String enterMethod, String eventPage) {
        String ownerUserIdString;
        Long lValueOf;
        String requestId;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", eventType);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        String ownerUserIdString2 = null;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        if (room != null) {
            requestId = room.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        eventMapBuilderNewBuilder.appendParam("request_page", "long_press");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        if (room != null) {
            ownerUserIdString2 = room.getOwnerUserIdString();
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", ownerUserIdString2);
        eventMapBuilderNewBuilder.appendParam("event_page", eventPage);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public final void LIZIZ(final Room room, final Context context, final String eventType, final String enterMethod, final String position, final long j, final long j2, final String actionType, final String eventPage) {
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        if (room == null) {
            return;
        }
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        Activity activityLIZ = C1220130hkO.LIZ(context);
        Intrinsics.checkNotNullExpressionValue(activityLIZ, "getActivity(...)");
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activityLIZ, new NoticeBiz() { // from class: X.0aWb
        });
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            builder.setAnchorView(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            int yOffset = builder.getYOffset();
            int i = C14HE.LJIIL;
            C920003bv.LIZ.getClass();
            builder.setYOffset(yOffset + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIIZ(AppMonitor.INSTANCE.getCurrentActivity()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        builder.setLeftTitle(LiveHostDislikeUtils.LIZJ.LIZJ());
        builder.setLeftIcon(ContextCompat.getDrawable(context, R.drawable.__res_0x7f082b93));
        builder.setRightTextAttrs(AFLambdaS380S0000000_22.get$arr$(129));
        builder.setRightIconAttrs(AFLambdaS356S0000000_4.get$arr$(150));
        builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0aWa
            @Override // X.InterfaceC2285111EPq
            public final void LIZJ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZLLL(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                LiveDislikePopView liveDislikePopView = this.LIZ;
                Room room2 = room;
                String str = eventType;
                String str2 = enterMethod;
                String str3 = eventPage;
                liveDislikePopView.getClass();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_dislike_success_panel_show", LiveDislikePopView.LIZ(room2, str, str2, str3).builder(), "com.bytedance.livesdk.impl.feed.dislike.LiveDislikePopView", "com.bytedance.livesdk.impl.feed.dislike.LiveDislikePopView$showGuide$1$4", "onShow", "(Lcom/bytedance/dux/popupNotice/DuxPopupNotice;)V", "0");
            }
        });
        builder.setOutsideTouchable(true);
        final DuxPopupNotice duxPopupNoticeBuild = builder.build();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxPopupNoticeBuild.originView(), new View.OnClickListener() { // from class: X.0aWZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC942480aWZ.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC942480aWZ viewOnClickListenerC942480aWZ, View view) {
                LiveDislikePopView liveDislikePopView = viewOnClickListenerC942480aWZ.a;
                Room room2 = room;
                String str = eventType;
                String str2 = enterMethod;
                Context context2 = context;
                String str3 = position;
                long j3 = j;
                long j4 = j2;
                String str4 = actionType;
                liveDislikePopView.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("dislike_enter_from_merge", str);
                linkedHashMap.put("dislike_enter_method", str2);
                linkedHashMap.put("owner_uid", room2.getOwnerUserIdString());
                linkedHashMap.put("owner_room_id", room2.getIdStr());
                linkedHashMap.put("position_type", str3);
                linkedHashMap.put("owner_open_id", room2.ownerOpenId);
                linkedHashMap.put("dislike_request_id", room2.getRequestId());
                linkedHashMap.put("dislike_enter_room_time", String.valueOf(j3));
                linkedHashMap.put("dislike_enter_preview_time", String.valueOf(j4));
                linkedHashMap.put("dislike_action_type", str4);
                linkedHashMap.put("dislike_source", "");
                SmartRouter.buildRoute(context2, Uri.parse("sslocal://webcast_redirect").buildUpon().appendQueryParameter("entry", "dislike_feedback").appendQueryParameter("scheme_query", CollectionsKt___CollectionsKt.joinToString$default(linkedHashMap.entrySet(), "&", null, null, 0, null, (LiveDislikePopView$openSchema$newUrlQuery$1) new Function1<Map.Entry<String, String>, CharSequence>() { // from class: com.bytedance.livesdk.impl.feed.dislike.LiveDislikePopView$openSchema$newUrlQuery$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, String> entry) {
                        Map.Entry<String, String> entry2 = entry;
                        Intrinsics.checkNotNullParameter(entry2, "<destruct>");
                        String key = entry2.getKey();
                        String value = entry2.getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(key);
                        sb.append('=');
                        sb.append(Uri.encode(value));
                        return StringBuilderCache.release(sb);
                    }
                }, 30, null)).build().toString()).open();
                DuxPopupNotice popupNoticeDelegate = duxPopupNoticeBuild.builder().getPopupNoticeDelegate();
                String simpleName = null;
                if (popupNoticeDelegate != null) {
                    popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                }
                LiveDislikePopView liveDislikePopView2 = viewOnClickListenerC942480aWZ.a;
                Room room3 = room;
                String str5 = eventType;
                String str6 = enterMethod;
                String str7 = eventPage;
                liveDislikePopView2.getClass();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_dislike_success_panel_click", LiveDislikePopView.LIZ(room3, str5, str6, str7).builder(), "com.bytedance.livesdk.impl.feed.dislike.LiveDislikePopView", "com.bytedance.livesdk.impl.feed.dislike.LiveDislikePopView$showGuide$2$1", "com_bytedance_livesdk_impl_feed_dislike_LiveDislikePopView$showGuide$2$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC942480aWZ.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.li.im.f.dis1.LiveDislikePopView$showGuide$2$1", "com_bytedance_livesdk_impl_feed_dislike_LiveDislikePopView$showGuide$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        duxPopupNoticeBuild.show();
    }
}
