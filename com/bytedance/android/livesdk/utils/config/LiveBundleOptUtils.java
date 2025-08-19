package com.bytedance.android.livesdk.utils.config;

import X.BinderC280170Ark;
import X.C445490HSe;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import com.bytedance.android.livesdk.config.SSettingKey;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveBundleOptUtils {
    public static final Boolean LIZ;

    static {
        new LiveBundleOptUtils();
        LIZ = new SSettingKey<Boolean>() { // from class: X.0Akp
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    @JvmStatic
    public static final boolean enableBundleOpt() {
        Boolean bool = LIZ;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    @JvmStatic
    public static final Bundle getBundleBinderData(Bundle bundle, String key) {
        BinderC280170Ark binderC280170Ark;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(key);
        if (obj != null && (obj instanceof Bundle)) {
            return (Bundle) obj;
        }
        if (!enableBundleOpt()) {
            return null;
        }
        IBinder iBinderLIZ = C445490HSe.LIZ(bundle, key);
        if (!(iBinderLIZ instanceof BinderC280170Ark) || (binderC280170Ark = (BinderC280170Ark) iBinderLIZ) == null) {
            return null;
        }
        Object obj2 = binderC280170Ark.a;
        if (!(obj2 instanceof Bundle)) {
            return null;
        }
        return (Bundle) obj2;
    }

    @JvmStatic
    public static final Serializable getSerializableBinderData(Bundle bundle, String key) {
        BinderC280170Ark binderC280170Ark;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(key);
        if (obj != null && (obj instanceof Serializable)) {
            return (Serializable) obj;
        }
        if (!enableBundleOpt()) {
            return null;
        }
        IBinder iBinderLIZ = C445490HSe.LIZ(bundle, key);
        if (!(iBinderLIZ instanceof BinderC280170Ark) || (binderC280170Ark = (BinderC280170Ark) iBinderLIZ) == null) {
            return null;
        }
        Object obj2 = binderC280170Ark.a;
        if (!(obj2 instanceof Serializable)) {
            return null;
        }
        return (Serializable) obj2;
    }

    @JvmStatic
    public static final <T extends Parcelable> SparseArray<T> getSparseArrayBinderData(Bundle bundle, String key) {
        BinderC280170Ark binderC280170Ark;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(key);
        if (obj != null && (obj instanceof SparseArray)) {
            return (SparseArray) obj;
        }
        if (!enableBundleOpt()) {
            return null;
        }
        IBinder iBinderLIZ = C445490HSe.LIZ(bundle, key);
        if (!(iBinderLIZ instanceof BinderC280170Ark) || (binderC280170Ark = (BinderC280170Ark) iBinderLIZ) == null) {
            return null;
        }
        Object obj2 = binderC280170Ark.a;
        if (!(obj2 instanceof SparseArray)) {
            return null;
        }
        return (SparseArray) obj2;
    }

    @JvmStatic
    public static final String getStringBinderData(Bundle bundle, String key) {
        BinderC280170Ark binderC280170Ark;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(key);
        if (obj != null && (obj instanceof String)) {
            return (String) obj;
        }
        if (!enableBundleOpt()) {
            return null;
        }
        IBinder iBinderLIZ = C445490HSe.LIZ(bundle, key);
        if (!(iBinderLIZ instanceof BinderC280170Ark) || (binderC280170Ark = (BinderC280170Ark) iBinderLIZ) == null) {
            return null;
        }
        Object obj2 = binderC280170Ark.a;
        if (!(obj2 instanceof String)) {
            return null;
        }
        return (String) obj2;
    }

    @JvmStatic
    public static final void putSerializableBinderData(Bundle bundle, String key, Serializable value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (bundle == null) {
            return;
        }
        if (enableBundleOpt()) {
            C445490HSe.LIZIZ(bundle, key, new BinderC280170Ark(value));
        } else {
            bundle.putSerializable(key, value);
        }
    }

    @JvmStatic
    public static final void putStringBinderData(Bundle bundle, String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (bundle == null) {
            return;
        }
        if (enableBundleOpt()) {
            C445490HSe.LIZIZ(bundle, key, new BinderC280170Ark(value));
        } else {
            bundle.putString(key, value);
        }
    }
}
