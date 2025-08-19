package com.huawei.hms.ui;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.base.ui.a;

/* loaded from: classes3.dex */
public class SafeBundle {
    public final Bundle a;

    public Bundle getBundle() {
        return this.a;
    }

    public String toString() {
        return this.a.toString();
    }

    public SafeBundle() {
        this(new Bundle());
    }

    public boolean isEmpty() {
        try {
            return this.a.isEmpty();
        } catch (Exception unused) {
            a.a("SafeBundle", "isEmpty exception");
            return true;
        }
    }

    public int size() {
        try {
            return this.a.size();
        } catch (Exception unused) {
            a.a("SafeBundle", "size exception");
            return 0;
        }
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public boolean containsKey(String str) {
        try {
            return this.a.containsKey(str);
        } catch (Exception unused) {
            a.a("SafeBundle", "containsKey exception. key:");
            return false;
        }
    }

    public SafeBundle(Bundle bundle) {
        this.a = bundle == null ? new Bundle() : bundle;
    }

    public Object get(String str) {
        try {
            return this.a.get(str);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get exception: ");
            sb.append(e.getMessage());
            a.a("SafeBundle", StringBuilderCache.release(sb), true);
            return null;
        }
    }

    public String getString(String str) {
        try {
            return this.a.getString(str);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getString exception: ");
            sb.append(e.getMessage());
            a.a("SafeBundle", StringBuilderCache.release(sb), true);
            return "";
        }
    }

    public int getInt(String str, int i) {
        try {
            return this.a.getInt(str, i);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getInt exception: ");
            sb.append(e.getMessage());
            a.a("SafeBundle", StringBuilderCache.release(sb), true);
            return i;
        }
    }

    public String getString(String str, String str2) {
        try {
            return this.a.getString(str, str2);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getString exception: ");
            sb.append(e.getMessage());
            a.a("SafeBundle", StringBuilderCache.release(sb), true);
            return str2;
        }
    }
}
