package com.bytedance.bdp.appbase.network.wrapper;

import X.C1C4A;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import android.util.Pair;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpNetCallback;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.IBdpNetCall;
import com.bytedance.bdp.appbase.network.wrapper.BdpHostCallWrapper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostNetCallback;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpHostCallWrapper implements IBdpNetCall {
    public static final Lazy<Application> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(202));
    public static final Lazy<Boolean> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(203));
    public final BdpNetRequest LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public final BdpNetworkMetric LIZLLL;
    public BdpNetResponse LJ;
    public final IBdpHostNetCall LJFF;
    public volatile boolean LJI;

    @Override // com.bytedance.bdp.appbase.network.IBdpNetCall
    public final BdpNetRequest getRequest() {
        return this.LIZ;
    }

    @Override // com.bytedance.bdp.appbase.network.IBdpNetCall
    public final void cancel() {
        BdpLogger.i("BdpHostCallWrapper", "cancel");
        this.LIZJ = true;
        this.LJFF.cancel();
    }

    @Override // com.bytedance.bdp.appbase.network.IBdpNetCall
    public final BdpNetResponse execute() {
        if (this.LIZIZ) {
            return BdpRequestHelper.INSTANCE.buildNativeErrorResponse(this.LIZ.getUrl(), -201, "call has requested", this.LIZ.getRequestLibType());
        }
        this.LIZIZ = true;
        return LIZIZ(this.LJFF.execute());
    }

    public final void LIZ() {
        BdpNetResponse bdpNetResponse = this.LJ;
        if (bdpNetResponse != null) {
            if ((bdpNetResponse.getBody() == null || bdpNetResponse.getBody().isClosed() || bdpNetResponse.getBody().isReadFinished()) && !this.LJI) {
                this.LJI = true;
                this.LIZLLL.update(this.LJFF.collectMetric());
                if (this.LIZ.getReportMonitor()) {
                    BdpNetworkEventHelper bdpNetworkEventHelper = BdpNetworkEventHelper.INSTANCE;
                    BdpNetRequest bdpNetRequest = this.LIZ;
                    BdpNetResponse bdpNetResponse2 = this.LJ;
                    Intrinsics.checkNotNull(bdpNetResponse2);
                    bdpNetworkEventHelper.mpNetMonitor(bdpNetRequest, bdpNetResponse2, this.LIZJ);
                }
            }
        }
    }

    @Override // com.bytedance.bdp.appbase.network.IBdpNetCall
    public final void enqueue(final BdpNetCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZIZ) {
            callback.onResponse(BdpRequestHelper.INSTANCE.buildNativeErrorResponse(this.LIZ.getUrl(), -201, "call has requested", this.LIZ.getRequestLibType()));
        } else {
            this.LIZIZ = true;
            this.LJFF.enqueue(new BdpHostNetCallback() { // from class: X.1C3x
                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpHostNetCallback
                public final void onHostResponse(BdpHostResponse hostResponse) {
                    Intrinsics.checkNotNullParameter(hostResponse, "hostResponse");
                    callback.onResponse(this.LIZ.LIZIZ(hostResponse));
                }
            });
        }
    }

    public final BdpNetResponse LIZIZ(BdpHostResponse bdpHostResponse) {
        BdpResponseBody bdpResponseBody;
        int code;
        final BdpResponseBody body = bdpHostResponse.getBody();
        if (body != null) {
            bdpResponseBody = new BdpResponseBody(this, body) { // from class: X.1C3v
                public final BdpResponseBody a;
                public final /* synthetic */ BdpHostCallWrapper b;

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody
                public final long contentLength() {
                    return this.a.contentLength();
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody
                public final String contentType() {
                    return this.a.contentType();
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody
                public final boolean isClosed() {
                    return this.a.isClosed();
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody
                public final boolean isReadFinished() {
                    return this.a.isReadFinished();
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody
                public final long readLength() {
                    return this.a.readLength();
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody
                public final byte[] bytes() {
                    try {
                        return this.a.bytes();
                    } finally {
                        this.b.LIZ();
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    try {
                        this.a.close();
                    } finally {
                        this.b.LIZ();
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody, java.io.InputStream
                public final int read() {
                    try {
                        return this.a.read();
                    } finally {
                        this.b.LIZ();
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody
                public final boolean safeClose() {
                    try {
                        return super.safeClose();
                    } finally {
                        this.b.LIZ();
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody
                public final String stringBody() {
                    try {
                        return this.a.stringBody();
                    } finally {
                        this.b.LIZ();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(body.contentType(), body.contentLength(), body);
                    Intrinsics.checkNotNullParameter(body, "res");
                    this.b = this;
                    this.a = body;
                }
            };
        } else {
            bdpResponseBody = null;
        }
        if (bdpHostResponse.getThrowable() != null) {
            BdpRequestHelper bdpRequestHelper = BdpRequestHelper.INSTANCE;
            Throwable throwable = bdpHostResponse.getThrowable();
            Intrinsics.checkNotNull(throwable);
            code = bdpRequestHelper.buildNativeErrorCode(throwable);
        } else {
            code = bdpHostResponse.getCode();
        }
        BdpNetResponse bdpNetResponse = new BdpNetResponse(code, bdpHostResponse.getMessage(), bdpHostResponse.getUrl(), bdpHostResponse.getHeaders(), bdpResponseBody, bdpHostResponse.getThrowable(), this.LIZ.getRequestLibType(), this.LIZLLL, this.LIZ.getExtraInfo());
        this.LJ = bdpNetResponse;
        if (bdpNetResponse.isSuccessful()) {
            BdpLogger.i("BdpHostCallWrapper", "request", this.LIZ, "response", bdpNetResponse);
        } else {
            BdpLogger.e("BdpHostCallWrapper", "request", this.LIZ, "response", bdpNetResponse, Log.getStackTraceString(bdpNetResponse.getThrowable()));
        }
        LIZ();
        return bdpNetResponse;
    }

    public BdpHostCallWrapper(Context mContext, BdpNetRequest mBdpRequest) {
        Pair<String, String> dyeRequestTagHeader;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mBdpRequest, "mBdpRequest");
        this.LIZ = mBdpRequest;
        this.LIZLLL = new BdpNetworkMetric();
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder(mBdpRequest.getHeaders());
        if (mBdpRequest.getAddBdpCommonParams()) {
            for (Map.Entry<String, String> entry : BdpRequestHelper.INSTANCE.getBdpCommonParams(mBdpRequest.getAppInfo()).entrySet()) {
                builder.replaceHeader(entry.getKey(), entry.getValue());
            }
        }
        if (this.LIZ.getRequestLibType() == BdpRequestType.PURETTNET) {
            builder.addHeader("x-metasec-bypass-ttnet-features", ProfileManager.VERSION);
            builder.addHeader("x-tt-bypass-dp", ProfileManager.VERSION);
            builder.addHeader("bypass-boe", ProfileManager.VERSION);
            builder.addHeader("bdp_ttnet_request_type", "raw");
        }
        if (this.LIZ.getRequestLibType() == BdpRequestType.HOST && !this.LIZ.getAddHostSecurityParams()) {
            builder.replaceHeader("x-metasec-mode", ProfileManager.VERSION);
        }
        if (this.LIZ.getDyeTagType() != null && (dyeRequestTagHeader = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getDyeRequestTagHeader(this.LIZ.getDyeTagType().booleanValue())) != null) {
            Object obj = dyeRequestTagHeader.first;
            Intrinsics.checkNotNullExpressionValue(obj, "dyeHeader.first");
            Object obj2 = dyeRequestTagHeader.second;
            Intrinsics.checkNotNullExpressionValue(obj2, "dyeHeader.second");
            builder.addHeader((String) obj, (String) obj2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("增加染色: ");
            sb.append(dyeRequestTagHeader);
            BdpLogger.i("BdpHostCallWrapper", StringBuilderCache.release(sb));
        }
        String appId = this.LIZ.getAppId();
        if (appId == null) {
            IAppInfo appInfo = this.LIZ.getAppInfo();
            if (appInfo != null) {
                appId = appInfo.getAppId();
            } else {
                appId = null;
            }
        }
        C1C4A.LIZ(builder, appId, this.LIZ.getFrom());
        BdpHostRequest bdpHostRequest = new BdpHostRequest(this.LIZ.getUrl(), this.LIZ.getMethod(), this.LIZ.getPriority(), this.LIZ.getResponseStreaming(), this.LIZ.getAddHostCommonParams(), this.LIZ.getAddHostMd5Stub(), this.LIZ.getWithRequestEncrypt(), builder.build(), this.LIZ.getRequestBody(), this.LIZ.getConnectTimeOut(), this.LIZ.getReadTimeOut(), this.LIZ.getWriteTimeOut());
        bdpHostRequest.setUri(this.LIZ.getUri());
        IBdpHostNetCall iBdpHostNetCallNewCall = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).newCall(bdpHostRequest);
        Intrinsics.checkNotNullExpressionValue(iBdpHostNetCallNewCall, "getInst().getService(Bdp…).newCall(bdpHostRequest)");
        this.LJFF = iBdpHostNetCallNewCall;
    }
}
