package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public interface ILiveStateManagerService {
    ChatRoomLiveStateManager LIZ(RecyclerView recyclerView, LifecycleOwner lifecycleOwner, Function0 function0, String str);
}
