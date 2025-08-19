package com.ss.android.ugc.aweme.miniapp.bdp.service.menu;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.se.contextservice.video.VideoContextService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider;
import com.tt.miniapp.share.ShareExperimentHelper;
import com.tt.miniapp.titlemenu.item.AbsShareMenuItem;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.option.share.ShareInfoModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PaiDouyinMenuItem extends AbsShareMenuItem {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "camera";
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter, com.tt.miniapp.titlemenu.BdpMenuItem
    public final boolean isInteractOperation() {
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f083e6c);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getLabel() {
        String string = this.applicationContext.getString(R.string.__res_0x7f115a24);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.tt.miniapp.titlemenu.item.AbsShareMenuItem, com.tt.miniapp.titlemenu.BdpMenuItem
    public final boolean isItemVisible() {
        MiniAppStatusService miniAppStatusService = (MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class);
        PageCustomModel pageModal = miniAppStatusService.getPageModal(miniAppStatusService.getCurPage());
        if (pageModal != null) {
            return pageModal.getShowVideoShareItem();
        }
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final void onItemClick() {
        final Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            Bundle userInfo = ((MainCustomIpcProvider) HostProcessBridge.getProvider(MainCustomIpcProvider.class)).getUserInfo(getAppContext().getAppInfo().getAppId());
            if (userInfo != null && Intrinsics.areEqual(userInfo.get("isLogin"), Boolean.TRUE)) {
                LIZ(currentActivity);
            } else {
                ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).login(currentActivity, null, new BdpLoginCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.menu.PaiDouyinMenuItem$onItemClick$1$1
                    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                    public final void onCancel(String errorCode, String msg) {
                        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                    public final void onFail(String errorCode, String msg) {
                        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                    public final void onSuccess(BdpUserInfo userInfo2) {
                        Intrinsics.checkNotNullParameter(userInfo2, "userInfo");
                        this.LIZ.LIZ(currentActivity);
                    }
                }, getAppContext().getAppInfo().getAppId());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaiDouyinMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }

    public final void LIZ(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (ShareExperimentHelper.INSTANCE.isSpiltEnable()) {
            ((VideoContextService) getAppContext().getService(VideoContextService.class)).sendVideoPublishEventToJsCore("menu");
            InnerEventHelper.mpVideoPublishClick(getAppContext(), "mp_menu_shoot");
        } else {
            ((ShareService) getAppContext().getService(ShareService.class)).getShareInfo(UGCMonitor.TYPE_VIDEO, "menu", new ShareService.OnGetShareInfoListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.menu.PaiDouyinMenuItem$share$1
                @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService.OnGetShareInfoListener
                public final void LIZ(String errMsg, ShareAppMsgError shareAppMsgError) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                }

                @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService.OnGetShareInfoListener
                public final void onSuccess(JSONObject result) {
                    String str;
                    String str2;
                    String aliasId;
                    ShareInfoModel.ShareExtraInfoModel extra;
                    Intrinsics.checkNotNullParameter(result, "result");
                    ShareInfoModel shareInfoModel = ShareInfoModel.parse(this.LIZ.getAppContext(), result);
                    BdpAppContext appContext = this.LIZ.getAppContext();
                    if (shareInfoModel != null) {
                        str = shareInfoModel.innerChannel;
                        str2 = shareInfoModel.from;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    if (shareInfoModel != null && (extra = shareInfoModel.getExtra()) != null) {
                        aliasId = extra.getAliasId();
                    } else {
                        aliasId = null;
                    }
                    InnerEventHelper.mpShareObserver(appContext, str, str2, "call_host", aliasId, null, true);
                    ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).share(activity, shareInfoModel, null, null);
                }
            });
        }
        dismissMenuDialog();
    }
}
