package com.ss.android.ugc.aweme.im.business.awemereplypage;

import X.AbstractC1733740v6n;
import X.C0M2L;
import X.C0MXZ;
import X.C0XNL;
import X.C1074880dy7;
import X.C1435805cv;
import X.C1707880uR5;
import X.C1717130ug0;
import X.C1723450uqC;
import X.C1727890uxM;
import X.C1728470uyI;
import X.C1729700v0H;
import X.C1731980v3x;
import X.C1732140v4D;
import X.C1732150v4E;
import X.C1732170v4G;
import X.C1733490v6O;
import X.C1733580v6X;
import X.C1733650v6e;
import X.C1733660v6f;
import X.C1733670v6g;
import X.C1733860v6z;
import X.C1734760v8R;
import X.C1737160vCJ;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1838840xqJ;
import X.C1E64;
import X.C20433414qf;
import X.C2234501CQz;
import X.C2279821E5h;
import X.C2279871E5m;
import X.C2348771Gq8;
import X.C551910Ldy;
import X.InterfaceC1074890dy8;
import X.InterfaceC1216840hf5;
import X.InterfaceC1717710ugw;
import X.InterfaceC1718330uhw;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import X.InterfaceC1728630uyY;
import X.InterfaceC1732160v4F;
import X.InterfaceC1733600v6Z;
import X.InterfaceC1733620v6b;
import X.InterfaceC1733630v6c;
import X.InterfaceC1733640v6d;
import X.InterfaceC1734870v8c;
import X.InterfaceC2348781Gq9;
import X.ViewTreeObserverOnGlobalLayoutListenerC1216860hf7;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS71S0100000_34;
import Y.AUListenerS218S0100000_34;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.LruCache;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParamsBuild;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.IMHalfAppReplyVideoNotPopKeyboard;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsgWithNlExp;
import com.ss.android.ugc.aweme.im.business.awemereplypage.ReplyKeyboardDialogFragment;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.view.PasteCareMentionEditText;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch.EmojisResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch.GifSearchResultViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.ImRipsInflaterProvider2;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class ReplyKeyboardDialogFragment extends DialogFragment implements TextWatcher, DialogInterface.OnShowListener, InterfaceC1074890dy8, InterfaceC1728630uyY, InterfaceC1721500un3, C1E64, IMentionCompatible, IInputFuncCompatible, IDetailReplyPanel, Observer<Pair<? extends C1734760v8R, ? extends Boolean>>, SceneInterface {
    public static final C1733490v6O Companion = new C1733490v6O();
    public Aweme aweme;
    public boolean backFromCamera;
    public ImageView cameraView;
    public float defaultHeight;
    public boolean enableRecentEmoji;
    public boolean hasMob;
    public ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 keyboardStatePopupWindow;
    public float lastPosition;
    public InterfaceC1718330uhw lightMsgDelegate;
    public boolean mActionAtUser;
    public FrameLayout mContainer;
    public View mContentLayout;
    public ValueAnimator mCurrentAnimator;
    public DmtEditText mEditText;
    public InterfaceC1733620v6b mEmojiActionListener;
    public IEmojiChoosePanel mEmojiChoosePanel;
    public FadeImageView mEmojiView;
    public CharSequence mHint;
    public Emoji mInputEmoji;
    public View mInputLayout;
    public InputPanelParams mInputPanelParams;
    public boolean mIsGroupChat;
    public boolean mIsResume;
    public Function1<? super Boolean, Unit> mKeyboardChangeListener;
    public InterfaceC1733630v6c mListener;
    public C1733650v6e mLiteMsgNewStyleViewStub;
    public View.OnClickListener mOnClickListener;
    public InterfaceC1733640v6d mOnStatusListener;
    public MeasureLinearLayout mOutWrapper;
    public LinearLayout mPanelContainer;
    public C1733580v6X mPanelContainerWatchedView;
    public PasteCareMentionEditText mPasteEditText;
    public FadeImageView mPublishView;
    public InterfaceC1732160v4F mReplyInputInject;
    public ReplyInputManager mReplyInputManager;
    public ViewGroup mRootView;
    public SearchableEditText mSearchEditText;
    public SessionInfo mSessionInfo;
    public TextWatcher mTextWatcher;
    public ViewGroup mVgCommentContainer;
    public int mViewType;
    public View mVwForwardShadow;
    public int maxLength;
    public boolean notCallbackOnlyOnce;
    public String pageEnterFrom;
    public boolean showEmojiPanel;
    public C1733670v6g staticEmojiInputView;
    public final Lazy ripsContext$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(294));
    public final Lazy emojiInputView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 148));
    public int currentPanelType = -1;
    public final Lazy commonMobParam$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public boolean isFirstShow = true;
    public final float TRANSPARENT_15 = 0.15f;

    private final boolean canShowTopEmoji() {
        return false;
    }

    @JvmStatic
    public static final ReplyKeyboardDialogFragment fromSavedInstanceState(CharSequence charSequence, int i, boolean z, boolean z2, UrlModel urlModel, boolean z3, CharSequence charSequence2, String str, Boolean bool) {
        Companion.getClass();
        return C1733490v6O.LIZ(charSequence, i, z, z2, urlModel, z3, charSequence2, str, bool);
    }

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d168e;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public void addInputText(String str) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // X.C1E64
    public boolean enableContextProvider() {
        return true;
    }

    public final int getEmojiIconResource() {
        return R.drawable.im_ic_message_emoji_gray;
    }

    public final int getKeyboardIconResource() {
        return R.drawable.im_ic_message_keyboard_gray;
    }

    public final InterfaceC1733630v6c getMListener() {
        return null;
    }

    public final InterfaceC1733640v6d getMOnStatusListener() {
        return null;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/awemereplypage/ReplyKeyboardDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ReplyKeyboardDialogFragment";
    }

    @Override // X.InterfaceC1074890dy8
    public boolean interceptEmojiClick(String emojiText, int i) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public boolean isSendClear() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void mentionIfNeed(IMMember iMMember) {
    }

    @Override // X.InterfaceC1074890dy8
    public void onBigEmojiShow(Emoji emoji, int i, int i2) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
    }

    @Override // X.InterfaceC1074890dy8
    public void onEmojiSearchClick() {
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void setMListener(InterfaceC1733630v6c interfaceC1733630v6c) {
    }

    public final void setMOnStatusListener(InterfaceC1733640v6d interfaceC1733640v6d) {
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public EditText getEditTextView() {
        return this.mEditText;
    }

    public final boolean getHasMob() {
        return this.hasMob;
    }

    public final FrameLayout getMContainer() {
        return this.mContainer;
    }

    public final View getMContentLayout() {
        return this.mContentLayout;
    }

    public final DmtEditText getMEditText() {
        return this.mEditText;
    }

    public final FadeImageView getMEmojiView() {
        return this.mEmojiView;
    }

    public final View getMInputLayout() {
        return this.mInputLayout;
    }

    public final boolean getMIsGroupChat() {
        return this.mIsGroupChat;
    }

    public final Function1<Boolean, Unit> getMKeyboardChangeListener() {
        return this.mKeyboardChangeListener;
    }

    public final MeasureLinearLayout getMOutWrapper() {
        return this.mOutWrapper;
    }

    public final LinearLayout getMPanelContainer() {
        return this.mPanelContainer;
    }

    public final PasteCareMentionEditText getMPasteEditText() {
        return this.mPasteEditText;
    }

    public final SearchableEditText getMSearchEditText() {
        return this.mSearchEditText;
    }

    public final ViewGroup getMVgCommentContainer() {
        return this.mVgCommentContainer;
    }

    public final View getMVwForwardShadow() {
        return this.mVwForwardShadow;
    }

    @Override // X.InterfaceC1721500un3
    public RipsScene getScene() {
        return RipsScene.ChatRoom;
    }

    public final float getTRANSPARENT_15() {
        return this.TRANSPARENT_15;
    }

    @Override // X.C1E64
    public Context provideApplicationContext() {
        return C1740710vI2.LIZJ();
    }

    private final Map<String, String> getCommonMobParam() {
        return (Map) this.commonMobParam$delegate.getValue();
    }

    private final C1074880dy7 getEmojiInputView() {
        return (C1074880dy7) this.emojiInputView$delegate.getValue();
    }

    private final void initStaticEmojiInput() {
        ViewGroup viewGroup = this.mRootView;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0v6Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroup2;
                    Editable text;
                    ViewGroup viewGroup3 = this.a.mRootView;
                    if (viewGroup3 != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.u92)) != null) {
                        this.a.staticEmojiInputView = new C1733690v6i(viewGroup2);
                        final ReplyKeyboardDialogFragment replyKeyboardDialogFragment = this.a;
                        C1733670v6g c1733670v6g = replyKeyboardDialogFragment.staticEmojiInputView;
                        if (c1733670v6g != null) {
                            c1733670v6g.LJ = new InterfaceC1733720v6l() { // from class: X.0v48
                                @Override // X.InterfaceC1733720v6l
                                public final void onSendNorlmalMsg(String messageText, Map<String, String> map) {
                                    Intrinsics.checkNotNullParameter(messageText, "messageText");
                                }

                                @Override // X.InterfaceC1733720v6l
                                public final boolean shouldBlockSendMessage() {
                                    return false;
                                }

                                @Override // X.InterfaceC1733720v6l
                                public final void onSendStaticEmoji(String messageText) {
                                    String conversationId;
                                    long jLongValue;
                                    String conversationId2;
                                    Intrinsics.checkNotNullParameter(messageText, "messageText");
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    SessionInfo sessionInfo = replyKeyboardDialogFragment.mSessionInfo;
                                    String str = "";
                                    if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                                        conversationId = "";
                                    }
                                    C1732110v4A.LIZJ(conversationId);
                                    int iLIZIZ = C1732110v4A.LIZIZ(conversationId);
                                    SparseArray sparseArrayLIZ = C1732110v4A.LIZ(conversationId);
                                    int i = iLIZIZ - 5;
                                    Long l = (Long) sparseArrayLIZ.get(i);
                                    if (l != null) {
                                        jLongValue = l.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    if (sparseArrayLIZ.size() == 5 && jCurrentTimeMillis - jLongValue < 60000) {
                                        UIUtils.displayToast(replyKeyboardDialogFragment.getContext(), R.string.__res_0x7f114892);
                                        return;
                                    }
                                    if (C0M2L.LIZ()) {
                                        ReplyKeyboardDialogFragment replyKeyboardDialogFragment2 = replyKeyboardDialogFragment;
                                        InterfaceC1732160v4F interfaceC1732160v4F = replyKeyboardDialogFragment2.mReplyInputInject;
                                        if (interfaceC1732160v4F != null) {
                                            interfaceC1732160v4F.LJ(messageText, true);
                                        } else {
                                            ReplyInputManager replyInputManager = replyKeyboardDialogFragment2.mReplyInputManager;
                                            if (replyInputManager != null) {
                                                replyInputManager.LJIJJLI(messageText, false, false, true, null);
                                            }
                                        }
                                    } else {
                                        ReplyInputManager replyInputManager2 = replyKeyboardDialogFragment.mReplyInputManager;
                                        if (replyInputManager2 != null) {
                                            replyInputManager2.LJIJJLI(messageText, false, false, true, null);
                                        }
                                        ReplyInputManager replyInputManager3 = replyKeyboardDialogFragment.mReplyInputManager;
                                        if (replyInputManager3 != null) {
                                            replyInputManager3.LJIILLIIL();
                                        }
                                    }
                                    replyKeyboardDialogFragment.hideImeAndDismiss();
                                    sparseArrayLIZ.remove(i);
                                    sparseArrayLIZ.put(iLIZIZ, Long.valueOf(jCurrentTimeMillis));
                                    SessionInfo sessionInfo2 = replyKeyboardDialogFragment.mSessionInfo;
                                    if (sessionInfo2 != null && (conversationId2 = sessionInfo2.getConversationId()) != null) {
                                        str = conversationId2;
                                    }
                                    C1732110v4A.LIZIZ.put(str, Integer.valueOf(iLIZIZ + 1));
                                }
                            };
                        }
                        ReplyKeyboardDialogFragment replyKeyboardDialogFragment2 = this.a;
                        DmtEditText mEditText = replyKeyboardDialogFragment2.getMEditText();
                        if (mEditText != null) {
                            text = mEditText.getText();
                        } else {
                            text = null;
                        }
                        replyKeyboardDialogFragment2.showStaticEmoji(String.valueOf(text));
                    }
                }
            }, 200L);
        }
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public Editable getEditText() {
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null) {
            return dmtEditText.getText();
        }
        return null;
    }

    @Override // X.InterfaceC1721500un3
    public InterfaceC1728110uxi getRipsContext() {
        return (InterfaceC1728110uxi) this.ripsContext$delegate.getValue();
    }

    public final void hideImeAndDismiss() {
        KeyboardUtils.dismissKeyboard(this.mEditText);
        dismiss();
    }

    @Override // X.InterfaceC1074890dy8
    public void onSendMsg() {
        FadeImageView fadeImageView = this.mPublishView;
        if (fadeImageView != null) {
            View.OnClickListener onClickListener = this.mOnClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(fadeImageView);
            }
            resetEditText();
        }
    }

    @Override // X.C1E64
    public FragmentActivity provideActivity() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // X.C1E64
    public Application provideApplication() {
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    @Override // X.C1E64
    public Context provideContext() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // X.InterfaceC1728630uyY
    public void resetEditText() {
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null) {
            dmtEditText.setText("");
        }
    }

    public void bindRipsUI() {
        bindInternal(C1838840xqJ.LIZIZ.LJ().LIZJ(getRipsContext()), R.id.j9x, RipsUI.class, PriorityLogic.class, State.class);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public int getEditTextLength() {
        Editable text;
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null && (text = dmtEditText.getText()) != null) {
            return text.length();
        }
        return 0;
    }

    public final void updatePublishViewEnable() {
        Editable text;
        boolean z;
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null) {
            text = dmtEditText.getText();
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

    public final void initListenerAndWatcher() {
        this.mOnClickListener = new ACListenerS71S0100000_34(this, 8);
        SimpleTextWatcher simpleTextWatcher = new SimpleTextWatcher() { // from class: X.0v6T
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                boolean z;
                Intrinsics.checkNotNullParameter(s, "s");
                this.a.getClass();
                this.a.updatePublishViewEnable();
                this.a.showStaticEmoji(s.toString());
                IEmojiChoosePanel iEmojiChoosePanel = this.a.mEmojiChoosePanel;
                if (iEmojiChoosePanel != null) {
                    if (s.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iEmojiChoosePanel.onInputTextChanged(z);
                }
            }
        };
        this.mTextWatcher = simpleTextWatcher;
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(simpleTextWatcher);
        }
        FadeImageView fadeImageView = this.mPublishView;
        if (fadeImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageView, this.mOnClickListener);
        }
        DmtEditText dmtEditText2 = this.mEditText;
        if (dmtEditText2 != null) {
            dmtEditText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0ujD
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (i != 4) {
                        return false;
                    }
                    CharSequence text = textView.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (text.length() > 0) {
                        this.a.doReplyMsg(textView.getText().toString());
                    }
                    return true;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        DmtEditText dmtEditText;
        super.onResume();
        IMLog iMLog = IMLog.LIZ;
        DmtEditText dmtEditText2 = this.mEditText;
        if (dmtEditText2 != null) {
            dmtEditText2.requestFocus();
        }
        IEmojiChoosePanel iEmojiChoosePanel = this.mEmojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onResume();
        }
        this.mIsResume = true;
        openKeyboard(!this.showEmojiPanel, CameraPositionSearchWaitTime.DEFAULT, false);
        if (this.backFromCamera && (dmtEditText = this.mEditText) != null) {
            TimonTransmit.android_view_View_postDelayed(dmtEditText, new Runnable() { // from class: X.0v6Y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMLog iMLog2 = IMLog.LIZ;
                    this.a.backFromCamera = false;
                }
            }, 500L);
        }
    }

    public void ripsSetup() {
        getRipsContext().clean();
        InterfaceC1728110uxi ripsContext = getRipsContext();
        InterfaceC1728110uxi ripsContext2 = getRipsContext();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ripsContext.LIZJ(new ImRipsInflaterProvider2(contextRequireContext, ripsContext2));
        C2279821E5h c2279821E5hLJI = getRipsContext().LJI();
        if (c2279821E5hLJI != null) {
            c2279821E5hLJI.LJFF(this);
        }
    }

    public final void showKeyboardOnlyFirst() {
        final String string;
        if (this.isFirstShow) {
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("hint")) == null) {
                string = "";
            }
            View view = this.mInputLayout;
            if (view != null) {
                C1707880uR5.LJFF(view);
            }
            DmtEditText dmtEditText = this.mEditText;
            if (dmtEditText != null) {
                TimonTransmit.android_view_View_post(dmtEditText, new Runnable() { // from class: X.05ZD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int width;
                        String strRelease;
                        String str = string;
                        DmtEditText mEditText = this.getMEditText();
                        if (str != null && !Intrinsics.areEqual("", str) && mEditText != null) {
                            width = (int) (mEditText.getWidth() / (mEditText.getPaint().measureText(str) / str.length()));
                        } else {
                            width = 0;
                        }
                        int i = width - 3;
                        if (i <= string.length() && width >= 3) {
                            StringBuilder sb = StringBuilderCache.get();
                            String strSubstring = string.substring(0, i);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            sb.append("...");
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            strRelease = string;
                        }
                        DmtEditText mEditText2 = this.getMEditText();
                        if (mEditText2 != null) {
                            mEditText2.setHint(strRelease);
                        }
                    }
                });
            }
            this.isFirstShow = false;
        }
    }

    private final void addEmojiPanel() {
        String conversationId;
        if (this.mPanelContainer == null || this.mEditText == null) {
            return;
        }
        EmojiChooseParamsBuild emojiChooseParamsBuild = new EmojiChooseParamsBuild(0);
        emojiChooseParamsBuild.buildSmallEmojis();
        emojiChooseParamsBuild.setLightDarkMode(true);
        emojiChooseParamsBuild.setLandscape(false);
        emojiChooseParamsBuild.LIZ.enableSmallEmojiSendBtn = true;
        EmojiExtParams emojiExtParams = new EmojiExtParams();
        SessionInfo sessionInfo = this.mSessionInfo;
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        emojiExtParams.setConvId(conversationId);
        EmojiChooseParams emojiChooseParams = emojiChooseParamsBuild.LIZ;
        emojiChooseParams.extParams = emojiExtParams;
        emojiChooseParams.isEnableEmojiTabLayout = false;
        if (this.enableRecentEmoji) {
            emojiChooseParams.showLastEmoji = true;
        }
        EmojiChooseParams emojiChooseParamsBuild2 = emojiChooseParamsBuild.build();
        emojiChooseParamsBuild2.enableVipEmojis = true;
        if (this.mPanelContainer != null && getEmojiInputView() != null) {
            IEmojiService iEmojiService = EmojiServiceProxy.get();
            C1074880dy7 emojiInputView = getEmojiInputView();
            Intrinsics.checkNotNull(emojiInputView);
            LinearLayout linearLayout = this.mPanelContainer;
            Intrinsics.checkNotNull(linearLayout);
            this.mEmojiChoosePanel = iEmojiService.getEmojiChoosePanel(1, emojiInputView, linearLayout, emojiChooseParamsBuild2);
        }
        LinearLayout linearLayout2 = this.mPanelContainer;
        if (linearLayout2 != null) {
            IEmojiChoosePanel iEmojiChoosePanel = this.mEmojiChoosePanel;
            Intrinsics.checkNotNull(iEmojiChoosePanel);
            linearLayout2.addView(iEmojiChoosePanel.getView());
        }
    }

    private final void updateCommentEditLayoutStyle() {
        ViewGroup viewGroup = this.mVgCommentContainer;
        if (viewGroup instanceof LinearLayout) {
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.widget.LinearLayout");
            ((LinearLayout) viewGroup).setGravity(48);
        }
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null) {
            dmtEditText.setMinHeight(UnitUtils.dp2px(36.0d));
            dmtEditText.setMaxLines(4);
            if (isGone(this.cameraView)) {
                dmtEditText.setPadding(UnitUtils.dp2px(8.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(4.0d));
            } else {
                dmtEditText.setPadding(UnitUtils.dp2px(0.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(4.0d));
            }
            dmtEditText.getLayoutParams().height = -2;
            dmtEditText.requestLayout();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        DmtEditText dmtEditText;
        super.onDestroy();
        ReplyInputManager replyInputManager = this.mReplyInputManager;
        if (replyInputManager != null && (dmtEditText = this.mEditText) != null && ((CopyOnWriteArrayList) replyInputManager.k).contains(dmtEditText)) {
            ((CopyOnWriteArrayList) replyInputManager.k).remove(dmtEditText);
        }
        IEmojiChoosePanel iEmojiChoosePanel = this.mEmojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onDestroy();
        }
        C1733670v6g c1733670v6g = this.staticEmojiInputView;
        if (c1733670v6g != null) {
            ObjectAnimator objectAnimator = c1733670v6g.LIZIZ;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimator2 = c1733670v6g.LIZJ;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
        }
        FragmentActivity activity = getActivity();
        if ((activity instanceof FragmentActivity) && activity != null) {
            Lazy<LruCache<String, List<Pair<C551910Ldy, EmojisResponse>>>> lazy = GifSearchResultViewModel.n;
            ((LiveData) ((GifSearchResultViewModel) C1727890uxM.LIZ(activity).get(GifSearchResultViewModel.class)).f.getValue()).removeObserver(this);
        }
    }

    private final void initData() {
        C1732140v4D c1732140v4DLIZ;
        SessionInfo sessionInfo;
        C1731980v3x c1731980v3xLJIILIIL;
        C1731980v3x c1731980v3xLJIILIIL2;
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.defaultHeight = getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0706de);
        this.maxLength = arguments.getInt("maxLength");
        this.mHint = arguments.getCharSequence("hint");
        this.pageEnterFrom = arguments.getString("enterFrom");
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(this);
        }
        this.mViewType = arguments.getInt("viewType");
        FragmentActivity fragmentActivityLIZ = C1732170v4G.LIZ();
        SessionInfo sessionInfoLIZ = null;
        if (fragmentActivityLIZ != null) {
            c1732140v4DLIZ = C1732150v4E.LIZ(fragmentActivityLIZ);
        } else {
            c1732140v4DLIZ = null;
        }
        this.lightMsgDelegate = null;
        if (c1732140v4DLIZ != null) {
            sessionInfo = c1732140v4DLIZ.a;
        } else {
            sessionInfo = null;
        }
        this.mSessionInfo = sessionInfo;
        ReplyInputManager replyInputManager = this.mReplyInputManager;
        if (replyInputManager != null && (c1731980v3xLJIILIIL = replyInputManager.LJIILIIL()) != null && c1731980v3xLJIILIIL.LIZ() != null) {
            ReplyInputManager replyInputManager2 = this.mReplyInputManager;
            if (replyInputManager2 != null && (c1731980v3xLJIILIIL2 = replyInputManager2.LJIILIIL()) != null) {
                sessionInfoLIZ = c1731980v3xLJIILIIL2.LIZ();
            }
            this.mSessionInfo = sessionInfoLIZ;
        }
        SessionInfo sessionInfo2 = this.mSessionInfo;
        if (sessionInfo2 != null) {
            this.mInputPanelParams = new InputPanelParams(sessionInfo2);
        }
        updatePublishViewEnable();
        addEmojiPanel();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        Editable text;
        FragmentActivity fragmentActivity;
        Editable text2;
        Editable text3;
        EmojiServiceProxy.get().getSmallService().LIZLLL();
        if (C0M2L.LIZ()) {
            InterfaceC1732160v4F interfaceC1732160v4F = this.mReplyInputInject;
            if (interfaceC1732160v4F != null) {
                DmtEditText dmtEditText = this.mEditText;
                if (dmtEditText != null) {
                    text3 = dmtEditText.getText();
                } else {
                    text3 = null;
                }
                interfaceC1732160v4F.LIZ(removeMentionUiSpan(text3));
            } else {
                ReplyInputManager replyInputManager = this.mReplyInputManager;
                if (replyInputManager != null) {
                    DmtEditText dmtEditText2 = this.mEditText;
                    if (dmtEditText2 != null) {
                        text2 = dmtEditText2.getText();
                    } else {
                        text2 = null;
                    }
                    Editable editableRemoveMentionUiSpan = removeMentionUiSpan(text2);
                    DmtEditText dmtEditText3 = replyInputManager.b;
                    if (dmtEditText3 != null) {
                        dmtEditText3.setText(editableRemoveMentionUiSpan);
                    }
                }
            }
        } else {
            ReplyInputManager replyInputManager2 = this.mReplyInputManager;
            if (replyInputManager2 != null) {
                DmtEditText dmtEditText4 = this.mEditText;
                if (dmtEditText4 != null) {
                    text = dmtEditText4.getText();
                } else {
                    text = null;
                }
                Editable editableRemoveMentionUiSpan2 = removeMentionUiSpan(text);
                DmtEditText dmtEditText5 = replyInputManager2.b;
                if (dmtEditText5 != null) {
                    dmtEditText5.setText(editableRemoveMentionUiSpan2);
                }
            }
        }
        ValueAnimator valueAnimator = this.mCurrentAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = this.keyboardStatePopupWindow;
        if (viewTreeObserverOnGlobalLayoutListenerC1216860hf7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewTreeObserverOnGlobalLayoutListenerC1216860hf7);
        }
        KeyboardUtils.dismissKeyboard(this.mEditText);
        try {
            super.dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.awemereplypage.rep21", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            super.dismissAllowingStateLoss();
        }
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            ((LiveData) C1733860v6z.LIZ(fragmentActivity).a.getValue()).postValue(Boolean.FALSE);
        }
        this.mInputEmoji = null;
    }

    public final void handleEmojiPanelChange() {
        SessionInfo sessionInfo;
        String conversationId;
        String str;
        String conversationId2;
        if (!ABIMEmojiMobOpt.LIZ() || this.hasMob || this.mSessionInfo == null) {
            return;
        }
        this.hasMob = true;
        IEmojiChoosePanel iEmojiChoosePanel = this.mEmojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            EmojiExtParams emojiExtParams = new EmojiExtParams();
            String str2 = this.pageEnterFrom;
            if (str2 == null) {
                str2 = "im_item_play_page";
            }
            emojiExtParams.setEnterFrom(str2);
            String enterMethod = emojiExtParams.getEnterMethod();
            String str3 = "";
            if (enterMethod == null) {
                enterMethod = "";
            }
            emojiExtParams.setEnterMethod(enterMethod);
            SessionInfo sessionInfo2 = this.mSessionInfo;
            if (sessionInfo2 != null && (conversationId2 = sessionInfo2.getConversationId()) != null) {
                str3 = conversationId2;
            }
            emojiExtParams.setConvId(str3);
            SessionInfo sessionInfo3 = this.mSessionInfo;
            boolean z = false;
            if ((sessionInfo3 != null && sessionInfo3.isGroupChat()) || ((sessionInfo = this.mSessionInfo) != null && sessionInfo.isThreadChat())) {
                z = true;
            }
            emojiExtParams.setGroupChat(Boolean.valueOf(z));
            SessionInfo sessionInfo4 = this.mSessionInfo;
            String conversationId3 = null;
            if (sessionInfo4 != null) {
                conversationId = sessionInfo4.getConversationId();
            } else {
                conversationId = null;
            }
            emojiExtParams.setToUserId(Long.valueOf(C1754620veT.LJ(conversationId)));
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo sessionInfo5 = this.mSessionInfo;
            if (sessionInfo5 != null) {
                conversationId3 = sessionInfo5.getConversationId();
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId3);
            if (Intrinsics.areEqual(emojiExtParams.isGroupChat(), Boolean.TRUE) && conversationLJII != null) {
                if (ConversationExtKt.LJZI(conversationLJII)) {
                    str = "creator_fans";
                } else if (ConversationExtKt.LLIIJI(conversationLJII)) {
                    str = "fans";
                } else {
                    str = LiveAudienceAvatarConfig.DEFAULT;
                }
                emojiExtParams.setGroupType(str);
            }
            iEmojiChoosePanel.panelChangeStart(true, emojiExtParams);
        }
    }

    private final void initView() {
        CharSequence charSequence;
        ImageView imageView;
        Pair<String, String> pairLJIIJJI;
        SearchableEditText searchableEditText;
        Pair<String, String> pairLJIIJJI2;
        SearchableEditText searchableEditText2;
        SearchableEditText searchableEditText3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int emojiIconResource;
        Bundle arguments = getArguments();
        C1733580v6X c1733580v6X = null;
        if (arguments != null) {
            charSequence = arguments.getCharSequence("text");
        } else {
            charSequence = null;
        }
        ViewGroup viewGroup = this.mRootView;
        if (viewGroup != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.c00);
        } else {
            imageView = null;
        }
        this.cameraView = imageView;
        updateCommentEditLayoutStyle();
        FadeImageView fadeImageView = this.mEmojiView;
        if (fadeImageView != null) {
            fadeImageView.setContentDescription(getString(R.string.__res_0x7f113a9b));
        }
        FadeImageView fadeImageView2 = this.mEmojiView;
        if (fadeImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.awemereplypage.ReplyKeyboardDialogFragment.initView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.getClass();
                    if (((Boolean) IMHalfAppReplyVideoNotPopKeyboard.LIZ.getValue()).booleanValue()) {
                        ReplyKeyboardDialogFragment replyKeyboardDialogFragment = ReplyKeyboardDialogFragment.this;
                        if (!replyKeyboardDialogFragment.showEmojiPanel) {
                            FadeImageView mEmojiView = replyKeyboardDialogFragment.getMEmojiView();
                            if (mEmojiView != null) {
                                mEmojiView.setImageResource(ReplyKeyboardDialogFragment.this.getKeyboardIconResource());
                            }
                            ReplyKeyboardDialogFragment replyKeyboardDialogFragment2 = ReplyKeyboardDialogFragment.this;
                            replyKeyboardDialogFragment2.handlePanelMoveAnimator(2, replyKeyboardDialogFragment2.lastPosition, replyKeyboardDialogFragment2.defaultHeight);
                            ReplyKeyboardDialogFragment replyKeyboardDialogFragment3 = ReplyKeyboardDialogFragment.this;
                            replyKeyboardDialogFragment3.openKeyboard(replyKeyboardDialogFragment3.showEmojiPanel, 0, true);
                        } else {
                            FadeImageView mEmojiView2 = replyKeyboardDialogFragment.getMEmojiView();
                            if (mEmojiView2 != null) {
                                mEmojiView2.setImageResource(ReplyKeyboardDialogFragment.this.getEmojiIconResource());
                            }
                            ReplyKeyboardDialogFragment replyKeyboardDialogFragment4 = ReplyKeyboardDialogFragment.this;
                            replyKeyboardDialogFragment4.openKeyboard(replyKeyboardDialogFragment4.showEmojiPanel, 0, true);
                            ReplyKeyboardDialogFragment replyKeyboardDialogFragment5 = ReplyKeyboardDialogFragment.this;
                            ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = replyKeyboardDialogFragment5.keyboardStatePopupWindow;
                            if (viewTreeObserverOnGlobalLayoutListenerC1216860hf7 != null) {
                                viewTreeObserverOnGlobalLayoutListenerC1216860hf7.h = new ALambdaS865S0100000_34(replyKeyboardDialogFragment5, 149);
                            }
                        }
                    } else {
                        ReplyKeyboardDialogFragment replyKeyboardDialogFragment6 = ReplyKeyboardDialogFragment.this;
                        replyKeyboardDialogFragment6.openKeyboard(replyKeyboardDialogFragment6.showEmojiPanel, 0, false);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.awemereplypage.ReplyKeyboardDialogFragment$initView$1", "com_ss_android_ugc_aweme_im_business_awemereplypage_ReplyKeyboardDialogFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        FadeImageView fadeImageView3 = this.mEmojiView;
        if (fadeImageView3 != null) {
            if (this.showEmojiPanel) {
                emojiIconResource = getKeyboardIconResource();
            } else {
                emojiIconResource = getEmojiIconResource();
            }
            fadeImageView3.setImageResource(emojiIconResource);
        }
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtEditText, new ACListenerS40S0100000_2(this, 2355));
        }
        int length = 0;
        if (charSequence != null && charSequence.length() != 0) {
            DmtEditText dmtEditText2 = this.mEditText;
            if (dmtEditText2 != null) {
                dmtEditText2.setText(charSequence);
            }
        } else if (C0M2L.LIZ()) {
            InterfaceC1732160v4F interfaceC1732160v4F = this.mReplyInputInject;
            if (interfaceC1732160v4F != null) {
                Pair<String, String> mentionInfo = interfaceC1732160v4F.getMentionInfo();
                if (mentionInfo != null && (searchableEditText3 = this.mSearchEditText) != null) {
                    String first = mentionInfo.getFirst();
                    Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
                    String second = mentionInfo.getSecond();
                    Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
                    RichEditText.LJFF(searchableEditText3, first, second);
                }
            } else {
                ReplyInputManager replyInputManager = this.mReplyInputManager;
                if (replyInputManager != null && (pairLJIIJJI2 = replyInputManager.LJIIJJI()) != null && (searchableEditText2 = this.mSearchEditText) != null) {
                    String first2 = pairLJIIJJI2.getFirst();
                    Intrinsics.checkNotNullExpressionValue(first2, "<get-first>(...)");
                    String second2 = pairLJIIJJI2.getSecond();
                    Intrinsics.checkNotNullExpressionValue(second2, "<get-second>(...)");
                    RichEditText.LJFF(searchableEditText2, first2, second2);
                }
            }
        } else {
            ReplyInputManager replyInputManager2 = this.mReplyInputManager;
            if (replyInputManager2 != null && (pairLJIIJJI = replyInputManager2.LJIIJJI()) != null && (searchableEditText = this.mSearchEditText) != null) {
                String first3 = pairLJIIJJI.getFirst();
                Intrinsics.checkNotNullExpressionValue(first3, "<get-first>(...)");
                String second3 = pairLJIIJJI.getSecond();
                Intrinsics.checkNotNullExpressionValue(second3, "<get-second>(...)");
                RichEditText.LJFF(searchableEditText, first3, second3);
            }
        }
        DmtEditText dmtEditText3 = this.mEditText;
        if (dmtEditText3 != null) {
            Editable text = dmtEditText3.getText();
            if (text != null) {
                length = text.length();
            }
            dmtEditText3.setSelection(length);
        }
        MeasureLinearLayout measureLinearLayout = this.mOutWrapper;
        if (measureLinearLayout != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f113d12));
            sb.append(getString(R.string.__res_0x7f113a90));
            measureLinearLayout.setContentDescription(StringBuilderCache.release(sb));
        }
        MeasureLinearLayout measureLinearLayout2 = this.mOutWrapper;
        if (measureLinearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(measureLinearLayout2, new ACListenerS71S0100000_34(this, 9));
        }
        MeasureLinearLayout measureLinearLayout3 = this.mOutWrapper;
        if (measureLinearLayout3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(measureLinearLayout3, R.id.container)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04jD
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1220004jD.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1220004jD viewOnClickListenerC1220004jD, View view) {
                    String simpleName;
                    viewOnClickListenerC1220004jD.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC1220004jD.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.awemereplypage.ReplyKeyboardDialogFragment$initView$7", "com_ss_android_ugc_aweme_im_business_awemereplypage_ReplyKeyboardDialogFragment$initView$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        LinearLayout linearLayout = this.mPanelContainer;
        if (linearLayout != null) {
            c1733580v6X = new C1733580v6X(linearLayout);
        }
        this.mPanelContainerWatchedView = c1733580v6X;
        if (c1733580v6X != null) {
            c1733580v6X.LIZIZ = new InterfaceC1733600v6Z() { // from class: X.0v6W
                @Override // X.InterfaceC1733600v6Z
                public final void LIZ(int i) {
                    if (i == 0 && this.LIZ.checkEmojiChoosePanelInitial()) {
                        IEmojiChoosePanel iEmojiChoosePanel = this.LIZ.mEmojiChoosePanel;
                        if (iEmojiChoosePanel != null) {
                            iEmojiChoosePanel.LJII();
                        }
                        this.LIZ.handleEmojiPanelChange();
                    }
                }
            };
        }
        if (this.showEmojiPanel) {
            handlePanelMoveAnimator(2, this.lastPosition, this.defaultHeight);
        }
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setHasMob(boolean z) {
        this.hasMob = z;
    }

    public final void setMContainer(FrameLayout frameLayout) {
        this.mContainer = frameLayout;
    }

    public final void setMContentLayout(View view) {
        this.mContentLayout = view;
    }

    public final void setMEditText(DmtEditText dmtEditText) {
        this.mEditText = dmtEditText;
    }

    public final void setMEmojiView(FadeImageView fadeImageView) {
        this.mEmojiView = fadeImageView;
    }

    public final void setMInputLayout(View view) {
        this.mInputLayout = view;
    }

    public final void setMIsGroupChat(boolean z) {
        this.mIsGroupChat = z;
    }

    public final void setMKeyboardChangeListener(Function1<? super Boolean, Unit> function1) {
        this.mKeyboardChangeListener = function1;
    }

    public final void setMOutWrapper(MeasureLinearLayout measureLinearLayout) {
        this.mOutWrapper = measureLinearLayout;
    }

    public final void setMPanelContainer(LinearLayout linearLayout) {
        this.mPanelContainer = linearLayout;
    }

    public final void setMPasteEditText(PasteCareMentionEditText pasteCareMentionEditText) {
        this.mPasteEditText = pasteCareMentionEditText;
    }

    public final void setMSearchEditText(SearchableEditText searchableEditText) {
        this.mSearchEditText = searchableEditText;
    }

    public final void setMVgCommentContainer(ViewGroup viewGroup) {
        this.mVgCommentContainer = viewGroup;
    }

    public final void setMVwForwardShadow(View view) {
        this.mVwForwardShadow = view;
    }

    @Override // com.ss.android.ugc.aweme.im.business.awemereplypage.IDetailReplyPanel
    public void addKeyboardChangeListener(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mKeyboardChangeListener = listener;
    }

    public final void setReplyInject(InterfaceC1732160v4F inject) {
        Intrinsics.checkNotNullParameter(inject, "inject");
        this.mReplyInputInject = inject;
    }

    private final boolean isGone(View view) {
        if (view == null || view.getVisibility() == 8) {
            return true;
        }
        return false;
    }

    private final boolean isXEmoji(Emoji emoji) {
        if (emoji != null && emoji.getStickerType() == 11) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible
    public void addTextChangeListener(InterfaceC1717710ugw listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(listener);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(Pair<C1734760v8R, Boolean> pair) {
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null) {
            dmtEditText.setText("");
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120891);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void removeMentionText(IMMember iMMember) {
        SearchableEditText searchableEditText;
        if (iMMember != null && (searchableEditText = this.mSearchEditText) != null) {
            searchableEditText.LJIILIIL(iMMember.getUidS());
        }
    }

    private final Editable removeMentionUiSpan(Editable editable) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable);
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ForegroundColorSpan.class);
        if (foregroundColorSpanArr != null) {
            for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
                spannableStringBuilder.removeSpan(foregroundColorSpan);
            }
        }
        return spannableStringBuilder;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        try {
            EmojiViewHelper.LJII(this.mEditText, "ReplyKeyboardDialogFragment.afterTextChanged", "share_aweme_reply_input");
        } catch (ArrayStoreException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.awemereplypage.rep21", "aftecha1", "java/lang/ArrayStoreException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void removeMentionText(AtCollectionType atCollectionType) {
        SearchableEditText searchableEditText;
        if (atCollectionType != null && (searchableEditText = this.mSearchEditText) != null) {
            searchableEditText.LJIIL(atCollectionType);
        }
    }

    public final void setReplyInputManager(ReplyInputManager replyInputManager) {
        ArrayList<InterfaceC1728630uyY> arrayList;
        this.mReplyInputManager = replyInputManager;
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null && replyInputManager != null) {
            replyInputManager.LIZ(dmtEditText);
        }
        ReplyInputManager replyInputManager2 = this.mReplyInputManager;
        if (replyInputManager2 != null && (arrayList = replyInputManager2.j) != null) {
            arrayList.add(this);
        }
    }

    public final void showStaticEmoji(String str) {
        if (TextUtils.isEmpty(str)) {
            C1733670v6g c1733670v6g = this.staticEmojiInputView;
            if (c1733670v6g != null) {
                c1733670v6g.LIZJ();
                return;
            }
            return;
        }
        C1733670v6g c1733670v6g2 = this.staticEmojiInputView;
        if (c1733670v6g2 == null) {
            return;
        }
        c1733670v6g2.LIZ();
    }

    public final void doReplyMsg(String str) {
        if (str == null) {
            return;
        }
        if (C0M2L.LIZ()) {
            InterfaceC1732160v4F interfaceC1732160v4F = this.mReplyInputInject;
            if (interfaceC1732160v4F != null) {
                interfaceC1732160v4F.LJ(str, false);
            } else {
                ReplyInputManager replyInputManager = this.mReplyInputManager;
                if (replyInputManager != null) {
                    replyInputManager.LJIJJLI(str, false, false, false, null);
                }
            }
        } else {
            ReplyInputManager replyInputManager2 = this.mReplyInputManager;
            if (replyInputManager2 != null) {
                replyInputManager2.LJIJJLI(str, false, false, false, null);
            }
        }
        hideImeAndDismiss();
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
        if (bundle != null) {
            try {
                super.dismiss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.awemereplypage.rep21", "oaccr", "java/lang/IllegalStateException", ProfileManager.VERSION);
                super.dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.getBoolean("showEmojiPanel")) {
                this.showEmojiPanel = true;
            }
            if (arguments.getBoolean("enableRecentEmoji")) {
                this.enableRecentEmoji = true;
            }
        }
        if (window != null) {
            window.setSoftInputMode(48);
            window.setGravity(80);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setCancelable(true);
        return dialogOnCreateDialog;
    }

    private final void onKeyboardVisibleStateChanged(boolean z) {
        if (z) {
            FadeImageView fadeImageView = this.mEmojiView;
            if (fadeImageView != null) {
                fadeImageView.setImageResource(getEmojiIconResource());
            }
            handlePanelMoveAnimator(1, this.lastPosition, KeyboardUtils.getKeyBoardHeightInPx());
            return;
        }
        FadeImageView fadeImageView2 = this.mEmojiView;
        if (fadeImageView2 != null) {
            fadeImageView2.setImageResource(getKeyboardIconResource());
        }
        if (this.showEmojiPanel) {
            if (((Boolean) IMHalfAppReplyVideoNotPopKeyboard.LIZ.getValue()).booleanValue()) {
                return;
            }
            handlePanelMoveAnimator(2, this.lastPosition, this.defaultHeight);
            return;
        }
        handlePanelMoveAnimator(0, this.lastPosition, 0.0f);
    }

    public void preload(Context context, List<? extends AbstractC1733740v6n> list) {
        C1728470uyI.LIZIZ(this, context, list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void addTextWithExt(String text, Map<String, String> ext) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(ext, "ext");
    }

    private final void initKeyboardHeightHelper(Context context, ViewGroup viewGroup) {
        Window window;
        if (context != null && viewGroup != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = new ViewTreeObserverOnGlobalLayoutListenerC1216860hf7(context, viewGroup, window, null);
            this.keyboardStatePopupWindow = viewTreeObserverOnGlobalLayoutListenerC1216860hf7;
            viewTreeObserverOnGlobalLayoutListenerC1216860hf7.r = new InterfaceC1216840hf5() { // from class: X.0v6U
                @Override // X.InterfaceC1216840hf5
                public final void onClosed() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("zhangge onClosed ");
                    sb.append(this.LIZ.backFromCamera);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    ReplyKeyboardDialogFragment replyKeyboardDialogFragment = this.LIZ;
                    if (!replyKeyboardDialogFragment.backFromCamera) {
                        replyKeyboardDialogFragment.updateSoftKeyboardState(false, 0);
                    }
                }

                @Override // X.InterfaceC1216840hf5
                public final void onOpened(int i) {
                    ReplyKeyboardDialogFragment replyKeyboardDialogFragment = this.LIZ;
                    if (replyKeyboardDialogFragment.currentPanelType != 1) {
                        replyKeyboardDialogFragment.updateSoftKeyboardState(true, i);
                    }
                }
            };
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void addMentionText(IMMember iMMember, Map<String, String> map) {
        String conversationId;
        if (iMMember != null) {
            SessionInfo sessionInfo = this.mSessionInfo;
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            String strLJI = C1729700v0H.LJI(iMMember, conversationId);
            SearchableEditText searchableEditText = this.mSearchEditText;
            if (searchableEditText != null) {
                RichEditText.LJFF(searchableEditText, strLJI, iMMember.getUidS());
            }
        }
    }

    public void preload(Context context, AbstractC1733740v6n task) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(task, "task");
        InterfaceC1728110uxi ripsContext = getRipsContext();
        if (!(ripsContext instanceof C2279871E5m)) {
            ripsContext = null;
        }
        C2279871E5m c2279871E5m = (C2279871E5m) ripsContext;
        if (c2279871E5m != null) {
            task.LIZ(context, c2279871E5m.LIZ.LIZLLL);
        }
    }

    @Override // X.InterfaceC1074890dy8
    public void onEmojiClick(String emojiText, int i) {
        DmtEditText dmtEditText;
        int length;
        Editable text;
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        if (!TextUtils.isEmpty(emojiText) && (dmtEditText = this.mEditText) != null && dmtEditText.getText() != null) {
            DmtEditText dmtEditText2 = this.mEditText;
            if (dmtEditText2 != null && (text = dmtEditText2.getText()) != null) {
                length = text.length();
            } else {
                length = emojiText.length();
            }
            if (length > Constants.LIZIZ) {
                C1745020vOz.LIZIZ(getContext(), R.string.__res_0x7f11442a, 0, 12);
            }
        }
    }

    public final void updateSoftKeyboardState(boolean z, int i) {
        if (this.notCallbackOnlyOnce) {
            this.notCallbackOnlyOnce = false;
            return;
        }
        if (z) {
            KeyboardUtils.saveKeyBoardHeightInPx(i);
            if (!this.isFirstShow || !this.showEmojiPanel) {
                onKeyboardVisibleStateChanged(true);
                return;
            }
        }
        onKeyboardVisibleStateChanged(false);
        if (this.showEmojiPanel) {
            return;
        }
        dismiss();
    }

    public final void doReplyMsg(String str, List<C1717130ug0> list) {
        if (str == null) {
            return;
        }
        if (C0M2L.LIZ()) {
            InterfaceC1732160v4F interfaceC1732160v4F = this.mReplyInputInject;
            if (interfaceC1732160v4F != null) {
                interfaceC1732160v4F.LIZLLL(str, list);
            } else {
                ReplyInputManager replyInputManager = this.mReplyInputManager;
                if (replyInputManager != null) {
                    replyInputManager.LJIJJ(str, false, list);
                }
            }
        } else {
            ReplyInputManager replyInputManager2 = this.mReplyInputManager;
            if (replyInputManager2 != null) {
                replyInputManager2.LJIJJ(str, false, list);
            }
        }
        hideImeAndDismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        PasteCareMentionEditText pasteCareMentionEditText;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("isGroupChat");
        } else {
            z = false;
        }
        this.mIsGroupChat = z;
        initData();
        if (this.mIsGroupChat) {
            ripsSetup();
            SessionInfo sessionInfo = this.mSessionInfo;
            if (sessionInfo != null) {
                RipsDslKt.scopedData(this, null, new ALambdaS918S0100000_34(sessionInfo, 33));
                RipsDslKt.attach(this, null, new ALambdaS865S0100000_34(this, 150));
            }
        }
        Context context = getContext();
        if (context != null && (pasteCareMentionEditText = this.mPasteEditText) != null) {
            pasteCareMentionEditText.setMentionTextColor(ImResUtilKt.getColor(context, R.color.__res_0x7f0601f2));
        }
        ReplyInputManager replyInputManager = this.mReplyInputManager;
        if (replyInputManager != null) {
            replyInputManager.LIZ(this.mEditText);
        }
    }

    public final void openKeyboard(final boolean z, int i, boolean z2) {
        this.notCallbackOnlyOnce = z2;
        DmtEditText dmtEditText = this.mEditText;
        if (dmtEditText != null) {
            TimonTransmit.android_view_View_postDelayed(dmtEditText, new Runnable(this) { // from class: X.0v6P
                public CallbackRunnable _d_p;
                public final /* synthetic */ ReplyKeyboardDialogFragment b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (z) {
                        DmtEditText mEditText = this.b.getMEditText();
                        if (mEditText != null && mEditText.requestFocus()) {
                            KeyboardUtils.openKeyboardImplicit(this.b.getMEditText());
                            Function1<Boolean, Unit> mKeyboardChangeListener = this.b.getMKeyboardChangeListener();
                            if (mKeyboardChangeListener != null) {
                                mKeyboardChangeListener.invoke(Boolean.TRUE);
                            }
                        }
                        if (((Boolean) IMHalfAppReplyVideoNotPopKeyboard.LIZ.getValue()).booleanValue()) {
                            this.b.showKeyboardOnlyFirst();
                        }
                    } else {
                        KeyboardUtils.dismissKeyboard(this.b.getMEditText());
                    }
                    ReplyKeyboardDialogFragment replyKeyboardDialogFragment = this.b;
                    replyKeyboardDialogFragment.showEmojiPanel = true ^ z;
                    replyKeyboardDialogFragment.mIsResume = false;
                }
            }, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void urgeLeaveMsgClick4Fans(String title, String nickName, String uid) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void urgeLeaveMsgClick4GroupOwner(String title, String content, AtCollectionType type) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public final void handlePanelMoveAnimator(final int i, float f, float f2) {
        this.currentPanelType = i;
        this.lastPosition = f2;
        showKeyboardOnlyFirst();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS218S0100000_34(this, 0));
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(250L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0v6V
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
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
                    C1733580v6X c1733580v6X = this.mPanelContainerWatchedView;
                    if (c1733580v6X != null) {
                        c1733580v6X.LIZ(0);
                        return;
                    }
                    return;
                }
                C1733580v6X c1733580v6X2 = this.mPanelContainerWatchedView;
                if (c1733580v6X2 == null) {
                    return;
                }
                c1733580v6X2.LIZ(8);
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void addMentionText(AtCollectionType atCollectionType, String str, Map<String, String> map) {
        SearchableEditText searchableEditText;
        SearchableEditText searchableEditText2;
        Editable text;
        SearchableEditText searchableEditText3;
        Intrinsics.checkNotNullParameter(atCollectionType, "atCollectionType");
        if ((map == null || (searchableEditText3 = this.mSearchEditText) == null || Boolean.valueOf(searchableEditText3.LJ(atCollectionType, map)) == null) && (searchableEditText = this.mSearchEditText) != null) {
            searchableEditText.LIZLLL(2, atCollectionType.getTitle(), String.valueOf(atCollectionType.getType()), null);
        }
        SearchableEditText searchableEditText4 = this.mSearchEditText;
        if (searchableEditText4 != null && searchableEditText4.getText() != null && str != null && (searchableEditText2 = this.mSearchEditText) != null && (text = searchableEditText2.getText()) != null) {
            text.append((CharSequence) str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        SearchableEditText searchableEditText;
        FadeImageView fadeImageView;
        MeasureLinearLayout measureLinearLayout;
        ViewGroup viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        LinearLayout linearLayout;
        FadeImageView fadeImageView2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewGroup viewGroup3 = (ViewGroup) C2234501CQz.LIZIZ(getContext(), getLayoutId(), viewGroup, false, -1);
        this.mRootView = viewGroup3;
        FrameLayout frameLayout = null;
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
        if (IMSendMsgWithNlExp.LIZIZ()) {
            DmtEditText dmtEditText = this.mEditText;
            if (dmtEditText != null) {
                dmtEditText.setImeOptions(4);
            }
            DmtEditText dmtEditText2 = this.mEditText;
            if (dmtEditText2 != null) {
                dmtEditText2.setRawInputType(1);
            }
        }
        ViewGroup viewGroup5 = this.mRootView;
        if (viewGroup5 != null) {
            searchableEditText = (SearchableEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.d_r);
        } else {
            searchableEditText = null;
        }
        this.mSearchEditText = searchableEditText;
        this.mEditText = searchableEditText;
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114952));
        sb.append(',');
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(fadeImageView2, StringBuilderCache.release(sb));
        new C0MXZ().LJIIJ(this.mPublishView);
        ViewGroup viewGroup12 = this.mRootView;
        if (viewGroup12 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.s17);
        }
        this.mContainer = frameLayout;
        initListenerAndWatcher();
        initStaticEmojiInput();
        FadeImageView fadeImageView3 = this.mPublishView;
        if (fadeImageView3 != null) {
            fadeImageView3.setVisibility(0);
        }
        return this.mRootView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
    public void jumpMentionInput(List<String> list, String content, boolean z, String str) {
        Intrinsics.checkNotNullParameter(content, "content");
    }

    @Override // X.InterfaceC1074890dy8
    public void searchGifWithWord(final IBaseEmojiView baseView, String str, int i, String str2) {
        FragmentActivity fragmentActivity;
        String str3 = str2;
        String str4 = str;
        Intrinsics.checkNotNullParameter(baseView, "baseView");
        C1733660v6f c1733660v6f = C1733660v6f.LIZ;
        Context context = getContext();
        IEmojiChoosePanel iEmojiChoosePanel = this.mEmojiChoosePanel;
        SessionInfo sessionInfo = this.mSessionInfo;
        final ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 34);
        c1733660v6f.getClass();
        if (iEmojiChoosePanel != null) {
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            if (sessionInfo != null && fragmentActivity != null) {
                InterfaceC1734870v8c interfaceC1734870v8c = new InterfaceC1734870v8c() { // from class: X.0v6S
                    @Override // X.InterfaceC1734870v8c
                    public final void LIZIZ(View view, BaseEmoji baseEmoji, Map map) {
                    }

                    @Override // X.InterfaceC1734870v8c
                    public final void LIZ(View view, C1734760v8R stickerBean, BaseEmoji emoji, Map map) {
                        Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
                        Intrinsics.checkNotNullParameter(emoji, "emoji");
                        baseView.sendBigEmoji(view, emoji, 12, -1, map);
                        Function1<Boolean, Unit> function1 = aLambdaS918S0100000_34;
                        if (function1 != null) {
                            function1.invoke(Boolean.TRUE);
                        }
                    }
                };
                EmojiChooseParams emojiChooseParamsLJIILIIL = iEmojiChoosePanel.LJIILIIL();
                if (str4 == null) {
                    str4 = "";
                }
                if (str3 == null) {
                    str3 = "from_search_tab";
                }
                C1737160vCJ.LIZ(fragmentActivity, interfaceC1734870v8c, emojiChooseParamsLJIILIIL, str4, sessionInfo, str3, false, null);
            }
        }
    }

    @Override // X.InterfaceC1721500un3
    public <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3) {
        C1728470uyI.LIZ(this, t2, i, cls, cls2, cls3);
    }

    @Override // X.InterfaceC1074890dy8
    public void onBigEmojiClick(View view, final BaseEmoji emoji, final int i, final int i2, final Map<String, ? extends Object> map) {
        final FragmentActivity fragmentActivity;
        Editable text;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        C1733660v6f c1733660v6f = C1733660v6f.LIZ;
        Context context = getContext();
        final SessionInfo sessionInfo = this.mSessionInfo;
        DmtEditText dmtEditText = this.mEditText;
        final String string = null;
        if (dmtEditText != null && (text = dmtEditText.getText()) != null) {
            string = text.toString();
        }
        c1733660v6f.getClass();
        if (sessionInfo == null) {
            IMLog.i("send fail, sessioninfo is null");
        } else if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            new C2348771Gq8(fragmentActivity, new InterfaceC2348781Gq9() { // from class: X.0v7r
                public final /* synthetic */ String LIZLLL = "im_message_bottom_reply_bar";

                /* JADX WARN: Removed duplicated region for block: B:133:0x02e5  */
                /* JADX WARN: Removed duplicated region for block: B:149:0x035d  */
                /* JADX WARN: Removed duplicated region for block: B:172:0x03b7  */
                @Override // X.InterfaceC2348781Gq9
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void sendMsg() {
                    /*
                        Method dump skipped, instructions count: 956
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1734400v7r.sendMsg():void");
                }
            }).sendMsg();
        } else {
            IMLog.i("send fail, activity is null");
        }
    }
}
