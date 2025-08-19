package com.huawei.hms.api;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes52.dex */
public class a {
    public static final a b = new a();
    public static final Object c = new Object();
    public List<Activity> a = new ArrayList(1);

    public void b(Activity activity) {
        synchronized (c) {
            this.a.remove(activity);
        }
    }

    public void a(Activity activity) {
        synchronized (c) {
            for (Activity activity2 : this.a) {
                if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                    activity2.finish();
                }
            }
            this.a.add(activity);
        }
    }
}
