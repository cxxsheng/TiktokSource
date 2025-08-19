package com.ss.android.ugc.aweme.fund.redpacket.service;

import X.C1AYJ;
import X.C2185541AYr;
import X.InterfaceC1421980mzx;
import android.app.Activity;
import android.widget.ImageView;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCommonConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketUtilService implements IRedPacketUtilService {
    public static volatile RedPacketUtilService LIZ;

    public static RedPacketUtilService LIZIZ() {
        if (LIZ == null) {
            synchronized (RedPacketUtilService.class) {
                if (LIZ == null) {
                    LIZ = new RedPacketUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public final boolean canShowVideoRedPacket() {
        IMRedPacketCommonConfig.LIZ.getClass();
        return IMRedPacketCommonConfig.LIZ().getShowVideoRedPacket();
    }

    public static IRedPacketUtilService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRedPacketUtilService.class, false);
        if (serviceFromMap != null) {
            return (IRedPacketUtilService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public final void registerLiveXBridge() {
        IMLog.i("register im live x-bridge");
        ((InterfaceC1421980mzx) AnnieEnv.LIZIZ(InterfaceC1421980mzx.class)).registerExternalMethodFactory(new BaseJSBridgeMethodFactory() { // from class: X.19XC
            public final String LIZ = "redpacket";

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final String getBusinessType() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatefulMethod.Provider> provideStateFulFragmentMethods(HybridFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return MapsKt__MapsKt.mapOf(TuplesKt.to("getIMGroupsList", new BaseStatefulMethod.Provider() { // from class: X.19XD
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return new C1847740y4f();
                    }
                }), TuplesKt.to("shareRedPacket", new BaseStatefulMethod.Provider() { // from class: X.19XE
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return new C19XF();
                    }
                }));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public final boolean isInRedPacket(Activity activity) {
        C1AYJ.LIZ.getClass();
        if ((C1AYJ.LJFF != -1 && C1AYJ.LJ == null) || (activity instanceof RedPacketReceiveActivity)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public final void getRedPacketShareIm(String str, String str2, String str3, SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
        RedPacketApi.LIZ.getClass();
        RedPacketApi.Companion.LIZLLL(str, str2, sharePackage, function1);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public final void setGeckoImage(ImageView imageView, String str, String imageName, String callerId, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        C2185541AYr.LJ(imageView, str, imageName, callerId, function0);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public final void setGeckoRadiusImage(RemoteImageView remoteImageView, String str, String imageName, float f, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        C2185541AYr.LJI(remoteImageView, str, imageName, f, function0);
    }
}
