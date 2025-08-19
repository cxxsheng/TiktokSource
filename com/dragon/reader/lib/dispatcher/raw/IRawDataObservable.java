package com.dragon.reader.lib.dispatcher.raw;

import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.interfaces.IObjectDestroy;

/* loaded from: classes43.dex */
public interface IRawDataObservable extends IObjectDestroy {
    void dispatch(Object obj);

    <T> void register(IReceiver<T> iReceiver);

    <T> void register(Class<T> cls, IReceiver<T> iReceiver);

    void unregister(IReceiver iReceiver);
}
