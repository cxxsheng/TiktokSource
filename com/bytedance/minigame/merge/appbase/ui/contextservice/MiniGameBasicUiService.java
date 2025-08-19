package com.bytedance.minigame.merge.appbase.ui.contextservice;

import android.app.Activity;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameBasicUiService extends BasicUiService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameBasicUiService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.ui.contextservice.BasicUiService
    public void hostUIModal(Activity activity, BdpModalConfig modalConfig, BdpShowModalCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(modalConfig, "modalConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(activity, modalConfig, callback);
    }

    @Override // com.bytedance.bdp.appbase.ui.contextservice.BasicUiService
    public void hostUIActionSheet(Activity activity, String str, String[] strArr, String str2, String str3, BdpShowActionSheetCallback bdpShowActionSheetCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showActionSheet(activity, str, strArr, bdpShowActionSheetCallback);
    }
}
