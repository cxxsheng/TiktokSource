package com.ss.videoarch.liveplayer;

import X.C434240Gtf;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.liveplayer.m;
import com.ss.videoarch.strategy.strategy.networkStrategy.LSPreconnManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class k {
    public C434240Gtf LIZ;
    public final Object LIZIZ = new Object();
    public final HashMap<String, c> LIZJ = new HashMap<>();

    public interface b {
        void LIZ(String str, String str2, String str3, String str4, m.a aVar);
    }

    public static class d {
        public static final k LIZ = new k();
    }

    public k() {
        LSPreconnManager.inst().setPreconnResultCallBack(new a());
    }

    public class a implements LSPreconnManager.PreconnResultCallBack {
        public a() {
        }

        @Override // com.ss.videoarch.strategy.strategy.networkStrategy.LSPreconnManager.PreconnResultCallBack
        public final void onConnected(LSPreconnManager.PreconnResultCallBack.PreconnResult preconnResult) {
            if (k.this.LIZ == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreconnResultCallBack, host: ");
            sb.append(preconnResult.host);
            sb.append("ip: ");
            sb.append(preconnResult.ip);
            sb.append(" ret: ");
            sb.append(preconnResult.ret);
            MyLog.i("VLDNSParse", StringBuilderCache.release(sb));
            C434240Gtf c434240Gtf = k.this.LIZ;
            c434240Gtf.ed = preconnResult.ret;
            c434240Gtf.fd = preconnResult.host;
            c434240Gtf.gd = preconnResult.ip;
        }
    }

    public class c {
        public final o LIZ;
        public final List<b> LIZIZ;

        public c(o oVar, VideoLiveManager.x xVar) {
            ArrayList arrayList = new ArrayList();
            this.LIZIZ = arrayList;
            this.LIZ = oVar;
            arrayList.add(xVar);
        }
    }
}
