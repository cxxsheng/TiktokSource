package com.bytedance.gamecenter.base;

import X.C11NB;
import X.C19533011Nl;
import X.C19533711Ns;
import X.HandlerC639080OvH;
import X.InterfaceC19533111Nm;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.OrderDownloadInfoTrigger;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.security.SecureRandom;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class OrderDownloadInfoTrigger implements ByteXGenericLifecycleObserver {
    public static final OrderDownloadInfoTrigger INSTANCE;
    public static InterfaceC19533111Nm callback;
    public static boolean isFirstForeground;
    public static boolean isForeground;
    public static final HandlerC639080OvH timerHandler;

    private final int getIntentFlags() {
        return 201326592;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onForeground();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onBackground();
        }
    }

    private final Context getContext() {
        return C11NB.LIZ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onBackground() {
        isForeground = false;
        isFirstForeground = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onForeground() {
        isForeground = true;
        if (!isFirstForeground) {
            onTrigger(null, TriggerType.ON_FOREGROUND.getType());
        }
        isFirstForeground = false;
    }

    static {
        OrderDownloadInfoTrigger orderDownloadInfoTrigger = new OrderDownloadInfoTrigger();
        INSTANCE = orderDownloadInfoTrigger;
        isFirstForeground = true;
        isForeground = true;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0OvH
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                int iHashCode;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleMessage ");
                    sb.append(msg);
                    sb.append(" what:");
                    sb.append(msg.what);
                    StringBuilderCache.release(sb);
                    String string = msg.getData().getString("key_with_game_id");
                    String string2 = msg.getData().getString("key_with_type");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("timerHandler,key:");
                    sb2.append(string);
                    sb2.append(", type:");
                    sb2.append(string2);
                    sb2.append(' ');
                    if (string == null) {
                        iHashCode = 0;
                    } else {
                        iHashCode = string.hashCode();
                    }
                    sb2.append(Math.abs(iHashCode));
                    StringBuilderCache.release(sb2);
                    if (string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
                        if (msg.what != Math.abs(string.hashCode())) {
                            return;
                        }
                        OrderDownloadInfoTrigger.INSTANCE.onTrigger(string, string2);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.gam1.ba.OrderDownloadInfoTrigger$timerHandler$1", "com_bytedance_gamecenter_base_OrderDownloadInfoTrigger$timerHandler$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "OrderDownloadInfoTrigger_<clinit>_timerHandler");
        timerHandler = (HandlerC639080OvH) transmitHandler;
        if (C19533711Ns.LJIIIIZZ() && C19533711Ns.LIZ() != 1) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(orderDownloadInfoTrigger);
                return;
            }
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "OrderDownloadInfoTrigger_<clinit>");
            transmitHandler2.post(new Runnable() { // from class: X.11d2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(OrderDownloadInfoTrigger.INSTANCE);
                }
            });
        }
    }

    public final void setCallback(InterfaceC19533111Nm callback2) {
        Intrinsics.checkNotNullParameter(callback2, "callback");
        callback = callback2;
    }

    public static final class OrderDownloadAlarmReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public static void LIZ(Intent intent) {
            String action;
            String stringExtra;
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            String stringExtra2 = null;
            if (intent != null) {
                action = intent.getAction();
                stringExtra = intent.getStringExtra("key_with_game_id");
                stringExtra2 = intent.getStringExtra("key_with_type");
            } else {
                action = null;
                stringExtra = null;
            }
            if (!Intrinsics.areEqual(action, "com.bytedance.android.gamecp.OrderDownloadAlarmReceiver")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("action not match :");
                sb.append(action);
                sb.append(", return");
                StringBuilderCache.release(sb);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AlarmReceiver :action:");
            sb2.append(action);
            sb2.append(",key:");
            sb2.append(stringExtra);
            sb2.append(", type:");
            sb2.append(stringExtra2);
            StringBuilderCache.release(sb2);
            OrderDownloadInfoTrigger.INSTANCE.onTrigger(stringExtra, stringExtra2);
        }
    }

    private final String generateKey(String str, TriggerType triggerType) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(triggerType.getType());
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    private final void stopHandlerAlarm(String str, TriggerType triggerType) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopHandlerAlarm,key:");
        sb.append(str);
        sb.append(", type: ");
        sb.append(triggerType);
        StringBuilderCache.release(sb);
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        QmiHandler.removeMessages2(timerHandler, Math.abs(iHashCode));
    }

    public final void onTrigger(final String str, final String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current isForeground =");
        sb.append(isForeground);
        sb.append(", type:");
        sb.append(str2);
        StringBuilderCache.release(sb);
        InterfaceC19533111Nm interfaceC19533111Nm = callback;
        if (interfaceC19533111Nm != null) {
            final C19533011Nl c19533011Nl = (C19533011Nl) interfaceC19533111Nm;
            DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: X.11Nk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (TextUtils.isEmpty(str)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("前后台/亮灭屏切换触发，type");
                        sb2.append(str2);
                        StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("定时任务触发 keyWithGameId = ");
                        sb3.append(str);
                        sb3.append(",type:");
                        sb3.append(str2);
                        StringBuilderCache.release(sb3);
                    }
                    C11OB c11ob = c19533011Nl.LIZ;
                    String str3 = str;
                    c11ob.LJIILIIL(str3, false);
                    C11OV.LJIILJJIL(C11OB.LJIIIIZZ(-1, null, str3, false), c11ob.LIZLLL);
                }
            }, true);
        }
    }

    public final void stopAlarmCheck(String str, TriggerType type) {
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(type, "type");
        if (C19533711Ns.LJIIIIZZ() && str != null && str.length() != 0) {
            String strGenerateKey = generateKey(str, type);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopAlarmCheck ");
            sb.append(strGenerateKey);
            StringBuilderCache.release(sb);
            try {
                Context context = getContext();
                if (context != null) {
                    Object systemService = context.getSystemService("alarm");
                    if (systemService instanceof AlarmManager) {
                        alarmManager = (AlarmManager) systemService;
                    } else {
                        alarmManager = null;
                    }
                    if (Build.VERSION.SDK_INT >= 31 && alarmManager != null && !alarmManager.canScheduleExactAlarms()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("stopAlarmCheck,gameId:");
                        sb2.append(strGenerateKey);
                        sb2.append(", hasPermission false");
                        StringBuilderCache.release(sb2);
                        INSTANCE.stopHandlerAlarm(str, type);
                        return;
                    }
                    int iHashCode = strGenerateKey.hashCode();
                    OrderDownloadInfoTrigger orderDownloadInfoTrigger = INSTANCE;
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, iHashCode, orderDownloadInfoTrigger.buildIntent(context, strGenerateKey, type), orderDownloadInfoTrigger.getIntentFlags());
                    if (alarmManager != null) {
                        alarmManager.cancel(broadcast);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord13", "stoalach", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("stopAlarmCheck: ");
                sb3.append(Log.getStackTraceString(th));
                StringBuilderCache.release(sb3);
            }
        }
    }

    private final Intent buildIntent(Context context, String str, TriggerType triggerType) {
        Intent intent = new Intent(context, (Class<?>) OrderDownloadAlarmReceiver.class);
        intent.putExtra("key_with_game_id", str);
        intent.putExtra("key_with_type", triggerType.getType());
        intent.setAction("com.bytedance.android.gamecp.OrderDownloadAlarmReceiver");
        return intent;
    }

    private final void setAlarmByHandler(long j, String str, TriggerType triggerType) {
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAlarmByHandler, key:");
        sb.append(str);
        sb.append(" type: ");
        sb.append(triggerType);
        sb.append(" intervalTimeMills: ");
        sb.append(jCurrentTimeMillis);
        StringBuilderCache.release(sb);
        if (jCurrentTimeMillis <= 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + jCurrentTimeMillis;
        int iAbs = Math.abs(str.hashCode());
        HandlerC639080OvH handlerC639080OvH = timerHandler;
        Message messageObtainMessage = handlerC639080OvH.obtainMessage(iAbs);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.getData().putString("key_with_game_id", str);
        messageObtainMessage.getData().putString("key_with_type", triggerType.getType());
        handlerC639080OvH.sendMessageAtTime(messageObtainMessage, jUptimeMillis);
    }

    public final void startCheck(long j, String str, TriggerType type) {
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(type, "type");
        if (C19533711Ns.LJIIIIZZ() && C19533711Ns.LIZ() != 1) {
            long jNextInt = j + new SecureRandom().nextInt(GameCenterBase.LJIIIIZZ().LJFF().optInt("game_order_download_delay_time", 5) * 1000);
            if (jNextInt >= System.currentTimeMillis()) {
                int i = Build.VERSION.SDK_INT;
                if (str != null && str.length() != 0) {
                    String strGenerateKey = generateKey(str, type);
                    Context context = getContext();
                    if (context != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("startCheckAlarm,gameId:");
                        sb.append(strGenerateKey);
                        sb.append(",gameId hashCode:");
                        sb.append(str.hashCode());
                        StringBuilderCache.release(sb);
                        try {
                            Object systemService = context.getSystemService("alarm");
                            if (systemService instanceof AlarmManager) {
                                alarmManager = (AlarmManager) systemService;
                            } else {
                                alarmManager = null;
                            }
                            if (i >= 31 && alarmManager != null && !alarmManager.canScheduleExactAlarms()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("startCheckAlarm,gameId:");
                                sb2.append(strGenerateKey);
                                sb2.append(", hasPermission false return.");
                                StringBuilderCache.release(sb2);
                                INSTANCE.setAlarmByHandler(jNextInt, str, type);
                                return;
                            }
                            int iHashCode = strGenerateKey.hashCode();
                            OrderDownloadInfoTrigger orderDownloadInfoTrigger = INSTANCE;
                            PendingIntent broadcast = PendingIntent.getBroadcast(context, iHashCode, orderDownloadInfoTrigger.buildIntent(context, str, type), orderDownloadInfoTrigger.getIntentFlags());
                            if (alarmManager != null) {
                                alarmManager.setExact(1, jNextInt, broadcast);
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord13", "stch", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("startCheck: ");
                            sb3.append(Log.getStackTraceString(th));
                            StringBuilderCache.release(sb3);
                            return;
                        }
                    }
                    return;
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("startCheckAlarm time set error, return. key:{");
            sb4.append(str);
            sb4.append('}');
            StringBuilderCache.release(sb4);
        }
    }
}
