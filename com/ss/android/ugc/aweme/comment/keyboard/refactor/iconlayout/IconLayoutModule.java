package com.ss.android.ugc.aweme.comment.keyboard.refactor.iconlayout;

import X.C0X0P;
import X.C1041280d5v;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1058750dY6;
import X.C1059490dZI;
import X.C1059510dZK;
import X.C1059530dZM;
import X.InterfaceC1049390dJ0;
import X.RunnableC1059460dZF;
import Y.ACListenerS57S0100000_20;
import Y.AObjectS162S0100000_24;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.ToolsAudioIconEntity;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.iconlayout.IconLayoutModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.image.ImageIconEntity;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.experiment.CommentAddGroupOptExp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes18.dex */
public final class IconLayoutModule extends BaseCmtInputModule<C1059530dZM, C1059490dZI> implements InterfaceC1049390dJ0 {

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f8987m;
    public LinearLayout n;
    public View o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public DuxPopover f8988t;
    public final Map<String, C0X0P> u;
    public final RunnableC1059460dZF v;
    public final C1059510dZK w;

    @Override // X.InterfaceC1049390dJ0
    public final ViewGroup sB0() {
        return this.f8987m;
    }

    @Override // X.InterfaceC1049390dJ0
    public final View T4() {
        C0X0P c0x0p;
        View view = this.d;
        if (view == null || (c0x0p = this.u.get("image")) == null) {
            return null;
        }
        return c0x0p.LIZLLL(view, this.e);
    }

    @Override // X.InterfaceC1049390dJ0
    public final FadeImageView Tk() {
        View viewLIZLLL;
        C0X0P c0x0p;
        View view = this.d;
        if (view != null && (c0x0p = this.u.get("emoji")) != null) {
            viewLIZLLL = c0x0p.LIZLLL(view, this.e);
        } else {
            viewLIZLLL = null;
        }
        if (!(viewLIZLLL instanceof FadeImageView)) {
            return null;
        }
        return (FadeImageView) viewLIZLLL;
    }

    @Override // X.InterfaceC1049390dJ0
    public final FadeImageView gr() {
        View viewLIZLLL;
        C0X0P c0x0p;
        View view = this.d;
        if (view != null && (c0x0p = this.u.get("multi")) != null) {
            viewLIZLLL = c0x0p.LIZLLL(view, this.e);
        } else {
            viewLIZLLL = null;
        }
        if (!(viewLIZLLL instanceof FadeImageView)) {
            return null;
        }
        return (FadeImageView) viewLIZLLL;
    }

    @Override // X.InterfaceC1049390dJ0
    public final FadeImageView iJ() {
        View viewLIZLLL;
        C0X0P c0x0p;
        View view = this.d;
        if (view != null && (c0x0p = this.u.get("shoot")) != null) {
            viewLIZLLL = c0x0p.LIZLLL(view, this.e);
        } else {
            viewLIZLLL = null;
        }
        if (!(viewLIZLLL instanceof FadeImageView)) {
            return null;
        }
        return (FadeImageView) viewLIZLLL;
    }

