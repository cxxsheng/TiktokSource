package com.bytedance.ies.ugc.aweme.hangout.service;

import X.C11IY;
import X.InterfaceC1110430etS;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PhotosDetailWidgetBarHandlerImpl implements C11IY {
    public static final PhotosDetailWidgetBarHandlerImpl LIZ = new PhotosDetailWidgetBarHandlerImpl();

    @Override // X.C11IY
    public final void LIZLLL(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Lazy lazy = HangoutWidgetUtils.LIZ;
    }

    @Override // X.C11IY
    public final void LIZIZ(Map<String, ? extends Object> map) {
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        DesktopRequestData desktopRequestDataLJFF = LJFF(map);
        desktopAppManager.getClass();
        DesktopAppManager.LJIIZILJ(true, desktopRequestDataLJFF);
    }

    public static DesktopRequestData LJFF(Map map) {
        JSONObject jSONObjectLJJIII;
        if (map != null) {
            jSONObjectLJJIII = CommonUtilsKt.LJJIII(map);
        } else {
            jSONObjectLJJIII = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        return new DesktopRequestData("homepage_hangout", "photos_detail_fixed_bar", "", "passAll", "0", StringBuilderCache.release(sb), jSONObjectLJJIII);
    }

    @Override // X.C11IY
    public final void LIZJ(Object listener) {
        InterfaceC1110430etS interfaceC1110430etS;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if ((listener instanceof InterfaceC1110430etS) && (interfaceC1110430etS = (InterfaceC1110430etS) listener) != null) {
            HangoutWidgetGuideServiceImpl hangoutWidgetGuideServiceImpl = HangoutWidgetGuideServiceImpl.a;
            IDesktopAppService iDesktopAppService = (IDesktopAppService) HangoutWidgetGuideServiceImpl.g.getValue();
            if (iDesktopAppService != null) {
                iDesktopAppService.LJIILIIL("homepage_hangout", "photos_detail_fixed_bar", interfaceC1110430etS);
            }
        }
    }

    @Override // X.C11IY
    public final void LJ(Object listener) {
        InterfaceC1110430etS interfaceC1110430etS;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if ((listener instanceof InterfaceC1110430etS) && (interfaceC1110430etS = (InterfaceC1110430etS) listener) != null) {
            HangoutWidgetGuideServiceImpl hangoutWidgetGuideServiceImpl = HangoutWidgetGuideServiceImpl.a;
            IDesktopAppService iDesktopAppService = (IDesktopAppService) HangoutWidgetGuideServiceImpl.g.getValue();
            if (iDesktopAppService != null) {
                iDesktopAppService.LJIILL("homepage_hangout", "photos_detail_fixed_bar", interfaceC1110430etS);
            }
        }
    }

    @Override // X.C11IY
    public final void LIZ(Map<String, ? extends Object> map, Function1<? super Boolean, Unit> function1) {
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        DesktopRequestData desktopRequestDataLJFF = LJFF(map);
        ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(function1, (Function1<? super Boolean, Unit>) 5);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestDataLJFF, null, true, null, aLambdaS941S0100000_4);
    }
}
