package com.ss.android.ugc.aweme.miniapp.ad;

import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MiniAppAdSdkAdTrackerDepend implements IAdTrackerDepend {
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

    @Override // com.bytedance.android.ad.sdk.api.IAdTrackerDepend
    public void onC2SEvent(final AdTrackEventModel eventModel) {
        Intrinsics.checkNotNullParameter(eventModel, "eventModel");
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdSdkAdTrackerDepend.onC2SEvent.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AdHostIpcProvider adHostIpcProvider = (AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class);
                String json = GsonProtectorUtils.toJson(new Gson(), eventModel);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                adHostIpcProvider.onC2SEvent(json);
            }
        });
    }
}
