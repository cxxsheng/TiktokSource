package com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;

/* loaded from: classes29.dex */
public interface AlbumQuickSendApi extends ExposeApi {
    void enterEditPage();

    LiveData<List<MediaModel>> exposeState();

    void forceClose();

    void forceEndAnima();

    boolean isSendRaw();

    void sendImage(Context context, boolean z, boolean z2);

    void sendSelectedImage(boolean z, boolean z2, MsgRefInfoWrapper msgRefInfoWrapper);

    void setSendRaw(boolean z);
}
