package com.ss.android.ugc.aweme.im.service.share.callback;

import X.InterfaceC1087550eIY;
import X.InterfaceC1093990eSw;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import java.util.List;

/* loaded from: classes31.dex */
public interface IImSharePanelCallback extends IImShareCallback {
    void bindShareChannel(InterfaceC1093990eSw interfaceC1093990eSw);

    InterfaceC1087550eIY getIMHooker();

    boolean onBackPressed();

    void onContactSelect(IMContact iMContact, boolean z);

    void onDismiss();

    void onUpdateContact(List<IMContact> list);

    void resetSharePanel();

    void updateShareConfig(SharePanelConfig sharePanelConfig);
}
