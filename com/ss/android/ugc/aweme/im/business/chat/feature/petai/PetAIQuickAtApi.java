package com.ss.android.ugc.aweme.im.business.chat.feature.petai;

import X.C581020Mjp;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes6.dex */
public interface PetAIQuickAtApi extends ExposeApi {
    public static final C581020Mjp Companion = C581020Mjp.LIZ;

    LiveData<Long> getShowBtnMsgIndexLivedata();

    void quickAtClick(Message message);
}
