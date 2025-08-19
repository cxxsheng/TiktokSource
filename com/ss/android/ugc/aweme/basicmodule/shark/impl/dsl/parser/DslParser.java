package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser;

import X.AbstractC992620bpR;
import X.AbstractC993540bqv;
import X.C021S;
import X.C983060ba1;
import X.C992610bpQ;
import X.C992720bpb;
import X.C993410bqi;
import X.C993420bqj;
import X.C993500bqr;
import X.InterfaceC993450bqm;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.exception.BaseDslException;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.exception.DslTemplateEventException;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class DslParser {
    public static final DslParser LIZ = new DslParser();
    public static final Map<String, List<AbstractC992620bpR>> LIZIZ = new LinkedHashMap();
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS305S0000000_9.get$arr$(135));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(228));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS305S0000000_9.get$arr$(136));
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS299S0000000_3.get$arr$(418));
        LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(227));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(226));
    }

    public static float LIZJ(float f) {
        Integer numValueOf;
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            try {
                String screenResolution = UIUtils.getScreenResolution(AppContextManager.INSTANCE.getApplicationContext());
                if (screenResolution != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt((String) StringsKt__StringsKt.split$default((CharSequence) screenResolution, new String[]{"*"}, false, 0, 6, (Object) null).get(0)));
                } else {
                    numValueOf = null;
                }
                int i = ApplicationHolder.getResources().getDisplayMetrics().widthPixels;
                if (numValueOf != null && numValueOf.intValue() > 0 && i > 0 && numValueOf.intValue() != i) {
                    float f2 = i;
                    float f3 = 1.0f;
                    float fIntValue = (f2 * 1.0f) / numValueOf.intValue();
                    if (fIntValue > 0.0f) {
                        f3 = fIntValue;
                    }
                    f *= f3;
                    return f;
                }
                return f;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.par.dsl2", "pahewfol1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return f;
    }

    public static float LIZLLL(AbsElement absElement, String str) {
        try {
            if (StringsKt__StringsJVMKt.endsWith$default(str, "%", false, 2, null)) {
                Intrinsics.checkNotNullExpressionValue(str.substring(0, str.length() - 1), "substring(...)");
                double d = Integer.parseInt(r1) / 100.0d;
                return RangesKt___RangesKt.coerceAtLeast(C993410bqi.LIZIZ(absElement, d), C993410bqi.LIZ(absElement, d));
            }
            if (str.length() != 0) {
                return C983060ba1.LIZ(Float.valueOf(Float.parseFloat(str)));
            }
            return 0.0f;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.par.dsl2", "parad1tpx", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse radius error: ");
            sb.append(str);
            SharkMobHelper.LIZJ("parse_failed", "", StringBuilderCache.release(sb), null);
            return 0.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(AbsElement absElement, JSONObject jSONObject) {
        BaseDslException baseDslException;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(booleanRef, 16);
        absElement.LJIJJLI(new ALambdaS496S0200000_23(absElement, (AbsElement<?>) jSONObject, (JSONObject) 30));
        DslParser dslParser = LIZ;
        try {
            for (Map.Entry entry : MapsKt__MapsKt.mapOf(TuplesKt.to("layout", DslParser$parseAllAttributes$parserMap$1.INSTANCE), TuplesKt.to("style", new DslParser$parseAllAttributes$parserMap$2(dslParser)), TuplesKt.to("event", new DslParser$parseAllAttributes$parserMap$3(dslParser))).entrySet()) {
                String str = (String) entry.getKey();
                Function2 function2 = (Function2) entry.getValue();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                if (jSONObjectOptJSONObject != null) {
                    function2.invoke(absElement, jSONObjectOptJSONObject);
                }
            }
        } catch (BaseDslException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.par.dsl2", "paalatt8", "com/ss/android/ugc/aweme/basicmodule/shark/impl/dsl/exception/BaseDslException", ProfileManager.VERSION);
            String eventName = null;
            if (e instanceof DslTemplateEventException) {
                baseDslException = e;
            } else {
                baseDslException = null;
            }
            DslTemplateEventException dslTemplateEventException = (DslTemplateEventException) baseDslException;
            if (dslTemplateEventException != null) {
                eventName = dslTemplateEventException.getEventName();
            }
            aLambdaS941S0100000_4.invoke(e, eventName);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("unique");
        if (jSONObjectOptJSONObject2 != null) {
            Pair pair = (Pair) new ALambdaS854S0100000_23(jSONObjectOptJSONObject2, 187).invoke();
            absElement.LJIIJJI.put(pair.getFirst(), pair.getSecond());
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("globalTrackParams");
        if (jSONObjectOptJSONObject3 != null) {
            LIZ.getClass();
            Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObjectOptJSONObject3.optString(next);
                GsonUtil gsonUtil = GsonUtil.LIZ;
                Intrinsics.checkNotNull(strOptString);
                Class<?> cls = new HashMap().getClass();
                gsonUtil.getClass();
                absElement.LJI.put(next, GsonUtil.LIZ(strOptString, cls));
            }
        }
        return booleanRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AbsElement LJ(JSONObject jsonObject, final AbstractC992620bpR config, final InterfaceC993450bqm interfaceC993450bqm) {
        Map<String, ? extends AbsElement<?>> mapLIZ;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!jsonObject.has("root-id")) {
            SharkMobHelper.LIZJ("parse_failed", "root-id not found!", "", null);
            return null;
        }
        if (!jsonObject.has("template") && !jsonObject.has("data")) {
            SharkMobHelper.LIZJ("parse_failed", "required template/data are both null", "", null);
            return null;
        }
        Map<String, List<AbstractC992620bpR>> map = LIZIZ;
        List<AbstractC992620bpR> arrayList = (List) ((LinkedHashMap) map).get(config.LIZ);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (!arrayList.contains(config)) {
            arrayList.add(config);
        }
        map.put(config.LIZ, arrayList);
        JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("template");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        C021S.LJ(jsonObject.optJSONObject("data"), jSONObjectOptJSONObject);
        SharkMobHelper.LJ("parsed_dsl", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sdk_version", "0.0.3")));
        C993420bqj.LIZLLL(14, null, "perf_parse_dsl");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final String string = JSONObjectProtectorUtils.getString(jsonObject, "root-id");
        if (string == null) {
            string = "";
        }
        Function2<Map<String, ? extends AbsElement<?>>, Boolean, Unit> function2 = new Function2<Map<String, ? extends AbsElement<?>>, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser.DslParser$parseTemplateAndData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends AbsElement<?>> map2, Boolean bool) {
                T t2;
                Map<String, ? extends AbsElement<?>> map3 = map2;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(map3, "map");
                Ref.ObjectRef<AbsElement<?>> objectRef2 = objectRef;
                AbsElement<?> absElement = null;
                if (zBooleanValue) {
                    Collection<? extends AbsElement<?>> collectionValues = map3.values();
                    InterfaceC993450bqm interfaceC993450bqm2 = interfaceC993450bqm;
                    Iterator<T> it = collectionValues.iterator();
                    while (it.hasNext()) {
                        AbsElement absElement2 = (AbsElement) it.next();
                        if (interfaceC993450bqm2 != null && !((ArrayList) absElement2.LJIIIIZZ).contains(interfaceC993450bqm2)) {
                            ((ArrayList) absElement2.LJIIIIZZ).add(interfaceC993450bqm2);
                        }
                        absElement2.LJIJ();
                    }
                    t2 = map3.get(string);
                } else {
                    SharkMobHelper.LIZJ("parse_failed", "parse template failed", "", null);
                    t2 = 0;
                }
                objectRef2.element = t2;
                C992610bpQ c992610bpQ = config.LJII;
                AbsElement<?> absElement3 = objectRef.element;
                if (!Intrinsics.areEqual(c992610bpQ.LJFF, absElement3)) {
                    AbsElement<?> absElement4 = c992610bpQ.LJFF;
                    if (absElement4 != null) {
                        absElement4.LJIJI();
                    }
                    c992610bpQ.LJFF = absElement3;
                }
                c992610bpQ.LJI = map3;
                AbsElement<?> absElement5 = objectRef.element;
                if (absElement5 instanceof AbstractC993540bqv) {
                    absElement = absElement5;
                }
                AbstractC993540bqv abstractC993540bqv = (AbstractC993540bqv) absElement;
                if (abstractC993540bqv != null) {
                    AbstractC992620bpR abstractC992620bpR = config;
                    if (abstractC993540bqv.LJIIZILJ()) {
                        C992720bpb c992720bpb = abstractC992620bpR.LJI;
                        String id = abstractC993540bqv.LJFF();
                        c992720bpb.getClass();
                        Intrinsics.checkNotNullParameter(id, "id");
                        c992720bpb.LIZ.put(id, abstractC993540bqv);
                    }
                    List<AbsElement<? extends View>> list = abstractC993540bqv.LJIIZILJ;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (((AbsElement) next).LJIIZILJ()) {
                            arrayList2.add(next);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        abstractC993540bqv.LJIIL = true;
                        C992720bpb c992720bpb2 = abstractC992620bpR.LJI;
                        String id2 = abstractC993540bqv.LJFF();
                        c992720bpb2.getClass();
                        Intrinsics.checkNotNullParameter(id2, "id");
                        c992720bpb2.LIZ.put(id2, abstractC993540bqv);
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        AbsElement<?> absElement6 = (AbsElement) it3.next();
                        C992720bpb c992720bpb3 = abstractC992620bpR.LJI;
                        String id3 = absElement6.LJFF();
                        c992720bpb3.getClass();
                        Intrinsics.checkNotNullParameter(id3, "id");
                        c992720bpb3.LIZ.put(id3, absElement6);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        C993420bqj.LIZIZ(null, "perf_create_element_tree");
        C992720bpb c992720bpb = config.LJI;
        c992720bpb.getClass();
        AbsElement<?> absElement = c992720bpb.LIZ.get(string);
        if (absElement != null && absElement.LJIIZILJ()) {
            mapLIZ = new LinkedHashMap<>();
            C992720bpb c992720bpb2 = config.LJI;
            c992720bpb2.getClass();
            LJFF(jSONObjectOptJSONObject, c992720bpb2.LIZ.get(string), mapLIZ, config);
        } else {
            mapLIZ = LIZ(jSONObjectOptJSONObject, string, config, null);
        }
        C993420bqj.LIZLLL(14, null, "perf_create_element_tree");
        function2.invoke(mapLIZ, Boolean.TRUE);
        return (AbsElement) objectRef.element;
    }

    public static Map LIZ(JSONObject jSONObject, String str, AbstractC992620bpR abstractC992620bpR, AbstractC993540bqv abstractC993540bqv) {
        Map linkedHashMap;
        AbsElement<? extends View> absElement;
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (abstractC993540bqv != null) {
            linkedHashMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(str, abstractC993540bqv));
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(str);
        while (!listMutableListOf.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (final String id : listMutableListOf) {
                if (!jSONObject.has(id)) {
                    SharkMobHelper.LIZJ("parse_failed", "required_arguments_undefine", "", null);
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(id);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    final String type = jSONObjectOptJSONObject.optString("type");
                    LIZ.getClass();
                    Function0 function0 = (Function0) ((Map) LJII.getValue()).get(type);
                    if (function0 != null && (absElement = (AbsElement) function0.invoke()) != null) {
                        final String strOptString2 = jSONObjectOptJSONObject.optString("version");
                        absElement.LJIIIZ = abstractC992620bpR;
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("layout");
                        if (jSONObjectOptJSONObject2 != null) {
                            strOptString = jSONObjectOptJSONObject2.optString("position");
                        } else {
                            strOptString = null;
                        }
                        boolean zAreEqual = Intrinsics.areEqual(strOptString, "absolute");
                        AbstractC993540bqv abstractC993540bqv2 = (AbstractC993540bqv) linkedHashMap.get(id);
                        if (abstractC993540bqv2 != null) {
                            abstractC993540bqv2.LJJIIZ(absElement, zAreEqual);
                        }
                        absElement.LJIJJLI(new Function1<Map<String, Object>, Unit>() { // from class: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser.DslParser$createChildTemplate$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map) {
                                Map<String, Object> setAttributes = map;
                                Intrinsics.checkNotNullParameter(setAttributes, "$this$setAttributes");
                                setAttributes.putAll(MapsKt__MapsKt.mapOf(TuplesKt.to("id", id), TuplesKt.to("type", type), TuplesKt.to("version", strOptString2), TuplesKt.to("repeat", Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("repeat")))));
                                return Unit.INSTANCE;
                            }
                        });
                        if (!LIZIZ(absElement, jSONObjectOptJSONObject)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("attributes parse failed, id is ");
                            sb.append(id);
                            SharkMobHelper.LIZJ("parse_failed", "", StringBuilderCache.release(sb), null);
                            return linkedHashMap2;
                        }
                        linkedHashMap2.put(id, absElement);
                        if ((absElement instanceof AbstractC993540bqv) && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("children")) != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                Object objOpt = jSONArrayOptJSONArray.opt(i);
                                if ((objOpt instanceof String) && objOpt != null) {
                                    linkedHashMap.put(objOpt, absElement);
                                    arrayList.add(objOpt);
                                }
                            }
                        }
                        if (C993500bqr.LIZ(absElement)) {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            Intrinsics.checkNotNull(type);
                            C993420bqj.LIZJ(jElapsedRealtime2, "perf_create_card_element", id, type, false);
                            String name = absElement.getClass().getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            Lazy lazy = SharkMobHelper.LIZ;
                            Intrinsics.checkNotNullParameter(id, "id");
                            Intrinsics.checkNotNullParameter(type, "type");
                            SharkMobHelper.LJ("create_element", MapsKt__MapsKt.mapOf(TuplesKt.to("sdk_version", "0.0.3"), TuplesKt.to("id", id), TuplesKt.to("type", type), TuplesKt.to("element", name)));
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(type);
                        sb2.append(" element is null, id is ");
                        sb2.append(id);
                        SharkMobHelper.LIZJ("parse_failed", "", StringBuilderCache.release(sb2), null);
                    }
                }
            }
            listMutableListOf = arrayList;
        }
        return linkedHashMap2;
    }

    public static void LJFF(JSONObject jSONObject, AbsElement absElement, Map map, AbstractC992620bpR abstractC992620bpR) {
        String strOptString;
        if (absElement != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reuse element ");
            sb.append(absElement);
            StringBuilderCache.release(sb);
            final String strLJFF = absElement.LJFF();
            final String strLJIILL = absElement.LJIILL();
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strLJFF);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            map.put(strLJFF, absElement);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("layout");
            if (jSONObjectOptJSONObject2 != null) {
                strOptString = jSONObjectOptJSONObject2.optString("position");
            } else {
                strOptString = null;
            }
            Object obj = "";
            if (strOptString == null) {
                strOptString = "";
            }
            boolean zAreEqual = Intrinsics.areEqual(strOptString, "absolute");
            Object objLJ = absElement.LJ("position");
            if (objLJ != null) {
                obj = objLJ;
            }
            if (true ^ Intrinsics.areEqual(strOptString, obj)) {
                AbsElement<?> absElement2 = absElement.LIZJ;
                if (!(absElement2 instanceof AbstractC993540bqv)) {
                    absElement2 = null;
                }
                AbstractC993540bqv abstractC993540bqv = (AbstractC993540bqv) absElement2;
                if (abstractC993540bqv != null) {
                    if (!zAreEqual) {
                        ((ArrayList) abstractC993540bqv.LJIJ).remove(absElement);
                    } else {
                        ((ArrayList) abstractC993540bqv.LJIIZILJ).remove(absElement);
                    }
                    absElement.LIZJ = null;
                    abstractC993540bqv.LJJIIZ(absElement, zAreEqual);
                }
            }
            absElement.LJIJJLI((DslParser$updateTemplateInternal$2) new Function1<Map<String, Object>, Unit>() { // from class: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser.DslParser$updateTemplateInternal$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map2) {
                    Map<String, Object> setAttributes = map2;
                    Intrinsics.checkNotNullParameter(setAttributes, "$this$setAttributes");
                    setAttributes.clear();
                    return Unit.INSTANCE;
                }
            });
            absElement.LIZIZ();
            ((ArrayList) absElement.LJIIIIZZ).clear();
            final String strOptString2 = jSONObjectOptJSONObject.optString("version");
            absElement.LJIJJLI(new Function1<Map<String, Object>, Unit>() { // from class: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser.DslParser$updateTemplateInternal$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map2) {
                    Map<String, Object> setAttributes = map2;
                    Intrinsics.checkNotNullParameter(setAttributes, "$this$setAttributes");
                    setAttributes.putAll(MapsKt__MapsKt.mapOf(TuplesKt.to("id", strLJFF), TuplesKt.to("type", strLJIILL), TuplesKt.to("version", strOptString2), TuplesKt.to("repeat", Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("repeat")))));
                    return Unit.INSTANCE;
                }
            });
            if (!LIZIZ(absElement, jSONObjectOptJSONObject)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("attributes parse failed, id is ");
                sb2.append(absElement.LJFF());
                SharkMobHelper.LIZJ("parse_failed", "", StringBuilderCache.release(sb2), null);
            }
            if (absElement instanceof AbstractC993540bqv) {
                ArrayList arrayList = new ArrayList();
                AbstractC993540bqv abstractC993540bqv2 = (AbstractC993540bqv) absElement;
                arrayList.addAll(abstractC993540bqv2.LJIIZILJ);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("children");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        Object objOpt = jSONArrayOptJSONArray.opt(i);
                        if (!(objOpt instanceof String)) {
                            objOpt = null;
                        }
                        String str = (String) objOpt;
                        if (str != null) {
                            Iterator it = ((ArrayList) abstractC993540bqv2.LJIIZILJ).iterator();
                            int i2 = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (Intrinsics.areEqual(((AbsElement) it.next()).LJFF(), str)) {
                                    if (i2 >= 0) {
                                        AbsElement<? extends View> absElement3 = (AbsElement) ((ArrayList) abstractC993540bqv2.LJIIZILJ).remove(i2);
                                        if (absElement3.LJIIZILJ()) {
                                            arrayList.remove(absElement3);
                                            abstractC993540bqv2.LJJIIZ(absElement3, false);
                                            LIZ.getClass();
                                            LJFF(jSONObject, absElement3, map, abstractC992620bpR);
                                        } else {
                                            LIZ.getClass();
                                            map.putAll(LIZ(jSONObject, str, abstractC992620bpR, abstractC993540bqv2));
                                        }
                                    }
                                } else {
                                    i2++;
                                }
                            }
                            LIZ.getClass();
                            map.putAll(LIZ(jSONObject, str, abstractC992620bpR, abstractC993540bqv2));
                        }
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    AbsElement absElement4 = (AbsElement) it2.next();
                    absElement4.LJIJI();
                    ((ArrayList) abstractC993540bqv2.LJIIZILJ).remove(absElement4);
                    absElement4.LIZJ = null;
                }
            }
        }
    }
}
