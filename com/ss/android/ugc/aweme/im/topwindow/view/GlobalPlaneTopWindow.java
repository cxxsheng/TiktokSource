package com.ss.android.ugc.aweme.im.topwindow.view;

import X.C0XNL;
import X.C1859600yNn;
import X.C1859610yNo;
import X.C1860730yPc;
import X.C1860790yPi;
import X.C1861570yQy;
import X.C1861580yQz;
import X.C1861600yR1;
import X.C1861890yRU;
import X.C1863320yTn;
import X.C1IJ9;
import X.C2234501CQz;
import X.C522410KUa;
import X.InterfaceC1861810yRM;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class GlobalPlaneTopWindow extends BaseTopWindow {
    public C1861600yR1 A;
    public final List<C1860790yPi> B;
    public C1860730yPc y;
    public C1861570yQy z;

    public final List<C1860790yPi> getDataList() {
        return this.B;
    }

    @Override // com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow
    public final void LJIIL() {
        IMLog.LIZIZ("ImPlane", "onAppInForeground");
    }

    @Override // com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (C1861890yRU.LJ(getEnterFrom()) > 0) {
            C1861580yQz.LIZ.LIZIZ(getEnterFrom(), String.valueOf(((ArrayList) this.B).size()), "switch_account", getDuration(), C1861890yRU.LIZLLL(this.B));
        }
        super.onDetachedFromWindow();
        C1861570yQy c1861570yQy = this.z;
        if (c1861570yQy != null) {
            c1861570yQy.LIZJ.Zk1().removeObserver(c1861570yQy.LIZLLL);
            c1861570yQy.LIZJ.Yk1();
        }
        this.z = null;
    }

    @Override // com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow, X.InterfaceC2183761ARv
    public final void onPause() {
        InterfaceC1861810yRM ability;
        super.onPause();
        if (C1861890yRU.LJ(getEnterFrom()) > 0 && (ability = getAbility()) != null && ability.isShowing()) {
            C1861580yQz c1861580yQz = C1861580yQz.LIZ;
            String enterFrom = getEnterFrom();
            String chatCellCnt = String.valueOf(((ArrayList) this.B).size());
            String duration = getDuration();
            String noticeList = C1861890yRU.LIZLLL(this.B);
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(chatCellCnt, "chatCellCnt");
            Intrinsics.checkNotNullParameter(duration, "duration");
            Intrinsics.checkNotNullParameter(noticeList, "noticeList");
            C1861580yQz.LIZJ(c1861580yQz, enterFrom, "leave", chatCellCnt, noticeList, null, null, null, duration, null, 368);
        }
        setPrepareOpenTime(0L);
        setOpenFinishedTime(0L);
        GlobalPlaneTopWindowManager.i.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow
    public final void LJIILIIL(List<C1860790yPi> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.B).clear();
        ((ArrayList) this.B).addAll(list);
        NoticeSessionUtilsKt.LIZJ("GlobalPlaneTopWindow_onDataChanged", new ALambdaS561S0200000_36((List) list, (List<C1860790yPi>) this, (GlobalPlaneTopWindow) 157), true);
    }

    @Override // com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.topwindow.v.GlobalPlaneTopWindow", "com_ss_android_ugc_aweme_im_topwindow_view_GlobalPlaneTopWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow, X.InterfaceC2183761ARv
    public final void LIZIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        super.LIZIZ(from);
        if (C1861890yRU.LJ(getEnterFrom()) > 0) {
            C1861580yQz.LIZ.LIZIZ(getEnterFrom(), String.valueOf(((ArrayList) this.B).size()), C1863320yTn.LIZ(from), getDuration(), C1861890yRU.LIZLLL(this.B));
        }
        setCurrentShowType("");
        setFromTabId("");
        setPrepareOpenTime(0L);
        setOpenFinishedTime(0L);
        GlobalPlaneTopWindowManager.i.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow, X.InterfaceC2183761ARv
    public final void onShow(String from) {
        int iLIZIZ;
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(from, "from");
        super.onShow(from);
        C1861580yQz c1861580yQz = C1861580yQz.LIZ;
        String enterFrom = getEnterFrom();
        String chatCellCnt = String.valueOf(((ArrayList) this.B).size());
        String showType = getCurrentShowType();
        String skylightProcessDuration = getSkylightProcessDuration();
        String noticeList = C1861890yRU.LIZLLL(this.B);
        String previousTab = getFromTabId();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(chatCellCnt, "chatCellCnt");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(skylightProcessDuration, "skylightProcessDuration");
        Intrinsics.checkNotNullParameter(noticeList, "noticeList");
        Intrinsics.checkNotNullParameter(previousTab, "previousTab");
        C1861580yQz.LIZJ(c1861580yQz, enterFrom, "show", chatCellCnt, noticeList, showType, previousTab, null, null, skylightProcessDuration, 192);
        String enterFrom2 = getEnterFrom();
        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
        List<C1860790yPi> value = GlobalPlaneTopWindowManager.c.getValue();
        if (value != null) {
            int i = -1;
            for (C1860790yPi c1860790yPi : value) {
                i++;
                String str = c1860790yPi.LJIILIIL.get("relation_tag");
                if (str != null) {
                    iLIZIZ = C522410KUa.LIZIZ(-1, str);
                } else {
                    iLIZIZ = -1;
                }
                String str2 = c1860790yPi.LJIILIIL.get("chat_type");
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = c1860790yPi.LJIILIIL.get("to_relation_tag");
                if (str3 == null) {
                    str3 = "";
                }
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("enter_from", C1863320yTn.LIZIZ(enterFrom2)));
                String str4 = c1860790yPi.LIZIZ;
                String str5 = c1860790yPi.LIZ;
                UnreadState unreadState = c1860790yPi.LJIIIIZZ;
                if (unreadState != null) {
                    iLIZLLL = unreadState.LIZLLL();
                } else {
                    iLIZLLL = 0;
                }
                C1859610yNo.LIZIZ(new C1859600yNn(str4, iLIZIZ, i, str2, str5, iLIZLLL, "chat", false, str3, "", 2, 0, "skylight_click", "", mapMutableMapOf, (String) null, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP));
            }
        }
        C1861580yQz.LIZ("", getEnterFrom(), from, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalPlaneTopWindow(Context context) {
        View viewLIZIZ;
        RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxImageView duxImageView;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setWillNotDraw(false);
        this.B = new ArrayList();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (this.r) {
            viewLIZIZ = C2234501CQz.LIZIZ(context2, R.layout.__res_0x7f0d186f, this, true, -1);
        } else {
            viewLIZIZ = C2234501CQz.LIZIZ(context2, R.layout.__res_0x7f0d186e, this, true, -1);
        }
        if (viewLIZIZ != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._02f_res_0x7f0aaff3);
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            C1860730yPc c1860730yPc = new C1860730yPc(context3);
            this.y = c1860730yPc;
            recyclerView.setAdapter(c1860730yPc);
            final Context context4 = getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(context4) { // from class: com.ss.android.ugc.aweme.im.topwindow.view.GlobalPlaneTopWindow$initView$1$layoutManager$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            });
            C1860730yPc c1860730yPc2 = this.y;
            if (c1860730yPc2 != null) {
                Context owner = getContext();
                Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                String enterFrom = getEnterFrom();
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                c1860730yPc2.b = recyclerView;
                c1860730yPc2.c = enterFrom;
            }
        }
        if (viewLIZIZ != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.e4h);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        setForegroundView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (viewLIZIZ != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.yj4);
        } else {
            duxTextView = null;
        }
        setSlideTextUp(duxTextView);
        if (viewLIZIZ != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.yj3);
        } else {
            duxTextView2 = null;
        }
        setSlideTextDown(duxTextView2);
        if (viewLIZIZ != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.a38);
        } else {
            duxImageView = null;
        }
        setArrowDownImgTop(duxImageView);
        setArrowDownImgDown(viewLIZIZ != null ? (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.a37) : null);
        if (viewLIZIZ != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._006_res_0x7f0aafbe);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                IMViewExtKt.setTopMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext()));
            }
            if (viewLIZIZ != null) {
                viewLIZIZ.setBackgroundColor(0);
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.j, "alpha", 0.5f, 0.2f, 0.5f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(800L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.k, "alpha", 0.2f, 0.5f, 0.2f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat2.setStartDelay(200L);
        objectAnimatorOfFloat2.setDuration(800L);
        this.x.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.x.setInterpolator(new LinearInterpolator());
        TimonTransmit.android_animation_Animator_addListener(this.x, new AnimatorListenerAdapter() { // from class: X.0yR2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1861810yRM ability = this.getAbility();
                if (ability != null && ability.isShowing()) {
                    this.getArrowDownAnimatorSet().start();
                }
            }
        });
        Context context5 = getContext();
        Intrinsics.checkNotNull(context5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1861570yQy c1861570yQy = new C1861570yQy((FragmentActivity) context5, new ALambdaS867S0100000_36(this, 818));
        this.z = c1861570yQy;
        c1861570yQy.LIZJ.Zk1().observe(c1861570yQy.LIZ, c1861570yQy.LIZLLL);
        NextLiveData<Integer> nextLiveDataZk1 = c1861570yQy.LIZJ.Zk1();
        Integer value = c1861570yQy.LIZJ.Zk1().getValue();
        nextLiveDataZk1.postValue(Integer.valueOf((value != null ? value.intValue() : 0) + 1));
        Context context6 = getContext();
        Intrinsics.checkNotNull(context6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1861600yR1 c1861600yR1 = new C1861600yR1((FragmentActivity) context6, new ALambdaS867S0100000_36(this, 819));
        this.A = c1861600yR1;
        c1861600yR1.LIZJ.k.observe(c1861600yR1.LIZ, c1861600yR1.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow
    public final void LJIIJJI(final String closeType, final boolean z) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideWindow, withAnima = ");
        sb.append(z);
        IMLog.LIZIZ("ImPlane", StringBuilderCache.release(sb));
        NoticeSessionUtilsKt.runOnMain(this, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.topwindow.view.GlobalPlaneTopWindow$hideWindow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (z) {
                    InterfaceC1861810yRM ability = this.getAbility();
                    if (ability != null) {
                        ability.hide(closeType);
                    }
                } else {
                    C1IJ9 container = this.getContainer();
                    if (container != null) {
                        container.hide(closeType);
                    }
                }
                GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
                GlobalPlaneTopWindowManager.b.clear();
                GlobalPlaneTopWindowManager.c.setValue(CollectionsKt__CollectionsKt.emptyList());
                GlobalPlaneTopWindowManager.f = false;
                GlobalPlaneTopWindowManager.g = false;
                return Unit.INSTANCE;
            }
        });
    }
}
