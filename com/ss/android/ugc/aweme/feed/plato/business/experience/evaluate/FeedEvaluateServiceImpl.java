package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate;

import X.C02AY;
import X.C02AZ;
import X.C585902Ac;
import X.C586502Ai;
import X.C586802Al;
import X.InterfaceC585702Aa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateConfigV2;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateConfigV2Kt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentBatchEvaluator;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentBatchEvaluatorV2;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IRawContentEvaluator;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class FeedEvaluateServiceImpl {
    public static final FeedEvaluateServiceImpl LIZ = new FeedEvaluateServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedEvaluateServiceImpl$contentEvaluatorMap$2) new Function0<Map<Integer, ? extends IContentEvaluator>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl$contentEvaluatorMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Integer, ? extends IContentEvaluator> invoke() {
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_feed_plato_business_experience_evaluate_bean_IContentEvaluator = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_evaluate_bean_IContentEvaluator(true);
            if (setCom_ss_android_ugc_aweme_feed_plato_business_experience_evaluate_bean_IContentEvaluator != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_feed_plato_business_experience_evaluate_bean_IContentEvaluator, 10)), 16));
                for (Object obj : setCom_ss_android_ugc_aweme_feed_plato_business_experience_evaluate_bean_IContentEvaluator) {
                    linkedHashMap.put(Integer.valueOf(((IContentEvaluator) obj).LIZ()), obj);
                }
                return linkedHashMap;
            }
            return null;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((FeedEvaluateServiceImpl$contentBatchEvaluatorMap$2) new Function0<Map<Integer, ? extends IContentBatchEvaluator>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl$contentBatchEvaluatorMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Integer, ? extends IContentBatchEvaluator> invoke() {
            Set services = ServiceManager.get().getServices(IContentBatchEvaluator.class, true);
            if (services != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(services, 10)), 16));
                for (Object obj : services) {
                    ((IContentBatchEvaluator) obj).LIZ();
                    linkedHashMap.put(5, obj);
                }
                return linkedHashMap;
            }
            return null;
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((FeedEvaluateServiceImpl$rawContentEvaluatorMap$2) new Function0<Map<Integer, ? extends IRawContentEvaluator>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl$rawContentEvaluatorMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Integer, ? extends IRawContentEvaluator> invoke() {
            Set services = ServiceManager.get().getServices(IRawContentEvaluator.class, true);
            if (services != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(services, 10)), 16));
                for (Object obj : services) {
                    ((IRawContentEvaluator) obj).LIZ();
                    linkedHashMap.put(3, obj);
                }
                return linkedHashMap;
            }
            return null;
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((FeedEvaluateServiceImpl$contentEvaluatorMapV2$2) new Function0<Set<IContentEvaluatorV2>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl$contentEvaluatorMapV2$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<IContentEvaluatorV2> invoke() {
            ServiceManager.get();
            return MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_evaluate_bean_IContentEvaluatorV2(true);
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((FeedEvaluateServiceImpl$contentBatchEvaluatorMapV2$2) new Function0<Set<IContentBatchEvaluatorV2>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl$contentBatchEvaluatorMapV2$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<IContentBatchEvaluatorV2> invoke() {
            ServiceManager.get();
            return MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_evaluate_bean_IContentBatchEvaluatorV2(true);
        }
    });
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy((FeedEvaluateServiceImpl$sceneFormulas$2) new Function0<ConcurrentHashMap<String, C586502Ai>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl$sceneFormulas$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ConcurrentHashMap<String, C586502Ai> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy((FeedEvaluateServiceImpl$formulaCalculator$2) new Function0<C586802Al>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl$formulaCalculator$2
        /* JADX WARN: Type inference failed for: r0v0, types: [X.02Al] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C586802Al invoke() {
            return new InterfaceC585702Aa() { // from class: X.02Al
                @Override // X.InterfaceC585702Aa
                public final double LIZIZ(C586502Ai parseResult, Map<String, Double> parameters) throws NumberFormatException {
                    Intrinsics.checkNotNullParameter(parseResult, "parseResult");
                    Intrinsics.checkNotNullParameter(parameters, "parameters");
                    Stack stack = new Stack();
                    Stack stack2 = new Stack();
                    List<String> list = parseResult.LIZ;
                    String str = parseResult.LIZJ;
                    String str2 = parseResult.LIZLLL;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        String str3 = list.get(i);
                        if (StringsKt__StringsJVMKt.startsWith$default(str3, str, false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str3, str2, false, 2, null)) {
                            String strSubstring = str3.substring(str.length(), str3.length() - str2.length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            Object obj = ((LinkedHashMap) parameters).get(strSubstring);
                            if (obj != null) {
                                stack.push(obj);
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("未找到参数 ");
                                sb.append(strSubstring);
                                sb.append(" 的值");
                                throw new IllegalArgumentException(StringBuilderCache.release(sb));
                            }
                        } else {
                            try {
                                Double.parseDouble(str3);
                                stack.push(Double.valueOf(Double.parseDouble(str3)));
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.eva.formula.FormulaCalculatorImpl", "isnum3", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                if (Intrinsics.areEqual(str3, "(")) {
                                    stack2.push(str3);
                                } else if (!Intrinsics.areEqual(str3, ")")) {
                                    if (C1GVM.LIZ(str3.charAt(0)) != null) {
                                        while (!stack2.isEmpty()) {
                                            char cCharAt = str3.charAt(0);
                                            char cCharAt2 = ((String) stack2.peek()).charAt(0);
                                            InterfaceC586902Am interfaceC586902AmLIZ = C1GVM.LIZ(cCharAt);
                                            InterfaceC586902Am interfaceC586902AmLIZ2 = C1GVM.LIZ(cCharAt2);
                                            if (interfaceC586902AmLIZ == null || interfaceC586902AmLIZ2 == null || interfaceC586902AmLIZ.LIZ() > interfaceC586902AmLIZ2.LIZ()) {
                                                break;
                                            }
                                            Object objPop = stack2.pop();
                                            Intrinsics.checkNotNullExpressionValue(objPop, "pop(...)");
                                            Object objPop2 = stack.pop();
                                            Intrinsics.checkNotNullExpressionValue(objPop2, "pop(...)");
                                            double dDoubleValue = ((Number) objPop2).doubleValue();
                                            Object objPop3 = stack.pop();
                                            Intrinsics.checkNotNullExpressionValue(objPop3, "pop(...)");
                                            stack.push(Double.valueOf(LIZJ(dDoubleValue, ((Number) objPop3).doubleValue(), (String) objPop)));
                                        }
                                        stack2.push(str3);
                                    }
                                } else {
                                    while (!Intrinsics.areEqual(stack2.peek(), "(")) {
                                        Object objPop4 = stack2.pop();
                                        Intrinsics.checkNotNullExpressionValue(objPop4, "pop(...)");
                                        Object objPop5 = stack.pop();
                                        Intrinsics.checkNotNullExpressionValue(objPop5, "pop(...)");
                                        double dDoubleValue2 = ((Number) objPop5).doubleValue();
                                        Object objPop6 = stack.pop();
                                        Intrinsics.checkNotNullExpressionValue(objPop6, "pop(...)");
                                        stack.push(Double.valueOf(LIZJ(dDoubleValue2, ((Number) objPop6).doubleValue(), (String) objPop4)));
                                    }
                                    stack2.pop();
                                }
                            }
                        }
                    }
                    while (!stack2.isEmpty()) {
                        Object objPop7 = stack2.pop();
                        Intrinsics.checkNotNullExpressionValue(objPop7, "pop(...)");
                        Object objPop8 = stack.pop();
                        Intrinsics.checkNotNullExpressionValue(objPop8, "pop(...)");
                        double dDoubleValue3 = ((Number) objPop8).doubleValue();
                        Object objPop9 = stack.pop();
                        Intrinsics.checkNotNullExpressionValue(objPop9, "pop(...)");
                        stack.push(Double.valueOf(LIZJ(dDoubleValue3, ((Number) objPop9).doubleValue(), (String) objPop7)));
                    }
                    Object objPop10 = stack.pop();
                    Intrinsics.checkNotNullExpressionValue(objPop10, "pop(...)");
                    return ((Number) objPop10).doubleValue();
                }

                public static double LIZJ(double d, double d2, String str) {
                    char cCharAt = str.charAt(0);
                    InterfaceC586902Am interfaceC586902AmLIZ = C1GVM.LIZ(cCharAt);
                    if (interfaceC586902AmLIZ != null) {
                        return interfaceC586902AmLIZ.LIZIZ(d2, d);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("未知运算符: ");
                    sb.append(cCharAt);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC585702Aa
                public final C586502Ai LIZ(String expression, String paramPrefix, String paramSuffix) {
                    Intrinsics.checkNotNullParameter(expression, "expression");
                    Intrinsics.checkNotNullParameter(paramPrefix, "paramPrefix");
                    Intrinsics.checkNotNullParameter(paramSuffix, "paramSuffix");
                    ArrayList arrayList = new ArrayList();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    while (i < expression.length()) {
                        char cCharAt = expression.charAt(i);
                        if (!Character.isDigit(cCharAt) && cCharAt != '.') {
                            if (StringsKt__StringsJVMKt.startsWith$default(expression, paramPrefix, i, false, 4, null)) {
                                if (sb.length() > 0) {
                                    String string = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    arrayList.add(string);
                                    sb = new StringBuilder();
                                }
                                int length = paramPrefix.length() + i;
                                while (length < expression.length() && !StringsKt__StringsJVMKt.startsWith$default(expression, paramSuffix, length, false, 4, null)) {
                                    sb.append(expression.charAt(length));
                                    length++;
                                }
                                if (StringsKt__StringsJVMKt.startsWith$default(expression, paramSuffix, length, false, 4, null)) {
                                    int length2 = length + paramSuffix.length();
                                    sb.append(paramSuffix);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(paramPrefix);
                                    sb2.append((Object) sb);
                                    String strRelease = StringBuilderCache.release(sb2);
                                    arrayList.add(strRelease);
                                    String strSubstring = strRelease.substring(paramPrefix.length(), strRelease.length() - paramSuffix.length());
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    linkedHashSet.add(strSubstring);
                                    sb = new StringBuilder();
                                    i = length2 - 1;
                                } else {
                                    sb.append(paramPrefix);
                                }
                            } else if (C1GVM.LIZ(cCharAt) == null && cCharAt != '(' && cCharAt != ')') {
                                if (!CharsKt__CharJVMKt.isWhitespace(cCharAt)) {
                                    sb.append(cCharAt);
                                }
                            } else {
                                if (sb.length() > 0) {
                                    String string2 = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    arrayList.add(string2);
                                    sb = new StringBuilder();
                                }
                                arrayList.add(String.valueOf(cCharAt));
                            }
                        } else {
                            sb.append(cCharAt);
                            while (true) {
                                int i2 = i + 1;
                                if (i2 >= expression.length() || !(Character.isDigit(expression.charAt(i2)) || expression.charAt(i2) == '.')) {
                                    break;
                                }
                                sb.append(expression.charAt(i2));
                                i = i2;
                            }
                            String string3 = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            arrayList.add(string3);
                            sb = new StringBuilder();
                        }
                        i++;
                    }
                    if (sb.length() > 0) {
                        String string4 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                        arrayList.add(string4);
                    }
                    return new C586502Ai(arrayList, linkedHashSet, paramPrefix, paramSuffix);
                }
            };
        }
    });

    public final long LIZJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C02AY c02ay = ((C02AZ) FeedEvaluateConfigV2.LIZIZ.getValue()).LIZ().get(scene);
        if (c02ay != null) {
            return c02ay.LJ();
        }
        return -1L;
    }

    public static void LIZLLL(String str, String str2) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_evaluate_error", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str), TuplesKt.to("error", str2)), "com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl", "com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl", "reportError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x027a, code lost:
    
        r1 = java.lang.Double.valueOf(((X.InterfaceC585702Aa) com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl.LJII.getValue()).LIZIZ((X.C586502Ai) r2, r10));
        kotlin.Result.m1866constructorimpl(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.Float> LIZIZ(java.lang.String r34, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r35) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl.LIZIZ(java.lang.String, java.util.List):java.util.List");
    }

    public final List<Integer> LIZ(String scene, List<? extends Aweme> list, Map<Integer, Integer> map) throws Exception {
        ArrayList arrayList;
        boolean z;
        LinkedHashMap linkedHashMap;
        boolean z2;
        Object objCreateFailure;
        int iIntValue;
        boolean z3;
        int size;
        Object objCreateFailure2;
        boolean z4;
        boolean z5;
        Object obj;
        IContentBatchEvaluator iContentBatchEvaluator;
        boolean z6;
        Object obj2;
        boolean z7;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(list, "list");
        if (((Set) FeedEvaluateConfigV2Kt.LIZ.getValue()).contains(scene)) {
            try {
                List<Float> listLIZIZ = LIZIZ(scene, list);
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                Iterator it = ((ArrayList) listLIZIZ).iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf((int) ((Number) it.next()).floatValue()));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.eva.fee78", "inneva", "java/lang/Exception", ProfileManager.VERSION);
                throw e;
            }
        } else if (!list.isEmpty()) {
            Map map2 = (Map) LIZIZ.getValue();
            if (map2 != null && !map2.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                Map map3 = (Map) LIZJ.getValue();
                if (map3 != null && !map3.isEmpty()) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (z7) {
                    LIZLLL(scene, "Evaluator is null");
                    throw new Exception("Evaluator is null");
                }
            }
            if (map == null) {
                map = ((C585902Ac) FeedEvaluateConfig.LIZIZ.getValue()).LJ();
            }
            Iterator<T> it2 = map.values().iterator();
            int i = 0;
            while (true) {
                if (it2.hasNext()) {
                    int iIntValue2 = ((Number) it2.next()).intValue();
                    if (iIntValue2 < 0) {
                        break;
                    }
                    i += iIntValue2;
                } else if (i != 0) {
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                        linkedHashMap.put(entry.getKey(), Integer.valueOf((entry.getValue().intValue() * 100) / i));
                    }
                }
            }
            linkedHashMap = null;
            if (linkedHashMap != null) {
                arrayList = new ArrayList();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                int i2 = 0;
                for (Object obj3 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme = (Aweme) obj3;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.put(Scene.SCENE_SERVICE, scene);
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    linkedHashMap3.put("aid", aid);
                    linkedHashMap3.put("total_count", String.valueOf(list.size()));
                    linkedHashMap3.put("index", String.valueOf(i2));
                    linkedHashMap3.put("type", String.valueOf(aweme.getAwemeType()));
                    linkedHashMap3.put("evaluate_type", "rules");
                    int iIntValue3 = 0;
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        if (((Number) entry2.getValue()).intValue() > 0) {
                            Lazy lazy = LIZIZ;
                            Map map4 = (Map) lazy.getValue();
                            if (map4 != null && map4.containsKey(entry2.getKey())) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                try {
                                    Map map5 = (Map) lazy.getValue();
                                    Intrinsics.checkNotNull(map5);
                                    IContentEvaluator iContentEvaluator = (IContentEvaluator) map5.get(entry2.getKey());
                                    if (iContentEvaluator != null) {
                                        objCreateFailure = Integer.valueOf(iContentEvaluator.LIZIZ(aweme, scene));
                                    } else {
                                        objCreateFailure = null;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.eva.fee78", "inneva", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                Integer num = (Integer) objCreateFailure;
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            } else {
                                Lazy lazy2 = LIZJ;
                                Map map6 = (Map) lazy2.getValue();
                                if (map6 != null && map6.containsKey(entry2.getKey())) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    List list2 = (List) linkedHashMap2.get(entry2.getKey());
                                    if (list2 != null) {
                                        size = list2.size();
                                    } else {
                                        size = 0;
                                    }
                                    if (size == list.size()) {
                                        List list3 = (List) linkedHashMap2.get(entry2.getKey());
                                        if (list3 != null) {
                                            if (i2 >= 0 && i2 < list3.size()) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                obj2 = list3.get(i2);
                                            } else {
                                                obj2 = 0;
                                            }
                                            iIntValue = ((Number) obj2).intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                    } else {
                                        try {
                                            Map map7 = (Map) lazy2.getValue();
                                            if (map7 != null && (iContentBatchEvaluator = (IContentBatchEvaluator) map7.get(entry2.getKey())) != null) {
                                                objCreateFailure2 = iContentBatchEvaluator.LIZIZ(scene, list);
                                            } else {
                                                objCreateFailure2 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure2);
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.pla1.bu.exp2.eva.fee78", "inneva", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure2 = ResultKt.createFailure(th2);
                                            Result.m1866constructorimpl(objCreateFailure2);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                            objCreateFailure2 = null;
                                        }
                                        List list4 = (List) objCreateFailure2;
                                        if (list4 != null) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (z4 && list4.size() == list.size()) {
                                            linkedHashMap2.put(entry2.getKey(), list4);
                                            if (i2 >= 0 && i2 < list4.size()) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            if (z5) {
                                                obj = list4.get(i2);
                                            } else {
                                                obj = 0;
                                            }
                                            iIntValue = ((Number) obj).intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                    }
                                } else {
                                    LIZLLL(scene, "Evaluator is not found");
                                    throw new Exception("Evaluator is not found");
                                }
                            }
                            linkedHashMap3.put("aspect_" + ((Number) entry2.getKey()).intValue(), String.valueOf(iIntValue));
                            iIntValue3 += (iIntValue * ((Number) entry2.getValue()).intValue()) / 100;
                        }
                    }
                    linkedHashMap3.put("final_score", String.valueOf(iIntValue3));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_evaluate_result", linkedHashMap3, "com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl", "com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl", "innerEvaluate", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)Ljava/util/List;", "0");
                    arrayList.add(Integer.valueOf(iIntValue3));
                    i2 = i3;
                }
            } else {
                LIZLLL(scene, "ratio is null");
                throw new Exception("ratio is null");
            }
        } else {
            LIZLLL(scene, "list is null");
            throw new Exception("list is null");
        }
        return arrayList;
    }
}
