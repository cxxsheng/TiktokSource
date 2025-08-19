package com.bytedance.timon.ext.keva;

import X.InterfaceC832770Weu;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.foundation.interfaces.IStore;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class KevaStoreImpl implements IStore {
    public static volatile KevaStoreImpl LIZIZ;
    public final Map<String, InterfaceC832770Weu> LIZ = new LinkedHashMap();

    public static KevaStoreImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (KevaStoreImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new KevaStoreImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timon.foundation.interfaces.IStore
    public final InterfaceC832770Weu LIZ(int i, Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC832770Weu interfaceC832770Weu = (InterfaceC832770Weu) ((LinkedHashMap) this.LIZ).get(strRelease);
        if (interfaceC832770Weu == null) {
            final Keva keva = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, i);
            Intrinsics.checkExpressionValueIsNotNull(keva, "keva");
            InterfaceC832770Weu interfaceC832770Weu2 = new InterfaceC832770Weu(keva) { // from class: X.01Y5
                public final Keva LIZ;

                @Override // X.InterfaceC832770Weu
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC832770Weu
                public final void clear() {
                    this.LIZ.clear();
                }

                @Override // X.InterfaceC832770Weu
                public final Map<String, ?> getAll() {
                    return this.LIZ.getAll();
                }

                {
                    this.LIZ = keva;
                }

                @Override // X.InterfaceC832770Weu
                public final boolean contains(String str2) {
                    return this.LIZ.contains(str2);
                }

                @Override // X.InterfaceC832770Weu
                public final void remove(String str2) {
                    this.LIZ.erase(str2);
                }

                @Override // X.InterfaceC832770Weu
                public final boolean getBoolean(String str2, boolean z) {
                    return this.LIZ.getBoolean(str2, z);
                }

                @Override // X.InterfaceC832770Weu
                public final int getInt(String str2, int i2) {
                    return this.LIZ.getInt(str2, i2);
                }

                @Override // X.InterfaceC832770Weu
                public final long getLong(String str2, long j) {
                    return this.LIZ.getLong(str2, j);
                }

                @Override // X.InterfaceC832770Weu
                public final void putBoolean(String str2, boolean z) {
                    this.LIZ.storeBoolean(str2, z);
                }

                @Override // X.InterfaceC832770Weu
                public final void putBytes(String str2, byte[] bArr) {
                    this.LIZ.storeBytes(str2, bArr);
                }

                @Override // X.InterfaceC832770Weu
                public final void putInt(String str2, int i2) {
                    this.LIZ.storeInt(str2, i2);
                }

                @Override // X.InterfaceC832770Weu
                public final void putLong(String str2, long j) {
                    this.LIZ.storeLong(str2, j);
                }

                @Override // X.InterfaceC832770Weu
                public final void putString(String str2, String str3) {
                    this.LIZ.storeString(str2, str3);
                }

                @Override // X.InterfaceC832770Weu
                public final byte[] getBytes(String str2, byte[] bArr) {
                    byte[] bytes = this.LIZ.getBytes(str2, bArr);
                    Intrinsics.checkExpressionValueIsNotNull(bytes, "keva.getBytes(key, defValue)");
                    return bytes;
                }

                @Override // X.InterfaceC832770Weu
                public final String getString(String str2, String str3) {
                    String string = this.LIZ.getString(str2, str3);
                    if (string != null) {
                        return string;
                    }
                    return str3;
                }
            };
            this.LIZ.put(strRelease, interfaceC832770Weu2);
            return interfaceC832770Weu2;
        }
        return interfaceC832770Weu;
    }
}
