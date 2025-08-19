package com.bytedance.cukaie.closet.internal;

import X.C1I0N;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final class KevaSpStore implements C1I0N {
    public static final /* synthetic */ KProperty[] LIZIZ;
    public final Lazy LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KevaSpStore.class), "keva", "getKeva()Lcom/bytedance/keva/Keva;");
        Reflection.property1(propertyReference1Impl);
        LIZIZ = new KProperty[]{propertyReference1Impl};
    }

    public final Keva LIZJ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LIZIZ;
        return (Keva) lazy.getValue();
    }

    @Override // X.C1I0N
    public final void remove(String str) {
        LIZJ().erase(str);
    }

    @Override // X.C1I0N
    public final void LIZ(String str, Set<String> set) {
        LIZJ().storeStringSet(str, set);
    }

    @Override // X.C1I0N
    public final void LIZIZ(String str, byte[] bArr) {
        LIZJ().storeBytes(str, bArr);
    }

    @Override // X.C1I0N
    public final void saveBoolean(String str, boolean z) {
        LIZJ().storeBoolean(str, z);
    }

    @Override // X.C1I0N
    public final void saveFloat(String str, float f) {
        LIZJ().storeFloat(str, f);
    }

    @Override // X.C1I0N
    public final void saveInt(String str, int i) {
        LIZJ().storeInt(str, i);
    }

    @Override // X.C1I0N
    public final void saveLong(String str, long j) {
        LIZJ().storeLong(str, j);
    }

    @Override // X.C1I0N
    public final void saveString(String str, String str2) {
        LIZJ().storeString(str, str2);
    }

    public KevaSpStore(final Context context, final String str) {
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<Keva>() { // from class: com.bytedance.cukaie.closet.internal.KevaSpStore$keva$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Keva invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(context, str, 0);
            }
        });
    }

    @Override // X.C1I0O
    public final boolean getBoolean(String str, boolean z) {
        return LIZJ().getBoolean(str, z);
    }

    @Override // X.C1I0O
    public final byte[] getBytes(String str, byte[] bArr) {
        return LIZJ().getBytes(str, bArr);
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
}
