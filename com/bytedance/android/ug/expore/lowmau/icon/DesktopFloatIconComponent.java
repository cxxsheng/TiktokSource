package com.bytedance.android.ug.expore.lowmau.icon;

import X.C1690660tzJ;
import X.C2165608Tr;
import X.HandlerC2165308To;
import X.InterfaceC1659530tB6;
import Y.AConsumerS92S0100000_4;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconComponent;
import com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconExp;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class DesktopFloatIconComponent extends AbsFeedComponent implements IVideoFloatManager.VideoFloatManagerListener {
    public static final /* synthetic */ int A = 0;
    public FloatWinMgr j;
    public C2165608Tr k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7300m;
    public final Pair<Integer, Integer> n;
    public final Pair<Integer, Integer> o;
    public final Pair<Integer, Integer> p;
    public boolean q;
    public String r;
    public WeakReference<LinearLayout> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7301t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public boolean y;
    public final HandlerC2165308To z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "DesktopFloatIconComponent";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void onClick() {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void onMuteButtonClick(boolean z) {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void onReturnClick() {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void onShow() {
        this.y = true;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void LJI() {
        IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewReleased(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        LJLJJLL("onCurrentPageDataChange");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        QmiHandler.removeCallbacksAndMessages2(this.z, null);
        IMiddlewareLiveVideoFloatWindowService iMiddlewareLiveVideoFloatWindowService = (IMiddlewareLiveVideoFloatWindowService) this.u.getValue();
        if (iMiddlewareLiveVideoFloatWindowService != null) {
            iMiddlewareLiveVideoFloatWindowService.removeFloatManagerListenerForOuter(this);
        }
        ((CompositeDisposable) this.f7301t.getValue()).clear();
    }

    public final boolean LJLIL() {
        String aid;
        boolean z;
        boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        boolean zLIZLLL = ((ILiveHostOuterService) this.v.getValue()).LIZLLL();
        if (!((IXrtcProxyService) this.w.getValue()).LIZ() && !((IXrtcProxyService) this.w.getValue()).isInAvCall()) {
            z = false;
        } else {
            z = true;
        }
        boolean zLJIIL = ((IPadPIPService) this.x.getValue()).LJIIL();
        if (!zIsAppBackground || !Intrinsics.areEqual(aid, DesktopFloatIconHelper.LIZ) || zLIZLLL || this.y || z || zLJIIL) {
            return false;
        }
        return true;
    }

    public final void LJLJI() {
        LinearLayout linearLayout;
        int i;
        WeakReference<LinearLayout> weakReference = this.s;
        if (weakReference != null && (linearLayout = weakReference.get()) != null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.h18);
            if (appCompatImageView != null) {
                if (this.q) {
                    i = R.drawable.__res_0x7f082ae7;
                } else {
                    i = R.drawable.__res_0x7f082add;
                }
                appCompatImageView.setImageResource(i);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.title);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.cy_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
        FloatWinMgr floatWinMgr = this.j;
        if (floatWinMgr != null) {
            floatWinMgr.LJIIJJI(this.o.getFirst().intValue(), this.o.getSecond().intValue());
        }
        FloatWinMgr floatWinMgr2 = this.j;
        if (floatWinMgr2 != null) {
            floatWinMgr2.LIZ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void onClose(boolean z) {
        this.y = false;
    }

    public final void LJLJJLL(String str) {
        String aid;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        DesktopFloatIconHelper.LIZ = aid;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        LJLJJLL("handleResumeP");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        LJLJJLL("onPageSelected");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onConfigurationChanged(Configuration configuration) {
        FloatWinMgr floatWinMgr;
        FloatWinMgr floatWinMgr2 = this.j;
        if (floatWinMgr2 != null && floatWinMgr2.LJ() && (floatWinMgr = this.j) != null) {
            floatWinMgr.LIZ();
        }
    }

    public final void LJJZ(ViewGroup viewGroup) {
        float f;
        if (this.f7300m) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                LJJZ((ViewGroup) childAt);
            } else {
                childAt.setAlpha(f);
            }
            childAt.setAlpha(f);
        }
    }

    public final boolean LJL(boolean z) {
        LinearLayout linearLayout;
        if (!this.f7300m) {
            this.f7300m = true;
            WeakReference<LinearLayout> weakReference = this.s;
            if (weakReference != null && (linearLayout = weakReference.get()) != null) {
                LJJZ(linearLayout);
            }
            QmiHandler.removeMessages2(this.z, 3);
            QmiHandler.removeMessages2(this.z, 5);
            if (z) {
                sendEmptyMessageDelayed(5, PageSessionHandleDelay.DEFAULT);
            }
            return true;
        }
        QmiHandler.removeMessages2(this.z, 5);
        if (z) {
            sendEmptyMessageDelayed(5, PageSessionHandleDelay.DEFAULT);
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopFloatIconComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f7300m = true;
        float f = 52;
        this.n = new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 189, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        this.o = new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        this.p = new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        this.q = true;
        this.f7301t = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(85));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(86));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(17));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(6));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(87));
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.08To
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                FloatWinMgr floatWinMgr;
                LinearLayout linearLayout;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            DesktopFloatIconComponent desktopFloatIconComponent = this.r;
                            if (desktopFloatIconComponent.f7300m) {
                                desktopFloatIconComponent.f7300m = false;
                                WeakReference<LinearLayout> weakReference = desktopFloatIconComponent.s;
                                if (weakReference != null && (linearLayout = weakReference.get()) != null) {
                                    this.r.LJJZ(linearLayout);
                                }
                                if (!((Boolean) DesktopFloatIconExp.LIZLLL.getValue()).booleanValue()) {
                                    DesktopFloatIconComponent desktopFloatIconComponent2 = this.r;
                                    desktopFloatIconComponent2.l = false;
                                    desktopFloatIconComponent2.LJLJI();
                                }
                                QmiHandler.removeMessages2(this, 5);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!this.r.LJLIL()) {
                        FloatWinMgr floatWinMgr2 = this.r.j;
                        if (floatWinMgr2 != null) {
                            floatWinMgr2.LIZIZ(null, null);
                        }
                        QmiHandler.removeMessages2(this, 4);
                        return;
                    }
                    sendEmptyMessageDelayed(4, 200L);
                    return;
                }
                FloatWinMgr floatWinMgr3 = this.r.j;
                if (floatWinMgr3 == null || !floatWinMgr3.LJ() || (floatWinMgr = this.r.j) == null) {
                    return;
                }
                floatWinMgr.LIZIZ(null, null);
            }
        };
        QmiHandler.setName2(transmitHandler, "DesktopFloatIconComponent_<init>_mHandler");
        this.z = (HandlerC2165308To) transmitHandler;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b9 A[Catch: all -> 0x00e8, TryCatch #0 {all -> 0x00e8, blocks: (B:3:0x0005, B:5:0x0016, B:7:0x001c, B:11:0x0028, B:64:0x00de, B:66:0x00e4, B:14:0x0034, B:16:0x003a, B:17:0x0042, B:19:0x004a, B:21:0x0050, B:23:0x0057, B:24:0x005b, B:26:0x005f, B:53:0x00b1, B:55:0x00b9, B:29:0x0068, B:60:0x00cd, B:32:0x0071, B:35:0x007a, B:38:0x0081, B:41:0x008a, B:44:0x0093, B:47:0x009c, B:50:0x00a7, B:57:0x00c3, B:61:0x00d4), top: B:71:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJL(com.bytedance.dux.widget.DuxRadiusImageView r8) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconComponent.LJLJL(com.bytedance.dux.widget.DuxRadiusImageView):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (!((Boolean) DesktopFloatIconExp.LIZJ.getValue()).booleanValue()) {
            return;
        }
        IMiddlewareLiveVideoFloatWindowService iMiddlewareLiveVideoFloatWindowService = (IMiddlewareLiveVideoFloatWindowService) this.u.getValue();
        if (iMiddlewareLiveVideoFloatWindowService != null) {
            iMiddlewareLiveVideoFloatWindowService.addFloatManagerListenerForOuter(this);
        }
        ((CompositeDisposable) this.f7301t.getValue()).add(AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(this, 81), 3)));
    }

    public static void LJLL(View view, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setShape(0);
        if (z) {
            gradientDrawable.setCornerRadius(fRoundToInt);
        } else {
            gradientDrawable.setCornerRadii(new float[]{fRoundToInt, fRoundToInt, 0.0f, 0.0f, 0.0f, 0.0f, fRoundToInt, fRoundToInt});
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        view.setBackground(gradientDrawable);
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void LIZIZ(int i, int i2, int i3, int i4) {
        IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onShow(this, i, i2, i3, i4);
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void LJJIJLIJ(int i, int i2, int i3, int i4) {
        IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewPositionChanged(this, i, i2, i3, i4);
    }
}
