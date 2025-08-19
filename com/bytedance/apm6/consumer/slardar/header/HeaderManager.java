package com.bytedance.apm6.consumer.slardar.header;

import X.AbstractRunnableC1267520iyp;
import X.C1284320jPv;
import X.C1284350jPy;
import X.InterfaceC1284370jQ0;
import android.text.TextUtils;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class HeaderManager {
    public static volatile HeaderManager sInstance;
    public HeaderInfo currentHeaderInfo;
    public Map<String, HeaderInfo> headers = new ConcurrentHashMap();
    public long nptOffset = -1;
    public long nptTime = -1;
    public AbstractRunnableC1267520iyp ntpAsyncTask;

    /* renamed from: com.bytedance.apm6.consumer.slardar.header.HeaderManager$1, reason: invalid class name */
    public class AnonymousClass1 extends AbstractRunnableC1267520iyp {
        public CallbackRunnable _d_p;
        public final /* synthetic */ InterfaceC1284370jQ0 val$service;

        @Override // java.lang.Runnable
        public void run() {
            throw null;
        }

        public AnonymousClass1(InterfaceC1284370jQ0 interfaceC1284370jQ0) {
        }
    }

    public static HeaderManager getInstance() {
        if (sInstance == null) {
            synchronized (HeaderManager.class) {
                if (sInstance == null) {
                    sInstance = new HeaderManager();
                }
            }
        }
        return sInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init() {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm6.consumer.slardar.header.HeaderManager.init():void");
    }

    private void saveHeaderInfo(HeaderInfo headerInfo) {
        String strValueOf = String.valueOf(HeaderUtils.getUniqueHeaderId());
        this.headers.put(strValueOf, headerInfo);
        this.currentHeaderInfo = headerInfo;
        HeaderStoreManager.getInstance().saveHeaderInfo(strValueOf, headerInfo);
    }

    public HeaderInfo getHeaderInfo(String str) {
        HeaderInfo headerInfo;
        if (this.headers.containsKey(str)) {
            headerInfo = this.headers.get(str);
        } else {
            headerInfo = HeaderStoreManager.getInstance().getHeaderInfo(str);
            if (headerInfo != null) {
                this.headers.put(str, headerInfo);
            } else {
                return this.currentHeaderInfo;
            }
        }
        updateHeaderInfo(headerInfo);
        return headerInfo;
    }

    private void updateHeaderInfo(HeaderInfo headerInfo) {
        if (headerInfo == null) {
            return;
        }
        if (TextUtils.isEmpty(headerInfo.getDeviceId())) {
            headerInfo.setDeviceId(ApmContext.getDeviceId());
        }
        if (ApmContext.LIZJ != null) {
            headerInfo.setDynamicExtra(null);
        }
        long j = this.nptTime;
        if (j != -1) {
            headerInfo.setNtpTime(j);
            headerInfo.setNtpOffset(this.nptOffset);
        }
        if (C1284350jPy.LIZ()) {
            C1284320jPv.LIZ(Constants.TAG, "nptTime:" + this.nptTime + " nptOffset:" + this.nptOffset);
        }
        headerInfo.setUid(ApmContext.LJI());
        headerInfo.setConfigTime(ApmContext.LJIILLIIL);
        HeaderInfo headerInfo2 = this.currentHeaderInfo;
        if (headerInfo2 != null) {
            headerInfo.setCurrentUpdateVersionCode(headerInfo2.getUpdateVersionCode());
        }
    }
}
