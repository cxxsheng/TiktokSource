package com.lynx.jsbridge;

import X.C1534300pv7;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes46.dex */
public class LynxModuleFactory {
    public final ConcurrentHashMap<String, C1534300pv7> LIZ = new ConcurrentHashMap<>();
    public Map<String, LynxModuleWrapper> LIZIZ;
    public WeakReference<Context> LIZJ;
    public LynxViewClient LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;
    public Object LJII;

    private native boolean nativeRetainJniObject(long j);

    public final void LJ() {
        if (!nativeRetainJniObject(this.LJ)) {
            LLog.e("LynxModuleFactory", "LynxModuleFactory try to retainJniObject failed");
            destroy();
        }
    }

    public void destroy() {
        if (this.LJI) {
            return;
        }
        this.LJI = true;
        Map<String, LynxModuleWrapper> map = this.LIZIZ;
        if (map != null) {
            Iterator<LynxModuleWrapper> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().destroy();
            }
        }
        if (this.LJFF) {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Ehh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LIZLLL != null) {
                        LLog.i("LynxModuleFactory", "lynx invoke onLynxViewAndJSRuntimeDestroy");
                        this.a.LIZLLL.onLynxViewAndJSRuntimeDestroy();
                    }
                }
            });
        }
        this.LJ = 0L;
        this.LIZIZ = null;
        this.LIZ.clear();
    }

    private void setNativePtr(long j) {
        this.LJ = j;
    }

    private LynxModuleWrapper moduleWrapperForName(String str) {
        return LIZIZ(str);
    }

    public LynxModuleFactory(Context context) {
        LJFF(context);
    }

    public static void LIZJ(Exception exc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get Module failed");
        sb.append(exc);
        LLog.e("LynxModuleFactory", StringBuilderCache.release(sb));
    }

    public final void LJFF(Context context) {
        if (context instanceof LynxContext) {
            this.LIZLLL = ((LynxContext) context).getLynxViewClient();
        }
        this.LIZJ = new WeakReference<>(context);
    }

    public final void LIZ(List<C1534300pv7> list) {
        if (list != null && list.size() != 0) {
            for (C1534300pv7 c1534300pv7 : list) {
                String strLIZIZ = c1534300pv7.LIZIZ();
                C1534300pv7 c1534300pv72 = this.LIZ.get(strLIZIZ);
                if (c1534300pv72 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Duplicated LynxModule For Name: ");
                    sb.append(strLIZIZ);
                    sb.append(", ");
                    sb.append(c1534300pv72);
                    sb.append(" will be override");
                    LLog.e("LynxModuleFactory", StringBuilderCache.release(sb));
                }
                this.LIZ.put(strLIZIZ, c1534300pv7);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.lynx.jsbridge.LynxModuleWrapper LIZIZ(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxModuleFactory.LIZIZ(java.lang.String):com.lynx.jsbridge.LynxModuleWrapper");
    }

    public final void LIZLLL(String str, Class<? extends LynxModule> cls, Object obj) {
        C1534300pv7 c1534300pv7 = new C1534300pv7();
        c1534300pv7.LIZ = str;
        c1534300pv7.LIZIZ = cls;
        c1534300pv7.LIZJ = obj;
        C1534300pv7 c1534300pv72 = this.LIZ.get(str);
        if (c1534300pv72 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Duplicated LynxModule For Name: ");
            sb.append(str);
            sb.append(", ");
            sb.append(c1534300pv72);
            sb.append(" will be override");
            LLog.e("LynxModuleFactory", StringBuilderCache.release(sb));
        }
        this.LIZ.put(str, c1534300pv7);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("registered module with name: ");
        sb2.append(str);
        sb2.append(" class");
        sb2.append(cls);
        LLog.v("LynxModuleFactory", StringBuilderCache.release(sb2));
    }
}
