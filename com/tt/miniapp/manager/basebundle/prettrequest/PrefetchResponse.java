package com.tt.miniapp.manager.basebundle.prettrequest;

import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class PrefetchResponse {
    public static final Companion Companion = new Companion();
    public AtomicInteger consumedCount;
    public boolean isConsumed;
    public boolean isLocked;
    public final Lazy lock$delegate;
    public BdpNetResponse resp;
    public PrefetchResponse waitRespWrap;

    public final BdpNetResponse getResp() {
        return this.resp;
    }

    public final boolean isConsumed() {
        return this.isConsumed;
    }

    private final Object getLock() {
        return this.lock$delegate.getValue();
    }

    public final int getConsumedCount() {
        return this.consumedCount.get();
    }

    public final void onConsumed() {
        this.isConsumed = true;
        this.consumedCount.incrementAndGet();
    }

    public final boolean canWrite() {
        BdpNetResponse bdpNetResponse = this.resp;
        if (bdpNetResponse.getThrowable() == null && bdpNetResponse.bytes() != null) {
            return true;
        }
        return false;
    }

    public final boolean usable() {
        PrefetchResponse prefetchResponse;
        BdpNetResponse bdpNetResponse;
        if (this.resp.isSuccessful() || ((prefetchResponse = this.waitRespWrap) != null && (bdpNetResponse = prefetchResponse.resp) != null && bdpNetResponse.isSuccessful())) {
            return true;
        }
        return false;
    }

    public final void unlock() {
        if (this.resp.getCode() == -100) {
            synchronized (getLock()) {
                try {
                    this.isLocked = false;
                    getLock().notifyAll();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.man.bas3.pre5.pre70", "unl1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public final BdpNetResponse waitResponseIfNecessary() {
        boolean z;
        if (this.resp.getCode() != -100) {
            return this.resp;
        }
        synchronized (getLock()) {
            if (this.waitRespWrap == null) {
                z = true;
            } else {
                z = false;
            }
            this.isLocked = z;
            if (z) {
                try {
                    getLock().wait(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.man.bas3.pre5.pre70", "wares1ifnec", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        PrefetchResponse prefetchResponse = this.waitRespWrap;
        if (prefetchResponse != null) {
            return prefetchResponse.resp;
        }
        return null;
    }

    public PrefetchResponse(BdpNetResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.consumedCount = new AtomicInteger(0);
        this.lock$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(129));
        this.resp = response;
    }

    public final void onNetworkResponse(PrefetchResponse networkResponse) {
        Intrinsics.checkNotNullParameter(networkResponse, "networkResponse");
        if (this.resp.getCode() == -100 && networkResponse.resp.getCode() != -100) {
            synchronized (getLock()) {
                this.waitRespWrap = networkResponse;
                unlock();
            }
        }
    }

    public final void writeToFile(PrefetchFile file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!canWrite()) {
            return;
        }
        BdpNetResponse bdpNetResponse = this.resp;
        file.writeInt(bdpNetResponse.getCode());
        List<BdpNetHeaders.Header> headerList = bdpNetResponse.getHeaders().getHeaderList();
        file.writeInt(headerList.size());
        for (BdpNetHeaders.Header header : headerList) {
            String name = header.getName();
            String value = header.getValue();
            file.writeString(name);
            file.writeString(value);
        }
        file.writeString(bdpNetResponse.getLibType().getValue());
        file.writeString(bdpNetResponse.getUrl());
        file.writeString(bdpNetResponse.getMessage());
        file.writeString(bdpNetResponse.contentType());
        if (bdpNetResponse.bytes() != null) {
            byte[] bArrBytes = bdpNetResponse.bytes();
            if (bArrBytes != null) {
                file.writeInt(bArrBytes.length);
                file.write(bArrBytes);
                return;
            }
            return;
        }
        file.writeInt(0);
    }

    /* loaded from: classes4.dex */
    public static final class Companion {
        public final PrefetchResponse readFromFile(PrefetchFile file) {
            String string;
            Intrinsics.checkNotNullParameter(file, "file");
            int i = file.readInt();
            int i2 = file.readInt();
            BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
            for (int i3 = 0; i3 < i2; i3++) {
                String string2 = file.readString();
                if (string2 != null && (string = file.readString()) != null) {
                    builder.addHeader(string2, string);
                }
            }
            BdpRequestType.Companion companion = BdpRequestType.Companion;
            String string3 = file.readString();
            String str = "";
            if (string3 == null) {
                string3 = "";
            }
            BdpRequestType bdpRequestTypeFrom = companion.from(string3);
            String string4 = file.readString();
            if (string4 == null) {
                string4 = "";
            }
            String string5 = file.readString();
            if (string5 == null) {
                string5 = "";
            }
            String string6 = file.readString();
            if (string6 != null) {
                str = string6;
            }
            int i4 = file.readInt();
            byte[] bArr = new byte[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                bArr[i5] = 0;
            }
            file.read(bArr, 0, i4);
            return new PrefetchResponse(new BdpNetResponse(i, string5, string4, builder.build(), new BdpResponseBody(str, i4, new ByteArrayInputStream(bArr)), null, bdpRequestTypeFrom, new BdpNetworkMetric(), new HashMap()));
        }
    }
}
