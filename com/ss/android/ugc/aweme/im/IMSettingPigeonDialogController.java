package com.ss.android.ugc.aweme.im;

import X.C19270310Kk;
import X.C2252011CyS;
import X.C855730Xaq;
import X.InterfaceC2252031CyU;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.ui.SettingPigeonSwitchDialog;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IMSettingPigeonDialogController {
    public static final /* synthetic */ int LIZJ = 0;
    public final InterfaceC2252031CyU LIZ;
    public final AtomicInteger LIZIZ;

    public IMSettingPigeonDialogController(C2252011CyS host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
        IMSettingPigeonSwitchStatus iMSettingPigeonSwitchStatus = IMSettingPigeonSwitchStatus.HIDE;
        AtomicInteger atomicInteger = new AtomicInteger(iMSettingPigeonSwitchStatus.getValue());
        this.LIZIZ = atomicInteger;
        atomicInteger.set(C855730Xaq.LIZJ.LIZ(iMSettingPigeonSwitchStatus.getValue(), "im_to_pigeon_switch"));
    }

    public final void LIZ(View view, final SettingPigeonSwitchDialog dialog) {
        final int value;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Boolean boolIsPigeonSwitchChecked = dialog.isPigeonSwitchChecked();
        if (boolIsPigeonSwitchChecked != null) {
            final boolean zBooleanValue = boolIsPigeonSwitchChecked.booleanValue();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZ = IMExtensionsKt.LIZ(context);
            if (activityLIZ != null && !activityLIZ.isFinishing()) {
                if (zBooleanValue) {
                    value = IMSettingPigeonSwitchStatus.CLOSE.getValue();
                } else {
                    value = IMSettingPigeonSwitchStatus.OPEN.getValue();
                }
                Intrinsics.checkNotNullExpressionValue(C19270310Kk.LIZIZ.LIZJ().LIZIZ(value, "im_to_pigeon_switch").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.IMSettingPigeonDialogController$handleModifyImToPigeonSwitch$disposable$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                        BaseResponse rsp = baseResponse;
                        Intrinsics.checkNotNullParameter(rsp, "rsp");
                        IMLog2.LJIIJ(IMModuleTag.IM_TO_PIGEON, "IMSettingPigeonDialogController_handleModifyImToPigeonSwitch", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("resp", rsp.toString())));
                        IMSettingPigeonDialogController iMSettingPigeonDialogController = this.this$0;
                        int i = value;
                        iMSettingPigeonDialogController.LIZIZ.set(i);
                        C855730Xaq.LIZJ.LIZLLL(i, "im_to_pigeon_switch");
                        dialog.setPigeonSwitchChecked(!zBooleanValue);
                        this.this$0.LIZ.LIZ(value);
                        return Unit.INSTANCE;
                    }
                }, 26), new AConsumerS135S0100000_48((Function1) AFLambdaS367S0000000_13.get$arr$(84), 26)), "subscribe(...)");
            }
        }
    }
}
