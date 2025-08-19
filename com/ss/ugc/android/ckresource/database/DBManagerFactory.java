package com.ss.ugc.android.ckresource.database;

import X.C2318721Fil;
import android.content.Context;
import com.ss.ugc.android.davinciresource.jni.DAVDBManagerFactory;
import com.ss.ugc.android.davinciresource.jni.IDAVDBManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS224S1100000_50;

/* loaded from: classes47.dex */
public final class DBManagerFactory extends DAVDBManagerFactory {
    public final ConcurrentHashMap<String, C2318721Fil> LIZ = new ConcurrentHashMap<>();
    public final Context LIZIZ;

    public DBManagerFactory(Context context) {
        this.LIZIZ = context;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVDBManagerFactory
    public final IDAVDBManager getDBManager(String str) {
        if (str == null) {
            str = "dav_default";
        }
        synchronized (this) {
            C2318721Fil c2318721Fil = this.LIZ.get(str);
            if (c2318721Fil != null) {
                return c2318721Fil;
            }
            C2318721Fil c2318721Fil2 = new C2318721Fil(this.LIZIZ, str);
            this.LIZ.put(str, c2318721Fil2);
            c2318721Fil2.LIZ = new ALambdaS224S1100000_50(this, str, 12);
            return c2318721Fil2;
        }
    }
}
