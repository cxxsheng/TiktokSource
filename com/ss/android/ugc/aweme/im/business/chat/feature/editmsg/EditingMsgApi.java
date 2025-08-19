package com.ss.android.ugc.aweme.im.business.chat.feature.editmsg;

import X.C1716740ufN;
import X.C1716840ufX;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface EditingMsgApi extends ExposeApi {
    void clear(boolean z);

    LiveData<C1716840ufX> editingMsgEvent();

    boolean isEditing();

    void startEditMsg(Message message, boolean z, C1716740ufN c1716740ufN);
}
