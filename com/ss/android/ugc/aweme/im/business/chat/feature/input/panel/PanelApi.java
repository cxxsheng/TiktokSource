package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import X.C1734760v8R;
import X.InterfaceC1216830hf4;
import X.InterfaceC1728900uyz;
import X.InterfaceC1734660v8H;
import X.InterfaceC1742080vKF;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.model.GifReplyBean;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public interface PanelApi extends ExposeApi, InterfaceC1728900uyz {
    void addOnPanelChangeListener(InterfaceC1734660v8H interfaceC1734660v8H);

    void changeKeyboardHeight(int i, int i2);

    IEmojiChoosePanel getEmojiChoosePanel();

    View getEmojiPanelView();

    /* synthetic */ int getPanelHeight(int i);

    /* synthetic */ int getPanelType();

    LiveData<Integer> getPanelTypeEvent();

    LiveData<BaseEmoji> getSendEmojiEvent();

    boolean interceptKeyboardListener();

    Boolean isKeyBoardNoneSwitch();

    boolean isPanelLift();

    boolean landingToCloneXTab();

    void landingToTargetTab(int i, Function1<? super Boolean, Unit> function1);

    boolean onBackPressed();

    InterfaceC1216830hf4 onKeyBoardAnimator();

    void openEmojiPanel(int i);

    void registerTabChangeListener(InterfaceC1742080vKF interfaceC1742080vKF);

    /* synthetic */ void resetPanel(int i, String str, boolean z, boolean z2);

    void searchGifWithWord(String str, int i, String str2);

    void sendBigEmoji(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, ? extends Object> map, String str);

    void sendReplyGif(GifReplyBean gifReplyBean, String str, Map<String, ? extends Object> map);

    void sendSearchGif(C1734760v8R c1734760v8R, boolean z, String str, Map<String, ? extends Object> map);

    void setOnPanelResetCompleteListener(Function0<Unit> function0);

    /* synthetic */ void switchPanel(int i, String str, boolean z);

    void switchPanelNoneDependOnCurrentPanel();
}
