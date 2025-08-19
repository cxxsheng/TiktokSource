package com.ss.android.ugc.aweme.ad.base.trace;

import X.C03WJ;
import X.C1544500qBZ;
import X.C929280aBH;
import X.InterfaceC929310aBK;
import X.InterfaceC944310aZW;
import X.RunnableC929270aBG;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class ComponentTraceHelper {
    public static volatile boolean LIZIZ;
    public static final TransmitHandler LIZLLL;
    public static final C03WJ LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(696));
    public static final HashMap<AwemeRawAd, HashMap<String, C929280aBH>> LIZJ = new HashMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes40.dex */
    public static final class CommonProcess {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CommonProcess[] $VALUES;
        public static final CommonProcess BIND;
        public static final CommonProcess DESTROY;
        public static final CommonProcess FIRST_FRAME;
        public static final CommonProcess IGNORE_SELECTED;
        public static final CommonProcess IGNORE_UN_SELECTED;
        public static final CommonProcess LOAD_FAILED;
        public static final CommonProcess LOAD_SUCCESS;
        public static final CommonProcess PAUSE;
        public static final CommonProcess REAL_FIRST_FRAME;
        public static final CommonProcess RECORD_DATA;
        public static final CommonProcess RESUME;
        public static final CommonProcess SELECTED;
        public static final CommonProcess SHOW_FAILED;
        public static final CommonProcess SHOW_SUCCESS;
        public static final CommonProcess START_LOAD;
        public static final CommonProcess TRY_SHOW;
        public static final CommonProcess UN_BIND;
        public static final CommonProcess UN_SELECTED;
        public static final CommonProcess UN_SELECT_UN_BIND;
        public final String process;

        public static EnumEntries<CommonProcess> getEntries() {
            return $ENTRIES;
        }

        public final String getProcess() {
            return this.process;
        }

        public static CommonProcess[] values() {
            return (CommonProcess[]) $VALUES.clone();
        }

        static {
            CommonProcess commonProcess = new CommonProcess("BIND", 0, "+B");
            BIND = commonProcess;
            CommonProcess commonProcess2 = new CommonProcess("SELECTED", 1, "+S");
            SELECTED = commonProcess2;
            CommonProcess commonProcess3 = new CommonProcess("IGNORE_SELECTED", 2, "++S");
            IGNORE_SELECTED = commonProcess3;
            CommonProcess commonProcess4 = new CommonProcess("RESUME", 3, "R");
            RESUME = commonProcess4;
            CommonProcess commonProcess5 = new CommonProcess("REAL_FIRST_FRAME", 4, "+FF");
            REAL_FIRST_FRAME = commonProcess5;
            CommonProcess commonProcess6 = new CommonProcess("FIRST_FRAME", 5, "FF");
            FIRST_FRAME = commonProcess6;
            CommonProcess commonProcess7 = new CommonProcess("START_LOAD", 6, "SL");
            START_LOAD = commonProcess7;
            CommonProcess commonProcess8 = new CommonProcess("LOAD_FAILED", 7, "LF");
            LOAD_FAILED = commonProcess8;
            CommonProcess commonProcess9 = new CommonProcess("LOAD_SUCCESS", 8, "LS");
            LOAD_SUCCESS = commonProcess9;
            CommonProcess commonProcess10 = new CommonProcess("TRY_SHOW", 9, "TS");
            TRY_SHOW = commonProcess10;
            CommonProcess commonProcess11 = new CommonProcess("SHOW_SUCCESS", 10, "SS");
            SHOW_SUCCESS = commonProcess11;
            CommonProcess commonProcess12 = new CommonProcess("SHOW_FAILED", 11, "SF");
            SHOW_FAILED = commonProcess12;
            CommonProcess commonProcess13 = new CommonProcess("PAUSE", 12, "P");
            PAUSE = commonProcess13;
            CommonProcess commonProcess14 = new CommonProcess("UN_SELECTED", 13, "-S");
            UN_SELECTED = commonProcess14;
            CommonProcess commonProcess15 = new CommonProcess("IGNORE_UN_SELECTED", 14, "--S");
            IGNORE_UN_SELECTED = commonProcess15;
            CommonProcess commonProcess16 = new CommonProcess("UN_BIND", 15, "-B");
            UN_BIND = commonProcess16;
            CommonProcess commonProcess17 = new CommonProcess("UN_SELECT_UN_BIND", 16, "-SB");
            UN_SELECT_UN_BIND = commonProcess17;
            CommonProcess commonProcess18 = new CommonProcess("DESTROY", 17, "-D");
            DESTROY = commonProcess18;
            CommonProcess commonProcess19 = new CommonProcess("RECORD_DATA", 18, "-RD");
            RECORD_DATA = commonProcess19;
            CommonProcess[] commonProcessArr = {commonProcess, commonProcess2, commonProcess3, commonProcess4, commonProcess5, commonProcess6, commonProcess7, commonProcess8, commonProcess9, commonProcess10, commonProcess11, commonProcess12, commonProcess13, commonProcess14, commonProcess15, commonProcess16, commonProcess17, commonProcess18, commonProcess19};
            $VALUES = commonProcessArr;
            $ENTRIES = EnumEntriesKt.enumEntries(commonProcessArr);
        }

        public static CommonProcess valueOf(String str) {
            return (CommonProcess) Enum.valueOf(CommonProcess.class, str);
        }

        public CommonProcess(String str, int i, String str2) {
            this.process = str2;
        }
    }

    public static InterfaceC929310aBK LIZIZ() {
        return (InterfaceC929310aBK) LJI.getValue();
    }

    public static Keva LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static void LIZLLL() {
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        ((ExecutorService) LJFF.getValue()).execute(new Runnable() { // from class: X.0aBE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                JSONObject jSONObject;
                Lazy lazy = ComponentTraceHelper.LIZ;
                Keva kevaLIZJ = ComponentTraceHelper.LIZJ();
                String str = ProfileManager.VERSION;
                String string2 = kevaLIZJ.getString("ad_component_array_key", ProfileManager.VERSION);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Set<String> stringSet = ComponentTraceHelper.LIZJ().getStringSet(string2, SetsKt__SetsKt.emptySet());
                Intrinsics.checkNotNull(stringSet);
                try {
                    Iterator<T> it = stringSet.iterator();
                    while (it.hasNext()) {
                        try {
                            jSONObject = new JSONObject((String) it.next());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.tra2.com71", "senadifstrse", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject = new JSONObject();
                        }
                        jSONObject.put("report_method", ProfileManager.VERSION);
                        AdALogHelper.LJIIIIZZ("component_trace", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        JSONObject jSONObject2 = new JSONObject(jSONObject.optString("component_data", "{}"));
                        Iterator<String> itKeys = jSONObject2.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            JSONObjectProtectorUtils.getJSONObject(jSONObject2, itKeys.next()).remove("trace_time");
                        }
                        jSONObject.put("component_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                        if (iAppLogDepend != null) {
                            iAppLogDepend.onEventV3Json("component_trace", jSONObject);
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.tra2.com71", "senadifstrse", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                Lazy lazy2 = ComponentTraceHelper.LIZ;
                ComponentTraceHelper.LIZJ().storeStringSet(string2, SetsKt__SetsKt.emptySet());
                Keva kevaLIZJ2 = ComponentTraceHelper.LIZJ();
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string2);
                if (intOrNull != null && (string = Integer.valueOf((intOrNull.intValue() + 1) % 2).toString()) != null) {
                    str = string;
                }
                kevaLIZJ2.storeString("ad_component_array_key", str);
            }
        });
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ComponentTraceHelper_<clinit>_handler");
        LIZLLL = transmitHandler;
        LJ = C03WJ.a;
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(244));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(697));
    }

    public static void LJIIJJI(AwemeRawAd awemeRawAd) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        HashMap<String, C929280aBH> map = LIZJ.get(awemeRawAd);
        if (map != null) {
            for (Map.Entry<String, C929280aBH> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue().LJII());
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        Long groupId = awemeRawAd.getGroupId();
        String string2 = null;
        if (groupId != null) {
            string = groupId.toString();
        } else {
            string = null;
        }
        jSONObject2.put("group_id", string);
        Long adId = awemeRawAd.getAdId();
        if (adId != null) {
            string2 = adId.toString();
        }
        jSONObject2.put("ad_id", string2);
        jSONObject2.put("creative_id", awemeRawAd.getCreativeIdStr());
        jSONObject2.put("report_method", "0");
        jSONObject2.put("component_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        AdALogHelper.LJIIIIZZ("component_trace", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            JSONObjectProtectorUtils.getJSONObject(jSONObject, itKeys.next()).remove("trace_time");
        }
        jSONObject2.put("component_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Json("component_trace", jSONObject2);
        }
    }

    public static void LIZ(AwemeRawAd awemeRawAd, String componentName) {
        HashMap<String, C929280aBH> map;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (!ComponentTraceConfig.LIZ().LIZ() || awemeRawAd == null) {
            return;
        }
        if (ComponentTraceConfig.LIZ().LIZJ()) {
            InterfaceC929310aBK interfaceC929310aBKLIZIZ = LIZIZ();
            if (interfaceC929310aBKLIZIZ != null) {
                String creativeIdStr = awemeRawAd.getCreativeIdStr();
                if (creativeIdStr == null) {
                    creativeIdStr = "";
                }
                interfaceC929310aBKLIZIZ.LIZ(creativeIdStr, componentName, false);
                return;
            }
            return;
        }
        if (!LIZIZ) {
            LIZLLL();
        }
        HashMap<AwemeRawAd, HashMap<String, C929280aBH>> map2 = LIZJ;
        if (!map2.containsKey(awemeRawAd)) {
            map2.put(awemeRawAd, new HashMap<>());
        }
        HashMap<String, C929280aBH> map3 = map2.get(awemeRawAd);
        if (map3 != null && !map3.containsKey(componentName) && (map = map2.get(awemeRawAd)) != null) {
            map.put(componentName, new C929280aBH("", System.currentTimeMillis(), "", "{}"));
        }
    }

    public static void LJI(AwemeRawAd awemeRawAd, InterfaceC944310aZW component, int i) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (component.shouldRecordTrace()) {
            LJIIIZ(awemeRawAd, component.toString(), String.valueOf(i), null);
        }
    }

    public static void LJ(InterfaceC944310aZW interfaceC944310aZW, int i, Aweme aweme, AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(interfaceC944310aZW, "enum");
        String componentName = interfaceC944310aZW.toString();
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        LIZLLL.post(new RunnableC929270aBG(i, aweme, awemeRawAd, componentName));
    }

    public static void LJFF(Aweme aweme, InterfaceC944310aZW component, int i, Function1 function1) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(component, "component");
        if (component.shouldRecordTrace()) {
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            LJIIIZ(awemeRawAdLIZIZ, component.toString(), String.valueOf(i), function1);
        }
    }

    public static void LJIIIIZZ(AwemeRawAd awemeRawAd, InterfaceC944310aZW component, CommonProcess commonProcess, Function1 function1) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(commonProcess, "commonProcess");
        if (component.shouldRecordTrace()) {
            LJIIIZ(awemeRawAd, component.toString(), commonProcess.getProcess(), function1);
        }
    }

    public static void LJII(Aweme aweme, AdFeedComponentEnum component, CommonProcess commonProcess, Function1 function1) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(commonProcess, "commonProcess");
        if (component.shouldRecordTrace()) {
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            LJIIIZ(awemeRawAdLIZIZ, component.toString(), commonProcess.getProcess(), function1);
        }
    }

    public static void LJIIIZ(final AwemeRawAd awemeRawAd, final String componentName, final String str, final Function1 function1) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (!ComponentTraceConfig.LIZ().LIZ()) {
            return;
        }
        if (!LIZIZ) {
            LIZLLL();
        }
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            LJIIJ(awemeRawAd, componentName, str, function1);
        } else {
            LIZLLL.post(new Runnable() { // from class: X.0aBJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ComponentTraceHelper.LJIIJ(awemeRawAd, componentName, str, function1);
                }
            });
        }
    }

    public static final void LJIIJ(AwemeRawAd awemeRawAd, String str, String str2, Function1<? super JSONObject, Unit> function1) {
        C929280aBH c929280aBH;
        Object objCreateFailure;
        InterfaceC929310aBK interfaceC929310aBKLIZIZ;
        if (ComponentTraceConfig.LIZ().LIZJ()) {
            if (awemeRawAd != null && (interfaceC929310aBKLIZIZ = LIZIZ()) != null) {
                String creativeIdStr = awemeRawAd.getCreativeIdStr();
                if (creativeIdStr == null) {
                    creativeIdStr = "";
                }
                interfaceC929310aBKLIZIZ.LIZJ(creativeIdStr, str, str2, function1);
                return;
            }
            return;
        }
        HashMap<String, C929280aBH> map = LIZJ.get(awemeRawAd);
        if (map != null && (c929280aBH = map.get(str)) != null) {
            if (str2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c929280aBH.LIZJ());
                sb.append(str2);
                sb.append(',');
                c929280aBH.LJFF(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c929280aBH.LIZLLL());
                sb2.append(System.currentTimeMillis() - c929280aBH.LIZIZ());
                sb2.append(',');
                c929280aBH.LJI(StringBuilderCache.release(sb2));
            }
            if (function1 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(c929280aBH.LIZ());
                    function1.invoke(jSONObject);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    c929280aBH.LJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.tra2.com71", "recpro45", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            TransmitHandler transmitHandler = LIZLLL;
            C03WJ c03wj = LJ;
            QmiHandler.removeCallbacks2(transmitHandler, c03wj);
            transmitHandler.postDelayed(c03wj, 2000L);
        }
    }
}
