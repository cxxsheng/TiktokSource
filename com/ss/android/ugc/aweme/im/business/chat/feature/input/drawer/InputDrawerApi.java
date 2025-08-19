package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer;

import X.AbstractC1718440ui7;
import X.C1717500ugb;
import X.ViewOnClickListenerC2154308Pi;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import java.util.List;
import java.util.Map;

/* loaded from: classes29.dex */
public interface InputDrawerApi extends IInputFuncCompatible {
    void addEmojiText(String str);

    boolean addMentionText(AtCollectionType atCollectionType, Map<String, String> map);

    boolean addMentionText(String str, String str2, Map<String, String> map);

    void addQuickReply(RecommendQuickReply recommendQuickReply);

    void addRecallWithLengthCheck(String str);

    void addSuggestMsg(SuggestMsg suggestMsg, Long l);

    void appendText(String str);

    void checkAudioForbidden();

    void clearInputMayHint(String str);

    LiveData<C1717500ugb> getExposureState();

    LiveData<Integer> getInputChannelClickStatus();

    int[] getInputViewLocation();

    void hide();

    void jumpMentionInput(List<String> list, String str, boolean z, String str2);

    void onChannelClick(View view, AbstractC1718440ui7 abstractC1718440ui7);

    void onChannelSelected(AbstractC1718440ui7 abstractC1718440ui7);

    void onKeyEvent(KeyEvent keyEvent);

    void removeMentionText(AtCollectionType atCollectionType);

    void removeMentionText(String str);

    void requireEditFocus();

    void resetInputType();

    void sendMsg(boolean z);

    void setInputDrawerBGColor(int i);

    void setInputText(CharSequence charSequence);

    void setOnInputViewListener(ViewOnClickListenerC2154308Pi viewOnClickListenerC2154308Pi);

    void setSendMsgWithNlMode();

    void show();

    void showPopTip(AnchorType anchorType, String str, int i);

    void switchInput(int i, boolean z, boolean z2);
}
