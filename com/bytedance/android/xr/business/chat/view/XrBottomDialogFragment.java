package com.bytedance.android.xr.business.chat.view;

import X.C1074850dy4;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1828010xYq;
import X.C1828050xYu;
import X.C2234501CQz;
import X.InterfaceC1074860dy5;
import X.InterfaceC1812690xA8;
import X.InterfaceC1827950xYk;
import X.InterfaceC1828080xYx;
import X.InterfaceC1828090xYy;
import X.ViewTreeObserverOnGlobalLayoutListenerC1827970xYm;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS632S0100000_26;
import Y.AUListenerS190S0100000_2;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.chat.MsgContent;
import com.bytedance.android.xr.business.chat.view.PasteCareMentionEditText;
import com.bytedance.android.xr.business.chat.view.XrBottomDialogFragment;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.keyboard.KeyBoardObservable;
import com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParamsBuild;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class XrBottomDialogFragment extends DialogFragment implements TextWatcher, DialogInterface.OnShowListener, InterfaceC1074860dy5, KeyBoardObserver, SceneInterface {
    public static final C1828010xYq Companion = new C1828010xYq();
    public RecyclerView.Adapter<RecyclerView.ViewHolder> adapter;
    public float defaultHeight;
    public C1074850dy4 emojiInputView;
    public ViewTreeObserverOnGlobalLayoutListenerC1827970xYm keyboardStatePopupWindow;
    public float lastPosition;
    public long lastToastTime;
    public View mBackToFeedShare;
    public FrameLayout mContainer;
    public View mContentLayout;
    public ValueAnimator mCurrentAnimator;
    public PasteCareMentionEditText mEditText;
    public InterfaceC1812690xA8 mEditTextListener;
    public IEmojiChoosePanel mEmojiChoosePanel;
    public FadeImageView mEmojiView;
    public CharSequence mHint;
    public View mInputLayout;
    public boolean mIsResume;
    public ViewGroup mMiniPanelContainer;
    public ArrayList<MsgContent> mMsgList;
    public InterfaceC1828090xYy mMsgViewVisibilityChangeListener;
    public View.OnClickListener mOnClickListener;
    public View mOutView;
    public MeasureLinearLayout mOutWrapper;
    public LinearLayout mPanelContainer;
    public C1828050xYu mPanelContainerWatchedView;
    public FadeImageView mPublishView;
    public RecyclerView mRecyclerView;
    public ViewGroup mRootView;
    public TextWatcher mTextWatcher;
    public ViewGroup mVgCommentContainer;
    public int mViewType;
    public View mVwForwardShadow;
    public int maxLength;
    public boolean showEmojiPanel;
    public boolean showKeyBoard;
    public int currentPanelType = -1;
    public int cacheMsgListCount = XrConfigFetchImpl.LJJJJI().LIZLLL();
    public boolean isFirstShow = true;
    public final float TRANSPARENT_15 = 0.15f;

    @JvmStatic
    public static final XrBottomDialogFragment fromSavedInstanceState(CharSequence charSequence, int i, String str, ArrayList<MsgContent> arrayList) {
        Companion.getClass();
        return C1828010xYq.LIZ(charSequence, i, str, arrayList);
    }

    private final int getEmojiIconResource() {
        return R.drawable.__res_0x7f087578;
    }

    private final int getKeyboardIconResource() {
        return R.drawable.__res_0x7f087579;
    }

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d4529;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/xr/business/chat/view/XrBottomDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "XrBottomDialogFragment";
    }

    @Override // X.InterfaceC1074860dy5
    public boolean interceptEmojiClick(String emojiText, int i) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        return false;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final View getMBackToFeedShare() {
        return this.mBackToFeedShare;
    }

    public final FrameLayout getMContainer() {
        return this.mContainer;
    }

    public final View getMContentLayout() {
        return this.mContentLayout;
    }

    public final PasteCareMentionEditText getMEditText() {
        return this.mEditText;
    }

    public final FadeImageView getMEmojiView() {
        return this.mEmojiView;
    }

    public final View getMInputLayout() {
        return this.mInputLayout;
    }

    public final ViewGroup getMMiniPanelContainer() {
        return this.mMiniPanelContainer;
    }

    public final View getMOutView() {
        return this.mOutView;
    }

    public final MeasureLinearLayout getMOutWrapper() {
        return this.mOutWrapper;
    }

    public final LinearLayout getMPanelContainer() {
        return this.mPanelContainer;
    }

    public final RecyclerView getMRecyclerView() {
        return this.mRecyclerView;
    }

    public final ViewGroup getMVgCommentContainer() {
        return this.mVgCommentContainer;
    }

    public final View getMVwForwardShadow() {
        return this.mVwForwardShadow;
    }

    public final boolean checkEmojiChoosePanelInitial() {
        if (this.mEmojiChoosePanel == null) {
            addEmojiPanel();
        }
        if (this.mEmojiChoosePanel != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IEmojiChoosePanel iEmojiChoosePanel = this.mEmojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onDestroy();
        }
        this.mEditTextListener = null;
    }

    private final void closeChatPage() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        View view = this.mBackToFeedShare;
        if (view != null) {
            C1822360xPj.LJFF(view);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            C1822360xPj.LJFF(recyclerView2);
        }
        InterfaceC1828090xYy interfaceC1828090xYy = this.mMsgViewVisibilityChangeListener;
        if (interfaceC1828090xYy != null) {
            interfaceC1828090xYy.LIZIZ();
        }
    }

    private final void tryAdaptLightDarkMode() {
        PasteCareMentionEditText pasteCareMentionEditText;
        if (TiktokSkinHelper.isNightMode() && (pasteCareMentionEditText = this.mEditText) != null) {
            pasteCareMentionEditText.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198));
        }
    }

    public final void hideImeAndDismiss() {
        KeyboardUtils.dismissKeyboard(this.mEditText);
        dismiss();
        XrFeedShareSceneManager.a.getClass();
        if (!XrFeedShareSceneManager.LJJIIJ()) {
            closeChatPage();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        KeyBoardObservable keyBoardObservable;
        super.onPause();
        MeasureLinearLayout measureLinearLayout = this.mOutWrapper;
        if (measureLinearLayout != null && (keyBoardObservable = measureLinearLayout.getKeyBoardObservable()) != null) {
            keyBoardObservable.unRegister(this);
        }
        hideImeAndDismiss();
    }

    public final void openChatPage() {
        View view = this.mBackToFeedShare;
        if (view != null) {
            C1822360xPj.LJI(view);
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            C1822360xPj.LJI(recyclerView);
        }
        InterfaceC1828090xYy interfaceC1828090xYy = this.mMsgViewVisibilityChangeListener;
        if (interfaceC1828090xYy != null) {
            interfaceC1828090xYy.LIZ();
        }
    }

    public final void removeFirstMsg() {
        ArrayList<MsgContent> arrayList;
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null && recyclerView.getVisibility() == 0 && (arrayList = this.mMsgList) != null && arrayList.size() > 0 && (adapter = this.adapter) != null) {
            adapter.notifyItemRemoved(0);
        }
    }

    @Override // X.InterfaceC1074860dy5
    public void sendMsg() {
        Editable text;
        PasteCareMentionEditText pasteCareMentionEditText = this.mEditText;
        if (pasteCareMentionEditText != null) {
            text = pasteCareMentionEditText.getText();
        } else {
            text = null;
        }
        sendInputTextMsg(String.valueOf(text));
    }

    public final void updatePublishViewEnable() {
        Editable text;
        boolean z;
        PasteCareMentionEditText pasteCareMentionEditText = this.mEditText;
        if (pasteCareMentionEditText != null) {
            text = pasteCareMentionEditText.getText();
        } else {
            text = null;
        }
        FadeImageView fadeImageView = this.mPublishView;
        if (fadeImageView != null) {
            if (text != null && text.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            fadeImageView.setEnabled(!z);
        }
    }

    private final void initListenerAndWatcher() {
        this.mOnClickListener = new ACListenerS40S0100000_2(this, 986);
        SimpleTextWatcher simpleTextWatcher = new SimpleTextWatcher() { // from class: X.0xYs
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                this.a.updatePublishViewEnable();
            }

            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Editable text;
                int length;
                String string;
                int length2;
                boolean z;
                Intrinsics.checkNotNullParameter(s, "s");
                PasteCareMentionEditText mEditText = this.a.getMEditText();
                Editable text2 = null;
                if (mEditText != null) {
                    text = mEditText.getText();
                } else {
                    text = null;
                }
                int length3 = 0;
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                try {
                    EmojiViewHelper.checkEmoji(this.a.getMEditText());
                    IEmojiChoosePanel iEmojiChoosePanel = this.a.mEmojiChoosePanel;
                    if (iEmojiChoosePanel != null) {
                        if (text != null && text.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        iEmojiChoosePanel.onInputTextChanged(z);
                    }
                    if (text != null) {
                        string = text.subSequence(i, i + i3).toString();
                    } else {
                        string = null;
                    }
                    int i4 = 50;
                    if (length > 50) {
                        this.a.tryToastTooLong();
                        int selectionEnd = Selection.getSelectionEnd(text);
                        String strValueOf = String.valueOf(text);
                        this.a.getContext();
                        if (EmojiViewHelper.LIZLLL(string) == 1) {
                            i4 = length - i3;
                        }
                        String strSubstring = strValueOf.substring(0, i4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        PasteCareMentionEditText mEditText2 = this.a.getMEditText();
                        if (mEditText2 != null) {
                            mEditText2.setText(strSubstring);
                        }
                        PasteCareMentionEditText mEditText3 = this.a.getMEditText();
                        if (mEditText3 != null && (text2 = mEditText3.getText()) != null) {
                            length2 = text2.length();
                        } else {
                            length2 = 0;
                        }
                        if (selectionEnd > length2) {
                            if (text2 != null) {
                                length3 = text2.length();
                            }
                            selectionEnd = length3;
                        }
                        Selection.setSelection(text2, selectionEnd);
                        text = text2;
                    }
                    InterfaceC1812690xA8 interfaceC1812690xA8 = this.a.mEditTextListener;
                    if (interfaceC1812690xA8 != null) {
                        interfaceC1812690xA8.LIZ(String.valueOf(text));
                    }
                } catch (ArrayStoreException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.XrBottomDialogFragment$initListenerAndWatcher$2", "otecha1", "java/lang/ArrayStoreException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
        this.mTextWatcher = simpleTextWatcher;
        PasteCareMentionEditText pasteCareMentionEditText = this.mEditText;
        if (pasteCareMentionEditText != null) {
            pasteCareMentionEditText.addTextChangedListener(simpleTextWatcher);
        }
        PasteCareMentionEditText pasteCareMentionEditText2 = this.mEditText;
        if (pasteCareMentionEditText2 != null) {
            pasteCareMentionEditText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0xYw
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (keyEvent != null && keyEvent.getKeyCode() == 66) {
                        return true;
                    }
                    return false;
                }
            });
        }
        FadeImageView fadeImageView = this.mPublishView;
        if (fadeImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageView, this.mOnClickListener);
        }
    }

    private final void updateCommentEditLayoutStyle() {
        ViewGroup viewGroup = this.mVgCommentContainer;
        if (viewGroup instanceof LinearLayout) {
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.widget.LinearLayout");
            ((LinearLayout) viewGroup).setGravity(48);
        }
        PasteCareMentionEditText pasteCareMentionEditText = this.mEditText;
        if (pasteCareMentionEditText != null) {
            pasteCareMentionEditText.setMinHeight(UnitUtils.dp2px(36.0d));
            pasteCareMentionEditText.setMaxLines(4);
            pasteCareMentionEditText.getLayoutParams().height = -2;
            pasteCareMentionEditText.requestLayout();
            pasteCareMentionEditText.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(pasteCareMentionEditText.getResources(), R.color.__res_0x7f060198));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        ValueAnimator valueAnimator = this.mCurrentAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        ViewTreeObserverOnGlobalLayoutListenerC1827970xYm viewTreeObserverOnGlobalLayoutListenerC1827970xYm = this.keyboardStatePopupWindow;
        if (viewTreeObserverOnGlobalLayoutListenerC1827970xYm != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewTreeObserverOnGlobalLayoutListenerC1827970xYm);
        }
        KeyboardUtils.dismissKeyboard(this.mEditText);
        try {
            super.dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.xrb1", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            super.dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        KeyBoardObservable keyBoardObservable;
        super.onResume();
        MeasureLinearLayout measureLinearLayout = this.mOutWrapper;
        if (measureLinearLayout != null && (keyBoardObservable = measureLinearLayout.getKeyBoardObservable()) != null) {
            keyBoardObservable.register(this);
        }
        PasteCareMentionEditText pasteCareMentionEditText = this.mEditText;
        if (pasteCareMentionEditText != null) {
            pasteCareMentionEditText.requestFocus();
        }
        this.mIsResume = true;
        openKeyboard(true ^ this.showEmojiPanel, CameraPositionSearchWaitTime.DEFAULT);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        WindowManager.LayoutParams attributes;
        super.onStart();
        try {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                attributes.dimAmount = this.TRANSPARENT_15;
                window.setAttributes(attributes);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.xrb1", "ost", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void tryToastTooLong() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (System.currentTimeMillis() - this.lastToastTime > 3000) {
            this.lastToastTime = jCurrentTimeMillis;
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11ba13, null, 3000, 5);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0dy4] */
    private final void addEmojiPanel() {
        final PasteCareMentionEditText pasteCareMentionEditText;
        if (this.mPanelContainer == null || (pasteCareMentionEditText = this.mEditText) == null) {
            return;
        }
        if (this.emojiInputView == null) {
            Intrinsics.checkNotNull(pasteCareMentionEditText);
            this.emojiInputView = new IBaseEmojiView(pasteCareMentionEditText, this) { // from class: X.0dy4
                public final EditText LIZ;
                public final InputConnection LIZIZ;
                public final InterfaceC1074860dy5 LIZJ;

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final /* synthetic */ void inputEmojiClick(String str, String str2) {
                    IBaseEmojiView.CC.$default$inputEmojiClick(this, str, str2);
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final /* synthetic */ boolean isEditInputEmpty() {
                    return IBaseEmojiView.CC.$default$isEditInputEmpty(this);
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void onBigEmojiShow(int i, BaseEmoji baseEmoji, int i2, int i3) {
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final /* synthetic */ void onEmojiPanelShow(IEmojiType iEmojiType) {
                    IBaseEmojiView.CC.$default$onEmojiPanelShow(this, iEmojiType);
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final /* synthetic */ void onTabSelected(boolean z, int i) {
                    IBaseEmojiView.CC.$default$onTabSelected(this, z, i);
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void searchGif() {
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final /* synthetic */ void searchGifWithWord(String str, int i, String str2) {
                    IBaseEmojiView.CC.$default$searchGifWithWord(this, str, i, str2);
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void sendBigEmoji(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, Object> map) {
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final String getTextFromEditText() {
                    return this.LIZ.getText().toString();
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void sendMsg() {
                    XrRtcLogger.LIZ.LIZIZ("", "XrEmojiInputViewImpl", "sendMsg");
                    this.LIZJ.sendMsg();
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void onKeyCode(int i) {
                    if (i == 67) {
                        KeyEvent keyEvent = new KeyEvent(0, 67);
                        InputConnection inputConnection = this.LIZIZ;
                        if (inputConnection != null) {
                            inputConnection.sendKeyEvent(keyEvent);
                        } else {
                            this.LIZ.dispatchKeyEvent(keyEvent);
                        }
                    }
                }

                {
                    this.LIZ = pasteCareMentionEditText;
                    this.LIZIZ = pasteCareMentionEditText.onCreateInputConnection(new EditorInfo());
                    this.LIZJ = this;
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void inputEmoji(String str, int i) {
                    EmojiServiceProxy.get().getSmallService().addEmojiUsage(str);
                    if (this.LIZJ.interceptEmojiClick(str, i)) {
                        return;
                    }
                    if (i == 1 && !this.LIZJ.onEmojiClick(str, i)) {
                        return;
                    }
                    int selectionStart = this.LIZ.getSelectionStart();
                    int selectionEnd = this.LIZ.getSelectionEnd();
                    int iMax = Math.max(0, selectionStart);
                    int iMax2 = Math.max(0, selectionEnd);
                    if (iMax == iMax2) {
                        this.LIZ.getText().insert(iMax, str);
                    } else {
                        try {
                            this.LIZ.getText().replace(iMax, iMax2, str);
                        } catch (IndexOutOfBoundsException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.xre6", "inpem", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    int length = iMax + str.length();
                    if (length >= this.LIZ.length()) {
                        EditText editText = this.LIZ;
                        editText.setSelection(editText.length());
                    } else {
                        this.LIZ.setSelection(length);
                    }
                }
            };
        }
        EmojiChooseParamsBuild emojiChooseParamsBuild = new EmojiChooseParamsBuild(0);
        emojiChooseParamsBuild.setLandscape(false);
        emojiChooseParamsBuild.LIZ.showLastEmoji = true;
        emojiChooseParamsBuild.buildSmallEmojis();
        emojiChooseParamsBuild.setLightDarkMode(true);
        EmojiChooseParams emojiChooseParams = emojiChooseParamsBuild.LIZ;
        emojiChooseParams.isEnableEmojiTabLayout = false;
        emojiChooseParams.enableSmallEmojiSendBtn = true;
        EmojiChooseParams emojiChooseParamsBuild2 = emojiChooseParamsBuild.build();
        IEmojiService iEmojiService = EmojiServiceProxy.get();
        C1074850dy4 c1074850dy4 = this.emojiInputView;
        Intrinsics.checkNotNull(c1074850dy4);
        LinearLayout linearLayout = this.mPanelContainer;
        Intrinsics.checkNotNull(linearLayout);
        IEmojiChoosePanel emojiChoosePanel = iEmojiService.getEmojiChoosePanel(3, c1074850dy4, linearLayout, emojiChooseParamsBuild2);
        this.mEmojiChoosePanel = emojiChoosePanel;
        LinearLayout linearLayout2 = this.mPanelContainer;
        if (linearLayout2 != null) {
            Intrinsics.checkNotNull(emojiChoosePanel);
            linearLayout2.addView(emojiChoosePanel.getView());
        }
    }

    private final void initData() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.defaultHeight = getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070ed3);
        this.maxLength = arguments.getInt("maxLength");
        this.mHint = arguments.getCharSequence("hint");
        this.mMsgList = arguments.getParcelableArrayList("msgList");
        PasteCareMentionEditText pasteCareMentionEditText = this.mEditText;
        if (pasteCareMentionEditText != null) {
            pasteCareMentionEditText.addTextChangedListener(this);
        }
        PasteCareMentionEditText pasteCareMentionEditText2 = this.mEditText;
        if (pasteCareMentionEditText2 != null) {
            pasteCareMentionEditText2.setText(arguments.getString("text"));
        }
        this.mViewType = arguments.getInt("viewType");
        updatePublishViewEnable();
        addEmojiPanel();
        if (this.showEmojiPanel) {
            handlePanelMoveAnimator(2, this.lastPosition, this.defaultHeight);
        }
        initMsgView();
    }

    private final void initMsgView() {
        XrFeedShareSceneManager.a.getClass();
        if (!XrFeedShareSceneManager.LJJIIJ()) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                C1822360xPj.LJI(recyclerView);
            }
            View view = this.mOutView;
            if (view != null) {
                C1822360xPj.LJFF(view);
            }
            WrapContentLinearLayoutManager wrapContentLinearLayoutManager = new WrapContentLinearLayoutManager(getContext());
            wrapContentLinearLayoutManager.setStackFromEnd(true);
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(wrapContentLinearLayoutManager);
            }
            final RecyclerView recyclerView3 = this.mRecyclerView;
            final ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 987);
            if (recyclerView3 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView3, new ATListenerS632S0100000_26(new GestureDetector(recyclerView3.getContext(), new GestureDetector.OnGestureListener() { // from class: X.0xYt
                    @Override // android.view.GestureDetector.OnGestureListener
                    public final boolean onDown(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        return false;
                    }

                    @Override // android.view.GestureDetector.OnGestureListener
                    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                        Intrinsics.checkNotNullParameter(e2, "e2");
                        return false;
                    }

                    @Override // android.view.GestureDetector.OnGestureListener
                    public final void onLongPress(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // android.view.GestureDetector.OnGestureListener
                    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                        Intrinsics.checkNotNullParameter(e2, "e2");
                        return false;
                    }

                    @Override // android.view.GestureDetector.OnGestureListener
                    public final void onShowPress(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // android.view.GestureDetector.OnGestureListener
                    public final boolean onSingleTapUp(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        aCListenerS40S0100000_2.onClick(recyclerView3);
                        return false;
                    }
                }), 16));
                return;
            }
            return;
        }
        RecyclerView recyclerView4 = this.mRecyclerView;
        if (recyclerView4 != null) {
            C1822360xPj.LJFF(recyclerView4);
        }
        View view2 = this.mOutView;
        if (view2 == null) {
            return;
        }
        C1822360xPj.LJI(view2);
    }

    private final void initView() {
        C1828050xYu c1828050xYu;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int emojiIconResource;
        updateCommentEditLayoutStyle();
        FadeImageView fadeImageView = this.mEmojiView;
        if (fadeImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageView, new ACListenerS40S0100000_2(this, 988));
        }
        FadeImageView fadeImageView2 = this.mEmojiView;
        if (fadeImageView2 != null) {
            if (this.showEmojiPanel) {
                emojiIconResource = getKeyboardIconResource();
            } else {
                emojiIconResource = getEmojiIconResource();
            }
            fadeImageView2.setImageResource(emojiIconResource);
        }
        PasteCareMentionEditText pasteCareMentionEditText = this.mEditText;
        if (pasteCareMentionEditText != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(pasteCareMentionEditText, new ACListenerS40S0100000_2(this, 989));
        }
        MeasureLinearLayout measureLinearLayout = this.mOutWrapper;
        if (measureLinearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(measureLinearLayout, new ACListenerS40S0100000_2(this, 990));
        }
        MeasureLinearLayout measureLinearLayout2 = this.mOutWrapper;
        if (measureLinearLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(measureLinearLayout2, R.id.container)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04fE
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1195304fE.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1195304fE viewOnClickListenerC1195304fE, View view) {
                    String simpleName;
                    viewOnClickListenerC1195304fE.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1195304fE.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.XrBottomDialogFragment$initView$4", "com_bytedance_android_xr_business_chat_view_XrBottomDialogFragment$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        LinearLayout linearLayout = this.mPanelContainer;
        if (linearLayout != null) {
            c1828050xYu = new C1828050xYu(linearLayout);
        } else {
            c1828050xYu = null;
        }
        this.mPanelContainerWatchedView = c1828050xYu;
        if (c1828050xYu != null) {
            c1828050xYu.LIZIZ = new InterfaceC1828080xYx() { // from class: X.0xYv
                @Override // X.InterfaceC1828080xYx
                public final void LIZ(int i) {
                    boolean z;
                    IEmojiChoosePanel iEmojiChoosePanel;
                    if (i == 0 && this.LIZ.checkEmojiChoosePanelInitial() && (iEmojiChoosePanel = this.LIZ.mEmojiChoosePanel) != null) {
                        iEmojiChoosePanel.LJII();
                    }
                    IEmojiChoosePanel iEmojiChoosePanel2 = this.LIZ.mEmojiChoosePanel;
                    if (iEmojiChoosePanel2 != null) {
                        if (i == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        iEmojiChoosePanel2.panelChangeStart(z, null);
                    }
                }
            };
        }
    }

    public final void insertLastMsg() {
        ArrayList<MsgContent> arrayList;
        Boolean boolValueOf;
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null && recyclerView.getVisibility() == 0 && (arrayList = this.mMsgList) != null && arrayList.size() > 0) {
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 != null) {
                boolValueOf = Boolean.valueOf(recyclerView2.canScrollVertically(1));
            } else {
                boolValueOf = null;
            }
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = this.adapter;
            if (adapter2 != null) {
                adapter2.notifyItemInserted(arrayList.size() - 1);
            }
            if ((Intrinsics.areEqual(boolValueOf, Boolean.FALSE) || arrayList.get(arrayList.size() - 1).a == XrUserManager.LIZJ()) && (adapter = this.adapter) != null) {
                if (adapter.getItemCount() > this.cacheMsgListCount) {
                    RecyclerView recyclerView3 = this.mRecyclerView;
                    if (recyclerView3 != null) {
                        recyclerView3.smoothScrollToPosition(adapter.getItemCount() - 1);
                        return;
                    }
                    return;
                }
                RecyclerView recyclerView4 = this.mRecyclerView;
                if (recyclerView4 == null) {
                    return;
                }
                recyclerView4.scrollToPosition(adapter.getItemCount() - 1);
            }
        }
    }

    public final void registerXrEditTextListener(InterfaceC1812690xA8 interfaceC1812690xA8) {
        this.mEditTextListener = interfaceC1812690xA8;
    }

    public final void setMBackToFeedShare(View view) {
        this.mBackToFeedShare = view;
    }

    public final void setMContainer(FrameLayout frameLayout) {
        this.mContainer = frameLayout;
    }

    public final void setMContentLayout(View view) {
        this.mContentLayout = view;
    }

    public final void setMEditText(PasteCareMentionEditText pasteCareMentionEditText) {
        this.mEditText = pasteCareMentionEditText;
    }

    public final void setMEmojiView(FadeImageView fadeImageView) {
        this.mEmojiView = fadeImageView;
    }

    public final void setMInputLayout(View view) {
        this.mInputLayout = view;
    }

    public final void setMMiniPanelContainer(ViewGroup viewGroup) {
        this.mMiniPanelContainer = viewGroup;
    }

    public final void setMOutView(View view) {
        this.mOutView = view;
    }

    public final void setMOutWrapper(MeasureLinearLayout measureLinearLayout) {
        this.mOutWrapper = measureLinearLayout;
    }

    public final void setMPanelContainer(LinearLayout linearLayout) {
        this.mPanelContainer = linearLayout;
    }

    public final void setMRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
    }

    public final void setMVgCommentContainer(ViewGroup viewGroup) {
        this.mVgCommentContainer = viewGroup;
    }

    public final void setMVwForwardShadow(View view) {
        this.mVwForwardShadow = view;
    }

    public final void registerXrMsgVieVisibilityChangeListener(InterfaceC1828090xYy listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mMsgViewVisibilityChangeListener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120cf0);
    }

    private final void tryToUpdateMiniEmojiPanelVisibility(boolean z) {
        int i;
        ViewGroup viewGroup = this.mMiniPanelContainer;
        if (viewGroup != null) {
            Intrinsics.checkNotNull(viewGroup);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        MeasureLinearLayout measureLinearLayout = this.mOutWrapper;
        if (measureLinearLayout != null && RomUtils.isVivoRom()) {
            measureLinearLayout.b++;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("showEmojiPanel")) {
            this.showEmojiPanel = true;
        }
        if (window != null) {
            window.setSoftInputMode(48);
            window.setGravity(80);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setCancelable(true);
        return dialogOnCreateDialog;
    }

    public final void sendInputTextMsg(String str) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendInputTextMsg, msgContent = ");
        sb.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrBottomDialogFragment", StringBuilderCache.release(sb), 1);
        InterfaceC1812690xA8 interfaceC1812690xA8 = this.mEditTextListener;
        if (interfaceC1812690xA8 != null && interfaceC1812690xA8.LIZIZ(str)) {
            InterfaceC1812690xA8 interfaceC1812690xA82 = this.mEditTextListener;
            if (interfaceC1812690xA82 != null) {
                interfaceC1812690xA82.LIZ("");
            }
            PasteCareMentionEditText pasteCareMentionEditText = this.mEditText;
            if (pasteCareMentionEditText != null) {
                pasteCareMentionEditText.setText("");
            }
        }
    }

    private final void onKeyboardVisibleStateChanged(boolean z) {
        int i = 8;
        if (z) {
            FadeImageView fadeImageView = this.mEmojiView;
            if (fadeImageView != null) {
                fadeImageView.setImageResource(getEmojiIconResource());
            }
            C1828050xYu c1828050xYu = this.mPanelContainerWatchedView;
            if (c1828050xYu != null) {
                c1828050xYu.LIZ(8);
            }
            handlePanelMoveAnimator(1, this.lastPosition, KeyboardUtils.getKeyBoardHeightInPx());
            tryToUpdateMiniEmojiPanelVisibility(true);
            return;
        }
        FadeImageView fadeImageView2 = this.mEmojiView;
        if (fadeImageView2 != null) {
            fadeImageView2.setImageResource(getKeyboardIconResource());
        }
        if (this.showEmojiPanel) {
            handlePanelMoveAnimator(2, this.lastPosition, KeyboardUtils.getKeyBoardHeightInPx());
        } else {
            handlePanelMoveAnimator(0, this.lastPosition, 0.0f);
        }
        C1828050xYu c1828050xYu2 = this.mPanelContainerWatchedView;
        if (c1828050xYu2 != null) {
            if (this.showEmojiPanel) {
                i = 0;
            }
            c1828050xYu2.LIZ(i);
        }
        tryToUpdateMiniEmojiPanelVisibility(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnShowListener(this);
        }
        initKeyboardHeightHelper(getContext(), this.mRootView);
        initView();
        initData();
        if (bundle != null) {
            try {
                super.dismiss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.xrb1", "oaccr", "java/lang/IllegalStateException", ProfileManager.VERSION);
                super.dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    public final void openKeyboard(final boolean z, int i) {
        PasteCareMentionEditText pasteCareMentionEditText = this.mEditText;
        if (pasteCareMentionEditText != null) {
            TimonTransmit.android_view_View_postDelayed(pasteCareMentionEditText, new Runnable(this) { // from class: X.0xYr
                public CallbackRunnable _d_p;
                public final /* synthetic */ XrBottomDialogFragment b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (z) {
                        CrashlyticsWrapper.log(4, "XrBottomDialogFragment", "openKeyboard");
                        PasteCareMentionEditText mEditText = this.b.getMEditText();
                        if (mEditText != null) {
                            mEditText.requestFocus();
                        }
                        KeyboardUtils.openKeyboardImplicit(this.b.getMEditText());
                    } else {
                        KeyboardUtils.dismissKeyboard(this.b.getMEditText());
                    }
                    XrBottomDialogFragment xrBottomDialogFragment = this.b;
                    xrBottomDialogFragment.showEmojiPanel = !z;
                    xrBottomDialogFragment.mIsResume = false;
                }
            }, i);
        }
    }

    private final void initKeyboardHeightHelper(Context context, ViewGroup viewGroup) {
        if (context != null && viewGroup != null) {
            final ViewTreeObserverOnGlobalLayoutListenerC1827970xYm viewTreeObserverOnGlobalLayoutListenerC1827970xYm = new ViewTreeObserverOnGlobalLayoutListenerC1827970xYm(context, viewGroup);
            this.keyboardStatePopupWindow = viewTreeObserverOnGlobalLayoutListenerC1827970xYm;
            viewTreeObserverOnGlobalLayoutListenerC1827970xYm.h = new InterfaceC1827950xYk() { // from class: X.0xYp
                @Override // X.InterfaceC1827950xYk
                public final void onClosed() {
                    this.LIZ.updateSoftKeyboardState(false, 0);
                }

                @Override // X.InterfaceC1827950xYk
                public final void LIZ() {
                    XrFeedShareSceneManager.a.getClass();
                    if (!XrFeedShareSceneManager.LJJIIJ()) {
                        this.LIZ.openChatPage();
                    }
                }

                @Override // X.InterfaceC1827950xYk
                public final void onOpened(int i) {
                    XrBottomDialogFragment xrBottomDialogFragment = this.LIZ;
                    if (xrBottomDialogFragment.currentPanelType != 1) {
                        xrBottomDialogFragment.updateSoftKeyboardState(true, i);
                    }
                }
            };
            viewTreeObserverOnGlobalLayoutListenerC1827970xYm.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0xYl
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    InterfaceC1827950xYk interfaceC1827950xYk = viewTreeObserverOnGlobalLayoutListenerC1827970xYm.h;
                    if (interfaceC1827950xYk != null) {
                        interfaceC1827950xYk.onClosed();
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    @Override // com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateSoftKeyboardState(boolean r2, int r3) {
        /*
            r1 = this;
            if (r2 == 0) goto L14
            com.ss.android.ugc.aweme.base.utils.KeyboardUtils.saveKeyBoardHeightInPx(r3)
            boolean r0 = r1.isFirstShow
            if (r0 == 0) goto Ld
            boolean r0 = r1.showEmojiPanel
            if (r0 != 0) goto L14
        Ld:
            r0 = 1
            r1.onKeyboardVisibleStateChanged(r0)
        L11:
            r1.showKeyBoard = r2
            return
        L14:
            r0 = 0
            r1.onKeyboardVisibleStateChanged(r0)
            boolean r0 = r1.showEmojiPanel
            if (r0 != 0) goto L11
            r1.dismiss()
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.chat.view.XrBottomDialogFragment.updateSoftKeyboardState(boolean, int):void");
    }

    @Override // X.InterfaceC1074860dy5
    public boolean onEmojiClick(String emojiText, int i) {
        int length;
        Editable text;
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        if (TextUtils.isEmpty(emojiText)) {
            return false;
        }
        PasteCareMentionEditText pasteCareMentionEditText = this.mEditText;
        if (pasteCareMentionEditText != null && pasteCareMentionEditText.getText() != null) {
            PasteCareMentionEditText pasteCareMentionEditText2 = this.mEditText;
            if (pasteCareMentionEditText2 != null && (text = pasteCareMentionEditText2.getText()) != null) {
                length = text.length();
            } else {
                length = emojiText.length();
            }
            if (length > 50) {
                tryToastTooLong();
                return false;
            }
            return true;
        }
        return true;
    }

    private final void handlePanelMoveAnimator(final int i, float f, float f2) {
        this.currentPanelType = i;
        this.lastPosition = f2;
        if (this.isFirstShow) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.getString("hint");
            }
            View view = this.mInputLayout;
            if (view != null) {
                C1822360xPj.LJI(view);
            }
            this.isFirstShow = false;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 11));
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(250L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0xVd
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                int i2 = i;
                if (i2 != 1 && i2 != 0) {
                    C1828050xYu c1828050xYu = this.mPanelContainerWatchedView;
                    if (c1828050xYu != null) {
                        c1828050xYu.LIZ(0);
                        return;
                    }
                    return;
                }
                C1828050xYu c1828050xYu2 = this.mPanelContainerWatchedView;
                if (c1828050xYu2 == null) {
                    return;
                }
                c1828050xYu2.LIZ(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                RecyclerView mRecyclerView;
                RecyclerView mRecyclerView2;
                Intrinsics.checkNotNullParameter(animator, "animator");
                XrBottomDialogFragment xrBottomDialogFragment = this;
                RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = null;
                if (xrBottomDialogFragment.adapter == null) {
                    ArrayList<MsgContent> arrayList = xrBottomDialogFragment.mMsgList;
                    if (arrayList != null) {
                        adapter = new RecyclerView.Adapter<RecyclerView.ViewHolder>(arrayList) { // from class: X.0xTI
                            public final List<MsgContent> a;

                            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                            public final int getItemCount() {
                                return this.a.size();
                            }

                            {
                                Intrinsics.checkNotNullParameter(arrayList, "data");
                                this.a = arrayList;
                            }

                            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                            public final int getItemViewType(int i2) {
                                return this.a.get(i2).d;
                            }

                            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                C1828640xZr c1828640xZr = XrPageZoomLargeExp.LIZ;
                                Context context = parent.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                LayoutInflater layoutInflaterFrom = LayoutInflater.from(XrPageZoomLargeExp.LIZIZ(context));
                                if (i2 == 0) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d454b, parent, false);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                    return new C1824580xTJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d454c, parent, false);
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                                return new C1824590xTK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                            }

                            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i2) {
                                Intrinsics.checkNotNullParameter(holder, "holder");
                                MsgContent msgContent = this.a.get(i2);
                                if (holder instanceof C1824580xTJ) {
                                    C1824580xTJ c1824580xTJ = (C1824580xTJ) holder;
                                    final OvalClipImageView ovalClipImageView = c1824580xTJ.b;
                                    XrUserManager.LJI(msgContent.a, msgContent.b, new InterfaceC1818620xJh() { // from class: X.0xBa
                                        @Override // X.InterfaceC1818620xJh
                                        public final void onFail(String str) {
                                        }

                                        @Override // X.InterfaceC1818620xJh
                                        public final void LIZ(C1824700xTV user) {
                                            String strLIZ;
                                            Intrinsics.checkNotNullParameter(user, "user");
                                            C20956082t c20956082tLIZ = user.LIZ();
                                            if (c20956082tLIZ != null && (strLIZ = c20956082tLIZ.LIZ()) != null) {
                                                ovalClipImageView.LJI(Integer.valueOf(C1814110xCQ.LIZJ(36)), Integer.valueOf(C1814110xCQ.LIZJ(36)), strLIZ);
                                            }
                                        }
                                    });
                                    c1824580xTJ.c.setText(msgContent.c);
                                    EmojiViewHelper.checkEmoji(c1824580xTJ.c);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1824580xTJ.b, new View.OnClickListener() { // from class: X.05eC
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            ViewEventTracker.onViewClick(view2);
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view2);
                                            } else {
                                                OperateMonitor.onClick(view2, ViewOnClickListenerC1443705eC.class.getName());
                                                LIZ(this, view2);
                                            }
                                        }

                                        public static void LIZ(ViewOnClickListenerC1443705eC viewOnClickListenerC1443705eC, View view2) {
                                            viewOnClickListenerC1443705eC.getClass();
                                            String simpleName = null;
                                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrChatMsgAdapter", null, "click rightAvatar", 2);
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(",2,");
                                                    sb.append(viewOnClickListenerC1443705eC.toString());
                                                    sb.append(',');
                                                    if (view2 != null) {
                                                        simpleName = view2.getClass().getSimpleName();
                                                    }
                                                    sb.append(simpleName);
                                                    sb.append(',');
                                                    sb.append(strLIZ);
                                                    C0XNL.LIZJ.LIZ(sb.toString());
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.ada.XrChatMsgAdapter$onBindViewHolder$1", "com_bytedance_android_xr_business_chat_adapter_XrChatMsgAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1824580xTJ.d, new View.OnClickListener() { // from class: X.05eE
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            ViewEventTracker.onViewClick(view2);
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view2);
                                            } else {
                                                OperateMonitor.onClick(view2, ViewOnClickListenerC1443905eE.class.getName());
                                                LIZ(this, view2);
                                            }
                                        }

                                        public static void LIZ(ViewOnClickListenerC1443905eE viewOnClickListenerC1443905eE, View view2) {
                                            viewOnClickListenerC1443905eE.getClass();
                                            String simpleName = null;
                                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrChatMsgAdapter", null, "click rightMsgContainer", 2);
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(",2,");
                                                    sb.append(viewOnClickListenerC1443905eE.toString());
                                                    sb.append(',');
                                                    if (view2 != null) {
                                                        simpleName = view2.getClass().getSimpleName();
                                                    }
                                                    sb.append(simpleName);
                                                    sb.append(',');
                                                    sb.append(strLIZ);
                                                    C0XNL.LIZJ.LIZ(sb.toString());
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.ada.XrChatMsgAdapter$onBindViewHolder$2", "com_bytedance_android_xr_business_chat_adapter_XrChatMsgAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                    return;
                                }
                                if (holder instanceof C1824590xTK) {
                                    C1824590xTK c1824590xTK = (C1824590xTK) holder;
                                    final OvalClipImageView ovalClipImageView2 = c1824590xTK.b;
                                    XrUserManager.LJI(msgContent.a, msgContent.b, new InterfaceC1818620xJh() { // from class: X.0xBa
                                        @Override // X.InterfaceC1818620xJh
                                        public final void onFail(String str) {
                                        }

                                        @Override // X.InterfaceC1818620xJh
                                        public final void LIZ(C1824700xTV user) {
                                            String strLIZ;
                                            Intrinsics.checkNotNullParameter(user, "user");
                                            C20956082t c20956082tLIZ = user.LIZ();
                                            if (c20956082tLIZ != null && (strLIZ = c20956082tLIZ.LIZ()) != null) {
                                                ovalClipImageView2.LJI(Integer.valueOf(C1814110xCQ.LIZJ(36)), Integer.valueOf(C1814110xCQ.LIZJ(36)), strLIZ);
                                            }
                                        }
                                    });
                                    c1824590xTK.c.setText(msgContent.c);
                                    EmojiViewHelper.checkEmoji(c1824590xTK.c);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1824590xTK.b, new View.OnClickListener() { // from class: X.05eD
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            ViewEventTracker.onViewClick(view2);
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view2);
                                            } else {
                                                OperateMonitor.onClick(view2, ViewOnClickListenerC1443805eD.class.getName());
                                                LIZ(this, view2);
                                            }
                                        }

                                        public static void LIZ(ViewOnClickListenerC1443805eD viewOnClickListenerC1443805eD, View view2) {
                                            viewOnClickListenerC1443805eD.getClass();
                                            String simpleName = null;
                                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrChatMsgAdapter", null, "click rightAvatar", 2);
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(",2,");
                                                    sb.append(viewOnClickListenerC1443805eD.toString());
                                                    sb.append(',');
                                                    if (view2 != null) {
                                                        simpleName = view2.getClass().getSimpleName();
                                                    }
                                                    sb.append(simpleName);
                                                    sb.append(',');
                                                    sb.append(strLIZ);
                                                    C0XNL.LIZJ.LIZ(sb.toString());
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.ada.XrChatMsgAdapter$onBindViewHolder$3", "com_bytedance_android_xr_business_chat_adapter_XrChatMsgAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1824590xTK.d, new View.OnClickListener() { // from class: X.05eF
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            ViewEventTracker.onViewClick(view2);
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view2);
                                            } else {
                                                OperateMonitor.onClick(view2, ViewOnClickListenerC1444005eF.class.getName());
                                                LIZ(this, view2);
                                            }
                                        }

                                        public static void LIZ(ViewOnClickListenerC1444005eF viewOnClickListenerC1444005eF, View view2) {
                                            viewOnClickListenerC1444005eF.getClass();
                                            String simpleName = null;
                                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrChatMsgAdapter", null, "click rightMsgContainer", 2);
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(",2,");
                                                    sb.append(viewOnClickListenerC1444005eF.toString());
                                                    sb.append(',');
                                                    if (view2 != null) {
                                                        simpleName = view2.getClass().getSimpleName();
                                                    }
                                                    sb.append(simpleName);
                                                    sb.append(',');
                                                    sb.append(strLIZ);
                                                    C0XNL.LIZJ.LIZ(sb.toString());
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.ada.XrChatMsgAdapter$onBindViewHolder$4", "com_bytedance_android_xr_business_chat_adapter_XrChatMsgAdapter$onBindViewHolder$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                    return;
                                }
                                throw new IllegalArgumentException();
                            }
                        };
                    }
                    xrBottomDialogFragment.adapter = adapter;
                }
                RecyclerView mRecyclerView3 = this.getMRecyclerView();
                if ((mRecyclerView3 == null || mRecyclerView3.getAdapter() == null) && (mRecyclerView = this.getMRecyclerView()) != null) {
                    mRecyclerView.setAdapter(this.adapter);
                }
                XrBottomDialogFragment xrBottomDialogFragment2 = this;
                RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = xrBottomDialogFragment2.adapter;
                if (adapter2 != null && adapter2.getItemCount() > 0 && (mRecyclerView2 = xrBottomDialogFragment2.getMRecyclerView()) != null) {
                    mRecyclerView2.smoothScrollToPosition(adapter2.getItemCount() - 1);
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        PasteCareMentionEditText pasteCareMentionEditText;
        FadeImageView fadeImageView;
        MeasureLinearLayout measureLinearLayout;
        ViewGroup viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        LinearLayout linearLayout;
        FadeImageView fadeImageView2;
        FrameLayout frameLayout;
        RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewGroup viewGroup3 = (ViewGroup) C2234501CQz.LIZIZ(getContext(), getLayoutId(), viewGroup, false, -1);
        this.mRootView = viewGroup3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.lal);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.mContentLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup4 = this.mRootView;
        if (viewGroup4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.oc__res_0x7f0a6045);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.mInputLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup5 = this.mRootView;
        if (viewGroup5 != null) {
            pasteCareMentionEditText = (PasteCareMentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.d_r);
        } else {
            pasteCareMentionEditText = null;
        }
        this.mEditText = pasteCareMentionEditText;
        ViewGroup viewGroup6 = this.mRootView;
        if (viewGroup6 != null) {
            fadeImageView = (FadeImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.mxm);
        } else {
            fadeImageView = null;
        }
        this.mEmojiView = fadeImageView;
        ViewGroup viewGroup7 = this.mRootView;
        if (viewGroup7 != null) {
            measureLinearLayout = (MeasureLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.ssn);
        } else {
            measureLinearLayout = null;
        }
        this.mOutWrapper = measureLinearLayout;
        ViewGroup viewGroup8 = this.mRootView;
        if (viewGroup8 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.comment_container);
        } else {
            viewGroup2 = null;
        }
        this.mVgCommentContainer = viewGroup2;
        ViewGroup viewGroup9 = this.mRootView;
        if (viewGroup9 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.ssl);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.mVwForwardShadow = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup10 = this.mRootView;
        if (viewGroup10 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.o2i);
        } else {
            linearLayout = null;
        }
        this.mPanelContainer = linearLayout;
        ViewGroup viewGroup11 = this.mRootView;
        if (viewGroup11 != null) {
            fadeImageView2 = (FadeImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.ebu);
        } else {
            fadeImageView2 = null;
        }
        this.mPublishView = fadeImageView2;
        ViewGroup viewGroup12 = this.mRootView;
        if (viewGroup12 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.s17);
        } else {
            frameLayout = null;
        }
        this.mContainer = frameLayout;
        ViewGroup viewGroup13 = this.mRootView;
        if (viewGroup13 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup13, R.id.rmo);
        } else {
            recyclerView = null;
        }
        this.mRecyclerView = recyclerView;
        ViewGroup viewGroup14 = this.mRootView;
        if (viewGroup14 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup14, R.id.ssm);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.mOutView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup viewGroup15 = this.mRootView;
        if (viewGroup15 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup15, R.id.bkw);
        }
        this.mBackToFeedShare = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        initListenerAndWatcher();
        FadeImageView fadeImageView3 = this.mPublishView;
        if (fadeImageView3 != null) {
            fadeImageView3.setVisibility(0);
        }
        tryAdaptLightDarkMode();
        return this.mRootView;
    }
}
