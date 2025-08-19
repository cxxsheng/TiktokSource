package com.ss.android.ugc.aweme.im.business.chat.feature.groupai;

import X.C581040Mjr;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes6.dex */
public interface GroupAIQuickAtApi extends ExposeApi {
    public static final C581040Mjr Companion = C581040Mjr.LIZ;

    LiveData<Long> getShowBtnMsgIndexLivedata();

    void quickAtClick(Message message);
}
