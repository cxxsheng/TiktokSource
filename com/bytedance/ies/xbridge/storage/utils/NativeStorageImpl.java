package com.bytedance.ies.xbridge.storage.utils;

import X.C0KZ7;
import X.C1146710fpy;
import X.C1152150fyk;
import X.C961910b1u;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.ies.xbridge.api.IBizNativeStorage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NativeStorageImpl implements IBizNativeStorage {
    public static final Companion LIZJ = new Companion();
    public final Context LIZ;
    public final SharedPreferences LIZIZ;

    public static final class Companion extends C1152150fyk<NativeStorageImpl, Context> {
        public Companion() {
            super(AnonymousClass1.INSTANCE);
        }

        /* renamed from: com.bytedance.ies.xbridge.storage.utils.NativeStorageImpl$Companion$1, reason: invalid class name */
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

    @Override // com.bytedance.ies.xbridge.api.INativeStorage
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

    public final SharedPreferences LIZ(String str) {
        Context context = this.LIZ;
        if (context != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("-xbridge-storage");
            return KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0);
        }
        return null;
    }

    @Override // com.bytedance.ies.xbridge.api.IBizNativeStorage
    public final Set<String> getBizStorageInfo(String biz) {
        Map<String, ?> all;
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(biz, "biz");
        SharedPreferences sharedPreferencesLIZ = LIZ(biz);
        if (sharedPreferencesLIZ == null || (all = sharedPreferencesLIZ.getAll()) == null || (setKeySet = all.keySet()) == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return setKeySet;
    }

    @Override // com.bytedance.ies.xbridge.api.INativeStorage
    public final Object getStorageItem(String str) {
        SharedPreferences sharedPreferences;
        if (str == null || (sharedPreferences = this.LIZIZ) == null || !sharedPreferences.contains(str)) {
            return null;
        }
        String string = sharedPreferences.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Intrinsics.checkNotNull(string);
        return LIZIZ(string);
    }

    @Override // com.bytedance.ies.xbridge.api.INativeStorage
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

    public final Object LIZIZ(String str) {
        Gson gson = C1146710fpy.LIZ;
        C961910b1u c961910b1u = (C961910b1u) C1146710fpy.LIZ(str, C961910b1u.class);
        String strLIZJ = c961910b1u.LIZJ();
        switch (C0KZ7.LIZ[XReadableType.valueOf(c961910b1u.LIZIZ()).ordinal()]) {
            case 1:
                return Boolean.valueOf(Boolean.parseBoolean(strLIZJ));
            case 2:
                return Integer.valueOf(Integer.parseInt(strLIZJ));
            case 3:
                return Double.valueOf(Double.parseDouble(strLIZJ));
            case 4:
                return strLIZJ;
            case 5:
                return C1146710fpy.LIZ(strLIZJ, List.class);
            case 6:
                return C1146710fpy.LIZ(strLIZJ, Map.class);
            default:
                return null;
        }
    }

    public final String LIZJ(Object obj) {
        new LinkedHashMap();
        if (obj instanceof Boolean) {
            Gson gson = C1146710fpy.LIZ;
            return C1146710fpy.LIZIZ(new C961910b1u("Boolean", obj.toString()));
        }
        if (obj instanceof Integer) {
            Gson gson2 = C1146710fpy.LIZ;
            return C1146710fpy.LIZIZ(new C961910b1u("Int", obj.toString()));
        }
        if (obj instanceof Double) {
            Gson gson3 = C1146710fpy.LIZ;
            return C1146710fpy.LIZIZ(new C961910b1u("Number", obj.toString()));
        }
        if (obj instanceof String) {
            Gson gson4 = C1146710fpy.LIZ;
            return C1146710fpy.LIZIZ(new C961910b1u("String", obj.toString()));
        }
        if (obj instanceof XReadableArray) {
            return LIZJ(((XReadableArray) obj).toList());
        }
        if (obj instanceof XReadableMap) {
            return LIZJ(((XReadableMap) obj).toMap());
        }
        if (obj instanceof List) {
            return C1146710fpy.LIZIZ(new C961910b1u("Array", C1146710fpy.LIZIZ(obj)));
        }
        if (obj instanceof Map) {
            return C1146710fpy.LIZIZ(new C961910b1u("Map", C1146710fpy.LIZIZ(obj)));
        }
        return "";
    }

    @Override // com.bytedance.ies.xbridge.api.IBizNativeStorage
    public final Object getBizStorageItem(String biz, String str) {
        SharedPreferences sharedPreferencesLIZ;
        Intrinsics.checkNotNullParameter(biz, "biz");
        if (str == null || (sharedPreferencesLIZ = LIZ(biz)) == null || !sharedPreferencesLIZ.contains(str)) {
            return null;
        }
        String string = sharedPreferencesLIZ.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Intrinsics.checkNotNull(string);
        return LIZIZ(string);
    }

    @Override // com.bytedance.ies.xbridge.api.IBizNativeStorage
    public final boolean removeBizStorageItem(String biz, String str) {
        SharedPreferences sharedPreferencesLIZ;
        SharedPreferences sharedPreferencesLIZ2;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        Intrinsics.checkNotNullParameter(biz, "biz");
        if (str != null && (sharedPreferencesLIZ = LIZ(biz)) != null && sharedPreferencesLIZ.contains(str) && (sharedPreferencesLIZ2 = LIZ(biz)) != null && (editorEdit = sharedPreferencesLIZ2.edit()) != null && (editorRemove = editorEdit.remove(str)) != null) {
            editorRemove.apply();
            if (Unit.INSTANCE != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.xbridge.api.INativeStorage
    public final boolean setStorageItem(String str, Object obj) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        if (str != null && obj != null && (sharedPreferences = this.LIZIZ) != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString(str, LIZJ(obj))) != null) {
            editorPutString.apply();
            if (Unit.INSTANCE != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.xbridge.api.IBizNativeStorage
    public final boolean setBizStorageItem(String biz, String str, Object obj) {
        SharedPreferences sharedPreferencesLIZ;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(biz, "biz");
        if (str != null && obj != null && (sharedPreferencesLIZ = LIZ(biz)) != null && (editorEdit = sharedPreferencesLIZ.edit()) != null && (editorPutString = editorEdit.putString(str, LIZJ(obj))) != null) {
            editorPutString.apply();
            if (Unit.INSTANCE != null) {
                return true;
            }
        }
        return false;
    }
}
