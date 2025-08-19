package com.ss.android.ugc.aweme.qrcode.aigc.vm;

import X.C03WC;
import Y.AConsumerS100S0100000_13;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.qrcode.experiments.QRCodeTemplateConfig;
import com.ss.android.ugc.aweme.qrcode.userqr.vm.QRStyleManager;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class QRPreviewFragmentVM extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
    }

    public final void Yk1(QRStyleModel bean, Function0<Unit> onSuccess) {
        String templateTrackEvent;
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "change_style_page");
        QRCodeTemplateConfig template = bean.getTemplate();
        if (template != null) {
            templateTrackEvent = template.getTemplateTrackEvent();
        } else {
            templateTrackEvent = null;
        }
        eventMapBuilderNewBuilder.appendParam("qr_code_style", templateTrackEvent);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code_style", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.aigc.vm.QRPreviewFragmentVM", "com.ss.android.ugc.aweme.qrcode.aigc.vm.QRPreviewFragmentVM", "setQR", "(Lcom/ss/android/ugc/aweme/qrcode/data/QRStyleModel;Lkotlin/jvm/functions/Function0;)V", "0");
        C03WC.LIZ(QRStyleManager.LIZ(bean, "style_preview").subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(onSuccess, (Function0<Unit>) 626), 97), new AConsumerS100S0100000_13((Function1) AFLambdaS356S0000000_4.get$arr$(533), 97)), this.a);
    }
}
