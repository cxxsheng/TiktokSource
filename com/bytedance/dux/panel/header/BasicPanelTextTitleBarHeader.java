package com.bytedance.dux.panel.header;

import X.C840170Wqq;
import android.content.Context;
import android.view.View;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BasicPanelTextTitleBarHeader extends BasicPanelHeader {
    public final DuxTextTitleBar LJII;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        return this.LJII;
    }

    public final DuxTextTitleBar getTitleBar() {
        return this.LJII;
    }

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final String LIZJ() {
        return this.LJII.getTitleView().getText().toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicPanelTextTitleBarHeader(Context context) {
        super(context, false, false, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        DuxTextTitleBar duxTextTitleBar = new DuxTextTitleBar(context, null, Boolean.TRUE);
        this.LJII = duxTextTitleBar;
        C840170Wqq.LIZ(duxTextTitleBar, context, false, AFLambdaS378S0000000_20.get$arr$(27));
        if (this.LIZLLL && !duxTextTitleBar.c) {
            duxTextTitleBar.c = true;
            duxTextTitleBar.LJFF();
        }
    }
}
