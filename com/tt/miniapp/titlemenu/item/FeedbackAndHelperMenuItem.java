package com.tt.miniapp.titlemenu.item;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.helo.BdpHeloFeedBackAppInfo;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.feedback.FeedbackService;

/* loaded from: classes4.dex */
public class FeedbackAndHelperMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    public Entrance entrance;

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "feedback_and_helper";
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        return true;
    }

    public enum Entrance {
        NAVIGATION("navigation"),
        MORE("more");

        public String location;

        public String getLocation() {
            return this.location;
        }

        Entrance(String str) {
            this.location = str;
        }
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f08466b);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        if (((FeedbackService) getAppContext().getService(FeedbackService.class)).isReportOpen()) {
            return this.applicationContext.getString(R.string.__res_0x7f1159b6);
        }
        return this.applicationContext.getString(R.string.__res_0x7f1159b5);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        Intent intentCreateFeedBackActivityIntent;
        dismissMenuDialog();
        Event.Builder builder = Event.builder("mp_feedback_click", getAppContext(), null, null);
        builder.kv("entrance", this.entrance.location);
        builder.flush();
        IAppInfo appInfo = getAppContext().getAppInfo();
        BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
        Activity currentActivity = getAppContext().getCurrentActivity();
        if ((bdpMiniAppService == null || !bdpMiniAppService.feedbackIntercept(currentActivity, new BdpHeloFeedBackAppInfo(appInfo.getAppId(), appInfo.getType(), appInfo.getAppName(), appInfo.getVersion(), appInfo.getVersionType()))) && currentActivity != null && (intentCreateFeedBackActivityIntent = ((FeedbackService) getAppContext().getService(FeedbackService.class)).createFeedBackActivityIntent(currentActivity)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intentCreateFeedBackActivityIntent);
        }
    }

    public FeedbackAndHelperMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.entrance = Entrance.NAVIGATION;
    }

    public FeedbackAndHelperMenuItem(BdpAppContext bdpAppContext, Entrance entrance) {
        super(bdpAppContext);
        this.entrance = entrance;
    }
}
