package com.ss.android.ugc.aweme.application;

import X.InterfaceC1239730iG0;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MutableTaskList extends ArrayList<LegoComponent> {
    public final InterfaceC1239730iG0 interceptor;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(LegoComponent legoComponent) {
        return super.contains((Object) legoComponent);
    }

    public /* bridge */ int indexOf(LegoComponent legoComponent) {
        return super.indexOf((Object) legoComponent);
    }

    public /* bridge */ int lastIndexOf(LegoComponent legoComponent) {
        return super.lastIndexOf((Object) legoComponent);
    }

    public /* bridge */ boolean remove(LegoComponent legoComponent) {
        return super.remove((Object) legoComponent);
    }

    public /* bridge */ LegoComponent removeAt(int i) {
        return remove(i);
    }

    public MutableTaskList(InterfaceC1239730iG0 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.interceptor = interceptor;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof LegoComponent)) {
            return false;
        }
        return contains((LegoComponent) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof LegoComponent)) {
            return -1;
        }
        return indexOf((LegoComponent) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof LegoComponent)) {
            return -1;
        }
        return lastIndexOf((LegoComponent) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ LegoComponent remove(int i) {
        return removeAt(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof LegoComponent)) {
            return false;
        }
        return remove((LegoComponent) obj);
    }

    public final boolean targetAdd(AppTask task, Function0<? extends LegoComponent> block) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.interceptor.LIZIZ(task, this)) {
            return false;
        }
        return add(block.invoke());
    }

    public final boolean targetCall(AppTask task, Function1<? super List<LegoComponent>, Boolean> block) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.interceptor.LIZIZ(task, this)) {
            return false;
        }
        return block.invoke(this).booleanValue();
    }
}
