package com.bytedance.apm6.consumer.slardar.weedout;

import X.AbstractRunnableC1267520iyp;
import X.C1267510iyo;
import X.C1284320jPv;
import X.C1284350jPy;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes21.dex */
public class WeedOutManager {
    public static volatile WeedOutManager instance = new WeedOutManager();
    public WeedOutListener listener;
    public Set<WeedOutStrategy> strategies = new HashSet();
    public int maxSizeMB = 80;
    public int keepDays = 5;

    public static WeedOutManager getInstance() {
        return instance;
    }

    public void init() {
        if (!ApmContext.LJIIIIZZ()) {
            return;
        }
        C1267510iyo.LIZ(AsyncTaskManagerType.IO).LJ(new AbstractRunnableC1267520iyp(0L, 14400000L) { // from class: com.bytedance.apm6.consumer.slardar.weedout.WeedOutManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = WeedOutManager.this.keepDays;
                long j = r0.maxSizeMB * 1024 * 1024;
                HashMap map = new HashMap();
                if (C1284350jPy.LIZ()) {
                    String str = Constants.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start weedOut:");
                    sb.append(jCurrentTimeMillis - (i * 86400000));
                    C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
                }
                long size = 0;
                for (WeedOutStrategy weedOutStrategy : WeedOutManager.this.strategies) {
                    WeedOutItem weedOutItem = new WeedOutItem();
                    map.put(weedOutStrategy.getName(), weedOutItem);
                    weedOutItem.setName(weedOutStrategy.getName());
                    weedOutItem.setBeforeSize(weedOutStrategy.getSize());
                    if (C1284350jPy.LIZ()) {
                        String str2 = Constants.TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("weedOut:name:");
                        sb2.append(weedOutItem.getName());
                        sb2.append(" beforeSize:");
                        sb2.append(weedOutItem.getBeforeSize());
                        C1284320jPv.LIZ(str2, StringBuilderCache.release(sb2));
                    }
                    weedOutStrategy.doWeedOut(jCurrentTimeMillis - (i * 86400000));
                    long size2 = weedOutStrategy.getSize();
                    weedOutItem.setAfterSize(size2);
                    if (C1284350jPy.LIZ()) {
                        String str3 = Constants.TAG;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("weedOut:name:");
                        sb3.append(weedOutItem.getName());
                        sb3.append(" afterSize:");
                        sb3.append(weedOutItem.getBeforeSize());
                        C1284320jPv.LIZ(str3, StringBuilderCache.release(sb3));
                    }
                    size += size2;
                }
                while (true) {
                    i--;
                    if (size <= j || i <= 0) {
                        break;
                    }
                    size = 0;
                    for (WeedOutStrategy weedOutStrategy2 : WeedOutManager.this.strategies) {
                        weedOutStrategy2.doWeedOut(jCurrentTimeMillis - (i * 86400000));
                        long size3 = weedOutStrategy2.getSize();
                        WeedOutItem weedOutItem2 = (WeedOutItem) map.get(weedOutStrategy2.getName());
                        if (weedOutItem2 != null) {
                            weedOutItem2.setAfterSize(size3);
                        }
                        size += weedOutStrategy2.getSize();
                    }
                }
                WeedOutListener weedOutListener = WeedOutManager.this.listener;
                if (weedOutListener != null) {
                    weedOutListener.onWeedOut(new ArrayList(map.values()));
                }
            }
        });
    }

    public synchronized void register(WeedOutListener weedOutListener) {
        this.listener = weedOutListener;
    }

    public synchronized void addStrategy(WeedOutStrategy weedOutStrategy) {
        if (weedOutStrategy == null) {
            return;
        }
        this.strategies.add(weedOutStrategy);
    }

    public void setWeedOutConfig(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.maxSizeMB = i;
            this.keepDays = i2;
            if (C1284350jPy.LIZ()) {
                String str = Constants.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("weed out config:maxSizeMB:");
                sb.append(i);
                sb.append(" keepDays:");
                sb.append(i2);
                C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
            }
        }
    }
}
