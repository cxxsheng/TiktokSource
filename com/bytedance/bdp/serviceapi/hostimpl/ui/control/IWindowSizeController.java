package com.bytedance.bdp.serviceapi.hostimpl.ui.control;

import com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes43.dex */
public interface IWindowSizeController {
    Observer<BdpWindowSizeUpdate> addWindowSizeChangeListener(BdpWindowSizeConfig bdpWindowSizeConfig, boolean z, OnWindowSizeChangeListener onWindowSizeChangeListener);

    void removeWindowSizeChangeListener(Observer<BdpWindowSizeUpdate> observer);
}
