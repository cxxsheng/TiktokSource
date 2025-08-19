package com.bytedance.android.xr.business.manager;

import X.C0HDD;
import X.C1098404Bf;
import X.C1812620xA1;
import X.C1814390xCs;
import X.C1819980xLt;
import X.C1820420xMb;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1824700xTV;
import X.InterfaceC1818620xJh;
import X.ViewOnTouchListenerC832890Wf6;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.helper.XRtcBackgroundIncomingNotificationHelper;
import com.bytedance.android.xr.business.manager.XrNotificationUtils;
import com.bytedance.android.xr.business.manager.ring.XrBackgroundNotificationClickReceiver;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.business.InteractState;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.SafeNotifyHelper;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.Individual;
import com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService;
import com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS129S1000000_36;
import kotlin.jvm.internal.ALambdaS74S0001000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrNotificationUtils {
    public static final XrNotificationUtils LIZ = new XrNotificationUtils();
    public static final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("incoming_call");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(90));
    public static Intent LIZLLL;
    public static Intent LJ;

    static {
        Object systemService;
        Context context = XQContext.INSTANCE.getContext();
        if (context != null) {
            systemService = context.getSystemService("vibrator");
        } else {
            systemService = null;
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
    }

    public static boolean LJFF() {
        Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = false;
            if (TextUtils.isEmpty("incoming_call_voip")) {
                return false;
            }
            Object systemService = contextSecurity.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationChannel notificationChannel = ((NotificationManager) systemService).getNotificationChannel("incoming_call_voip");
            if (notificationChannel != null && notificationChannel.getImportance() == 0) {
                z = true;
            }
            return !z;
        }
        return NotificationManagerCompat.from(contextSecurity).areNotificationsEnabled();
    }

    public static boolean LJ(PushBody body) {
        boolean z;
        int iHashCode;
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            String str = body.voipParams;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("voipParams: ");
            sb.append(str);
            xrRtcLogger.LJI("HuaweiVOIP", StringBuilderCache.release(sb));
            if (IMExtensionsKt.isNonNullOrEmpty(str)) {
                xrRtcLogger.LJI("HuaweiVOIP", "handleHuaweiVoipPush");
                JSONObject jSONObject = new JSONObject(str);
                String strQueryString = JsonUtils.queryString(jSONObject, "hangup_intent_uri", "");
                String strQueryString2 = JsonUtils.queryString(jSONObject, "accept_intent_uri", "");
                String strQueryString3 = JsonUtils.queryString(jSONObject, "click_intent_uri", "");
                String queryParameter = Uri.parse(strQueryString3).getQueryParameter("room_id");
                Intrinsics.checkNotNull(strQueryString);
                if (StringsKt__StringsJVMKt.startsWith$default(strQueryString, "snssdk1128://voip/call", false, 2, null)) {
                    Intrinsics.checkNotNull(strQueryString2);
                    if (StringsKt__StringsJVMKt.startsWith$default(strQueryString2, "snssdk1128://voip/call", false, 2, null)) {
                        Intrinsics.checkNotNull(strQueryString3);
                        if (StringsKt__StringsJVMKt.startsWith$default(strQueryString3, "snssdk1128://voip/call", false, 2, null) && queryParameter != null) {
                            xrRtcLogger.LJI("HuaweiVOIP", "parse uri");
                            XrtcHostInquireServiceImpl.LIZ().LJIIJJI();
                            XQContext xQContext = XQContext.INSTANCE;
                            Context contextSecurity = xQContext.getContextSecurity();
                            Object systemService = xQContext.getContextSecurity().getSystemService("notification");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                            NotificationManager notificationManager = (NotificationManager) systemService;
                            int i = Build.VERSION.SDK_INT;
                            if (i >= 26) {
                                NotificationChannel notificationChannel = new NotificationChannel("incoming_call_style_voip", "VOIP通话来电通知", 4);
                                notificationChannel.setSound(null, null);
                                notificationChannel.enableVibration(false);
                                notificationChannel.enableLights(false);
                                notificationManager.createNotificationChannel(notificationChannel);
                            }
                            int iQueryInt = JsonUtils.queryInt(jSONObject, "call_action", 0);
                            if (iQueryInt == 1) {
                                z = true;
                                iHashCode = queryParameter.hashCode();
                            } else {
                                z = false;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(queryParameter);
                                sb2.append(iQueryInt);
                                iHashCode = StringBuilderCache.release(sb2).hashCode();
                            }
                            PendingIntent pendingIntentLIZJ = LIZJ(iHashCode, contextSecurity, strQueryString);
                            PendingIntent pendingIntentLIZJ2 = LIZJ(iHashCode, contextSecurity, strQueryString3);
                            PendingIntent pendingIntentLIZJ3 = LIZJ(iHashCode, contextSecurity, strQueryString2);
                            int iQueryInt2 = JsonUtils.queryInt(jSONObject, "call_type", 0);
                            xrRtcLogger.LJI("HuaweiVOIP", "create intent");
                            NotificationCompat.Builder builder = new NotificationCompat.Builder(xQContext.getContextSecurity(), "incoming_call_style_voip");
                            builder.setContentTitle(body.title);
                            builder.setContentText(body.text);
                            builder.setContentIntent(pendingIntentLIZJ2);
                            builder.setPriority(2);
                            builder.setSmallIcon(R.drawable.__res_0x7f08019b);
                            builder.setAutoCancel(true);
                            builder.setSilent(true);
                            builder.setCategory("call");
                            builder.setPriority(2);
                            builder.setShowWhen(false);
                            if (z) {
                                RemoteViews remoteViews = new RemoteViews(contextSecurity.getPackageName(), R.layout.__res_0x7f0d0084);
                                if (iQueryInt2 != 2) {
                                    remoteViews.setViewVisibility(R.id._6_res_0x7f0a001d, 8);
                                    remoteViews.setViewVisibility(R.id._4_res_0x7f0a001b, 0);
                                } else {
                                    remoteViews.setViewVisibility(R.id._6_res_0x7f0a001d, 0);
                                    remoteViews.setViewVisibility(R.id._4_res_0x7f0a001b, 8);
                                }
                                remoteViews.setTextViewText(R.id.jk, body.text);
                                remoteViews.setTextViewText(R.id.jh, body.title);
                                remoteViews.setOnClickPendingIntent(R.id._5_res_0x7f0a001c, pendingIntentLIZJ3);
                                remoteViews.setOnClickPendingIntent(R.id._7_res_0x7f0a001e, pendingIntentLIZJ);
                                builder.setCustomBigContentView(remoteViews);
                                builder.setCustomContentView(remoteViews);
                                builder.setCustomHeadsUpContentView(remoteViews);
                            }
                            builder.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextSecurity, R.color.white));
                            builder.setSmallIcon(R.drawable.__res_0x7f08019b);
                            builder.setStyle(new NotificationCompat.DecoratedCustomViewStyle());
                            if (i >= 26) {
                                builder.setChannelId("incoming_call_style_voip");
                            }
                            Notification notificationBuild = builder.build();
                            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                            notificationBuild.flags |= 4;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("start show notification, callAction = ");
                            sb3.append(iQueryInt);
                            xrRtcLogger.LJI("HuaweiVOIP", StringBuilderCache.release(sb3));
                            if (!z) {
                                if (i < 33 || NotificationManagerCompat.from(contextSecurity).areNotificationsEnabled()) {
                                    notificationManager.notify(iHashCode, notificationBuild);
                                }
                                C1822620xQ9.LJFF(1000L, new ALambdaS74S0001000_36(queryParameter.hashCode(), 0));
                            } else {
                                XRtcBackgroundIncomingNotificationHelper.LIZJ(contextSecurity, queryParameter, iHashCode, notificationBuild, new Intent(), true);
                            }
                            xrRtcLogger.LJI("HuaweiVOIP", "finish show notification, id: " + iHashCode + ", roomId: " + queryParameter);
                            return true;
                        }
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("uri not satisfy, roomId: ");
                sb4.append(queryParameter);
                XrRtcLogger.LIZ.LJFF("HuaweiVOIP", StringBuilderCache.release(sb4), null);
                return false;
            }
            xrRtcLogger.LJI("HuaweiVOIP", "not handleHuaweiVoipPush");
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.man.xrn", "hhuavoi1pus", "java/lang/Exception", ProfileManager.VERSION);
            XrRtcLogger.LIZ.LJFF("HuaweiVOIP", "handleHuaweiVoipPush error", e);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Wf6, android.view.View$OnTouchListener] */
    public static ViewOnTouchListenerC832890Wf6 LJIIIZ(final C1098404Bf view, final String from, final Function0 function0) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(from, "from");
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        ?? r0 = new View.OnTouchListener() { // from class: X.0Wf6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View v, MotionEvent event) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(event, "event");
                int action = event.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2 && event.getRawY() - floatRef.element < 0.0f) {
                            view.setY((floatRef2.element + event.getRawY()) - floatRef.element);
                        }
                        return false;
                    }
                    if (floatRef2.element - view.getY() > view.getHeight() / 4) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("xr/innerpush onSlideUp from = ");
                        sb.append(from);
                        IMLog.i(StringBuilderCache.release(sb));
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        return true;
                    }
                    if (floatRef.element == event.getRawY()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("xr/innerpush click blank space from = ");
                        sb2.append(from);
                        IMLog.i(StringBuilderCache.release(sb2));
                        return false;
                    }
                    view.setY(floatRef2.element);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("xr/innerpush debounce from = ");
                    sb3.append(from);
                    IMLog.i(StringBuilderCache.release(sb3));
                    return true;
                }
                floatRef.element = event.getRawY();
                floatRef2.element = view.getY();
                return false;
            }
        };
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, r0);
        return r0;
    }

    public static PendingIntent LIZJ(int i, Context context, String intentUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentUri, "intentUri");
        Intent intent = new Intent();
        intent.setData(Uri.parse(intentUri));
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(...)");
        return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
    }

    public static void LIZ(XrNotificationUtils xrNotificationUtils, long j, String roomId, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        xrNotificationUtils.getClass();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelNotification notificationId: {");
        sb.append(roomId);
        sb.append("}, ringId: {");
        sb.append((String) null);
        sb.append("}, delay: ");
        sb.append(j);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrNotificationUtils", StringBuilderCache.release(sb), null, 4);
        XRtcBackgroundIncomingNotificationHelper.LIZ();
        C1822620xQ9.LJFF(j, new ALambdaS129S1000000_36(roomId, 1));
    }

    public static String LIZLLL(boolean z, boolean z2, Integer num, XrRoomInfo xrRoomInfo) {
        String str;
        XrEvnModel xrEvnModel;
        int value = InteractState.FEED_SHARE.getValue();
        if (num != null && num.intValue() == value) {
            return "邀请你一起看视频";
        }
        int value2 = InteractState.EFFECT_GAME.getValue();
        if (num != null && num.intValue() == value2) {
            return "邀请你一起玩游戏";
        }
        if (z) {
            if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.isFeedShareCallCallee()) {
                return "邀请你语音通话";
            }
            return "邀请你进行多人通话";
        }
        if (z2) {
            str = "视频通话";
        } else {
            str = "语音通话";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("邀请你");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.app.PendingIntent LIZIZ(android.content.Context r9, int r10, android.content.Intent r11, com.bytedance.android.xr.group.room.XrRoomInfo r12) {
        /*
            com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService r0 = com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.LIZ()
            java.lang.Class r5 = r0.LJIIIIZZ()
            r8 = 0
            if (r12 == 0) goto L70
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r12.LIZJ
            if (r0 == 0) goto L70
            X.0xGv r0 = r0.getRoomMetaData()
            if (r0 == 0) goto L70
            com.bytedance.android.xr.xrsdk_api.model.EBizInfo r3 = r0.LJFF()
            if (r3 == 0) goto L71
            boolean r1 = r3.is_external_h5_call()
            r0 = 1
            if (r1 != r0) goto L71
        L22:
            r2 = 201326592(0xc000000, float:9.8607613E-32)
            java.lang.String r1 = "av_call_xr_av_enter_method"
            java.lang.String r4 = "av_call_xr_av_enter_from"
            if (r0 == 0) goto L73
            if (r12 == 0) goto L6e
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r12.LIZJ
            if (r0 == 0) goto L6e
            java.lang.String r7 = r0.getRoomId()
        L34:
            java.lang.String r6 = r3.getExternal_h5_url()
            com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService r0 = com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl.LIZ()
            java.lang.Class r5 = r0.LJIIIIZZ()
            if (r5 == 0) goto L6d
            android.content.Intent r3 = new android.content.Intent
            com.bytedance.android.xferrari.context.XQContext r0 = com.bytedance.android.xferrari.context.XQContext.INSTANCE
            android.content.Context r0 = r0.getContextSecurity()
            r3.<init>(r0, r5)
            com.bd.im.model.xr.XrMobEnterFrom r0 = com.bd.im.model.xr.XrMobEnterFrom.OUTSIDE_NOTIFICATION
            java.lang.String r0 = r0.getValue()
            r3.putExtra(r4, r0)
            com.bd.im.model.xr.XrMobEnterMethod r0 = com.bd.im.model.xr.XrMobEnterMethod.OUTSIDE_NOTIFICATION
            java.lang.String r0 = r0.getValue()
            r3.putExtra(r1, r0)
            com.bytedance.android.xrsdk.api.model.SecurityCallInfo r1 = new com.bytedance.android.xrsdk.api.model.SecurityCallInfo
            r1.<init>(r7, r6)
            java.lang.String r0 = "notification_target_securityCall"
            r3.putExtra(r0, r1)
            android.app.PendingIntent r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(r9, r10, r3, r2)
        L6d:
            return r8
        L6e:
            r7 = r8
            goto L34
        L70:
            r3 = r8
        L71:
            r0 = 0
            goto L22
        L73:
            if (r5 == 0) goto L9c
            android.content.Intent r3 = new android.content.Intent
            com.bytedance.android.xferrari.context.XQContext r0 = com.bytedance.android.xferrari.context.XQContext.INSTANCE
            android.content.Context r0 = r0.getContextSecurity()
            r3.<init>(r0, r5)
            java.lang.String r0 = "notification_target_intent"
            r3.putExtra(r0, r11)
            com.bd.im.model.xr.XrMobEnterFrom r0 = com.bd.im.model.xr.XrMobEnterFrom.OUTSIDE_NOTIFICATION
            java.lang.String r0 = r0.getValue()
            r3.putExtra(r4, r0)
            com.bd.im.model.xr.XrMobEnterMethod r0 = com.bd.im.model.xr.XrMobEnterMethod.OUTSIDE_NOTIFICATION
            java.lang.String r0 = r0.getValue()
            r3.putExtra(r1, r0)
            android.app.PendingIntent r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(r9, r10, r3, r2)
            return r8
        L9c:
            com.bd.im.model.xr.XrMobEnterFrom r0 = com.bd.im.model.xr.XrMobEnterFrom.OUTSIDE_NOTIFICATION
            java.lang.String r0 = r0.getValue()
            r11.putExtra(r4, r0)
            com.bd.im.model.xr.XrMobEnterMethod r0 = com.bd.im.model.xr.XrMobEnterMethod.OUTSIDE_NOTIFICATION
            java.lang.String r0 = r0.getValue()
            r11.putExtra(r1, r0)
            android.app.PendingIntent r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(r9, r10, r11, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.manager.XrNotificationUtils.LIZIZ(android.content.Context, int, android.content.Intent, com.bytedance.android.xr.group.room.XrRoomInfo):android.app.PendingIntent");
    }

    public static void LJII(final Context context, Intent intent, final XrRoomInfo xrRoomInfo, final Integer num) {
        final ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0HDD.LIZ(context) != 1) {
            return;
        }
        if (intent != null) {
            LJ = intent;
        }
        final Intent intent2 = LJ;
        if (intent2 != null && xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callId: (");
            sb.append(serverRoom.getCallId());
            sb.append("), showGroupNotification");
            C1822560xQ3.LIZLLL(xrRtcLogger, "XrNotificationUtils", StringBuilderCache.release(sb), null, 4);
            Object value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            IXrAppEnvApi iXrAppEnvApi = (IXrAppEnvApi) value;
            Integer callType = serverRoom.getCallType();
            if (callType != null) {
                callType.intValue();
            } else {
                CallType.Call_TYPE_NOT_USED.getValue();
            }
            Class clsLJIIL = iXrAppEnvApi.LJIIL();
            if (clsLJIIL != null) {
                intent2.putExtra("target_activity", clsLJIIL.getName());
                intent2.putExtra("av_call_show_type", "top_banner");
                intent2.putExtra("check_is_watch_live", false);
                final Intent intent3 = new Intent(intent2);
                final boolean z = !C1814390xCs.LJ(xrRoomInfo);
                C1819980xLt.LIZ.getClass();
                if (!C1819980xLt.LIZIZ().LIZ()) {
                    Intent intent4 = LJ;
                    if (intent4 != null) {
                        intent4.putExtra("av_enter_from", "top_banner");
                    }
                } else {
                    Intent intent5 = LJ;
                    if (intent5 != null) {
                        intent5.putExtra("av_enter_from", "push");
                    }
                }
                final int iHashCode = String.valueOf(serverRoom.getCallId()).hashCode();
                intent2.putExtra("av_call_xr_av_enter_from", XrMobEnterFrom.OUTSIDE_NOTIFICATION.getValue());
                intent2.putExtra("av_call_xr_av_enter_method", XrMobEnterMethod.OUTSIDE_NOTIFICATION.getValue());
                final PendingIntent pendingIntentLIZIZ = LIZIZ(context, iHashCode, intent2, xrRoomInfo);
                IXrtcHostInquireService iXrtcHostInquireServiceLIZ = XrtcHostInquireServiceImpl.LIZ();
                final Uri uriLJIILL = iXrtcHostInquireServiceLIZ.LJIILL();
                iXrtcHostInquireServiceLIZ.LJIIJJI();
                final int i = R.drawable.__res_0x7f08019b;
                Long conversationShortId = serverRoom.getConversationShortId();
                xrRoomInfo.LJI.setEnterFrom("top_banner");
                if (pendingIntentLIZIZ != null) {
                    Lazy lazy = RoomInfoUtils.LIZ;
                    if (RoomInfoUtils.LIZLLL(conversationShortId)) {
                        XrUserManager.LIZIZ(String.valueOf(conversationShortId), serverRoom.getFromSecUid(), serverRoom.getFromImUid(), new Function1<C1824700xTV, Unit>() { // from class: com.bytedance.android.xr.business.manager.XrNotificationUtils$showGroupNotification$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C1824700xTV c1824700xTV) {
                                C1824700xTV userInfo = c1824700xTV;
                                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                                int i2 = iHashCode;
                                String strLJ = userInfo.LJ();
                                if (strLJ == null && (strLJ = userInfo.LIZLLL()) == null) {
                                    strLJ = "";
                                }
                                XrNotificationUtils xrNotificationUtils = XrNotificationUtils.LIZ;
                                boolean z2 = z;
                                Integer num2 = num;
                                XrRoomInfo xrRoomInfo2 = xrRoomInfo;
                                xrNotificationUtils.getClass();
                                XrNotificationUtils.LJI(new C1820420xMb(i2, strLJ, XrNotificationUtils.LIZLLL(true, z2, num2, xrRoomInfo2), uriLJIILL, i, CollectionsKt__CollectionsKt.arrayListOf(500L, 1000L, 500L, 1000L), pendingIntentLIZIZ, intent3, intent2), context, serverRoom.getCallId(), xrRoomInfo.LJJIJL(), xrRoomInfo);
                                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("receive call (");
                                sb2.append(serverRoom.getCallId());
                                sb2.append("), showGroupNotification...");
                                xrRtcLogger2.LJI("XrNotificationUtils", StringBuilderCache.release(sb2));
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    Individual individual = serverRoom.getIndividual();
                    if (individual == null) {
                        return;
                    }
                    XrUserManager.LJI(individual.getFrom_im_user_id(), individual.getFrom_sec_user_id(), new InterfaceC1818620xJh() { // from class: X.0xMZ
                        @Override // X.InterfaceC1818620xJh
                        public final void onFail(String str) {
                        }

                        @Override // X.InterfaceC1818620xJh
                        public final void LIZ(C1824700xTV userInfo) {
                            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                            int i2 = iHashCode;
                            String strLIZJ = userInfo.LIZJ();
                            if (strLIZJ == null && (strLIZJ = userInfo.LIZLLL()) == null) {
                                strLIZJ = "";
                            }
                            XrNotificationUtils xrNotificationUtils = XrNotificationUtils.LIZ;
                            boolean z2 = z;
                            Integer num2 = num;
                            XrRoomInfo xrRoomInfo2 = xrRoomInfo;
                            xrNotificationUtils.getClass();
                            XrNotificationUtils.LJI(new C1820420xMb(i2, strLIZJ, XrNotificationUtils.LIZLLL(true, z2, num2, xrRoomInfo2), uriLJIILL, i, CollectionsKt__CollectionsKt.arrayListOf(500L, 1000L, 500L, 1000L), pendingIntentLIZIZ, intent3, intent2), context, serverRoom.getCallId(), xrRoomInfo.LJJIJL(), xrRoomInfo);
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("receive call (");
                            sb2.append(serverRoom.getCallId());
                            sb2.append("), showXrNotification...");
                            xrRtcLogger2.LJI("XrNotificationUtils", StringBuilderCache.release(sb2));
                        }
                    });
                }
            }
        }
    }

    public static void LJIIIIZZ(final Context context, Intent intent, final XrRoomInfo xrRoomInfo, final Integer num) {
        final ServerRoom serverRoom;
        boolean z;
        long jLongValue;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0HDD.LIZ(context) != 1) {
            return;
        }
        if (intent != null) {
            LIZLLL = intent;
        }
        final Intent intent2 = LIZLLL;
        if (intent2 != null && xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callId: (");
            sb.append(serverRoom.getCallId());
            sb.append("), showSingleNotification");
            C1822560xQ3.LIZLLL(xrRtcLogger, "XrNotificationUtils", StringBuilderCache.release(sb), null, 4);
            Object value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            IXrAppEnvApi iXrAppEnvApi = (IXrAppEnvApi) value;
            Integer callType = serverRoom.getCallType();
            if (callType != null) {
                callType.intValue();
            } else {
                CallType.Call_TYPE_NOT_USED.getValue();
            }
            Class clsLJIIL = iXrAppEnvApi.LJIIL();
            if (clsLJIIL != null) {
                intent2.putExtra("target_activity", clsLJIIL.getName());
                intent2.putExtra("av_call_show_type", "top_banner");
                int value2 = InteractState.FEED_SHARE.getValue();
                if (num != null && num.intValue() == value2) {
                    z = true;
                } else {
                    z = false;
                }
                intent2.putExtra("feed_share_room", z);
                intent2.putExtra("check_is_watch_live", false);
                final Intent intent3 = new Intent(intent2);
                final boolean z2 = !C1814390xCs.LJ(xrRoomInfo);
                C1819980xLt.LIZ.getClass();
                if (!C1819980xLt.LIZIZ().LIZ()) {
                    intent2.putExtra("av_enter_from", "top_banner");
                } else {
                    intent2.putExtra("av_enter_from", "push");
                }
                intent2.putExtra("av_call_xr_av_enter_from", XrMobEnterFrom.OUTSIDE_NOTIFICATION.getValue());
                intent2.putExtra("av_call_xr_av_enter_method", XrMobEnterMethod.OUTSIDE_NOTIFICATION.getValue());
                final int iHashCode = String.valueOf(serverRoom.getCallId()).hashCode();
                final PendingIntent pendingIntentLIZIZ = LIZIZ(context, iHashCode, intent2, xrRoomInfo);
                IXrtcHostInquireService iXrtcHostInquireServiceLIZ = XrtcHostInquireServiceImpl.LIZ();
                final Uri uriLJIILL = iXrtcHostInquireServiceLIZ.LJIILL();
                iXrtcHostInquireServiceLIZ.LJIIJJI();
                final int i = R.drawable.__res_0x7f08019b;
                xrRoomInfo.LJI.setEnterFrom("top_banner");
                if (pendingIntentLIZIZ != null) {
                    Long fromImUid = serverRoom.getFromImUid();
                    if (fromImUid != null) {
                        jLongValue = fromImUid.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    String fromSecUid = serverRoom.getFromSecUid();
                    if (fromSecUid == null) {
                        fromSecUid = "";
                    }
                    XrUserManager.LJI(jLongValue, fromSecUid, new InterfaceC1818620xJh() { // from class: X.0xMa
                        @Override // X.InterfaceC1818620xJh
                        public final void onFail(String str) {
                        }

                        @Override // X.InterfaceC1818620xJh
                        public final void LIZ(C1824700xTV user) {
                            Intrinsics.checkNotNullParameter(user, "user");
                            int i2 = iHashCode;
                            String strLIZJ = user.LIZJ();
                            if (strLIZJ == null) {
                                strLIZJ = "";
                            }
                            XrNotificationUtils xrNotificationUtils = XrNotificationUtils.LIZ;
                            boolean z3 = z2;
                            Integer num2 = num;
                            xrNotificationUtils.getClass();
                            XrNotificationUtils.LJI(new C1820420xMb(i2, strLIZJ, XrNotificationUtils.LIZLLL(false, z3, num2, null), uriLJIILL, i, CollectionsKt__CollectionsKt.arrayListOf(500L, 1000L, 500L, 1000L), pendingIntentLIZIZ, intent3, intent2), context, serverRoom.getCallId(), xrRoomInfo.LJJIJL(), xrRoomInfo);
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("receive call (");
                            sb2.append(serverRoom.getCallId());
                            sb2.append("), showSingleNotification...");
                            xrRtcLogger2.LJI("XrNotificationUtils", StringBuilderCache.release(sb2));
                        }
                    });
                }
            }
        }
    }

    public static void LJI(C1820420xMb c1820420xMb, Context context, String str, boolean z, XrRoomInfo xrRoomInfo) {
        if (str == null) {
            return;
        }
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrNotificationUtils", "notifyCustomCallNotification", 1);
        Object systemService = XQContext.INSTANCE.getContextSecurity().getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            ArrayList<String> arrayList = LIZIZ;
            arrayList.add("incoming_call_voip");
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (notificationManager.getNotificationChannel(next) != null) {
                    notificationManager.deleteNotificationChannel(next);
                }
            }
            notificationManager.getNotificationChannel("incoming_call_style_one");
            new AudioAttributes.Builder().setUsage(1).build();
            NotificationChannel notificationChannel = new NotificationChannel("incoming_call_style_one", "通话来电通知", 4);
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.enableLights(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(XQContext.INSTANCE.getContextSecurity(), "incoming_call_style_one");
        builder.setContentTitle(c1820420xMb.LIZIZ);
        builder.setContentText(c1820420xMb.LIZJ);
        builder.setContentIntent(c1820420xMb.LJII);
        builder.setPriority(2);
        builder.setSmallIcon(c1820420xMb.LJ);
        builder.setAutoCancel(true);
        builder.setNotificationSilent();
        Intent intent = new Intent(context, (Class<?>) XrBackgroundNotificationClickReceiver.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(".decline_call");
        intent.setAction(StringBuilderCache.release(sb));
        intent.putExtra("room_id", str);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 335544320);
        Intent intent2 = c1820420xMb.LJIIIIZZ;
        intent2.putExtra("av_call_xr_av_enter_from", XrMobEnterFrom.OUTSIDE_NOTIFICATION.getValue());
        intent2.putExtra("av_call_xr_av_enter_method", XrMobEnterMethod.OUTSIDE_NOTIFICATION.getValue());
        if (SafeNotifyHelper.LIZ(xrRoomInfo)) {
            intent2.putExtra("av_call_need_risk_dialog", true);
        } else {
            intent2.putExtra("av_call_is_auto_accept", true);
            intent2.putExtra("av_call_is_click_accept", true);
        }
        PendingIntent pendingIntentLIZIZ = LIZIZ(context, 99900, intent2, xrRoomInfo);
        builder.setPriority(2);
        builder.setShowWhen(false);
        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
        C1812620xA1.LIZ().getClass();
        SystemInteractManager.LJIIIIZZ();
        int i = Build.VERSION.SDK_INT;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0084);
        if (z) {
            remoteViews.setViewVisibility(R.id._6_res_0x7f0a001d, 0);
            remoteViews.setViewVisibility(R.id._4_res_0x7f0a001b, 8);
        } else {
            remoteViews.setViewVisibility(R.id._6_res_0x7f0a001d, 8);
            remoteViews.setViewVisibility(R.id._4_res_0x7f0a001b, 0);
        }
        remoteViews.setTextViewText(R.id.jk, c1820420xMb.LIZJ);
        remoteViews.setTextViewText(R.id.jh, c1820420xMb.LIZIZ);
        remoteViews.setOnClickPendingIntent(R.id._5_res_0x7f0a001c, pendingIntentLIZIZ);
        remoteViews.setOnClickPendingIntent(R.id._7_res_0x7f0a001e, broadcast);
        builder.setCustomBigContentView(remoteViews);
        builder.setCustomContentView(remoteViews);
        builder.setCustomHeadsUpContentView(remoteViews);
        builder.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.white));
        builder.setSmallIcon(c1820420xMb.LJ);
        builder.setStyle(new NotificationCompat.DecoratedCustomViewStyle());
        if (i >= 26) {
            builder.setChannelId("incoming_call_style_one");
        }
        Notification notificationBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        notificationBuild.flags = notificationBuild.flags | 4 | 2 | 32;
        xrRoomInfo.LJI.setHasShownNotificationPush(true);
        XRtcBackgroundIncomingNotificationHelper.LIZJ(context, str, c1820420xMb.LIZ, notificationBuild, c1820420xMb.LJIIIZ, false);
    }
}
