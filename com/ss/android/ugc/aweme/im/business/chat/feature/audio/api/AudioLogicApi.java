package com.ss.android.ugc.aweme.im.business.chat.feature.audio.api;

import X.InterfaceC1751380vZF;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface AudioLogicApi extends ExposeApi {
    void addCallback(InterfaceC1751380vZF interfaceC1751380vZF);

    boolean isAudioMsgInScreen(Message message);
}
