package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle;

import X.C1725270ut8;
import X.C1725460utR;
import X.C1725470utS;
import X.C1736990vC2;
import X.InterfaceC1725230ut4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMTickleDownloadSafeSwitch;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TickleMsgHandlerKt {
    public static final boolean LIZ(InterfaceC1725230ut4 interfaceC1725230ut4, final String from, final Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((Boolean) IMTickleDownloadSafeSwitch.LIZ.getValue()).booleanValue() || !(interfaceC1725230ut4 instanceof C1725270ut8)) {
            return false;
        }
        final C1725470utS c1725470utS = ((C1725270ut8) interfaceC1725230ut4).LIZ;
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadTicklePlaySource from:");
        sb.append(from);
        sb.append(" thread: ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" lottieName: ");
        sb.append(c1725470utS.LJIIIIZZ);
        sb.append(" start");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
        CommonResourceManager.LIZIZ(c1725470utS.LJIIIIZZ, CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue(), new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleMsgHandlerKt$tryDownloadTicklePlaySource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                boolean zBooleanValue = bool.booleanValue();
                String str2 = str;
                IMModuleTag iMModuleTag2 = IMModuleTag.IM_TICKLE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadTicklePlaySource from:");
                sb2.append(from);
                sb2.append(" thread: ");
                sb2.append(ThreadMethodProxy.currentThread().getName());
                sb2.append(" lottieName: ");
                sb2.append(c1725470utS.LJIIIIZZ);
                sb2.append(" success: ");
                sb2.append(zBooleanValue);
                sb2.append(" reason: ");
                sb2.append(str2);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                if (!zBooleanValue) {
                    C1725460utR.LIZLLL(false, c1725470utS, 1, str2);
                }
                callback.invoke(Boolean.valueOf(zBooleanValue), str2);
                return Unit.INSTANCE;
            }
        });
        return true;
    }
}
