package com.bytedance.android.shopping.orderlist.common.widgets.linkedlist;

import X.C0E13;
import X.C0E2S;
import X.C0E2U;
import X.C0E2W;
import X.C357840Dtj;
import X.C362080E1j;
import X.InterfaceC362140E1p;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonRefreshSloganView;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS227S1100000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class BaseLinkedFootHelper implements C0E13 {
    public final BaseLinkedScrollView LIZ;
    public final InterfaceC362140E1p LIZIZ;
    public final C0E2W LIZJ;
    public final OrderCommonRefreshSloganView LIZLLL;
    public boolean LJ;
    public int LJFF;
    public final int LJI;

    public abstract void LJI(Function0<Unit> function0);

    public abstract void LJII(DownLinkDataResponse downLinkDataResponse);

    public abstract void LJIIIIZZ(Function0 function0, Function1 function1);

    @Override // X.C0E13
    public final void LIZ() {
        C0E2S.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C0E2U[]{C0E2S.LIZ("展示Foot", new ALambdaS227S1100000_7("BaseLinkedFootHelper-startGULFootRefresh", this, 0)), C0E2S.LIZ("等待GUL加载完成展示GUL", new ALambdaS227S1100000_7(this, "BaseLinkedFootHelper-startGULFootRefresh", 1))}));
    }

    @Override // X.C0E13
    public final void LIZJ() {
        if (this.LJ) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("BaseLinkedFootHelper", AFLambdaS303S0000000_7.get$arr$(496));
            this.LJ = false;
            ViewGroup.LayoutParams layoutParams = this.LIZLLL.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            this.LIZLLL.requestLayout();
            this.LIZLLL.invalidate();
        }
    }

    @Override // X.C0E13
    public final void LIZLLL() {
        if (!this.LJ) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("BaseLinkedFootHelper", AFLambdaS303S0000000_7.get$arr$(497));
            this.LJ = true;
            ViewGroup.LayoutParams layoutParams = this.LIZLLL.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.LJI;
            }
            this.LIZLLL.requestLayout();
            this.LIZLLL.invalidate();
        }
    }

    @Override // X.C0E13
    public final void LJ() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("BaseLinkedFootHelper-startYataFootRefresh", AFLambdaS303S0000000_7.get$arr$(501));
        C0E2S.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C0E2U[]{C0E2S.LIZ("展示Foot", new ALambdaS227S1100000_7("BaseLinkedFootHelper-startYataFootRefresh", this, 2)), C0E2S.LIZ("Yata接口请求", new ALambdaS227S1100000_7(this, "BaseLinkedFootHelper-startYataFootRefresh", 3))}));
    }

    @Override // X.C0E13
    public final void LJFF() {
        if (this.LJFF == 2) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("BaseLinkedFootHelper-cancelYataFootRefreshWhenFail", AFLambdaS303S0000000_7.get$arr$(492));
            return;
        }
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("BaseLinkedFootHelper-cancelYataFootRefreshWhenFail", AFLambdaS303S0000000_7.get$arr$(493));
        this.LIZLLL.LIZIZ("刷新失败，请重试");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, new ACListenerS43S0100000_6(this, 317));
        this.LJFF = 2;
    }

    @Override // X.C0E13
    public final void LIZIZ(DownLinkDataResponse downLinkDataResponse) {
        Intrinsics.checkNotNullParameter(downLinkDataResponse, "downLinkDataResponse");
        if (this.LJFF != 1) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("BaseLinkedFootHelper-cancelYataFootRefreshWhenSuccess", AFLambdaS303S0000000_7.get$arr$(494));
        } else {
            Lazy lazy2 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("BaseLinkedFootHelper-cancelYataFootRefreshWhenSuccess", AFLambdaS303S0000000_7.get$arr$(495));
            LJI(new ALambdaS838S0100000_7(this, 799));
            LJII(downLinkDataResponse);
        }
    }

    public BaseLinkedFootHelper(Context context, BaseLinkedScrollView container, InterfaceC362140E1p gulContainer, C362080E1j yataContainer, OrderCommonRefreshSloganView footContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(gulContainer, "gulContainer");
        Intrinsics.checkNotNullParameter(yataContainer, "yataContainer");
        Intrinsics.checkNotNullParameter(footContainer, "footContainer");
        this.LIZ = container;
        this.LIZIZ = gulContainer;
        this.LIZJ = yataContainer;
        this.LIZLLL = footContainer;
        this.LJI = C357840Dtj.LIZIZ(60);
    }
}
