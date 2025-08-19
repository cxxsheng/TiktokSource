package com.ss.android.ugc.aweme.search.op.impl;

import X.C1192580h1x;
import X.C610102Jk;
import X.C614302La;
import X.InterfaceC636602Tp;
import X.InterfaceC637002Tt;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.op.api.ISearchSettings;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class SearchSettingsImpl implements ISearchSettings {
    public static final CopyOnWriteArrayList<InterfaceC636602Tp> LIZ = new CopyOnWriteArrayList<>();
    public static final Lazy<Boolean> LIZIZ = LazyKt__LazyJVMKt.lazy((SearchSettingsImpl$Companion$configMockEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.op.impl.SearchSettingsImpl$Companion$configMockEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (C610102Jk.LIZIZ().LIZJ() && C610102Jk.LIZIZ().LIZ().enable()) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Map<String, Object> LIZJ = new LinkedHashMap();

    static {
        new RenamedLruCache(4);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final Object getRawData(String str) {
        return C614302La.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final void unregister(InterfaceC636602Tp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final String getString(String str, String str2) {
        String strLIZ = C614302La.LIZ(str);
        if (strLIZ != null) {
            return strLIZ;
        }
        return str2;
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final double getDouble(String str, double d) {
        String strLIZ = C614302La.LIZ(str);
        if (strLIZ == null) {
            return d;
        }
        Lazy lazy = SearchTools.LIZ;
        return SearchTools.LJIJI(strLIZ, d);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final float getFloat(String str, float f) {
        String strLIZ = C614302La.LIZ(str);
        if (strLIZ == null) {
            return f;
        }
        Lazy lazy = SearchTools.LIZ;
        return (float) SearchTools.LJIJI(strLIZ, f);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final int getInt(String str, int i) {
        String strLIZ = C614302La.LIZ(str);
        if (strLIZ == null) {
            return i;
        }
        Lazy lazy = SearchTools.LIZ;
        return SearchTools.LJIJJLI(strLIZ, i);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final long getLong(String str, long j) {
        String strLIZ = C614302La.LIZ(str);
        if (strLIZ == null) {
            return j;
        }
        Lazy lazy = SearchTools.LIZ;
        return SearchTools.LJIL(strLIZ, j);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final void register(InterfaceC636602Tp listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ.add(listener);
        if (z) {
            listener.onSettingsUpdate();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final boolean getBoolean(String str, boolean z) {
        String strLIZ = C614302La.LIZ(str);
        if (strLIZ == null) {
            return z;
        }
        Lazy lazy = SearchTools.LIZ;
        if (Intrinsics.areEqual(ProfileManager.VERSION, strLIZ) || StringsKt__StringsJVMKt.equals("true", strLIZ, true)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final <T> T getValue(String str, Type type, T t2) {
        T t3;
        Intrinsics.checkNotNullParameter(type, "type");
        String strLIZ = C614302La.LIZ(str);
        if (strLIZ != null && (t3 = (T) C1192580h1x.LIZIZ.fromJson(strLIZ, type)) != null) {
            return t3;
        }
        return t2;
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
    public final <T> InterfaceC637002Tt<T> buildItem(final String key, final T t2, final Type type, final boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(t2, "default");
        Intrinsics.checkNotNullParameter(type, "type");
        return new InterfaceC637002Tt<T>(key, t2, type, z) { // from class: X.02Tq
            public final String LIZ;
            public final T LIZIZ;
            public final Type LIZJ;
            public final boolean LIZLLL;
            public T LJ;
            public String LJFF;

            @Override // X.InterfaceC637002Tt
            public final T value() {
                T t3;
                if (this.LIZLLL && (t3 = this.LJ) != null) {
                    return t3;
                }
                String string = C1IQT.LIZIZ.getString(this.LIZ, null);
                if (!Intrinsics.areEqual(this.LJFF, string)) {
                    this.LJFF = string;
                    this.LJ = (T) C636802Tr.LIZ.LIZ(string, this.LIZJ);
                }
                T t4 = this.LJ;
                if (t4 == null) {
                    T t5 = this.LIZIZ;
                    this.LJ = t5;
                    return t5;
                }
                return t4;
            }

            {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(t2, "default");
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ = key;
                this.LIZIZ = t2;
                this.LIZJ = type;
                this.LIZLLL = z;
            }
        };
    }
}
