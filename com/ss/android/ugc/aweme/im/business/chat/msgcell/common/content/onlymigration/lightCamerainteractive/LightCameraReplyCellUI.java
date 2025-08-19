package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.lightCamerainteractive;

import X.C05I4;
import X.C0MFH;
import X.C1705000uMR;
import X.C1705400uN5;
import X.C1705410uN6;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LightCameraReplyCellUI extends AbsCellUI<LightCameraReplyState> implements InterfaceC1702450uIK {
    public EmojiContent content;
    public Message currentMessage;
    public C1705000uMR lightCameraReplyLayout;
    public SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.lau;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.k4v, false, true, 2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0uMU
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                Message message = LightCameraInteractiveHelper.LIZ;
                if (LightCameraInteractiveHelper.LJIIJ(this.a.currentMessage)) {
                    Message message2 = this.a.currentMessage;
                    if (message2 != null && message2.isSelf()) {
                        return;
                    }
                    String str = C1848800y6N.LIZ;
                    C1848800y6N.LJJJIL("click", "lite_emoji");
                    PlatformAbility.LIZIZ.getCamera().LJFF(this.a.currentMessage, view.getContext(), sessionInfo, "doing_what_reply");
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1691);
        this.lightCameraReplyLayout = new C1705000uMR(viewStub);
        return viewStub;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LightCameraReplyState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LightCameraReplyState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMessage = state.getMessage();
        this.sessionInfo = state.getSessionInfo();
        Message message = this.currentMessage;
        if (message == null) {
            return;
        }
        boolean z = true;
        if (!message.isSelf()) {
            Message message2 = LightCameraInteractiveHelper.LIZ;
            if (!LightCameraInteractiveHelper.LJIIIZ(this.currentMessage)) {
                C1705000uMR c1705000uMR = this.lightCameraReplyLayout;
                C1705000uMR c1705000uMR2 = this.lightCameraReplyLayout;
                if (c1705000uMR2 != null) {
                    c1705000uMR2.setVisibility(0);
                }
                C1705000uMR c1705000uMR3 = this.lightCameraReplyLayout;
                if (c1705000uMR3 != null) {
                    CellInteract cellInteractLIZ = getMHolderContext().LIZ();
                    if (cellInteractLIZ == null || !cellInteractLIZ.isWallpaperFinalSet()) {
                        z = false;
                    }
                    c1705000uMR3.LIZJ(z);
                }
                C1705410uN6.LIZ(new C1705400uN5(6, message, this.content, this.sessionInfo));
                return;
            }
        }
        C1705000uMR c1705000uMR4 = this.lightCameraReplyLayout;
        if (c1705000uMR4 == null) {
            return;
        }
        c1705000uMR4.setVisibility(8);
    }
}
