package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public interface ChatStickTopBarServiceApi extends ExposeApi {
    void deleteLocalCancelRecord(String str);

    void doLocalCancel(String str);

    LiveData<List<GeneralFloatingBar>> getBarList();

    Object globalRemoveInterceptor(GeneralFloatingBar generalFloatingBar, Continuation<? super Boolean> continuation);
}
