package com.taobao.accs.net;

import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.utl.ALog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class j {
    public int a;
    public final List<IConnStrategy> b = new ArrayList();

    public IConnStrategy a() {
        return a(this.b);
    }

    public void b() {
        this.a++;
        if (ALog.isPrintLog(ALog.Level.D)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateStrategyPos StrategyPos:");
            sb.append(this.a);
            ALog.d("HttpDnsProvider", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public IConnStrategy a(List<IConnStrategy> list) {
        if (list != null && !list.isEmpty()) {
            int i = this.a;
            if (i < 0 || i >= list.size()) {
                this.a = 0;
            }
            return list.get(this.a);
        }
        ALog.d("HttpDnsProvider", "strategys null or 0", new Object[0]);
        return null;
    }

    public List<IConnStrategy> a(String str) {
        List<IConnStrategy> connStrategyListByHost;
        if ((this.a == 0 || this.b.isEmpty()) && (connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(str)) != null && !connStrategyListByHost.isEmpty()) {
            this.b.clear();
            this.b.addAll(connStrategyListByHost);
        }
        return this.b;
    }
}
