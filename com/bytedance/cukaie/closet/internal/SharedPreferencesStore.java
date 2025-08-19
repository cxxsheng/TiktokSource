package com.bytedance.cukaie.closet.internal;

import X.C1I0N;
import android.content.Context;
import android.content.SharedPreferences;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS186S1100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes3.dex */
public final class SharedPreferencesStore implements C1I0N {
    public static final /* synthetic */ KProperty[] LIZIZ;
    public final Lazy LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SharedPreferencesStore.class), "sharedPreferences", "getSharedPreferences()Landroid/content/SharedPreferences;");
        Reflection.property1(propertyReference1Impl);
        LIZIZ = new KProperty[]{propertyReference1Impl};
    }

    public final SharedPreferences LIZJ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LIZIZ;
        return (SharedPreferences) lazy.getValue();
    }

    @Override // X.C1I0N
    public final void remove(String str) {
        LIZJ().edit().remove(str).apply();
    }

    public SharedPreferencesStore(Context context, String str) {
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS186S1100000_10(context, str, 1));
    }

    @Override // X.C1I0N
    public final void LIZ(String str, Set<String> set) {
        LIZJ().edit().putStringSet(str, set).apply();
    }

    @Override // X.C1I0O
    public final boolean getBoolean(String str, boolean z) {
        return LIZJ().getBoolean(str, z);
    }

    @Override // X.C1I0O
    public final float getFloat(String str, float f) {
        return LIZJ().getFloat(str, f);
    }

    @Override // X.C1I0O
    public final int getInt(String str, int i) {
        return LIZJ().getInt(str, i);
    }

    @Override // X.C1I0O
    public final long getLong(String str, long j) {
        return LIZJ().getLong(str, j);
    }

    @Override // X.C1I0O
    public final String getString(String str, String str2) {
        return LIZJ().getString(str, str2);
    }

    @Override // X.C1I0O
    public final Set<String> getStringSet(String str, Set<String> set) {
        return LIZJ().getStringSet(str, set);
    }

    @Override // X.C1I0N
    public final void saveBoolean(String str, boolean z) {
        LIZJ().edit().putBoolean(str, z).apply();
    }

    @Override // X.C1I0N
    public final void saveFloat(String str, float f) {
        LIZJ().edit().putFloat(str, f).apply();
    }

    @Override // X.C1I0N
    public final void saveInt(String str, int i) {
        LIZJ().edit().putInt(str, i).apply();
    }

    @Override // X.C1I0N
    public final void saveLong(String str, long j) {
        LIZJ().edit().putLong(str, j).apply();
    }

    @Override // X.C1I0N
    public final void saveString(String str, String str2) {
        LIZJ().edit().putString(str, str2).apply();
    }

    @Override // X.C1I0N
    public final void LIZIZ(String str, byte[] bArr) {
        String str2;
        SharedPreferences.Editor editorEdit = LIZJ().edit();
        if (bArr != null) {
            Charset charset = StandardCharsets.ISO_8859_1;
            Intrinsics.checkExpressionValueIsNotNull(charset, "StandardCharsets.ISO_8859_1");
            str2 = new String(bArr, charset);
        } else {
            str2 = null;
        }
        editorEdit.putString(str, str2).apply();
    }

    @Override // X.C1I0O
    public final byte[] getBytes(String str, byte[] bArr) {
        String string = LIZJ().getString(str, null);
        if (string != null) {
            Charset charset = StandardCharsets.ISO_8859_1;
            Intrinsics.checkExpressionValueIsNotNull(charset, "StandardCharsets.ISO_8859_1");
            byte[] bytes = string.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            return bytes;
        }
        return bArr;
    }
}
