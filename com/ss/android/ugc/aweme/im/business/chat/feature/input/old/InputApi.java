package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import X.InterfaceC1719440ujj;
import X.InterfaceC574060MWr;
import X.InterfaceC577420Me1;
import X.ViewOnClickListenerC2154308Pi;
import android.view.KeyEvent;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.SubDraftTitleComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes29.dex */
public interface InputApi extends ExposeApi, IChatInputCompatible, IInputFuncCompatible, InterfaceC577420Me1, IMentionCompatible, InterfaceC1719440ujj, InterfaceC574060MWr {
    void abortEditMsg(boolean z);

    void addEmojiText(String str);

    void addQuickReply(RecommendQuickReply recommendQuickReply);

    void addSuggestMsg(SuggestMsg suggestMsg, Long l);

    void adjustActionBar(boolean z);

    /* synthetic */ void clear();

    /* synthetic */ void clearReference();

    @Deprecated(message = "重构后的版本中，这里只管draft草稿，不需要关注input的clearText行为")
    /* synthetic */ void clearText();

    /* synthetic */ boolean draftContentIsEmpty();

    LiveData<Boolean> getActionBarNeedAnimation();

    LiveData<Boolean> getEnterPriseMenuShowStatus();

    LiveData<Boolean> getImPrivateChatMenuShowStatus();

    LiveData<Integer> getInputChannelClickStatus();

    LiveData<Integer> getInputStatus();

    int[] getInputViewLocation();

    @Deprecated(message = "引用回复的逻辑，收敛在了refMsgApi里，draft不要区分这些类型，draft只做好草稿的职责即可，见DraftServiceManager")
    /* synthetic */ Message getReferMessage();

    @Deprecated(message = "重构后的版本中，这里只管draft草稿，不需要关注refrenceInfo的行为")
    /* synthetic */ MsgRefInfoWrapper getReferenceInfo();

    LiveData<Boolean> getSendBtnClick();

    SubDraftTitleComponent getSubDraftTitleManager();

    /* synthetic */ boolean hasRefMsg();

    void insertText(String str);

    void onKeyEvent(KeyEvent keyEvent);

    void onMsgCreaking(Message message);

    void onMsgDeleted(Message message);

    void onMsgEdited(Message message);

    void onMsgHidden(Message message);

    void onMsgReCalled(Message message);

    /* synthetic */ void onReferenceMsg(Message message, String str);

    /* synthetic */ void onReferenceMsg(Message message, String str, Map<String, String> map);

    void refreshIfNeed();

    void resetInput();

    void sendMsg(boolean z);

    void setChatBottomNavigationBar(int i);

    void setDividerVisibility(int i);

    void setEmojiPanelSelected();

    void setOnInputViewListener(ViewOnClickListenerC2154308Pi viewOnClickListenerC2154308Pi);

    void setSelectedImage(List<MediaModel> list);

    void setSendMsgWithNlMode();

    void startEditMsg(Message message, boolean z);

    void tryClearRefMsg();

    void trySwitchInput(int i);

    /* synthetic */ void writeActivateTitledInput(String str, String str2);

    /* synthetic */ void writeNewYearCelebrate(List<String> list);

    /* synthetic */ void writeWelcomeWordInput(long j);
}
