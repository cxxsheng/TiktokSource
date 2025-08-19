package com.ixigua.utility;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class SimpleStrongRefContainer implements IStrongRefContainer {
    public List<Object> a;

    public void clear() {
        List<Object> list = this.a;
        if (list != null) {
            ((ArrayList) list).clear();
        }
    }

    public <T> void removeFromStrongRefContainer(T t2) {
        List<Object> list;
        if (t2 != null && (list = this.a) != null) {
            ((ArrayList) list).remove(t2);
        }
    }

    @Override // com.ixigua.utility.IStrongRefContainer
    public <T> T putToStrongRefContainer(T t2) {
        if (t2 == null) {
            return t2;
        }
        List<Object> list = this.a;
        if (list == null) {
            this.a = new ArrayList();
        } else if (list.contains(t2)) {
            return t2;
        }
        this.a.add(t2);
        return t2;
    }
}
