package com.ss.android.ugc.aweme.feed.bottombar.operation;

import X.AbstractC550300LbN;
import X.C0LML;
import X.C14HE;
import X.C920003bv;
import X.InterfaceC550250LbI;
import X.InterfaceC550290LbM;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptFixANRAB;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentInputFragment;
import com.ss.android.ugc.aweme.experiment.CommentDisableBottomInputClickSetting;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.bottombar.InterceptTouchRelativeLayout;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class BottomInputComponentOperation extends BaseDetailBottomOperation {
    public final List<InterfaceC550290LbM> LJI;
    public InterceptTouchRelativeLayout LJII;
    public InterceptTouchRelativeLayout LJIIIIZZ;
    public C0LML LJIIIZ;
    public boolean LJIIJ;

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final AbstractC550300LbN LIZLLL() {
        return null;
    }

    @Override // X.C0LUY
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d0b19;
    }

    @Override // X.C0LUY
    public final String getTag() {
        return "BottomInputComponentOperation";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final void LJII() {
        super.LJII();
        C0LML c0lml = this.LJIIIZ;
        if (c0lml != null) {
            c0lml.LP(false);
        }
        this.LIZ.QQ(false);
    }

    public final void LJIIJJI() {
        InterceptTouchRelativeLayout interceptTouchRelativeLayout = this.LJII;
        if (interceptTouchRelativeLayout != null && interceptTouchRelativeLayout.getChildCount() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(interceptTouchRelativeLayout);
        }
        InterceptTouchRelativeLayout interceptTouchRelativeLayout2 = this.LJIIIIZZ;
        if (interceptTouchRelativeLayout2 != null && interceptTouchRelativeLayout2.getChildCount() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(interceptTouchRelativeLayout2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final List<AbstractC550300LbN> LJ() {
        CommentInputFragment commentInputFragment;
        Object next;
        FragmentManager childFragmentManager;
        Aweme value = this.LIZ.getViewModel().f.getValue();
        Iterator<T> it = this.LJI.iterator();
        while (true) {
            commentInputFragment = null;
            if (it.hasNext()) {
                next = it.next();
                InterfaceC550290LbM interfaceC550290LbM = (InterfaceC550290LbM) next;
                if (value != null && interfaceC550290LbM.LIZ(value, this.LIZ.LJJIL())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC550290LbM interfaceC550290LbM2 = (InterfaceC550290LbM) next;
        View view = this.LIZIZ;
        if (view == null) {
            return null;
        }
        this.LJII = (InterceptTouchRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wb9);
        this.LJIIIIZZ = (InterceptTouchRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wb__res_0x7f0a9277);
        List<AbstractC550300LbN> listLJIIJ = LJIIJ(view, interfaceC550290LbM2);
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wb8);
        Fragment fragment = this.LIZ.getFragment();
        if (fragment != null) {
            childFragmentManager = fragment.getChildFragmentManager();
        } else {
            childFragmentManager = null;
        }
        final CommentInputFragment commentInputFragmentLJLLI = commentServiceLLLL.LJLLI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, childFragmentManager, this.LIZ.getEnterFrom(true), this.LIZ.LJJIL().getPreviousPage(), this.LIZ.r2(), null, true, this.LIZ.LJJIL().getEnterMethodValue());
        if (commentInputFragmentLJLLI != null) {
            commentInputFragmentLJLLI.gN(!((ArrayList) listLJIIJ).isEmpty());
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LbL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    C0LML c0lml = commentInputFragmentLJLLI;
                    if (this.LJIIJ) {
                        str = "善语结善缘";
                    } else {
                        str = "";
                    }
                    c0lml.cb(str);
                }
            });
            commentInputFragment = commentInputFragmentLJLLI;
        }
        this.LJIIIZ = commentInputFragment;
        return listLJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final View LJI(ViewGroup container) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(container, "container");
        View viewLJI = super.LJI(container);
        if (viewLJI != null && (layoutParams = viewLJI.getLayoutParams()) != null) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Context context = container.getContext();
            c14he.getClass();
            layoutParams.height = C14HE.LJFF(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJI, layoutParams);
        }
        return viewLJI;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
    public final void onPageSelected(int i) {
        String str;
        View view = this.LIZIZ;
        if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f08174a);
        }
        GlobalApiKt.ifNotNull(this.LIZ.getViewModel().f.getValue(), this.LIZIZ, new ALambdaS589S0200000_13(this, new Ref.BooleanRef(), 5));
        C0LML c0lml = this.LJIIIZ;
        if (c0lml != null) {
            c0lml.gN(!r4.element);
            if (Boolean.valueOf(this.LJIIJ).booleanValue()) {
                str = "善语结善缘";
            } else {
                str = "";
            }
            c0lml.cb(str);
            c0lml.dg();
            c0lml.i3();
            c0lml.SN();
            c0lml.onPageSelected(i);
            c0lml.ON(false);
            c0lml.LP(true);
        }
        this.LIZ.QQ(true);
        super.onPageSelected(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BottomInputComponentOperation(List<? extends InterfaceC550290LbM> bottomInputSideViews, InterfaceC550250LbI managerContext) {
        super(managerContext);
        Intrinsics.checkNotNullParameter(bottomInputSideViews, "bottomInputSideViews");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.LJI = bottomInputSideViews;
    }

    public final List<AbstractC550300LbN> LJIIJ(View view, InterfaceC550290LbM interfaceC550290LbM) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ArrayList arrayList = new ArrayList();
        if (interfaceC550290LbM != null) {
            InterceptTouchRelativeLayout interceptTouchRelativeLayout = this.LJIIIIZZ;
            if ((interceptTouchRelativeLayout != null && interfaceC550290LbM.LJII() == Side.RIGHT) || (interceptTouchRelativeLayout = this.LJII) != null) {
                Object tag = interceptTouchRelativeLayout.getTag(interfaceC550290LbM.LJFF());
                if ((tag instanceof View) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = (View) tag) != null) {
                    if (interceptTouchRelativeLayout.getChildCount() == 0) {
                        interceptTouchRelativeLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                } else {
                    LJIIJJI();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), interfaceC550290LbM.LJFF(), interceptTouchRelativeLayout, false);
                    interceptTouchRelativeLayout.setTag(interfaceC550290LbM.LJFF(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    interceptTouchRelativeLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                if (((Boolean) BravoCommentDetailFeedInputOptFixANRAB.LIZ.getValue()).booleanValue()) {
                    AbstractC550300LbN abstractC550300LbNLJI = interfaceC550290LbM.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                    if (abstractC550300LbNLJI != null) {
                        arrayList.add(abstractC550300LbNLJI);
                    }
                    List<AbstractC550300LbN> listLIZJ = interfaceC550290LbM.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                    if (listLIZJ != null) {
                        arrayList.addAll(listLIZJ);
                    }
                } else {
                    AbstractC550300LbN abstractC550300LbNLJ = interfaceC550290LbM.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                    if (abstractC550300LbNLJ != null) {
                        arrayList.add(abstractC550300LbNLJ);
                    }
                    List<AbstractC550300LbN> listLIZIZ = interfaceC550290LbM.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                    if (listLIZIZ != null) {
                        arrayList.addAll(listLIZIZ);
                    }
                }
            }
            this.LJIIJ = interfaceC550290LbM.LIZLLL();
            return arrayList;
        }
        this.LJIIJ = false;
        LJIIJJI();
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
    public final void onPageScrolled(int i, float f, int i2) {
        boolean z;
        boolean z2;
        super.onPageScrolled(i, f, i2);
        if (((Boolean) CommentDisableBottomInputClickSetting.LIZ.getValue()).booleanValue()) {
            C0LML c0lml = this.LJIIIZ;
            boolean z3 = false;
            if (c0lml != null) {
                if (f == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c0lml.Db(z2);
            }
            InterceptTouchRelativeLayout interceptTouchRelativeLayout = this.LJIIIIZZ;
            if (interceptTouchRelativeLayout != null) {
                if (f == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                interceptTouchRelativeLayout.setRejectTouch(!z);
            }
            InterceptTouchRelativeLayout interceptTouchRelativeLayout2 = this.LJII;
            if (interceptTouchRelativeLayout2 != null) {
                if (f == 0.0f) {
                    z3 = true;
                }
                interceptTouchRelativeLayout2.setRejectTouch(!z3);
            }
        }
    }
}
