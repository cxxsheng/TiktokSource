package com.ss.android.ugc.aweme.miniluna.util;

import X.C19813712Xk;
import X.C2199881AwZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.miniluna.idl.media.LyricsLanguageTypeAdapter;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.type.NetLyricTypeAdapter;
import com.ss.android.ugc.aweme.miniluna.idl.type.NetMediaTypeAdapter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class JSONUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JSONUtil$gson$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.miniluna.util.JSONUtil$gson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            Lazy lazy = JSONUtil.LIZ;
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
            Iterator<Function1<GsonBuilder, Unit>> it = JSONUtil.LIZJ.iterator();
            while (it.hasNext()) {
                Function1<GsonBuilder, Unit> next = it.next();
                Intrinsics.checkNotNull(gsonBuilder);
                next.invoke(gsonBuilder);
            }
            Map<Type, Object> map = JSONUtil.LIZIZ;
            map.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(NetMediaType.class, new NetMediaTypeAdapter()), TuplesKt.to(NetLyricType.class, new NetLyricTypeAdapter()), TuplesKt.to(NetLyricsLanguage.class, new LyricsLanguageTypeAdapter())));
            for (Type type : ((LinkedHashMap) map).keySet()) {
                gsonBuilder.registerTypeAdapter(type, ((LinkedHashMap) JSONUtil.LIZIZ).get(type));
                IGetModelCheckerTypeAdapterFactoryService iGetModelCheckerTypeAdapterFactoryService = (IGetModelCheckerTypeAdapterFactoryService) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IGetModelCheckerTypeAdapterFactoryService.class));
                if (iGetModelCheckerTypeAdapterFactoryService != null) {
                    gsonBuilder.registerTypeAdapterFactory(iGetModelCheckerTypeAdapterFactoryService.LIZ());
                }
            }
            Gson gsonCreate = gsonBuilder.create();
            Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
            return gsonCreate;
        }
    });
    public static final Map<Type, Object> LIZIZ = new LinkedHashMap();
    public static final ArrayList<Function1<GsonBuilder, Unit>> LIZJ = new ArrayList<>();

    public static Gson LIZIZ() {
        return (Gson) LIZ.getValue();
    }

    public static Object LIZ(String jsonString, Class classOfT) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        try {
            return LIZIZ().fromJson(jsonString, classOfT);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.uti.jso6", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            C19813712Xk c19813712Xk = C19813712Xk.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSONUtil#fromJson: class fail, class:");
            sb.append(classOfT);
            sb.append(", data:");
            sb.append(jsonString);
            c19813712Xk.LIZIZ(StringBuilderCache.release(sb), null, th);
            EnsureManager.ensureNotReachHere(th);
            return null;
        }
    }

    public static String LIZJ(Object src, String from) {
        String json;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            json = LIZIZ().toJson(src);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.uti.jso6", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toJson failed,  src: ");
            sb.append(src.getClass().getName());
            sb.append(", from: ");
            sb.append(from);
            String strRelease = StringBuilderCache.release(sb);
            C19813712Xk.LIZIZ.LIZIZ("JSONUtil#toJson", null, th);
            EnsureManager.ensureNotReachHere(th, strRelease);
        }
        if (json == null) {
            return "";
        }
        return json;
    }
}
