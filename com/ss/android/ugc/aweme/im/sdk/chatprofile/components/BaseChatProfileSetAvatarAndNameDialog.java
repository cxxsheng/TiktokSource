package com.ss.android.ugc.aweme.im.sdk.chatprofile.components;

import X.AbstractC1754990vf4;
import X.C0MS0;
import X.C0XDY;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1834440xjD;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1858640yMF;
import X.C398470Fd4;
import X.C555440Ljf;
import X.C568800MCl;
import X.InterfaceC1710110uUg;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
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
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.uikit.toast.PopupToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.abtest.IMGroupChatConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImGroupAvatarOptimize;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public abstract class BaseChatProfileSetAvatarAndNameDialog extends BottomSheetDialogFragment implements InterfaceC1710110uUg {
    public static final C1834440xjD Companion = new Object() { // from class: X.0xjD
    };
    public BottomSheetBehavior<View> behavior;
    public boolean hasInitKeyboardListen;
    public boolean isFromNotice;
    public boolean isKeyboardShow;
    public AvatarImageView mAvatarImageView;
    public DmtTextView mCancelBtn;
    public DmtTextView mChangeAvatarBtn;
    public View mClearBtn;
    public Conversation mConversation;
    public AbstractC1754990vf4 mConversationModel;
    public IMMember mCurImMember;
    public PopupToast mCustomToast;
    public ImageButton mEditBtn;
    public DmtEditText mEditText;
    public String mEnterFrom = "";
    public String mInitName = "";
    public View mRootContainer;
    public DmtTextView mSaveBtn;
    public int mTargetHeight;
    public boolean shouldShowSoftInput;

    public abstract void afterChangeAvatar();

    public abstract int getLayoutResource();

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    public final BottomSheetBehavior<View> getBehavior() {
        return this.behavior;
    }

    public final Conversation getMConversation() {
        return this.mConversation;
    }

    public final AbstractC1754990vf4 getMConversationModel() {
        return this.mConversationModel;
    }

    public final IMMember getMCurImMember() {
        return this.mCurImMember;
    }

    public final PopupToast getMCustomToast() {
        return this.mCustomToast;
    }

    public final String getMEnterFrom() {
        return this.mEnterFrom;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        hideKeyboard();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.hasInitKeyboardListen = false;
    }

    private final void fixPeekHeight() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05CS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int measuredHeight;
                    BottomSheetBehavior<View> behavior = this.a.getBehavior();
                    if (behavior != null) {
                        View view2 = this.a.getView();
                        if (view2 != null) {
                            measuredHeight = view2.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                        behavior.setPeekHeight(measuredHeight);
                    }
                }
            });
        }
    }

    public final void initKeyboardListen() {
        KeyboardUtils.LIZ(this, getView(), new C0XDY() { // from class: X.0xjB
            @Override // X.C0XDY
            public final void onHide() {
                BaseChatProfileSetAvatarAndNameDialog baseChatProfileSetAvatarAndNameDialog = this.LIZ;
                if (!baseChatProfileSetAvatarAndNameDialog.isKeyboardShow) {
                    return;
                }
                ImageButton imageButton = baseChatProfileSetAvatarAndNameDialog.mEditBtn;
                View view = null;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditBtn");
                    imageButton = null;
                }
                imageButton.setVisibility(0);
                View view2 = this.LIZ.mClearBtn;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mClearBtn");
                } else {
                    view = view2;
                }
                view.setVisibility(8);
                this.LIZ.isKeyboardShow = false;
            }

            @Override // X.C0XDY
            public final void onShow() {
                BaseChatProfileSetAvatarAndNameDialog baseChatProfileSetAvatarAndNameDialog = this.LIZ;
                if (baseChatProfileSetAvatarAndNameDialog.isKeyboardShow) {
                    return;
                }
                ImageButton imageButton = baseChatProfileSetAvatarAndNameDialog.mEditBtn;
                DmtEditText dmtEditText = null;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditBtn");
                    imageButton = null;
                }
                int i = 8;
                imageButton.setVisibility(8);
                View view = this.LIZ.mClearBtn;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mClearBtn");
                    view = null;
                }
                DmtEditText dmtEditText2 = this.LIZ.mEditText;
                if (dmtEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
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

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AbstractC1754990vf4 abstractC1754990vf4 = this.mConversationModel;
        if (abstractC1754990vf4 != null) {
            abstractC1754990vf4.LJIIL();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (!this.hasInitKeyboardListen) {
            this.hasInitKeyboardListen = true;
            initKeyboardListen();
        }
    }

    private final void checkShouldShowSoftInput() {
        if (!this.shouldShowSoftInput) {
            return;
        }
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            dmtEditText = null;
        }
        TimonTransmit.android_view_View_post(dmtEditText, new Runnable() { // from class: X.04ol
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int length;
                DmtEditText dmtEditText2 = this.a.mEditText;
                DmtEditText dmtEditText3 = null;
                if (dmtEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    dmtEditText2 = null;
                }
                dmtEditText2.requestFocus();
                DmtEditText dmtEditText4 = this.a.mEditText;
                if (dmtEditText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    dmtEditText4 = null;
                }
                DmtEditText dmtEditText5 = this.a.mEditText;
                if (dmtEditText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    dmtEditText5 = null;
                }
                Editable text = dmtEditText5.getText();
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                dmtEditText4.setSelection(length);
                DmtEditText dmtEditText6 = this.a.mEditText;
                if (dmtEditText6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    dmtEditText3 = dmtEditText6;
                }
                KeyboardUtils.LIZIZ(dmtEditText3);
            }
        });
    }

    private final void getCurrentMember() {
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            GroupMemberManager.LJIIL(conversationId, new ALambdaS918S0100000_34(this, 834));
        }
    }

    private final void hideKeyboard() {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            dmtEditText = null;
        }
        inputMethodManager.hideSoftInputFromWindow(dmtEditText.getWindowToken(), 0);
    }

    private final void showKeyBoard() {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            dmtEditText = null;
        }
        inputMethodManager.showSoftInput(dmtEditText, 1);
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2697));
        }
    }

    private final void initEvent() {
        DmtTextView dmtTextView = this.mSaveBtn;
        ImageButton imageButton = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSaveBtn");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2692));
        DmtTextView dmtTextView2 = this.mCancelBtn;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCancelBtn");
            dmtTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 2693));
        DmtTextView dmtTextView3 = this.mChangeAvatarBtn;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChangeAvatarBtn");
            dmtTextView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, new ACListenerS40S0100000_2(this, 2694));
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            dmtEditText = null;
        }
        dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.0xjA
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) throws Resources.NotFoundException {
                Resources resources;
                int i = 0;
                DmtEditText dmtEditText2 = null;
                string = null;
                String string = null;
                if (TextUtils.isEmpty(editable)) {
                    View view = this.a.mClearBtn;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mClearBtn");
                        view = null;
                    }
                    view.setVisibility(8);
                    DmtTextView dmtTextView4 = this.a.mSaveBtn;
                    if (dmtTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSaveBtn");
                        dmtTextView4 = null;
                    }
                    dmtTextView4.setEnabled(false);
                    DmtEditText dmtEditText3 = this.a.mEditText;
                    if (dmtEditText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                        dmtEditText3 = null;
                    }
                    Context context = this.a.getContext();
                    if (context != null && (resources = context.getResources()) != null) {
                        string = resources.getString(R.string.__res_0x7f113e92);
                    }
                    dmtEditText3.setHint(string);
                    return;
                }
                View view2 = this.a.mClearBtn;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mClearBtn");
                    view2 = null;
                }
                if (!this.a.isKeyboardShow) {
                    i = 8;
                }
                view2.setVisibility(i);
                DmtTextView dmtTextView5 = this.a.mSaveBtn;
                if (dmtTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSaveBtn");
                    dmtTextView5 = null;
                }
                dmtTextView5.setEnabled(!TextUtils.equals(editable, this.a.mInitName));
                DmtEditText dmtEditText4 = this.a.mEditText;
                if (dmtEditText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    dmtEditText2 = dmtEditText4;
                }
                dmtEditText2.setHint("");
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                BaseChatProfileSetAvatarAndNameDialog baseChatProfileSetAvatarAndNameDialog = this.a;
                DmtEditText dmtEditText2 = baseChatProfileSetAvatarAndNameDialog.mEditText;
                if (dmtEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    dmtEditText2 = null;
                }
                baseChatProfileSetAvatarAndNameDialog.checkLength(dmtEditText2, IMGroupChatConfigSetting.LIZ().getGroupNameCountLimit());
            }
        });
        DmtEditText dmtEditText2 = this.mEditText;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            dmtEditText2 = null;
        }
        dmtEditText2.setOnKeyListener(new View.OnKeyListener() { // from class: X.0xjE
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return i == 66;
            }
        });
        View view = this.mClearBtn;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClearBtn");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2695));
        ImageButton imageButton2 = this.mEditBtn;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditBtn");
        } else {
            imageButton = imageButton2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton, new ACListenerS40S0100000_2(this, 2696));
    }

    public final void saveEditGroupName() {
        Conversation conversationLIZIZ;
        ConversationCoreInfo coreInfo;
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (!GroupConfigsManager.LJJJZ(this.mConversation)) {
            C1745020vOz.LJIIIIZZ(getActivity(), getString(R.string.__res_0x7f113c01), 0, 12);
            return;
        }
        DmtEditText dmtEditText = this.mEditText;
        String strLIZJ = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            dmtEditText = null;
        }
        Object text = dmtEditText.getText();
        if (text == null) {
            text = "";
        }
        final String strLIZIZ = C0MS0.LIZIZ(text.toString());
        if (TextUtils.isEmpty(strLIZIZ)) {
            C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f114179, 0, 12);
            return;
        }
        if (TextUtils.equals(strLIZIZ, this.mInitName)) {
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        AbstractC1754990vf4 abstractC1754990vf4 = this.mConversationModel;
        if (abstractC1754990vf4 != null && (conversationLIZIZ = abstractC1754990vf4.LIZIZ()) != null && (coreInfo = conversationLIZIZ.getCoreInfo()) != null) {
            Map<String, String> ext = coreInfo.getExt();
            if (ext != null && ext.containsKey("a:s_name_operator") && !Intrinsics.areEqual(ext.get("a:s_name_operator"), "0") && !Intrinsics.areEqual(ext.get("a:s_name_operator"), ProfileManager.VERSION)) {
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
        C398470Fd4.LIZIZ(activity, strLIZJ, new Runnable() { // from class: X.0xj3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZJ2;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC1754990vf4 mConversationModel = this.a.getMConversationModel();
                if (mConversationModel != null) {
                    String str = strLIZIZ;
                    Intrinsics.checkNotNull(str);
                    AbstractC1754990vf4 mConversationModel2 = this.a.getMConversationModel();
                    if (mConversationModel2 != null) {
                        strLIZJ2 = mConversationModel2.LIZJ();
                    } else {
                        strLIZJ2 = null;
                    }
                    final Ref.BooleanRef booleanRef3 = booleanRef2;
                    final Ref.BooleanRef booleanRef4 = booleanRef;
                    final BaseChatProfileSetAvatarAndNameDialog baseChatProfileSetAvatarAndNameDialog = this.a;
                    final String str2 = strLIZIZ;
                    mConversationModel.LJIILL(str, new AbstractC1834280xix<Conversation>(strLIZJ2) { // from class: X.0xj1
                        @Override // X.AbstractC1834280xix
                        public final C1834290xiy LIZ() {
                            return new C1834290xiy("v1/conversation/set_core_info", jCurrentTimeMillis, "name", "BaseChatProfileSetAvatarAndNameDialog", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, str2)));
                        }

                        @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            super.onFailure(iMError);
                            C398470Fd4.LIZJ(baseChatProfileSetAvatarAndNameDialog.getContext(), iMError, true);
                        }

                        @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Object obj) {
                            String str3;
                            String str4;
                            Member member;
                            Conversation conversation = (Conversation) obj;
                            super.onSuccess(conversation);
                            if (conversation != null) {
                                boolean z = booleanRef3.element;
                                boolean z2 = booleanRef4.element;
                                IMMember mCurImMember = baseChatProfileSetAvatarAndNameDialog.getMCurImMember();
                                String mEnterFrom = baseChatProfileSetAvatarAndNameDialog.getMEnterFrom();
                                boolean z3 = baseChatProfileSetAvatarAndNameDialog.isFromNotice;
                                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                c1849320y7D.LJJIFFI("conversation_id", conversation.getConversationId());
                                String str5 = ProfileManager.VERSION;
                                if (!z2) {
                                    str3 = "0";
                                } else {
                                    str3 = ProfileManager.VERSION;
                                }
                                c1849320y7D.LJJIFFI("is_first_time", str3);
                                if (!z) {
                                    str4 = "0";
                                } else {
                                    str4 = ProfileManager.VERSION;
                                }
                                c1849320y7D.LJJIFFI("is_host", str4);
                                c1849320y7D.LJJIFFI("chat_type", "group");
                                c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversation));
                                c1849320y7D.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversation));
                                c1849320y7D.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversation));
                                c1849320y7D.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation));
                                if (mCurImMember != null) {
                                    member = mCurImMember.getMember();
                                } else {
                                    member = null;
                                }
                                c1849320y7D.LJJIFFI("user_role", ChatProfileLogger.LJ(member));
                                c1849320y7D.LJJIFFI("enter_from", mEnterFrom);
                                if (!z3) {
                                    str5 = "0";
                                }
                                c1849320y7D.LJJIFFI("is_from_notice", str5);
                                C1866710yZG.LJFF("set_group_chat_name", c1849320y7D.builder());
                            }
                        }
                    });
                }
            }
        });
    }

    public final void setBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.behavior = bottomSheetBehavior;
    }

    public final void setMConversation(Conversation conversation) {
        this.mConversation = conversation;
    }

    public final void setMConversationModel(AbstractC1754990vf4 abstractC1754990vf4) {
        this.mConversationModel = abstractC1754990vf4;
    }

    public final void setMCurImMember(IMMember iMMember) {
        this.mCurImMember = iMMember;
    }

    public final void setMCustomToast(PopupToast popupToast) {
        this.mCustomToast = popupToast;
    }

    public final void setMEnterFrom(String str) {
        this.mEnterFrom = str;
    }

    /* loaded from: classes23.dex */
    public final class InnerDialog extends BottomSheetDialog {
        public final /* synthetic */ BaseChatProfileSetAvatarAndNameDialog this$0;

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
                BaseChatProfileSetAvatarAndNameDialog baseChatProfileSetAvatarAndNameDialog = this.this$0;
                baseChatProfileSetAvatarAndNameDialog.setBehavior(BottomSheetBehavior.from(viewFindViewById));
                BottomSheetBehavior<View> behavior = baseChatProfileSetAvatarAndNameDialog.getBehavior();
                if (behavior != null) {
                    behavior.setState(3);
                }
            }
            Window window = getWindow();
            if (window != null) {
                window.setGravity(80);
                window.getAttributes().gravity = 80;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(BaseChatProfileSetAvatarAndNameDialog baseChatProfileSetAvatarAndNameDialog, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = baseChatProfileSetAvatarAndNameDialog;
        }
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
            this.mTargetHeight = arguments.getInt("key_target_height");
            this.mEnterFrom = (String) arguments.getSerializable("enter_from");
            this.shouldShowSoftInput = arguments.getBoolean("show_soft_input");
            this.isFromNotice = arguments.getBoolean("is_from_notice");
        }
        Conversation conversation = this.mConversation;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
        } else {
            conversationModelImplLIZ = null;
        }
        this.mConversationModel = conversationModelImplLIZ;
        if (conversationModelImplLIZ != null) {
            conversationModelImplLIZ.LJFF(this);
        }
        getCurrentMember();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        InnerDialog innerDialog = new InnerDialog(this, context, R.style.__res_0x7f1208a7);
        innerDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0xjC
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        Window window = innerDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        innerDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0xhF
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
        innerDialog.setCanceledOnTouchOutside(true);
        return innerDialog;
    }

    private final void updateUI(Conversation conversation) {
        String string;
        String strSubstring;
        String strLIZ;
        ConversationCoreInfo coreInfo;
        RoundingParams roundingParams;
        String icon;
        ConversationCoreInfo coreInfo2;
        ConversationCoreInfo coreInfo3;
        ConversationCoreInfo coreInfo4;
        Map<String, String> ext;
        String str;
        ConversationCoreInfo coreInfo5;
        if (conversation == null || (coreInfo5 = conversation.getCoreInfo()) == null || (string = coreInfo5.getName()) == null) {
            string = getString(R.string.__res_0x7f1140cf);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        this.mInitName = string;
        Drawable drawable = null;
        if (conversation != null && (coreInfo4 = conversation.getCoreInfo()) != null && (ext = coreInfo4.getExt()) != null && (str = ext.get("a:s_name_operator")) != null && !Intrinsics.areEqual(str, "0")) {
            strSubstring = C0MS0.LIZIZ(this.mInitName);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "trim(...)");
        } else {
            strSubstring = "";
        }
        boolean z = false;
        if (strSubstring.length() > IMGroupChatConfigSetting.LIZ().getGroupNameCountLimit()) {
            strSubstring = strSubstring.substring(0, IMGroupChatConfigSetting.LIZ().getGroupNameCountLimit());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        this.mInitName = strSubstring;
        if (!TextUtils.isEmpty(strSubstring)) {
            DmtEditText dmtEditText = this.mEditText;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                dmtEditText = null;
            }
            dmtEditText.setText(strSubstring);
        }
        DmtTextView dmtTextView = this.mSaveBtn;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSaveBtn");
            dmtTextView = null;
        }
        dmtTextView.setEnabled(false);
        if (ABImGroupAvatarOptimize.LIZ()) {
            if (conversation == null || (coreInfo3 = conversation.getCoreInfo()) == null || (strLIZ = coreInfo3.getIcon()) == null) {
                C1835430xko c1835430xko = C1838770xqC.LIZ;
                Conversation conversation2 = this.mConversation;
                c1835430xko.getClass();
                strLIZ = C1835430xko.LIZ(conversation2);
            }
        } else if (ConversationExtKt.LLLFF(this.mConversation)) {
            C1835430xko c1835430xko2 = C1838770xqC.LIZ;
            Conversation conversation3 = this.mConversation;
            c1835430xko2.getClass();
            strLIZ = C1835430xko.LIZ(conversation3);
        } else if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (strLIZ = coreInfo.getIcon()) == null) {
            C1835430xko c1835430xko3 = C1838770xqC.LIZ;
            Conversation conversation4 = this.mConversation;
            c1835430xko3.getClass();
            strLIZ = C1835430xko.LIZ(conversation4);
        }
        if (TextUtils.isEmpty(strLIZ)) {
            return;
        }
        if (!ConversationExtKt.LLLFF(this.mConversation)) {
            Conversation conversation5 = this.mConversation;
            if (conversation5 != null && (coreInfo2 = conversation5.getCoreInfo()) != null) {
                icon = coreInfo2.getIcon();
            } else {
                icon = null;
            }
            if (!TextUtils.isEmpty(icon)) {
                z = true;
            }
        }
        AvatarImageView avatarImageView = this.mAvatarImageView;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarImageView");
            avatarImageView = null;
        }
        GenericDraweeHierarchy hierarchy = avatarImageView.getHierarchy();
        if (hierarchy != null) {
            roundingParams = hierarchy.getRoundingParams();
            if (roundingParams != null) {
                roundingParams.setRoundAsCircle(z);
            }
        } else {
            roundingParams = null;
        }
        AvatarImageView avatarImageView2 = this.mAvatarImageView;
        if (avatarImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarImageView");
            avatarImageView2 = null;
        }
        GenericDraweeHierarchy hierarchy2 = avatarImageView2.getHierarchy();
        if (hierarchy2 != null) {
            hierarchy2.setRoundingParams(roundingParams);
        }
        AvatarImageView avatarImageView3 = this.mAvatarImageView;
        if (avatarImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarImageView");
            avatarImageView3 = null;
        }
        Context context = getContext();
        if (context != null) {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082898);
        }
        bindAvatarWithFailure(avatarImageView3, strLIZ, drawable);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public void onUpdateConversation(Conversation conversation, int i) {
        updateUI(conversation);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        fixPeekHeight();
        initEvent();
        updateUI(this.mConversation);
        checkShouldShowSoftInput();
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
            FragmentActivity activity = getActivity();
            if (activity != null) {
                showCenterToast(activity, getString(R.string.__res_0x7f11417d, String.valueOf(i)));
            } else {
                C1745020vOz.LIZJ(C1740710vI2.LIZJ(), getString(R.string.__res_0x7f11417d, String.valueOf(i)), 12);
            }
            int selectionEnd = Selection.getSelectionEnd(text);
            String strSubstring = text.toString().substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            editText.setText(strSubstring);
            Editable text2 = editText.getText();
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }

    public final void bindAvatarWithFailure(SimpleDraweeView simpleDraweeView, String str, Drawable drawable) {
        if (simpleDraweeView != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
            c555440Ljf.LIZ("cause_BaseChatProfileSetAvatarAndNameDialog");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIIZ = drawable;
            frescoLoadParams.LIZLLL = str;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutResource(), viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rmz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mRootContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView = null;
        if (this.mTargetHeight != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewGroup.LayoutParams(-1, this.mTargetHeight));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mvy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mSaveBtn = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mCancelBtn = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mAvatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1v__res_0x7f0ab541);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mChangeAvatarBtn = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJFF) {
            DmtTextView dmtTextView2 = this.mChangeAvatarBtn;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChangeAvatarBtn");
            } else {
                dmtTextView = dmtTextView2;
            }
            dmtTextView.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vzp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mEditText = (DmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dtd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.mClearBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hfb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.mEditBtn = (ImageButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
