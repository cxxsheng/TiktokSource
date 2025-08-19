package com.ss.android.ugc.aweme.lancet;

import X.C1258540ikL;
import X.C1258550ikM;
import X.C1258570ikO;
import X.C1275460jBd;
import X.C1277060jED;
import X.C1290710jaE;
import X.C1290730jaG;
import android.util.LruCache;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.common.sonic.SonicJsonParser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.GsonCacheHelper;
import com.google.gson.GsonUtil;
import com.google.gson.InstanceCreator;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.UnsafeAllocator;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.OptReflectiveTypeAdapterFactoryV2;
import com.google.gson.internal.bind.OptTypeAdapterRuntimeTypeWrapper;
import com.google.gson.internal.bind.PatchReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.GsonInnerOptAB;
import com.ss.android.ugc.aweme.experiment.GsonOptV2AB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectiveCacheOptAB;
import com.ss.android.ugc.aweme.experiment.SonicGsonLenOpt;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import com.ss.android.ugc.aweme.lancet.gson.OptAppendableWriter;
import com.ss.android.ugc.aweme.lancet.gson.sonic.SonicGsonOpt;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class GsonOptLancet {
    public static boolean isOpenMonitor;
    public static Method sAllocateInstance;
    public static Method sBeforeValueMethod;
    public static Method sGetConstructorIdMethod;
    public static Gson sGlobalGson;
    public static volatile boolean sIsObjectTypeAdapterOpt;
    public static volatile boolean sIsOpenNormalOpt;
    public static Method sNewInstanceClassMethod;
    public static Method sNewInstanceIntMethod;
    public static Method sPeekStackMethod;
    public static Method sPushMethod;
    public static Method sSkipQuotedValueMethod;
    public static Method sSkipUnquotedValueMethod;
    public static Object sUnsafe;
    public static Method sWriteDeferredNameMethod;

    public static class SonicThrowRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final RuntimeException e;

        @Override // java.lang.Runnable
        public void run() {
            throw this.e;
        }

        public SonicThrowRunnable(RuntimeException runtimeException) {
            this.e = runtimeException;
        }
    }

    public static UnsafeAllocator create() {
        if (C1258570ikO.LIZ == 1) {
            return createOpt();
        }
        return (UnsafeAllocator) Origin.call();
    }

    public static void initUnsafe() {
        if (sUnsafe == null || sAllocateInstance == null) {
            synchronized (GsonOptLancet.class) {
                if (sUnsafe == null || sAllocateInstance == null) {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Unsafe");
                    Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(null);
                    Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("allocateInstance", Class.class);
                    sUnsafe = obj;
                    sAllocateInstance = method;
                }
            }
        }
    }

    public boolean getAsBoolean() {
        if (!sIsOpenNormalOpt) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        Object field = This.getField("value");
        if (field instanceof Boolean) {
            return ((Boolean) field).booleanValue();
        }
        if (field instanceof Number) {
            return Boolean.parseBoolean(field.toString());
        }
        return Boolean.parseBoolean((String) field);
    }

    /* renamed from: com.ss.android.ugc.aweme.lancet.GsonOptLancet$5, reason: invalid class name */
    /* loaded from: classes53.dex */
    public static /* synthetic */ class AnonymousClass5 {
        public static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.GsonOptLancet$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.GsonOptLancet$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.la.GsonOptLancet$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.la.GsonOptLancet$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.la.GsonOptLancet$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.la.GsonOptLancet$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public void endObject() {
        if (!GsonOptV2AB.LIZ()) {
            Origin.callVoid();
            return;
        }
        jsonTreeReader_expect((JsonTreeReader) This.get(), JsonToken.END_OBJECT);
        int iIntValue = ((Integer) This.getField("stackSize")).intValue() - 1;
        int i = iIntValue - 1;
        This.putField(Integer.valueOf(i), "stackSize");
        if (i > 0) {
        }
    }

    public void jsonTreeReaderSkipValue() {
        if (!GsonOptV2AB.LIZ()) {
            Origin.callVoid();
            return;
        }
        JsonReader jsonReader = (JsonReader) This.get();
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek == JsonToken.NAME) {
            jsonReader.nextName();
            return;
        }
        if (jsonTokenPeek == JsonToken.END_ARRAY) {
            jsonReader.endArray();
            return;
        }
        if (jsonTokenPeek == JsonToken.END_OBJECT) {
            jsonReader.endObject();
            return;
        }
        if (jsonTokenPeek == JsonToken.END_DOCUMENT) {
            return;
        }
        int iIntValue = ((Integer) This.getField("stackSize")).intValue() - 1;
        This.putField(Integer.valueOf(iIntValue), "stackSize");
        if (iIntValue <= 0) {
            return;
        }
    }

    static {
        int i = GsonInnerOptAB.LIZ;
        sIsOpenNormalOpt = ((Boolean) GsonInnerOptAB.LJI.getValue()).booleanValue();
        sIsObjectTypeAdapterOpt = ((Boolean) GsonInnerOptAB.LJIIIIZZ.getValue()).booleanValue();
        try {
            Method declaredMethod = JsonTreeReader.class.getDeclaredMethod("peekStack", new Class[0]);
            sPeekStackMethod = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = JsonWriter.class.getDeclaredMethod("writeDeferredName", new Class[0]);
            sWriteDeferredNameMethod = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = JsonWriter.class.getDeclaredMethod("beforeValue", new Class[0]);
            sBeforeValueMethod = declaredMethod3;
            declaredMethod3.setAccessible(true);
            Method declaredMethod4 = JsonReader.class.getDeclaredMethod("push", Integer.TYPE);
            sPushMethod = declaredMethod4;
            declaredMethod4.setAccessible(true);
            Method declaredMethod5 = JsonReader.class.getDeclaredMethod("skipUnquotedValue", new Class[0]);
            sSkipUnquotedValueMethod = declaredMethod5;
            declaredMethod5.setAccessible(true);
            Method declaredMethod6 = JsonReader.class.getDeclaredMethod("skipQuotedValue", Character.TYPE);
            sSkipQuotedValueMethod = declaredMethod6;
            declaredMethod6.setAccessible(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.gso1", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        boolean z = C1275460jBd.LIZ;
        isOpenMonitor = C1275460jBd.LIZ;
    }

    public static UnsafeAllocator createOpt() throws NoSuchMethodException, SecurityException {
        try {
            initUnsafe();
            return new UnsafeAllocator() { // from class: com.ss.android.ugc.aweme.lancet.GsonOptLancet.1
                @Override // com.google.gson.internal.UnsafeAllocator
                public <T> T newInstance(Class<T> cls) {
                    GsonOptLancet.assertInstantiable(cls);
                    return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GsonOptLancet.sAllocateInstance, GsonOptLancet.sUnsafe, new Object[]{cls});
                }
            };
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.gso1", "createOpt", "java/lang/Exception", ProfileManager.VERSION);
            try {
                Method declaredMethod = sGetConstructorIdMethod;
                if (declaredMethod == null) {
                    declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    sGetConstructorIdMethod = declaredMethod;
                }
                final int iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{Object.class})).intValue();
                final Method declaredMethod2 = sNewInstanceIntMethod;
                if (declaredMethod2 == null) {
                    declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    sNewInstanceIntMethod = declaredMethod2;
                }
                return new UnsafeAllocator() { // from class: com.ss.android.ugc.aweme.lancet.GsonOptLancet.2
                    @Override // com.google.gson.internal.UnsafeAllocator
                    public <T> T newInstance(Class<T> cls) {
                        GsonOptLancet.assertInstantiable(cls);
                        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, null, new Object[]{cls, Integer.valueOf(iIntValue)});
                    }
                };
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.gso1", "createOpt", "java/lang/Exception", ProfileManager.VERSION);
                try {
                    final Method declaredMethod3 = sNewInstanceClassMethod;
                    if (declaredMethod3 == null) {
                        declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                        declaredMethod3.setAccessible(true);
                        sNewInstanceClassMethod = declaredMethod3;
                    }
                    return new UnsafeAllocator() { // from class: com.ss.android.ugc.aweme.lancet.GsonOptLancet.3
                        @Override // com.google.gson.internal.UnsafeAllocator
                        public <T> T newInstance(Class<T> cls) {
                            GsonOptLancet.assertInstantiable(cls);
                            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod3, null, new Object[]{cls, Object.class});
                        }
                    };
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.la.gso1", "createOpt", "java/lang/Exception", ProfileManager.VERSION);
                    return new UnsafeAllocator() { // from class: com.ss.android.ugc.aweme.lancet.GsonOptLancet.4
                        @Override // com.google.gson.internal.UnsafeAllocator
                        public <T> T newInstance(Class<T> cls) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Cannot allocate ");
                            sb.append(cls);
                            throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                        }
                    };
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void JsonReaderSkipValue() {
        if (sPushMethod != null && sSkipQuotedValueMethod != null && sSkipUnquotedValueMethod != null && GsonOptV2AB.LIZ()) {
            JsonReader jsonReader = (JsonReader) This.get();
            int iIntValue = ((Integer) This.getField("stackSize")).intValue();
            int i = 0;
            do {
                try {
                    int iIntValue2 = ((Integer) This.getField("peeked")).intValue();
                    if (iIntValue2 == 0) {
                        jsonReader.peek();
                        iIntValue2 = ((Integer) This.getField("peeked")).intValue();
                    }
                    switch (iIntValue2) {
                        case 1:
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sPushMethod, jsonReader, new Object[]{3});
                            iIntValue = ((Integer) This.getField("stackSize")).intValue();
                            i++;
                            This.putField(0, "peeked");
                            break;
                        case 2:
                            if (i == 0) {
                            }
                            iIntValue--;
                            This.putField(Integer.valueOf(iIntValue), "stackSize");
                            break;
                        case 3:
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sPushMethod, jsonReader, new Object[]{1});
                            iIntValue = ((Integer) This.getField("stackSize")).intValue();
                            i++;
                            This.putField(0, "peeked");
                            break;
                        case 4:
                            iIntValue--;
                            This.putField(Integer.valueOf(iIntValue), "stackSize");
                            break;
                        case 5:
                        case 6:
                        case 7:
                        case 11:
                        case 15:
                        default:
                            This.putField(0, "peeked");
                            break;
                        case 8:
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSkipQuotedValueMethod, jsonReader, new Object[]{'\''});
                            This.putField(0, "peeked");
                            break;
                        case 9:
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSkipQuotedValueMethod, jsonReader, new Object[]{'\"'});
                            This.putField(0, "peeked");
                            break;
                        case 10:
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSkipUnquotedValueMethod, jsonReader, new Object[0]);
                            This.putField(0, "peeked");
                            break;
                        case 12:
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSkipQuotedValueMethod, jsonReader, new Object[]{'\''});
                            if (i == 0) {
                            }
                            This.putField(0, "peeked");
                            break;
                        case 13:
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSkipQuotedValueMethod, jsonReader, new Object[]{'\"'});
                            if (i == 0) {
                            }
                            This.putField(0, "peeked");
                            break;
                        case 14:
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSkipUnquotedValueMethod, jsonReader, new Object[0]);
                            if (i == 0) {
                            }
                            This.putField(0, "peeked");
                            break;
                        case 16:
                            This.putField(Integer.valueOf(((Integer) This.getField("pos")).intValue() + ((Integer) This.getField("peekedNumberLength")).intValue()), "pos");
                            This.putField(0, "peeked");
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            return;
                    }
                    i--;
                    This.putField(0, "peeked");
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.gso1", "JsonReaderSkipValue", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    Origin.callVoid();
                    return;
                }
            } while (i > 0);
            return;
        }
        Origin.callVoid();
    }

    public <T> ObjectConstructor<T> newDefaultConstructor(Class<? super T> cls) {
        if ((C1258550ikM.LIZ & 1) == 1 && Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        return (ObjectConstructor) Origin.call();
    }

    public Object read2(JsonReader jsonReader) {
        if (This.get() == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
        }
        return Origin.callThrowOne();
    }

    public static boolean alwaysCreatesValidJsonNumber(Class<? extends Number> cls) {
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            return false;
        }
        return true;
    }

    public static Writer writerForAppendable(Appendable appendable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Writer) Origin.call();
        }
        if (!sIsOpenNormalOpt) {
            return (Writer) Origin.call();
        }
        if (appendable instanceof Writer) {
            return (Writer) appendable;
        }
        return new OptAppendableWriter(appendable);
    }

    public JsonReader newJsonReader(Reader reader) {
        if (C1290710jaE.LIZ && C1290710jaE.LIZIZ.get() > 0 && Boolean.TRUE.equals(C1290710jaE.LIZJ.get())) {
            Gson gson = (Gson) This.get();
            C1290730jaG c1290730jaG = new C1290730jaG(reader);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(c1290730jaG, GsonUtil.readLenient(gson));
            return c1290730jaG;
        }
        return (JsonReader) Origin.call();
    }

    public static JsonElement JsonTreeReader_nextJsonElement(JsonTreeReader jsonTreeReader) {
        JsonToken jsonTokenPeek = jsonTreeReader.peek();
        if (jsonTokenPeek != JsonToken.NAME && jsonTokenPeek != JsonToken.END_ARRAY && jsonTokenPeek != JsonToken.END_OBJECT && jsonTokenPeek != JsonToken.END_DOCUMENT) {
            try {
                JsonElement jsonElement = (JsonElement) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sPeekStackMethod, jsonTreeReader, new Object[0]);
                jsonTreeReader.skipValue();
                return jsonElement;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.gso1", "jso3nex1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        throw new IllegalStateException("Unexpected " + jsonTokenPeek + " when reading a JsonElement.");
    }

    public static void assertInstantiable(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (!Modifier.isInterface(modifiers)) {
            if (!Modifier.isAbstract(modifiers)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Abstract class can't be instantiated! Class name: ");
            sb.append(cls.getName());
            throw new UnsupportedOperationException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Interface can't be instantiated! Interface name: ");
        sb2.append(cls.getName());
        throw new UnsupportedOperationException(StringBuilderCache.release(sb2));
    }

    public JsonWriter JsonWriter_value(Number number) throws IOException {
        JsonWriter jsonWriter = (JsonWriter) This.get();
        if (!jsonWriter.isLenient() && number != null && sWriteDeferredNameMethod != null && sBeforeValueMethod != null && C1258540ikL.LIZ == 1 && alwaysCreatesValidJsonNumber(number.getClass())) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sWriteDeferredNameMethod, jsonWriter, new Object[0]);
                String string = number.toString();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sBeforeValueMethod, jsonWriter, new Object[0]);
                ((Writer) This.getField("out")).append((CharSequence) string);
                return jsonWriter;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.gso1", "JsonWriter_value", "java/lang/Exception", ProfileManager.VERSION);
                return jsonWriter;
            }
        }
        return (JsonWriter) Origin.call();
    }

    public Object read(JsonReader jsonReader) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return Origin.call();
        }
        if (!sIsOpenNormalOpt) {
            return Origin.call();
        }
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(((TypeAdapter) This.getField("componentTypeAdapter")).com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader));
        }
        jsonReader.endArray();
        int size = arrayList.size();
        Class cls = (Class) This.getField("componentType");
        if (cls.isPrimitive()) {
            Object objNewInstance = Array.newInstance((Class<?>) cls, size);
            for (int i = 0; i < size; i++) {
                Array.set(objNewInstance, i, arrayList.get(i));
            }
            return objNewInstance;
        }
        return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
    }

    public Object readObject(JsonReader jsonReader) {
        String strNextName;
        boolean z;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return Origin.call();
        }
        if (!sIsObjectTypeAdapterOpt) {
            return Origin.call();
        }
        JsonToken jsonTokenPeek = jsonReader.peek();
        Object objTryBeginNesting = tryBeginNesting(jsonReader, jsonTokenPeek);
        if (objTryBeginNesting == null) {
            return readTerminal(jsonReader, jsonTokenPeek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jsonReader.hasNext()) {
                if (objTryBeginNesting instanceof Map) {
                    strNextName = jsonReader.nextName();
                } else {
                    strNextName = null;
                }
                JsonToken jsonTokenPeek2 = jsonReader.peek();
                Object objTryBeginNesting2 = tryBeginNesting(jsonReader, jsonTokenPeek2);
                if (objTryBeginNesting2 != null) {
                    z = true;
                } else {
                    z = false;
                    objTryBeginNesting2 = readTerminal(jsonReader, jsonTokenPeek2);
                }
                if (objTryBeginNesting instanceof List) {
                    ((List) objTryBeginNesting).add(objTryBeginNesting2);
                } else {
                    ((Map) objTryBeginNesting).put(strNextName, objTryBeginNesting2);
                }
                if (z) {
                    arrayDeque.addLast(objTryBeginNesting);
                    objTryBeginNesting = objTryBeginNesting2;
                }
            } else {
                if (objTryBeginNesting instanceof List) {
                    jsonReader.endArray();
                } else {
                    jsonReader.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return objTryBeginNesting;
                }
                objTryBeginNesting = arrayDeque.removeLast();
            }
        }
    }

    public JsonElement readJsonElement(JsonReader jsonReader) {
        String strNextName;
        boolean z;
        JsonElement jsonElementJsonTreeReader_nextJsonElement;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (JsonElement) Origin.call();
        }
        if (!sIsObjectTypeAdapterOpt) {
            return (JsonElement) Origin.call();
        }
        if ((jsonReader instanceof JsonTreeReader) && sPeekStackMethod != null && (jsonElementJsonTreeReader_nextJsonElement = JsonTreeReader_nextJsonElement((JsonTreeReader) jsonReader)) != null) {
            return jsonElementJsonTreeReader_nextJsonElement;
        }
        JsonToken jsonTokenPeek = jsonReader.peek();
        JsonElement jsonElementJsonElement_tryBeginNesting = JsonElement_tryBeginNesting(jsonReader, jsonTokenPeek);
        if (jsonElementJsonElement_tryBeginNesting == null) {
            return JsonElement_readTerminal(jsonReader, jsonTokenPeek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jsonReader.hasNext()) {
                if (jsonElementJsonElement_tryBeginNesting instanceof JsonObject) {
                    strNextName = jsonReader.nextName();
                } else {
                    strNextName = null;
                }
                JsonToken jsonTokenPeek2 = jsonReader.peek();
                JsonElement jsonElementJsonElement_tryBeginNesting2 = JsonElement_tryBeginNesting(jsonReader, jsonTokenPeek2);
                if (jsonElementJsonElement_tryBeginNesting2 != null) {
                    z = true;
                } else {
                    z = false;
                    jsonElementJsonElement_tryBeginNesting2 = JsonElement_readTerminal(jsonReader, jsonTokenPeek2);
                }
                if (jsonElementJsonElement_tryBeginNesting instanceof JsonArray) {
                    ((JsonArray) jsonElementJsonElement_tryBeginNesting).add(jsonElementJsonElement_tryBeginNesting2);
                } else {
                    ((JsonObject) jsonElementJsonElement_tryBeginNesting).add(strNextName, jsonElementJsonElement_tryBeginNesting2);
                }
                if (z) {
                    arrayDeque.addLast(jsonElementJsonElement_tryBeginNesting);
                    jsonElementJsonElement_tryBeginNesting = jsonElementJsonElement_tryBeginNesting2;
                }
            } else {
                if (jsonElementJsonElement_tryBeginNesting instanceof JsonArray) {
                    jsonReader.endArray();
                } else {
                    jsonReader.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return jsonElementJsonElement_tryBeginNesting;
                }
                jsonElementJsonElement_tryBeginNesting = (JsonElement) arrayDeque.removeLast();
            }
        }
    }

    public <T> TypeAdapter<T> getAdapter(TypeToken<T> typeToken) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (TypeAdapter) Origin.call();
        }
        if (GsonReflectExperiment.INSTANCE.isEnable(1)) {
            Gson gson = (Gson) This.get();
            Gson gson2 = (Gson) This.getField("invokeProxy");
            if (gson2 == null) {
                if (isDefaultConfig((Excluder) This.getField("excluder"), (FieldNamingStrategy) This.getField("fieldNamingStrategy"), (Map) This.getField("instanceCreators"), ((Boolean) This.getField("serializeNulls")).booleanValue(), ((Boolean) This.getField("complexMapKeySerialization")).booleanValue(), ((Boolean) This.getField("generateNonExecutableJson")).booleanValue(), ((Boolean) This.getField("htmlSafe")).booleanValue(), ((Boolean) This.getField("prettyPrinting")).booleanValue(), ((Boolean) This.getField("lenient")).booleanValue(), ((Boolean) This.getField("serializeSpecialFloatingPointValues")).booleanValue(), (LongSerializationPolicy) This.getField("longSerializationPolicy"), (String) This.getField("datePattern"), ((Integer) This.getField("dateStyle")).intValue(), ((Integer) This.getField("timeStyle")).intValue(), (List) This.getField("builderFactories"), (List) This.getField("builderHierarchyFactories"))) {
                    if (sGlobalGson == null) {
                        sGlobalGson = (Gson) This.get();
                    }
                    gson2 = sGlobalGson;
                } else {
                    gson2 = gson;
                }
                This.putField(gson2, "invokeProxy");
            }
            if (gson2 != gson) {
                return gson2.getAdapter(typeToken);
            }
        }
        int i = C1277060jED.LIZ;
        if (i > 0) {
            LruCache lruCache = (LruCache) This.getField("typeAdapterLruCache");
            if (lruCache == null) {
                synchronized (This.get()) {
                    lruCache = (LruCache) This.getField("typeAdapterLruCache");
                    if (lruCache == null) {
                        lruCache = new LruCache(i);
                        This.putField(lruCache, "typeAdapterLruCache");
                    }
                }
            }
            return GsonCacheHelper.getAdapter(typeToken, (Gson) This.get(), This.getField("calls"), (List) This.getField("factories"), lruCache);
        }
        return (TypeAdapter) Origin.call();
    }

    public static void throwError(Class cls, String str) {
        ThreadUtils.runOnUiThread(new SonicThrowRunnable(new SonicGsonException(cls, str, new RuntimeException())));
    }

    public <T> void write(JsonWriter jsonWriter, T t2) {
        OptTypeAdapterRuntimeTypeWrapper.write((Gson) This.getField("context"), (TypeAdapter) This.getField("delegate"), (Type) This.getField("type"), jsonWriter, t2);
    }

    public static JsonElement JsonElement_tryBeginNesting(JsonReader jsonReader, JsonToken jsonToken) {
        int i = AnonymousClass5.$SwitchMap$com$google$gson$stream$JsonToken[jsonToken.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            jsonReader.beginObject();
            return new JsonObject();
        }
        jsonReader.beginArray();
        return new JsonArray();
    }

    public static void jsonTreeReader_expect(JsonTreeReader jsonTreeReader, JsonToken jsonToken) {
        if (jsonTreeReader.peek() == jsonToken) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected ");
        sb.append(jsonToken);
        sb.append(" but was ");
        sb.append(jsonTreeReader.peek());
        sb.append(" at path ");
        sb.append(jsonTreeReader.getPath());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static Object tryBeginNesting(JsonReader jsonReader, JsonToken jsonToken) {
        int i = AnonymousClass5.$SwitchMap$com$google$gson$stream$JsonToken[jsonToken.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            jsonReader.beginObject();
            return new LinkedTreeMap();
        }
        jsonReader.beginArray();
        return new ArrayList();
    }

    public <T> T fromJson(JsonReader jsonReader, Type type) {
        long jCurrentTimeMillis;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (T) Origin.call();
        }
        if (isOpenMonitor) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        try {
            GsonReflectExperiment gsonReflectExperiment = GsonReflectExperiment.INSTANCE;
            gsonReflectExperiment.openDemandTypeAdapter();
            T t2 = (T) Origin.call();
            if (isOpenMonitor) {
                GsonMonitorHelper.reportCostIfNeeded(type, jCurrentTimeMillis, "main_gson_from_json");
            }
            gsonReflectExperiment.closeDemandTypeAdapter();
            return t2;
        } catch (Throwable th) {
            GsonReflectExperiment.INSTANCE.closeDemandTypeAdapter();
            throw th;
        }
    }

    public void toJson(JsonElement jsonElement, JsonWriter jsonWriter) {
        long jCurrentTimeMillis;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (isOpenMonitor) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        Origin.callVoid();
        if (isOpenMonitor) {
            GsonMonitorHelper.reportCostIfNeeded(jsonElement, jCurrentTimeMillis, "main_gson_to_json");
        }
    }

    public static JsonElement JsonElement_readTerminal(JsonReader jsonReader, JsonToken jsonToken) {
        int i = AnonymousClass5.$SwitchMap$com$google$gson$stream$JsonToken[jsonToken.ordinal()];
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i == 6) {
                        jsonReader.nextNull();
                        return JsonNull.INSTANCE;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected token: ");
                    sb.append(jsonToken);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                return new JsonPrimitive(Boolean.valueOf(jsonReader.nextBoolean()));
            }
            return new JsonPrimitive((Number) new LazilyParsedNumber(jsonReader.nextString()));
        }
        return new JsonPrimitive(jsonReader.nextString());
    }

    public static Object readTerminal(JsonReader jsonReader, JsonToken jsonToken) {
        int i = AnonymousClass5.$SwitchMap$com$google$gson$stream$JsonToken[jsonToken.ordinal()];
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i == 6) {
                        jsonReader.nextNull();
                        return null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected token: ");
                    sb.append(jsonToken);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                return Boolean.valueOf(jsonReader.nextBoolean());
            }
            return TypeAdapters.DOUBLE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
        }
        return jsonReader.nextString();
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (TypeAdapter) Origin.call();
        }
        boolean zIsEnable = GsonReflectExperiment.INSTANCE.isEnable(2);
        TypeAdapterFactory patchReflectiveTypeAdapterFactory = (TypeAdapterFactory) This.getField("factoryProxy");
        if (patchReflectiveTypeAdapterFactory == null) {
            Object field = This.getField("constructorConstructor");
            Object field2 = This.getField("fieldNamingPolicy");
            Object field3 = This.getField("excluder");
            Object field4 = This.getField("jsonAdapterFactory");
            boolean zBooleanValue = ((Boolean) GsonReflectiveCacheOptAB.LIZ.getValue()).booleanValue();
            if (zIsEnable) {
                if (zBooleanValue) {
                    patchReflectiveTypeAdapterFactory = new OptReflectiveTypeAdapterFactoryV2(field, field2, field3, field4);
                } else {
                    patchReflectiveTypeAdapterFactory = new OptReflectiveTypeAdapterFactory(field, field2, field3, field4);
                }
            } else {
                patchReflectiveTypeAdapterFactory = new PatchReflectiveTypeAdapterFactory((ConstructorConstructor) field, (FieldNamingStrategy) field2, (Excluder) field3, (JsonAdapterAnnotationTypeAdapterFactory) field4);
            }
            This.putField(patchReflectiveTypeAdapterFactory, "factoryProxy");
        }
        return patchReflectiveTypeAdapterFactory.create(gson, typeToken);
    }

    public <T> T fromJson(String str, Class<T> cls) {
        T t2;
        if (SonicGsonOpt.Companion.getSonicEnable() && str != null && str.length() > ((Number) SonicGsonLenOpt.LIZ.getValue()).intValue() && ((str.startsWith("{") && str.endsWith("}")) || (str.startsWith("[") && str.endsWith("]")))) {
            try {
                t2 = (T) SonicJsonParser.parseJson((Gson) This.get(), str, cls);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.gso1", "fj", "java/lang/Throwable", ProfileManager.VERSION);
                t2 = null;
            }
            if (t2 != null) {
                return t2;
            }
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (T) Origin.call();
        }
        return (T) Origin.call();
    }

    public static class SonicGsonException extends RuntimeException {
        /* JADX WARN: Illegal instructions before constructor call */
        public SonicGsonException(Class cls, String str, Throwable th) {
            boolean z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cls);
            sb.append(" isNull:");
            if (str == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" ");
            sb.append(str);
            super(StringBuilderCache.release(sb), th);
        }
    }

    public void toJson(Object obj, Type type, JsonWriter jsonWriter) {
        long jCurrentTimeMillis;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (isOpenMonitor) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        try {
            GsonReflectExperiment gsonReflectExperiment = GsonReflectExperiment.INSTANCE;
            gsonReflectExperiment.openDemandTypeAdapter();
            Origin.callVoid();
            if (isOpenMonitor) {
                GsonMonitorHelper.reportCostIfNeeded(obj, jCurrentTimeMillis, "main_gson_to_json");
            }
            gsonReflectExperiment.closeDemandTypeAdapter();
        } catch (Throwable th) {
            GsonReflectExperiment.INSTANCE.closeDemandTypeAdapter();
            throw th;
        }
    }

    public static boolean isDefaultConfig(Excluder excluder, FieldNamingStrategy fieldNamingStrategy, Map<Type, InstanceCreator<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, LongSerializationPolicy longSerializationPolicy, String str, int i, int i2, List<TypeAdapterFactory> list, List<TypeAdapterFactory> list2) {
        if (excluder == Excluder.DEFAULT && fieldNamingStrategy == FieldNamingPolicy.IDENTITY && map.isEmpty() && !z && !z2 && !z3 && z4 && !z5 && !z6 && !z7 && longSerializationPolicy == LongSerializationPolicy.DEFAULT && str == null && i == 2 && i2 == 2 && list.isEmpty() && list2.isEmpty()) {
            return true;
        }
        return false;
    }
}
