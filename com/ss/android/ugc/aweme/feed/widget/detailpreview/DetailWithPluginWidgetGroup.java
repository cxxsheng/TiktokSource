package com.ss.android.ugc.aweme.feed.widget.detailpreview;

import X.AbstractC925730a5Y;
import X.C14HE;
import X.C1503405np;
import X.C1621630sBy;
import X.C917680ZsZ;
import X.C920003bv;
import X.C920120ZwV;
import X.C923440a1r;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS109S0100000_22;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCheckAliveWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.LivePreviewGuideWidgetV2;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes16.dex */
public final class DetailWithPluginWidgetGroup extends AbstractC925730a5Y {
    public static final /* synthetic */ int q = 0;
    public Disposable o;
    public ImageView p;

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d21f7;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.tqq;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        registerAction.invoke(LivePreviewCheckAliveWidget.class);
        registerAction.invoke(LivePreviewGuideWidgetV2.class);
        registerAction.invoke(C923440a1r.class);
        registerAction.invoke(LivePreviewNickNameWidget.class);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        ImageView imageView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup viewGroup = this.containerView;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dx5);
        } else {
            imageView = null;
        }
        this.p = imageView;
        boolean z = Eh() instanceof C920120ZwV;
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        if (!C14HE.LJIILIIL) {
            ImageView imageView2 = this.p;
            if (imageView2 != null) {
                layoutParams = imageView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin += UIUtils.getStatusBarHeight(this.context);
                }
            } else {
                marginLayoutParams2 = null;
            }
            ImageView imageView3 = this.p;
            if (imageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, marginLayoutParams2);
            }
        }
        ImageView imageView4 = this.p;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS40S0100000_2(this, 2171));
        }
        if (C14HE.LJIIJJI() == 0) {
            ImageView imageView5 = this.p;
            if (imageView5 != null) {
                layoutParams2 = imageView5.getLayoutParams();
            }
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + C1503405np.LIZ(C1621630sBy.LJI());
            }
        }
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        Boolean bool = Boolean.TRUE;
        this.o = iLiveOuterServiceLLLLLLIL.LJJLIIIJL(bool, bool).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 492), 180));
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS40S0100000_2(this, 2172));
        }
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return !C917680ZsZ.LIZ();
    }
}
