package com.bytedance.timon.foundation.impl;

import X.InterfaceC832770Weu;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.foundation.interfaces.IStore;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SPStoreImpl implements IStore {
    public final Map<String, InterfaceC832770Weu> LIZ = new LinkedHashMap();

    @Override // com.bytedance.timon.foundation.interfaces.IStore
    public final InterfaceC832770Weu LIZ(final int i, Context context, String str) {
        final SharedPreferences sharedPreferences;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC832770Weu interfaceC832770Weu = (InterfaceC832770Weu) ((LinkedHashMap) this.LIZ).get(strRelease);
        if (interfaceC832770Weu == null) {
            if (context != null) {
                sharedPreferences = KevaSpAopHook.getSharedPreferences(context, str, 0);
            } else {
                sharedPreferences = null;
            }
            InterfaceC832770Weu interfaceC832770Weu2 = new InterfaceC832770Weu(sharedPreferences, i) { // from class: X.0Az8
                public final SharedPreferences LIZ;
                public final int LIZIZ;

                @Override // X.InterfaceC832770Weu
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.InterfaceC832770Weu
                public final byte[] getBytes(String str2, byte[] bArr) {
                    return bArr;
                }

                public final boolean LIZIZ() {
                    if (this.LIZIZ == 1) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC832770Weu
                public final Map<String, ?> getAll() {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        return sharedPreferences2.getAll();
                    }
                    return null;
                }

                @Override // X.InterfaceC832770Weu
                public final void clear() {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        boolean zLIZIZ = LIZIZ();
                        SharedPreferences.Editor editor = sharedPreferences2.edit();
                        Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
                        editor.clear();
                        if (zLIZIZ) {
                            editor.commit();
                        } else {
                            editor.apply();
                        }
                    }
                }

                @Override // X.InterfaceC832770Weu
                public final boolean contains(String str2) {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        return sharedPreferences2.contains(str2);
                    }
                    return false;
                }

                @Override // X.InterfaceC832770Weu
                public final void remove(String str2) {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        boolean zLIZIZ = LIZIZ();
                        SharedPreferences.Editor editor = sharedPreferences2.edit();
                        Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
                        editor.remove(str2);
                        if (zLIZIZ) {
                            editor.commit();
                        } else {
                            editor.apply();
                        }
                    }
                }

                {
                    this.LIZ = sharedPreferences;
                    this.LIZIZ = i;
                }

                @Override // X.InterfaceC832770Weu
                public final void putBytes(String str2, byte[] bArr) {
                    throw new UnsupportedOperationException("unsupport save bytes");
                }

                @Override // X.InterfaceC832770Weu
                public final boolean getBoolean(String str2, boolean z) {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        return sharedPreferences2.getBoolean(str2, z);
                    }
                    return z;
                }

                @Override // X.InterfaceC832770Weu
                public final int getInt(String str2, int i2) {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        return sharedPreferences2.getInt(str2, i2);
                    }
                    return i2;
                }

                @Override // X.InterfaceC832770Weu
                public final long getLong(String str2, long j) {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        return sharedPreferences2.getLong(str2, j);
                    }
                    return j;
                }

                @Override // X.InterfaceC832770Weu
                public final String getString(String str2, String str3) {
                    String string;
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null && (string = sharedPreferences2.getString(str2, str3)) != null) {
                        return string;
                    }
                    return str3;
                }

                @Override // X.InterfaceC832770Weu
                public final void putBoolean(String str2, boolean z) {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        boolean zLIZIZ = LIZIZ();
                        SharedPreferences.Editor editor = sharedPreferences2.edit();
                        Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
                        editor.putBoolean(str2, z);
                        if (zLIZIZ) {
                            editor.commit();
                        } else {
                            editor.apply();
                        }
                    }
                }

                @Override // X.InterfaceC832770Weu
                public final void putInt(String str2, int i2) {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        boolean zLIZIZ = LIZIZ();
                        SharedPreferences.Editor editor = sharedPreferences2.edit();
                        Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
                        editor.putInt(str2, i2);
                        if (zLIZIZ) {
                            editor.commit();
                        } else {
                            editor.apply();
                        }
                    }
                }

                @Override // X.InterfaceC832770Weu
                public final void putLong(String str2, long j) {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        boolean zLIZIZ = LIZIZ();
                        SharedPreferences.Editor editor = sharedPreferences2.edit();
                        Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
                        editor.putLong(str2, j);
                        if (zLIZIZ) {
                            editor.commit();
                        } else {
                            editor.apply();
                        }
                    }
                }

                @Override // X.InterfaceC832770Weu
                public final void putString(String str2, String str3) {
                    SharedPreferences sharedPreferences2 = this.LIZ;
                    if (sharedPreferences2 != null) {
                        boolean zLIZIZ = LIZIZ();
                        SharedPreferences.Editor editor = sharedPreferences2.edit();
                        Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
                        editor.putString(str2, str3);
                        if (zLIZIZ) {
                            editor.commit();
                        } else {
                            editor.apply();
                        }
                    }
                }
            };
            this.LIZ.put(strRelease, interfaceC832770Weu2);
            return interfaceC832770Weu2;
        }
        return interfaceC832770Weu;
    }
}
