package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.root;

import X.C0BII;
import X.C1852440yCF;
import X.C1852490yCK;
import X.C1852870yCw;
import X.C1853250yDY;
import X.C2030107qa;
import X.InterfaceC1851900yBN;
import X.InterfaceC1852290yC0;
import android.text.TextUtils;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.IMFixFetchUserANRSetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class SkylightRootComponent extends SkylightVHComponent<C1852490yCK> {
    public LinearLayout LJIIL;
    public final boolean LJIIJJI = true;
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 726));

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        return true;
    }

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
        this.LJIIL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.yio);
    }

    @Override // X.AbstractC1852350yC6
    public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        Object obj;
        C1852870yCw c1852870yCw;
        BaseInfo baseInfo = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        } else {
            obj = null;
        }
        if (obj instanceof BaseInfo) {
            baseInfo = (BaseInfo) obj;
        }
        return new C1852490yCK(baseInfo);
    }

    @Subscribe
    public final void onFollowSuccess(FollowStatus event) {
        RecommendFriendsInfo recommendFriendsInfo;
        IMUser iMUserLJIIJ;
        String uid;
        String secUid;
        Intrinsics.checkNotNullParameter(event, "event");
        C1852490yCK c1852490yCK = (C1852490yCK) this.LIZJ;
        BaseInfo baseInfo = null;
        if (c1852490yCK != null) {
            baseInfo = c1852490yCK.LIZ;
        }
        if (!(baseInfo instanceof RecommendFriendsInfo) || (recommendFriendsInfo = (RecommendFriendsInfo) baseInfo) == null || (iMUserLJIIJ = recommendFriendsInfo.LJIIJ("SkylightRootComponent-onFollowSuccess")) == null || (uid = iMUserLJIIJ.getUid()) == null || (secUid = iMUserLJIIJ.getSecUid()) == null) {
            return;
        }
        if (TextUtils.equals(uid, event.getUserId()) || TextUtils.equals(secUid, event.getSecUserId())) {
            C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
            LJJLJLI(C1852440yCF.LJ, "onUserUpdate");
        }
    }

    @Subscribe
    public final void onUserUpdate(C1853250yDY event) {
        RecommendFriendsInfo recommendFriendsInfo;
        IMUser iMUserLJIIJ;
        String uid;
        String secUid;
        RecommendFriendsInfo recommendFriendsInfo2;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zLIZ = IMFixFetchUserANRSetting.LIZ();
        BaseInfo baseInfo = null;
        if (zLIZ) {
            C1852490yCK c1852490yCK = (C1852490yCK) this.LIZJ;
            if (c1852490yCK != null) {
                baseInfo = c1852490yCK.LIZ;
            }
            if ((baseInfo instanceof RecommendFriendsInfo) && (recommendFriendsInfo2 = (RecommendFriendsInfo) baseInfo) != null) {
                iMUserLJIIJ = recommendFriendsInfo2.LJIIJJI("SkylightRootComponent-onUserUpdate");
            } else {
                return;
            }
        } else {
            C1852490yCK c1852490yCK2 = (C1852490yCK) this.LIZJ;
            if (c1852490yCK2 != null) {
                baseInfo = c1852490yCK2.LIZ;
            }
            if ((baseInfo instanceof RecommendFriendsInfo) && (recommendFriendsInfo = (RecommendFriendsInfo) baseInfo) != null) {
                iMUserLJIIJ = recommendFriendsInfo.LJIIJ("SkylightRootComponent-onUserUpdate");
            } else {
                return;
            }
        }
        if (iMUserLJIIJ == null || (uid = iMUserLJIIJ.getUid()) == null || (secUid = iMUserLJIIJ.getSecUid()) == null) {
            return;
        }
        if (TextUtils.equals(uid, event.LIZ) || TextUtils.equals(secUid, event.LIZIZ)) {
            C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
            LJJLJLI(C1852440yCF.LJ, "onUserUpdate");
            LJJLJLI(C1852440yCF.LIZLLL, "onUserUpdate");
            if (zLIZ) {
                LJJLJLI(C1852440yCF.LJIIJ, "onUserUpdate");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    public final void LJJZZI(int i) {
        if (i != 0) {
            float f = 82.0f;
            if (i != 1) {
                if (i == 2) {
                    InterfaceC1851900yBN interfaceC1851900yBN = (InterfaceC1851900yBN) this.LJIILIIL.getValue();
                    if (interfaceC1851900yBN != null && interfaceC1851900yBN.LJIIIZ()) {
                        f = 92.0f;
                    }
                    IMViewExtKt.LIZJ(this.LJIIL, UnitUtils.dp2px(1.0d));
                    IMViewExtKt.LJIIIIZZ(this.LJIIL, UnitUtils.dp2px(1.0d));
                    C2030107qa.LIZ(this.LJIIL, Float.valueOf(f), Float.valueOf(128.0f));
                    return;
                }
                return;
            }
            InterfaceC1851900yBN interfaceC1851900yBN2 = (InterfaceC1851900yBN) this.LJIILIIL.getValue();
            if (interfaceC1851900yBN2 == null || !interfaceC1851900yBN2.LJIIIZ()) {
                f = 74.0f;
            }
            IMViewExtKt.LIZJ(this.LJIIL, UnitUtils.dp2px(1.0d));
            IMViewExtKt.LJIIIIZZ(this.LJIIL, UnitUtils.dp2px(1.0d));
            C2030107qa.LIZ(this.LJIIL, Float.valueOf(f), Float.valueOf(114.0f));
            return;
        }
        InterfaceC1851900yBN interfaceC1851900yBN3 = (InterfaceC1851900yBN) this.LJIILIIL.getValue();
        if (interfaceC1851900yBN3 != null && interfaceC1851900yBN3.LJIIIZ()) {
            IMViewExtKt.LIZJ(this.LJIIL, UnitUtils.dp2px(1.0d));
            IMViewExtKt.LJIIIIZZ(this.LJIIL, UnitUtils.dp2px(1.0d));
        }
        C2030107qa.LIZ(this.LJIIL, Float.valueOf(72.0f), Float.valueOf(106.0f));
    }
}
