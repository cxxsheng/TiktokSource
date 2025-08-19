package com.ss.android.ugc.aweme.legoImp.task.publishtest;

import X.C1258810ikm;
import X.C1259590im2;
import X.C664202bl;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.ss.android.drill.IPublishDrillService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillServiceImpl;
import com.ss.android.ugc.aweme.net.partner.RigPathBystander;
import com.ss.android.ugc.aweme.setting.PublishTestSupportSetting;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class PublishDrillServiceImpl implements IPublishDrillService {
    public volatile Map<String, String> LIZ;

    public static PublishDrillServiceImpl LIZLLL() {
        return new PublishDrillServiceImpl();
    }

    public static IPublishDrillService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPublishDrillService.class, false);
        if (serviceFromMap != null) {
            return (IPublishDrillService) serviceFromMap;
        }
        return new PublishDrillServiceImpl();
    }

    public final Map<String, String> LJFF(PublishTestSupportSetting.PublishTestSupportConfig publishTestSupportConfig) {
        if (this.LIZ != null) {
            return this.LIZ;
        }
        this.LIZ = new HashMap();
        String str = publishTestSupportConfig.customerDataTags;
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                ((HashMap) this.LIZ).put(str2, LJI(str2));
            }
        }
        return this.LIZ;
    }

    public static String LJI(String str) {
        if ("abtest/settings".equals(str)) {
            return C664202bl.LIZ().LIZ.getString("config", "");
        }
        if ("paths_in_crash_ext2".equals(str)) {
            RigPathBystander.LIZ.getClass();
            return RigPathBystander.LJ.toString();
        }
        if ("drill_publish_data".equals(str)) {
            return String.valueOf(System.currentTimeMillis());
        }
        if ("Gecko/Record".equals(str)) {
            return C1258810ikm.LIZ();
        }
        if ("PreciseFuse/Token".equals(str)) {
            return C1259590im2.LIZ().toString();
        }
        return String.format("unsupport tag %s", str);
    }

    @Override // com.ss.android.drill.IPublishDrillService
    public final void LIZ(Context context, String str) {
        if (str != null) {
            try {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.setLenient();
                LIZIZ(context, (PublishTestSupportSetting.PublishTestSupportConfig) GsonProtectorUtils.fromJson(gsonBuilder.create(), str, PublishTestSupportSetting.PublishTestSupportConfig.class));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.pub1.pub4", "dri1pubteswcon", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                Ensure.ensureNotReachHereWithLogType("LOG_TYPE_PUBLISH_DRILL_TEST", th, "drill_inner_error");
            }
        }
    }

    public final void LJ(final Context context, final PublishTestSupportSetting.PublishTestSupportConfig publishTestSupportConfig) {
        String string;
        Object[] objArr = new Object[1];
        if (publishTestSupportConfig != null) {
            string = publishTestSupportConfig.toString();
        } else {
            string = "null";
        }
        objArr[0] = string;
        String.format("PublishTestSupportSetting config %s ", objArr);
        if (publishTestSupportConfig != null && publishTestSupportConfig.testTriggerDelay >= 0) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0ilw
                @Override // java.lang.Runnable
                public final void run() {
                    PublishDrillServiceImpl publishDrillServiceImpl = this.a;
                    PublishTestSupportSetting.PublishTestSupportConfig publishTestSupportConfig2 = publishTestSupportConfig;
                    Context context2 = context;
                    publishDrillServiceImpl.getClass();
                    try {
                        if (System.currentTimeMillis() <= publishTestSupportConfig2.expireTime) {
                            if (!publishTestSupportConfig2.syncWithException) {
                                publishDrillServiceImpl.LJII(context2, publishTestSupportConfig2);
                            }
                            try {
                                Thread.sleep(publishTestSupportConfig2.testTriggerDelay);
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.pub1.pub4", "lam37corfuninn3", "java/lang/InterruptedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            Random random = new Random(System.currentTimeMillis());
                            int i = publishTestSupportConfig2.testTriggerRange;
                            if (i < 0) {
                                publishTestSupportConfig2.testTriggerRange = -i;
                            } else if (i == 0) {
                                publishTestSupportConfig2.testTriggerRange = 1;
                            }
                            long j = publishTestSupportConfig2.testTriggerProbability;
                            if (j < 0) {
                                publishTestSupportConfig2.testTriggerProbability = j * (-1);
                            }
                            if (TextUtils.isEmpty(publishTestSupportConfig2.crashMsg)) {
                                publishTestSupportConfig2.crashMsg = "PUBLISH_FUSED_TEST_EXCEPTION";
                            }
                            if (random.nextInt(publishTestSupportConfig2.testTriggerRange) < publishTestSupportConfig2.testTriggerProbability) {
                                if (publishTestSupportConfig2.syncWithException) {
                                    publishDrillServiceImpl.LJII(context2, publishTestSupportConfig2);
                                }
                                if (!TextUtils.isEmpty(publishTestSupportConfig2.crashStack)) {
                                    if ("java".equals(publishTestSupportConfig2.crashType)) {
                                        String str = publishTestSupportConfig2.crashType;
                                        EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(new StackTraceElement(str, str, "PublishTestSupportTask.java", 1), publishTestSupportConfig2.crashStack, publishTestSupportConfig2.crashMsg, "threadname", true, "EnsureNotReachHere", publishTestSupportConfig2.logType);
                                        if (!TextUtils.isEmpty(publishTestSupportConfig2.customerFilters)) {
                                            for (String str2 : publishTestSupportConfig2.customerFilters.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                                                int iIndexOf = str2.indexOf(Constants.COLON_SEPARATOR);
                                                if (iIndexOf != -1 && iIndexOf < str2.length()) {
                                                    eventBodyWrapEnsure.addFilter(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1));
                                                }
                                            }
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        Map<String, String> mapLJFF = publishDrillServiceImpl.LJFF(publishTestSupportConfig2);
                                        for (String str3 : mapLJFF.keySet()) {
                                            try {
                                                jSONObject.put(str3, mapLJFF.get(str3));
                                            } catch (JSONException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.pub1.pub4", "lam37corfuninn3", "org/json/JSONException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                            }
                                        }
                                        eventBodyWrapEnsure.put("custom", jSONObject);
                                        CmdManager.LJJI.getClass();
                                        if (CmdManager.LJIIZILJ && AppContextManager.getChannelStatic().equals("local_test") && Build.VERSION.SDK_INT >= 26) {
                                            String str4 = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss", Locale.CHINA));
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("reportCustomerException-times:");
                                            sb.append(str4);
                                            LLog.LIZIZ("PublishDrillServiceImpl", StringBuilderCache.release(sb), new Object[0]);
                                        }
                                        EventUploadQueue.enqueue(eventBodyWrapEnsure);
                                        return;
                                    }
                                    return;
                                }
                                Ensure.ensureNotReachHereWithLogType(publishTestSupportConfig2.logType, new RuntimeException("PUBLISH_FUSED_TEST_EXCEPTION"), publishTestSupportConfig2.crashMsg);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.pub1.pub4", "lam37corfuninn3", "java/lang/Throwable", ProfileManager.VERSION);
                        Ensure.ensureNotReachHereWithLogType("LOG_TYPE_PUBLISH_DRILL_TEST", th, "drill_inner_error");
                    }
                }
            }));
        }
    }

    @Override // com.ss.android.drill.IPublishDrillService
    public final void LIZIZ(Context context, Object obj) {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("drill_service_keva", 1);
        try {
            if (obj instanceof PublishTestSupportSetting.PublishTestSupportConfig) {
                PublishTestSupportSetting.PublishTestSupportConfig publishTestSupportConfig = (PublishTestSupportSetting.PublishTestSupportConfig) obj;
                if (publishTestSupportConfig == null) {
                    return;
                }
                if (!publishTestSupportConfig.reportOnDelete) {
                    LJ(context, publishTestSupportConfig);
                    return;
                } else {
                    if (!kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.contains("reportConfig")) {
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.setLenient();
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("reportConfig", gsonBuilder.create().toJson(obj));
                        return;
                    }
                    return;
                }
            }
            if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.contains("reportConfig")) {
                String string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString("reportConfig", "");
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.clear();
                if (string != null && string != "") {
                    GsonBuilder gsonBuilder2 = new GsonBuilder();
                    gsonBuilder2.setLenient();
                    LJ(context, (PublishTestSupportSetting.PublishTestSupportConfig) GsonProtectorUtils.fromJson(gsonBuilder2.create(), string, PublishTestSupportSetting.PublishTestSupportConfig.class));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.pub1.pub4", "dri1corfun", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHereWithLogType("LOG_TYPE_PUBLISH_DRILL_TEST", th, "drill_inner_error");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(android.content.Context r20, com.ss.android.ugc.aweme.setting.PublishTestSupportSetting.PublishTestSupportConfig r21) throws org.json.JSONException {
        /*
            r19 = this;
            r6 = r21
            java.lang.String r0 = r6.drillPath
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r7 = ","
            java.lang.String r5 = "1"
            java.lang.String r4 = "org/json/JSONException"
            java.lang.String r3 = "re"
            java.lang.String r2 = "c.s.a.u.aw.le.ta.pub1.pub4"
            java.lang.String r9 = "drill_path"
            r1 = 1
            if (r0 != 0) goto L98
            java.lang.String r0 = r6.appLogEvent
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L98
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String r0 = "_event_v3"
            r8.put(r0, r1)     // Catch: org.json.JSONException -> L7e
            java.lang.String r10 = "event_v3_reserved_field_time_stamp"
            long r0 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> L7e
            r8.put(r10, r0)     // Catch: org.json.JSONException -> L7e
            java.lang.String r0 = r6.drillPath     // Catch: org.json.JSONException -> L7e
            r8.put(r9, r0)     // Catch: org.json.JSONException -> L7e
            java.lang.String r0 = r6.appLogWithDataTags     // Catch: org.json.JSONException -> L7e
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> L7e
            if (r0 != 0) goto L87
            r0 = r19
            java.util.Map r15 = r0.LJFF(r6)     // Catch: org.json.JSONException -> L80
            java.util.HashMap r12 = new java.util.HashMap     // Catch: org.json.JSONException -> L80
            r12.<init>()     // Catch: org.json.JSONException -> L80
            java.lang.String r0 = r6.appLogWithDataTags     // Catch: org.json.JSONException -> L80
            java.lang.String[] r14 = r0.split(r7)     // Catch: org.json.JSONException -> L80
            int r13 = r14.length     // Catch: org.json.JSONException -> L80
            r11 = 0
        L52:
            if (r11 >= r13) goto L6f
            r10 = r14[r11]     // Catch: org.json.JSONException -> L80
            r1 = r15
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: org.json.JSONException -> L80
            boolean r0 = r1.containsKey(r10)     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto L67
            java.lang.Object r0 = r1.get(r10)     // Catch: org.json.JSONException -> L80
        L63:
            r12.put(r10, r0)     // Catch: org.json.JSONException -> L80
            goto L6c
        L67:
            java.lang.String r0 = LJI(r10)     // Catch: org.json.JSONException -> L80
            goto L63
        L6c:
            int r11 = r11 + 1
            goto L52
        L6f:
            java.lang.String r1 = "custom_data"
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L80
            r0.<init>(r12)     // Catch: org.json.JSONException -> L80
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: org.json.JSONException -> L80
            r8.put(r1, r0)     // Catch: org.json.JSONException -> L80
            goto L87
        L7e:
            r0 = move-exception
            goto L81
        L80:
            r0 = move-exception
        L81:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L87:
            java.lang.String r11 = "event_v3"
            java.lang.String r0 = r6.appLogEvent
            r13 = 0
            r14 = 0
            r10 = r20
            r12 = r0
            r16 = r14
            r18 = r8
            com.ss.android.common.applog.AppLog.onEvent(r10, r11, r12, r13, r14, r16, r18)
        L98:
            java.lang.String r0 = r6.apmEvent
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Ldd
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String r0 = r6.drillPath     // Catch: org.json.JSONException -> Ld0
            r8.put(r9, r0)     // Catch: org.json.JSONException -> Ld0
            java.lang.String r0 = r6.apmEvent     // Catch: org.json.JSONException -> Ld0
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> Ld0
            if (r0 != 0) goto Ld7
            java.lang.String r0 = r6.apmEventKV     // Catch: org.json.JSONException -> Ld0
            java.lang.String[] r11 = r0.split(r7)     // Catch: org.json.JSONException -> Ld0
            int r10 = r11.length     // Catch: org.json.JSONException -> Ld0
            r9 = 0
        Lba:
            if (r9 >= r10) goto Ld7
            r1 = r11[r9]     // Catch: org.json.JSONException -> Ld0
            java.lang.String r0 = ":"
            java.lang.String[] r7 = r1.split(r0)     // Catch: org.json.JSONException -> Ld0
            r0 = 0
            r1 = r7[r0]     // Catch: org.json.JSONException -> Ld0
            r0 = 1
            r0 = r7[r0]     // Catch: org.json.JSONException -> Ld0
            r8.put(r1, r0)     // Catch: org.json.JSONException -> Ld0
            int r9 = r9 + 1
            goto Lba
        Ld0:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Ld7:
            java.lang.String r1 = r6.apmEvent
            r0 = 0
            com.bytedance.apm.ApmAgent.monitorEvent(r1, r0, r8, r0)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillServiceImpl.LJII(android.content.Context, com.ss.android.ugc.aweme.setting.PublishTestSupportSetting$PublishTestSupportConfig):void");
    }
}
