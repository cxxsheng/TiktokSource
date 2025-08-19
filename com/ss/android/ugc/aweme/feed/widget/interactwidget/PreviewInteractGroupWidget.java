package com.ss.android.ugc.aweme.feed.widget.interactwidget;

import X.AbstractC925730a5Y;
import X.C917290Zrw;
import X.C920120ZwV;
import X.C922050Zzc;
import X.InterfaceC925600a5L;
import Y.AConsumerS109S0100000_22;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.LivePreviewInteractConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes16.dex */
public final class PreviewInteractGroupWidget extends AbstractC925730a5Y {
    public static final LivePreviewInteractConfig p;
    public Disposable o;

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (p.LIZJ()) {
            return R.layout.__res_0x7f0d225c;
        }
        return R.layout.__res_0x7f0d225b;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if (unRecyclableData != null) {
            unRecyclableData.LJIILLIIL = false;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        if (p.LIZJ()) {
            return R.id.o69;
        }
        return R.id.o68;
    }

    static {
        new C917290Zrw();
        Lazy lazy = ServiceCache.LIZ;
        p = (LivePreviewInteractConfig) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue("live_preview_lite_interaction_config", new LivePreviewInteractConfig());
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.Wh();
        this.o = Eh().fl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 532), CameraPositionSearchWaitTime.DEFAULT));
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.o_0_res_0x7f0a6596);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (p.LIZIZ() > 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r1.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        registerAction.invoke(PreviewInteractShareWidget.class);
        registerAction.invoke(PreviewInteractLikeWidget.class);
        registerAction.invoke(PreviewInteractDislikeWidget.class);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        C920120ZwV c920120ZwV;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (vHPreviewContext instanceof C920120ZwV) {
            c920120ZwV = (C920120ZwV) vHPreviewContext;
        } else {
            c920120ZwV = null;
        }
        if (c920120ZwV == null || (aweme = c920120ZwV.x2) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isHardAd()) {
            return true;
        }
        return false;
    }
}
