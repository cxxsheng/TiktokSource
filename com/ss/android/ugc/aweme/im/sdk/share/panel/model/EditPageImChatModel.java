package com.ss.android.ugc.aweme.im.sdk.share.panel.model;

import X.C1081560e8t;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public final class EditPageImChatModel extends ShareChannelModel {
    public final Function2<LongPressPanelClickEvent, Bundle, Unit> u;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return ChannelKey.editPageImChat;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return EditPageImChatItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return new C1081560e8t(this.u);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f083365, R.drawable.__res_0x7f083365);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082aac, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1085200eEl LJIJJLI() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.LJIILLIIL()
            r3 = 0
            r1 = 1
            if (r0 == 0) goto L52
            X.10ZF r0 = r0.getXPlanService()
            if (r0 == 0) goto L52
            boolean r0 = r0.LIZIZ()
            if (r0 != r1) goto L52
            r0 = 1
        L19:
            java.lang.String r1 = ""
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            X.1Isj r0 = r0.LJJJJLL()
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.LIZLLL()
            if (r0 != 0) goto L50
        L2d:
            X.1HOC r0 = com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp.LIZ()
            java.lang.String r0 = r0.LIZ()
            java.lang.String r1 = com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp.LIZIZ(r1, r0)
            if (r1 == 0) goto L41
            int r0 = r1.length()
            if (r0 != 0) goto L42
        L41:
            r3 = 1
        L42:
            java.lang.String r2 = "default"
            if (r3 == 0) goto L54
            X.0eEl r0 = new X.0eEl
            r1 = 2131853561(0x7f1180f9, float:1.9340772E38)
            r0.<init>(r1, r2)
            return r0
        L4f:
            r0 = r1
        L50:
            r1 = r0
            goto L2d
        L52:
            r0 = 0
            goto L19
        L54:
            X.0eEl r0 = new X.0eEl
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.panel.model.EditPageImChatModel.LJIJJLI():X.0eEl");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EditPageImChatModel(Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> function2) {
        this.u = function2;
    }
}
