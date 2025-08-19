package com.ss.android.ugc.aweme.closefriends.moment3.utils;

import X.InterfaceC1404360mXX;
import Y.AConsumerS116S0100000_29;
import Y.AOSubscribeS33S1000000_12;
import com.ss.android.ugc.aweme.closefriends.CloseUtils;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes24.dex */
public final class MomentDeleteUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(IMomentPublishModel iMomentPublishModel) {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        InterfaceC1404360mXX momentComponentService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (momentComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getMomentComponentService()) != null) {
            momentComponentService.LIZ();
            MomentPublishManager momentPublishManager = MomentPublishManager.LIZ;
            if (momentPublishManager != null && momentPublishManager.isTaskRunning(iMomentPublishModel)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(IMomentPublishModel iMomentPublishModel, Function0 function0) {
        if (iMomentPublishModel == null) {
            return;
        }
        CloseUtils.LIZ(iMomentPublishModel, new ALambdaS860S0100000_29(function0, (Function0<Unit>) 193));
    }

    public static void LIZIZ(Function1 function1, String str, Function0 function0) {
        Observable.create(new AOSubscribeS33S1000000_12(str, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS885S0100000_1(function1, (Function1<? super Boolean, Unit>) 83), 43), new AConsumerS116S0100000_29((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 156), 43));
    }
}
