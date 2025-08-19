package com.ss.android.ecom.pigeon.conv.datasource;

import com.ss.android.ecom.pigeon.base.api.IMMember;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes19.dex */
public interface IConvListObserver<E> {
    void onAddMembers(E e, List<? extends IMMember> list);

    void onCreateConversation(E e);

    void onDeleteConversation(E e);

    @Deprecated(message = "已废弃，请使用分页加载")
    void onLoadConversationList(List<? extends E> list);

    void onLoadConversationListPage(List<? extends E> list, boolean z);

    void onRemoveMembers(E e, List<? extends IMMember> list);

    void onUpdateConversation(E e, int i);
}
