package com.ss.android.ugc.aweme.privacy;

import X.C0IJF;
import Y.AConsumerS106S0100000_19;
import android.graphics.Bitmap;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS106S0110000_40;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class WaterMarkHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Function2 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLJI = C0IJF.LJIIL().LJI(AppContextManager.INSTANCE.getApplicationContext(), "last_user_setting_version", "");
        SettingApi settingApi = (SettingApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(SettingApi.class);
        Intrinsics.checkNotNull(strLJI);
        settingApi.getItem(strLJI).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<PushSettings, Unit>() { // from class: com.ss.android.ugc.aweme.privacy.WaterMarkHelper$getStatusFromNet$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PushSettings pushSettings) {
                PushSettings pushSettings2 = pushSettings;
                if (pushSettings2 != null) {
                    Function2<Boolean, Boolean, Unit> function2 = callback;
                    Boolean bool = Boolean.TRUE;
                    boolean z = true;
                    if (pushSettings2.d != 1) {
                        z = false;
                    }
                    function2.invoke(bool, Boolean.valueOf(z));
                } else {
                    Function2<Boolean, Boolean, Unit> function22 = callback;
                    Boolean bool2 = Boolean.FALSE;
                    function22.invoke(bool2, bool2);
                }
                return Unit.INSTANCE;
            }
        }, 189), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.privacy.WaterMarkHelper$getStatusFromNet$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Function2<Boolean, Boolean, Unit> function2 = callback;
                Boolean bool = Boolean.FALSE;
                function2.invoke(bool, bool);
                return Unit.INSTANCE;
            }
        }, 189));
    }

    public static void LIZIZ(boolean z, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((SettingApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(SettingApi.class)).setItem("save_with_watermark", z ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS106S0110000_40(z, (boolean) callback, (Function1<? super Boolean, Unit>) 1), 189), new AConsumerS106S0100000_19((Function1) new ALambdaS886S0100000_2(callback, (Function1<? super Bitmap, Unit>) 327), 189));
    }
}
