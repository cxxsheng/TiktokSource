package com.tt.miniapp.titlemenu.item;

import android.graphics.drawable.Drawable;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.feedback.FeedbackService;
import com.tt.miniapp.titlemenu.MenuHelper;
import com.tt.miniapphost.process.HostProcessBridge;

/* loaded from: classes4.dex */
public class RecordProblemMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "record_problem";
    }

    private boolean isFeedbackSwitchOn() {
        return ((FeedbackService) getAppContext().getService(FeedbackService.class)).getFeedbackLogSwitch();
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        if (isFeedbackSwitchOn()) {
            return ResUtils.getDrawable(R.drawable.__res_0x7f084668);
        }
        return ResUtils.getDrawable(R.drawable.__res_0x7f08467f);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        if (isFeedbackSwitchOn()) {
            return this.applicationContext.getString(R.string.__res_0x7f115995);
        }
        return this.applicationContext.getString(R.string.__res_0x7f115a74);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        if (getAppContext().getAppInfo().isLocalTest() && HostProcessBridge.enableUploadFeedback()) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && schemeInfo.isLocalTest()) {
            if (isFeedbackSwitchOn()) {
                MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_record_issues_finish_click");
            } else {
                MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_record_issues_start_click");
            }
            ((FeedbackService) getAppContext().getService(FeedbackService.class)).setFeedbackLogSwitch(!isFeedbackSwitchOn());
        }
        dismissMenuDialog();
    }

    public RecordProblemMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
