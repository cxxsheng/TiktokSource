package com.ss.android.ugc.aweme.app;

import X.InterfaceC444190HNe;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.common.applog.AppLog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.app.CommandDispatcher;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class CommandDispatcher implements InterfaceC444190HNe {
    public static final String LIZLLL = CommonConstants.LIZ("/command/feedback/");
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public final LinkedHashSet<Long> LIZ = new LinkedHashSet<>();
    public PthreadHandlerThreadV2 LIZIZ;
    public WeakHandler LIZJ;

    public interface CommandDispatcherApi {
        @FormUrlEncoded
        @POST
        ListenableFuture<String> doPost(@Url String str, @FieldMap Map<String, String> map);
    }

    public CommandDispatcher() {
        new ArrayList();
    }

    public final synchronized Handler LIZ() {
        if (this.LIZIZ == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AppData-AsyncOp");
            this.LIZIZ = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            WeakHandler weakHandler = new WeakHandler(this.LIZIZ.getLooper(), new WeakHandler.IHandler() { // from class: X.0HKo
                @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                public final void handleMsg(Message message) {
                    this.a.getClass();
                    try {
                        if (message.what == 104) {
                            try {
                                JSONObject jSONObject = (JSONObject) message.obj;
                                jSONObject.optLong("i");
                                jSONObject.optString("t");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.com44", "hopms", "java/lang/Exception", ProfileManager.VERSION);
                                Logger.debug();
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.com44", "lam2ophan2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            QmiHandler.setName2(weakHandler, "CommandDispatcher_getOpHandler_mOpHandler");
            this.LIZJ = weakHandler;
            CrashlyticsWrapper.logCustom("command_dispatcher_handler", null);
        }
        return this.LIZJ;
    }

    public final void LIZJ(LinkedHashSet<Long> linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        synchronized (this.LIZ) {
            linkedHashSet.addAll(this.LIZ);
        }
        int size = linkedHashSet.size() - 100;
        Iterator<Long> it = linkedHashSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            Long next = it.next();
            if (i > size) {
                break;
            }
            linkedHashSet.remove(next);
            i++;
        }
        synchronized (this.LIZ) {
            this.LIZ.addAll(linkedHashSet);
        }
    }

    public final void LIZIZ(List<String> list) {
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null && !StringUtils.isEmpty(str)) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    LinkedHashSet<Long> linkedHashSet = new LinkedHashSet<>();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        long jOptLong = jSONObject.optLong("i");
                        if (jOptLong > 0) {
                            linkedHashSet.add(Long.valueOf(jOptLong));
                            Handler handlerLIZ = LIZ();
                            if (handlerLIZ != null) {
                                handlerLIZ.sendMessage(handlerLIZ.obtainMessage(104, jSONObject));
                            }
                        }
                    }
                    if (!linkedHashSet.isEmpty()) {
                        LIZJ(linkedHashSet);
                        if (LJ.compareAndSet(false, true)) {
                            ThreadMethodProxy.start(new TransmitThread() { // from class: X.0HKq
                                public CallbackRunnable _d_p;

                                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                                public final void run() {
                                    try {
                                        StackCarrier.replay((IContextGetter) this);
                                        LIZLLL();
                                    } finally {
                                        StackCarrier.restore((IContextGetter) this);
                                    }
                                }

                                public final void LIZLLL() throws InterruptedException {
                                    long lastActiveTime = AppLog.getLastActiveTime();
                                    while (System.currentTimeMillis() - lastActiveTime < 60000) {
                                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                        synchronized (this.u.LIZ) {
                                            linkedHashSet2.addAll(this.u.LIZ);
                                        }
                                        if (!linkedHashSet2.isEmpty()) {
                                            StringBuilder sb = new StringBuilder();
                                            Iterator it2 = linkedHashSet2.iterator();
                                            while (it2.hasNext()) {
                                                long jLongValue = ((Long) it2.next()).longValue();
                                                if (jLongValue > 0) {
                                                    sb.append(jLongValue);
                                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                }
                                            }
                                            if (sb.length() == 0) {
                                                break;
                                            }
                                            try {
                                                if (!LJ(sb.substring(0, sb.length() - 1)).booleanValue()) {
                                                    break;
                                                }
                                                synchronized (this.u.LIZ) {
                                                    this.u.LIZ.removeAll(linkedHashSet2);
                                                }
                                                try {
                                                    Thread.sleep(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                                                } catch (InterruptedException e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.com87", "com_ss_android_ugc_aweme_app_CommandDispatcher$CommandFeedbackThread_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                            } catch (Exception e2) {
                                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.com87", "dofee", "java/lang/Exception", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                    CommandDispatcher.LJ.set(false);
                                }

                                public static Boolean LJ(String str2) throws Throwable {
                                    if (StringUtils.isEmpty(str2)) {
                                        return Boolean.FALSE;
                                    }
                                    CommandDispatcher.CommandDispatcherApi commandDispatcherApi = (CommandDispatcher.CommandDispatcherApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(CommandDispatcher.CommandDispatcherApi.class);
                                    HashMap map = new HashMap();
                                    map.put("command_ids", str2);
                                    try {
                                        String str3 = commandDispatcherApi.doPost(CommandDispatcher.LIZLLL, map).get();
                                        if (str3 != null && str3.length() != 0) {
                                            return Boolean.valueOf("success".equals(JSONObjectProtectorUtils.getString(new JSONObject(str3), "message")));
                                        }
                                        return Boolean.FALSE;
                                    } catch (ExecutionException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.com87", "senfee", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                                        throw e.getCause();
                                    }
                                }
                            });
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.com44", "chcom5hea", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }
}
