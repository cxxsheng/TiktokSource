package com.dragon.reader.lib.dispatcher.config;

import com.dragon.reader.lib.interfaces.IObjectDestroy;

/* loaded from: classes43.dex */
public interface IConfigChangedObservable extends IObjectDestroy, IConfigChangedListener {
    void register(IConfigChangedListener iConfigChangedListener);

    void unregister(IConfigChangedListener iConfigChangedListener);
}
