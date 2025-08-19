package com.bytedance.bdp.serviceapi.defaults.ui;

import android.view.ViewGroup;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IContactView;

/* loaded from: classes4.dex */
public interface BdpHostFlavorUIService extends IBdpService {
    IContactView createContactView(ViewGroup viewGroup);
}
