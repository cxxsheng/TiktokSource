package com.ss.android.ugc.aweme.im.service.sessionlist;

import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DefaultIMBusinessSessionService implements IIMBusinessSessionService {
    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final int getUnreadMessageCount() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final void tryLoadStickTopKevaData() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final boolean isBusinessSessionExpOpen(IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final boolean isShowEcomSession(IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final Map<String, Object> getBusinessInfoExtra(IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final <T extends BaseCellModel> void addConversations(List<T> list, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final <T extends BaseCellModel> void deleteConversations(List<T> list, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final Map<String, BaseCellModel> getConversation(int i, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final boolean isBusinessSessionTop(String sessionId, BaseCellModel model) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(model, "model");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final void observeUnreadMessageCount(Lifecycle lifecycle, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final <T extends BaseCellModel> void updateConversation(T model, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final BaseCellModel getConversation(String conversationId, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(from, "from");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public final <T extends BaseCellModel> void deleteAndAddConversations(List<T> deleteList, List<T> addList, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(deleteList, "deleteList");
        Intrinsics.checkNotNullParameter(addList, "addList");
        Intrinsics.checkNotNullParameter(from, "from");
    }
}
