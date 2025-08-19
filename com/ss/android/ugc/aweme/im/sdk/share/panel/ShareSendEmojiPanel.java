package com.ss.android.ugc.aweme.im.sdk.share.panel;

import X.C0G0D;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1854550yFe;
import X.InterfaceC1733720v6l;
import X.InterfaceC1828370xZQ;
import X.InterfaceC1828380xZR;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.InputEditPanel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareSendEmojiPanel extends ExViewStub implements KeyBoardObserver {
    public LinearLayout emojiBarContainer;
    public ImageView imShareEmojiButton;
    public InputEditPanel inputEditPanel;
    public final EditText inputEditText;
    public boolean isShowPending;
    public String processId;
    public final MeasureLinearLayout rootLayout;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public int layoutDesc() {
        return R.layout.__res_0x7f0d1b0b;
    }

    @Override // com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver
    public void updateSoftKeyboardState(boolean z, int i) {
    }

    public final EditText getInputEditText() {
        return this.inputEditText;
    }

    public final MeasureLinearLayout getRootLayout() {
        return this.rootLayout;
    }

    public final boolean isEmojiPanelShow() {
        InputEditPanel inputEditPanel = this.inputEditPanel;
        if (inputEditPanel == null || !inputEditPanel.isShowEmojiPanel()) {
            return false;
        }
        return true;
    }

    public final void hideKeyboard(boolean z) {
        InputEditPanel inputEditPanel;
        LinearLayout linearLayout = this.emojiBarContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (!z && (inputEditPanel = this.inputEditPanel) != null) {
            inputEditPanel.dismiss();
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.emojiBarContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.lb__res_0x7f0a4d2e);
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.lcc);
        this.imShareEmojiButton = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.lcb);
        InputEditPanel inputEditPanel = new InputEditPanel(new InterfaceC1828380xZR() { // from class: X.0xzw
            @Override // X.InterfaceC1828380xZR
            public final ImageView LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1828380xZR
            public final ImageView LJ() {
                return null;
            }

            @Override // X.InterfaceC1828380xZR
            public final MeasureLinearLayout LIZ() {
                return this.LIZ.getRootLayout();
            }

            @Override // X.InterfaceC1828380xZR
            public final ViewGroup LIZJ() {
                FrameLayout frameLayout2 = frameLayout;
                Intrinsics.checkNotNull(frameLayout2);
                return frameLayout2;
            }

            @Override // X.InterfaceC1828380xZR
            public final EditText LIZLLL() {
                return this.LIZ.getInputEditText();
            }
        }, new InterfaceC1733720v6l() { // from class: X.0xzx
            @Override // X.InterfaceC1733720v6l
            public final void onSendNorlmalMsg(String messageText, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(messageText, "messageText");
            }

            @Override // X.InterfaceC1733720v6l
            public final void onSendStaticEmoji(String messageText) {
                Intrinsics.checkNotNullParameter(messageText, "messageText");
            }

            @Override // X.InterfaceC1733720v6l
            public final boolean shouldBlockSendMessage() {
                return false;
            }
        }, false);
        this.inputEditPanel = inputEditPanel;
        inputEditPanel.onResumeWithoutShowKeyboard();
        InputEditPanel inputEditPanel2 = this.inputEditPanel;
        if (inputEditPanel2 != null) {
            inputEditPanel2.setOnKeyboardStateChangeListener(new InterfaceC1828370xZQ() { // from class: X.0xzv
                @Override // X.InterfaceC1828370xZQ
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1828370xZQ
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1828370xZQ
                public final void LJ() {
                }

                @Override // X.InterfaceC1828370xZQ
                public final void onTextChange(String str) {
                }

                @Override // X.InterfaceC1828370xZQ
                public final void LJFF() {
                    ImageView imageView = this.LIZ.imShareEmojiButton;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.im_ic_comment_emoji);
                    }
                }

                @Override // X.InterfaceC1828370xZQ
                public final void LIZLLL() {
                    ImageView imageView = this.LIZ.imShareEmojiButton;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.im_ic_comment_keyboard);
                    }
                    String str = this.LIZ.processId;
                    HashMap map = new HashMap();
                    map.put("to_user_id", null);
                    map.put("conversation_id", null);
                    map.put("chat_type", null);
                    map.put("enter_from", "share");
                    map.put("show_method", null);
                    map.put("process_id", str);
                    C1866710yZG.LJFF("show_emoji_panel", map);
                }
            });
        }
        ImageView imageView = this.imShareEmojiButton;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2911));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareSendEmojiPanel(ViewStub viewStub, MeasureLinearLayout rootLayout, EditText inputEditText) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(inputEditText, "inputEditText");
        this.rootLayout = rootLayout;
        this.inputEditText = inputEditText;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.processId = string;
    }

    public final void logSendEmoji(Context context, List<? extends IMContact> contactList, Editable editable) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        if (editable == null) {
            return;
        }
        ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
        for (IMContact iMContact : contactList) {
            if (iMContact instanceof IMConversation) {
                strLIZIZ = ((IMConversation) iMContact).getConversationId();
            } else {
                strLIZIZ = null;
                Long lValueOf = null;
                if (iMContact instanceof IMUser) {
                    String uid = ((IMUser) iMContact).getUid();
                    if (uid != null) {
                        lValueOf = Long.valueOf(Long.parseLong(uid));
                    }
                    strLIZIZ = C1754620veT.LIZIZ(C0G0D.LJII(lValueOf));
                }
            }
            LinkedHashMap<String, Integer> linkedHashMapLJ = EmojiServiceProxy.get().LJ(editable);
            boolean zLIZJ = EmojiServiceProxy.get().LIZJ(editable, linkedHashMapLJ);
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                String str = C1848800y6N.LIZ;
                C1848800y6N.LLIIZ(strLIZIZ, smartAdapter.getEmojiResourceMd5(), linkedHashMapLJ, zLIZJ, "share", "", C1854550yFe.LJIL(iMContact), null, null);
            }
        }
    }
}
