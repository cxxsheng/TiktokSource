package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright;

import X.AbstractC1851660yAz;
import X.C0BII;
import X.C1851920yBP;
import X.C1851950yBS;
import X.C1852870yCw;
import X.C504990JkU;
import X.InterfaceC1852030yBa;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMSkyActiveNotInstantFix;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class SkylightUserActiveComponent extends AbstractC1851660yAz {
    public SessionListUserActiveViewModel LJIILL;
    public AObjectS173S0100000_36 LJIILLIIL;
    public boolean LJIJ;
    public final boolean LJIILIIL = true;
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(679));
    public final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(669));
    public final C1851920yBP LJIJI = new C1851920yBP();
    public final Lazy LJIJJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS334S0000000_36.get$arr$(670));

    @Override // X.AbstractC1851660yAz, X.InterfaceC1851850yBI
    public C1851920yBP LJIILJJIL() {
        return this.LJIJI;
    }

    @Override // X.AbstractC1852350yC6
    public boolean LJJLI() {
        return this.LJIILIIL;
    }

    @Override // X.AbstractC1851660yAz, X.AbstractC1852350yC6
    public final void LJJLIIIJJIZ() {
        super.LJJLIIIJJIZ();
        Context context = LJJLIIIIJ().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.LJIILL = C504990JkU.LIZ((FragmentActivity) context);
        this.LJIILLIIL = new AObjectS173S0100000_36(this, 58);
    }

    @Override // X.AbstractC1851660yAz, com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent, X.AbstractC1852350yC6
    public final void LJJLIIIJILLIZJL(UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJLIIIJILLIZJL(from);
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 723);
        if (this.LJIJ) {
            aLambdaS867S0100000_36.invoke();
            this.LJIJ = false;
        }
    }

    @Override // X.AbstractC1852350yC6
    public boolean LJJLL(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        Object obj = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        }
        if ((obj instanceof RecommendFriendsInfo) && obj != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1852350yC6
    /* renamed from: LJLIL, reason: merged with bridge method [inline-methods] */
    public C1851950yBS LJJZ(C0BII c0bii) {
        Object obj;
        C1852870yCw c1852870yCw;
        C1851950yBS c1851950yBS = new C1851950yBS(0);
        RecommendFriendsInfo recommendFriendsInfo = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        } else {
            obj = null;
        }
        if (obj instanceof RecommendFriendsInfo) {
            recommendFriendsInfo = (RecommendFriendsInfo) obj;
        }
        c1851950yBS.LIZ = recommendFriendsInfo;
        return c1851950yBS;
    }

    @Override // X.AbstractC1851660yAz
    /* renamed from: LJLI */
    public final void LJJZZIII(C1851950yBS state, UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJZZIII(state, from);
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 724);
        if (!this.LJIJ) {
            aLambdaS867S0100000_36.invoke();
            this.LJIJ = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    @Override // X.AbstractC1851660yAz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJLIIIL(com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo r6, java.lang.Integer r7) {
        /*
            r5 = this;
            java.lang.Class<X.0yBa> r0 = X.InterfaceC1852030yBa.class
            X.0mTK r0 = r5.LJJJZ(r0)
            X.0yBa r0 = (X.InterfaceC1852030yBa) r0
            r4 = 0
            if (r0 == 0) goto L1e
            boolean r1 = r0.LJJJJLL(r6)
            r0 = 1
            if (r1 != r0) goto L1e
        L12:
            r2 = 8
            if (r0 != 0) goto L20
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIJJI
            if (r0 == 0) goto L1d
            r0.setVisibility(r2)
        L1d:
            return
        L1e:
            r0 = 0
            goto L12
        L20:
            if (r6 != 0) goto L23
            return
        L23:
            kotlin.Pair r3 = r5.LJJIJLIJ(r6)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIJJI
            if (r0 == 0) goto L2e
            r0.setVisibility(r2)
        L2e:
            kotlin.Lazy r0 = r5.LJIILJJIL
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = r6.LJIIL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIJJI
            if (r0 == 0) goto L45
            r0.setVisibility(r2)
        L45:
            return
        L46:
            java.lang.Object r0 = r3.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIJJI
            if (r0 == 0) goto L45
            r0.setVisibility(r4)
            return
        L5a:
            java.lang.Object r0 = r3.getSecond()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L7c
            kotlin.Lazy r0 = r5.LJIIZILJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIJJI
            if (r0 == 0) goto L45
            r0.setVisibility(r2)
            return
        L7c:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIJJI
            if (r0 == 0) goto L45
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright.SkylightUserActiveComponent.LJLIIIL(com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo, java.lang.Integer):void");
    }

    @Override // X.AbstractC1851660yAz
    public void LJLIIL(RecommendFriendsInfo recommendFriendsInfo, Integer num) {
        boolean z;
        long jLongValue;
        InterfaceC1852030yBa interfaceC1852030yBa = (InterfaceC1852030yBa) LJJJZ(InterfaceC1852030yBa.class);
        boolean z2 = true;
        if (interfaceC1852030yBa != null && interfaceC1852030yBa.LJJJJLL(recommendFriendsInfo)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            RemoteImageView remoteImageView = this.LJIIJJI;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
                return;
            }
            return;
        }
        if (recommendFriendsInfo == null) {
            return;
        }
        Pair<Boolean, String> pairLJJIJLIJ = LJJIJLIJ(recommendFriendsInfo);
        long jLongValue2 = 0;
        String str = "";
        if (((Boolean) IMSkyActiveNotInstantFix.LIZ.getValue()).booleanValue()) {
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            String strLJIIL = recommendFriendsInfo.LJIIL();
            if (strLJIIL == null) {
                strLJIIL = "";
            }
            Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
            if (lLJIIJ != null) {
                jLongValue = lLJIIJ.longValue();
            } else {
                jLongValue = 0;
            }
            recommendFriendsInfo.LJJII(jLongValue);
        }
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUserStatusNew ");
        sb.append(recommendFriendsInfo.getName());
        sb.append(" (");
        sb.append(pairLJJIJLIJ.getFirst().booleanValue());
        sb.append(", ");
        sb.append(pairLJJIJLIJ.getSecond());
        sb.append("), from ");
        sb.append(num);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        RemoteImageView remoteImageView2 = this.LJIIJJI;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
        if (Intrinsics.areEqual(this.LJIILJJIL.getValue(), recommendFriendsInfo.LJIIL())) {
            RemoteImageView remoteImageView3 = this.LJIIJJI;
            if (remoteImageView3 != null) {
                remoteImageView3.setVisibility(8);
            }
        } else if (!pairLJJIJLIJ.getFirst().booleanValue() && Intrinsics.areEqual("active_on", LJL())) {
            RemoteImageView remoteImageView4 = this.LJIIJJI;
            if (remoteImageView4 != null) {
                remoteImageView4.setVisibility(8);
            }
        } else {
            super.LJLIIL(recommendFriendsInfo, num);
        }
        if (((Boolean) this.LJIJJ.getValue()).booleanValue() && !recommendFriendsInfo.LJIJJLI()) {
            C1851920yBP c1851920yBP = this.LJIJI;
            UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
            String strLJIIL2 = recommendFriendsInfo.LJIIL();
            if (strLJIIL2 != null) {
                str = strLJIIL2;
            }
            Long lLJIIL = UserActiveStatusManager.LJIIL(str, "skylight-component");
            if (lLJIIL != null) {
                jLongValue2 = lLJIIL.longValue();
            }
            c1851920yBP.LIZIZ = jLongValue2;
            C1851920yBP c1851920yBP2 = this.LJIJI;
            if (!pairLJJIJLIJ.getFirst().booleanValue() || Intrinsics.areEqual(this.LJIILJJIL.getValue(), recommendFriendsInfo.LJIIL())) {
                z2 = false;
            }
            c1851920yBP2.LIZ = z2;
            this.LJIJI.getClass();
            this.LJIJI.LIZJ = recommendFriendsInfo.LJIILLIIL(false);
        }
    }
}
