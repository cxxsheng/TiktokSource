package com.tt;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.SafeBundle;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class SafeBundle implements Parcelable {
    public static final Parcelable.Creator<SafeBundle> CREATOR = new Parcelable.Creator<SafeBundle>() { // from class: X.0It5
        @Override // android.os.Parcelable.Creator
        public final SafeBundle[] newArray(int i) {
            return new SafeBundle[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SafeBundle createFromParcel(Parcel parcel) {
            return new SafeBundle(parcel);
        }
    };
    public final Bundle a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Bundle getBundle() {
        return this.a;
    }

    public Bundle toBundle() {
        return this.a;
    }

    public SafeBundle() {
        this.a = new Bundle();
    }

    public SafeBundle(Parcel parcel) {
        this.a = parcel.readBundle(ClassLoaderUtil.getApplicationClassLoader());
    }

    public final synchronized String LIZIZ(String str) {
        return this.a.getString(str);
    }

    public final synchronized void LIZLLL(SafeBundle safeBundle) {
        if (safeBundle == null) {
            return;
        }
        this.a.putAll(safeBundle.getBundle());
    }

    public SafeBundle(Bundle bundle) {
        Object obj;
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            try {
                for (String str : bundle.keySet()) {
                    if (TextUtils.equals(str, "launchConfig")) {
                        try {
                            bundle.setClassLoader(ClassLoaderUtil.getApplicationClassLoader());
                            obj = bundle.get(str);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.saf6", "copint1", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("copyInternal launchConfig error");
                            sb.append(e);
                            BdpLogger.e("SafeBundle", StringBuilderCache.release(sb));
                            obj = null;
                        }
                    } else {
                        obj = bundle.get(str);
                    }
                    LIZJ(bundle2, str, obj);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.saf6", "copint1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("copyInternal  error");
                sb2.append(e2);
                BdpLogger.e("SafeBundle", StringBuilderCache.release(sb2));
            }
        }
        this.a = bundle2;
    }

    public final synchronized int LIZ(String str, int i) {
        return this.a.getInt(str, i);
    }

    public final synchronized void LJ(String str, int i) {
        this.a.putInt(str, i);
    }

    public synchronized boolean getBoolean(String str, Boolean bool) {
        return this.a.getBoolean(str, bool.booleanValue());
    }

    public synchronized String getString(String str, String str2) {
        return this.a.getString(str, str2);
    }

    public synchronized void putBoolean(String str, boolean z) {
        this.a.putBoolean(str, z);
    }

    public synchronized void putLong(String str, long j) {
        this.a.putLong(str, j);
    }

    public synchronized void putString(String str, String str2) {
        this.a.putString(str, str2);
    }

    @Override // android.os.Parcelable
    public final synchronized void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public static void LIZJ(Bundle bundle, String str, Object obj) {
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Float) {
            bundle.putFloat(str, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof Parcelable) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else {
            if (!(obj instanceof Serializable)) {
                return;
            }
            bundle.putSerializable(str, (Serializable) obj);
        }
    }
}
