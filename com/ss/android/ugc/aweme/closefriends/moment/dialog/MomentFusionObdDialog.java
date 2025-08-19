package com.ss.android.ugc.aweme.closefriends.moment.dialog;

import X.C039I;
import X.C03WM;
import X.C107F;
import X.C19362310iI;
import Y.AConsumerS125S0100000_38;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MomentFusionObdDialog extends BottomSheetDialogFragment {
    public static final C107F Companion = new Object() { // from class: X.107F
    };
    public final Lazy enterFrom$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 143));

    public final void quit() {
        dismissAllowingStateLoss();
    }

    private final String getEnterFrom() {
        return (String) this.enterFrom$delegate.getValue();
    }

    private final void submitShow() {
        C039I.LIZIZ = true;
        if (C039I.LIZ == null) {
            C039I.LIZ = new CompositeDisposable();
        }
        Disposable disposableSubscribe = RxExtKt.LIZ(C19362310iI.LIZIZ.LJIILL().LIZ(new C03WM(24, null))).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(119), 29), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(274), 29));
        CompositeDisposable compositeDisposable = C039I.LIZ;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_upgrade_window_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentFusionObdDialog", "com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentFusionObdDialog", "submitShow", "()V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f12077b);
    }

    private final void initView(View view) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gmx);
        if (textView != null) {
            String stringValue = SettingsManager.getInstance().getStringValue("moment_fusion_obd_dialog_title", "现在起，你发布的内容支持评论了✨");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            textView.setText(stringValue);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gmw);
        if (textView2 != null) {
            String stringValue2 = SettingsManager.getInstance().getStringValue("moment_fusion_obd_dialog_subtitle", "你的朋友可以看到彼此的点赞和评论");
            Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
            textView2.setText(stringValue2);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fpy);
        if (textView3 != null) {
            String stringValue3 = SettingsManager.getInstance().getStringValue("moment_fusion_obd_dialog_confirm", "我知道了");
            Intrinsics.checkNotNullExpressionValue(stringValue3, "getStringValue(...)");
            textView3.setText(stringValue3);
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView3, new ALambdaS922S0100000_38(this, 189));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, BuildConfig.VERSION_CODE));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        submitShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d261f, viewGroup, false);
    }
}
