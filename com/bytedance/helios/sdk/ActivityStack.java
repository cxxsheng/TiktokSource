package com.bytedance.helios.sdk;

import X.C1247980iTJ;
import android.app.Activity;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes21.dex */
public class ActivityStack extends CopyOnWriteArrayList<C1247980iTJ> {
    public C1247980iTJ last() {
        if (!isEmpty()) {
            return get(size() - 1);
        }
        return null;
    }

    public void remove(Activity activity) {
        for (int size = size() - 1; size >= 0; size--) {
            if (TextUtils.equals(activity.toString(), get(size).LIZ)) {
                remove(size);
                return;
            }
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof C1247980iTJ) {
            return super.contains(obj);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            Iterator<C1247980iTJ> it = iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(str, it.next().LIZ)) {
                    return true;
                }
            }
            return false;
        }
        if (!(obj instanceof Activity)) {
            return false;
        }
        String string = obj.toString();
        Iterator<C1247980iTJ> it2 = iterator();
        while (it2.hasNext()) {
            if (TextUtils.equals(string, it2.next().LIZ)) {
                return true;
            }
        }
        return false;
    }

    public void add(Activity activity, Lifecycle.Event event) {
        String string = activity.toString();
        Iterator it = iterator();
        while (it.hasNext()) {
            C1247980iTJ c1247980iTJ = (C1247980iTJ) it.next();
            if (TextUtils.equals(string, c1247980iTJ.LIZ)) {
                if (event != Lifecycle.Event.ON_CREATE && event != Lifecycle.Event.ON_START && event != Lifecycle.Event.ON_RESUME) {
                    c1247980iTJ.LIZIZ = event;
                    return;
                }
                remove(c1247980iTJ);
                c1247980iTJ.LIZIZ = event;
                add(c1247980iTJ);
                return;
            }
        }
        add(new C1247980iTJ(activity, event));
        if (size() <= 10) {
            return;
        }
        remove(0);
    }
}
