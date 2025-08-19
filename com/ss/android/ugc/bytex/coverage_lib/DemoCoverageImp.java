package com.ss.android.ugc.bytex.coverage_lib;

import android.os.Looper;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class DemoCoverageImp implements CoveragePlugin {
    public static ExecutorService service;
    public ConcurrentHashMap<Integer, Integer> hashMap;
    public int interval;
    public long nextReportTime;

    public static class SingletonHolder {
        public static final DemoCoverageImp INSTANCE = new DemoCoverageImp();
    }

    public static DemoCoverageImp getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private void initIdleHandler() {
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.ss.android.ugc.bytex.coverage_lib.DemoCoverageImp.1
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                DemoCoverageImp demoCoverageImp = DemoCoverageImp.this;
                if (jCurrentTimeMillis > demoCoverageImp.nextReportTime) {
                    if (demoCoverageImp.hashMap.size() >= 20) {
                        DemoCoverageImp.service.execute(new Runnable() { // from class: com.ss.android.ugc.bytex.coverage_lib.DemoCoverageImp.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                for (Map.Entry<Integer, Integer> entry : DemoCoverageImp.this.hashMap.entrySet()) {
                                    Objects.toString(entry.getKey());
                                    Objects.toString(entry.getValue());
                                }
                                DemoCoverageImp.this.hashMap.clear();
                            }
                        });
                    }
                    DemoCoverageImp.this.nextReportTime = System.currentTimeMillis() + DemoCoverageImp.this.interval;
                    return true;
                }
                return true;
            }
        });
    }

    public DemoCoverageImp() {
        this.interval = 120000;
        this.hashMap = new ConcurrentHashMap<>(10000);
        this.nextReportTime = System.currentTimeMillis() + this.interval;
        service = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        initIdleHandler();
    }

    @Override // com.ss.android.ugc.bytex.coverage_lib.CoveragePlugin
    public void addData(int i) {
        Integer num = this.hashMap.get(Integer.valueOf(i));
        if (num == null) {
            this.hashMap.put(Integer.valueOf(i), 1);
        } else {
            this.hashMap.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
        }
    }
}
