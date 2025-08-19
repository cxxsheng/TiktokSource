package com.ss.android.ugc.awemepushlib.manager;

import X.C0HD8;
import X.C0IJF;
import X.C284810AzE;
import X.C447700HaH;
import X.C451910Hh4;
import X.C454080HkZ;
import X.C454150Hkg;
import X.C454180Hkj;
import X.C454200Hkl;
import Y.AComparatorS64S0000000_10;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.uikit.base.AppHooks;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.awemepushlib.manager.MessageShowHandler;
import com.ss.android.ugc.awemepushlib.model.PushMsg;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MessageShowHandler {
    public static final Comparator<C454180Hkj> NOTIFY_ITEM_COMPARATOR;
    public static boolean mAllowPushImage = true;
    public static DownloadImageApi mApi;
    public static OkHttpClient mhttpClient;
    public static WeakHandler sHandler;
    public static final Object LOCK = new Object();
    public static final List<C454180Hkj> NOTIFY_ITEMS = new ArrayList();
    public static volatile boolean mLocalListLoaded = false;

    public interface DownloadImageApi {
        @GET
        Call<TypedInput> downloadImageWithUrl(@Url String str);
    }

    public static MessageShowHandler inst() {
        return C454200Hkl.LIZ;
    }

    public static OkHttpClient getOkHttpClient() {
        if (mhttpClient == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.connectTimeout(3L, TimeUnit.SECONDS);
            mhttpClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
        }
        return mhttpClient;
    }

    static {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new WeakHandler.IHandler() { // from class: X.0Hkk
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "MessageShowHandler_<clinit>_sHandler");
        sHandler = weakHandler;
        NOTIFY_ITEM_COMPARATOR = new AComparatorS64S0000000_10(19);
    }

    public static long getMsgId(PushMsg pushMsg) {
        return PushMsg.getEventId(pushMsg.eventExtra);
    }

    public static void handleMessageNullIntent(Context context) {
        if (context == null) {
            return;
        }
        try {
            Intent launchIntentForPackage = ToolUtils.getLaunchIntentForPackage(context, context.getPackageName());
            if (launchIntentForPackage == null) {
                return;
            }
            launchIntentForPackage.addFlags(268435456);
            launchIntentForPackage.putExtra("from_notification", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, launchIntentForPackage);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.man.mes1", "hmenuint2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static Bitmap downloadImage(String str) {
        if (mApi == null) {
            mApi = (DownloadImageApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str).build().create(DownloadImageApi.class);
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(mApi.downloadImageWithUrl(str).execute().body().in());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.mes1", "dowim", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void loadLocal(Context context) {
        String string;
        ArrayList arrayList = new ArrayList();
        try {
            synchronized (LOCK) {
                string = KevaSpAopHook.getSharedPreferences(context, "app_notify_info", 0).getString("notify_list", null);
            }
            if (!StringUtils.isEmpty(string)) {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    long jOptLong = jSONObject.optLong("time", 0L);
                    int iOptInt = jSONObject.optInt("id", 0);
                    if (iOptInt > 0) {
                        arrayList.add(new C454180Hkj(iOptInt, jOptLong));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.mes1", "loloc", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!arrayList.isEmpty()) {
            try {
                List<C454180Hkj> list = NOTIFY_ITEMS;
                list.clear();
                list.addAll(arrayList);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.awe.man.mes1", "loloc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void handleSelfMessage(Context context, String str) {
        handleMessage(context, str, 20, null);
    }

    public static void saveNotifyList(Context context, String str) {
        synchronized (LOCK) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "app_notify_info", 0).edit();
            editorEdit.putString("notify_list", str);
            editorEdit.commit();
        }
    }

    public static boolean shouldFilterInconsistentUid(PushMsg pushMsg, boolean z) throws JSONException {
        Uri uri;
        boolean zEquals;
        String secUid;
        String queryParameter;
        String str;
        String str2 = pushMsg.openUrl;
        boolean z2 = false;
        if (TextUtils.isEmpty(str2) || (uri = Uri.parse(str2)) == null) {
            return false;
        }
        String queryParameter2 = uri.getQueryParameter("need_filter_uid");
        if (queryParameter2 == null) {
            queryParameter2 = "0";
        }
        if (queryParameter2.equals("0")) {
            return false;
        }
        try {
            secUid = AccountProxyService.userService().getCurUser().getSecUid();
        } catch (NullPointerException e) {
            e = e;
        }
        try {
            queryParameter = uri.getQueryParameter("sec_target_uid");
        } catch (NullPointerException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.mes1", "shofilinc4uid", "java/lang/NullPointerException", ProfileManager.VERSION);
            zEquals = true;
            return !zEquals;
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        zEquals = TextUtils.equals(secUid, queryParameter);
        if (!zEquals) {
            Iterator<String> it = AccountProxyService.userService().allUidList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (TextUtils.equals(queryParameter, AccountProxyService.userService().findSignificanUserInfo(it.next()).LJII())) {
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                str = "multi_uid";
            } else {
                str = "inconsistent_uid";
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("target uid= ");
                sb.append(queryParameter);
                sb.append(", current uid=");
                sb.append(secUid);
                C454080HkZ.LIZLLL(pushMsg, str, StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("target uid= ");
                sb2.append(queryParameter);
                sb2.append(", current uid=");
                sb2.append(secUid);
                C454080HkZ.LJ(pushMsg, str, StringBuilderCache.release(sb2));
            }
        }
        return !zEquals;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065 A[PHI: r3
      0x0065: PHI (r3v3 long) = (r3v2 long), (r3v4 long) binds: [B:21:0x005c, B:23:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void checkOldList(android.content.Context r19, long r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.awemepushlib.manager.MessageShowHandler.checkOldList(android.content.Context, long):void");
    }

    public static void proxyShowWithNotification(final Context context, final int i, final PushMsg pushMsg) throws JSONException, Resources.NotFoundException {
        if (mAllowPushImage && !StringUtils.isEmpty(pushMsg.imageUrl)) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.awe.t.awe8", "cansim", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!"Hisense".equalsIgnoreCase(Build.BRAND)) {
                final Bitmap[] bitmapArr = new Bitmap[1];
                final Bitmap[] bitmapArr2 = new Bitmap[1];
                Task.call(new Callable() { // from class: X.0Hkf
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return MessageShowHandler.lambda$proxyShowWithNotification$0(bitmapArr2, pushMsg, context, bitmapArr, i);
                    }
                }, ThreadPoolHelper.getIOExecutor()).continueWith(new Continuation() { // from class: X.0Hke
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        return MessageShowHandler.lambda$proxyShowWithNotification$1(context, bitmapArr2, bitmapArr, i, pushMsg, task);
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
        }
        showWithNotification(context, null, null, i, null, pushMsg);
    }

    public static void processMessage(final Context context, final int i, final PushMsg pushMsg) throws JSONException {
        JSONObject jSONObject;
        boolean zIsScreenOn;
        Integer num;
        try {
            if (TextUtils.equals(Build.MANUFACTURER.toLowerCase(), "oppo")) {
                C447700HaH c447700HaHLIZLLL = C447700HaH.LIZLLL();
                if (!c447700HaHLIZLLL.LJ) {
                    synchronized (c447700HaHLIZLLL) {
                        if (!c447700HaHLIZLLL.LJ) {
                            c447700HaHLIZLLL.LIZJ = C0IJF.LJIIL().LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), "is_allow_oppo_push", true);
                            c447700HaHLIZLLL.LJ = true;
                        }
                    }
                }
                if (!c447700HaHLIZLLL.LIZJ) {
                    C454080HkZ.LJ(pushMsg, "oppo_push_dialog", "not allow show oppo push dialog");
                    return;
                }
            }
            if (!mLocalListLoaded) {
                loadLocal(context);
                mLocalListLoaded = true;
            }
            JSONObject jSONObject2 = null;
            try {
                zIsScreenOn = ((PowerManager) context.getSystemService("power")).isScreenOn();
                num = -1;
                Display display = ((DisplayManager) context.getSystemService("display")).getDisplay(0);
                if (display != null) {
                    Object objInvokeMethod = ReflectUtils.invokeMethod(Display.class, "getState", display);
                    if (objInvokeMethod instanceof Integer) {
                        num = (Integer) objInvokeMethod;
                    }
                    Logger.debug();
                }
                jSONObject = new JSONObject();
            } catch (Exception e) {
                e = e;
            }
            try {
                jSONObject.put("interactive_state", zIsScreenOn);
                if (num.intValue() > -1) {
                    jSONObject.put("display_state", num);
                }
                Logger.debug();
            } catch (Exception e2) {
                e = e2;
                jSONObject2 = jSONObject;
                CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.mes1", "prme", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = jSONObject2;
                if (sendEventAndfilterNotify(context, pushMsg, i, jSONObject)) {
                    return;
                }
                sHandler.post(new Runnable() { // from class: X.0Hkd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException, Resources.NotFoundException {
                        MessageShowHandler.proxyShowWithNotification(context, i, pushMsg);
                        MessageShowHandler.checkOldList(context, pushMsg.id);
                    }
                });
            }
            if (sendEventAndfilterNotify(context, pushMsg, i, jSONObject) && !shouldFilterInconsistentUid(pushMsg, false)) {
                sHandler.post(new Runnable() { // from class: X.0Hkd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException, Resources.NotFoundException {
                        MessageShowHandler.proxyShowWithNotification(context, i, pushMsg);
                        MessageShowHandler.checkOldList(context, pushMsg.id);
                    }
                });
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.awe.man.mes1", "prme", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[Catch: all -> 0x0070, TRY_ENTER, TryCatch #0 {all -> 0x0070, blocks: (B:4:0x0004, B:13:0x0022, B:16:0x002c, B:19:0x0035, B:21:0x004d, B:22:0x0052, B:18:0x0032, B:8:0x0015), top: B:30:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:4:0x0004, B:13:0x0022, B:16:0x002c, B:19:0x0035, B:21:0x004d, B:22:0x0052, B:18:0x0032, B:8:0x0015), top: B:30:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent getIntent(android.content.Context r5, int r6, com.ss.android.ugc.awemepushlib.model.PushMsg r7, int r8) {
        /*
            r2 = 2
            r4 = 0
            if (r8 != r2) goto L15
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Throwable -> L70
            r1.<init>()     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = r5.getPackageName()     // Catch: java.lang.Throwable -> L12
            r1.setPackage(r0)     // Catch: java.lang.Throwable -> L12
            r4 = r1
            goto L22
        L12:
            r5 = move-exception
            r4 = r1
            goto L74
        L15:
            android.content.Intent r1 = X.C454150Hkg.LIZ(r5, r7)     // Catch: java.lang.Throwable -> L70
            if (r1 != 0) goto L1c
            return r4
        L1c:
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r1.addFlags(r0)     // Catch: java.lang.Throwable -> L72
            r4 = r1
        L22:
            java.lang.String r0 = "from_notification"
            r1 = 1
            r4.putExtra(r0, r1)     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "msg_from"
            if (r8 != 0) goto L30
            r4.putExtra(r0, r1)     // Catch: java.lang.Throwable -> L70
            goto L35
        L30:
            if (r8 != r1) goto L35
            r4.putExtra(r0, r2)     // Catch: java.lang.Throwable -> L70
        L35:
            java.lang.String r2 = "msg_id"
            long r0 = r7.id     // Catch: java.lang.Throwable -> L70
            r4.putExtra(r2, r0)     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "message_from"
            r4.putExtra(r0, r6)     // Catch: java.lang.Throwable -> L70
            com.ss.android.ugc.awemepushlib.model.PushMsg$Extra r0 = r7.extra     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = r0.toJsonString()     // Catch: java.lang.Throwable -> L70
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L52
            java.lang.String r0 = "message_extra"
            r4.putExtra(r0, r1)     // Catch: java.lang.Throwable -> L70
        L52:
            java.lang.String r1 = "push_body"
            org.json.JSONObject r0 = r7.getOriginData()     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Throwable -> L70
            r4.putExtra(r1, r0)     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = "imageType"
            int r0 = r7.imageType     // Catch: java.lang.Throwable -> L70
            r4.putExtra(r1, r0)     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = "target_sec_uid"
            java.lang.String r0 = r7.targetSecUid     // Catch: java.lang.Throwable -> L70
            r4.putExtra(r1, r0)     // Catch: java.lang.Throwable -> L70
            return r4
        L70:
            r5 = move-exception
            goto L74
        L72:
            r5 = move-exception
            r4 = r1
        L74:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.awe.man.mes1"
            java.lang.String r0 = "gint2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.awemepushlib.manager.MessageShowHandler.getIntent(android.content.Context, int, com.ss.android.ugc.awemepushlib.model.PushMsg, int):android.content.Intent");
    }

    public static void handleMessage(Context context, String str, int i, String str2) {
        PushMsg pushMsgFrom;
        boolean z;
        boolean zApplyCount;
        if (StringUtils.isEmpty(str) || (pushMsgFrom = PushMsg.from(str)) == null) {
            return;
        }
        pushMsgFrom.channel = i;
        C451910Hh4 c451910Hh4 = C451910Hh4.c;
        c451910Hh4.getClass();
        try {
            int i2 = pushMsgFrom.extra.badgeCount;
            if (i2 >= 0 || (i2 = pushMsgFrom.badge) >= 0) {
                String stackTraceString = "";
                int i3 = pushMsgFrom.badgeType;
                if (i3 == 0) {
                    zApplyCount = c451910Hh4.a.addRedBadgeNumber(context, i2);
                } else if (i3 != 1 && C0HD8.LIZIZ().LJ()) {
                    zApplyCount = c451910Hh4.a.addRedBadgeNumber(context, i2);
                } else {
                    zApplyCount = c451910Hh4.a.applyCount(context, i2);
                }
                if (!zApplyCount) {
                    stackTraceString = Log.getStackTraceString(new Throwable());
                }
                C451910Hh4.LIZJ(context, zApplyCount, stackTraceString, pushMsgFrom);
                C451910Hh4.LIZLLL(context, i2, zApplyCount, stackTraceString, pushMsgFrom);
                if (1 == pushMsgFrom.extra.redBadgeOnly) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("redBadgeOnly=");
                    sb.append(pushMsgFrom.extra.redBadgeOnly);
                    C454080HkZ.LJ(pushMsgFrom, "only_badge", StringBuilderCache.release(sb));
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.man.awe26", "reared5onl", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (AppMonitor.INSTANCE.getCurrentActivity() == null) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject = new JSONObject(C454150Hkg.LIZIZ(i, pushMsgFrom, z));
        try {
            jSONObject.put("real_receive_time", System.currentTimeMillis());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus4", "senpusrec1e", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_receive", jSONObject, "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "sendPushReceiveEvent", "(Lcom/ss/android/ugc/awemepushlib/model/PushMsg;I)V", ProfileManager.VERSION);
        C454080HkZ.LIZ(pushMsgFrom.openUrl, true);
        pushMsgFrom.extra.turn_screen_on = false;
        processMessage(context, i, pushMsgFrom);
        C447700HaH.LIZLLL().LIZIZ().edit().putLong("last_notify_time", System.currentTimeMillis()).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean sendEventAndfilterNotify(android.content.Context r17, com.ss.android.ugc.awemepushlib.model.PushMsg r18, int r19, org.json.JSONObject r20) throws org.json.JSONException {
        /*
            java.lang.String r14 = "news_achieve"
            r2 = r18
            long r15 = r2.id
            r6 = r19
            long r3 = (long) r6
            r1 = 1
            org.json.JSONObject[] r5 = new org.json.JSONObject[r1]
            r0 = 0
            r5[r0] = r20
            r13 = r17
            r17 = r3
            r19 = r5
            X.C454080HkZ.onEvent(r13, r14, r15, r17, r19)
            r5 = 6
            if (r6 != r5) goto L2b
            java.lang.String r14 = "umeng_news_achieve"
            long r15 = r2.id
            org.json.JSONObject[] r5 = new org.json.JSONObject[r1]
            r5[r0] = r20
            r17 = r3
            r19 = r5
            X.C454080HkZ.onEvent(r13, r14, r15, r17, r19)
        L2b:
            long r5 = java.lang.System.currentTimeMillis()
            int r3 = r2.pass_through
            if (r3 == 0) goto Lca
            int r3 = r2.filter
            if (r3 == 0) goto Lca
            X.0HaH r8 = X.C447700HaH.LIZLLL()
            long r3 = r2.id
            r8.getClass()
            X.0Hka r7 = new X.0Hka
            X.0Hkb r9 = r8.LJIIJ
            java.util.Objects.requireNonNull(r9)
            r7.<init>()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r7.LIZ = r3
            r7.LIZIZ = r5
            X.0Hkb r3 = r8.LJIIJ
            boolean r12 = r3.LIZIZ(r7)
            if (r12 == 0) goto L92
            X.0Hkb r11 = r8.LJIIJ
            monitor-enter(r11)
            java.util.TreeMap<X.0Hka, X.0Hka> r3 = r11.LIZIZ     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L7c
            java.lang.Object r10 = r3.get(r7)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L7c
            X.0Hka r10 = (X.C454090Hka) r10     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L7c
            com.bytedance.common.utility.Logger.debug()     // Catch: java.lang.Exception -> L69 java.lang.Throwable -> L7c
            goto L7f
        L69:
            r9 = move-exception
            goto L6d
        L6b:
            r9 = move-exception
            r10 = 0
        L6d:
            java.lang.String r6 = "c.s.a.pus9.ap.idc"
            java.lang.String r5 = "gid"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r6, r5, r4, r3)     // Catch: java.lang.Throwable -> L7c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r9)     // Catch: java.lang.Throwable -> L7c
            goto L7f
        L7c:
            r0 = move-exception
            monitor-exit(r11)
            throw r0
        L7f:
            monitor-exit(r11)
            if (r10 == 0) goto L92
            com.bytedance.common.utility.Logger.debug()
            long r5 = r7.LIZIZ
            long r3 = r10.LIZIZ
            long r5 = r5 - r3
            r9 = 43200000(0x2932e00, double:2.1343636E-316)
            int r3 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r3 <= 0) goto L92
            r12 = 0
        L92:
            com.bytedance.common.utility.Logger.debug()
            X.0Hkb r3 = r8.LJIIJ
            r3.LIZ(r7)
            r8.LJ()
            if (r12 == 0) goto Lca
            com.bytedance.common.utility.Logger.debug()
            java.lang.String r14 = "news_forbid"
            long r15 = r2.id
            r17 = 2
            org.json.JSONObject[] r0 = new org.json.JSONObject[r0]
            r19 = r0
            X.C454080HkZ.onEvent(r13, r14, r15, r17, r19)
            java.lang.String r6 = "message_repeat"
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "id="
            r5.append(r0)
            long r3 = r2.id
            r5.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            X.C454080HkZ.LJ(r2, r6, r0)
            X.C454170Hki.LIZ()
            return r1
        Lca:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.awemepushlib.manager.MessageShowHandler.sendEventAndfilterNotify(android.content.Context, com.ss.android.ugc.awemepushlib.model.PushMsg, int, org.json.JSONObject):boolean");
    }

    public static void handleMessage(Context context, int i, String str, int i2, String str2) {
        if (context == null || i != 1 || str == null) {
            return;
        }
        try {
            AppHooks.InitHook initHook = AppHooks.getInitHook();
            if (initHook != null) {
                initHook.tryInit(context);
            }
            C447700HaH c447700HaHLIZLLL = C447700HaH.LIZLLL();
            if (c447700HaHLIZLLL.LIZ(context) && c447700HaHLIZLLL.LJIILJJIL && !TextUtils.isEmpty(str)) {
                handleMessage(context, str, i2, str2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.man.mes1", "hme", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static Object lambda$proxyShowWithNotification$0(Bitmap[] bitmapArr, PushMsg pushMsg, Context context, Bitmap[] bitmapArr2, int i) throws JSONException, Resources.NotFoundException {
        Context context2;
        String str;
        boolean z;
        try {
            context2 = context;
            Bitmap bitmapDownloadImage = downloadImage(pushMsg.imageUrl);
            bitmapArr[0] = bitmapDownloadImage;
            if (bitmapDownloadImage == null) {
                bitmapArr[0] = downloadImage(pushMsg.imageUrl);
                C284810AzE c284810AzE = new C284810AzE();
                if (bitmapArr[0] != null) {
                    z = true;
                } else {
                    z = false;
                }
                c284810AzE.LIZ.put("retrySuccess", Boolean.valueOf(z));
                context2 = context2;
                C454080HkZ.onEvent(context2, "push_image_retry", 0L, 0L, c284810AzE.LIZ());
            }
            if (!TextUtils.isEmpty(pushMsg.extra.largeModeIconUrl)) {
                bitmapArr2[0] = downloadImage(pushMsg.extra.largeModeIconUrl);
            }
            String str2 = pushMsg.title;
            String str3 = pushMsg.text;
            String str4 = pushMsg.imageUrl;
            Bitmap bitmap = bitmapArr[0];
            int i2 = pushMsg.imageType;
            if (bitmap == null) {
                str = "imageUrlbitmap==null";
            } else {
                str = "";
            }
            setBitmap(str2, str3, str4, bitmap, i2, str);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.mes1", "lam49swnot13", "java/lang/Exception", ProfileManager.VERSION);
            setBitmap(pushMsg.title, pushMsg.text, pushMsg.imageUrl, null, pushMsg.imageType, Log.getStackTraceString(e));
            showWithNotification(context2, null, null, i, null, pushMsg);
            return null;
        }
    }

    public void handle3rdMessage(Context context, int i, String str, int i2, String str2, boolean z) {
        handleMessage(context, i, str, i2, str2);
    }

    public static /* synthetic */ Object lambda$proxyShowWithNotification$1(Context context, Bitmap[] bitmapArr, Bitmap[] bitmapArr2, int i, PushMsg pushMsg, Task task) throws JSONException, Resources.NotFoundException {
        showWithNotification(context, bitmapArr[0], bitmapArr2[0], i, null, pushMsg);
        return null;
    }

    public static void setBitmap(String str, String str2, String str3, Bitmap bitmap, int i, String str4) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair(MiPushMessage.KEY_CONTENT, str2);
        eventJsonBuilderNewBuilder.addValuePair(MiPushMessage.KEY_TITLE, str);
        eventJsonBuilderNewBuilder.addValuePair("imageUrl", str3);
        eventJsonBuilderNewBuilder.addValuePair("errorMsg", str4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        eventJsonBuilderNewBuilder.addValuePair("imageType", StringBuilderCache.release(sb));
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        if (bitmap != null) {
            TerminalMonitor.monitorStatusRate("aweme_push_image_load_error_rate", 0, jSONObjectBuild);
        } else {
            if (!TextUtils.isEmpty(str4) && str4.contains("network not available")) {
                return;
            }
            TerminalMonitor.monitorStatusRate("aweme_push_image_load_error_rate", 1, jSONObjectBuild);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03d5 A[Catch: Exception -> 0x0527, TryCatch #5 {Exception -> 0x0527, blocks: (B:162:0x03ca, B:164:0x03d5, B:166:0x03d9, B:175:0x0414, B:187:0x0443, B:189:0x044b, B:190:0x0466, B:192:0x047c, B:193:0x047f, B:186:0x0438, B:170:0x03fb, B:174:0x040f, B:173:0x0401, B:168:0x03e8, B:177:0x0418, B:181:0x042d, B:184:0x0433), top: B:233:0x03ca, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03fb A[Catch: Exception -> 0x0527, TRY_ENTER, TryCatch #5 {Exception -> 0x0527, blocks: (B:162:0x03ca, B:164:0x03d5, B:166:0x03d9, B:175:0x0414, B:187:0x0443, B:189:0x044b, B:190:0x0466, B:192:0x047c, B:193:0x047f, B:186:0x0438, B:170:0x03fb, B:174:0x040f, B:173:0x0401, B:168:0x03e8, B:177:0x0418, B:181:0x042d, B:184:0x0433), top: B:233:0x03ca, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x044b A[Catch: Exception -> 0x0527, TryCatch #5 {Exception -> 0x0527, blocks: (B:162:0x03ca, B:164:0x03d5, B:166:0x03d9, B:175:0x0414, B:187:0x0443, B:189:0x044b, B:190:0x0466, B:192:0x047c, B:193:0x047f, B:186:0x0438, B:170:0x03fb, B:174:0x040f, B:173:0x0401, B:168:0x03e8, B:177:0x0418, B:181:0x042d, B:184:0x0433), top: B:233:0x03ca, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x047c A[Catch: Exception -> 0x0527, TryCatch #5 {Exception -> 0x0527, blocks: (B:162:0x03ca, B:164:0x03d5, B:166:0x03d9, B:175:0x0414, B:187:0x0443, B:189:0x044b, B:190:0x0466, B:192:0x047c, B:193:0x047f, B:186:0x0438, B:170:0x03fb, B:174:0x040f, B:173:0x0401, B:168:0x03e8, B:177:0x0418, B:181:0x042d, B:184:0x0433), top: B:233:0x03ca, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04da A[Catch: Exception -> 0x0507, TryCatch #4 {Exception -> 0x0507, blocks: (B:195:0x0485, B:197:0x049e, B:207:0x04da, B:212:0x04f1, B:213:0x04f7, B:211:0x04ea, B:199:0x04a6, B:201:0x04b0, B:203:0x04b8, B:204:0x04bb, B:206:0x04ce), top: B:231:0x0485 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0548 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0418 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0485 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [X.1C9a] */
    /* JADX WARN: Type inference failed for: r2v20, types: [X.0HuK, androidx.core.app.NotificationCompat$Style] */
    /* JADX WARN: Type inference failed for: r2v21, types: [X.0HuH, androidx.core.app.NotificationCompat$Style] */
    /* JADX WARN: Type inference failed for: r2v22, types: [androidx.media.app.NotificationCompat$MediaStyle] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0HuE, androidx.core.app.NotificationCompat$Style] */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.core.app.NotificationCompat$Style] */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.core.app.NotificationCompat$Builder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void showWithNotification(final android.content.Context r17, android.graphics.Bitmap r18, android.graphics.Bitmap r19, int r20, android.content.Intent r21, com.ss.android.ugc.awemepushlib.model.PushMsg r22) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.awemepushlib.manager.MessageShowHandler.showWithNotification(android.content.Context, android.graphics.Bitmap, android.graphics.Bitmap, int, android.content.Intent, com.ss.android.ugc.awemepushlib.model.PushMsg):void");
    }
}
