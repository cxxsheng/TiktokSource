package com.bytedance.ies.xbridge.base.utils;

import X.C0KZ6;
import X.C1146820fq9;
import X.C1152160fyl;
import X.C961920b1v;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.ies.xbridge.api.INativeStorage;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NativeStorageImpl implements INativeStorage {
    public static final Companion LIZIZ = new Companion();
    public final SharedPreferences LIZ;

    public static final class Companion extends C1152160fyl<NativeStorageImpl, Context> {
        public Companion() {
            super(AnonymousClass1.INSTANCE);
        }

        /* renamed from: com.bytedance.ies.xbridge.base.utils.NativeStorageImpl$Companion$1, reason: invalid class name */
        public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Context, NativeStorageImpl> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1, NativeStorageImpl.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final NativeStorageImpl invoke(Context p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return new NativeStorageImpl(p0);
            }
        }
    }

    @Override // com.bytedance.ies.xbridge.api.INativeStorage
    public final Set<String> getStorageInfo() {
        return this.LIZ.getAll().keySet();
    }

    public NativeStorageImpl(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "xbridge-storage", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…ME, Context.MODE_PRIVATE)");
        this.LIZ = sharedPreferences;
    }

    @Override // com.bytedance.ies.xbridge.api.INativeStorage
    public final boolean removeStorageItem(String str) {
        if (str != null) {
            SharedPreferences.Editor editorEdit = this.LIZ.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "sharedPreferences.edit()");
            editorEdit.remove(str).apply();
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.xbridge.api.INativeStorage
    public final Object getStorageItem(String str) {
        if (str == null || !this.LIZ.contains(str)) {
            return null;
        }
        String string = this.LIZ.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Intrinsics.checkNotNull(string);
        Gson gson = C1146820fq9.LIZ;
        C961920b1v c961920b1v = (C961920b1v) C1146820fq9.LIZ(string, C961920b1v.class);
        String strLIZJ = c961920b1v.LIZJ();
        switch (C0KZ6.LIZ[XReadableType.valueOf(c961920b1v.LIZIZ()).ordinal()]) {
        }
        return null;
    }

    public final String LIZ(Object obj) {
        new LinkedHashMap();
        if (obj instanceof Boolean) {
            Gson gson = C1146820fq9.LIZ;
            return C1146820fq9.LIZIZ(new C961920b1v("Boolean", obj.toString()));
        }
        if (obj instanceof Integer) {
            Gson gson2 = C1146820fq9.LIZ;
            return C1146820fq9.LIZIZ(new C961920b1v("Int", obj.toString()));
        }
        if (obj instanceof Double) {
            Gson gson3 = C1146820fq9.LIZ;
            return C1146820fq9.LIZIZ(new C961920b1v("Number", obj.toString()));
        }
        if (obj instanceof String) {
            Gson gson4 = C1146820fq9.LIZ;
            return C1146820fq9.LIZIZ(new C961920b1v("String", obj.toString()));
        }
        if (obj instanceof XReadableArray) {
            return LIZ(((XReadableArray) obj).toList());
        }
        if (obj instanceof XReadableMap) {
            return LIZ(((XReadableMap) obj).toMap());
        }
        if (obj instanceof List) {
            return C1146820fq9.LIZIZ(new C961920b1v("Array", C1146820fq9.LIZIZ(obj)));
        }
        if (obj instanceof Map) {
            return C1146820fq9.LIZIZ(new C961920b1v("Map", C1146820fq9.LIZIZ(obj)));
        }
        return "";
    }

    @Override // com.bytedance.ies.xbridge.api.INativeStorage
    public final boolean setStorageItem(String str, Object obj) {
        if (str != null && obj != null) {
            SharedPreferences.Editor editorEdit = this.LIZ.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "sharedPreferences.edit()");
            editorEdit.putString(str, LIZ(obj)).apply();
            return true;
        }
        return false;
    }
}
