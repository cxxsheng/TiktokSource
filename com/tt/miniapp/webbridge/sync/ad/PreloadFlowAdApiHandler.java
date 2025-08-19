package com.tt.miniapp.webbridge.sync.ad;

import X.AbstractC2223751Bty;
import X.C2223741Btx;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapp.ad.callback.BdpPreloadFlowAdResult;
import com.tt.miniapp.ad.service.BdpFlowAdService;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class PreloadFlowAdApiHandler extends AbstractC2223751Bty {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadFlowAdApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2223751Bty
    public void handleApi(C2223741Btx paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpFlowAdService bdpFlowAdService = (BdpFlowAdService) BdpManager.getInst().getService(BdpFlowAdService.class);
        BdpAppContext context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.unitId");
        bdpFlowAdService.preloadFlowAd(context, str, MapsKt__MapsKt.emptyMap(), false, LiveAudienceAvatarConfig.DEFAULT, new BdpPreloadFlowAdResult() { // from class: com.tt.miniapp.webbridge.sync.ad.PreloadFlowAdApiHandler.handleApi.1
            @Override // com.tt.miniapp.ad.callback.BdpPreloadFlowAdResult
            public void onResult(boolean z, Integer num, String str2) {
                if (z) {
                    PreloadFlowAdApiHandler.this.callbackOk();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload flowAd failed, errorCode=");
                sb.append(num);
                sb.append(", errorMsg=");
                sb.append(str2);
                BdpLogger.e("PreloadFlowAdApiHandler", StringBuilderCache.release(sb));
                if (num != null) {
                    if (num.intValue() == 3) {
                        PreloadFlowAdApiHandler.this.callbackRequestFail(str2, num.toString());
                        return;
                    }
                    if (num.intValue() == 1) {
                        PreloadFlowAdApiHandler.this.callbackRepeatPreload();
                        return;
                    } else if (num.intValue() != 2 && num.intValue() != 7) {
                        if (num.intValue() == 5) {
                            PreloadFlowAdApiHandler.this.callbackAdDisabled();
                            return;
                        }
                    } else {
                        PreloadFlowAdApiHandler.this.callbackUnitIdInvalid();
                        return;
                    }
                }
                PreloadFlowAdApiHandler preloadFlowAdApiHandler = PreloadFlowAdApiHandler.this;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("errorCode=");
                sb2.append(num);
                sb2.append(", errorMsg=");
                sb2.append(str2);
                preloadFlowAdApiHandler.callbackInternalError(StringBuilderCache.release(sb2));
            }
        });
    }
}
