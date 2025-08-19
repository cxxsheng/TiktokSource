package com.bytedance.im.core.internal.utils;

import X.InterfaceC20420414oZ;
import com.bytedance.im.core.model.Message;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class MessageSortedList extends ArrayList<Message> implements InterfaceC20420414oZ {
    public MessageSortedList() {
    }

    public MessageSortedList(Collection<? extends Message> collection) {
        super(collection);
    }

    @Override // X.InterfaceC20420414oZ
    public void addList(List<Message> list) {
        MessageSortedListUtils.LIZ(this, list);
    }

    @Override // X.InterfaceC20420414oZ
    public void appendList(List<Message> list) {
        MessageSortedListUtils.LIZIZ(this, list);
    }

    @Override // X.InterfaceC20420414oZ
    public void updateList(List<Message> list) {
        MessageSortedListUtils.LJFF(this, list);
    }

    @Override // X.InterfaceC20420414oZ
    public boolean insertOrUpdate(Message message) {
        return MessageSortedListUtils.LIZLLL(this, message);
    }

    @Override // X.InterfaceC20420414oZ
    public boolean update(Message message) {
        return MessageSortedListUtils.LJ(this, message);
    }

    @Override // X.InterfaceC20420414oZ
    public boolean updateOrAddTop(Message message) {
        MessageSortedListUtils.LJI(this, message);
        return true;
    }

    @Override // X.InterfaceC20420414oZ
    public boolean delete(Message msg) {
        Intrinsics.checkNotNullParameter(this, "list");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return remove(msg);
    }

    @Override // X.InterfaceC20420414oZ
    public void deleteExtra(int i) {
        if (size() > i) {
            removeRange(i, size());
        }
    }
}
