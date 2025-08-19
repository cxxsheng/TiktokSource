package com.ss.android.ugc.aweme.im.sdk.chatprofile.ui;

import X.AbstractC1754990vf4;
import X.C0FQE;
import X.C0MS0;
import X.C0XDY;
import X.C1740710vI2;
import X.C1743150vLy;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1834500xjJ;
import X.C398470Fd4;
import X.C404880FnP;
import X.C568800MCl;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS681S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.uikit.toast.PopupToast;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.abtest.IMGroupChatConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.BaseChatProfileGroupChatRenameDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public abstract class BaseChatProfileGroupChatRenameDialog extends BottomSheetDialogFragment {
    public static final C1834500xjJ Companion = new Object() { // from class: X.0xjJ
    };
    public boolean hasInitKeyboardListen;
    public boolean isKeyboardShow;
    public View mBtnClear;
    public DmtTextView mCancelBtn;
    public Conversation mConversation;
    public AbstractC1754990vf4 mConversationModel;
    public PopupToast mCustomToast;
    public ImageButton mEditBtn;
    public DmtEditText mInput;
    public DmtTextView mSaveBtn;
    public DmtTextView mTitleTv;
    public int mType;
    public String mobEnterFrom;
    public String initText = "";
    public int mMaxLength = IMGroupChatConfigSetting.LIZ().getGroupNameCountLimit();

    public abstract int getLayoutResource();

    public final PopupToast getMCustomToast() {
        return this.mCustomToast;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        hideKeyboard();
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.hasInitKeyboardListen = false;
    }

    public final void initKeyboardListen() {
        KeyboardUtils.LIZ(this, getView(), new C0XDY() { // from class: X.0xjG
            @Override // X.C0XDY
            public final void onHide() {
                BaseChatProfileGroupChatRenameDialog baseChatProfileGroupChatRenameDialog = this.LIZ;
                if (!baseChatProfileGroupChatRenameDialog.isKeyboardShow) {
                    return;
                }
                ImageButton imageButton = baseChatProfileGroupChatRenameDialog.mEditBtn;
                View view = null;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditBtn");
                    imageButton = null;
                }
                imageButton.setVisibility(0);
                View view2 = this.LIZ.mBtnClear;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBtnClear");
                } else {
                    view = view2;
                }
                view.setVisibility(8);
                this.LIZ.isKeyboardShow = false;
            }

            @Override // X.C0XDY
            public final void onShow() {
                BaseChatProfileGroupChatRenameDialog baseChatProfileGroupChatRenameDialog = this.LIZ;
                if (baseChatProfileGroupChatRenameDialog.isKeyboardShow) {
                    return;
                }
                ImageButton imageButton = baseChatProfileGroupChatRenameDialog.mEditBtn;
                DmtEditText dmtEditText = null;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditBtn");
                    imageButton = null;
                }
                int i = 8;
                imageButton.setVisibility(8);
                View view = this.LIZ.mBtnClear;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBtnClear");
                    view = null;
                }
                DmtEditText dmtEditText2 = this.LIZ.mInput;
                if (dmtEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInput");
                } else {
                    dmtEditText = dmtEditText2;
                }
                Editable text = dmtEditText.getText();
                if (text != null && text.length() > 0) {
                    i = 0;
                }
                view.setVisibility(i);
                this.LIZ.isKeyboardShow = true;
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (!this.hasInitKeyboardListen) {
            this.hasInitKeyboardListen = true;
            initKeyboardListen();
        }
    }

    private final void hideKeyboard() {
        Context contextLIZJ = C1740710vI2.LIZJ();
        Intrinsics.checkNotNull(contextLIZJ);
        Object systemService = contextLIZJ.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        DmtEditText dmtEditText = this.mInput;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInput");
            dmtEditText = null;
        }
        inputMethodManager.hideSoftInputFromWindow(dmtEditText.getWindowToken(), 0);
    }

    public final void saveEditNickNameInGroup() {
        DmtEditText dmtEditText = this.mInput;
        String strLIZJ = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInput");
            dmtEditText = null;
        }
        Object text = dmtEditText.getText();
        if (text == null) {
            text = "";
        }
        final String strLIZIZ = C0MS0.LIZIZ(text.toString());
        FragmentActivity activity = getActivity();
        AbstractC1754990vf4 abstractC1754990vf4 = this.mConversationModel;
        if (abstractC1754990vf4 != null) {
            strLIZJ = abstractC1754990vf4.LIZJ();
        }
        C398470Fd4.LIZIZ(activity, strLIZJ, new Runnable() { // from class: X.0Faq
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.CharSequence, java.lang.String] */
            @Override // java.lang.Runnable
            public final void run() {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? r0 = strLIZIZ;
                objectRef.element = r0;
                if (TextUtils.isEmpty(r0)) {
                    objectRef.element = "";
                }
                AbstractC1754990vf4 abstractC1754990vf42 = this.mConversationModel;
                if (abstractC1754990vf42 != null) {
                    String strLIZ = C0FQE.LIZ();
                    T element = objectRef.element;
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    final BaseChatProfileGroupChatRenameDialog baseChatProfileGroupChatRenameDialog = this;
                    abstractC1754990vf42.LJIIIIZZ(strLIZ, (String) element, new IRequestListener<Member>() { // from class: X.0Fap
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            C398470Fd4.LIZJ(baseChatProfileGroupChatRenameDialog.getContext(), iMError, true);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Member member) {
                            String enterFrom;
                            String str;
                            if (member != null) {
                                String str2 = baseChatProfileGroupChatRenameDialog.mobEnterFrom;
                                if (str2 != null && str2.length() != 0) {
                                    enterFrom = baseChatProfileGroupChatRenameDialog.mobEnterFrom;
                                    Intrinsics.checkNotNull(enterFrom);
                                } else {
                                    enterFrom = "chat_more_setting";
                                }
                                BaseChatProfileGroupChatRenameDialog baseChatProfileGroupChatRenameDialog2 = baseChatProfileGroupChatRenameDialog;
                                Conversation conversation = baseChatProfileGroupChatRenameDialog2.mConversation;
                                String str3 = baseChatProfileGroupChatRenameDialog2.initText;
                                String str4 = objectRef.element;
                                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                                InterfaceC559030LpS interfaceC559030LpSLIZJ = ChatProfileLogger.LIZJ(conversation);
                                if (TextUtils.isEmpty(str4)) {
                                    str = "remove";
                                } else if (TextUtils.isEmpty(str3)) {
                                    str = "add";
                                } else {
                                    str = "change";
                                }
                                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZJ;
                                c1849320y7D.LJJIFFI("action", str);
                                c1849320y7D.LJJIFFI("enter_from", enterFrom);
                                C1866710yZG.LJFF("edit_group_nick", c1849320y7D.builder());
                            }
                        }
                    });
                }
            }
        });
    }

    public final void showKeyBoard() {
        Context contextLIZJ = C1740710vI2.LIZJ();
        Intrinsics.checkNotNull(contextLIZJ);
        Object systemService = contextLIZJ.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        DmtEditText dmtEditText = this.mInput;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInput");
            dmtEditText = null;
        }
        inputMethodManager.showSoftInput(dmtEditText, 1);
    }

    private final void initEvent() {
        DmtTextView dmtTextView = this.mSaveBtn;
        View view = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSaveBtn");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2702));
        DmtTextView dmtTextView2 = this.mCancelBtn;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCancelBtn");
            dmtTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 2703));
        DmtEditText dmtEditText = this.mInput;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInput");
            dmtEditText = null;
        }
        dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.0xjF
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                int i = 0;
                DmtTextView dmtTextView3 = null;
                if (TextUtils.isEmpty(editable)) {
                    View view2 = this.a.mBtnClear;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBtnClear");
                        view2 = null;
                    }
                    view2.setVisibility(8);
                    BaseChatProfileGroupChatRenameDialog baseChatProfileGroupChatRenameDialog = this.a;
                    int i2 = baseChatProfileGroupChatRenameDialog.mType;
                    if (i2 == 1) {
                        DmtTextView dmtTextView4 = baseChatProfileGroupChatRenameDialog.mSaveBtn;
                        if (dmtTextView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSaveBtn");
                        } else {
                            dmtTextView3 = dmtTextView4;
                        }
                        dmtTextView3.setEnabled(true);
                        return;
                    }
                    if (i2 != 0) {
                        return;
                    }
                    DmtTextView dmtTextView5 = baseChatProfileGroupChatRenameDialog.mSaveBtn;
                    if (dmtTextView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSaveBtn");
                    } else {
                        dmtTextView3 = dmtTextView5;
                    }
                    dmtTextView3.setEnabled(false);
                    return;
                }
                View view3 = this.a.mBtnClear;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBtnClear");
                    view3 = null;
                }
                if (!this.a.isKeyboardShow) {
                    i = 8;
                }
                view3.setVisibility(i);
                DmtTextView dmtTextView6 = this.a.mSaveBtn;
                if (dmtTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSaveBtn");
                } else {
                    dmtTextView3 = dmtTextView6;
                }
                dmtTextView3.setEnabled(!TextUtils.equals(editable, this.a.initText));
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                BaseChatProfileGroupChatRenameDialog baseChatProfileGroupChatRenameDialog = this.a;
                DmtEditText dmtEditText2 = baseChatProfileGroupChatRenameDialog.mInput;
                if (dmtEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInput");
                    dmtEditText2 = null;
                }
                baseChatProfileGroupChatRenameDialog.checkLength(dmtEditText2, this.a.mMaxLength);
            }
        });
        DmtEditText dmtEditText2 = this.mInput;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInput");
            dmtEditText2 = null;
        }
        dmtEditText2.setOnKeyListener(new View.OnKeyListener() { // from class: X.0xjK
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return i == 66;
            }
        });
        View view2 = this.mBtnClear;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnClear");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2704));
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2705));
        }
        Task.delay(100L).continueWith(new AContinuationS681S0100000_36(this, 20), Task.UI_THREAD_EXECUTOR);
    }

    private final void updateUI() {
        String nickname;
        int i = this.mType;
        DmtTextView dmtTextView = null;
        if (i == 0) {
            this.mMaxLength = IMGroupChatConfigSetting.LIZ().getGroupNameCountLimit();
            DmtTextView dmtTextView2 = this.mTitleTv;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitleTv");
                dmtTextView2 = null;
            }
            dmtTextView2.setText(getText(R.string.__res_0x7f113cb5));
            DmtEditText dmtEditText = this.mInput;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInput");
                dmtEditText = null;
            }
            dmtEditText.setHint(getText(R.string.__res_0x7f113e92));
        } else if (i == 1) {
            this.mMaxLength = IMGroupChatConfigSetting.LIZ().getGroupMemberAliasCountLimit();
            DmtTextView dmtTextView3 = this.mTitleTv;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitleTv");
                dmtTextView3 = null;
            }
            dmtTextView3.setText(getText(R.string.__res_0x7f1149b7));
            DmtEditText dmtEditText2 = this.mInput;
            if (dmtEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInput");
                dmtEditText2 = null;
            }
            User userLIZIZ = C0FQE.LIZIZ();
            if (userLIZIZ != null) {
                nickname = userLIZIZ.getNickname();
            } else {
                nickname = null;
            }
            dmtEditText2.setHint(processEmojiText(nickname));
        }
        DmtEditText dmtEditText3 = this.mInput;
        if (dmtEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInput");
            dmtEditText3 = null;
        }
        dmtEditText3.setText(this.initText);
        DmtEditText dmtEditText4 = this.mInput;
        if (dmtEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInput");
            dmtEditText4 = null;
        }
        Editable text = dmtEditText4.getText();
        if (text != null) {
            int length = text.length();
            DmtEditText dmtEditText5 = this.mInput;
            if (dmtEditText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInput");
                dmtEditText5 = null;
            }
            dmtEditText5.setSelection(length);
        }
        DmtTextView dmtTextView4 = this.mSaveBtn;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSaveBtn");
        } else {
            dmtTextView = dmtTextView4;
        }
        dmtTextView.setEnabled(false);
    }

    public final void saveEditGroupName() {
        Conversation conversationLIZIZ;
        ConversationCoreInfo coreInfo;
        DmtEditText dmtEditText = this.mInput;
        String strLIZJ = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInput");
            dmtEditText = null;
        }
        Object text = dmtEditText.getText();
        if (text == null) {
            text = "";
        }
        final String strLIZIZ = C0MS0.LIZIZ(text.toString());
        if (TextUtils.isEmpty(strLIZIZ)) {
            C1745020vOz.LIZIZ(getActivity(), R.string.__res_0x7f114179, 0, 12);
            return;
        }
        if (TextUtils.equals(strLIZIZ, this.initText)) {
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        AbstractC1754990vf4 abstractC1754990vf4 = this.mConversationModel;
        if (abstractC1754990vf4 != null && (conversationLIZIZ = abstractC1754990vf4.LIZIZ()) != null && (coreInfo = conversationLIZIZ.getCoreInfo()) != null) {
            Map<String, String> ext = coreInfo.getExt();
            if (ext != null && ext.containsKey("a:s_name_operator") && !Intrinsics.areEqual(ext.get("a:s_name_operator"), "0")) {
                booleanRef.element = false;
            }
            if (C568800MCl.LJII(String.valueOf(coreInfo.getOwner()))) {
                booleanRef2.element = true;
            }
        }
        FragmentActivity activity = getActivity();
        AbstractC1754990vf4 abstractC1754990vf42 = this.mConversationModel;
        if (abstractC1754990vf42 != null) {
            strLIZJ = abstractC1754990vf42.LIZJ();
        }
        C398470Fd4.LIZIZ(activity, strLIZJ, new Runnable() { // from class: X.0Fec
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZJ2;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC1754990vf4 abstractC1754990vf43 = this.a.mConversationModel;
                if (abstractC1754990vf43 != null) {
                    String str = strLIZIZ;
                    Intrinsics.checkNotNull(str);
                    AbstractC1754990vf4 abstractC1754990vf44 = this.a.mConversationModel;
                    if (abstractC1754990vf44 != null) {
                        strLIZJ2 = abstractC1754990vf44.LIZJ();
                    } else {
                        strLIZJ2 = null;
                    }
                    final BaseChatProfileGroupChatRenameDialog baseChatProfileGroupChatRenameDialog = this.a;
                    final Ref.BooleanRef booleanRef3 = booleanRef2;
                    final Ref.BooleanRef booleanRef4 = booleanRef;
                    final String str2 = strLIZIZ;
                    abstractC1754990vf43.LJIILL(str, new AbstractC1834280xix<Conversation>(strLIZJ2) { // from class: X.0Feb
                        @Override // X.AbstractC1834280xix
                        public final C1834290xiy LIZ() {
                            return new C1834290xiy("v1/conversation/set_core_info", jCurrentTimeMillis, "name", "BaseChatProfileSetAvatarAndNameDialog", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, str2)));
                        }

                        @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            super.onFailure(iMError);
                            C398470Fd4.LIZJ(baseChatProfileGroupChatRenameDialog.getContext(), iMError, true);
                        }

                        @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Object obj) {
                            super.onSuccess(obj);
                            if (obj != null) {
                                new C1854550yFe();
                                AbstractC1754990vf4 abstractC1754990vf45 = baseChatProfileGroupChatRenameDialog.mConversationModel;
                                Intrinsics.checkNotNull(abstractC1754990vf45);
                                C1854550yFe.LLILLL(abstractC1754990vf45.LIZJ(), "chat_detail", Boolean.valueOf(booleanRef3.element), booleanRef4.element);
                            }
                        }
                    });
                }
            }
        });
    }

    public final void setMCustomToast(PopupToast popupToast) {
        this.mCustomToast = popupToast;
    }

    private final CharSequence processEmojiText(CharSequence charSequence) {
        if (C404880FnP.LIZIZ) {
            DmtEditText dmtEditText = this.mInput;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInput");
                dmtEditText = null;
            }
            return C1743150vLy.LJFF(dmtEditText, charSequence);
        }
        return charSequence;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ConversationModelImpl conversationModelImplLIZ;
        String conversationId;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1208a7);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mConversation = (Conversation) arguments.getSerializable("key_conversation");
            this.mType = arguments.getInt("key_type");
            String string = arguments.getString("key_init_text");
            if (string == null) {
                string = "";
            }
            this.initText = string;
            this.mobEnterFrom = arguments.getString("key_mob_enter_from");
        }
        Conversation conversation = this.mConversation;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
        } else {
            conversationModelImplLIZ = null;
        }
        this.mConversationModel = conversationModelImplLIZ;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0xjI
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0xjH
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        updateUI();
        initEvent();
    }

    public final void showCenterToast(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mCustomToast == null) {
            this.mCustomToast = new PopupToast(context, -2, -2, 17);
        }
        PopupToast popupToast = this.mCustomToast;
        Intrinsics.checkNotNull(popupToast);
        popupToast.showToast(str, 17);
    }

    public final void checkLength(EditText editText, int i) {
        Editable text = editText.getText();
        if (text.length() > i) {
            C1745020vOz.LIZJ(C1740710vI2.LIZJ(), getString(R.string.__res_0x7f114117, String.valueOf(i)), 12);
            int selectionEnd = Selection.getSelectionEnd(text);
            String strSubstring = text.toString().substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            editText.setText(processEmojiText(strSubstring));
            Editable text2 = editText.getText();
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutResource(), viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mTitleTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mvy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mSaveBtn = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mCancelBtn = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vzp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mInput = (DmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dtd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mBtnClear = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hfb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mEditBtn = (ImageButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
