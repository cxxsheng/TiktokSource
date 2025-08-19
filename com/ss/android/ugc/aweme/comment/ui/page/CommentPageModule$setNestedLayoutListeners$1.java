package com.ss.android.ugc.aweme.comment.ui.page;

import X.C1053000dOp;
import X.InterfaceC1057080dVP;
import X.InterfaceC1057540dW9;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class CommentPageModule$setNestedLayoutListeners$1 implements InterfaceC1057540dW9 {
    public final /* synthetic */ CommentPageModule LIZ;

    @Override // X.InterfaceC1057540dW9
    public final void onHide() {
        InterfaceC1057080dVP interfaceC1057080dVPLJJIIJZLJL = this.LIZ.LJJIIJZLJL();
        if (interfaceC1057080dVPLJJIIJZLJL != null && interfaceC1057080dVPLJJIIJZLJL.IW0(new ALambdaS855S0100000_24(this, 378))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHide delay start:");
            sb.append(System.currentTimeMillis());
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            return;
        }
        View view = this.LIZ.f;
        if (view != null) {
            view.setClickable(false);
            view.setFocusable(false);
        }
        InterfaceC1057080dVP interfaceC1057080dVPLJJIIJZLJL2 = this.LIZ.LJJIIJZLJL();
        if (interfaceC1057080dVPLJJIIJZLJL2 != null) {
            interfaceC1057080dVPLJJIIJZLJL2.onHide();
        }
    }

    public CommentPageModule$setNestedLayoutListeners$1(CommentPageModule commentPageModule) {
        this.LIZ = commentPageModule;
    }
}
