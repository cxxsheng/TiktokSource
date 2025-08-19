package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply;

import android.view.View;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface GifRecomReplyApi extends ExposeApi {
    void clickReply(Message message, View view);

    void closePanel(boolean z);

    LiveData<Boolean> getPanelShowLiveData();

    LiveData<Long> getShowBtnMsgIndexLivedata();

    void logDirectLightInteractionBtnEvent(String str, Message message);
}
