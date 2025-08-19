package com.ss.android.ugc.aweme.im.sdk.chat.viewholder;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.ILiveStateManagerService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LiveStateManagerServiceImpl implements ILiveStateManagerService {
    public static volatile LiveStateManagerServiceImpl LIZ;

    public static LiveStateManagerServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LiveStateManagerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveStateManagerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.ILiveStateManagerService
    public final ChatRoomLiveStateManager LIZ(RecyclerView recyclerView, LifecycleOwner lifecycleOwner, Function0 isHalfScreen, String conversationId) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(isHalfScreen, "isHalfScreen");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new ChatRoomLiveStateManager(recyclerView, lifecycleOwner, isHalfScreen, conversationId);
    }
}
