package com.tt.miniapp.component.nativeview.livepreview.request;

import X.C0JV6;
import X.C0JV7;
import X.C0JV8;
import X.C2230221CAn;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapphost.bcauth.BCAuthHelper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LivePreviewRequester extends C0JV6 {
    public final String TAG = "api_LivePreviewRequester";

    public interface GetPreviewListener {
        void onError(int i, String str);

        void onSucceed(C2230221CAn c2230221CAn);
    }

    public final void getPreview(final BdpAppContext appContext, final String anchorId, final String appId, final long j, final long j2, final String openId, final String str, final String str2, final String str3, final WeakReference<GetPreviewListener> weakListener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(weakListener, "weakListener");
        if (DebugUtil.DEBUGLOG) {
            String str4 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPreview anchorId:");
            sb.append(anchorId);
            sb.append(" appId:");
            sb.append(appId);
            sb.append(" aid:");
            sb.append(j);
            sb.append(" scene:");
            sb.append(j2);
            sb.append(" openId:");
            sb.append(openId);
            sb.append(" deviceId:");
            sb.append(str);
            sb.append(" devicePlatform:");
            sb.append(str2);
            sb.append(" versionCode:");
            sb.append(str3);
            BdpLogger.i(str4, StringBuilderCache.release(sb));
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.component.nativeview.livepreview.request.LivePreviewRequester.getPreview.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!NetUtil.isConnect(appContext.getApplicationContext())) {
                    GetPreviewListener getPreviewListener = weakListener.get();
                    if (getPreviewListener == null) {
                        BdpLogger.w(this.TAG, "getPreview listener is null");
                        return;
                    } else {
                        getPreviewListener.onError(5, "network error");
                        return;
                    }
                }
                C0JV8 c0jv8 = new C0JV8(anchorId, appId, j, j2, String.valueOf(new BCAuthHelper(appContext).shouldApplyBCAuth("showLivePreview")));
                c0jv8.LJI = openId;
                c0jv8.LJII = str;
                c0jv8.LJIIIIZZ = str2;
                c0jv8.LJIIIZ = str3;
                LivePreviewRequester livePreviewRequester = this;
                C0JV7 c0jv7 = new C0JV7(c0jv8);
                final LivePreviewRequester livePreviewRequester2 = this;
                final WeakReference<GetPreviewListener> weakReference = weakListener;
                livePreviewRequester.requestGetPreview(c0jv7, new RequestCallback<C2230221CAn>() { // from class: com.tt.miniapp.component.nativeview.livepreview.request.LivePreviewRequester.getPreview.1.1
                    @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
                    public void onResult(NetResult<C2230221CAn> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (DebugUtil.DEBUGLOG) {
                            String str5 = livePreviewRequester2.TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("getPreview result:");
                            sb2.append(result.origin);
                            BdpLogger.i(str5, StringBuilderCache.release(sb2));
                        }
                        GetPreviewListener getPreviewListener2 = weakReference.get();
                        if (getPreviewListener2 == null) {
                            BdpLogger.w(livePreviewRequester2.TAG, "getPreview listener is null");
                            return;
                        }
                        C2230221CAn c2230221CAn = result.data;
                        if (c2230221CAn != null) {
                            Intrinsics.checkNotNull(c2230221CAn);
                            if (c2230221CAn.LIZ == 0) {
                                C2230221CAn c2230221CAn2 = result.data;
                                Intrinsics.checkNotNull(c2230221CAn2);
                                getPreviewListener2.onSucceed(c2230221CAn2);
                                return;
                            }
                        }
                        ErrorInfo errorInfo = result.errInfo;
                        getPreviewListener2.onError(errorInfo.errCode, errorInfo.msg);
                    }
                });
            }
        });
    }
}
