package com.ss.android.ugc.aweme.im.service.share.callback;

import X.InterfaceC1094020eSz;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;

/* loaded from: classes31.dex */
public interface IImShareLandscapePanelCallback extends IImShareCallback {
    void bindShareChannel(InterfaceC1094020eSz interfaceC1094020eSz);

    void onContactSelect(IMContact iMContact, boolean z, List<IMContact> list);

    void onDismiss();

    void onMoreContactClick();

    void onUpdateContact(List<IMContact> list);
}
