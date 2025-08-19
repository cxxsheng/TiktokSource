package com.bytedance.bdp.serviceapi.hostimpl.ui.base;

import android.app.Activity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class WindowAdapterAbstract {
    public static final Companion Companion = new Companion();
    public final Activity activity;
    public Observer<BdpWindowSizeUpdate> observer;

    public static final class Companion {
    }

    public abstract void adaptSizeChange(BdpWindowSizeUpdate bdpWindowSizeUpdate);

    public final boolean immediateCallback() {
        return false;
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final Observer<BdpWindowSizeUpdate> getObserver() {
        return this.observer;
    }

    public boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isAdaptLargeScreen(this.activity);
    }

    public final void unRegisterWindowSizeChangeListener() {
        if (isAutoSizeChangeAdapter()) {
            ((BdpWindowSizeUpdateService) BdpManager.getInst().getService(BdpWindowSizeUpdateService.class)).removeWindowSizeChangeListener(this.observer);
            this.observer = null;
        }
    }

    public final void registerWindowSizeChangeListener() {
        if (isAutoSizeChangeAdapter()) {
            IBdpService service = BdpManager.getInst().getService(BdpWindowSizeUpdateService.class);
            Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(Bdp…pdateService::class.java)");
            this.observer = BdpWindowSizeUpdateService.DefaultImpls.addWindowSizeChangeListener$default((BdpWindowSizeUpdateService) service, null, this.activity, 0, immediateCallback(), new OnWindowSizeChangeListener() { // from class: com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterAbstract.registerWindowSizeChangeListener.1
                @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener
                public void onChange(BdpWindowSizeUpdate windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    windowSizeUpdate.getWindowSize().setWidth(WindowAdapterUtil.getScreenAvailableWidth(WindowAdapterAbstract.this.getActivity()));
                    WindowAdapterAbstract.this.adaptSizeChange(windowSizeUpdate);
                }
            }, 5, null);
        }
    }

    public final void setObserver(Observer<BdpWindowSizeUpdate> observer) {
        this.observer = observer;
    }

    public WindowAdapterAbstract(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }
}
