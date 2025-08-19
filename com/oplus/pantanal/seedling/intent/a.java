package com.oplus.pantanal.seedling.intent;

import X.C0H58;
import X.C2214601BfD;
import X.C2214701BfN;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.convertor.JsonToSeedlingCardOptionsConvertor;
import com.oplus.pantanal.seedling.intent.IIntentResultCallBack;
import com.oplus.pantanal.seedling.intent.a;
import com.oplus.pantanal.seedling.util.Logger;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class a implements IIntentManager {
    public static final ConcurrentHashMap<String, IIntentResultCallBack> c = new ConcurrentHashMap<>();
    public static final Lazy<a> d = LazyKt__LazyJVMKt.lazy(C0193a.a);
    public static Long e;
    public final C2214701BfN a;
    public final Messenger b;

    /* renamed from: com.oplus.pantanal.seedling.intent.a$a, reason: collision with other inner class name */
    public static final class C0193a extends Lambda implements Function0<a> {
        public static final C0193a a = new C0193a();

        public C0193a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a();
        }
    }

    public static String LIZ(Bundle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            JSONArray jSONArray = new JSONArray(it.getString("intentValue"));
            int length = jSONArray.length();
            if (length > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    Object obj = jSONArray.get(i);
                    JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                    if (jSONObject != null) {
                        jSONObject.remove("data");
                        jSONObject.remove("options");
                    }
                    if (i2 >= length) {
                        break;
                    }
                    i = i2;
                }
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "intentArray.toString()");
            return string;
        } catch (Throwable th) {
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl == null) {
                return "";
            }
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("logMessage error:", thM1869exceptionOrNullimpl));
            return "";
        }
    }

    public static String LIZIZ(Long l, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) str);
        sb.append('_');
        sb.append(l);
        return sb.toString();
    }

    public static JSONObject LIZJ(SeedlingIntent seedlingIntent) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timestamp", seedlingIntent.getTimestamp());
        jSONObject.put("action", seedlingIntent.getAction());
        jSONObject.put("flag", seedlingIntent.getFlag().getFlag());
        jSONObject.put("data", seedlingIntent.getData());
        jSONObject.put("options", seedlingIntent.getOptions());
        jSONObject.put("instance_id", seedlingIntent.getTimestamp());
        jSONObject.put("serviceInstanceId", seedlingIntent.getServiceInstanceId());
        jSONObject.put("isSupportMultiInstance", seedlingIntent.isSupportMultiInstance());
        if (seedlingIntent.getCardOptions() != null) {
            jSONObject.put("card_options", ConvertorFactory.INSTANCE.get(JsonToSeedlingCardOptionsConvertor.class).from(seedlingIntent.getCardOptions()));
        }
        return jSONObject;
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public final void unRegisterResultCallBack(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Logger.INSTANCE.d("SEEDLING_SUPPORT_SDK(3000004)", "unRegisterResultCallBack");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, this.a);
        c.clear();
    }

    public static final class b {
        public static a LIZ() {
            return a.d.getValue();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1BfN] */
    public a() {
        Logger.INSTANCE.d("SEEDLING_SUPPORT_SDK(3000004)", "IntentManager has init");
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        this.b = new Messenger(new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1BfE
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
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i == 0) {
                    Intrinsics.checkNotNullExpressionValue(msg.getData(), "msg.data");
                    Bundle data = msg.getData();
                    String string = data.getString("action", null);
                    long j = data.getLong("timestamp", 0L);
                    int i2 = data.getInt("flag", 0);
                    a aVar = this.r;
                    String string2 = data.getString("action");
                    Long lValueOf = Long.valueOf(j);
                    aVar.getClass();
                    String strLIZIZ = a.LIZIZ(lValueOf, string2);
                    ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = a.c;
                    if (concurrentHashMap != null) {
                        IIntentResultCallBack orDefault = concurrentHashMap.getOrDefault(strLIZIZ, null);
                        int i3 = data.getInt(MiPushCommandMessage.KEY_RESULT_CODE);
                        Logger logger = Logger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("createResultCallBackMessenger,call back to user.action=");
                        sb.append((Object) string);
                        sb.append(",flag=");
                        sb.append(i2);
                        logger.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
                        a.LJ(this.r, i3, strLIZIZ, orDefault, string, i2, j);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
                }
                Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("createResultCallBackMessenger,current msg not supported,msg.what=", Integer.valueOf(i)));
            }
        });
        this.a = new BroadcastReceiver() { // from class: X.1BfN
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

            public final void LIZ(Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Logger logger = Logger.INSTANCE;
                logger.d("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("onReceive: ", intent));
                if (intent != null) {
                    a aVar = this.LIZ;
                    String stringExtra = intent.getStringExtra("intent_trace_context");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    C2214311Bek.LIZ(stringExtra, "106");
                    long longExtra = intent.getLongExtra("timestamp", 0L);
                    int intExtra = intent.getIntExtra("flag", 0);
                    String action = intent.getAction();
                    Long lValueOf = Long.valueOf(longExtra);
                    ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = a.c;
                    aVar.getClass();
                    String strLIZIZ = a.LIZIZ(lValueOf, action);
                    ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap2 = a.c;
                    if (concurrentHashMap2 != null) {
                        IIntentResultCallBack orDefault = concurrentHashMap2.getOrDefault(strLIZIZ, null);
                        int resultCode = getResultCode();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("createResultCallBackBroadCastReceiver,call back to user.action=");
                        sb.append((Object) intent.getAction());
                        sb.append(",flag=");
                        sb.append(intExtra);
                        logger.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
                        a.LJ(aVar, resultCode, strLIZIZ, orDefault, intent.getAction(), intExtra, longExtra);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
                }
            }
        };
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public final void registerResultCallBack(Context context, String[] actions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actions, "actions");
        IntentFilter intentFilter = new IntentFilter();
        int length = actions.length;
        int i = 0;
        while (i < length) {
            String str = actions[i];
            i++;
            intentFilter.addAction(str);
        }
        Logger.INSTANCE.d("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("registerResultCallBack,actions = ", actions));
        C2214701BfN c2214701BfN = this.a;
        if (c2214701BfN != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c2214701BfN, intentFilter, 2);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c2214701BfN, intentFilter);
            }
        }
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public final int sendSeedlings(Context context, List<SeedlingIntent> intents) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intents, "intents");
        int iLIZ = 0;
        try {
            b.LIZ().getClass();
            JSONArray jSONArray = new JSONArray();
            Iterator<SeedlingIntent> it = intents.iterator();
            while (it.hasNext()) {
                jSONArray.put(LIZJ(it.next()));
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "results.toString()");
            Bundle bundle = new Bundle();
            bundle.putString("intentValue", string);
            iLIZ = C2214601BfD.LIZ(context, bundle);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("seedlingIntent to UMS error: ", thM1869exceptionOrNullimpl.getMessage()));
        }
        return iLIZ;
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public final int sendSeedling(Context context, SeedlingIntent intent, IIntentResultCallBack iIntentResultCallBack) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Logger.INSTANCE.d("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("sendSeedling, instanceId：", Long.valueOf(intent.getTimestamp())));
        int iLIZ = 0;
        try {
            a aVarLIZ = b.LIZ();
            aVarLIZ.getClass();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(LIZJ(intent));
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "results.toString()");
            Bundle bundle = new Bundle();
            bundle.putString("intentValue", string);
            aVarLIZ.LIZLLL(iIntentResultCallBack, context, intent, aVarLIZ, bundle);
            iLIZ = C2214601BfD.LIZ(context, bundle);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("seedlingIntent to UMS error: ", thM1869exceptionOrNullimpl.getMessage()));
        }
        return iLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.oplus.pantanal.seedling.intent.IIntentResultCallBack r11, android.content.Context r12, com.oplus.pantanal.seedling.bean.SeedlingIntent r13, com.oplus.pantanal.seedling.intent.a r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.intent.a.LIZLLL(com.oplus.pantanal.seedling.intent.IIntentResultCallBack, android.content.Context, com.oplus.pantanal.seedling.bean.SeedlingIntent, com.oplus.pantanal.seedling.intent.a, android.os.Bundle):void");
    }

    public static final void LJ(a aVar, int i, String str, IIntentResultCallBack iIntentResultCallBack, String str2, int i2, long j) {
        String strRelease;
        aVar.getClass();
        Logger logger = Logger.INSTANCE;
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("createCallBack: resultCode = ", Integer.valueOf(i)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createCallBack: key = ");
        sb.append(str);
        sb.append(",callBackMap = ");
        ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = c;
        sb.append(concurrentHashMap);
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
        if (iIntentResultCallBack != null) {
            if (str2 != null) {
                boolean z = true;
                if (i != 0 && (i == 1 || i != 2)) {
                    z = false;
                }
                iIntentResultCallBack.onIntentResult(str2, i2, z);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createCallBack,action = ");
                sb2.append(str2);
                sb2.append(",flag=");
                sb2.append(i2);
                sb2.append(",resultCode=");
                sb2.append(i);
                C0H58.LIZLLL(StringBuilderCache.release(sb2));
                iIntentResultCallBack.onIntentResultCodeCallBack(str2, i2, i);
                if (concurrentHashMap.containsKey(str)) {
                    concurrentHashMap.remove(str);
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            strRelease = "createCallBack: action = null";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("createCallBack: callBack = null,key = ");
            sb3.append(str);
            sb3.append(",timestamp=");
            sb3.append(j);
            sb3.append(",flag=");
            sb3.append(i2);
            sb3.append(",map = ");
            sb3.append(concurrentHashMap);
            strRelease = StringBuilderCache.release(sb3);
        }
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", strRelease);
    }
}
