package com.bytedance.notification.supporter.impl;

import X.C0HTK;
import X.C0HZA;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.PowerManager;
import android.os.Vibrator;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.notification.supporter.impl.NotificationReminderServiceImpl;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class NotificationReminderServiceImpl {
    public final long[] LIZ = {300, 200, 300, 200};
    public final long[] LIZIZ = {0, 200, 300, 200};
    public Uri LIZJ;
    public long[] LIZLLL;
    public boolean LJ;
    public final Context LJFF;
    public AudioManager LJI;
    public final NotificationManager LJII;
    public final int LJIIIIZZ;
    public final Field LJIIIZ;
    public final MediaPlayer LJIIJ;
    public final Vibrator LJIIJJI;
    public final PowerManager LJIIL;

    public NotificationReminderServiceImpl(Context context) throws NoSuchFieldException, SecurityException {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NotificationReminderServiceImpl_<init>_mHandler");
        this.LJFF = context;
        transmitHandler.post(new Runnable() { // from class: X.0HgL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NotificationReminderServiceImpl notificationReminderServiceImpl = this.a;
                notificationReminderServiceImpl.LJI = (AudioManager) notificationReminderServiceImpl.LJFF.getSystemService("audio");
            }
        });
        this.LJII = (NotificationManager) context.getSystemService("notification");
        this.LJIIIIZZ = ((PushOnlineSettings) C0HTK.LIZ(context, PushOnlineSettings.class)).LJJLIIIJ();
        try {
            Field declaredField = Notification.class.getDeclaredField("mChannelId");
            this.LJIIIZ = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.no.supporter.im.NotificationReminderServiceImpl", "<i", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LJIIJ = new MediaPlayer();
        this.LJIIJJI = (Vibrator) this.LJFF.getSystemService("vibrator");
        this.LJIIL = (PowerManager) this.LJFF.getSystemService("power");
    }

    public final void LIZIZ(long j, boolean z) throws JSONException {
        if (!z) {
            C0HZA.LJIIIZ("NotificationReminderServiceImpl", "[playSound]enable is false,do nothing");
            return;
        }
        if (this.LIZJ == null) {
            C0HZA.LJIIIZ("NotificationReminderServiceImpl", "[playSound]mNotificationSound is null,do nothing");
            LIZ(j, "sound", "notification sound is null", false);
            return;
        }
        MediaPlayer mediaPlayer = this.LJIIJ;
        if (mediaPlayer == null) {
            LIZ(j, "sound", "media player is null", false);
            return;
        }
        if (mediaPlayer.isPlaying()) {
            LIZ(j, "sound", "media player is playing", false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[playSound]final play sound with mNotificationSound:");
        sb.append(this.LIZJ);
        C0HZA.LIZIZ("NotificationReminderServiceImpl", StringBuilderCache.release(sb));
        try {
            this.LJIIJ.reset();
            this.LJIIJ.setDataSource(this.LJFF, this.LIZJ);
            this.LJIIJ.prepare();
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(this.LJIIJ);
            LIZ(j, "sound", "success", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.supporter.im.NotificationReminderServiceImpl", "plsou", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("NotificationReminderServiceImpl", "[playSound]error when play sound ", th);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception:");
            sb2.append(th.getMessage());
            LIZ(j, "sound", StringBuilderCache.release(sb2), false);
        }
    }

    public final void LIZJ(long j, boolean z) throws JSONException {
        if (!z) {
            C0HZA.LIZIZ("NotificationReminderServiceImpl", "[playVibration]enable is false,do nothing");
            return;
        }
        Vibrator vibrator = this.LJIIJJI;
        if (vibrator == null) {
            LIZ(j, "vibration", "vibrator is null", false);
            return;
        }
        if (this.LIZLLL == null) {
            LIZ(j, "vibration", "vibration pattern is null", false);
            return;
        }
        if (!vibrator.hasVibrator()) {
            LIZ(j, "vibration", "cur device not support vibration", false);
            return;
        }
        C0HZA.LIZIZ("NotificationReminderServiceImpl", "[playVibration]final play vibration");
        try {
            this.LJIIJJI.cancel();
            this.LJIIJJI.vibrate(this.LIZLLL, -1, new AudioAttributes.Builder().setContentType(4).setUsage(5).build());
            LIZ(j, "vibration", "success", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.supporter.im.NotificationReminderServiceImpl", "playVibration", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("NotificationReminderServiceImpl", "[playSound]error when play vibration ", th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception:");
            sb.append(th.getMessage());
            LIZ(j, "vibration", StringBuilderCache.release(sb), false);
        }
    }

    public static void LIZ(long j, String str, String str2, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", j);
            jSONObject.put("reminder_type", str);
            jSONObject.put("result", z);
            jSONObject.put("error_msg", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.no.supporter.im.NotificationReminderServiceImpl", "onReminderResult", "org/json/JSONException", ProfileManager.VERSION);
            C0HZA.LJFF("NotificationReminderServiceImpl", "[onReminderResult]error when onReminderResult ", e);
        }
        C0HZA.LIZIZ("NotificationReminderServiceImpl", "[onReminderResult]" + jSONObject);
        PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_reminder_result", jSONObject);
    }
}
