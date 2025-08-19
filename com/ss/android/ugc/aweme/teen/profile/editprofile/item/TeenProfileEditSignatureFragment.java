package com.ss.android.ugc.aweme.teen.profile.editprofile.item;

import X.C0L5O;
import X.C1305620jyH;
import X.C1496105me;
import X.InterfaceC541250L4m;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS540S0100000_12;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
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
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenEditSelfBriefActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenProfileEditSignatureFragment;
import com.ss.android.ugc.aweme.teen.profile.presenter.TeenUserPresenter;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class TeenProfileEditSignatureFragment extends TeenProfileEditInputFragment implements C0L5O {
    public static final C1496105me Companion = new Object() { // from class: X.05me
    };
    public DmtStatusView mDmtStatusView;
    public InterfaceC541250L4m mListener;
    public String mOldSignature;
    public EditText mSignatureInput;
    public TextView mSignatureLengthHint;
    public TeenUserPresenter mUserPresenter;

    @Override // com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/editprofile/item/TeenProfileEditSignatureFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenProfileEditSignatureFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment
    public boolean onBackPressed() {
        if (getActivity() instanceof TeenEditSelfBriefActivity) {
            if (isSaveButtonEnabled()) {
                DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
                builder.setPositiveButton(R.string.__res_0x7f1189d2, new ACListenerS540S0100000_12(this, 36));
                builder.setNegativeButton(R.string.__res_0x7f118993, new ACListenerS540S0100000_12(this, 37));
                builder.setMessage(R.string.__res_0x7f1189d4);
                builder.create().showDefaultDialog();
                return true;
            }
            KeyboardUtils.dismissKeyboard(this.mSignatureInput);
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return true;
            }
            activity.finish();
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment
    public void returnProfileInfo() {
        int i;
        boolean z;
        Editable text;
        int i2;
        boolean z2;
        CharSequence text2 = null;
        if (getActivity() instanceof TeenEditSelfBriefActivity) {
            EditText editText = this.mSignatureInput;
            if (editText != null) {
                text = editText.getText();
            } else {
                text = null;
            }
            String strValueOf = String.valueOf(text);
            int length = strValueOf.length() - 1;
            int i3 = 0;
            boolean z3 = false;
            while (i3 <= length) {
                if (!z3) {
                    i2 = i3;
                } else {
                    i2 = length;
                }
                if (Intrinsics.compare((int) strValueOf.charAt(i2), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z3) {
                    if (!z2) {
                        z3 = true;
                    } else {
                        i3++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            String string = strValueOf.subSequence(i3, length + 1).toString();
            TeenUserSelf teenUserCopy = C1305620jyH.LIZIZ.getTeenUserCopy();
            if (teenUserCopy != null) {
                text2 = teenUserCopy.getSignature();
            }
            if (!TextUtils.equals(string, text2)) {
                String strTrim = trim(string);
                int length2 = strTrim.length() - 1;
                if (length2 >= 0 && strTrim.charAt(length2) == '\n') {
                    strTrim = strTrim.substring(0, length2);
                    Intrinsics.checkNotNullExpressionValue(strTrim, "substring(...)");
                }
                HashMap map = new HashMap();
                map.put("signature", strTrim);
                TeenUserPresenter teenUserPresenter = this.mUserPresenter;
                if (teenUserPresenter != null) {
                    teenUserPresenter.LIZ(2, map);
                }
                DmtStatusView dmtStatusView = this.mDmtStatusView;
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC541250L4m interfaceC541250L4m = this.mListener;
        if (interfaceC541250L4m != null) {
            EditText editText2 = this.mSignatureInput;
            if (editText2 != null) {
                text2 = editText2.getText();
            }
            String strValueOf2 = String.valueOf(text2);
            int length3 = strValueOf2.length() - 1;
            int i4 = 0;
            boolean z4 = false;
            while (i4 <= length3) {
                if (!z4) {
                    i = i4;
                } else {
                    i = length3;
                }
                if (Intrinsics.compare((int) strValueOf2.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z4) {
                    if (!z) {
                        z4 = true;
                    } else {
                        i4++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length3--;
                }
            }
            interfaceC541250L4m.LIZ(strValueOf2.subSequence(i4, length3 + 1).toString());
        }
    }

    public final void setOnSignatureUpdatedListener(InterfaceC541250L4m interfaceC541250L4m) {
        this.mListener = interfaceC541250L4m;
    }

    private final String trim(String str) {
        while (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\n\n", false, 2, (Object) null)) {
            str = new Regex("\n\n").replace(str, "\n");
        }
        return str;
    }

    @Override // X.C0L5O
    public void onAllUpdateFinish(boolean z) {
        if (getActivity() instanceof TeenEditSelfBriefActivity) {
            KeyboardUtils.dismissKeyboard(this.mSignatureInput);
            DmtStatusView dmtStatusView = this.mDmtStatusView;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("signature");
        } else {
            string = null;
        }
        this.mOldSignature = string;
    }

    public final void handleSignatureHint(int i) {
        String strValueOf;
        int i2 = 242 - i;
        if (i2 <= 10) {
            TextView textView = this.mSignatureLengthHint;
            if (textView != null) {
                if (i2 >= 0) {
                    strValueOf = String.valueOf(i2);
                } else {
                    strValueOf = "0";
                }
                textView.setText(strValueOf);
            }
            TextView textView2 = this.mSignatureLengthHint;
            if (textView2 != null) {
                textView2.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView3 = this.mSignatureLengthHint;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    @Override // X.C0L5O
    public void onHitIllegalMsg(String str, boolean z) {
        if (getActivity() instanceof TeenEditSelfBriefActivity) {
            KeyboardUtils.dismissKeyboard(this.mSignatureInput);
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
            DmtStatusView dmtStatusView = this.mDmtStatusView;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
        }
    }

    @Override // X.C0L5O
    public void onUserUpdateFailed(Exception exc, int i) {
        if (getActivity() instanceof TeenEditSelfBriefActivity) {
            KeyboardUtils.dismissKeyboard(this.mSignatureInput);
            DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11891f)).show();
            DmtStatusView dmtStatusView = this.mDmtStatusView;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int length;
        DmtTextView endBtn;
        ImageView startBtn;
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setMTitleBar((ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar));
        setMStatusBar(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar));
        this.mSignatureInput = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hyc);
        this.mSignatureLengthHint = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2___res_0x7f0abe13);
        this.mDmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        ButtonTitleBar mTitleBar = getMTitleBar();
        if (mTitleBar != null) {
            mTitleBar.setTitle(getString(R.string.__res_0x7f11898c));
        }
        EditText editText = this.mSignatureInput;
        if (editText != null) {
            editText.setHint(R.string.__res_0x7f11897c);
        }
        EditText editText2 = this.mSignatureInput;
        if (editText2 != null) {
            editText2.setText(this.mOldSignature);
        }
        int length2 = 0;
        TeenUserPresenter teenUserPresenter = new TeenUserPresenter(0);
        this.mUserPresenter = teenUserPresenter;
        teenUserPresenter.LIZ = this;
        if ((getActivity() instanceof TeenEditSelfBriefActivity) && (dmtStatusView = this.mDmtStatusView) != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
        String str = this.mOldSignature;
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        EditText editText3 = this.mSignatureInput;
        if (editText3 != null) {
            editText3.setSelection(length);
        }
        EditText editText4 = this.mSignatureInput;
        if (editText4 != null) {
            length2 = editText4.length();
        }
        handleSignatureHint(length2);
        ButtonTitleBar mTitleBar2 = getMTitleBar();
        if (mTitleBar2 != null && (startBtn = mTitleBar2.getStartBtn()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(startBtn, new ACListenerS40S0100000_2(this, 4180));
        }
        ButtonTitleBar mTitleBar3 = getMTitleBar();
        if (mTitleBar3 != null && (endBtn = mTitleBar3.getEndBtn()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(endBtn, new ACListenerS40S0100000_2(this, 4181));
        }
        disableSaveButton();
        EditText editText5 = this.mSignatureInput;
        if (editText5 != null) {
            editText5.addTextChangedListener(new TextWatcher() { // from class: X.0L5K
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    int selectionStart;
                    int selectionEnd;
                    String strSubstring;
                    Intrinsics.checkNotNullParameter(s, "s");
                    EditText editText6 = this.a.mSignatureInput;
                    if (editText6 == null) {
                        return;
                    }
                    int length3 = 0;
                    if (editText6.getLineCount() > 11) {
                        String string = s.toString();
                        EditText editText7 = this.a.mSignatureInput;
                        if (editText7 != null) {
                            selectionStart = editText7.getSelectionStart();
                        } else {
                            selectionStart = 0;
                        }
                        EditText editText8 = this.a.mSignatureInput;
                        if (editText8 != null) {
                            selectionEnd = editText8.getSelectionEnd();
                        } else {
                            selectionEnd = 0;
                        }
                        if (selectionStart == selectionEnd && selectionStart < string.length() && selectionStart >= 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            String strSubstring2 = string.substring(0, selectionStart - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            sb.append(strSubstring2);
                            String strSubstring3 = string.substring(selectionStart);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            sb.append(strSubstring3);
                            strSubstring = StringBuilderCache.release(sb);
                        } else {
                            strSubstring = string.substring(0, s.length() - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        EditText editText9 = this.a.mSignatureInput;
                        if (editText9 != null) {
                            editText9.setText(strSubstring);
                        }
                        EditText editText10 = this.a.mSignatureInput;
                        if (editText10 != null) {
                            Editable text = editText10.getText();
                            if (text != null) {
                                length3 = text.length();
                            }
                            editText10.setSelection(length3);
                            return;
                        }
                        return;
                    }
                    s.toString();
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    int length3;
                    Intrinsics.checkNotNullParameter(s, "s");
                    TeenProfileEditSignatureFragment teenProfileEditSignatureFragment = this.a;
                    EditText editText6 = teenProfileEditSignatureFragment.mSignatureInput;
                    if (editText6 == null) {
                        return;
                    }
                    teenProfileEditSignatureFragment.checkLength(editText6, 242);
                    if (!TextUtils.equals(s.toString(), this.a.mOldSignature)) {
                        this.a.enableSaveButton();
                    } else {
                        this.a.disableSaveButton();
                    }
                    TeenProfileEditSignatureFragment teenProfileEditSignatureFragment2 = this.a;
                    EditText editText7 = teenProfileEditSignatureFragment2.mSignatureInput;
                    if (editText7 != null) {
                        length3 = editText7.length();
                    } else {
                        length3 = 0;
                    }
                    teenProfileEditSignatureFragment2.handleSignatureHint(length3);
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
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36ba, viewGroup, false);
    }

    @Override // X.C0L5O
    public void onUserUpdateSuccess(User data, int i, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (getActivity() instanceof TeenEditSelfBriefActivity) {
            TeenUserSelf curUser = C1305620jyH.LIZIZ.getCurUser();
            if (curUser != null) {
                curUser.setSignature(data.getSignature());
            }
            KeyboardUtils.dismissKeyboard(this.mSignatureInput);
            DmtStatusView dmtStatusView = this.mDmtStatusView;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }
}
