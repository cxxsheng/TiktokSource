package com.bytedance.tools.kcp.modelx.runtime;

import X.C1438450nQW;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247417yf;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C21248617yr;
import X.C21249617z1;
import X.C21250917zE;
import X.C21251017zF;
import X.C21252117zQ;
import X.C21252317zS;
import X.C21252517zU;
import X.InterfaceC21248017yl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC263170ACy;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMutableListProxy;
import com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMutableMapProxy;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes39.dex */
public final class ReflectiveFlexDataNode extends FlexDataNode {
    public static final C21250917zE Companion = new C21250917zE();
    public static final ConcurrentHashMap<Class<?>, C21251017zF> classInfoCache = new ConcurrentHashMap<>();
    public final transient C21251017zF e;
    public final transient Object flexInstance;

    @JvmStatic
    public static final C21251017zF getClassInfo$lib_modelx(Class<?> cls) {
        Companion.getClass();
        return C21250917zE.LIZ(cls);
    }

    public static FlexDataNode lambda$semisugar$get$lambda$0$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C21247217yd.LIZ(it);
    }

    public static FlexDataNode lambda$semisugar$get$lambda$2$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C21247217yd.LIZ(it);
    }

    public static FlexDataNode lambda$semisugar$get$lambda$3$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C21247217yd.LIZ(it);
    }

    public static FlexDataNode lambda$semisugar$get$lambda$5$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C21247217yd.LIZ(it);
    }

    public ReflectiveFlexDataNode(Object flexInstance) {
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        this.flexInstance = flexInstance;
        C21250917zE c21250917zE = Companion;
        Class<?> cls = flexInstance.getClass();
        c21250917zE.getClass();
        C21251017zF c21251017zFLIZ = C21250917zE.LIZ(cls);
        Intrinsics.checkNotNull(c21251017zFLIZ);
        this.e = c21251017zFLIZ;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public boolean contains(InterfaceC21252217zR fieldMeta) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        if (super.contains(fieldMeta) || this.e.LIZ(fieldMeta.getName()) != null) {
            return true;
        }
        return false;
    }

    public final void setupFieldValueMapFrom(FlexDataNode other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual(other, EmptyDataNode.INSTANCE)) {
            setFieldValues$lib_modelx(other.getFieldValues$lib_modelx());
        }
        setMetaForSerialization$lib_modelx(other.getMetaForSerialization$lib_modelx());
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <V> V get(X.InterfaceC21252217zR r9) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode.get(X.17zR):java.lang.Object");
    }

    public static Object lambda$semisugar$get$lambda$1$0(InterfaceC21252217zR interfaceC21252217zR, FlexDataNode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((C21247917yk) interfaceC21252217zR).LIZIZ().LIZLLL(it);
    }

    public static Object lambda$semisugar$get$lambda$4$0(InterfaceC21252217zR interfaceC21252217zR, FlexDataNode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((C21247917yk) interfaceC21252217zR).LIZIZ().LIZLLL(it);
    }

    public static boolean lambda$semisugar$toJsonObject$lambda$8$lambda$6$0(JsonObject jsonObject, C21247917yk fieldMeta) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        return jsonObject.has(fieldMeta.LIZ);
    }

    public static boolean lambda$semisugar$toJsonObject$lambda$8$lambda$7$0(ReflectiveFlexDataNode reflectiveFlexDataNode, C21247917yk fieldMeta) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        return super.contains(fieldMeta);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public JsonObject toJsonObject(Gson gson, Object instance) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(instance, "instance");
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(gson, this.flexInstance);
        if (jsonTree.isJsonObject()) {
            JsonObject asJsonObject = jsonTree.getAsJsonObject();
            Intrinsics.checkNotNull(asJsonObject);
            return asJsonObject;
        }
        return new JsonObject();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public void initWith(FlexDataNode other, Object instance) {
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (!(other instanceof ReflectiveFlexDataNode)) {
            setMetaForSerialization$lib_modelx(other.getMetaForSerialization$lib_modelx());
            InterfaceC21248117ym interfaceC21248117ymLIZ = C21247417yf.LIZ.LIZ(this.flexInstance.getClass());
            Intrinsics.checkNotNull(interfaceC21248117ymLIZ, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.internal.ModelMetaForSerialization");
            InterfaceC21248017yl interfaceC21248017yl = (InterfaceC21248017yl) interfaceC21248117ymLIZ;
            List<Integer> listLIZJ = other.getFieldValues$lib_modelx().LIZJ();
            Intrinsics.checkNotNullExpressionValue(listLIZJ, "keys(...)");
            for (Integer num : listLIZJ) {
                C21247917yk c21247917yk = interfaceC21248017yl.LIZIZ().get(num);
                if (c21247917yk != null || (c21247917yk = requireMetaForSerialization$lib_modelx(instance).LIZIZ().get(num)) != null) {
                    Object obj = other.get(c21247917yk);
                    if (obj != null) {
                        set(c21247917yk, obj);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("field value must not be null: ");
                        sb.append(c21247917yk);
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalArgumentException(strRelease);
                    }
                }
            }
            return;
        }
        "other must not be ReflectiveFlexDataNode".toString();
        throw new IllegalStateException("other must not be ReflectiveFlexDataNode");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f6  */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <V> void set(X.InterfaceC21252217zR r7, V r8) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode.set(X.17zR, java.lang.Object):void");
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public void initWith$lib_modelx(ProtoReader reader, InterfaceC21248017yl combinedMeta) throws IOException {
        Object objLIZLLL;
        Object objLIZLLL2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(combinedMeta, "combinedMeta");
        Map<Integer, C21247917yk> mapLIZIZ = combinedMeta.LIZIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ProtoReader protoReader = new C21252317zS(reader).LIZ;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                C21247917yk c21247917yk = mapLIZIZ.get(Integer.valueOf(iNextTag));
                if (c21247917yk != null) {
                    InterfaceC263170ACy interfaceC263170ACy = c21247917yk.LIZJ;
                    Object objLIZ = C21249617z1.LIZ(interfaceC263170ACy, (InterfaceC21248017yl) c21247917yk.LIZ(), reader);
                    if (objLIZ instanceof FlexDataNode) {
                        if (interfaceC263170ACy instanceof C21247617yh) {
                            set(c21247917yk, c21247917yk.LIZIZ().LIZLLL((FlexDataNode) objLIZ));
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("field type must be Message, actual: ");
                            sb.append(interfaceC263170ACy);
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalStateException(strRelease);
                        }
                    } else if (objLIZ instanceof C21252517zU) {
                        if (interfaceC263170ACy instanceof C1607280rop) {
                            InterfaceC21248117ym<?> interfaceC21248117ymLIZ = c21247917yk.LIZ();
                            boolean z = interfaceC21248117ymLIZ instanceof C21247717yi;
                            Object arrayList = linkedHashMap.get(c21247917yk);
                            if (arrayList == null) {
                                if (!z && interfaceC21248117ymLIZ != null) {
                                    arrayList = new FlexMutableListProxy(new ArrayList(), interfaceC21248117ymLIZ);
                                } else {
                                    arrayList = new ArrayList();
                                }
                                linkedHashMap.put(c21247917yk, arrayList);
                            }
                            List list = (List) arrayList;
                            if (((C1607280rop) interfaceC263170ACy).LIZ instanceof C21247617yh) {
                                InterfaceC21248117ym<?> interfaceC21248117ymLIZIZ = c21247917yk.LIZIZ();
                                Object obj = ((C21252517zU) objLIZ).LIZ;
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexDataNode");
                                objLIZLLL2 = interfaceC21248117ymLIZIZ.LIZLLL((FlexDataNode) obj);
                            } else {
                                objLIZLLL2 = ((C21252517zU) objLIZ).LIZ;
                            }
                            list.add(objLIZLLL2);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("field type must be Repeated, actual: ");
                            sb2.append(interfaceC263170ACy);
                            String strRelease2 = StringBuilderCache.release(sb2);
                            strRelease2.toString();
                            throw new IllegalStateException(strRelease2);
                        }
                    } else if (objLIZ instanceof C21252117zQ) {
                        if (interfaceC263170ACy instanceof C1607300ror) {
                            InterfaceC21248117ym<?> interfaceC21248117ymLIZ2 = c21247917yk.LIZ();
                            boolean z2 = interfaceC21248117ymLIZ2 instanceof C21247717yi;
                            Object map = linkedHashMap2.get(c21247917yk);
                            if (map == null) {
                                if (!z2 && interfaceC21248117ymLIZ2 != null) {
                                    map = new FlexMutableMapProxy(new HashMap(), interfaceC21248117ymLIZ2);
                                } else {
                                    map = new HashMap();
                                }
                                linkedHashMap2.put(c21247917yk, map);
                            }
                            Map map2 = (Map) map;
                            C21252117zQ c21252117zQ = (C21252117zQ) objLIZ;
                            Object obj2 = c21252117zQ.LIZ;
                            if (((C1607300ror) interfaceC263170ACy).LIZIZ instanceof C21247617yh) {
                                InterfaceC21248117ym<?> interfaceC21248117ymLIZIZ2 = c21247917yk.LIZIZ();
                                Object obj3 = c21252117zQ.LIZIZ;
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexDataNode");
                                objLIZLLL = interfaceC21248117ymLIZIZ2.LIZLLL((FlexDataNode) obj3);
                            } else {
                                objLIZLLL = c21252117zQ.LIZIZ;
                            }
                            map2.put(obj2, objLIZLLL);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("field type must be Map, actual: ");
                            sb3.append(interfaceC263170ACy);
                            String strRelease3 = StringBuilderCache.release(sb3);
                            strRelease3.toString();
                            throw new IllegalStateException(strRelease3);
                        }
                    } else {
                        set(c21247917yk, objLIZ);
                    }
                    if (objLIZ != null) {
                    }
                }
                C1438450nQW.LIZIZ(protoReader);
            } else {
                protoReader.endMessage(jBeginMessage);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    set((C21247917yk) entry.getKey(), entry.getValue());
                }
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    set((C21247917yk) entry2.getKey(), entry2.getValue());
                }
                getFieldValues$lib_modelx().LIZIZ = true;
                return;
            }
        }
    }

    public final JsonObject toJsonObject(Gson gson, Object instance, JsonObject result) {
        Sequence<C21247917yk> sequenceFilter;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(result, "result");
        Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(requireMetaForSerialization$lib_modelx(instance).getAllFields());
        if (C21248617yr.LIZLLL.LIZ) {
            sequenceFilter = SequencesKt___SequencesKt.filterNot(sequenceAsSequence, new AObjectS332S0100000_43(result, 39));
        } else {
            sequenceFilter = SequencesKt___SequencesKt.filter(sequenceAsSequence, new AObjectS332S0100000_43(this, 40));
        }
        for (C21247917yk c21247917yk : sequenceFilter) {
            Object obj = get(c21247917yk);
            if (obj != null) {
                result.add(c21247917yk.LIZ, serializeFieldValueToJsonElement$lib_modelx(gson, c21247917yk, obj));
            }
        }
        return result;
    }
}
