package com.bytedance.tools.kcp.modelx.runtime;

import X.AbstractC21251817zN;
import X.C0A2X;
import X.C0A2Y;
import X.C0A2Z;
import X.C1438450nQW;
import X.C1607280rop;
import X.C1607300ror;
import X.C1643250skq;
import X.C21137017gr;
import X.C21247217yd;
import X.C21247317ye;
import X.C21247417yf;
import X.C21247517yg;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C21249617z1;
import X.C21249917z4;
import X.C21251717zM;
import X.C21252117zQ;
import X.C21252317zS;
import X.C21252517zU;
import X.C260330A2a;
import X.C260340A2b;
import X.C260360A2d;
import X.C260370A2e;
import X.C260380A2f;
import X.C260390A2g;
import X.InterfaceC21248017yl;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21250017z5;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import X.InterfaceC263170ACy;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelInternalProcessor;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexListProxy;
import com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMapProxy;
import com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMutableListProxy;
import com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMutableMapProxy;
import com.bytedance.tools.kcp.modelx.runtime.internal.util.MutableListProxy;
import com.bytedance.tools.kcp.modelx.runtime.internal.util.MutableMapProxy;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class FlexDataNode implements Serializable {
    public transient C21249917z4<Object> a;
    public final transient C21249917z4<Map<Class<?>, Object>> b;
    public final transient C21249917z4<Map<Class<?>, Object>> c;
    public transient InterfaceC21248017yl d;

    public C21249917z4<Object> getFieldValues$lib_modelx() {
        return this.a;
    }

    public final InterfaceC21248017yl getMetaForSerialization$lib_modelx() {
        return this.d;
    }

    public FlexDataNode() {
        this.a = new C21249917z4<>();
        this.b = new C21249917z4<>();
        this.c = new C21249917z4<>();
    }

    public final void setMetaForSerialization$lib_modelx(InterfaceC21248017yl interfaceC21248017yl) {
        this.d = interfaceC21248017yl;
    }

    public final void initWith$lib_modelx(InterfaceC21248017yl modelMeta) {
        Intrinsics.checkNotNullParameter(modelMeta, "modelMeta");
        this.d = modelMeta;
    }

    public void setFieldValues$lib_modelx(C21249917z4<Object> c21249917z4) {
        Intrinsics.checkNotNullParameter(c21249917z4, "<set-?>");
        this.a = c21249917z4;
    }

    public final Map<Class<?>, Object> LJ(InterfaceC21252217zR interfaceC21252217zR) {
        C21249917z4<Map<Class<?>, Object>> c21249917z4 = this.b;
        int tag = interfaceC21252217zR.getTag();
        Map<Class<?>, Object> mapLIZIZ = c21249917z4.LIZIZ(tag);
        if (mapLIZIZ == null) {
            mapLIZIZ = new LinkedHashMap<>();
            c21249917z4.LIZLLL(tag, mapLIZIZ);
        }
        return mapLIZIZ;
    }

    public final Map<Class<?>, Object> LJFF(InterfaceC21252217zR interfaceC21252217zR) {
        C21249917z4<Map<Class<?>, Object>> c21249917z4 = this.c;
        int tag = interfaceC21252217zR.getTag();
        Map<Class<?>, Object> mapLIZIZ = c21249917z4.LIZIZ(tag);
        if (mapLIZIZ == null) {
            mapLIZIZ = new LinkedHashMap<>();
            c21249917z4.LIZLLL(tag, mapLIZIZ);
        }
        return mapLIZIZ;
    }

    public boolean contains(InterfaceC21252217zR fieldMeta) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        if (getFieldValues$lib_modelx().LIZIZ(fieldMeta.getTag()) != null) {
            return true;
        }
        return false;
    }

    public <V> V get(InterfaceC21252217zR fieldMeta) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        return (V) coerceExistingValue(getFieldValues$lib_modelx().LIZIZ(fieldMeta.getTag()), fieldMeta);
    }

    public final byte[] toProtobufBytes(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        C21137017gr c21137017gr = new C21137017gr();
        C1643250skq c1643250skq = new C1643250skq(true);
        LIZLLL(c1643250skq, instance);
        c1643250skq.LIZ(-1).LIZ(c21137017gr);
        return c21137017gr.LIZ.readByteArray();
    }

    public static Type LIZIZ(C0A2X c0a2x) {
        if (c0a2x instanceof C0A2Z) {
            return Long.TYPE;
        }
        if (c0a2x instanceof C260370A2e) {
            return Double.TYPE;
        }
        if (c0a2x instanceof C260380A2f) {
            return Float.TYPE;
        }
        if (c0a2x instanceof C260360A2d) {
            return Boolean.TYPE;
        }
        if (c0a2x instanceof C260390A2g) {
            return String.class;
        }
        if (c0a2x instanceof C260330A2a) {
            return Integer.TYPE;
        }
        if (c0a2x instanceof C0A2Y) {
            return byte[].class;
        }
        if (c0a2x instanceof C260340A2b) {
            Object obj = FlexModelInternalProcessor.LIZ;
            return FlexModelInternalProcessor.LJ((C260340A2b) c0a2x).LIZJ();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final InterfaceC21248017yl requireMetaForSerialization$lib_modelx(Object instance) {
        Class<?> cls;
        Intrinsics.checkNotNullParameter(instance, "instance");
        InterfaceC21248017yl interfaceC21248017ylLIZJ = this.d;
        if (interfaceC21248017ylLIZJ == null) {
            if (instance instanceof FlexModelDelegate) {
                cls = ((FlexModelDelegate) instance).actualModel.getClass();
            } else if (instance instanceof ReflectiveFlexDataNode) {
                cls = ((ReflectiveFlexDataNode) instance).flexInstance.getClass();
            } else {
                cls = instance.getClass();
            }
            C21247317ye c21247317ye = C21247417yf.LIZ;
            InterfaceC21248117ym interfaceC21248117ymLIZ = c21247317ye.LIZ(cls);
            if (interfaceC21248117ymLIZ != null) {
                Intrinsics.checkNotNull(interfaceC21248117ymLIZ, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.internal.ModelMetaForSerialization");
                interfaceC21248017ylLIZJ = (InterfaceC21248017yl) interfaceC21248117ymLIZ;
                if (interfaceC21248017ylLIZJ instanceof C21247817yj) {
                    interfaceC21248017ylLIZJ = c21247317ye.LIZJ(interfaceC21248017ylLIZJ);
                }
                this.d = interfaceC21248017ylLIZJ;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("model meta for class not found: ");
                sb.append(cls);
                sb.append(", ");
                sb.append(instance.getClass());
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        }
        return interfaceC21248017ylLIZJ;
    }

    public <V> V get(InterfaceC21252217zR fieldMeta, V v) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        V v2 = (V) get(fieldMeta);
        if (v2 == null) {
            if (v != null) {
                set(fieldMeta, v);
            }
            return v;
        }
        return v2;
    }

    public void initWith(FlexDataNode other, Object instance) {
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (!Intrinsics.areEqual(other, EmptyDataNode.INSTANCE)) {
            setFieldValues$lib_modelx(other.getFieldValues$lib_modelx());
        }
        InterfaceC21248017yl interfaceC21248017yl = other.d;
        if (interfaceC21248017yl != null) {
            this.d = interfaceC21248017yl;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlexDataNode(ProtoReader reader, InterfaceC21248017yl metaForSerialization) throws IOException {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(metaForSerialization, "metaForSerialization");
        this.d = metaForSerialization;
        initWith$lib_modelx(reader, metaForSerialization);
    }

    public void initWith(ProtoReader reader, InterfaceC21248117ym<?> modelMeta) {
        InterfaceC21248017yl interfaceC21248017ylLIZJ;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(modelMeta, "modelMeta");
        if (modelMeta instanceof C21247817yj) {
            interfaceC21248017ylLIZJ = C21247417yf.LIZ.LIZJ((InterfaceC21248017yl) modelMeta);
        } else {
            interfaceC21248017ylLIZJ = (InterfaceC21248017yl) modelMeta;
        }
        this.d = interfaceC21248017ylLIZJ;
        initWith$lib_modelx(reader, interfaceC21248017ylLIZJ);
    }

    public JsonObject toJsonObject(Gson gson, Object instance) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(instance, "instance");
        JsonObject jsonObject = new JsonObject();
        for (C21247917yk c21247917yk : requireMetaForSerialization$lib_modelx(instance).getAllFields()) {
            Object objLIZIZ = getFieldValues$lib_modelx().LIZIZ(c21247917yk.LIZIZ);
            if (objLIZIZ != null) {
                jsonObject.add(c21247917yk.LIZ, serializeFieldValueToJsonElement$lib_modelx(gson, c21247917yk, objLIZIZ));
            }
        }
        return jsonObject;
    }

    public final void LIZLLL(C1643250skq c1643250skq, Object obj) {
        Map<Integer, C21247917yk> mapLIZIZ = requireMetaForSerialization$lib_modelx(obj).LIZIZ();
        List<Integer> listLIZJ = getFieldValues$lib_modelx().LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "keys(...)");
        Iterator it = ((ArrayList) listLIZJ).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            C21247917yk c21247917yk = mapLIZIZ.get(num);
            if (c21247917yk != null) {
                Intrinsics.checkNotNull(num);
                int iIntValue = num.intValue();
                InterfaceC263170ACy interfaceC263170ACy = c21247917yk.LIZJ;
                Object obj2 = get(c21247917yk);
                Intrinsics.checkNotNull(obj2);
                LIZJ(c1643250skq, iIntValue, interfaceC263170ACy, obj2);
            }
        }
    }

    public void initWith$lib_modelx(ProtoReader reader, InterfaceC21248017yl combinedMeta) throws IOException {
        C21247517yg c21247517ygLIZJ;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(combinedMeta, "combinedMeta");
        C21249917z4<Object> fieldValues$lib_modelx = getFieldValues$lib_modelx();
        Map<Integer, C21247917yk> mapLIZIZ = combinedMeta.LIZIZ();
        ProtoReader protoReader = new C21252317zS(reader).LIZ;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                C21247917yk c21247917yk = mapLIZIZ.get(Integer.valueOf(iNextTag));
                if (c21247917yk != null) {
                    InterfaceC21248017yl interfaceC21248017yl = (InterfaceC21248017yl) c21247917yk.LIZ();
                    if (interfaceC21248017yl != null) {
                        c21247517ygLIZJ = C21247417yf.LIZ.LIZJ(interfaceC21248017yl);
                    } else {
                        c21247517ygLIZJ = null;
                    }
                    Object objLIZ = C21249617z1.LIZ(c21247917yk.LIZJ, c21247517ygLIZJ, reader);
                    if (objLIZ instanceof C21252517zU) {
                        Collection collectionAsMutableList = TypeIntrinsics.asMutableList(fieldValues$lib_modelx.LIZIZ(iNextTag));
                        if (collectionAsMutableList == null) {
                            collectionAsMutableList = new ArrayList();
                            fieldValues$lib_modelx.LIZLLL(iNextTag, collectionAsMutableList);
                        }
                        collectionAsMutableList.add(((C21252517zU) objLIZ).LIZ);
                    } else if (objLIZ instanceof C21252117zQ) {
                        Map mapAsMutableMap = TypeIntrinsics.asMutableMap(fieldValues$lib_modelx.LIZIZ(iNextTag));
                        if (mapAsMutableMap == null) {
                            mapAsMutableMap = new HashMap();
                            fieldValues$lib_modelx.LIZLLL(iNextTag, mapAsMutableMap);
                        }
                        C21252117zQ c21252117zQ = (C21252117zQ) objLIZ;
                        mapAsMutableMap.put(c21252117zQ.LIZ, c21252117zQ.LIZIZ);
                    } else {
                        fieldValues$lib_modelx.LIZLLL(iNextTag, objLIZ);
                    }
                    if (objLIZ != null) {
                    }
                }
                C1438450nQW.LIZIZ(protoReader);
            } else {
                protoReader.endMessage(jBeginMessage);
                getFieldValues$lib_modelx().LIZIZ = true;
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <V> void set(InterfaceC21252217zR fieldMeta, V v) {
        Object obj;
        FlexDataNode flexDataNodeLIZ;
        Object obj2;
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        if (fieldMeta instanceof C21247917yk) {
            C21249917z4<Object> fieldValues$lib_modelx = getFieldValues$lib_modelx();
            C21247917yk c21247917yk = (C21247917yk) fieldMeta;
            InterfaceC263170ACy interfaceC263170ACy = c21247917yk.LIZJ;
            if (v == 0) {
                fieldValues$lib_modelx.LIZLLL(c21247917yk.LIZIZ, null);
                this.b.LIZLLL(c21247917yk.LIZIZ, null);
                this.c.LIZLLL(c21247917yk.LIZIZ, null);
                return;
            }
            if (v instanceof InterfaceC2508409lX) {
                fieldValues$lib_modelx.LIZLLL(c21247917yk.LIZIZ, ((InterfaceC2508409lX) v).getDataNode());
                return;
            }
            if (interfaceC263170ACy instanceof C0A2X) {
                fieldValues$lib_modelx.LIZLLL(c21247917yk.LIZIZ, v);
                return;
            }
            if (interfaceC263170ACy instanceof C21247617yh) {
                if (!(v instanceof FlexModel)) {
                    fieldValues$lib_modelx.LIZLLL(c21247917yk.LIZIZ, C21247217yd.LIZ(v));
                    return;
                } else if (v instanceof SerializableObjectBase) {
                    fieldValues$lib_modelx.LIZLLL(c21247917yk.LIZIZ, ((SerializableObjectBase) v).getDataNode());
                    return;
                } else {
                    if (!(v instanceof ModelExtensionBase)) {
                        return;
                    }
                    fieldValues$lib_modelx.LIZLLL(c21247917yk.LIZIZ, ((ModelExtensionBase) v).getDataNode());
                    return;
                }
            }
            if (interfaceC263170ACy instanceof C1607280rop) {
                if (v instanceof List) {
                    int i = c21247917yk.LIZIZ;
                    if (v instanceof FlexMutableListProxy) {
                        LJ(fieldMeta).put(((C21247917yk) fieldMeta).LIZIZ().LIZ(), v);
                        obj2 = (V) ((MutableListProxy) v).getList();
                    } else {
                        obj2 = v;
                        if (((C1607280rop) interfaceC263170ACy).LIZ instanceof C21247617yh) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : (Iterable) v) {
                                if (obj3 != null && (flexDataNodeLIZ = C21247217yd.LIZ(obj3)) != null) {
                                    arrayList.add(flexDataNodeLIZ);
                                }
                            }
                            Object obj4 = (V) new FlexMutableListProxy(arrayList, c21247917yk.LIZIZ());
                            LJ(fieldMeta).put(((C21247917yk) fieldMeta).LIZIZ().LIZ(), obj4);
                            obj2 = obj4;
                        }
                    }
                    fieldValues$lib_modelx.LIZLLL(i, obj2);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("wrong instance type for Repeated: ");
                sb.append(v);
                sb.append(", ");
                sb.append(v.getClass());
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
            if (interfaceC263170ACy instanceof C1607300ror) {
                if (v instanceof Map) {
                    int i2 = c21247917yk.LIZIZ;
                    if (v instanceof FlexMutableMapProxy) {
                        LJFF(fieldMeta).put(((C21247917yk) fieldMeta).LIZIZ().LIZ(), v);
                        obj = (V) ((MutableMapProxy) v).getMap();
                    } else {
                        obj = v;
                        if (((C1607300ror) interfaceC263170ACy).LIZIZ instanceof C21247617yh) {
                            HashMap map = new HashMap();
                            for (Map.Entry entry : ((Map) v).entrySet()) {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                if (key != null && value != null) {
                                    map.put(key, C21247217yd.LIZ(value));
                                }
                            }
                            Object obj5 = (V) new FlexMutableMapProxy(map, c21247917yk.LIZIZ());
                            LJFF(fieldMeta).put(((C21247917yk) fieldMeta).LIZIZ().LIZ(), obj5);
                            obj = obj5;
                        }
                    }
                    fieldValues$lib_modelx.LIZLLL(i2, obj);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("wrong instance type for Map: ");
                sb2.append(v);
                sb2.append(", ");
                sb2.append(v.getClass());
                String strRelease2 = StringBuilderCache.release(sb2);
                strRelease2.toString();
                throw new IllegalStateException(strRelease2);
            }
            throw new NoWhenBranchMatchedException();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("fieldMeta must be '");
        sb3.append(Reflection.getOrCreateKotlinClass(C21247917yk.class).getSimpleName());
        sb3.append("'.");
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalStateException(strRelease3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <V> V coerceExistingValue(Object obj, InterfaceC21252217zR fieldMeta) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        if (fieldMeta instanceof C21247917yk) {
            C21247917yk c21247917yk = (C21247917yk) fieldMeta;
            InterfaceC263170ACy interfaceC263170ACy = c21247917yk.LIZJ;
            if (!(interfaceC263170ACy instanceof C0A2X)) {
                if (interfaceC263170ACy instanceof C21247617yh) {
                    if (obj == 0) {
                        return null;
                    }
                    if (obj instanceof FlexDataNode) {
                        if (obj instanceof ReflectiveFlexDataNode) {
                            ReflectiveFlexDataNode reflectiveFlexDataNode = (ReflectiveFlexDataNode) obj;
                            Class<?> cls = reflectiveFlexDataNode.flexInstance.getClass();
                            Class<?> clsLIZ = c21247917yk.LIZIZ().LIZ();
                            if (Intrinsics.areEqual(cls, clsLIZ)) {
                                return (V) reflectiveFlexDataNode.flexInstance;
                            }
                            if (FlexModel.class.isAssignableFrom(reflectiveFlexDataNode.flexInstance.getClass())) {
                                if (FlexModel.class.isAssignableFrom(clsLIZ)) {
                                    if (InterfaceC21248217yn.class.isAssignableFrom(clsLIZ)) {
                                        Object obj2 = reflectiveFlexDataNode.flexInstance;
                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<kotlin.Any>");
                                        Intrinsics.checkNotNull(clsLIZ, "null cannot be cast to non-null type java.lang.Class<com.bytedance.tools.kcp.modelx.runtime.ModelExtension<kotlin.Any>>");
                                        return (V) ((FlexModel) obj2).castTo(clsLIZ);
                                    }
                                    return (V) reflectiveFlexDataNode.flexInstance;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("existing value cannot be cast to field type, existing type: ");
                                sb.append(cls);
                                sb.append(", field type: ");
                                sb.append(clsLIZ);
                                String strRelease = StringBuilderCache.release(sb);
                                strRelease.toString();
                                throw new IllegalStateException(strRelease);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("existing value has incompatible JVM type with meta, meta: ");
                            sb2.append(fieldMeta);
                            sb2.append(", existing type: ");
                            sb2.append(reflectiveFlexDataNode.flexInstance.getClass());
                            String strRelease2 = StringBuilderCache.release(sb2);
                            strRelease2.toString();
                            throw new IllegalStateException(strRelease2);
                        }
                        return (V) c21247917yk.LIZIZ().LIZLLL((FlexDataNode) obj);
                    }
                    InterfaceC21248117ym<?> interfaceC21248117ymLIZIZ = c21247917yk.LIZIZ();
                    if (InterfaceC21248217yn.class.isAssignableFrom(interfaceC21248117ymLIZIZ.LIZ())) {
                        Object flexInstance = (FlexModel) obj;
                        if (flexInstance instanceof ModelExtensionBase) {
                            flexInstance = ((ModelExtensionBase) flexInstance).getFlexInstance();
                        }
                        Object obj3 = FlexModelInternalProcessor.LIZ;
                        return (V) FlexModelInternalProcessor.LIZ(interfaceC21248117ymLIZIZ.LIZ()).newInstance(flexInstance);
                    }
                    if (!interfaceC21248117ymLIZIZ.LIZ().isAssignableFrom(obj.getClass())) {
                        FlexDataNode flexDataNodeLIZ = C21247217yd.LIZ(obj);
                        if (!(flexDataNodeLIZ instanceof ReflectiveFlexDataNode)) {
                            return (V) c21247917yk.LIZIZ().LIZLLL(flexDataNodeLIZ);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("failed to convert value for type: ");
                        sb3.append(obj.getClass());
                        sb3.append(", meta: ");
                        sb3.append(fieldMeta);
                        String strRelease3 = StringBuilderCache.release(sb3);
                        strRelease3.toString();
                        throw new IllegalStateException(strRelease3);
                    }
                } else if (interfaceC263170ACy instanceof C1607280rop) {
                    if (obj == 0) {
                        return null;
                    }
                    Object obj4 = ((C1607280rop) interfaceC263170ACy).LIZ;
                    if (!(obj4 instanceof C0A2X)) {
                        if (obj4 instanceof C21247617yh) {
                            if (!TypeIntrinsics.isMutableList(obj)) {
                                Map<Class<?>, Object> mapLJ = LJ(fieldMeta);
                                C21247917yk c21247917yk2 = (C21247917yk) fieldMeta;
                                Class<?> clsLIZ2 = c21247917yk2.LIZIZ().LIZ();
                                V v = (V) mapLJ.get(clsLIZ2);
                                if (v == null) {
                                    V v2 = (V) new FlexListProxy((List) obj, c21247917yk2.LIZIZ());
                                    mapLJ.put(clsLIZ2, v2);
                                    return v2;
                                }
                                return v;
                            }
                            if (TypeIntrinsics.isMutableList(obj)) {
                                Map<Class<?>, Object> mapLJ2 = LJ(fieldMeta);
                                C21247917yk c21247917yk3 = (C21247917yk) fieldMeta;
                                Class<?> clsLIZ3 = c21247917yk3.LIZIZ().LIZ();
                                V v3 = (V) mapLJ2.get(clsLIZ3);
                                if (v3 != null) {
                                    return v3;
                                }
                                V v4 = (V) new FlexMutableListProxy(TypeIntrinsics.asMutableList(obj), c21247917yk3.LIZIZ());
                                mapLJ2.put(clsLIZ3, v4);
                                return v4;
                            }
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Unsupported element type ");
                        sb4.append(obj4);
                        String strRelease4 = StringBuilderCache.release(sb4);
                        strRelease4.toString();
                        throw new IllegalStateException(strRelease4);
                    }
                } else if (interfaceC263170ACy instanceof C1607300ror) {
                    if (obj == 0) {
                        return null;
                    }
                    Object obj5 = ((C1607300ror) interfaceC263170ACy).LIZIZ;
                    if (!(obj5 instanceof C0A2X)) {
                        if (obj5 instanceof C21247617yh) {
                            if (!TypeIntrinsics.isMutableMap(obj)) {
                                Map<Class<?>, Object> mapLJFF = LJFF(fieldMeta);
                                C21247917yk c21247917yk4 = (C21247917yk) fieldMeta;
                                Class<?> clsLIZ4 = c21247917yk4.LIZIZ().LIZ();
                                V v5 = (V) mapLJFF.get(clsLIZ4);
                                if (v5 == null) {
                                    V v6 = (V) new FlexMapProxy((Map) obj, c21247917yk4.LIZIZ());
                                    mapLJFF.put(clsLIZ4, v6);
                                    return v6;
                                }
                                return v5;
                            }
                            if (TypeIntrinsics.isMutableMap(obj)) {
                                Map<Class<?>, Object> mapLJFF2 = LJFF(fieldMeta);
                                C21247917yk c21247917yk5 = (C21247917yk) fieldMeta;
                                Class<?> clsLIZ5 = c21247917yk5.LIZIZ().LIZ();
                                V v7 = (V) mapLJFF2.get(clsLIZ5);
                                if (v7 == null) {
                                    V v8 = (V) new FlexMutableMapProxy(TypeIntrinsics.asMutableMap(obj), c21247917yk5.LIZIZ());
                                    mapLJFF2.put(clsLIZ5, v8);
                                    return v8;
                                }
                                return v7;
                            }
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Unsupported element type ");
                        sb5.append(obj5);
                        String strRelease5 = StringBuilderCache.release(sb5);
                        strRelease5.toString();
                        throw new IllegalStateException(strRelease5);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return obj;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("fieldMeta must be '");
        sb6.append(Reflection.getOrCreateKotlinClass(C21247917yk.class).getSimpleName());
        sb6.append("'.");
        String strRelease6 = StringBuilderCache.release(sb6);
        strRelease6.toString();
        throw new IllegalStateException(strRelease6);
    }

    public static Object LIZ(Gson gson, String str, C0A2X c0a2x) {
        if (!(c0a2x instanceof C260390A2g)) {
            if (c0a2x instanceof C260330A2a) {
                return Integer.valueOf(Integer.parseInt(str));
            }
            if (c0a2x instanceof C0A2Z) {
                return Long.valueOf(Long.parseLong(str));
            }
            if (c0a2x instanceof C260380A2f) {
                return Float.valueOf(Float.parseFloat(str));
            }
            if (c0a2x instanceof C260370A2e) {
                return Double.valueOf(Double.parseDouble(str));
            }
            if (c0a2x instanceof C260360A2d) {
                return Boolean.valueOf(Boolean.parseBoolean(str));
            }
            if (c0a2x instanceof C260340A2b) {
                Object obj = FlexModelInternalProcessor.LIZ;
                return GsonProtectorUtils.fromJson(gson, str, FlexModelInternalProcessor.LJ((C260340A2b) c0a2x).LIZJ());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported key type: ");
            sb.append(c0a2x);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.gson.JsonElement, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.google.gson.JsonElement] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.google.gson.JsonArray] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.gson.JsonElement, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.google.gson.JsonElement] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.google.gson.JsonArray] */
    public final JsonElement serializeFieldValueToJsonElement$lib_modelx(Gson gson, C21247917yk fieldMeta, Object fieldValue) {
        ?? jsonObject;
        JsonObject jsonObject2;
        FlexDataNode flexDataNodeLIZ;
        ?? jsonArray;
        JsonObject jsonObject3;
        FlexDataNode flexDataNodeLIZ2;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        Intrinsics.checkNotNullParameter(fieldValue, "fieldValue");
        InterfaceC263170ACy interfaceC263170ACy = fieldMeta.LIZJ;
        if (interfaceC263170ACy instanceof C0A2X) {
            if (interfaceC263170ACy instanceof C260340A2b) {
                Object obj = FlexModelInternalProcessor.LIZ;
                InterfaceC21250017z5 interfaceC21250017z5LJ = FlexModelInternalProcessor.LJ((C260340A2b) interfaceC263170ACy);
                Intrinsics.checkNotNull(interfaceC21250017z5LJ, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.CustomPrimitiveHandler<kotlin.Any>");
                return interfaceC21250017z5LJ.LIZ(gson, fieldValue);
            }
            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(gson, fieldValue);
            Intrinsics.checkNotNull(jsonTree);
            return jsonTree;
        }
        if (interfaceC263170ACy instanceof C21247617yh) {
            return C21247217yd.LIZ(fieldValue).toJsonObject(gson, fieldValue);
        }
        if (interfaceC263170ACy instanceof C1607280rop) {
            Object obj2 = ((C1607280rop) interfaceC263170ACy).LIZ;
            if (obj2 instanceof C0A2X) {
                if (obj2 instanceof C260340A2b) {
                    Object obj3 = FlexModelInternalProcessor.LIZ;
                    InterfaceC21250017z5 interfaceC21250017z5LJ2 = FlexModelInternalProcessor.LJ((C260340A2b) obj2);
                    Intrinsics.checkNotNull(interfaceC21250017z5LJ2, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.CustomPrimitiveHandler<kotlin.Any>");
                    jsonArray = new JsonArray();
                    Iterator it = ((List) fieldValue).iterator();
                    while (it.hasNext()) {
                        jsonArray.add(interfaceC21250017z5LJ2.LIZ(gson, it.next()));
                    }
                } else {
                    jsonArray = GsonProtectorUtils.toJsonTree(gson, fieldValue);
                }
            } else if (obj2 instanceof C21247617yh) {
                jsonArray = new JsonArray();
                for (Object obj4 : (List) fieldValue) {
                    if (obj4 != null && (flexDataNodeLIZ2 = C21247217yd.LIZ(obj4)) != null) {
                        jsonObject3 = flexDataNodeLIZ2.toJsonObject(gson, obj4);
                    } else {
                        jsonObject3 = null;
                    }
                    jsonArray.add(jsonObject3);
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unsupported element type ");
                sb.append(obj2);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
            Intrinsics.checkNotNull(jsonArray);
            return jsonArray;
        }
        if (interfaceC263170ACy instanceof C1607300ror) {
            Object obj5 = ((C1607300ror) interfaceC263170ACy).LIZIZ;
            if (obj5 instanceof C0A2X) {
                if (obj5 instanceof C260340A2b) {
                    Object obj6 = FlexModelInternalProcessor.LIZ;
                    InterfaceC21250017z5 interfaceC21250017z5LJ3 = FlexModelInternalProcessor.LJ((C260340A2b) obj5);
                    Intrinsics.checkNotNull(interfaceC21250017z5LJ3, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.CustomPrimitiveHandler<kotlin.Any>");
                    JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(gson, fieldValue).getAsJsonObject();
                    jsonObject = new JsonObject();
                    Set<String> setKeySet = asJsonObject.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                    for (String str : setKeySet) {
                        JsonElement jsonElement = asJsonObject.get(str);
                        if (jsonElement != null) {
                            jsonObject.add(str, interfaceC21250017z5LJ3.LIZ(gson, jsonElement));
                        }
                    }
                } else {
                    jsonObject = GsonProtectorUtils.toJsonTree(gson, fieldValue);
                }
            } else if (obj5 instanceof C21247617yh) {
                jsonObject = new JsonObject();
                for (Map.Entry entry : ((Map) fieldValue).entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    String strValueOf = String.valueOf(key);
                    if (value != null && (flexDataNodeLIZ = C21247217yd.LIZ(value)) != null) {
                        jsonObject2 = flexDataNodeLIZ.toJsonObject(gson, value);
                    } else {
                        jsonObject2 = null;
                    }
                    jsonObject.add(strValueOf, jsonObject2);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Unsupported element type ");
                sb2.append(obj5);
                String strRelease2 = StringBuilderCache.release(sb2);
                strRelease2.toString();
                throw new IllegalStateException(strRelease2);
            }
            Intrinsics.checkNotNull(jsonObject);
            return jsonObject;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.bytedance.tools.kcp.modelx.runtime.FlexDataNode] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList] */
    public FlexDataNode(Gson gson, JsonObject jsonElement, InterfaceC21248017yl metaForSerialization) {
        ?? map;
        this();
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        Intrinsics.checkNotNullParameter(metaForSerialization, "metaForSerialization");
        this.d = metaForSerialization;
        for (C21247917yk c21247917yk : metaForSerialization.getAllFields()) {
            String str = c21247917yk.LIZ;
            if (jsonElement.has(str)) {
                JsonElement jsonElement2 = jsonElement.get(str);
                Intrinsics.checkNotNull(jsonElement2);
                if (jsonElement2.isJsonNull()) {
                    continue;
                } else {
                    C21249917z4 fieldValues$lib_modelx = getFieldValues$lib_modelx();
                    int i = c21247917yk.LIZIZ;
                    InterfaceC263170ACy interfaceC263170ACy = c21247917yk.LIZJ;
                    if (interfaceC263170ACy instanceof C0A2X) {
                        if (interfaceC263170ACy instanceof C260340A2b) {
                            Object obj = FlexModelInternalProcessor.LIZ;
                            map = FlexModelInternalProcessor.LJ((C260340A2b) interfaceC263170ACy).LJ(gson, jsonElement2);
                        } else {
                            map = GsonProtectorUtils.fromJson(gson, jsonElement2, LIZIZ((C0A2X) interfaceC263170ACy));
                            Intrinsics.checkNotNull(map);
                        }
                    } else if (interfaceC263170ACy instanceof C21247617yh) {
                        C21247317ye c21247317ye = C21247417yf.LIZ;
                        InterfaceC21248117ym<?> interfaceC21248117ymLIZIZ = c21247917yk.LIZIZ();
                        Intrinsics.checkNotNull(interfaceC21248117ymLIZIZ, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.internal.ModelMetaForSerialization");
                        C21247517yg c21247517ygLIZJ = c21247317ye.LIZJ((InterfaceC21248017yl) interfaceC21248117ymLIZIZ);
                        JsonObject asJsonObject = jsonElement2.getAsJsonObject();
                        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                        map = new FlexDataNode(gson, asJsonObject, c21247517ygLIZJ);
                    } else if (interfaceC263170ACy instanceof C1607280rop) {
                        Object obj2 = ((C1607280rop) interfaceC263170ACy).LIZ;
                        if (obj2 instanceof C0A2X) {
                            if (obj2 instanceof C260340A2b) {
                                Object obj3 = FlexModelInternalProcessor.LIZ;
                                InterfaceC21250017z5 interfaceC21250017z5LJ = FlexModelInternalProcessor.LJ((C260340A2b) obj2);
                                JsonArray asJsonArray = jsonElement2.getAsJsonArray();
                                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                                map = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                                Iterator<JsonElement> it = asJsonArray.iterator();
                                while (it.hasNext()) {
                                    JsonElement next = it.next();
                                    Intrinsics.checkNotNull(next);
                                    map.add(interfaceC21250017z5LJ.LJ(gson, next));
                                }
                            } else {
                                Type typeLIZIZ = LIZIZ((C0A2X) obj2);
                                JsonArray asJsonArray2 = jsonElement2.getAsJsonArray();
                                Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
                                map = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray2, 10));
                                Iterator<JsonElement> it2 = asJsonArray2.iterator();
                                while (it2.hasNext()) {
                                    map.add(GsonProtectorUtils.fromJson(gson, it2.next(), typeLIZIZ));
                                }
                            }
                        } else if (obj2 instanceof C21247617yh) {
                            map = new ArrayList();
                            C21247317ye c21247317ye2 = C21247417yf.LIZ;
                            InterfaceC21248117ym<?> interfaceC21248117ymLIZIZ2 = c21247917yk.LIZIZ();
                            Intrinsics.checkNotNull(interfaceC21248117ymLIZIZ2, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.internal.ModelMetaForSerialization");
                            C21247517yg c21247517ygLIZJ2 = c21247317ye2.LIZJ((InterfaceC21248017yl) interfaceC21248117ymLIZIZ2);
                            JsonArray asJsonArray3 = jsonElement2.getAsJsonArray();
                            Intrinsics.checkNotNullExpressionValue(asJsonArray3, "getAsJsonArray(...)");
                            Iterator<JsonElement> it3 = asJsonArray3.iterator();
                            while (it3.hasNext()) {
                                JsonObject asJsonObject2 = it3.next().getAsJsonObject();
                                Intrinsics.checkNotNullExpressionValue(asJsonObject2, "getAsJsonObject(...)");
                                map.add(new FlexDataNode(gson, asJsonObject2, c21247517ygLIZJ2));
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unsupported value type: ");
                            sb.append(obj2);
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalStateException(strRelease);
                        }
                    } else if (interfaceC263170ACy instanceof C1607300ror) {
                        C1607300ror c1607300ror = (C1607300ror) interfaceC263170ACy;
                        C0A2X c0a2x = c1607300ror.LIZ;
                        JsonObject asJsonObject3 = jsonElement2.getAsJsonObject();
                        Object obj4 = c1607300ror.LIZIZ;
                        if (obj4 instanceof C0A2X) {
                            if (obj4 instanceof C260340A2b) {
                                Object obj5 = FlexModelInternalProcessor.LIZ;
                                InterfaceC21250017z5 interfaceC21250017z5LJ2 = FlexModelInternalProcessor.LJ((C260340A2b) obj4);
                                Set<String> setKeySet = asJsonObject3.keySet();
                                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                                map = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10)), 16));
                                for (String str2 : setKeySet) {
                                    Intrinsics.checkNotNull(str2);
                                    Object objLIZ = LIZ(gson, str2, c0a2x);
                                    JsonElement jsonElement3 = asJsonObject3.get(str2);
                                    Intrinsics.checkNotNullExpressionValue(jsonElement3, "get(...)");
                                    Pair pair = TuplesKt.to(objLIZ, interfaceC21250017z5LJ2.LJ(gson, jsonElement3));
                                    map.put(pair.getFirst(), pair.getSecond());
                                }
                            } else {
                                Type typeLIZIZ2 = LIZIZ((C0A2X) obj4);
                                Set<String> setKeySet2 = asJsonObject3.keySet();
                                Intrinsics.checkNotNullExpressionValue(setKeySet2, "keySet(...)");
                                map = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet2, 10)), 16));
                                for (String str3 : setKeySet2) {
                                    Intrinsics.checkNotNull(str3);
                                    Pair pair2 = TuplesKt.to(LIZ(gson, str3, c0a2x), GsonProtectorUtils.fromJson(gson, asJsonObject3.get(str3), typeLIZIZ2));
                                    map.put(pair2.getFirst(), pair2.getSecond());
                                }
                            }
                        } else if (obj4 instanceof C21247617yh) {
                            C21247317ye c21247317ye3 = C21247417yf.LIZ;
                            InterfaceC21248117ym<?> interfaceC21248117ymLIZIZ3 = c21247917yk.LIZIZ();
                            Intrinsics.checkNotNull(interfaceC21248117ymLIZIZ3, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.internal.ModelMetaForSerialization");
                            C21247517yg c21247517ygLIZJ3 = c21247317ye3.LIZJ((InterfaceC21248017yl) interfaceC21248117ymLIZIZ3);
                            Set<String> setKeySet3 = asJsonObject3.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet3, "keySet(...)");
                            map = new HashMap();
                            for (String str4 : setKeySet3) {
                                Intrinsics.checkNotNull(str4);
                                Object objLIZ2 = LIZ(gson, str4, c0a2x);
                                JsonObject asJsonObject4 = asJsonObject3.get(str4).getAsJsonObject();
                                Intrinsics.checkNotNullExpressionValue(asJsonObject4, "getAsJsonObject(...)");
                                Pair pair3 = TuplesKt.to(objLIZ2, new FlexDataNode(gson, asJsonObject4, c21247517ygLIZJ3));
                                map.put(pair3.getFirst(), pair3.getSecond());
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("unsupported value type: ");
                            sb2.append(obj4);
                            String strRelease2 = StringBuilderCache.release(sb2);
                            strRelease2.toString();
                            throw new IllegalStateException(strRelease2);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    fieldValues$lib_modelx.LIZLLL(i, map);
                }
            }
        }
    }

    public static void LIZJ(C1643250skq c1643250skq, final int i, InterfaceC263170ACy interfaceC263170ACy, Object obj) {
        if (interfaceC263170ACy instanceof C0A2X) {
            if (Intrinsics.areEqual(interfaceC263170ACy, C260390A2g.LIZJ)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                c1643250skq.LIZLLL(i, (String) obj);
                return;
            }
            if (Intrinsics.areEqual(interfaceC263170ACy, C260360A2d.LIZJ)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                final boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (c1643250skq.LIZ && !zBooleanValue) {
                    return;
                }
                ((ArrayList) c1643250skq.LIZIZ).add(new AbstractC21251817zN(i, zBooleanValue) { // from class: X.17zJ
                    public final boolean LIZIZ;

                    @Override // X.AbstractC21251817zN
                    public final int LIZIZ() {
                        return 1;
                    }

                    @Override // X.AbstractC21251817zN
                    public final int LIZJ() {
                        return 0;
                    }

                    @Override // X.AbstractC21251817zN
                    public final void LIZ(C21137017gr writer) {
                        Intrinsics.checkNotNullParameter(writer, "writer");
                        writer.LIZIZ.writeVarint32(this.LIZIZ ? 1 : 0);
                    }

                    {
                        this.LIZIZ = zBooleanValue;
                    }
                });
                return;
            }
            if (Intrinsics.areEqual(interfaceC263170ACy, C0A2Z.LIZJ)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                final long jLongValue = ((Long) obj).longValue();
                if (c1643250skq.LIZ && jLongValue == 0) {
                    return;
                }
                ((ArrayList) c1643250skq.LIZIZ).add(new AbstractC21251817zN(i, jLongValue) { // from class: X.17zK
                    public final long LIZIZ;
                    public final int LIZJ;

                    @Override // X.AbstractC21251817zN
                    public final int LIZJ() {
                        return 0;
                    }

                    @Override // X.AbstractC21251817zN
                    public final int LIZIZ() {
                        return this.LIZJ;
                    }

                    @Override // X.AbstractC21251817zN
                    public final void LIZ(C21137017gr writer) {
                        Intrinsics.checkNotNullParameter(writer, "writer");
                        writer.LIZIZ.writeVarint64(this.LIZIZ);
                    }

                    {
                        int i2;
                        this.LIZIZ = jLongValue;
                        if (((-128) & jLongValue) == 0) {
                            i2 = 1;
                        } else if (((-16384) & jLongValue) == 0) {
                            i2 = 2;
                        } else if (((-2097152) & jLongValue) == 0) {
                            i2 = 3;
                        } else if (((-268435456) & jLongValue) == 0) {
                            i2 = 4;
                        } else if (((-34359738368L) & jLongValue) == 0) {
                            i2 = 5;
                        } else if (((-4398046511104L) & jLongValue) == 0) {
                            i2 = 6;
                        } else if (((-562949953421312L) & jLongValue) == 0) {
                            i2 = 7;
                        } else if (((-72057594037927936L) & jLongValue) == 0) {
                            i2 = 8;
                        } else if ((jLongValue & Long.MIN_VALUE) == 0) {
                            i2 = 9;
                        } else {
                            i2 = 10;
                        }
                        this.LIZJ = i2;
                    }
                });
                return;
            }
            if (Intrinsics.areEqual(interfaceC263170ACy, C260330A2a.LIZJ)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                c1643250skq.LIZJ(((Integer) obj).intValue(), i);
                return;
            }
            if (Intrinsics.areEqual(interfaceC263170ACy, C260380A2f.LIZJ)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                final float fFloatValue = ((Float) obj).floatValue();
                if (c1643250skq.LIZ && fFloatValue == 0.0f) {
                    return;
                }
                ((ArrayList) c1643250skq.LIZIZ).add(new AbstractC21251817zN(i, fFloatValue) { // from class: X.17zI
                    public final float LIZIZ;

                    @Override // X.AbstractC21251817zN
                    public final int LIZIZ() {
                        return 4;
                    }

                    @Override // X.AbstractC21251817zN
                    public final int LIZJ() {
                        return 5;
                    }

                    @Override // X.AbstractC21251817zN
                    public final void LIZ(C21137017gr writer) {
                        Intrinsics.checkNotNullParameter(writer, "writer");
                        writer.LIZIZ.writeFixed32(Float.floatToIntBits(this.LIZIZ));
                    }

                    {
                        this.LIZIZ = fFloatValue;
                    }
                });
                return;
            }
            if (Intrinsics.areEqual(interfaceC263170ACy, C260370A2e.LIZJ)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Double");
                final double dDoubleValue = ((Double) obj).doubleValue();
                if (c1643250skq.LIZ && dDoubleValue == 0.0d) {
                    return;
                }
                ((ArrayList) c1643250skq.LIZIZ).add(new AbstractC21251817zN(i, dDoubleValue) { // from class: X.17zH
                    public final double LIZIZ;

                    @Override // X.AbstractC21251817zN
                    public final int LIZIZ() {
                        return 8;
                    }

                    @Override // X.AbstractC21251817zN
                    public final int LIZJ() {
                        return 1;
                    }

                    @Override // X.AbstractC21251817zN
                    public final void LIZ(C21137017gr writer) {
                        Intrinsics.checkNotNullParameter(writer, "writer");
                        writer.LIZIZ.writeFixed64(Double.doubleToLongBits(this.LIZIZ));
                    }

                    {
                        this.LIZIZ = dDoubleValue;
                    }
                });
                return;
            }
            if (Intrinsics.areEqual(interfaceC263170ACy, C0A2Y.LIZJ)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
                c1643250skq.LIZIZ(i, (byte[]) obj);
                return;
            } else {
                if (interfaceC263170ACy instanceof C260340A2b) {
                    Object obj2 = FlexModelInternalProcessor.LIZ;
                    InterfaceC21250017z5 interfaceC21250017z5LJ = FlexModelInternalProcessor.LJ((C260340A2b) interfaceC263170ACy);
                    Intrinsics.checkNotNull(interfaceC21250017z5LJ, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.CustomPrimitiveHandler<kotlin.Any>");
                    interfaceC21250017z5LJ.LIZIZ(c1643250skq, i, obj);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        if (interfaceC263170ACy instanceof C21247617yh) {
            C1643250skq c1643250skq2 = new C1643250skq(c1643250skq.LIZ);
            C21247217yd.LIZ(obj).LIZLLL(c1643250skq2, obj);
            C21251717zM c21251717zMLIZ = c1643250skq2.LIZ(i);
            if (c1643250skq.LIZ && !c21251717zMLIZ.LIZLLL()) {
                return;
            }
            ((ArrayList) c1643250skq.LIZIZ).add(c21251717zMLIZ);
            return;
        }
        if (interfaceC263170ACy instanceof C1607280rop) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                LIZJ(c1643250skq, i, ((C1607280rop) interfaceC263170ACy).LIZ, it.next());
            }
            return;
        }
        if (interfaceC263170ACy instanceof C1607300ror) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                C1643250skq c1643250skq3 = new C1643250skq(c1643250skq.LIZ);
                C1607300ror c1607300ror = (C1607300ror) interfaceC263170ACy;
                LIZJ(c1643250skq3, 1, c1607300ror.LIZ, key);
                LIZJ(c1643250skq3, 2, c1607300ror.LIZIZ, value);
                C21251717zM c21251717zMLIZ2 = c1643250skq3.LIZ(i);
                if (!c1643250skq.LIZ || c21251717zMLIZ2.LIZLLL()) {
                    ((ArrayList) c1643250skq.LIZIZ).add(c21251717zMLIZ2);
                }
            }
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
