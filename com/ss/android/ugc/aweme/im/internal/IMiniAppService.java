package com.ss.android.ugc.aweme.im.internal;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;

/* loaded from: classes29.dex */
public interface IMiniAppService {
    void LIZ(IMGameShareInviteContent iMGameShareInviteContent, SharePackage sharePackage);

    void LIZIZ(Context context, ShareMiniAppContent shareMiniAppContent, SessionInfo sessionInfo, View view, Message message);

    void LIZJ(SharePackage sharePackage, List<? extends IMContact> list, String str, Callback<RelationPanelData> callback);
}
