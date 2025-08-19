package com.ss.android.ugc.aweme.teen.profile.editprofile.item;

import X.C541180L4f;
import X.InterfaceC541190L4g;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS540S0100000_12;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenProfileEditNicknameFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TeenProfileEditNicknameFragment extends TeenProfileEditInputFragment {
    public static final C541180L4f Companion = new Object() { // from class: X.0L4f
    };
    public boolean finishByActivity;
    public ImageView mClearAllBtn;
    public InterfaceC541190L4g mListener;
    public EditText mNicknameInput;
    public TextView mNicknameLengthHint;
    public String mOldNickname;

    @Override // com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/editprofile/item/TeenProfileEditNicknameFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenProfileEditNicknameFragment";
    }

    public final ImageView getMClearAllBtn() {
        return this.mClearAllBtn;
    }

    public final EditText getMNicknameInput() {
        return this.mNicknameInput;
    }

    public final TextView getMNicknameLengthHint() {
        return this.mNicknameLengthHint;
    }

    public final void onClearInput() {
        EditText editText = this.mNicknameInput;
        if (editText != null) {
            editText.setText("");
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        FragmentActivity activity;
        super.dismiss();
        if (this.finishByActivity && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment
    public boolean onBackPressed() {
        if (isSaveButtonEnabled()) {
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setPositiveButton(R.string.__res_0x7f1189d2, new ACListenerS540S0100000_12(this, 34));
            builder.setNegativeButton(R.string.__res_0x7f118993, new ACListenerS540S0100000_12(this, 35));
            builder.setMessage(R.string.__res_0x7f1189d4);
            builder.create().showDefaultDialog();
            return true;
        }
        dismiss();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment
    public void returnProfileInfo() {
        String string;
        Editable text;
        String string2;
        int i;
        boolean z;
        InterfaceC541190L4g interfaceC541190L4g = this.mListener;
        if (interfaceC541190L4g != null) {
            EditText editText = this.mNicknameInput;
            if (editText != null && (text = editText.getText()) != null && (string2 = text.toString()) != null) {
                int length = string2.length() - 1;
                int i2 = 0;
                boolean z2 = false;
                while (i2 <= length) {
                    if (!z2) {
                        i = i2;
                    } else {
                        i = length;
                    }
                    if (Intrinsics.compare((int) string2.charAt(i), 32) <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z2) {
                        if (!z) {
                            z2 = true;
                        } else {
                            i2++;
                        }
                    } else if (!z) {
                        break;
                    } else {
                        length--;
                    }
                }
                string = string2.subSequence(i2, length + 1).toString();
            } else {
                string = null;
            }
            interfaceC541190L4g.LIZ(string);
        }
        if (!this.finishByActivity) {
            dismiss();
        }
    }

    public final void setMClearAllBtn(ImageView imageView) {
        this.mClearAllBtn = imageView;
    }

    public final void setMNicknameInput(EditText editText) {
        this.mNicknameInput = editText;
    }

    public final void setMNicknameLengthHint(TextView textView) {
        this.mNicknameLengthHint = textView;
    }

    public final void setOnNicknameUpdateListener(InterfaceC541190L4g listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        boolean z;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("old_nickname");
        } else {
            string = null;
        }
        this.mOldNickname = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("finish_by_activity");
        } else {
            z = false;
        }
        this.finishByActivity = z;
    }

    private final void initView(View view) {
        DmtTextView endBtn;
        ImageView startBtn;
        int length;
        int length2;
        EditText editText;
        setMTitleBar((ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar));
        ButtonTitleBar mTitleBar = getMTitleBar();
        if (mTitleBar != null) {
            mTitleBar.setTitle(R.string.__res_0x7f11898d);
        }
        String str = this.mOldNickname;
        if (str != null && (editText = this.mNicknameInput) != null) {
            editText.setText(str);
        }
        EditText editText2 = this.mNicknameInput;
        if (editText2 != null) {
            Editable text = editText2.getText();
            if (text != null) {
                length2 = text.length();
            } else {
                length2 = 0;
            }
            editText2.setSelection(length2);
        }
        EditText editText3 = this.mNicknameInput;
        if (editText3 != null) {
            editText3.addTextChangedListener(new TextWatcher() { // from class: X.0L5L
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (this.a.getMNicknameInput() == null) {
                        return;
                    }
                    if (s.length() > 0) {
                        if (!TextUtils.equals(s.toString(), this.a.mOldNickname)) {
                            this.a.enableSaveButton();
                        } else {
                            this.a.disableSaveButton();
                        }
                        ImageView mClearAllBtn = this.a.getMClearAllBtn();
                        if (mClearAllBtn != null) {
                            mClearAllBtn.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    this.a.disableSaveButton();
                    ImageView mClearAllBtn2 = this.a.getMClearAllBtn();
                    if (mClearAllBtn2 == null) {
                        return;
                    }
                    mClearAllBtn2.setVisibility(8);
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    int length3;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (this.a.getMNicknameInput() == null) {
                        return;
                    }
                    TeenProfileEditNicknameFragment teenProfileEditNicknameFragment = this.a;
                    teenProfileEditNicknameFragment.checkLength(teenProfileEditNicknameFragment.getMNicknameInput(), 20);
                    TextView mNicknameLengthHint = this.a.getMNicknameLengthHint();
                    if (mNicknameLengthHint != null) {
                        TeenProfileEditNicknameFragment teenProfileEditNicknameFragment2 = this.a;
                        Object[] objArr = new Object[2];
                        EditText mNicknameInput = teenProfileEditNicknameFragment2.getMNicknameInput();
                        if (mNicknameInput != null) {
                            length3 = mNicknameInput.length();
                        } else {
                            length3 = 0;
                        }
                        objArr[0] = Integer.valueOf(length3);
                        objArr[1] = 20;
                        mNicknameLengthHint.setText(teenProfileEditNicknameFragment2.getString(R.string.__res_0x7f11897f, objArr));
                    }
                }
            });
        }
        TextView textView = this.mNicknameLengthHint;
        if (textView != null) {
            Object[] objArr = new Object[2];
            String str2 = this.mOldNickname;
            if (str2 != null) {
                length = str2.length();
            } else {
                length = 0;
            }
            objArr[0] = Integer.valueOf(length);
            objArr[1] = 20;
            textView.setText(getString(R.string.__res_0x7f11897f, objArr));
        }
        ButtonTitleBar mTitleBar2 = getMTitleBar();
        if (mTitleBar2 != null && (startBtn = mTitleBar2.getStartBtn()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(startBtn, new ACListenerS40S0100000_2(this, 4177));
        }
        ButtonTitleBar mTitleBar3 = getMTitleBar();
        if (mTitleBar3 != null && (endBtn = mTitleBar3.getEndBtn()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(endBtn, new ACListenerS40S0100000_2(this, 4178));
        }
        disableSaveButton();
        EditText editText4 = this.mNicknameInput;
        if (editText4 != null) {
            editText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0L5M
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                    if (keyEvent != null && keyEvent.getKeyCode() == 66) {
                        return true;
                    }
                    return false;
                }
            });
        }
        ImmersionBar immersionBarWith = ImmersionBar.with((DialogFragment) this);
        immersionBarWith.statusBarView(getMStatusBar());
        if (!TiktokSkinHelper.isNightMode()) {
            immersionBarWith.statusBarDarkFont(true);
        }
        immersionBarWith.init();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setMStatusBar(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar));
        this.mNicknameInput = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qcv);
        this.mClearAllBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qb6);
        this.mNicknameLengthHint = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qcu);
        ImageView imageView = this.mClearAllBtn;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4179));
        }
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36b7, viewGroup, false);
    }
}
