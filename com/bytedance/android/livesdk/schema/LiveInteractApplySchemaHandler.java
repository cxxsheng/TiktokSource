package com.bytedance.android.livesdk.schema;

import X.C0C7H;
import X.C0CFA;
import X.C314120CCx;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.LiveInteractApplySchemeModel;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes52.dex */
public final class LiveInteractApplySchemaHandler implements IBaseSchemaHandler<LiveInteractApplySchemeModel> {
    public static final C0CFA Companion = new Object() { // from class: X.0CFA
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri == null || (host = uri.getHost()) == null || !host.equals("webcast_interaction_apply")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, LiveInteractApplySchemeModel liveInteractApplySchemeModel) {
        String string;
        Integer num;
        int iIntValue;
        Uri uri;
        if (liveInteractApplySchemeModel == null || (uri = liveInteractApplySchemeModel.getUri()) == null || (string = uri.toString()) == null) {
            string = "null";
        }
        ALogger.i("LiveInteractApplySchemaHandler", string);
        RxBus rxBusLIZJ = RxBus.LIZJ();
        if (rxBusLIZJ != null) {
            rxBusLIZJ.LIZ(new C314120CCx(CollectionsKt__CollectionsJVMKt.listOf("30000001"), true));
        }
        if (liveInteractApplySchemeModel != null && liveInteractApplySchemeModel.getUri() != null) {
            Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
            if ((num2 != null && num2.intValue() == 1) || ((num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 2)) {
                ALogger.i("LiveInteractApplySchemaHandler", "in wating,no apply");
            } else {
                Integer applyType = liveInteractApplySchemeModel.getApplyType();
                int value = LinkApplyType.PREPARE_APPLY.getValue();
                String str = "associated_apply";
                if (applyType != null && applyType.intValue() == value) {
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService != null) {
                        iInteractService.prepareApply("associated_apply");
                        return true;
                    }
                } else {
                    IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService2 != null) {
                        String applySource = liveInteractApplySchemeModel.getApplySource();
                        if (applySource != null) {
                            str = applySource;
                        }
                        Integer applyType2 = liveInteractApplySchemeModel.getApplyType();
                        if (applyType2 != null) {
                            iIntValue = applyType2.intValue();
                        } else {
                            iIntValue = 256;
                        }
                        iInteractService2.apply(115, str, iIntValue);
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
