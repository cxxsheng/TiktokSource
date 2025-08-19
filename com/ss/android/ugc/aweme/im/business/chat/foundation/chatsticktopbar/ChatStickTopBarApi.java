package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C1753230vcE;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface ChatStickTopBarApi extends ExposeApi {
    void close();

    LiveData<C1753230vcE> getExposureStateLiveData();

    void removeGlobal(String str);
}
