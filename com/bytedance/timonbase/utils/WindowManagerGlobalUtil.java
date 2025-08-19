package com.bytedance.timonbase.utils;

import X.InterfaceC832510WeU;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class WindowManagerGlobalUtil {
    public static final Lazy LIZ;
    public static final ArrayList<InterfaceC832510WeU> LIZIZ;

    public static final class ViewList extends ArrayList<View> {
        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ int size() {
            return getSize();
        }

        public ViewList() {
            this(new ArrayList());
        }

        public ViewList(Collection<? extends View> collection) {
            super(collection);
        }

        public /* bridge */ boolean contains(View view) {
            return super.contains((Object) view);
        }

        public /* bridge */ int indexOf(View view) {
            return super.indexOf((Object) view);
        }

        public /* bridge */ int lastIndexOf(View view) {
            return super.lastIndexOf((Object) view);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ View remove(int i) {
            return removeAt(i);
        }

        public /* bridge */ View removeAt(int i) {
            return remove(i);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof View) {
                return contains((View) obj);
            }
            return false;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof View) {
                return indexOf((View) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof View) {
                return lastIndexOf((View) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof View) {
                return remove((View) obj);
            }
            return false;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(View view) {
            Lazy lazy = WindowManagerGlobalUtil.LIZ;
            Iterator<InterfaceC832510WeU> it = WindowManagerGlobalUtil.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(view);
            }
            return super.add((ViewList) view);
        }

        public boolean remove(View view) {
            Iterator<InterfaceC832510WeU> it = WindowManagerGlobalUtil.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
            return super.remove((Object) view);
        }
    }

    static {
        new ViewList(new ArrayList());
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(156));
        LIZIZ = new ArrayList<>();
    }
}
