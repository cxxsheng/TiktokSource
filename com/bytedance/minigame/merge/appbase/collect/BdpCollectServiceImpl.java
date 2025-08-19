package com.bytedance.minigame.merge.appbase.collect;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectService;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectShowInfo;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.android.ugc.aweme.R;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpCollectServiceImpl implements BdpGameCollectService {
    public BdpGameCollectShowInfo miniAppCollectShowInfo;
    public BdpGameCollectShowInfo miniGameCollectShowInfo;

    @Override // com.byted.mgl.merge.service.api.collect.BdpGameCollectService
    public BdpGameCollectShowInfo getBdpCollectShowInfo(Context context, boolean z) {
        if (z) {
            if (this.miniGameCollectShowInfo == null) {
                BdpGameCollectShowInfo.Builder builder = new BdpGameCollectShowInfo.Builder();
                builder.setCollectText(UIUtils.getString(context, R.string.__res_0x7f115c9b));
                builder.setRemoveCollectText(UIUtils.getString(context, R.string.__res_0x7f115cc5));
                builder.setLoginHintText(UIUtils.getString(context, R.string.__res_0x7f115c99));
                builder.setCollectSuccessText(UIUtils.getString(context, R.string.__res_0x7f115c9a));
                builder.setCollectFailText(UIUtils.getString(context, R.string.__res_0x7f115c93));
                builder.setRemoveSuccessText(UIUtils.getString(context, R.string.__res_0x7f115cc6));
                builder.setRemoveFailText(UIUtils.getString(context, R.string.__res_0x7f115cc4));
                builder.setEntranceVisible(true);
                this.miniGameCollectShowInfo = builder.build();
            }
            return this.miniGameCollectShowInfo;
        }
        if (this.miniAppCollectShowInfo == null) {
            BdpGameCollectShowInfo.Builder builder2 = new BdpGameCollectShowInfo.Builder();
            builder2.setCollectText(UIUtils.getString(context, R.string.__res_0x7f115c9b));
            builder2.setRemoveCollectText(UIUtils.getString(context, R.string.__res_0x7f115cc5));
            builder2.setLoginHintText(UIUtils.getString(context, R.string.__res_0x7f115c99));
            builder2.setCollectSuccessText(UIUtils.getString(context, R.string.__res_0x7f115c9a));
            builder2.setCollectFailText(UIUtils.getString(context, R.string.__res_0x7f115c93));
            builder2.setRemoveSuccessText(UIUtils.getString(context, R.string.__res_0x7f115cc6));
            builder2.setRemoveFailText(UIUtils.getString(context, R.string.__res_0x7f115cc4));
            builder2.setEntranceVisible(true);
            this.miniAppCollectShowInfo = builder2.build();
        }
        return this.miniAppCollectShowInfo;
    }

    @Override // com.byted.mgl.merge.service.api.collect.BdpGameCollectService
    public boolean handleCollectResult(boolean z, boolean z2, String str, boolean z3, Activity activity, String str2, String str3, String str4, String str5, JSONObject jSONObject) {
        if (z) {
            Application hostApplication = HostAppInfoUtil.getHostApplication();
            ToastManager.getGlobalInstance().showToast(hostApplication, getBdpCollectShowInfo(hostApplication, z3).getCollectSuccessText(), 1500L, BdpToast.TOAST_ICON_TYPE_SUCCESS);
            return true;
        }
        return false;
    }
}
