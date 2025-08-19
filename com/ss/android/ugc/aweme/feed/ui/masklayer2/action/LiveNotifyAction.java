package com.ss.android.ugc.aweme.feed.ui.masklayer2.action;

import X.InterfaceC944200aZL;
import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class LiveNotifyAction extends OptionAction {
    public final ActionsManager h;
    public long i;
    public final boolean j;

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.j) {
            this.h.LJJJLIIL(new ALambdaS908S0100000_24(this, 495));
        } else {
            LJ(this.i);
        }
    }

    public final void LJ(long j) {
        Room room;
        String ownerUserIdString;
        ActionsManager actionsManager = this.h;
        Context context = actionsManager.f;
        if (context != null && (room = actionsManager.o) != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
            if (iLiveService != null) {
                iLiveService.showNotificationSettingBottomDialog(context, j, ownerUserIdString, "long_press", new InterfaceC944200aZL() { // from class: X.0eRW
                    @Override // X.InterfaceC944200aZL
                    public final void onFailure() {
                    }

                    @Override // X.InterfaceC944200aZL
                    public final void onSuccess(String anchorId, long j2) {
                        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveNotifyAction(ActionsManager actionManager, long j, boolean z) {
        super(actionManager);
        Intrinsics.checkNotNullParameter(actionManager, "actionManager");
        this.h = actionManager;
        this.i = j;
        this.j = z;
    }
}
