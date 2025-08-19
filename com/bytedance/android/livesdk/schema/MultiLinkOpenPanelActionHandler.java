package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.MultiLinkOpenPanelSchemaModel;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes25.dex */
public final class MultiLinkOpenPanelActionHandler implements IBaseSchemaHandler<MultiLinkOpenPanelSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_multi_link_panel");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, MultiLinkOpenPanelSchemaModel multiLinkOpenPanelSchemaModel) {
        Integer type;
        int iIntValue;
        int i = 0;
        if (multiLinkOpenPanelSchemaModel == null || (type = multiLinkOpenPanelSchemaModel.getType()) == null) {
            return false;
        }
        int iIntValue2 = type.intValue();
        Integer subType = multiLinkOpenPanelSchemaModel.getSubType();
        if (subType != null) {
            iIntValue = subType.intValue();
        } else {
            iIntValue = 0;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.getCurrentScene() == 0) {
            ToastUtil.centerToast(R.string.__res_0x7f119547);
            return true;
        }
        MultiLinkOpenPanelType multiLinkOpenPanelType = MultiLinkOpenPanelType.INVITE_PANEL;
        if (iIntValue2 != multiLinkOpenPanelType.ordinal()) {
            return false;
        }
        if (iIntValue == multiLinkOpenPanelType.ordinal()) {
            i = 1;
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null) {
            iInteractService2.openInviteOrPermitPanel("", i);
        }
        return true;
    }
}
