package com.ss.android.ugc.aweme.closefriends.vh.component;

import X.AbstractC1852350yC6;
import X.C1852430yCE;
import X.C1852440yCF;
import X.C1853060yDF;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.closefriends.experiment.DuoshanSkylightBubbleHide;
import com.ss.android.ugc.aweme.closefriends.notes.EnableBubbleExp;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.im.service.vh.model.SkylightVHModelType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class SkylightBubbleRegistry implements SkylightComponentRegistry {
    public static volatile SkylightBubbleRegistry LIZJ;
    public final C1852440yCF LIZ = C1852440yCF.LJIIJ;
    public final C1852430yCE LIZIZ;

    public static SkylightBubbleRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightBubbleRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightBubbleRegistry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final C1852440yCF getGroup() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final C1852430yCE getPriority() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final AbstractC1852350yC6 create() {
        return new SkylightVHComponent<C1853060yDF>() { // from class: X.0yD3
            public final boolean LJIIJJI = true;
            public InterfaceC1853080yDH LJIIL;
            public AvatarImageView LJIILIIL;
            public RemoteImageView LJIILJJIL;
            public View LJIILL;

            @Override // X.AbstractC1852350yC6
            public final void LJJJLIIL() {
                EventBusWrapper.register(this);
            }

            @Override // X.AbstractC1852350yC6
            public final void LJJJLZIJ() {
                EventBusWrapper.unregister(this);
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLI() {
                return this.LJIIJJI;
            }

            @Override // X.AbstractC1852350yC6
            public final void LJJLIIIJJIZ() {
                this.LJIILL = LJJLIIIIJ();
                this.LJIILJJIL = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id._4u9_res_0x7f0ac800);
                this.LJIILIIL = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.bed);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onCloseFriendsActionEvent(C1407020mbp event) {
                Intrinsics.checkNotNullParameter(event, "event");
                int i = event.LIZ;
                if (i != 0 && i != 1 && i != 6) {
                    return;
                }
                InterfaceC1852320yC3 interfaceC1852320yC3 = this.LJI;
                if (interfaceC1852320yC3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("outerProvider");
                    interfaceC1852320yC3 = null;
                }
                interfaceC1852320yC3.LJJJJZ();
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                C1852870yCw c1852870yCw;
                InterfaceC1852030yBa interfaceC1852030yBa = (InterfaceC1852030yBa) LJJJZ(InterfaceC1852030yBa.class);
                boolean z = false;
                if (interfaceC1852030yBa != null) {
                    Object obj = null;
                    if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                        obj = c1852870yCw.LIZJ;
                    }
                    if (interfaceC1852030yBa.LJJIJIL(obj)) {
                        z = true;
                    }
                }
                return !z;
            }

            @Override // X.AbstractC1852350yC6
            public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
                C1406900mbd c1406900mbd;
                User userLJIJ;
                boolean z;
                Integer numLJJIIJZLJL;
                boolean z2;
                Intrinsics.checkNotNull(c0bii, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.vh.model.SkylightVHModel");
                C1852870yCw model = (C1852870yCw) c0bii;
                Intrinsics.checkNotNullParameter(model, "model");
                InterfaceC1852980yD7 interfaceC1852980yD7 = (InterfaceC1852980yD7) LJJJZ(InterfaceC1852980yD7.class);
                int i = model.LIZIZ;
                C1406900mbd c1406900mbd2 = null;
                curUserId = null;
                String curUserId = null;
                String strLJJIIJ = null;
                if (i == SkylightVHModelType.TYPE_BUSINESS.getValue()) {
                    if (interfaceC1852980yD7 != null) {
                        numLJJIIJZLJL = interfaceC1852980yD7.LJJIIJZLJL(model);
                    } else {
                        numLJJIIJZLJL = null;
                    }
                    int type = SkylightColorRingInfo.TopWindowType.CloseFriend.getType();
                    if (numLJJIIJZLJL != null && numLJJIIJZLJL.intValue() == type) {
                        curUserId = AccountProxyService.userService().getCurUserId();
                    }
                    User curUser = AccountProxyService.userService().getCurUser();
                    AvatarImageView avatarImageView = this.LJIILIIL;
                    RemoteImageView remoteImageView = this.LJIILJJIL;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.u5p);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.u5q);
                    if (interfaceC1852980yD7 != null && interfaceC1852980yD7.X(LJJL())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c1406900mbd = new C1406900mbd(curUserId, curUser, avatarImageView, remoteImageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z2, 132);
                } else {
                    if (i == SkylightVHModelType.TYPE_RECOMMEND.getValue()) {
                        String str = model.LIZ;
                        if (interfaceC1852980yD7 != null) {
                            userLJIJ = interfaceC1852980yD7.LJIJ(model);
                            strLJJIIJ = interfaceC1852980yD7.LJJIIJ(model);
                        } else {
                            userLJIJ = null;
                        }
                        AvatarImageView avatarImageView2 = this.LJIILIIL;
                        RemoteImageView remoteImageView2 = this.LJIILJJIL;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.u5p);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.u5q);
                        ALambdaS554S0200000_29 aLambdaS554S0200000_29 = new ALambdaS554S0200000_29(this, model, 30);
                        InterfaceC1852980yD7 interfaceC1852980yD72 = (InterfaceC1852980yD7) LJJJZ(InterfaceC1852980yD7.class);
                        if (interfaceC1852980yD72 != null && interfaceC1852980yD72.X(LJJL())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1406900mbd = new C1406900mbd(str, userLJIJ, strLJJIIJ, avatarImageView2, remoteImageView2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, aLambdaS554S0200000_29, z);
                    }
                    C1853060yDF c1853060yDF = new C1853060yDF(0);
                    c1853060yDF.LIZ = c1406900mbd2;
                    return c1853060yDF;
                }
                c1406900mbd2 = c1406900mbd;
                C1853060yDF c1853060yDF2 = new C1853060yDF(0);
                c1853060yDF2.LIZ = c1406900mbd2;
                return c1853060yDF2;
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
            public final void LJJZZIII(C1853060yDF state, UpdateStateFrom from) {
                int dp;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.LayoutParams layoutParams;
                float fDip2Px;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJJZZIII(state, from);
                InterfaceC1853080yDH interfaceC1853080yDHZc = this.LJIIL;
                if (interfaceC1853080yDHZc == null) {
                    C1407050mbs c1407050mbs = C1407050mbs.LIZIZ;
                    Context context = LJJLIIIIJ().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    interfaceC1853080yDHZc = c1407050mbs.zc((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.rie), context);
                }
                this.LJIIL = interfaceC1853080yDHZc;
                interfaceC1853080yDHZc.LIZ(state.LIZ);
                View itemView = LJJLIIIIJ();
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yio);
                int i = 0;
                if (!C194921117s.LIZIZ.LJIIJ()) {
                    dp = 0;
                } else {
                    dp = DimensUtilKt.getDp(26);
                }
                ViewGroup.LayoutParams layoutParams2 = null;
                if (C8284035j.LIZ()) {
                    ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yiq)).setClipChildren(false);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    }
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams2.topMargin = dp;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams2);
                    }
                    if (C1853010yDA.LIZ().LIZIZ() && (itemView instanceof ViewGroup) && (layoutParams = itemView.getLayoutParams()) != null) {
                        if (C1852470yCI.LIZ() == 0) {
                            fDip2Px = UIUtils.dip2Px(itemView.getContext(), C1853030yDC.LIZ().LIZJ() + (C1853030yDC.LIZ().LIZ() * 2));
                        } else {
                            fDip2Px = UIUtils.dip2Px(itemView.getContext(), r5.LIZJ() + (r5.LIZ() * 2));
                        }
                        layoutParams.width = (int) fDip2Px;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
                        return;
                    }
                    return;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                }
                if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
                    return;
                }
                if (EnableBubbleExp.LIZ()) {
                    i = dp;
                }
                marginLayoutParams.topMargin = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        };
    }

    public SkylightBubbleRegistry() {
        C1852430yCE c1852430yCE;
        if (((Boolean) DuoshanSkylightBubbleHide.LIZ.getValue()).booleanValue()) {
            c1852430yCE = C1852430yCE.LIZIZ;
        } else {
            c1852430yCE = C1852430yCE.LIZLLL;
        }
        this.LIZIZ = c1852430yCE;
    }
}
