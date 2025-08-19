package com.ss.android.ugc.aweme.miniapp.ad;

import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MiniAppAdSdkAdEventDepend implements IAdEventDepend {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.IAdEventDepend
    public final void onEventV3(final String eventName, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdSdkAdEventDepend.onEventV3.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).onEventV3(eventName, jSONObject);
            }
        });
    }

    @Override // com.bytedance.android.ad.sdk.api.IAdEventDepend
    public void onAdEvent(final String str, final String str2, final long j, final long j2, final JSONObject jSONObject, final String str3) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdSdkAdEventDepend.onAdEvent.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).onAdEvent(str, str2, j, j2, jSONObject, str3);
            }
        });
    }
}
