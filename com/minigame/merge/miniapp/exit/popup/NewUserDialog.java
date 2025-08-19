package com.minigame.merge.miniapp.exit.popup;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NewUserDialog extends RecommendGameDialog {
    public final BdpAppContext bdpContext;
    public final int exitType;

    @Override // com.minigame.merge.miniapp.exit.popup.RecommendGameDialog
    public String getEventName() {
        return "newusr";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewUserDialog(BdpAppContext bdpContext, int i) {
        super(bdpContext, i);
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        this.bdpContext = bdpContext;
        this.exitType = i;
    }
}
