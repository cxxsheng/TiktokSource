package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm;

import X.AbstractC1071590dso;
import X.C1048150dH0;
import X.C1069460dpN;
import X.C1071660dsv;
import X.C506580Jn3;
import X.InterfaceC1068150dnG;
import Y.ACListenerS37S0200000_24;
import Y.AObjectS80S0200000_24;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class CmtBtnPresenter extends AbstractC1071590dso {
    public View i;
    public DuxTextView j;
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1069460dpN.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 34), null);
    public final OwnerViewModelLazy l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 33), null);

    public final C1071660dsv LJJJJ() {
        return (C1071660dsv) this.l.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        View viewLJJII = LJJII(R.id.pfk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJII, new ACListenerS37S0200000_24(this, viewLJJII, 1));
        this.i = viewLJJII;
        this.j = (DuxTextView) LJJII(R.id._1y6_res_0x7f0ab5b5);
    }

    public final int LJJJJI() {
        int height;
        View viewRootView = LJJIJIIJI().rootView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.a06);
        int height2 = 0;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        } else {
            height = 0;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.hte);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            height2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight();
        }
        return -(height - height2);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        long commentCount;
        Aweme awemeLJJJI = LJJJI();
        AwemeStatistics statistics = awemeLJJJI.getStatistics();
        if (statistics != null) {
            commentCount = statistics.getCommentCount();
        } else {
            commentCount = 0;
        }
        LJJJJIZL(commentCount);
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LIZJ(getOwner(), new AObjectS80S0200000_24(awemeLJJJI, this, 2));
        LJJJJ().E.LJI(getOwner(), new ALambdaS908S0100000_24(this, 24), new C506580Jn3(new ALambdaS908S0100000_24(this, 25)));
    }

    public final void LJJJJIZL(long j) {
        DuxTextView duxTextView = this.j;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
            duxTextView = null;
        }
        duxTextView.setText(CommonUtilsKt.LJFF(Long.valueOf(j), new ALambdaS855S0100000_24(this, 35)));
        View view = this.i;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vClick");
            view = null;
        }
        Context context = getContext();
        Object[] objArr = new Object[1];
        DuxTextView duxTextView3 = this.j;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
        } else {
            duxTextView2 = duxTextView3;
        }
        objArr[0] = duxTextView2.getText();
        view.setContentDescription(context.getString(R.string.__res_0x7f11162d, objArr));
    }
}
