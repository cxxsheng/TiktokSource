package com.ss.android.ugc.aweme.profile.ui;

import X.C05P3;
import X.C0W3E;
import X.C108Q;
import X.C10W6;
import X.C817760Vvn;
import X.C819530Vye;
import X.C819580Vyj;
import Y.ACListenerS56S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.UpdateUserInfoDialog;

/* loaded from: classes13.dex */
public abstract class UpdateUserInfoDialog extends AppCompatDialog implements C108Q {
    public ImageView mClose;
    public TextView mConfirmUpdate;
    public boolean mIsFromProfile;
    public EditText mNickNameEditText;
    public C819580Vyj mUpdateUserInfo;
    public User mUser;
    public UserPresenter mUserPresenter;

    public abstract int getDialogLayout();

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
    }

    public abstract void updateUserInfo();

    private void initPresenter() {
        UserPresenter userPresenter = new UserPresenter();
        this.mUserPresenter = userPresenter;
        userPresenter.bindView(this);
    }

    public void initData() {
        this.mUser = AccountProxyService.userService().getCurUser();
        this.mUpdateUserInfo = new C819580Vyj();
    }

    public void initView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mConfirmUpdate, new ACListenerS56S0100000_19(this, 67));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mClose, new ACListenerS56S0100000_19(this, 68));
        initNickNameEdit();
    }

    private void initNickNameEdit() {
        String strLJFF = C10W6.LJFF(this.mUser);
        this.mNickNameEditText.setText(strLJFF);
        if (!TextUtils.isEmpty(strLJFF)) {
            this.mNickNameEditText.setSelection(strLJFF.length());
        }
        this.mNickNameEditText.addTextChangedListener(new TextWatcher() { // from class: X.0Vyf
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                UpdateUserInfoDialog updateUserInfoDialog = this.a;
                updateUserInfoDialog.checkLength(updateUserInfoDialog.mNickNameEditText, 20);
            }
        });
    }

    public String getPolicyContent() {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f117a55);
        String cache = SharePrefCache.inst().getUpdateUserTipContent().getCache();
        if (TextUtils.isEmpty(cache)) {
            cache = C817760Vvn.LJFF(R.string.__res_0x7f1122ed);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cache);
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        updateUserInfo();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getDialogLayout());
        initData();
        initView();
        initPresenter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initView$1(View view) {
        dismiss();
        if (this.mIsFromProfile) {
            SharePrefCache.inst().getLastCloseUpdateDialogTime().LIZLLL(Long.valueOf(System.currentTimeMillis()), false);
        } else {
            SharePrefCache.inst().getLastCloseFeedUpdateDialogTime().LIZLLL(Long.valueOf(System.currentTimeMillis()), false);
        }
    }

    public boolean isInValidNickName(String str) {
        if (!C05P3.LIZ(str)) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1162ea).show();
            return true;
        }
        if (str.length() <= 20) {
            return false;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        DmtToast.makeNegativeToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f1156d5, String.valueOf(20))).show();
        return true;
    }

    public UpdateUserInfoDialog(Context context, boolean z) {
        super(context);
        this.mIsFromProfile = z;
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
    }

    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11b539).show();
    }

    public void checkLength(EditText editText, int i) {
        Editable text = editText.getText();
        if (text.length() > i) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            DmtToast.makeNegativeToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f1156d5, String.valueOf(i))).show();
            int selectionEnd = Selection.getSelectionEnd(text);
            editText.setText(text.toString().substring(0, i));
            Editable text2 = editText.getText();
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
        if (i == 2) {
            onHitIllegalMsg(str, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(str, z);
        }
        dismiss();
        if (i == 0) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11b53a).show();
        }
        new C0W3E().sendRequest(new C819530Vye());
    }
}
