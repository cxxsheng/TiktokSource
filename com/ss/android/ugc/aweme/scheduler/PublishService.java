package com.ss.android.ugc.aweme.scheduler;

import X.C2201671AzS;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PublishService extends Service {
    public static int d;
    public static boolean e;
    public AnonymousClass1 a;
    public int b;
    public String c;

    public PublishService() {
        new LinkedHashMap();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        C2201671AzS.LIZLLL("onCreate");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        AnonymousClass1 anonymousClass1 = this.a;
        if (anonymousClass1 != null) {
            Intrinsics.checkNotNull(anonymousClass1);
            String str = this.c;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishId");
                str = null;
            }
            PublishScheduler.removeCallback(anonymousClass1, str);
            this.a = null;
        }
        stopForeground(true);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    public final Notification LIZIZ(Context context, Bitmap bitmap, float f) {
        int i = (int) (100 * f);
        String string = getApplicationContext().getString(R.string.__res_0x7f11b571);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('%');
        NotificationCompat.Builder builderLIZ = LIZ(this, context, string, StringBuilderCache.release(sb), bitmap);
        builderLIZ.setProgress(100, Math.min(100, i), false);
        Notification notificationBuild = builderLIZ.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [com.ss.android.ugc.aweme.scheduler.PublishService$onStartCommand$1, com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback, java.lang.Object] */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        String strLJJIJIIJI;
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        Intrinsics.checkNotNullParameter(intent, "intent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartCommand callbackIsNull:");
        if (this.a == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C2201671AzS.LIZLLL(StringBuilderCache.release(sb));
        String str = null;
        if (this.a != null) {
            C2201671AzS.LIZIZ("PublishService onStartCommand start exist");
            Notification notificationLIZIZ = LIZIZ(this, null, this.b / 100.0f);
            if (NotificationManagerCompat.from(this).areNotificationsEnabled()) {
                startForeground(1, notificationLIZIZ);
            }
        } else {
            String stringExtra = intent.getStringExtra("PUBLISH_ID");
            final String str2 = "";
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.c = stringExtra;
            this.b = intent.getIntExtra("TASK_PROGRESS", 0);
            String str3 = this.c;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishId");
                str3 = null;
            }
            PublishModel publishModel = PublishScheduler.getPublishModel(str3);
            if (publishModel == null) {
                C2201671AzS.LIZIZ("PublishService onStartCommand findPublishModel null");
                Notification notificationLIZIZ2 = LIZIZ(this, null, this.b / 100.0f);
                if (NotificationManagerCompat.from(this).areNotificationsEnabled()) {
                    startForeground(1, notificationLIZIZ2);
                }
                stopSelf();
            } else {
                final String creationId = publishModel.getCreationId();
                AwemeDraft draft = publishModel.getDraft();
                if (draft != null && (strLJJIJIIJI = draft.LJJIJIIJI()) != null) {
                    str2 = strLJJIJIIJI;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStartCommand findCreationId:");
                sb2.append(creationId);
                sb2.append(' ');
                sb2.append(str2);
                C2201671AzS.LIZLLL(StringBuilderCache.release(sb2));
                C2201671AzS.LIZJ(this);
                final Bitmap cover = PublishScheduler.getCover(publishModel);
                if (cover == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("null cover creationId:");
                    sb3.append(publishModel.getCreationId());
                    C2201671AzS.LIZIZ(StringBuilderCache.release(sb3));
                }
                Notification notificationLIZIZ3 = LIZIZ(this, cover, this.b / 100.0f);
                if (NotificationManagerCompat.from(this).areNotificationsEnabled()) {
                    startForeground(1, notificationLIZIZ3);
                }
                e = true;
                BaseShortVideoContext editModel = publishModel.getEditModel();
                if (editModel instanceof VideoPublishEditModel) {
                    ((VideoPublishEditModel) editModel).isForegroundSuccess = true;
                } else if (editModel instanceof CreationData) {
                    ((CreationData) editModel).getPublishMobData().setForegroundSuccess(true);
                }
                CreativeMonitorExperiment.LJII("parallel_publish_result", new ALambdaS491S0200000_18(this, publishModel, 28));
                ?? r1 = new PublishCallback() { // from class: com.ss.android.ugc.aweme.scheduler.PublishService.onStartCommand.1
                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public String getTag() {
                        return "PublishService.Notification";
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public void onNoClickProgress(int i3, PublishModel publishModel2) {
                        PublishCallback.DefaultImpls.onNoClickProgress(this, i3, publishModel2);
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public void onStageUpdateV2(String str4, float f) {
                        PublishCallback.DefaultImpls.onStageUpdateV2(this, str4, f);
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public void onProgress(int i3, PublishModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        PublishService publishService = PublishService.this;
                        int i4 = publishService.b;
                        if (i3 > i4) {
                            publishService.b = i3;
                            NotificationManagerCompat.from(PublishService.this).notify(1, publishService.LIZIZ(publishService, cover, i3 / 100.0f));
                            return;
                        }
                        NotificationManagerCompat.from(PublishService.this).notify(1, publishService.LIZIZ(publishService, cover, i4 / 100.0f));
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public void onFinish(EndResult result, PublishModel model) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Intrinsics.checkNotNullParameter(model, "model");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onFinish result:");
                        sb4.append(result);
                        C2201671AzS.LIZLLL(StringBuilderCache.release(sb4));
                        PublishService.d = 0;
                        PublishService.e = false;
                        PublishService.this.stopSelf();
                        if (result instanceof C502410JgK) {
                            PublishService publishService = PublishService.this;
                            Bitmap bitmap = cover;
                            String string = publishService.getApplicationContext().getString(R.string.__res_0x7f11b56f);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String string2 = publishService.getApplicationContext().getString(R.string.__res_0x7f11b56e);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            NotificationCompat.Builder builderLIZ = PublishService.LIZ(publishService, publishService, string, string2, bitmap);
                            builderLIZ.setAutoCancel(true);
                            Notification notificationBuild = builderLIZ.build();
                            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                            NotificationManagerCompat.from(PublishService.this).notify(1, notificationBuild);
                            return;
                        }
                        if (result instanceof C520050KKy) {
                            PublishService publishService2 = PublishService.this;
                            String str4 = creationId;
                            String str5 = str2;
                            Bitmap bitmap2 = cover;
                            publishService2.getClass();
                            Intent intent2 = new Intent(publishService2, (Class<?>) PublishBroadcastReceiver.class);
                            intent2.putExtra("creation_id", str4);
                            intent2.putExtra("draft_key", str5);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("putExtra creationId:");
                            sb5.append(str4);
                            sb5.append(" draftKey:");
                            sb5.append(str5);
                            C2201671AzS.LIZLLL(StringBuilderCache.release(sb5));
                            new Intent(publishService2, (Class<?>) PublishBroadcastReceiver.class).putExtra("DEBUG_MSG", "MSG_SUCCESS");
                            String string3 = publishService2.getString(R.string.__res_0x7f11b572);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            String string4 = publishService2.getString(R.string.__res_0x7f11b573);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            NotificationCompat.Builder builderLIZ2 = PublishService.LIZ(publishService2, publishService2, string3, string4, bitmap2);
                            builderLIZ2.setContentIntent(PendingIntent.getBroadcast(publishService2, 6, intent2, 67108864));
                            builderLIZ2.setAutoCancel(true);
                            Notification notificationBuild2 = builderLIZ2.build();
                            Intrinsics.checkNotNullExpressionValue(notificationBuild2, "build(...)");
                            NotificationManagerCompat.from(PublishService.this).notify(1, notificationBuild2);
                            return;
                        }
                        if (result instanceof C519560KJb) {
                            int i3 = PublishService.this.b;
                            if (i3 < PublishService.d) {
                                return;
                            }
                            PublishService.d = i3;
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    @Deprecated(message = "请使用onStageUpdateV2")
                    public void onStageUpdate(String str4, State state, PublishModel publishModel2, Object obj) {
                        PublishCallback.DefaultImpls.onStageUpdate(this, str4, state, publishModel2, obj);
                    }
                };
                this.a = r1;
                Intrinsics.checkNotNull(r1);
                String str4 = this.c;
                if (str4 != null) {
                    str = str4;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("publishId");
                }
                PublishScheduler.addCallback(r1, str);
            }
        }
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(PublishService.class.getName())) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(PublishService.class.getName());
            sb4.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb4));
            return 2;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(PublishService.class.getName());
        sb5.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb5));
        return 2;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, androidx.core.app.NotificationCompat$Builder] */
    public static NotificationCompat.Builder LIZ(PublishService publishService, Context context, String str, String str2, Bitmap bitmap) {
        publishService.getClass();
        ?? builder = new NotificationCompat.Builder(context, "com.ss.android.ugc.aweme.publish");
        builder.setContentTitle(str);
        builder.setContentText(str2);
        builder.setWhen(System.currentTimeMillis());
        builder.setContentIntent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(publishService, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), publishService.getPackageName()), 67108864));
        builder.setLargeIcon(bitmap);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            builder.setSmallIcon(R.drawable.__res_0x7f0829c7);
            callResult.value = builder;
        }
        callScope.getCallResult();
        return builder;
    }
}
