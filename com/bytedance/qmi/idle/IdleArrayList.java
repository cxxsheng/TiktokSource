package com.bytedance.qmi.idle;

import X.C667002cD;
import X.C695402gn;
import X.InterfaceC695502go;
import android.os.MessageQueue;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class IdleArrayList extends ArrayList<MessageQueue.IdleHandler> {
    public final C695402gn mIdleGroup;
    public final boolean schedule;

    public int realSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        if (this.schedule) {
            if (realSize() >= 1) {
                return 1;
            }
            return 0;
        }
        return realSize();
    }

    public <T> T[] superToArray(T[] tArr) {
        return (T[]) super.toArray(tArr);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(MessageQueue.IdleHandler idleHandler) {
        boolean zAdd = super.add((IdleArrayList) idleHandler);
        C667002cD.LIZ().LIZIZ(idleHandler);
        return zAdd;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        if (obj == this.mIdleGroup) {
            return true;
        }
        boolean zRemove = super.remove(obj);
        C667002cD.LIZ().LIZLLL(obj, zRemove);
        return zRemove;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        InterfaceC695502go interfaceC695502goLIZ = C667002cD.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(tArr.length);
        sb.append("], size: ");
        sb.append(realSize());
        interfaceC695502goLIZ.LIZJ(StringBuilderCache.release(sb));
        if (this.schedule) {
            if (realSize() > 0) {
                C695402gn c695402gn = this.mIdleGroup;
                int iRealSize = c695402gn.LIZIZ.realSize();
                c695402gn.LIZLLL = iRealSize;
                if (c695402gn.LIZJ == null) {
                    c695402gn.LIZJ = new MessageQueue.IdleHandler[Math.max(iRealSize, 4)];
                }
                c695402gn.LIZJ = (MessageQueue.IdleHandler[]) c695402gn.LIZIZ.superToArray(c695402gn.LIZJ);
                if (tArr.length > 1) {
                    T[] tArr2 = (T[]) new MessageQueue.IdleHandler[1];
                    tArr2[0] = this.mIdleGroup;
                    return tArr2;
                }
                tArr[0] = this.mIdleGroup;
                return tArr;
            }
            return tArr;
        }
        return (T[]) superToArray(tArr);
    }

    public IdleArrayList(ArrayList<MessageQueue.IdleHandler> arrayList, MessageQueue messageQueue, boolean z) {
        super(arrayList);
        this.schedule = z;
        arrayList.clear();
        this.mIdleGroup = new C695402gn(this, messageQueue, z);
    }
}