    @Override // X.InterfaceC1049390dJ0
    public final FadeImageView pE() {
        View viewLIZLLL;
        C0X0P c0x0p;
        View view = this.d;
        if (view != null && (c0x0p = this.u.get("at")) != null) {
            viewLIZLLL = c0x0p.LIZLLL(view, this.e);
        } else {
            viewLIZLLL = null;
        }
        if (!(viewLIZLLL instanceof FadeImageView)) {
            return null;
        }
        return (FadeImageView) viewLIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cb  */
    @Override // X.InterfaceC1049390dJ0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void So() {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.iconlayout.IconLayoutModule.So():void");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        int i;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.f8987m = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kbc);
        this.n = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.k0p);
        LinearLayout linearLayout = this.f8987m;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.n;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zty);
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.iconlayout.IconLayoutModule$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1059530dZM) obj).LIZ;
            }
        }, new IconLayoutModule$initView$2(this, null));
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.iconlayout.IconLayoutModule$initView$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1059530dZM) obj).LIZIZ;
            }
        }, new IconLayoutModule$initView$4(this, null));
        if (C1041280d5v.LIZLLL(this.e.g)) {
            i = R.color.__res_0x7f06008e;
        } else {
            i = R.color.LineReverse2;
        }
        View view = this.o;
        if (view != null) {
            C1055690dTA c1055690dTA = this.e;
            view.setBackgroundColor(CommentColorUtil.LIZ(c1055690dTA.b, i, c1055690dTA.g));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0dZF] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0dZK] */
    public IconLayoutModule(C1055690dTA inputContext, C1059490dZI viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.u = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("at", new C0X0P() { // from class: X.0dIP
            @Override // X.C0X0Q
            public final int LIZIZ() {
                return R.drawable.__res_0x7f082b14;
            }

            @Override // X.C0X0Q
            public final String LIZ() {
                return C1044620dBJ.LJJJJZ(R.string.__res_0x7f11092f);
            }

            @Override // X.C0X0Q
            public final View LIZJ(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a56);
            }

            @Override // X.C0X0P
            public final boolean LJ(C1055690dTA inputContext2) {
                Intrinsics.checkNotNullParameter(inputContext2, "inputContext");
                InterfaceC1058400dXX.D1.getClass();
                InterfaceC1058400dXX interfaceC1058400dXXLIZ = C1048990dIM.LIZ(inputContext2);
                if (interfaceC1058400dXXLIZ != null && interfaceC1058400dXXLIZ.tu()) {
                    return true;
                }
                return false;
            }
        }), TuplesKt.to("image", new ImageIconEntity()), TuplesKt.to("emoji", new C0X0P() { // from class: X.0Wro
            @Override // X.C0X0Q
            public final int LIZIZ() {
                return R.drawable.__res_0x7f082c46;
            }

            @Override // X.C0X0Q
            public final String LIZ() {
                return C1044620dBJ.LJJJJZ(R.string.__res_0x7f11016d);
            }

            @Override // X.C0X0Q
            public final View LIZJ(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mxm);
            }

            @Override // X.C0X0P
            public final boolean LJ(C1055690dTA inputContext2) {
                Intrinsics.checkNotNullParameter(inputContext2, "inputContext");
                InterfaceC1058160dX9.LLZLLLL.getClass();
                InterfaceC1058160dX9 interfaceC1058160dX9LIZ = C840740Wrl.LIZ(inputContext2);
                if (interfaceC1058160dX9LIZ != null && interfaceC1058160dX9LIZ.MK0()) {
                    return true;
                }
                return false;
            }
        }), TuplesKt.to("group_chat", new C0X0P() { // from class: X.0Wrj
            @Override // X.C0X0Q
            public final int LIZIZ() {
                return R.drawable.__res_0x7f082b5b;
            }

            @Override // X.C0X0Q
            public final View LIZJ(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                return null;
            }

            @Override // X.C0X0P
            public final boolean LJ(C1055690dTA inputContext2) {
                Intrinsics.checkNotNullParameter(inputContext2, "inputContext");
                return false;
            }

            @Override // X.C0X0Q
            public final String LIZ() {
                return C1044620dBJ.LJJJJZ(R.string.__res_0x7f11016f);
            }

            @Override // X.C0X0P
            public final View LIZLLL(View rootView, C1055690dTA inputContext2) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(inputContext2, "inputContext");
                View viewLIZLLL = super.LIZLLL(rootView, inputContext2);
                if (viewLIZLLL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZLLL, new ACListenerS57S0100000_20(inputContext2, 74));
                    viewLIZLLL.setVisibility(0);
                }
                return viewLIZLLL;
            }
        }), TuplesKt.to("shoot", new C0X0P() { // from class: X.0dI2
            @Override // X.C0X0Q
            public final int LIZIZ() {
                return R.drawable.__res_0x7f082b6d;
            }

            @Override // X.C0X0Q
            public final String LIZ() {
                return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a54);
            }

            @Override // X.C0X0Q
            public final View LIZJ(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.v2x);
            }

            @Override // X.C0X0P
            public final boolean LJ(C1055690dTA inputContext2) {
                InterfaceC1048780dI1 interfaceC1048780dI1;
                Intrinsics.checkNotNullParameter(inputContext2, "inputContext");
                InterfaceC1048780dI1.r0.getClass();
                Fragment fragment = inputContext2.e;
                if (fragment != null && (interfaceC1048780dI1 = (InterfaceC1048780dI1) C1056400dUJ.LIZ(InterfaceC1048780dI1.class, fragment)) != null && interfaceC1048780dI1.cf1()) {
                    return true;
                }
                return false;
            }
        }), TuplesKt.to("multi", new C0X0P() { // from class: X.0dXi
            @Override // X.C0X0Q
            public final int LIZIZ() {
                return R.drawable.__res_0x7f082e51;
            }

            @Override // X.C0X0Q
            public final String LIZ() {
                return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110171);
            }

            @Override // X.C0X0Q
            public final View LIZJ(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.m_h);
            }

            @Override // X.C0X0P
            public final boolean LJ(C1055690dTA inputContext2) {
                Intrinsics.checkNotNullParameter(inputContext2, "inputContext");
                InterfaceC1058690dY0.o0.getClass();
                InterfaceC1058690dY0 interfaceC1058690dY0LIZ = C1058550dXm.LIZ(inputContext2);
                if (interfaceC1058690dY0LIZ != null && interfaceC1058690dY0LIZ.AN()) {
                    return true;
                }
                return false;
            }
        }), TuplesKt.to("audio", new ToolsAudioIconEntity()));
        this.p = 44;
        this.q = 10;
        this.r = 10;
        this.s = 2;
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1049390dJ0.class, this, fragment);
            C1056400dUJ.LIZJ(C1058750dY6.class, fragment, new AObjectS162S0100000_24(inputContext, 38));
        }
        this.v = new Runnable() { // from class: X.0dZF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity activity;
                IconLayoutModule iconLayoutModule = this.a;
                iconLayoutModule.getClass();
                C1058550dXm c1058550dXm = InterfaceC1058690dY0.o0;
                C1055690dTA c1055690dTA = iconLayoutModule.e;
                c1058550dXm.getClass();
                InterfaceC1058690dY0 interfaceC1058690dY0LIZ = C1058550dXm.LIZ(c1055690dTA);
                if (interfaceC1058690dY0LIZ != null && !interfaceC1058690dY0LIZ.AN()) {
                    return;
                }
                String curUserId = AccountProxyService.userService().getCurUserId();
                Keva keva = C1044690dBQ.LJII;
                if (curUserId != null) {
                    Keva keva2 = C1044690dBQ.LJII;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("COMMENT_GUIDE_MULTI_ENTRANCE");
                    sb.append(curUserId);
                    if (keva2.getBoolean(StringBuilderCache.release(sb), false)) {
                        return;
                    }
                }
                Fragment fragment2 = iconLayoutModule.e.e;
                if (fragment2 == null || (activity = fragment2.getActivity()) == null) {
                    return;
                }
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.setUseDefaultView(true);
                builder.setNeedArrow(true);
                String strLIZLLL = ((C1059470dZG) CommentAddGroupOptExp.LIZIZ.getValue()).LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "可添加公开群";
                }
                builder.setBubbleText(strLIZLLL);
                builder.setArrowOffset(0.0f);
                builder.setAutoDismissDelayMillis(0L);
                builder.setOutSideTouchable(true);
                builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0dZP
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                    public final void clickBubble() {
                    }
                });
                InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0dZN
                    @Override // X.InterfaceC1036180cxh
                    public final void bubbleShow() {
                        C1052230dNa.LIZJ("bubbleShow");
                    }
                };
                builder.getClass();
                builder.LJIJJLI = interfaceC1036180cxh;
                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0dZO
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        C1052230dNa.LIZJ("bubbleDismiss");
                    }
                });
                iconLayoutModule.f8988t = builder.build();
                FadeImageView fadeImageViewGr = iconLayoutModule.gr();
                if (fadeImageViewGr == null) {
                    return;
                }
                PopoverHelper popoverHelper = PopoverHelper.LIZ;
                DuxPopover duxPopover = iconLayoutModule.f8988t;
                Intrinsics.checkNotNull(duxPopover);
                popoverHelper.showPopoverSmartly(duxPopover, fadeImageViewGr, 48, true, 0.0f, 0, UnitExtKt.getDp2px(9.0f), false);
                Keva keva3 = C1044690dBQ.LJII;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("COMMENT_GUIDE_MULTI_ENTRANCE");
                sb2.append(curUserId);
                keva3.storeBoolean(StringBuilderCache.release(sb2), true);
                ActivityStack.addAppBackGroundListener(iconLayoutModule.w);
            }
        };
        this.w = new ActivityStack.OnAppBackGroundListener() { // from class: X.0dZK
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                IconLayoutModule iconLayoutModule = this.a;
                ThreadUtils.LIZ(iconLayoutModule.v);
                DuxPopover duxPopover = iconLayoutModule.f8988t;
                if (duxPopover != null) {
                    duxPopover.LJFF();
                }
                iconLayoutModule.f8988t = null;
            }
        };
    }

    @Override // X.InterfaceC1049390dJ0
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence != null && charSequence.length() != 0) {
            ThreadUtils.LIZ(this.v);
            DuxPopover duxPopover = this.f8988t;
            if (duxPopover != null) {
                duxPopover.LJFF();
            }
            this.f8988t = null;
        }
    }
}
