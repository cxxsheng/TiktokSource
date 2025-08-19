package com.bytedance.common.ultra.danmaku.data;

import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface IDanmakuSourceObservable {

    /* loaded from: classes54.dex */
    public interface Observer {

        public static final class DefaultImpls {
        }

        void onDanmakuAdd(IDanmakuItem iDanmakuItem);

        void onDanmakuDelete(IDanmakuItem iDanmakuItem);

        void onDanmakuInvalid(List<? extends IDanmakuItem> list, boolean z);
    }

    void addDataChangedObserver(Observer observer);

    void notifyDataChanged(Function1<? super Observer, Unit> function1);

    void removeDataChangedObserver(Observer observer);

    public static final class DefaultImpl implements IDanmakuSourceObservable {
        public static final int $stable = 8;
        public final List<Observer> dataChangedObservers = new ArrayList();

        @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable
        public void addDataChangedObserver(Observer observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            synchronized (this.dataChangedObservers) {
                this.dataChangedObservers.add(observer);
            }
        }

        @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable
        public void removeDataChangedObserver(Observer observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            synchronized (this.dataChangedObservers) {
                this.dataChangedObservers.remove(observer);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable
        public void notifyDataChanged(Function1<? super Observer, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            synchronized (this.dataChangedObservers) {
                List<Observer> list = this.dataChangedObservers;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    block.invoke(it.next());
                }
            }
        }
    }
}
