package com.bytedance.im.core.model;

import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes37.dex */
public class LeakMsgRepairModelDeprecated extends MultiInstanceBaseObject {
    public final String a;
    public final LeakMsgRepairInfo b;

    /* renamed from: com.bytedance.im.core.model.LeakMsgRepairModelDeprecated$2, reason: invalid class name */
    public class AnonymousClass2 implements IRequestListener<LeakMsgRepairToOldInfo> {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ CountDownLatch b;

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
            LeakMsgRepairModelDeprecated leakMsgRepairModelDeprecated = LeakMsgRepairModelDeprecated.this;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("repairDBOlderToBase onFailure, cid:");
            sb.append(LeakMsgRepairModelDeprecated.this.a);
            sb.append(", error:");
            sb.append(iMError);
            leakMsgRepairModelDeprecated.loge(StringBuilderCache.release(sb));
            this.a[0] = false;
            this.b.countDown();
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(LeakMsgRepairToOldInfo leakMsgRepairToOldInfo) {
            boolean z;
            LeakMsgRepairToOldInfo leakMsgRepairToOldInfo2 = leakMsgRepairToOldInfo;
            LeakMsgRepairModelDeprecated leakMsgRepairModelDeprecated = LeakMsgRepairModelDeprecated.this;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(LeakMsgRepairModelDeprecated.this.a);
            sb.append(", result:");
            sb.append(leakMsgRepairToOldInfo2);
            leakMsgRepairModelDeprecated.logi(StringBuilderCache.release(sb));
            LeakMsgRepairModelDeprecated.this.b.LJJIIJZLJL = leakMsgRepairToOldInfo2;
            boolean[] zArr = this.a;
            if (leakMsgRepairToOldInfo2 != null && leakMsgRepairToOldInfo2.LIZ) {
                z = true;
            } else {
                z = false;
            }
            zArr[0] = z;
            this.b.countDown();
        }

        public AnonymousClass2(boolean[] zArr, CountDownLatch countDownLatch) {
            this.a = zArr;
            this.b = countDownLatch;
        }
    }

    /* renamed from: com.bytedance.im.core.model.LeakMsgRepairModelDeprecated$3, reason: invalid class name */
    public class AnonymousClass3 implements IRequestListener<LoadMsgByIndexV2RangeResult> {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ Range b;
        public final /* synthetic */ List c;
        public final /* synthetic */ CountDownLatch d;

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
            this.a[0] = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b.toString());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(iMError);
            String strRelease = StringBuilderCache.release(sb);
            LeakMsgRepairModelDeprecated leakMsgRepairModelDeprecated = LeakMsgRepairModelDeprecated.this;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("repairByRange onFailure, cid:");
            sb2.append(LeakMsgRepairModelDeprecated.this.a);
            sb2.append(", info:");
            sb2.append(strRelease);
            leakMsgRepairModelDeprecated.loge(StringBuilderCache.release(sb2));
            this.c.add(strRelease);
            this.d.countDown();
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult) {
            LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult2 = loadMsgByIndexV2RangeResult;
            this.a[0] = loadMsgByIndexV2RangeResult2.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(loadMsgByIndexV2RangeResult2);
            String strRelease = StringBuilderCache.release(sb);
            LeakMsgRepairModelDeprecated leakMsgRepairModelDeprecated = LeakMsgRepairModelDeprecated.this;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cid:");
            sb2.append(LeakMsgRepairModelDeprecated.this.a);
            sb2.append(", info:");
            sb2.append(strRelease);
            leakMsgRepairModelDeprecated.logi(StringBuilderCache.release(sb2));
            this.c.add(strRelease);
            if (loadMsgByIndexV2RangeResult2.LJ.isValid()) {
                LeakMsgRepairModelDeprecated leakMsgRepairModelDeprecated2 = LeakMsgRepairModelDeprecated.this;
                String str = leakMsgRepairModelDeprecated2.a;
                Range range = loadMsgByIndexV2RangeResult2.LJ;
                synchronized (leakMsgRepairModelDeprecated2) {
                    leakMsgRepairModelDeprecated2.getLeakMsgRepairModelMultiInstanceExt().h3(str, range);
                }
            }
            this.d.countDown();
        }

        public AnonymousClass3(boolean[] zArr, Range range, List list, CountDownLatch countDownLatch) {
            this.a = zArr;
            this.b = range;
            this.c = list;
            this.d = countDownLatch;
        }
    }

    public LeakMsgRepairModelDeprecated(IMSdkContext iMSdkContext, String str) {
        super(iMSdkContext);
        this.b = new LeakMsgRepairInfo();
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.bytedance.im.core.model.LeakMsgRepairModelDeprecated.1
            @Override // android.os.Handler
            public final void handleMessage(android.os.Message message) {
                try {
                    StackCarrier.replay(message);
                    QmiHandler.removeMessages2(this, 1);
                    IMPerfMonitor iMPerfMonitor = LeakMsgRepairModelDeprecated.this.getIMPerfMonitor();
                    LeakMsgRepairModelDeprecated leakMsgRepairModelDeprecated = LeakMsgRepairModelDeprecated.this;
                    iMPerfMonitor.S3(leakMsgRepairModelDeprecated.a, leakMsgRepairModelDeprecated.b, true);
                } finally {
                    StackCarrier.restore();
                }
            }
        }, "LeakMsgRepairModelDeprecated_<init>_mTimeoutHandler");
        this.a = str;
    }
}
