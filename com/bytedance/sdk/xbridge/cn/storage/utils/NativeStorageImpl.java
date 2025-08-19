package com.bytedance.sdk.xbridge.cn.storage.utils;

import X.C0N4Q;
import X.C1146850fqC;
import X.C1152170fym;
import X.C2369881Hj5;
import X.InterfaceC525700Kcn;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInjectLogger;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NativeStorageImpl implements InterfaceC525700Kcn {
    public static final Companion LIZJ = new Companion();
    public final Context LIZ;
    public final SharedPreferences LIZIZ;

    public static final class Companion extends C1152170fym<NativeStorageImpl, Context> {
        public Companion() {
            super(AnonymousClass1.INSTANCE);
        }

        /* renamed from: com.bytedance.sdk.xbridge.cn.storage.utils.NativeStorageImpl$Companion$1, reason: invalid class name */
        public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Context, NativeStorageImpl> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1, NativeStorageImpl.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final NativeStorageImpl invoke(Context context) {
                return new NativeStorageImpl(context);
            }
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage
    public final Set<String> getStorageInfo() {
        Map<String, ?> all;
        Set<String> setKeySet;
        SharedPreferences sharedPreferences = this.LIZIZ;
        if (sharedPreferences == null || (all = sharedPreferences.getAll()) == null || (setKeySet = all.keySet()) == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return setKeySet;
    }

    public NativeStorageImpl(Context context) {
        SharedPreferences sharedPreferences;
        this.LIZ = context;
        if (context != null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "xbridge-storage", 0);
        } else {
            sharedPreferences = null;
        }
        this.LIZIZ = sharedPreferences;
    }

    public final SharedPreferences LIZJ(String str) {
        Context context = this.LIZ;
        if (context != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("-xbridge-storage");
            return KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0);
        }
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage
    public final boolean removeStorageItem(String str) {
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        if (str != null && (sharedPreferences = this.LIZIZ) != null && sharedPreferences.contains(str) && (sharedPreferences2 = this.LIZIZ) != null && (editorEdit = sharedPreferences2.edit()) != null && (editorRemove = editorEdit.remove(str)) != null) {
            editorRemove.apply();
            if (Unit.INSTANCE != null) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC525700Kcn
    public final boolean removeBizStorageItem(String biz, String str) {
        SharedPreferences sharedPreferencesLIZJ;
        SharedPreferences sharedPreferencesLIZJ2;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        Intrinsics.checkNotNullParameter(biz, "biz");
        if (str != null && (sharedPreferencesLIZJ = LIZJ(biz)) != null && sharedPreferencesLIZJ.contains(str) && (sharedPreferencesLIZJ2 = LIZJ(biz)) != null && (editorEdit = sharedPreferencesLIZJ2.edit()) != null && (editorRemove = editorEdit.remove(str)) != null) {
            editorRemove.apply();
            if (Unit.INSTANCE != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage
    public final Object getStorageItem(String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        if (str == null || (sharedPreferences = this.LIZIZ) == null || !sharedPreferences.contains(str)) {
            return null;
        }
        String string = sharedPreferences.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Intrinsics.checkNotNull(string);
        return LIZLLL(str, string, str2, str3);
    }

    public static String LJFF(Object obj, String str, String str2) {
        String strLIZIZ;
        new LinkedHashMap();
        if (obj instanceof Boolean) {
            Gson gson = C1146850fqC.LIZ;
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Boolean", obj.toString(), null));
        } else if (obj instanceof Integer) {
            Gson gson2 = C1146850fqC.LIZ;
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Int", obj.toString(), null));
        } else if (obj instanceof Long) {
            Gson gson3 = C1146850fqC.LIZ;
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Long", obj.toString(), null));
        } else if (obj instanceof Double) {
            Gson gson4 = C1146850fqC.LIZ;
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Number", obj.toString(), null));
        } else if (obj instanceof String) {
            Gson gson5 = C1146850fqC.LIZ;
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("String", obj.toString(), null));
        } else if (obj instanceof List) {
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Array", C1146850fqC.LIZIZ(obj), null));
        } else if (obj instanceof Map) {
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Map", C1146850fqC.LIZIZ(obj), null));
        } else {
            strLIZIZ = "";
        }
        if (str == null) {
            str = "unknown";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content:");
        sb.append(strLIZIZ);
        XBridgeInjectLogger.i(str, StringBuilderCache.release(sb), "BridgeProcessing", str2);
        return strLIZIZ;
    }

    @Override // X.InterfaceC525700Kcn
    public final Object LIZ(String biz, String str, String str2, String str3) {
        SharedPreferences sharedPreferencesLIZJ;
        Intrinsics.checkNotNullParameter(biz, "biz");
        if (str == null || (sharedPreferencesLIZJ = LIZJ(biz)) == null || !sharedPreferencesLIZJ.contains(str)) {
            return null;
        }
        String string = sharedPreferencesLIZJ.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Intrinsics.checkNotNull(string);
        return LIZLLL(str, string, str2, str3);
    }

    public static String LJ(long j, Object obj, String str, String str2) {
        String strLIZIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(j);
        new LinkedHashMap();
        if (obj instanceof Boolean) {
            Gson gson = C1146850fqC.LIZ;
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Boolean", obj.toString(), Long.valueOf(jCurrentTimeMillis)));
        } else if (obj instanceof Integer) {
            Gson gson2 = C1146850fqC.LIZ;
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Int", obj.toString(), Long.valueOf(jCurrentTimeMillis)));
        } else if (obj instanceof Long) {
            Gson gson3 = C1146850fqC.LIZ;
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Long", obj.toString(), Long.valueOf(jCurrentTimeMillis)));
        } else if (obj instanceof Double) {
            Gson gson4 = C1146850fqC.LIZ;
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Number", obj.toString(), Long.valueOf(jCurrentTimeMillis)));
        } else if (obj instanceof String) {
            Gson gson5 = C1146850fqC.LIZ;
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("String", obj.toString(), Long.valueOf(jCurrentTimeMillis)));
        } else if (obj instanceof List) {
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Array", C1146850fqC.LIZIZ(obj), Long.valueOf(jCurrentTimeMillis)));
        } else if (obj instanceof Map) {
            strLIZIZ = C1146850fqC.LIZIZ(new C0N4Q("Map", C1146850fqC.LIZIZ(obj), Long.valueOf(jCurrentTimeMillis)));
        } else {
            strLIZIZ = "";
        }
        if (str == null) {
            str = "unknown";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expiredTime:");
        sb.append(jCurrentTimeMillis);
        sb.append("|content:");
        sb.append(strLIZIZ);
        XBridgeInjectLogger.i(str, StringBuilderCache.release(sb), "BridgeProcessing", str2);
        return strLIZIZ;
    }

    public final Object LIZLLL(String str, String str2, String str3, String str4) {
        Object obj;
        Gson gson = C1146850fqC.LIZ;
        C0N4Q c0n4q = (C0N4Q) C1146850fqC.LIZ(str2, C0N4Q.class);
        Long lLIZ = c0n4q.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str3 == null) {
            str3 = "unknown";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expiredTime:");
        if (lLIZ == null) {
            obj = "null";
        } else {
            obj = lLIZ;
        }
        sb.append(obj);
        sb.append("|curTime:");
        sb.append(jCurrentTimeMillis);
        sb.append("|storageVal:");
        sb.append(c0n4q);
        XBridgeInjectLogger.i(str3, StringBuilderCache.release(sb), "BridgeProcessing", str4);
        if (lLIZ != null && jCurrentTimeMillis > lLIZ.longValue()) {
            removeStorageItem(str);
            return null;
        }
        String strLIZJ = c0n4q.LIZJ();
        switch (C2369881Hj5.LIZ[XReadableType.valueOf(c0n4q.LIZIZ()).ordinal()]) {
        }
        return null;
    }

    @Override // X.InterfaceC525700Kcn
    public final boolean LIZIZ(String biz, String str, Object obj, String str2, String str3) {
        SharedPreferences sharedPreferencesLIZJ;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(biz, "biz");
        if (str != null && obj != null && (sharedPreferencesLIZJ = LIZJ(biz)) != null && (editorEdit = sharedPreferencesLIZJ.edit()) != null && (editorPutString = editorEdit.putString(str, LJFF(obj, str2, str3))) != null) {
            editorPutString.apply();
            if (Unit.INSTANCE != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage
    public final boolean setStorageItem(String str, Object obj, Long l, String str2, String str3) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutString2;
        if (str == null || obj == null) {
            return false;
        }
        if (l != null) {
            SharedPreferences sharedPreferences = this.LIZIZ;
            if (sharedPreferences != null && (editorEdit2 = sharedPreferences.edit()) != null && (editorPutString2 = editorEdit2.putString(str, LJ(l.longValue(), obj, str2, str3))) != null) {
                editorPutString2.apply();
                if (Unit.INSTANCE != null) {
                    return true;
                }
            }
            return false;
        }
        SharedPreferences sharedPreferences2 = this.LIZIZ;
        if (sharedPreferences2 != null && (editorEdit = sharedPreferences2.edit()) != null && (editorPutString = editorEdit.putString(str, LJFF(obj, str2, str3))) != null) {
            editorPutString.apply();
            if (Unit.INSTANCE != null) {
                return true;
            }
        }
        return false;
    }
}
