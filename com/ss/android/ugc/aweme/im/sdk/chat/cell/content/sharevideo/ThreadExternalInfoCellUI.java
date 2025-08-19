package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharevideo;

import X.C05I4;
import X.C1703060uJJ;
import X.C1703070uJK;
import X.C1710020uUX;
import X.C1743720vMt;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.ThreadInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ThreadExternalInfoView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadExternalInfoCellUI extends AbsCellUI<ThreadExternalInfoState> implements InterfaceC1702450uIK {
    public ThreadExternalInfoView threadMsgLayout;
    public ViewStub viewStub;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._0g__res_0x7f0aac8d;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ThreadExternalInfoView threadExternalInfoView = this.threadMsgLayout;
        if (threadExternalInfoView != null) {
            threadExternalInfoView.LJFF();
        }
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.wi__res_0x7f0a9390, false, false, 6);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ThreadExternalInfoView threadExternalInfoView = this.threadMsgLayout;
        if (threadExternalInfoView != null) {
            threadExternalInfoView.LJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ThreadExternalInfoView threadExternalInfoView = this.threadMsgLayout;
        if (threadExternalInfoView != null) {
            threadExternalInfoView.r = false;
            ThreadInfoServiceLogic threadInfoServiceLogicLJ = threadExternalInfoView.LJ();
            if (threadInfoServiceLogicLJ != null) {
                C1710020uUX o = threadExternalInfoView.f10664t;
                Intrinsics.checkNotNullParameter(o, "o");
                threadInfoServiceLogicLJ.h.remove(o);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.viewStub = viewStub;
        if (ImThreadConfigsSetting.LIZ()) {
            i = R.layout.__res_0x7f0d1baa;
        } else {
            i = R.layout.__res_0x7f0d1ba9;
        }
        viewStub.setLayoutResource(i);
        ViewStub viewStub2 = this.viewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStub");
            return null;
        }
        return viewStub2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ThreadExternalInfoState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ThreadExternalInfoState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        ViewStub viewStub = null;
        if (this.threadMsgLayout == null) {
            ViewStub viewStub2 = this.viewStub;
            if (viewStub2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewStub");
                viewStub2 = null;
            }
            this.threadMsgLayout = new ThreadExternalInfoView(viewStub2);
        }
        ViewStub viewStub3 = this.viewStub;
        if (viewStub3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStub");
            viewStub3 = null;
        }
        ViewGroup.LayoutParams layoutParams = viewStub3.getLayoutParams();
        boolean z = false;
        layoutParams.width = C1743720vMt.LIZ(0, getMHolderContext().getContext(), true);
        ViewStub viewStub4 = this.viewStub;
        if (viewStub4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStub");
        } else {
            viewStub = viewStub4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, layoutParams);
        Message msg = state.getMsg();
        if (msg != null && msg.isSelf()) {
            z = true;
        }
        C1703060uJJ c1703060uJJ = new C1703060uJJ();
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1703060uJJ.LIZ(context, z);
        c1703060uJJ.LIZ.LJFF = true;
        boolean zIsWallpaperFinalSet = state.isWallpaperFinalSet();
        C1703070uJK c1703070uJK = c1703060uJJ.LIZ;
        c1703070uJK.LJI = zIsWallpaperFinalSet;
        ThreadExternalInfoView threadExternalInfoView = this.threadMsgLayout;
        if (threadExternalInfoView != null) {
            threadExternalInfoView.LIZJ(state.getMsg(), c1703070uJK);
        }
    }
}
