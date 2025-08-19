package com.ss.android.ugc.aweme.miniapp.hostmethod;

import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.tt.miniapphost.process.HostProcessBridge;

/* loaded from: classes30.dex */
public class ShowVideoListMethod extends BdpHostMethod {
    public ShowVideoListMethod() {
        super("aweme_showVideoDetailList");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final BdpHostMethodResult callSync(final BdpHostMethodParams bdpHostMethodParams) {
        final String strOptString = bdpHostMethodParams.getParams().optString("micro_app_id");
        final String strOptString2 = bdpHostMethodParams.getParams().optString("hashTagName");
        final int iOptInt = bdpHostMethodParams.getParams().optInt("cursor");
        String strOptString3 = bdpHostMethodParams.getParams().optString("type");
        if (TextUtils.equals("fetch_video", strOptString3)) {
            ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).gameVideoHandle(strOptString3, strOptString, strOptString2, iOptInt, null);
        } else if (TextUtils.equals("open_video", strOptString3)) {
            ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).gameVideoHandle(strOptString3, strOptString, strOptString2, iOptInt, new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.ShowVideoListMethod.1
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str, String str2) {
                    if (i == 100) {
                        Intent intent = new Intent();
                        intent.putExtra("micro_game_station_hashtag", strOptString2);
                        intent.putExtra("micro_game_station_id", strOptString);
                        intent.putExtra("micro_game_station_cursor", iOptInt);
                        intent.putExtra("micro_game_station_count", 10);
                        intent.putExtra("id", str2);
                        intent.putExtra("video_from", "mp_page");
                        IRouterDepend routerDepend = MiniAppService.inst().getRouterDepend();
                        if (routerDepend != null) {
                            routerDepend.openAwemeDetailActivity(bdpHostMethodParams.getActivity(), intent);
                        }
                    }
                }
            });
        }
        return buildOk();
    }
}
