package com.bytedance.im.core.internal.utils;

import X.InterfaceC20420414oZ;
import com.bytedance.im.core.model.Message;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CopyOnWriteMessageSortedList extends CopyOnWriteArrayList<Message> implements InterfaceC20420414oZ {
    @Override // X.InterfaceC20420414oZ
    public void deleteExtra(int i) {
    }

    public CopyOnWriteMessageSortedList() {
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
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

    public /* bridge */ boolean contains(Message message) {
        return super.contains((Object) message);
    }

    public /* bridge */ int indexOf(Message message) {
        return super.indexOf((Object) message);
    }

    public /* bridge */ int lastIndexOf(Message message) {
        return super.lastIndexOf((Object) message);
    }

    public /* bridge */ boolean remove(Message message) {
        return super.remove((Object) message);
    }

    public /* bridge */ Message removeAt(int i) {
        return remove(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyOnWriteMessageSortedList(Collection<? extends Message> c) {
        super(c);
        Intrinsics.checkNotNullParameter(c, "c");
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj != null && !(obj instanceof Message)) {
            return false;
        }
        return contains((Message) obj);
    }

    @Override // X.InterfaceC20420414oZ
    public boolean delete(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(this, "list");
        return remove((Object) msg);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj != null && !(obj instanceof Message)) {
            return -1;
        }
        return indexOf((Message) obj);
    }

    @Override // X.InterfaceC20420414oZ
    public boolean insertOrUpdate(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return MessageSortedListUtils.LIZLLL(this, msg);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj != null && !(obj instanceof Message)) {
            return -1;
        }
        return lastIndexOf((Message) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj != null && !(obj instanceof Message)) {
            return false;
        }
        return remove((Message) obj);
    }

    @Override // X.InterfaceC20420414oZ
    public boolean update(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return MessageSortedListUtils.LJ(this, msg);
    }

    @Override // X.InterfaceC20420414oZ
    public boolean updateOrAddTop(Message element) {
        Intrinsics.checkNotNullParameter(element, "element");
        MessageSortedListUtils.LJI(this, element);
        return true;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ Message remove(int i) {
        return removeAt(i);
    }
}
