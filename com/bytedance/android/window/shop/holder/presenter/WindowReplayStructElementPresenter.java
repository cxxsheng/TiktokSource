package com.bytedance.android.window.shop.holder.presenter;

import X.C0O47;
import X.C605410Ni4;
import X.C606080Nj9;
import X.C608240Nmd;
import X.C608860Nnd;
import X.C608970Nno;
import X.InterfaceC609470Noc;
import Y.ACListenerS15S0300000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.event.WindowTabCommonEvent;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowReplayStructElementPresenter extends C0O47<C608970Nno> implements InterfaceC609470Noc {
    public final Fragment a;
    public final int b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public C608860Nnd f;
    public C608970Nno g;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.f = null;
    }

    public final BaseWindowTabViewModel U() {
        return (BaseWindowTabViewModel) this.d.getValue();
    }

    @Override // X.InterfaceC609470Noc
    public final void LJJIIZI() {
        C608970Nno c608970Nno;
        C606080Nj9 c606080Nj9;
        if (this.f != null && (c608970Nno = this.g) != null && (c606080Nj9 = c608970Nno.C) != null) {
            C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
            Integer num = (Integer) c606080Nj9.LIZ(C608240Nmd.LJJIII);
            if (num != null) {
                int iIntValue = num.intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("a1.b7635.c68164.d15552_i");
                sb.append(iIntValue);
                V("to_watch_explain_show", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.C0O47
    public final void T(QModel qModel) {
        C608860Nnd c608860Nnd;
        C608970Nno c608970Nno = (C608970Nno) qModel;
        if (c608970Nno != null) {
            c608860Nnd = c608970Nno.S;
        } else {
            c608860Nnd = null;
        }
        this.f = c608860Nnd;
        this.g = c608970Nno;
        if (c608860Nnd == null) {
            View view = (View) this.c.getValue();
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = (View) this.c.getValue();
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = (View) this.c.getValue();
        if (view3 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS15S0300000_14(c608970Nno, this, c608860Nnd, 0));
    }

    public WindowReplayStructElementPresenter(Fragment fragment, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = i;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1045));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 618));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 617));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(String str, String str2) {
        ECWindowViewModel eCWindowViewModel = (ECWindowViewModel) this.e.getValue();
        if (eCWindowViewModel != null && this.f != null) {
            WindowTabCommonEvent windowTabCommonEvent = new WindowTabCommonEvent(str, this.b);
            windowTabCommonEvent.with(eCWindowViewModel.f7344O, U().j.getValue());
            windowTabCommonEvent.appendParam("tab_name", U().f);
            windowTabCommonEvent.appendParam("tab_name_second", U().g);
            windowTabCommonEvent.appendParam("ecom_entrance_form_second", U().g);
            windowTabCommonEvent.appendParam("ecom_entrance_form", U().f);
            windowTabCommonEvent.post(PageFinder.via(this.a), str2);
        }
    }
}
