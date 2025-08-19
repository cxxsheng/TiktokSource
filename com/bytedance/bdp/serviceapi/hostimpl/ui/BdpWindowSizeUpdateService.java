package com.bytedance.bdp.serviceapi.hostimpl.ui;

import android.app.Activity;
import android.view.View;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public interface BdpWindowSizeUpdateService extends IBdpService {
    Observer<BdpWindowSizeUpdate> addWindowSizeChangeListener(View view, Activity activity, int i, boolean z, OnWindowSizeChangeListener onWindowSizeChangeListener);

    JSONObject getBdpPadConfig();

    String getMpId(Object obj);

    int getScreenAvailableWidth(Object obj);

    Boolean isResizeable(Object obj);

    void removeWindowSizeChangeListener(Observer<BdpWindowSizeUpdate> observer);

    public static final class DefaultImpls {
        public static /* synthetic */ Observer addWindowSizeChangeListener$default(BdpWindowSizeUpdateService bdpWindowSizeUpdateService, View view, Activity activity, int i, boolean z, OnWindowSizeChangeListener onWindowSizeChangeListener, int i2, Object obj) {
            boolean z2 = z;
            int i3 = i;
            View view2 = view;
            if (obj == null) {
                Activity activity2 = null;
                if ((i2 & 1) != 0) {
                    view2 = null;
                }
                if ((i2 & 2) == 0) {
                    activity2 = activity;
                }
                if ((i2 & 4) != 0) {
                    i3 = 3;
                }
                if ((i2 & 8) != 0) {
                    z2 = true;
                }
                return bdpWindowSizeUpdateService.addWindowSizeChangeListener(view2, activity2, i3, z2, onWindowSizeChangeListener);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addWindowSizeChangeListener");
        }
    }
}
