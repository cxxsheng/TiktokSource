package com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel;

import X.C1074870dy6;
import X.C1733580v6X;
import X.C1862420ySL;
import X.C800110VKc;
import X.InterfaceC1074890dy8;
import X.InterfaceC1733600v6Z;
import X.InterfaceC1733720v6l;
import X.InterfaceC1828370xZQ;
import X.InterfaceC1828380xZR;
import X.InterfaceC1828400xZT;
import Y.ACListenerS40S0100000_2;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParamsBuild;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.TypingLogRecord;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.InputEditPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class InputEditPanel implements InterfaceC1074890dy8, KeyBoardObserver {
    public EditText editText;
    public IEmojiChoosePanel emojiChoosePanel;
    public C1074870dy6 emojiInputView;
    public boolean hasPaste;
    public final InterfaceC1828380xZR iInputPanelView;
    public final int indicatorHeight;
    public int maxLength;
    public InterfaceC1828370xZQ onPanelStateChangeListener;
    public final InterfaceC1733720v6l onSendListener;
    public ViewGroup panelContainer;
    public int panelContainerHeight;
    public C1733580v6X panelContainerWatchedView;
    public ImageView sendIv;
    public boolean showEmojiPanel;
    public final boolean switchEmojiPanel;
    public final TypingLogRecord typingLogRecord;

    private final int getEmojiIconResource() {
        return R.drawable.im_push_reply_ic_message_emoji_gray;
    }

    private final int getKeyboardIconResource() {
        return R.drawable.im_push_message_keyboard_gray;
    }

    @Override // X.InterfaceC1074890dy8
    public boolean interceptEmojiClick(String emojiText, int i) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        return false;
    }

    @Override // X.InterfaceC1074890dy8
    public void onBigEmojiClick(View view, BaseEmoji emoji, int i, int i2, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
    }

    @Override // X.InterfaceC1074890dy8
    public void onBigEmojiShow(Emoji emoji, int i, int i2) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
    }

    @Override // X.InterfaceC1074890dy8
    public void onEmojiClick(String emojiText, int i) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
    }

    @Override // X.InterfaceC1074890dy8
    public void onEmojiSearchClick() {
    }

    @Override // X.InterfaceC1074890dy8
    public void searchGifWithWord(IBaseEmojiView baseView, String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(baseView, "baseView");
    }

    public final C1074870dy6 getEmojiInputView() {
        return this.emojiInputView;
    }

    public final InterfaceC1828380xZR getIInputPanelView() {
        return this.iInputPanelView;
    }

    public final InterfaceC1828380xZR getInputPanelView() {
        return this.iInputPanelView;
    }

    @Override // X.InterfaceC1074890dy8
    public void onSendMsg() {
        onSendText();
    }

    public final void onPause() {
        this.iInputPanelView.LIZ().getKeyBoardObservable().unRegister(this);
    }

    public final void switchPanel() {
        boolean z = !this.showEmojiPanel;
        this.showEmojiPanel = z;
        openKeyboard(!z, 0);
    }

    public final void dismiss() {
        if (isShowEmojiPanel()) {
            C1733580v6X c1733580v6X = this.panelContainerWatchedView;
            if (c1733580v6X != null) {
                c1733580v6X.LIZ(8);
                return;
            }
            return;
        }
        openKeyboard(false, 0);
    }

    public final boolean isShowEmojiPanel() {
        C1733580v6X c1733580v6X = this.panelContainerWatchedView;
        if (c1733580v6X == null) {
            return false;
        }
        Intrinsics.checkNotNull(c1733580v6X);
        if (c1733580v6X.LIZ.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final void onDestroy() {
        this.showEmojiPanel = false;
        openKeyboard(false, 0);
        IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onDestroy();
        }
        this.typingLogRecord.LIZIZ();
    }

    public final void onResumeWithoutShowKeyboard() {
        this.iInputPanelView.LIZ().getKeyBoardObservable().register(this);
        EditText editText = this.editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.requestFocus();
    }

    public final void onResume() {
        InterfaceC1828370xZQ interfaceC1828370xZQ;
        this.iInputPanelView.LIZ().getKeyBoardObservable().register(this);
        EditText editText = this.editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.requestFocus();
        if (!this.switchEmojiPanel) {
            openKeyboard(true, 10);
        }
        IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onResume();
        }
        if (this.switchEmojiPanel && (interfaceC1828370xZQ = this.onPanelStateChangeListener) != null) {
            interfaceC1828370xZQ.LIZLLL();
        }
    }

    private final void initListener() {
        C1733580v6X c1733580v6X = this.panelContainerWatchedView;
        if (c1733580v6X != null) {
            c1733580v6X.LIZIZ = new InterfaceC1733600v6Z() { // from class: X.0xZO
                @Override // X.InterfaceC1733600v6Z
                public final void LIZ(int i) {
                    boolean z;
                    IEmojiChoosePanel iEmojiChoosePanel;
                    if (i == 0 && (iEmojiChoosePanel = this.LIZ.emojiChoosePanel) != null) {
                        iEmojiChoosePanel.LJII();
                    }
                    IEmojiChoosePanel iEmojiChoosePanel2 = this.LIZ.emojiChoosePanel;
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
        ImageView imageView = this.sendIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2847));
        }
        EditText editText = this.editText;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(editText, new ACListenerS40S0100000_2(this, 2848));
        EditText editText3 = this.editText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText3 = null;
        }
        editText3.addTextChangedListener(new SimpleTextWatcher() { // from class: X.0xZN
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                InterfaceC1828370xZQ interfaceC1828370xZQ = this.a.onPanelStateChangeListener;
                if (interfaceC1828370xZQ != null) {
                    interfaceC1828370xZQ.onTextChange(s.toString());
                }
                ImageView imageView2 = this.a.sendIv;
                if (imageView2 != null) {
                    imageView2.setEnabled(!TextUtils.isEmpty(s.toString()));
                }
                IEmojiChoosePanel iEmojiChoosePanel = this.a.emojiChoosePanel;
                if (iEmojiChoosePanel != null) {
                    iEmojiChoosePanel.onInputTextChanged(!TextUtils.isEmpty(s.toString()));
                }
                try {
                    EditText editText4 = this.a.editText;
                    if (editText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editText");
                        editText4 = null;
                    }
                    EmojiViewHelper.LJII(editText4, "InputEditPanel.afterTextChanged", "fast_reply_input");
                } catch (ArrayStoreException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.inp3.InputEditPanel$initListener$4", "aftecha1", "java/lang/ArrayStoreException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        EditText editText4 = this.editText;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
        } else {
            editText2 = editText4;
        }
        editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05JR
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                CharSequence text = textView.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() > 0) {
                    this.a.onSendText();
                }
                return true;
            }
        });
    }

    private final void initView() {
        DmtEditText dmtEditText;
        this.panelContainer = this.iInputPanelView.LIZJ();
        this.editText = this.iInputPanelView.LIZLLL();
        ImageView imageViewLIZIZ = this.iInputPanelView.LIZIZ();
        EditText editText = null;
        if (imageViewLIZIZ != null) {
            imageViewLIZIZ.setEnabled(false);
        } else {
            imageViewLIZIZ = null;
        }
        this.sendIv = imageViewLIZIZ;
        EditText editText2 = this.editText;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText2 = null;
        }
        if ((editText2 instanceof DmtEditText) && (dmtEditText = (DmtEditText) editText2) != null) {
            this.typingLogRecord.LIZ(dmtEditText);
            dmtEditText.setTextContextMenuListener(new InterfaceC1828400xZT() { // from class: X.0xZS
                @Override // X.InterfaceC1828400xZT
                public final void LIZ(boolean z) {
                    if (z) {
                        this.LIZ.hasPaste = true;
                    }
                }
            });
        }
        ViewGroup viewGroup = this.panelContainer;
        Intrinsics.checkNotNull(viewGroup);
        this.panelContainerWatchedView = new C1733580v6X(viewGroup);
        EditText editText3 = this.editText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText3 = null;
        }
        EditText editText4 = this.editText;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText4 = null;
        }
        int i = -((int) UIUtils.dip2Px(editText4.getContext(), 13.0f));
        EditText editText5 = this.editText;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
        } else {
            editText = editText5;
        }
        UIUtils.expandClickRegion(editText3, 0, i, 0, (int) UIUtils.dip2Px(editText.getContext(), 13.0f));
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [X.0dy6] */
    private final void addEmojiPanel() {
        if (this.panelContainer == null) {
            return;
        }
        if (this.emojiInputView == null) {
            final EditText editText = this.editText;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText = null;
            }
            this.emojiInputView = new IBaseEmojiView(editText, this) { // from class: X.0dy6
                public final EditText LIZ;
                public final InputConnection LIZIZ;
                public final InterfaceC1074890dy8 LIZJ;

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final /* synthetic */ void inputEmojiClick(String str, String str2) {
                    IBaseEmojiView.CC.$default$inputEmojiClick(this, str, str2);
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final /* synthetic */ boolean isEditInputEmpty() {
                    return IBaseEmojiView.CC.$default$isEditInputEmpty(this);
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
                public final /* synthetic */ void searchGifWithWord(String str, int i, String str2) {
                    IBaseEmojiView.CC.$default$searchGifWithWord(this, str, i, str2);
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void searchGif() {
                    this.LIZJ.onEmojiSearchClick();
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void sendMsg() {
                    this.LIZJ.onSendMsg();
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final String getTextFromEditText() {
                    return this.LIZ.getText().toString();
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
                    this.LIZ = editText;
                    this.LIZIZ = editText.onCreateInputConnection(new EditorInfo());
                    this.LIZJ = this;
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void inputEmoji(String str, int i) {
                    EmojiServiceProxy.get().getSmallService().addEmojiUsage(str);
                    if (this.LIZJ.interceptEmojiClick(str, i)) {
                        return;
                    }
                    if (i == 2) {
                        this.LIZJ.onEmojiClick(str, i);
                    }
                    if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.inp3.emo12", "inpem", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    int length = iMax + str.length();
                    if (length >= this.LIZ.length()) {
                        EditText editText2 = this.LIZ;
                        editText2.setSelection(editText2.length());
                    } else {
                        this.LIZ.setSelection(length);
                    }
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void onBigEmojiShow(int i, BaseEmoji baseEmoji, int i2, int i3) {
                    if (baseEmoji.LIZ()) {
                        this.LIZJ.onBigEmojiShow(baseEmoji.getDetailEmoji(), i, i3);
                    }
                }

                @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
                public final void sendBigEmoji(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, Object> map) {
                    if (baseEmoji.LIZ()) {
                        this.LIZJ.onBigEmojiClick(view, baseEmoji, i, i2, map);
                    }
                }
            };
        }
        EmojiChooseParamsBuild emojiChooseParamsBuild = new EmojiChooseParamsBuild(1);
        emojiChooseParamsBuild.buildSmallEmojis();
        emojiChooseParamsBuild.setLightDarkMode(true);
        int i = 0;
        emojiChooseParamsBuild.setLandscape(false);
        EmojiChooseParams emojiChooseParams = emojiChooseParamsBuild.LIZ;
        emojiChooseParams.enableSmallEmojiSendBtn = true;
        emojiChooseParams.isEnableEmojiTabLayout = false;
        if (this.panelContainer != null && this.emojiInputView != null) {
            IEmojiService iEmojiService = EmojiServiceProxy.get();
            C1074870dy6 c1074870dy6 = this.emojiInputView;
            Intrinsics.checkNotNull(c1074870dy6);
            ViewGroup viewGroup = this.panelContainer;
            Intrinsics.checkNotNull(viewGroup);
            this.emojiChoosePanel = iEmojiService.getEmojiChoosePanel(0, c1074870dy6, viewGroup, emojiChooseParamsBuild.build());
        }
        IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
        Intrinsics.checkNotNull(iEmojiChoosePanel);
        View view = iEmojiChoosePanel.getView();
        int dimension = ((int) view.getResources().getDimension(R.dimen.__res_0x7f070662)) - this.indicatorHeight;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = dimension;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        ViewGroup viewGroup2 = this.panelContainer;
        if (viewGroup2 != null) {
            IEmojiChoosePanel iEmojiChoosePanel2 = this.emojiChoosePanel;
            Intrinsics.checkNotNull(iEmojiChoosePanel2);
            viewGroup2.addView(iEmojiChoosePanel2.getView());
        }
        C1733580v6X c1733580v6X = this.panelContainerWatchedView;
        if (c1733580v6X != null) {
            if (!this.showEmojiPanel) {
                i = 8;
            }
            c1733580v6X.LIZ(i);
        }
    }

    public final void onSendText() {
        InterfaceC1733720v6l interfaceC1733720v6l;
        InterfaceC1733720v6l interfaceC1733720v6l2 = this.onSendListener;
        boolean z = false;
        if (interfaceC1733720v6l2 != null && interfaceC1733720v6l2.shouldBlockSendMessage()) {
            z = true;
        }
        EditText editText = null;
        if (z) {
            EditText editText2 = this.editText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
            } else {
                editText = editText2;
            }
            UIUtils.displayToast(editText.getContext(), R.string.__res_0x7f113e23);
            return;
        }
        EditText editText3 = this.editText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText3 = null;
        }
        if (!TextUtils.isEmpty(editText3.getText()) && (interfaceC1733720v6l = this.onSendListener) != null) {
            EditText editText4 = this.editText;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText4 = null;
            }
            String string = editText4.getText().toString();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : this.typingLogRecord.LIZJ().entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put("paste_input", C800110VKc.LIZIZ(this.hasPaste));
            interfaceC1733720v6l.onSendNorlmalMsg(string, linkedHashMap);
        }
        if (C1862420ySL.LIZIZ) {
            EditText editText5 = this.editText;
            if (editText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText5 = null;
            }
            editText5.setText((CharSequence) null);
            return;
        }
        EditText editText6 = this.editText;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
        } else {
            editText = editText6;
        }
        Editable text = editText.getText();
        if (text == null) {
            return;
        }
        text.clear();
    }

    public final void setEmojiInputView(C1074870dy6 c1074870dy6) {
        this.emojiInputView = c1074870dy6;
    }

    public final void setOnKeyboardStateChangeListener(InterfaceC1828370xZQ onPanelStateChangeListener) {
        Intrinsics.checkNotNullParameter(onPanelStateChangeListener, "onPanelStateChangeListener");
        this.onPanelStateChangeListener = onPanelStateChangeListener;
    }

    public final void openKeyboard(final boolean z, int i) {
        EditText editText = this.editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.0xZP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1828370xZQ interfaceC1828370xZQ;
                EditText editText2 = null;
                if (z) {
                    EditText editText3 = this.editText;
                    if (editText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editText");
                        editText3 = null;
                    }
                    editText3.requestFocus();
                    InterfaceC1828370xZQ interfaceC1828370xZQ2 = this.onPanelStateChangeListener;
                    if (interfaceC1828370xZQ2 != null) {
                        interfaceC1828370xZQ2.LIZIZ();
                    }
                    EditText editText4 = this.editText;
                    if (editText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editText");
                    } else {
                        editText2 = editText4;
                    }
                    KeyboardUtils.openKeyboardImplicit(editText2);
                    return;
                }
                InputEditPanel inputEditPanel = this;
                if (!inputEditPanel.showEmojiPanel && (interfaceC1828370xZQ = inputEditPanel.onPanelStateChangeListener) != null) {
                    interfaceC1828370xZQ.LIZJ();
                }
                EditText editText5 = this.editText;
                if (editText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                } else {
                    editText2 = editText5;
                }
                KeyboardUtils.dismissKeyboard(editText2);
            }
        }, i);
    }

    @Override // com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver
    public void updateSoftKeyboardState(boolean z, int i) {
        int height = 0;
        if (z) {
            this.showEmojiPanel = false;
            if (this.switchEmojiPanel) {
                ViewGroup viewGroup = this.panelContainer;
                if (viewGroup != null) {
                    height = viewGroup.getHeight();
                }
                this.panelContainerHeight = height;
                IMViewExtKt.LIZIZ(this.panelContainer, i);
                C1733580v6X c1733580v6X = this.panelContainerWatchedView;
                Intrinsics.checkNotNull(c1733580v6X);
                c1733580v6X.LIZ(4);
            } else {
                C1733580v6X c1733580v6X2 = this.panelContainerWatchedView;
                Intrinsics.checkNotNull(c1733580v6X2);
                c1733580v6X2.LIZ(8);
            }
            InterfaceC1828370xZQ interfaceC1828370xZQ = this.onPanelStateChangeListener;
            if (interfaceC1828370xZQ != null) {
                interfaceC1828370xZQ.LJFF();
            }
            this.iInputPanelView.LIZ().requestLayout();
            return;
        }
        if (this.showEmojiPanel) {
            if (this.switchEmojiPanel) {
                IMViewExtKt.LIZIZ(this.panelContainer, this.panelContainerHeight);
            }
            C1733580v6X c1733580v6X3 = this.panelContainerWatchedView;
            Intrinsics.checkNotNull(c1733580v6X3);
            c1733580v6X3.LIZ(0);
            InterfaceC1828370xZQ interfaceC1828370xZQ2 = this.onPanelStateChangeListener;
            if (interfaceC1828370xZQ2 == null) {
                return;
            }
            interfaceC1828370xZQ2.LIZLLL();
            return;
        }
        this.showEmojiPanel = false;
        C1733580v6X c1733580v6X4 = this.panelContainerWatchedView;
        Intrinsics.checkNotNull(c1733580v6X4);
        c1733580v6X4.LIZ(8);
        InterfaceC1828370xZQ interfaceC1828370xZQ3 = this.onPanelStateChangeListener;
        if (interfaceC1828370xZQ3 == null) {
            return;
        }
        interfaceC1828370xZQ3.LJ();
    }

    public InputEditPanel(InterfaceC1828380xZR iInputPanelView, InterfaceC1733720v6l interfaceC1733720v6l, boolean z) {
        Intrinsics.checkNotNullParameter(iInputPanelView, "iInputPanelView");
        this.iInputPanelView = iInputPanelView;
        this.onSendListener = interfaceC1733720v6l;
        this.switchEmojiPanel = z;
        this.showEmojiPanel = z;
        this.typingLogRecord = new TypingLogRecord();
        this.maxLength = 100;
        this.indicatorHeight = (int) UExKt.dp(44);
        initView();
        initListener();
        addEmojiPanel();
    }
}
