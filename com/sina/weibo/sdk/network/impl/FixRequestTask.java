package com.sina.weibo.sdk.network.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.sina.weibo.sdk.net.NetStateManager;
import com.sina.weibo.sdk.network.IRequestIntercept;
import com.sina.weibo.sdk.network.IRequestParam;
import com.sina.weibo.sdk.network.RequestCancelable;
import com.sina.weibo.sdk.network.base.RequestResult;
import com.sina.weibo.sdk.network.base.WbResponse;
import com.sina.weibo.sdk.network.exception.InterceptException;
import com.sina.weibo.sdk.network.exception.SdkException;
import com.sina.weibo.sdk.network.intercept.GlobalInterceptHelper;
import com.sina.weibo.sdk.network.target.Target;
import com.sina.weibo.sdk.utils.LogUtil;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class FixRequestTask<T, R> implements Runnable, RequestCancelable {
    public CallbackRunnable _d_p;
    public FixRequestTask<T, R>.RequestCallback callback = new RequestCallback();
    public IRequestParam param;
    public Class<T> tClass;
    public Target<R> target;

    @Override // com.sina.weibo.sdk.network.RequestCancelable
    public boolean isCancelRequest() {
        return false;
    }

    @Override // com.sina.weibo.sdk.network.RequestCancelable
    public void cancelRequest() throws IOException {
        run();
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        RequestResult requestResult = new RequestResult();
        if (!NetStateManager.isNetworkConnected(this.param.getContext())) {
            LogUtil.e("Task", "FixRequestTask:android.permission.ACCESS_NETWORK_STATE");
            requestResult.setE(new SdkException("android.permission.ACCESS_NETWORK_STATE"));
        }
        if (this.param.needIntercept()) {
            try {
                Bundle bundle = new Bundle();
                HashMap<String, IRequestIntercept> globalIntercept = GlobalInterceptHelper.init().getGlobalIntercept();
                Iterator<String> it = globalIntercept.keySet().iterator();
                while (it.hasNext()) {
                    IRequestIntercept iRequestIntercept = globalIntercept.get(it.next());
                    if (iRequestIntercept != null && iRequestIntercept.needIntercept(this.param, bundle)) {
                        iRequestIntercept.doIntercept(this.param, bundle);
                    }
                }
                Iterator<IRequestIntercept> it2 = this.param.getIntercept().iterator();
                while (it2.hasNext()) {
                    IRequestIntercept next = it2.next();
                    if (next.needIntercept(this.param, bundle)) {
                        next.doIntercept(this.param, bundle);
                    }
                }
                this.param.getGetBundle().putAll(bundle);
                this.param.getPostBundle().putAll(bundle);
            } catch (InterceptException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FixRequestTask:");
                sb.append(e.getMessage());
                LogUtil.e("Task", StringBuilderCache.release(sb));
                requestResult.setE(e);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this.callback);
                QmiHandler.setName2(transmitHandler, "FixRequestTask_run_globalIntercepts");
                Message message = new Message();
                message.obj = requestResult;
                transmitHandler.sendMessage(message);
                return;
            }
        }
        try {
            WbResponse wbResponseRequest = RequestEngine.request(this.param);
            R rTransResponse = this.target.transResponse(wbResponseRequest);
            this.target.onRequestSuccessBg(rTransResponse);
            requestResult.setResponse(rTransResponse);
            try {
                InputStream inputStreamByteStream = wbResponseRequest.body().byteStream();
                if (inputStreamByteStream != null) {
                    inputStreamByteStream.close();
                }
            } catch (Exception unused) {
            }
        } catch (Exception e2) {
            requestResult.setE(e2);
        }
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this.callback);
        QmiHandler.setName2(transmitHandler2, "FixRequestTask_run_bundle");
        Message message2 = new Message();
        message2.obj = requestResult;
        transmitHandler2.sendMessage(message2);
    }

    public class RequestCallback implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                return com_sina_weibo_sdk_network_impl_FixRequestTask$RequestCallback_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public RequestCallback() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean com_sina_weibo_sdk_network_impl_FixRequestTask$RequestCallback_fork_by_async_handleMessage(Message message) {
            RequestResult requestResult = (RequestResult) message.obj;
            Target<R> target = FixRequestTask.this.target;
            if (target != null) {
                target.onRequestDone();
                if (requestResult.getE() != null) {
                    FixRequestTask.this.target.onFailure(requestResult.getE());
                    FixRequestTask.this.target.onError();
                    return false;
                }
                FixRequestTask.this.target.onRequestSuccess(requestResult.getResponse());
                return false;
            }
            return false;
        }
    }

    public FixRequestTask(IRequestParam iRequestParam, Target<R> target) {
        this.param = iRequestParam;
        this.target = target;
    }
}
