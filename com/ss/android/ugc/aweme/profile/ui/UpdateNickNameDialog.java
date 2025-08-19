package com.ss.android.ugc.aweme.profile.ui;

import X.AbstractC815470Vs6;
import X.C1210950hVa;
import X.C817760Vvn;
import X.C819550Vyg;
import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class UpdateNickNameDialog extends UpdateUserInfoDialog {
    public TextView mPolicyDes;

    @Override // com.ss.android.ugc.aweme.profile.ui.UpdateUserInfoDialog
    public int getDialogLayout() {
        return R.layout.__res_0x7f0d2a70;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.UpdateUserInfoDialog
    public void initView() {
        super.initView();
        initPolicyContent();
    }

    private void initPolicyContent() {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f117a55);
        String policyContent = getPolicyContent();
        int iIndexOf = policyContent.indexOf(string);
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(policyContent);
        final int iLIZIZ = C817760Vvn.LIZIZ(R.color.__res_0x7f060156);
        final int iLIZIZ2 = C817760Vvn.LIZIZ(R.color.__res_0x7f0601cc);
        spannableNewSpannable.setSpan(new AbstractC815470Vs6(iLIZIZ, iLIZIZ2) { // from class: X.0Vs7
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(SharePrefCache.inst().getJudgementClauseScheme().getCache());
            }
        }, iIndexOf, string.length() + iIndexOf, 17);
        TextView textView = this.mPolicyDes;
        if (C1210950hVa.LIZIZ == null) {
            C1210950hVa.LIZIZ = new C1210950hVa();
        }
        textView.setMovementMethod(C1210950hVa.LIZIZ);
        this.mPolicyDes.setText(spannableNewSpannable);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.UpdateUserInfoDialog
    public void updateUserInfo() {
        String string;
        EditText editText = this.mNickNameEditText;
        if (editText != null && editText.getText() != null) {
            string = this.mNickNameEditText.getText().toString();
        } else {
            string = "";
        }
        if (!isInValidNickName(string) && this.mUserPresenter != null && this.mUpdateUserInfo != null) {
            if (!TextUtils.equals(string, AccountProxyService.userService().getCurUser().getNickname())) {
                this.mUpdateUserInfo.LIZ = string;
            }
            Map<String, String> mapLIZ = this.mUpdateUserInfo.LIZ();
            ((HashMap) mapLIZ).put("target_user", ProfileManager.VERSION);
            this.mUserPresenter.updateUserInfo(mapLIZ);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("type", C819550Vyg.LIZ(2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_update_alert_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.UpdateNickNameDialog", "com.ss.android.ugc.aweme.profile.ui.UpdateNickNameDialog", "updateUserInfo", "()V", "0");
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
        new UpdateNickNameDialog_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
    }

    public UpdateNickNameDialog(Context context, boolean z) {
        super(context, z);
    }
}
