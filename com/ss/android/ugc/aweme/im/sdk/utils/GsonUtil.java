package com.ss.android.ugc.aweme.im.sdk.utils;

import X.AbstractC1860890yPs;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.EnumTypeAdapterFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.sdk.abtest.EmptyStringDefaultZeroSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.utils.gson.BooleanDefaultFalseAdapter;
import com.ss.android.ugc.aweme.im.sdk.utils.gson.IntegerDefaultZeroAdater;
import com.ss.android.ugc.aweme.im.sdk.utils.gson.JSONObjectAdapter;
import com.ss.android.ugc.aweme.im.sdk.utils.gson.LongDefaultZeroAdapter;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class GsonUtil {
    public static final GsonUtil LIZ = new GsonUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((GsonUtil$gson$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil$gson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            GsonUtil.LIZ.getClass();
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapterFactory(new EnumTypeAdapterFactory());
            Class cls = Boolean.TYPE;
            gsonBuilder.registerTypeAdapter(cls, new BooleanDefaultFalseAdapter());
            gsonBuilder.registerTypeAdapter(cls, new BooleanDefaultFalseAdapter());
            gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDefaultZeroAdater());
            gsonBuilder.registerTypeAdapter(JSONObject.class, new JSONObjectAdapter());
            gsonBuilder.registerTypeAdapter(new TypeToken<List<AbstractC1860890yPs>>() { // from class: X.02Lm
            }.getType(), new ContentState.DescriptionSpanDeserializer());
            if (((Boolean) EmptyStringDefaultZeroSettings.LIZ.getValue()).booleanValue()) {
                gsonBuilder.registerTypeAdapter(Long.TYPE, new LongDefaultZeroAdapter());
            }
            gsonBuilder.registerTypeAdapter(SayHelloContent.class, new SayHelloContent.TrimmingGsonDeserializer());
            Gson gsonCreate = gsonBuilder.create();
            Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
            return gsonCreate;
        }
    });

    public static final Gson LIZJ() {
        return (Gson) LIZIZ.getValue();
    }

    @JvmStatic
    public static final String LJIIIZ(Object obj) {
        LIZ.getClass();
        String json = GsonProtectorUtils.toJson(LIZJ(), obj);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @JvmStatic
    public static final JsonElement LJIIJ(Object obj) {
        LIZ.getClass();
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(LIZJ(), obj);
        Intrinsics.checkNotNullExpressionValue(jsonTree, "toJsonTree(...)");
        return jsonTree;
    }

    @JvmStatic
    public static final String LJIIJJI(Object obj) {
        LIZ.getClass();
        String json = GsonProtectorUtils.toJson(LIZJ(), obj);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @JvmStatic
    public static final String LJIIL(Object obj) {
        try {
            String json = GsonProtectorUtils.toJson(LIZJ(), obj);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.GsonUtil", "toJsonStringSafely", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return "";
        }
    }

    @JvmStatic
    public static final <T> T LIZ(String str, Class<T> cls) {
        LIZ.getClass();
        return (T) GsonProtectorUtils.fromJson(LIZJ(), str, (Class) cls);
    }

    @JvmStatic
    public static final <T> T LIZIZ(String str, Type type) {
        LIZ.getClass();
        return (T) GsonProtectorUtils.fromJson(LIZJ(), str, type);
    }

    @JvmStatic
    public static final <T> T LIZLLL(JsonElement jsonElement, Class<T> cls) {
        LIZ.getClass();
        return (T) GsonProtectorUtils.fromJson(LIZJ(), jsonElement, (Class) cls);
    }

    @JvmStatic
    public static final Object LJ(Class cls, String str) {
        LIZ.getClass();
        return GsonProtectorUtils.fromJson(LIZJ(), str, cls);
    }

    @JvmStatic
    public static final <T> T LJFF(String str, Type type) {
        LIZ.getClass();
        return (T) GsonProtectorUtils.fromJson(LIZJ(), str, type);
    }

    @JvmStatic
    public static final <T> T LJI(JsonElement jsonElement, Class<T> cls) {
        try {
            LIZ.getClass();
            return (T) GsonProtectorUtils.fromJson(LIZJ(), jsonElement, (Class) cls);
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.GsonUtil", "pasaf1", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, true, 4);
            return null;
        }
    }

    @JvmStatic
    public static final Object LJII(Class cls, String str) {
        try {
            LIZ.getClass();
            return GsonProtectorUtils.fromJson(LIZJ(), str, cls);
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.GsonUtil", "pasaf1", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, true, 4);
            return null;
        }
    }

    @JvmStatic
    public static final <T> T LJIIIIZZ(String str, Type type) {
        try {
            LIZ.getClass();
            return (T) GsonProtectorUtils.fromJson(LIZJ(), str, type);
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.GsonUtil", "pasaf1", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, true, 4);
            return null;
        }
    }

    @JvmStatic
    public static final <T> List<T> LJIILIIL(String str, Class<T[]> cls) {
        try {
            LIZ.getClass();
            Object[] objArr = (Object[]) GsonProtectorUtils.fromJson(LIZJ(), str, (Class) cls);
            if (objArr == null) {
                return new ArrayList();
            }
            return new ArrayList(Arrays.asList(Arrays.copyOf(objArr, objArr.length)));
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.GsonUtil", "tli", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, true, 4);
            return null;
        }
    }
}
