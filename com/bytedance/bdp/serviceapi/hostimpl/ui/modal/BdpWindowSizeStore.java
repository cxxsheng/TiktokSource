package com.bytedance.bdp.serviceapi.hostimpl.ui.modal;

import com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpWindowSizeStore implements Observer<BdpWindowSizeUpdate> {
    public final BdpWindowSizeConfig config;
    public final OnWindowSizeChangeListener listener;

    private Object[] getObjects() {
        return new Object[]{this.config, this.listener};
    }

    public final BdpWindowSizeStore copy(BdpWindowSizeConfig config, OnWindowSizeChangeListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new BdpWindowSizeStore(config, listener);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpWindowSizeStore) {
            return CheckNpe.checkEqual(((BdpWindowSizeStore) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(BdpWindowSizeUpdate bdpWindowSizeUpdate) {
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpWindowSizeStore:%s,%s", getObjects());
    }

    public final BdpWindowSizeConfig getConfig() {
        return this.config;
    }

    public final OnWindowSizeChangeListener getListener() {
        return this.listener;
    }

    public BdpWindowSizeStore(BdpWindowSizeConfig config, OnWindowSizeChangeListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.config = config;
        this.listener = listener;
    }
}
