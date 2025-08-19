package com.ss.android.ugc.aweme.closefriends.vh.component;

import X.AbstractC1852350yC6;
import X.C1852430yCE;
import X.C1852440yCF;
import X.C1853040yDD;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.im.service.vh.model.SkylightVHModelType;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SkylightColorRingTitleRegistry implements SkylightComponentRegistry {
    public static volatile SkylightColorRingTitleRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightColorRingTitleRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightColorRingTitleRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightColorRingTitleRegistry();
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
        return new SkylightVHComponent<C1853040yDD>() { // from class: X.0yD4
            public DuxTextView LJIIJJI;
            public final boolean LJIIL = true;

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLI() {
                return this.LJIIL;
            }

            @Override // X.AbstractC1852350yC6
            public final void LJJLIIIJJIZ() {
                this.LJIIJJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.ehv);
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                C1852870yCw c1852870yCw;
                if (c0bii instanceof C1852870yCw) {
                    c1852870yCw = (C1852870yCw) c0bii;
                } else {
                    c1852870yCw = null;
                }
                if (c1852870yCw == null) {
                    return false;
                }
                InterfaceC1852030yBa interfaceC1852030yBa = (InterfaceC1852030yBa) LJJJZ(InterfaceC1852030yBa.class);
                if ((interfaceC1852030yBa != null && interfaceC1852030yBa.LJJIJIL(c1852870yCw.LIZJ)) || c1852870yCw.LIZIZ != SkylightVHModelType.TYPE_BUSINESS.getValue() || !Intrinsics.areEqual(c1852870yCw.LIZ, AccountProxyService.userService().getCurUserId())) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            public final void LJJZZI(int i) {
                DuxTextView duxTextView;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2 && (duxTextView = this.LJIIJJI) != null) {
                            ViewExKt.LIZJ(DuxUnitExtensionKt.dp2px(2), duxTextView);
                            return;
                        }
                        return;
                    }
                    DuxTextView duxTextView2 = this.LJIIJJI;
                    if (duxTextView2 == null) {
                        return;
                    }
                    ViewExKt.LIZJ(2, duxTextView2);
                    return;
                }
                DuxTextView duxTextView3 = this.LJIIJJI;
                if (duxTextView3 == null) {
                    return;
                }
                ViewExKt.LIZJ(2, duxTextView3);
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
            @Override // X.AbstractC1852350yC6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC1852290yC0 LJJZ(X.C0BII r8) {
                /*
                    r7 = this;
                    boolean r0 = r8 instanceof X.C1852870yCw
                    r6 = 0
                    if (r0 == 0) goto L69
                    X.0yCw r8 = (X.C1852870yCw) r8
                    if (r8 == 0) goto L69
                    java.lang.Class<X.0maO> r0 = X.InterfaceC1406130maO.class
                    X.0mTK r0 = r7.LJJJZ(r0)
                    X.0maO r0 = (X.InterfaceC1406130maO) r0
                    if (r0 == 0) goto L67
                    com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo r5 = r0.LJJIIZI(r8)
                L17:
                    java.lang.Class<X.0yD7> r0 = X.InterfaceC1852980yD7.class
                    X.0mTK r0 = r7.LJJJZ(r0)
                    X.0yD7 r0 = (X.InterfaceC1852980yD7) r0
                    if (r0 == 0) goto L65
                    java.lang.String r4 = r0.LJIIL(r8)
                L25:
                    java.lang.Class<X.0yD7> r0 = X.InterfaceC1852980yD7.class
                    X.0mTK r0 = r7.LJJJZ(r0)
                    X.0yD7 r0 = (X.InterfaceC1852980yD7) r0
                    if (r0 == 0) goto L33
                    java.lang.String r6 = r0.LJIJJLI(r8)
                L33:
                    java.lang.Class<X.0yD7> r0 = X.InterfaceC1852980yD7.class
                    X.0mTK r0 = r7.LJJJZ(r0)
                    X.0yD7 r0 = (X.InterfaceC1852980yD7) r0
                    r3 = 0
                    if (r0 == 0) goto L63
                    java.lang.Integer r2 = r0.LJJIIJZLJL(r8)
                    com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo$TopWindowType r0 = com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo.TopWindowType.SelfInvisibleAvatar
                    int r1 = r0.getType()
                    if (r2 == 0) goto L63
                    int r0 = r2.intValue()
                    if (r0 != r1) goto L63
                    r0 = 1
                L51:
                    X.0yDD r1 = new X.0yDD
                    r1.<init>(r3)
                    r1.LIZ = r5
                    r1.LIZJ = r4
                    r1.LIZIZ = r6
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r1.LIZLLL = r0
                    return r1
                L63:
                    r0 = 0
                    goto L51
                L65:
                    r4 = r6
                    goto L25
                L67:
                    r5 = r6
                    goto L17
                L69:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1852950yD4.LJJZ(X.0BII):X.0yC0");
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJZZIII(X.C1853040yDD r7, com.ss.android.ugc.aweme.vh.UpdateStateFrom r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "state"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "from"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    super.LJJZZIII(r7, r8)
                    com.bytedance.dux.text.DuxTextView r1 = r6.LJIIJJI
                    if (r1 == 0) goto L15
                    r0 = 0
                    r1.setVisibility(r0)
                L15:
                    boolean r0 = r6.LJIIIIZZ
                    r2 = 0
                    if (r0 == 0) goto L57
                    com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo r5 = r7.LIZ
                    if (r5 == 0) goto L57
                    com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
                    r1 = 31744(0x7c00, float:4.4483E-41)
                    java.lang.String r0 = "enable_new_moment"
                    r3 = 1
                    boolean r0 = r4.getBooleanValue(r3, r0, r1, r3)
                    if (r0 == 0) goto L8e
                    X.0yDx r1 = X.C1853500yDx.LIZIZ
                    com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene r0 = com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene.SKY_LINE
                    int r1 = r1.LJIIJ(r0, r5)
                    if (r1 == 0) goto L74
                    if (r1 == r3) goto L58
                    r0 = 2
                    if (r1 == r0) goto L58
                    java.lang.String r0 = r7.LIZJ
                L3e:
                    if (r0 != 0) goto L42
                L40:
                    java.lang.String r0 = ""
                L42:
                    com.bytedance.dux.text.DuxTextView r1 = r6.LJIIJJI
                    if (r1 == 0) goto L49
                    r1.setText(r0)
                L49:
                    com.bytedance.dux.text.DuxTextView r1 = r6.LJIIJJI
                    if (r1 == 0) goto L50
                    r1.setBackgroundDrawable(r2)
                L50:
                    android.view.View r1 = r6.LJJLIIIIJ()
                    X.C1474405j9.LIZ(r1, r0)
                L57:
                    return
                L58:
                    com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService r0 = com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ
                    boolean r0 = r0.LIZ()
                    if (r0 != 0) goto L6d
                    java.lang.Boolean r1 = r5.LJI
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L6d
                    java.lang.String r0 = r7.LIZJ
                    goto L3e
                L6d:
                    java.lang.String r0 = r7.LIZIZ
                    if (r0 != 0) goto L42
                    java.lang.String r0 = r7.LIZJ
                    goto L3e
                L74:
                    java.lang.Boolean r1 = r7.LIZLLL
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L8b
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                    java.lang.String r0 = r0.getNickname()
                    goto L3e
                L8b:
                    java.lang.String r0 = r7.LIZJ
                    goto L3e
                L8e:
                    X.1ISK r0 = X.C1ISK.LIZIZ
                    X.0t9g r1 = r0.LJIILIIL()
                    if (r1 == 0) goto L40
                    java.lang.String r0 = r7.LIZJ
                    java.lang.String r0 = r1.LIZJ(r0)
                    goto L3e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1852950yD4.LJJZZIII(X.0yDD, com.ss.android.ugc.aweme.vh.UpdateStateFrom):void");
            }
        };
    }

    public SkylightColorRingTitleRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LIZLLL;
        this.LIZIZ = C1852430yCE.LJ;
    }
}
