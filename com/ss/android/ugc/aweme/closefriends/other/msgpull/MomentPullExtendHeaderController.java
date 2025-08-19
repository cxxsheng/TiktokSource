package com.ss.android.ugc.aweme.closefriends.other.msgpull;

import X.C1299090jnk;
import X.C1404970mYW;
import X.C1671020tTd;
import X.C1844710xzm;
import X.C1866670yZC;
import X.C194921117s;
import X.C2209831BUc;
import X.C2244581CmT;
import X.C939510aRm;
import X.InterfaceC1340580ksf;
import X.InterfaceC2244621CmX;
import X.InterfaceC2244631CmY;
import X.InterfaceC2348861GqH;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.other.CfMomentCommonKv;
import com.ss.android.ugc.aweme.familiar.experiment.FamiliarMomentAndroidSettings;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS29S2000000_29;
import kotlin.jvm.internal.ALambdaS6S3000000_29;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class MomentPullExtendHeaderController implements InterfaceC2348861GqH, LifecycleOwner {
    public C1866670yZC a;
    public InterfaceC2244631CmY b;
    public View c;
    public final float d;
    public int e;
    public C2244581CmT f;
    public InterfaceC2244621CmX g;
    public boolean h;
    public long i;
    public boolean j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8934m;
    public final int n;
    public final int o;
    public final int p;

    @Override // X.InterfaceC2348861GqH
    public final float LJFF() {
        return 1.3f;
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJI() {
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJII() {
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC2348861GqH
    public final int LJIILLIIL() {
        return 0;
    }

    @Override // X.InterfaceC2348861GqH
    public final float LIZIZ() {
        return this.d;
    }

    @Override // X.InterfaceC2348861GqH
    public final int LJIIZILJ() {
        return this.n;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return (Lifecycle) this.f8934m.getValue();
    }

    public final void LJIJ() {
        ViewStub viewStub;
        InterfaceC2244631CmY interfaceC2244631CmY;
        if (this.b == null) {
            C939510aRm.LIZ("moment_pull", "initHeaderView");
            C1866670yZC c1866670yZC = this.a;
            if (c1866670yZC != null && (viewStub = c1866670yZC.LIZLLL) != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d10ab);
                KeyEvent.Callback callbackInflate = viewStub.inflate();
                if (callbackInflate instanceof InterfaceC2244631CmY) {
                    interfaceC2244631CmY = (InterfaceC2244631CmY) callbackInflate;
                } else {
                    interfaceC2244631CmY = null;
                }
                this.b = interfaceC2244631CmY;
                C1866670yZC c1866670yZC2 = this.a;
                if (c1866670yZC2 != null) {
                    c1866670yZC2.LIZLLL = null;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2348861GqH
    public final void LIZ() {
        IGoldBoosterService iGoldBoosterService;
        MutableLiveData mutableLiveDataLJIJJ;
        C1671020tTd c1671020tTd;
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.i81("MomentPullExtendHeaderController", true);
        }
        ICommonFeedService iCommonFeedService = (ICommonFeedService) this.l.getValue();
        if ((iCommonFeedService != null && (mutableLiveDataLJIJJ = iCommonFeedService.LJIJJ()) != null && (c1671020tTd = (C1671020tTd) mutableLiveDataLJIJJ.getValue()) != null && c1671020tTd.LIZIZ) || FeedPinchService.INSTANCE.getPinchService().isAnyViewInStableView() || (iGoldBoosterService = (IGoldBoosterService) this.k.getValue()) == null) {
            return;
        }
        iGoldBoosterService.setTaskPageEntranceVisibility(0);
    }

    public MomentPullExtendHeaderController() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.d = Math.min(ScreenUtils.getScreenWidth(appContextManager.getApplicationContext()), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 480, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(480));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(294));
        this.f8934m = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 71));
        this.n = UIUtils.getScreenHeight(appContextManager.getApplicationContext()) + StatusBarUtil.getStatusBarHeight();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((C1299090jnk) FamiliarMomentAndroidSettings.LIZ.getValue()).LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.o = iRoundToInt;
        this.p = iRoundToInt - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIILL(RelativeLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // X.InterfaceC2348861GqH
    public final boolean LIZLLL(int i) {
        if (Math.abs(i) >= this.o) {
            return true;
        }
        return false;
    }

    public static void LJIJJ(Context context) {
        IIMInternalService.Companion.getClass();
        Context contextLIZJ = C1844710xzm.LIZ().getUtilService().LIZJ(context);
        if (contextLIZJ == null) {
            contextLIZJ = context;
        }
        Intrinsics.checkNotNullExpressionValue(ActivityOptionsCompat.LIZIZ(R.anim.__res_0x7f01014f, 0, context), "makeCustomAnimation(...)");
        C1404970mYW.LIZIZ(contextLIZJ, new MomentPageEnterParamsBuilder(new ALambdaS29S2000000_29("message_icon_click", "message", 0)), null);
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.i81("MomentPullExtendHeaderController", false);
        }
        IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) this.k.getValue();
        if (iGoldBoosterService != null) {
            iGoldBoosterService.setTaskPageEntranceVisibility(8);
        }
    }

    @Override // X.InterfaceC2348861GqH
    public final View LJIILIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.c;
        if (view == null) {
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, ViewExtensionFunctionsKt.matchWrapLayoutParams());
            frameLayout.addView(new View(context), new ViewGroup.LayoutParams(-1, this.n));
            this.c = frameLayout;
            return frameLayout;
        }
        return view;
    }

    @Override // X.InterfaceC2348861GqH
    public final boolean LJ(float f, int i) {
        if (Math.abs(i) > this.d && f >= 0.0f) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2348861GqH
    public final void LJIIIZ(Context context, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHeaderOpen isTriggerByPull=");
        sb.append(z);
        StringBuilderCache.release(sb);
        ((Keva) CfMomentCommonKv.LIZ.getValue()).storeBoolean("msg_pull_enter", true);
        if (z) {
            str = "message_pull_down";
        } else {
            str = "message_icon_click";
        }
        LJIJI(context, str);
    }

    public final void LJIJI(Context context, String str) {
        Activity topActivity;
        IIMInternalService.Companion.getClass();
        Context contextLIZJ = C1844710xzm.LIZ().getUtilService().LIZJ(context);
        if ((!(contextLIZJ instanceof Activity) || (topActivity = (Activity) contextLIZJ) == null) && (topActivity = ActivityStack.getTopActivity()) == null) {
            return;
        }
        C1404970mYW.LIZIZ(contextLIZJ, new MomentPageEnterParamsBuilder(new ALambdaS6S3000000_29(str, "camera", "message", 0)), null);
        topActivity.overridePendingTransition(0, 0);
        C194921117s.LIZIZ.LJIILJJIL();
        InterfaceC2244621CmX interfaceC2244621CmX = this.g;
        if (interfaceC2244621CmX != null) {
            interfaceC2244621CmX.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC2348861GqH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(float r11, int r12) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.other.msgpull.MomentPullExtendHeaderController.LJIILJJIL(float, int):void");
    }
}
