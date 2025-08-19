package com.ss.android.ugc.aweme.miniapp.hostmethod;

import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.TaskModel;
import com.ss.android.ugc.aweme.miniapp_api.model.GidVideoResponse;

/* loaded from: classes30.dex */
public class ShowVideoMethod extends BdpHostMethod {
    public ShowVideoMethod() {
        super("aweme_showVideo");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(final BdpHostMethodParams bdpHostMethodParams, final BdpHostMethodCallback bdpHostMethodCallback) {
        final String strOptString = bdpHostMethodParams.getParams().optString("alias_id");
        final IBaseLibDepend baseLibDepend = MiniAppService.inst().getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.boltsCall(0L, new CallInBackgroundCallback() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.ShowVideoMethod.1
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback
                public final Object onResult(TaskModel taskModel) {
                    try {
                        return baseLibDepend.getVideoGid(strOptString);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.hos4.ShowVideoMethod$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return null;
                    }
                }
            }, new ContinueCallback() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.ShowVideoMethod.2
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback
                public final Object onResult(TaskModel taskModel) {
                    if (!taskModel.isFaulted && taskModel.getResult() != null) {
                        String gid = ((GidVideoResponse) taskModel.getResult()).getData().getGid();
                        if (TextUtils.isEmpty(gid)) {
                            bdpHostMethodCallback.onResponse(ShowVideoMethod.this.buildFail("Video not exist"));
                            return null;
                        }
                        bdpHostMethodParams.getActivity();
                        Intent intent = new Intent();
                        intent.putExtra("id", gid);
                        IRouterDepend routerDepend = MiniAppService.inst().getRouterDepend();
                        if (routerDepend != null) {
                            routerDepend.openAwemeDetailActivity(bdpHostMethodParams.getActivity(), intent);
                        }
                        bdpHostMethodCallback.onResponse(ShowVideoMethod.this.buildOk());
                        return null;
                    }
                    bdpHostMethodCallback.onResponse(ShowVideoMethod.this.buildFail("Network not available"));
                    return null;
                }
            }, true);
        }
    }
}
