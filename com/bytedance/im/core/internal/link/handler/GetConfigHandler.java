package com.bytedance.im.core.internal.link.handler;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.GetConfigsRequestBody;
import com.bytedance.im.core.proto.GetConfigsResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class GetConfigHandler extends IMBaseHandler<Void> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (useHandlerExecutor(128)) {
            return ExecutorType.NORM_PRIORITY_SINGLE;
        }
        return null;
    }

    public final void G3() {
        RequestBody.Builder builder = new RequestBody.Builder();
        builder.get_configs_body(new GetConfigsRequestBody.Builder().build());
        C3(builder.build(), new Object[0]);
    }

    public final void F3() {
        Integer num;
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZ(context, "im_request_api_opt", false, false)) {
            byte[] bytes = getSPUtils().a.getBytes("config_response", null);
            if (bytes != null) {
                try {
                    GetConfigsResponseBody getConfigsResponseBodyDecode = GetConfigsResponseBody.ADAPTER.decode(bytes);
                    if (getConfigsResponseBodyDecode != null && (num = getConfigsResponseBodyDecode.version) != null) {
                        int iIntValue = num.intValue();
                        IMSdkContext context2 = this.imSdkContext;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        ABSettingsManager.LIZ.getClass();
                        if (iIntValue >= ABSettingsManager.LIZIZ(context2, "im_config_version", 0, true)) {
                            getCloudConfig().loadConfig(getConfigsResponseBodyDecode.configs);
                            if (ThreadUtils.LIZIZ()) {
                                n3(null);
                                return;
                            } else {
                                getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.GetConfigHandler.3
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        GetConfigHandler.this.n3(null);
                                    }
                                });
                                return;
                            }
                        }
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.get45", "gloccon", "java/io/IOException", ProfileManager.VERSION);
                }
            }
            G3();
            return;
        }
        G3();
    }

    public GetConfigHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_CONFIGS.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_configs_body != null) {
            return true;
        }
        return false;
    }

    public GetConfigHandler(IMSdkContext iMSdkContext, IRequestListener<Void> iRequestListener) {
        super(IMCMD.GET_CONFIGS.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        boolean z;
        GetConfigsResponseBody getConfigsResponseBody;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            getConfigsResponseBody = requestItem.e.body.get_configs_body;
        } else {
            getConfigsResponseBody = null;
        }
        if (ThreadUtils.LIZIZ()) {
            if (z) {
                getCloudConfig().loadConfig(getConfigsResponseBody.configs);
                getSPUtils().a.putBytes("config_response", GetConfigsResponseBody.ADAPTER.encode(getConfigsResponseBody));
                n3(null);
                return;
            }
            k3(requestItem);
            return;
        }
        if (z) {
            getCloudConfig().loadConfig(getConfigsResponseBody.configs);
            getSPUtils().a.putBytes("config_response", GetConfigsResponseBody.ADAPTER.encode(getConfigsResponseBody));
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.GetConfigHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GetConfigHandler.this.n3(null);
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.GetConfigHandler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GetConfigHandler.this.k3(requestItem);
            }
        });
    }
}
