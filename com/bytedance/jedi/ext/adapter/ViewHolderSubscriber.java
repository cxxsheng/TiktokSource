package com.bytedance.jedi.ext.adapter;

import X.C0DWI;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.ReceiverHolder;

/* loaded from: classes53.dex */
public interface ViewHolderSubscriber<VH extends IReceiver> extends IReceiver, ISubscriber<VH> {
    LifecycleOwnerHolder getLifecycleOwnerHolder();

    C0DWI getProxy();

    ReceiverHolder<VH> getReceiverHolder();

    boolean getUniqueOnlyGlobal();
}
