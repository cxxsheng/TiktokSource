package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import X.C1743720vMt;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import X.InterfaceC1710670uVa;
import X.InterfaceC1732500v4n;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMBigFontOptExp;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InvalidCoverCellUI extends StubCellUI<InvalidCoverState> implements InterfaceC1702450uIK {
    public final List<View> mContentView = new ArrayList();
    public View mInvalidGradualTarget;
    public View mNormalGradualTarget;
    public RecyclerViewGradualItemLayout mRecyclerViewGradualItemLayout;
    public DmtTextView mSubText;
    public DmtTextView mTitleText;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k_3_res_0x7f0a4c5c;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1a7b;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.k_p_res_0x7f0a4c9e, true, false, 4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        RecyclerViewGradualItemLayout recyclerViewGradualItemLayout;
        ConstraintLayout constraintLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.rl5);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RecyclerViewGradualItemLayout) {
            recyclerViewGradualItemLayout = (RecyclerViewGradualItemLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            recyclerViewGradualItemLayout = null;
        }
        this.mRecyclerViewGradualItemLayout = recyclerViewGradualItemLayout;
        this.mInvalidGradualTarget = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.k_p_res_0x7f0a4c9e);
        this.mTitleText = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.k_r_res_0x7f0a4ca0);
        this.mSubText = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.k_q_res_0x7f0a4c9f);
        if (ABIMBigFontOptExp.LIZ()) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZ = C1743720vMt.LIZ(0, context, true);
            DmtTextView dmtTextView = this.mTitleText;
            if (dmtTextView != null) {
                dmtTextView.setMaxWidth(iLIZ);
            }
            DmtTextView dmtTextView2 = this.mSubText;
            if (dmtTextView2 != null) {
                dmtTextView2.setMaxWidth(iLIZ);
            }
            View mMyView = getMMyView();
            if ((mMyView instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) mMyView) != null) {
                constraintLayout.setMaxWidth(iLIZ);
            }
        }
        initInvalidVideoViewStyle(getMHolderContext().getContext());
        List<InterfaceC1710670uVa<? extends C05I4>> listLJ = getMHolderContext().LJ();
        if (listLJ != null) {
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                InterfaceC1710670uVa interfaceC1710670uVa = (InterfaceC1710670uVa) it.next();
                if (interfaceC1710670uVa instanceof InterfaceC1732500v4n) {
                    this.mContentView.add(((InterfaceC1732500v4n) interfaceC1710670uVa).getValidContent());
                }
            }
        }
    }

    private final void initInvalidVideoViewStyle(Context context) {
        DmtTextView dmtTextView = this.mSubText;
        if (dmtTextView != null) {
            dmtTextView.setTextSize(2, 14.0f);
        }
        DmtTextView dmtTextView2 = this.mSubText;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060187));
        }
        DmtTextView dmtTextView3 = this.mTitleText;
        if (dmtTextView3 != null) {
            dmtTextView3.setTypeface(Typeface.defaultFromStyle(0));
        }
        DmtTextView dmtTextView4 = this.mTitleText;
        if (dmtTextView4 != null) {
            dmtTextView4.setTextSize(2, 17.0f);
        }
        DmtTextView dmtTextView5 = this.mTitleText;
        if (dmtTextView5 != null) {
            dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((InvalidCoverState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(InvalidCoverState state, int i, List<? extends Object> payloads) {
        RecyclerViewGradualItemLayout recyclerViewGradualItemLayout;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getContentValid()) {
            getMMyView().setVisibility(8);
            if (state.getNeedBorder() && (recyclerViewGradualItemLayout = this.mRecyclerViewGradualItemLayout) != null) {
                recyclerViewGradualItemLayout.setForeground(ContextCompat.getDrawable(getMHolderContext().getContext(), R.drawable.im_leave_msg_bg));
            }
            Iterator<T> it = this.mContentView.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(0);
            }
            return;
        }
        inflate();
        RecyclerViewGradualItemLayout recyclerViewGradualItemLayout2 = this.mRecyclerViewGradualItemLayout;
        if (recyclerViewGradualItemLayout2 != null) {
            recyclerViewGradualItemLayout2.setForeground(null);
        }
        getMMyView().setVisibility(0);
        Iterator<T> it2 = this.mContentView.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setVisibility(8);
        }
        if (state.getTitleText().length() == 0) {
            DmtTextView dmtTextView = this.mTitleText;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
        } else {
            DmtTextView dmtTextView2 = this.mTitleText;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.mTitleText;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(state.getTitleText());
            }
        }
        if (state.getSubText().length() == 0) {
            DmtTextView dmtTextView4 = this.mSubText;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(8);
            }
        } else {
            DmtTextView dmtTextView5 = this.mSubText;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(0);
            }
            DmtTextView dmtTextView6 = this.mSubText;
            if (dmtTextView6 != null) {
                dmtTextView6.setText(state.getSubText());
            }
        }
        View view = this.mInvalidGradualTarget;
        if (view != null) {
            view.setBackgroundResource(state.getBackgroundRes());
        }
        state.getWidth();
    }
}
