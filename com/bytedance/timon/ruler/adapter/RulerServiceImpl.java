package com.bytedance.timon.ruler.adapter;

import X.C025X;
import X.C0HJB;
import X.C1243360iLr;
import X.C1243460iM1;
import X.C1243490iM4;
import X.C1243510iM6;
import X.C1243720iMR;
import X.C1244540iNl;
import X.C5727025a;
import X.C5780027b;
import X.C716602kD;
import X.C718002kR;
import X.C721202kx;
import X.C722002l5;
import X.C722602lB;
import X.C722702lC;
import X.C723802lN;
import X.C833450Wg0;
import X.C833570WgC;
import X.InterfaceC719002kb;
import X.InterfaceC721802l3;
import X.InterfaceC721902l4;
import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.express.util.ThreadTimeUtil;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.StrategyCenter;
import com.bytedance.ruler.strategy.utils.EventCenter;
import com.bytedance.ruler.utils.AsyncExecutorKt;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timon.ruler.adapter.impl.RulerAppLogImpl;
import com.bytedance.timon.ruler.adapter.provider.LocalStrategyProvider;
import com.bytedance.timon.ruler.adapter.provider.SettingsAndLocalStrategyProvider;
import com.bytedance.timon.ruler.adapter.provider.SettingsStrategyProvider;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class RulerServiceImpl implements ITMLifecycleService {
    public static volatile RulerServiceImpl LIZLLL;
    public final String LIZ = "RuleEngineServiceImpl";
    public final String LIZIZ = "local_test";
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[]", "{}", GeckoXAdapter.INVALID_BUCKET_ID, "null"});

    public static RulerServiceImpl LIZIZ() {
        if (LIZLLL == null) {
            synchronized (RulerServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new RulerServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "rule_engine_config";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
        LIZLLL();
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.HIGH;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        if (TMEnv.LIZLLL) {
            if (TMEnv.LJIIZILJ && C1243360iLr.LIZ("init.rule_engine_config.enable", true)) {
                return true;
            }
            return false;
        }
        if (TMEnv.LJIIZILJ && C833450Wg0.LIZ(this)) {
            return true;
        }
        return false;
    }

    public static void LIZLLL() {
        JsonElement jsonElement;
        String asString;
        JsonElement jsonElement2;
        try {
            final JsonObject jsonObjectLIZ = C1243460iM1.LIZ("rule_engine_strategy_sets_v2");
            String asString2 = null;
            if (jsonObjectLIZ == null || (jsonElement = jsonObjectLIZ.get("signature")) == null) {
                asString = null;
            } else {
                asString = jsonElement.getAsString();
            }
            boolean z = C5780027b.LIZ;
            JsonObject jsonObjectStrategies = SettingsAndLocalStrategyProvider.LIZLLL.strategies();
            if (jsonObjectStrategies != null && (jsonElement2 = jsonObjectStrategies.get("signature")) != null) {
                asString2 = jsonElement2.getAsString();
            }
            if (TextUtils.isEmpty(asString) || TextUtils.equals(asString, asString2)) {
                return;
            }
            if (Intrinsics.areEqual(AsyncExecutorKt.LIZIZ.get(), Boolean.TRUE)) {
                AsyncExecutorKt.LIZ(new Function0<Unit>() { // from class: com.bytedance.timon.ruler.adapter.RulerServiceImpl$$special$$inlined$runInBackground$3
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        JsonObject jsonObject = jsonObjectLIZ;
                        if (jsonObject != null) {
                            C718002kR.LIZ(jsonObject);
                            C718002kR.LIZJ(jsonObject, new UtilsKt$parseInstructionList$1());
                            boolean z2 = C5780027b.LIZ;
                            SettingsAndLocalStrategyProvider settingsAndLocalStrategyProvider = SettingsAndLocalStrategyProvider.LIZLLL;
                            SettingsAndLocalStrategyProvider.LIZJ = jsonObject;
                            settingsAndLocalStrategyProvider.LIZLLL(jsonObject);
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TransmitHandler transmitHandler = C0HJB.LIZ;
                C0HJB.LIZ(0L, new Function0<Unit>() { // from class: com.bytedance.timon.ruler.adapter.RulerServiceImpl$$special$$inlined$runInBackground$4
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        JsonObject jsonObject = jsonObjectLIZ;
                        if (jsonObject != null) {
                            C718002kR.LIZ(jsonObject);
                            C718002kR.LIZJ(jsonObject, new UtilsKt$parseInstructionList$1());
                            boolean z2 = C5780027b.LIZ;
                            SettingsAndLocalStrategyProvider settingsAndLocalStrategyProvider = SettingsAndLocalStrategyProvider.LIZLLL;
                            SettingsAndLocalStrategyProvider.LIZJ = jsonObject;
                            settingsAndLocalStrategyProvider.LIZLLL(jsonObject);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.RulerServiceImpl", "writeSettingsToLocal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
        try {
            if (Intrinsics.areEqual(AsyncExecutorKt.LIZIZ.get(), Boolean.TRUE)) {
                AsyncExecutorKt.LIZ(new Function0<Unit>() { // from class: com.bytedance.timon.ruler.adapter.RulerServiceImpl$onConfigUpdate$$inlined$runCatching$lambda$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        int asInt;
                        boolean asBoolean;
                        boolean asBoolean2;
                        String asString;
                        boolean asBoolean3;
                        boolean asBoolean4;
                        JsonElement jsonElement;
                        JsonElement jsonElement2;
                        JsonElement jsonElement3;
                        JsonObject asJsonObject;
                        JsonElement jsonElement4;
                        JsonElement jsonElement5;
                        JsonElement jsonElement6;
                        JsonElement jsonElement7;
                        JsonElement jsonElement8;
                        JsonElement jsonElement9;
                        JsonElement jsonElement10;
                        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("rule_engine_config");
                        if (jsonObjectLIZ != null && (jsonElement10 = jsonObjectLIZ.get("expression_cache_size")) != null) {
                            asInt = jsonElement10.getAsInt();
                        } else {
                            asInt = 100;
                        }
                        C721202kx.LJIILJJIL(asInt);
                        boolean asBoolean5 = false;
                        if (jsonObjectLIZ != null && (jsonElement9 = jsonObjectLIZ.get("enable_app_log")) != null) {
                            asBoolean = jsonElement9.getAsBoolean();
                        } else {
                            asBoolean = false;
                        }
                        C721202kx.LJIIIIZZ.LIZIZ = asBoolean;
                        if (jsonObjectLIZ != null && (jsonElement8 = jsonObjectLIZ.get("log_level")) != null) {
                            jsonElement8.getAsInt();
                        }
                        C721202kx.LJIIJJI.getClass();
                        boolean asBoolean6 = true;
                        if (jsonObjectLIZ != null && (jsonElement7 = jsonObjectLIZ.get("const_pool_optimize")) != null) {
                            asBoolean2 = jsonElement7.getAsBoolean();
                        } else {
                            asBoolean2 = true;
                        }
                        C721202kx.LJIILIIL = asBoolean2;
                        if (jsonObjectLIZ != null && (jsonElement6 = jsonObjectLIZ.get("ab_tag")) != null) {
                            asString = jsonElement6.getAsString();
                        } else {
                            asString = null;
                        }
                        C721202kx.LJIIJJI(asString);
                        if (jsonObjectLIZ != null && (jsonElement5 = jsonObjectLIZ.get("enable_jobs_collecting")) != null) {
                            asBoolean3 = jsonElement5.getAsBoolean();
                        } else {
                            asBoolean3 = true;
                        }
                        C721202kx.LJIIL = asBoolean3;
                        if (jsonObjectLIZ != null && (jsonElement4 = jsonObjectLIZ.get("enable_instruction_list")) != null) {
                            asBoolean6 = jsonElement4.getAsBoolean();
                        }
                        C721202kx.LJIILL = asBoolean6;
                        if (C721202kx.LJIILL) {
                            this.this$0.getClass();
                            RulerServiceImpl.LIZLLL();
                        }
                        if (jsonObjectLIZ != null && (jsonElement3 = jsonObjectLIZ.get("global_sample_rate")) != null && (asJsonObject = jsonElement3.getAsJsonObject()) != null) {
                            C721202kx.LJIILIIL(asJsonObject);
                        }
                        this.this$0.getClass();
                        RulerServiceImpl.LIZJ(jsonObjectLIZ);
                        if (jsonObjectLIZ != null && (jsonElement2 = jsonObjectLIZ.get("enable_trie")) != null) {
                            asBoolean4 = jsonElement2.getAsBoolean();
                        } else {
                            asBoolean4 = false;
                        }
                        C721202kx.LJIL = asBoolean4;
                        if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("enable_quick_executor")) != null) {
                            asBoolean5 = jsonElement.getAsBoolean();
                        }
                        C721202kx.LJIIZILJ = asBoolean5;
                        StrategyCenter.LIZLLL();
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TransmitHandler transmitHandler = C0HJB.LIZ;
                C0HJB.LIZ(0L, new Function0<Unit>() { // from class: com.bytedance.timon.ruler.adapter.RulerServiceImpl$onConfigUpdate$$inlined$runCatching$lambda$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        int asInt;
                        boolean asBoolean;
                        boolean asBoolean2;
                        String asString;
                        boolean asBoolean3;
                        boolean asBoolean4;
                        JsonElement jsonElement;
                        JsonElement jsonElement2;
                        JsonElement jsonElement3;
                        JsonObject asJsonObject;
                        JsonElement jsonElement4;
                        JsonElement jsonElement5;
                        JsonElement jsonElement6;
                        JsonElement jsonElement7;
                        JsonElement jsonElement8;
                        JsonElement jsonElement9;
                        JsonElement jsonElement10;
                        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("rule_engine_config");
                        if (jsonObjectLIZ != null && (jsonElement10 = jsonObjectLIZ.get("expression_cache_size")) != null) {
                            asInt = jsonElement10.getAsInt();
                        } else {
                            asInt = 100;
                        }
                        C721202kx.LJIILJJIL(asInt);
                        boolean asBoolean5 = false;
                        if (jsonObjectLIZ != null && (jsonElement9 = jsonObjectLIZ.get("enable_app_log")) != null) {
                            asBoolean = jsonElement9.getAsBoolean();
                        } else {
                            asBoolean = false;
                        }
                        C721202kx.LJIIIIZZ.LIZIZ = asBoolean;
                        if (jsonObjectLIZ != null && (jsonElement8 = jsonObjectLIZ.get("log_level")) != null) {
                            jsonElement8.getAsInt();
                        }
                        C721202kx.LJIIJJI.getClass();
                        boolean asBoolean6 = true;
                        if (jsonObjectLIZ != null && (jsonElement7 = jsonObjectLIZ.get("const_pool_optimize")) != null) {
                            asBoolean2 = jsonElement7.getAsBoolean();
                        } else {
                            asBoolean2 = true;
                        }
                        C721202kx.LJIILIIL = asBoolean2;
                        if (jsonObjectLIZ != null && (jsonElement6 = jsonObjectLIZ.get("ab_tag")) != null) {
                            asString = jsonElement6.getAsString();
                        } else {
                            asString = null;
                        }
                        C721202kx.LJIIJJI(asString);
                        if (jsonObjectLIZ != null && (jsonElement5 = jsonObjectLIZ.get("enable_jobs_collecting")) != null) {
                            asBoolean3 = jsonElement5.getAsBoolean();
                        } else {
                            asBoolean3 = true;
                        }
                        C721202kx.LJIIL = asBoolean3;
                        if (jsonObjectLIZ != null && (jsonElement4 = jsonObjectLIZ.get("enable_instruction_list")) != null) {
                            asBoolean6 = jsonElement4.getAsBoolean();
                        }
                        C721202kx.LJIILL = asBoolean6;
                        if (C721202kx.LJIILL) {
                            this.this$0.getClass();
                            RulerServiceImpl.LIZLLL();
                        }
                        if (jsonObjectLIZ != null && (jsonElement3 = jsonObjectLIZ.get("global_sample_rate")) != null && (asJsonObject = jsonElement3.getAsJsonObject()) != null) {
                            C721202kx.LJIILIIL(asJsonObject);
                        }
                        this.this$0.getClass();
                        RulerServiceImpl.LIZJ(jsonObjectLIZ);
                        if (jsonObjectLIZ != null && (jsonElement2 = jsonObjectLIZ.get("enable_trie")) != null) {
                            asBoolean4 = jsonElement2.getAsBoolean();
                        } else {
                            asBoolean4 = false;
                        }
                        C721202kx.LJIL = asBoolean4;
                        if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("enable_quick_executor")) != null) {
                            asBoolean5 = jsonElement.getAsBoolean();
                        }
                        C721202kx.LJIIZILJ = asBoolean5;
                        StrategyCenter.LIZLLL();
                        return Unit.INSTANCE;
                    }
                });
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.RulerServiceImpl", "onConfigUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZJ(JsonObject jsonObject) {
        JsonElement jsonElement;
        JsonObject asJsonObject;
        boolean asBoolean;
        boolean asBoolean2;
        List list;
        JsonObject asJsonObject2;
        JsonArray asJsonArray;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        if (jsonObject != null && (jsonElement = jsonObject.get("space_config")) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            Set<String> setKeySet = asJsonObject.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "keySet()");
            for (String key : setKeySet) {
                JsonElement jsonElement5 = asJsonObject.get(key);
                Intrinsics.checkExpressionValueIsNotNull(jsonElement5, "get(key)");
                JsonObject asJsonObject3 = jsonElement5.getAsJsonObject();
                boolean asBoolean3 = false;
                if (asJsonObject3 != null && (jsonElement4 = asJsonObject3.get("fff")) != null) {
                    asBoolean = jsonElement4.getAsBoolean();
                } else {
                    asBoolean = false;
                }
                JsonElement jsonElement6 = asJsonObject.get(key);
                Intrinsics.checkExpressionValueIsNotNull(jsonElement6, "get(key)");
                JsonObject asJsonObject4 = jsonElement6.getAsJsonObject();
                if (asJsonObject4 != null && (jsonElement3 = asJsonObject4.get("select_cache")) != null) {
                    asBoolean2 = jsonElement3.getAsBoolean();
                } else {
                    asBoolean2 = true;
                }
                JsonElement jsonElement7 = asJsonObject.get(key);
                Intrinsics.checkExpressionValueIsNotNull(jsonElement7, "get(key)");
                JsonObject asJsonObject5 = jsonElement7.getAsJsonObject();
                if (asJsonObject5 != null && (jsonElement2 = asJsonObject5.get("rule_fff")) != null) {
                    asBoolean3 = jsonElement2.getAsBoolean();
                }
                JsonElement jsonElement8 = asJsonObject.get(key);
                if (jsonElement8 != null && (asJsonObject2 = jsonElement8.getAsJsonObject()) != null && (asJsonArray = asJsonObject2.getAsJsonArray("report_params")) != null) {
                    Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), asJsonArray.toString(), (Class<Object>) List.class);
                    if (objFromJson != null) {
                        list = (List) objFromJson;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    }
                } else {
                    list = null;
                }
                C722002l5 c722002l5 = new C722002l5(asBoolean, asBoolean2, asBoolean3, list);
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                C721202kx.LJIJJLI.put(key, c722002l5);
            }
        }
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, final Application application, C1243510iM6 c1243510iM6) throws JSONException {
        final String str2;
        C721202kx.LJJI = System.nanoTime();
        C721202kx.LJJII = ThreadTimeUtil.currentThreadTimeMicro();
        C833570WgC.LIZ = SystemClock.elapsedRealtime();
        C833570WgC.LIZIZ = -1L;
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZLLL(AFLambdaS318S0000000_20.get$arr$(150));
        C721202kx.LJIIJ(new C716602kD("has_agreed_privacy", AFLambdaS325S0000000_27.get$arr$(329)));
        C721202kx.LJIIJ(new C716602kD("is_basic_mode", AFLambdaS325S0000000_27.get$arr$(330)));
        C721202kx.LJIIJ(new C716602kD("app_status", AFLambdaS325S0000000_27.get$arr$(331)));
        C721202kx.LJIIJ(new C716602kD("cold_launch_duration", (ParamGetterInitializer$init$2$4) new Function0<Long>() { // from class: com.bytedance.timon.ruler.adapter.ParamGetterInitializer$init$2$4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(SystemClock.elapsedRealtime() - C833570WgC.LIZ);
            }
        }));
        C721202kx.LJIIJ(new C716602kD("hot_launch_duration", AFLambdaS318S0000000_20.get$arr$(151)));
        C721202kx.LJIIJ(new C716602kD("is_teen_mode", AFLambdaS325S0000000_27.get$arr$(332)));
        C721202kx.LJIIJ(new C716602kD("enter_background_duration", AFLambdaS325S0000000_27.get$arr$(333)));
        C721202kx.LJIIJ(new C716602kD("is_silent_mode", AFLambdaS325S0000000_27.get$arr$(334)));
        C721202kx.LJIIJ(new C716602kD("silent_mode_duration", AFLambdaS318S0000000_20.get$arr$(152)));
        TMDataCollector.INSTANCE.setExtraParamsBuilder(new Function0<Map<String, Object>>() { // from class: com.bytedance.timon.ruler.adapter.RulerServiceImpl$init$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, Object> invoke() {
                RulerServiceImpl rulerServiceImpl = this.this$0;
                rulerServiceImpl.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    for (Map.Entry<String, C025X<?>> entry : C5727025a.LIZ.entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), "clipboard_content_is_changed")) {
                            String key = entry.getKey();
                            Object value = entry.getValue().getValue();
                            if (value != null) {
                                linkedHashMap.put(key, value);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.tim.rul3.ada.RulerServiceImpl", "buildContextParams", "java/lang/Exception", ProfileManager.VERSION);
                    C1243720iMR.LIZLLL(rulerServiceImpl.LIZ, "build context params failed.", e);
                }
                return linkedHashMap;
            }
        });
        EventCenter.LIZJ("com.bytedance.ruler.RulerSDK.init", new Function0<Unit>() { // from class: com.bytedance.timon.ruler.adapter.RulerServiceImpl$init$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C721202kx.LJ(new C722602lB(new Function1<C722702lC, Unit>() { // from class: com.bytedance.timon.ruler.adapter.RulerServiceImpl$init$2.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C722702lC c722702lC) {
                        boolean asBoolean;
                        boolean asBoolean2;
                        boolean asBoolean3;
                        Long lValueOf;
                        JsonObject asJsonObject;
                        boolean asBoolean4;
                        boolean asBoolean5;
                        int asInt;
                        boolean asBoolean6;
                        int asInt2;
                        boolean asBoolean7;
                        boolean asBoolean8;
                        boolean asBoolean9;
                        boolean asBoolean10;
                        JsonElement jsonElement;
                        JsonElement jsonElement2;
                        JsonElement jsonElement3;
                        JsonElement jsonElement4;
                        JsonElement jsonElement5;
                        JsonElement jsonElement6;
                        JsonElement jsonElement7;
                        JsonElement jsonElement8;
                        JsonElement jsonElement9;
                        JsonElement jsonElement10;
                        JsonElement jsonElement11;
                        JsonElement jsonElement12;
                        JsonElement jsonElement13;
                        JsonElement jsonElement14;
                        JsonElement jsonElement15;
                        JsonElement jsonElement16;
                        JsonElement jsonElement17;
                        JsonElement jsonElement18;
                        C722702lC c722702lC2 = c722702lC;
                        try {
                            JsonObject jsonObjectLIZ = C1243460iM1.LIZ("rule_engine_config");
                            c722702lC2.LIZIZ = new InterfaceC721902l4(C1243490iM4.LIZLLL()) { // from class: X.02lG
                                public final ILogger LIZ;

                                {
                                    this.LIZ = iLogger;
                                }

                                @Override // X.InterfaceC721902l4
                                public final void d(String str3, String str4) {
                                    this.LIZ.d(str3, str4);
                                }

                                @Override // X.InterfaceC721902l4
                                public final void i(String str3, String str4) {
                                    this.LIZ.i(str3, str4);
                                }

                                @Override // X.InterfaceC721902l4
                                public final void v(String str3, String str4) {
                                    this.LIZ.v(str3, str4);
                                }

                                @Override // X.InterfaceC721902l4
                                public final void e(String str3, String str4, Throwable th) {
                                    this.LIZ.e(str3, str4, th);
                                }

                                @Override // X.InterfaceC721902l4
                                public final void w(String str3, String str4, Throwable th) {
                                    this.LIZ.w(str3, str4, th);
                                }
                            };
                            c722702lC2.LIZLLL = new RulerAppLogImpl();
                            c722702lC2.LJ = new InterfaceC721802l3() { // from class: X.02lX
                                @Override // X.InterfaceC721802l3
                                public final void LIZ(JSONObject jSONObject) throws JSONException {
                                    TMDataCollector.INSTANCE.reportMonitorDuration("bridge_intercept_by_privacy", null, jSONObject, 0, false);
                                }

                                @Override // X.InterfaceC721802l3
                                public final void monitorEvent(String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                                    TMDataCollector.INSTANCE.reportMonitorEvent(str3, jSONObject, jSONObject3, jSONObject2, 0, false);
                                }
                            };
                            c722702lC2.LIZJ = new InterfaceC719002kb() { // from class: X.0Wez
                                @Override // X.InterfaceC719002kb
                                public final synchronized InterfaceC724002lP LIZ(String str3) {
                                    return new InterfaceC724002lP(C1243490iM4.LIZJ().LIZ(1, TMEnv.LJ, str3)) { // from class: X.0Wey
                                        public final InterfaceC832770Weu LIZ;

                                        @Override // X.InterfaceC724002lP
                                        public final boolean LIZ() {
                                            return this.LIZ.LIZ();
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final void clear() {
                                            try {
                                                this.LIZ.clear();
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.im.sto3", "cle", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final Map<String, ?> getAll() {
                                            try {
                                                return this.LIZ.getAll();
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.im.sto3", "gal", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                return null;
                                            }
                                        }

                                        {
                                            this.LIZ = interfaceC832770Weu;
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final String getString(String str4) {
                                            try {
                                                return this.LIZ.getString(str4, null);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.im.sto3", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                return null;
                                            }
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final void remove(String str4) {
                                            try {
                                                this.LIZ.remove(str4);
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.im.sto3", "rem", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final byte[] getBytes(String str4) {
                                            try {
                                                if (this.LIZ.LIZ()) {
                                                    return this.LIZ.getBytes(str4, new byte[0]);
                                                }
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                                return null;
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.im.sto3", "gbyt1", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                return null;
                                            }
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final void putString(String str4, String str5) {
                                            try {
                                                this.LIZ.putString(str4, str5);
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.im.sto3", "putString", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final void putBytes(String str4, byte[] bArr) {
                                            try {
                                                if (this.LIZ.LIZ()) {
                                                    this.LIZ.putBytes(str4, bArr);
                                                }
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.im.sto3", "putBytes", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                    };
                                }
                            };
                            boolean zAreEqual = Intrinsics.areEqual(RulerServiceImpl$init$2.this.this$0.LIZIZ, TMEnv.LJI);
                            c722702lC2.LJII = zAreEqual;
                            c722702lC2.LJI = zAreEqual;
                            boolean asBoolean11 = true;
                            if (jsonObjectLIZ == null || (jsonElement18 = jsonObjectLIZ.get("enable_rule_engine")) == null) {
                                asBoolean = true;
                            } else {
                                asBoolean = jsonElement18.getAsBoolean();
                            }
                            c722702lC2.LJIIIIZZ = asBoolean;
                            if (jsonObjectLIZ == null || (jsonElement17 = jsonObjectLIZ.get("enable_app_log")) == null) {
                                asBoolean2 = true;
                            } else {
                                asBoolean2 = jsonElement17.getAsBoolean();
                            }
                            c722702lC2.LJIIIZ = asBoolean2;
                            if (jsonObjectLIZ == null || (jsonElement16 = jsonObjectLIZ.get("enable_precache_cel")) == null) {
                                asBoolean3 = true;
                            } else {
                                asBoolean3 = jsonElement16.getAsBoolean();
                            }
                            c722702lC2.LJIIJ = asBoolean3;
                            if (jsonObjectLIZ != null && (jsonElement15 = jsonObjectLIZ.get("main_thread_lock_time")) != null) {
                                jsonElement15.getAsLong();
                            }
                            String asString = null;
                            if (jsonObjectLIZ == null || (jsonElement14 = jsonObjectLIZ.get("sync_cache_delay")) == null) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(jsonElement14.getAsLong());
                            }
                            c722702lC2.LIZ = lValueOf;
                            if (jsonObjectLIZ == null || (jsonElement13 = jsonObjectLIZ.get("global_sample_rate")) == null) {
                                asJsonObject = null;
                            } else {
                                asJsonObject = jsonElement13.getAsJsonObject();
                            }
                            c722702lC2.LJIIL = asJsonObject;
                            if (jsonObjectLIZ == null || (jsonElement12 = jsonObjectLIZ.get("enable_disk_cache")) == null) {
                                asBoolean4 = true;
                            } else {
                                asBoolean4 = jsonElement12.getAsBoolean();
                            }
                            c722702lC2.LJIILIIL = asBoolean4;
                            if (jsonObjectLIZ == null || (jsonElement11 = jsonObjectLIZ.get("enable_simplify_set_select")) == null) {
                                asBoolean5 = true;
                            } else {
                                asBoolean5 = jsonElement11.getAsBoolean();
                            }
                            c722702lC2.LJIIJJI = asBoolean5;
                            if (jsonObjectLIZ == null || (jsonElement10 = jsonObjectLIZ.get("expression_cache_size")) == null) {
                                asInt = 1000;
                            } else {
                                asInt = jsonElement10.getAsInt();
                            }
                            c722702lC2.LJFF = asInt;
                            if (jsonObjectLIZ == null || (jsonElement9 = jsonObjectLIZ.get("enable_instruction_list")) == null) {
                                asBoolean6 = true;
                            } else {
                                asBoolean6 = jsonElement9.getAsBoolean();
                            }
                            c722702lC2.LJIILL = asBoolean6;
                            if (jsonObjectLIZ == null || (jsonElement8 = jsonObjectLIZ.get("log_level")) == null) {
                                asInt2 = 5;
                            } else {
                                asInt2 = jsonElement8.getAsInt();
                            }
                            c722702lC2.LJIILJJIL = asInt2;
                            c722702lC2.getClass();
                            boolean asBoolean12 = false;
                            if (jsonObjectLIZ == null || (jsonElement7 = jsonObjectLIZ.get("enable_black_list")) == null) {
                                asBoolean7 = false;
                            } else {
                                asBoolean7 = jsonElement7.getAsBoolean();
                            }
                            c722702lC2.LJIIZILJ = asBoolean7;
                            if (jsonObjectLIZ == null || (jsonElement6 = jsonObjectLIZ.get("enable_thread_opt")) == null) {
                                asBoolean8 = false;
                            } else {
                                asBoolean8 = jsonElement6.getAsBoolean();
                            }
                            c722702lC2.LJIILLIIL = asBoolean8;
                            c722702lC2.LJIJ = C1244540iNl.LJI;
                            c722702lC2.LJIJI = C1244540iNl.LJII;
                            if (jsonObjectLIZ == null || (jsonElement5 = jsonObjectLIZ.get("const_pool_optimize")) == null) {
                                asBoolean9 = true;
                            } else {
                                asBoolean9 = jsonElement5.getAsBoolean();
                            }
                            C721202kx.LJIILIIL = asBoolean9;
                            if (jsonObjectLIZ != null && (jsonElement4 = jsonObjectLIZ.get("ab_tag")) != null) {
                                asString = jsonElement4.getAsString();
                            }
                            C721202kx.LJIIJJI(asString);
                            if (jsonObjectLIZ != null && (jsonElement3 = jsonObjectLIZ.get("enable_jobs_collecting")) != null) {
                                asBoolean11 = jsonElement3.getAsBoolean();
                            }
                            C721202kx.LJIIL = asBoolean11;
                            if (jsonObjectLIZ == null || (jsonElement2 = jsonObjectLIZ.get("enable_quick_executor")) == null) {
                                asBoolean10 = false;
                            } else {
                                asBoolean10 = jsonElement2.getAsBoolean();
                            }
                            C721202kx.LJIIZILJ = asBoolean10;
                            RulerServiceImpl$init$2.this.this$0.getClass();
                            RulerServiceImpl.LIZJ(jsonObjectLIZ);
                            if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("enable_trie")) != null) {
                                asBoolean12 = jsonElement.getAsBoolean();
                            }
                            C721202kx.LJIL = asBoolean12;
                            Result.m1866constructorimpl(C721202kx.LJJIIJ);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.RulerServiceImpl$init$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        return Unit.INSTANCE;
                    }
                }));
                return Unit.INSTANCE;
            }
        });
        if (C5780027b.LIZ) {
            str2 = "ruler_config_api_control.json";
        } else {
            str2 = "ruler_config.json";
        }
        EventCenter.LIZJ("com.ss.android.ugc.aweme.ruler_adapter_impl.StrategyCenterInitializer.init", new Function0<Unit>() { // from class: com.bytedance.timon.ruler.adapter.RulerServiceImpl$init$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Application application2 = application;
                String str3 = str2;
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) new Function0<JsonObject>() { // from class: com.bytedance.timon.ruler.adapter.RulerServiceImpl$init$3.1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ JsonObject invoke() {
                        return C1243460iM1.LIZ("rule_engine_strategy_sets_v2");
                    }
                };
                boolean z = C5780027b.LIZ;
                if (C721202kx.LJIILL) {
                    SettingsAndLocalStrategyProvider settingsAndLocalStrategyProvider = SettingsAndLocalStrategyProvider.LIZLLL;
                    settingsAndLocalStrategyProvider.LIZJ(application2, str3);
                    if (C1244540iNl.LJI) {
                        C723802lN c723802lN = new C723802lN();
                        boolean z2 = false;
                        if (c723802lN.signature().length() == 0 || (!Intrinsics.areEqual(r2, settingsAndLocalStrategyProvider.signature()))) {
                            z2 = true;
                        }
                        c723802lN.LIZLLL = z2;
                        StrategyCenter.LIZJ(c723802lN);
                    }
                    StrategyCenter.LIZJ(settingsAndLocalStrategyProvider);
                    StrategyCenter.LIZLLL();
                } else {
                    StrategyCenter.LIZJ(new LocalStrategyProvider(application2, str3));
                    StrategyCenter.LIZJ(new SettingsStrategyProvider(anonymousClass1));
                    StrategyCenter.LIZLLL();
                }
                if (!TMEnv.LJIJI) {
                    this.this$0.getClass();
                    RulerServiceImpl.LIZLLL();
                }
                return Unit.INSTANCE;
            }
        });
        C721202kx.LJII();
    }
}
