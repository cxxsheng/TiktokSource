package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import com.ss.android.ugc.aweme.rips.ExposeApi;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes54.dex */
public interface UnreadCountApi extends ExposeApi {
    StateFlow<Integer> getUnreadCount();
}
