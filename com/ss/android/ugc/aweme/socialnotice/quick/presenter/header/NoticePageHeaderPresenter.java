package com.ss.android.ugc.aweme.socialnotice.quick.presenter.header;

import X.AnonymousClass1580;
import X.C158Z;
import X.C19448610wD;
import X.C205146158z;
import X.C2241141Cgv;
import X.C2241431ChO;
import X.C2241511ChW;
import X.C2241931CiC;
import X.C2282208q9;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS166S0100000_29;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.header.NoticePageHeaderVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.header.NoticeTopLeftStatusAVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class NoticePageHeaderPresenter extends BaseNoticePresenter<NoticePageHeaderVM> {
    public DuxImageView c;
    public DuxTextView d;
    public DmtStatusView e;
    public View f;
    public DuxTextView g;
    public DuxImageView h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final boolean U() {
        return true;
    }

    public final C2241931CiC X() {
        return (C2241931CiC) this.k.getValue();
    }

    public NoticePageHeaderPresenter() {
        super(NoticePageHeaderVM.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 536));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(868));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 535));
    }

    public final void Y() {
        C2241141Cgv c2241141Cgv;
        C2241931CiC c2241931CiCX;
        MutableLiveData mutableLiveData;
        C2241511ChW c2241511ChW;
        if (C205146158z.LIZIZ.shouldHideLeftMessageCountInNoticePage() || C2241431ChO.LIZ(this.b) == 65 || ((c2241141Cgv = this.b) != null && (c2241511ChW = c2241141Cgv.a) != null && c2241511ChW.LJI)) {
            DuxTextView duxTextView = this.d;
            if (duxTextView != null) {
                ViewExtensionsKt.makeGone(duxTextView);
                return;
            }
            return;
        }
        C158Z c158z = C158Z.LIZIZ;
        int iLJIILJJIL = c158z.LJIILJJIL();
        if (iLJIILJJIL > 0) {
            DuxTextView duxTextView2 = this.d;
            if (duxTextView2 != null) {
                C2241931CiC c2241931CiCX2 = X();
                if (c2241931CiCX2 != null && c2241931CiCX2.a && (c2241931CiCX = X()) != null && (mutableLiveData = c2241931CiCX.c) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                    duxTextView2.setVisibility(8);
                } else {
                    duxTextView2.setVisibility(0);
                }
                duxTextView2.setText(c158z.LJIJJLI(iLJIILJJIL));
            }
            DuxImageView duxImageView = this.c;
            if (duxImageView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("返回，");
                sb.append(c158z.LJIJJLI(iLJIILJJIL));
                sb.append("条未读信息");
                duxImageView.setContentDescription(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.d;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(8);
        }
        DuxImageView duxImageView2 = this.c;
        if (duxImageView2 == null) {
            return;
        }
        duxImageView2.setContentDescription("返回");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onColdLaunchPushClearUnreadEvent(AnonymousClass1580 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Y();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotificationIndicatorEvent(NotificationIndicator event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Y();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Y();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void V(C2241141Cgv nContext) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        T().cl1(getQContext().lifecycleOwner(), new AObjectS166S0100000_29(this, 208));
        NoticeTopLeftStatusAVM noticeTopLeftStatusAVM = (NoticeTopLeftStatusAVM) this.i.getValue();
        if (noticeTopLeftStatusAVM != null) {
            LifecycleOwner owner = getQContext().lifecycleOwner();
            AObjectS166S0100000_29 aObjectS166S0100000_29 = new AObjectS166S0100000_29(this, 209);
            Intrinsics.checkNotNullParameter(owner, "owner");
            ((LiveData) noticeTopLeftStatusAVM.e.getValue()).observe(owner, aObjectS166S0100000_29);
        }
        C2241931CiC c2241931CiCX = X();
        if (c2241931CiCX != null && (mutableLiveData = c2241931CiCX.c) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C2282208q9(new ALambdaS932S0100000_48(this, 441)));
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(C2241141Cgv nContext) {
        int i;
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        int i2 = 52;
        if (!C2241431ChO.LJI(this.b) && !SocialNoticeLargeFontOptExp.LIZ()) {
            i = 52;
        } else {
            i = 44;
        }
        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        DuxImageView duxImageView = (DuxImageView) getQuery().find(R.id.iv_back).viewNullable();
        this.c = duxImageView;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 330));
        }
        this.d = (DuxTextView) getQuery().find(R.id.y34).viewNullable();
        this.f = getQuery().find(R.id.sb5).viewNullable();
        DmtStatusView dmtStatusView = (DmtStatusView) getQuery().find(R.id.y1r).viewNullable();
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getQContext().context()));
        } else {
            dmtStatusView = null;
        }
        this.e = dmtStatusView;
        this.g = (DuxTextView) getQuery().find(R.id._2e4_res_0x7f0ab8d5).viewNullable();
        this.h = (DuxImageView) getQuery().find(R.id.m5c).viewNullable();
        if (NotificationDetailAdaptLargeFontExp.LIZ()) {
            if (SocialNoticeLargeFontOptExp.LIZ()) {
                C19448610wD.LIZIZ(this.c);
                C19448610wD.LIZJ(this.g, 15);
            } else {
                C19448610wD.LJ(this.c, 36, 44);
                C19448610wD.LIZJ(this.g, 12);
            }
            DuxTextView duxTextView = this.d;
            if (duxTextView != null) {
                duxTextView.setMinWidth(C19448610wD.LJFF(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                C19448610wD.LJ(duxTextView, -1, 20);
                C19448610wD.LIZJ(duxTextView, 15);
            }
            C19448610wD.LJ(this.h, 24, 24);
            if (!SocialNoticeLargeFontOptExp.LIZ()) {
                View view = getView();
                if (C2241431ChO.LJI(this.b) || SocialNoticeLargeFontOptExp.LIZ()) {
                    i2 = 44;
                }
                C19448610wD.LJ(view, -1, Integer.valueOf(i2));
            }
        }
    }
}
