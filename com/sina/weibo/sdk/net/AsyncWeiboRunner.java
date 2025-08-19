package com.sina.weibo.sdk.net;

import android.content.Context;
import com.GlobalProxyLancet;
import com.sina.weibo.sdk.exception.WeiboException;
import com.sina.weibo.sdk.utils.LogUtil;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;

/* loaded from: classes3.dex */
public class AsyncWeiboRunner {
    public Context mContext;

    public static class AsyncTaskResult<T> {
        public WeiboException error;
        public T result;

        public WeiboException getError() {
            return this.error;
        }

        public T getResult() {
            return this.result;
        }

        public AsyncTaskResult(T t2) {
            this.result = t2;
        }

        public AsyncTaskResult(WeiboException weiboException) {
            this.error = weiboException;
        }
    }

    public AsyncWeiboRunner(Context context) {
        this.mContext = context;
    }

    public static class RequestRunner extends PthreadAsyncTask<Void, Void, AsyncTaskResult<String>> {
        public final Context mContext;
        public final String mHttpMethod;
        public final RequestListener mListener;
        public final WeiboParameters mParams;
        public final String mUrl;

        @Override // android.os.AsyncTask
        public void onPreExecute() {
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(AsyncTaskResult<String> asyncTaskResult) {
            WeiboException error = asyncTaskResult.getError();
            if (error != null) {
                this.mListener.onWeiboException(error);
            } else {
                this.mListener.onComplete(asyncTaskResult.getResult());
            }
        }

        @Override // android.os.AsyncTask
        public AsyncTaskResult<String> doInBackground(Void... voidArr) {
            try {
                return new AsyncTaskResult<>(HttpManager.openUrl(this.mContext, this.mUrl, this.mHttpMethod, this.mParams));
            } catch (WeiboException e) {
                LogUtil.e("ContentValues", e.getMessage());
                return new AsyncTaskResult<>(e);
            }
        }

        public RequestRunner(Context context, String str, WeiboParameters weiboParameters, String str2, RequestListener requestListener) {
            this.mContext = context;
            this.mUrl = str;
            this.mParams = weiboParameters;
            this.mHttpMethod = str2;
            this.mListener = requestListener;
        }
    }

    private void addAction(Context context, String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.sina.weibo.sdk.cmd.WbAppActivator").getMethod("getInstance", Context.class, String.class), null, new Object[]{context, str}).getClass().getMethod("activateApp", new Class[0]), null, new Object[0]);
        } catch (Exception unused) {
        }
    }

    public String request(String str, WeiboParameters weiboParameters, String str2) {
        addAction(this.mContext, weiboParameters.getAppKey());
        return HttpManager.openUrl(this.mContext, str, str2, weiboParameters);
    }

    public void request4RdirectURL(final String str, final WeiboParameters weiboParameters, final String str2, final RequestListener requestListener) {
        ThreadMethodProxy.start(new TransmitThread() { // from class: com.sina.weibo.sdk.net.AsyncWeiboRunner.2
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    com_sina_weibo_sdk_net_AsyncWeiboRunner$2_fork_by_async_run();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public void com_sina_weibo_sdk_net_AsyncWeiboRunner$2_fork_by_async_run() {
                try {
                    String strOpenRedirectUrl4LocationUri = HttpManager.openRedirectUrl4LocationUri(AsyncWeiboRunner.this.mContext, str, str2, weiboParameters);
                    RequestListener requestListener2 = requestListener;
                    if (requestListener2 != null) {
                        requestListener2.onComplete(strOpenRedirectUrl4LocationUri);
                    }
                } catch (WeiboException e) {
                    RequestListener requestListener3 = requestListener;
                    if (requestListener3 != null) {
                        requestListener3.onWeiboException(e);
                    }
                }
            }
        });
    }

    public void requestByThread(final String str, final WeiboParameters weiboParameters, final String str2, final RequestListener requestListener) {
        ThreadMethodProxy.start(new TransmitThread() { // from class: com.sina.weibo.sdk.net.AsyncWeiboRunner.1
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    com_sina_weibo_sdk_net_AsyncWeiboRunner$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public void com_sina_weibo_sdk_net_AsyncWeiboRunner$1_fork_by_async_run() {
                try {
                    String strOpenUrl = HttpManager.openUrl(AsyncWeiboRunner.this.mContext, str, str2, weiboParameters);
                    RequestListener requestListener2 = requestListener;
                    if (requestListener2 != null) {
                        requestListener2.onComplete(strOpenUrl);
                    }
                } catch (WeiboException e) {
                    RequestListener requestListener3 = requestListener;
                    if (requestListener3 != null) {
                        requestListener3.onWeiboException(e);
                    }
                }
            }
        });
    }

    public void requestAsync(String str, WeiboParameters weiboParameters, String str2, RequestListener requestListener) {
        addAction(this.mContext, weiboParameters.getAppKey());
        AsyncTaskHook.execute(new RequestRunner(this.mContext, str, weiboParameters, str2, requestListener), null);
    }

    public String request(String str, boolean z, String str2, String str3, WeiboParameters weiboParameters, String str4) {
        if (z) {
            weiboParameters.put("source", str);
            weiboParameters.setAnonymousCookie(str2);
            return request(str3, weiboParameters, str4);
        }
        return request(str3, weiboParameters, str4);
    }

    public void requestAsync(String str, boolean z, String str2, String str3, WeiboParameters weiboParameters, String str4, RequestListener requestListener) {
        if (z) {
            weiboParameters.put("source", str);
            weiboParameters.setAnonymousCookie(str2);
            requestAsync(str3, weiboParameters, str4, requestListener);
            return;
        }
        requestAsync(str3, weiboParameters, str4, requestListener);
    }
}
