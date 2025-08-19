package com.ss.android.ugc.aweme.im.service.service;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.im.service.model.OldJsbSwitcherConfig;
import java.util.List;

/* loaded from: classes26.dex */
public interface IImJsbService {
    void jsbMonitor(String str, String str2, int i, String str3, String str4, long j);

    OldJsbSwitcherConfig oldJSBSwitcher();

    List<Class<? extends IDLXBridgeMethod>> registerImModuleXBridge();
}
