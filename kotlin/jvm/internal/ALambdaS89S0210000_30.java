package kotlin.jvm.internal;

import X.AbstractC1461890o2K;
import X.C1461940o2P;
import X.C1469960oFL;
import X.C1471820oIL;
import X.C1471910oIU;
import X.C1473370oKq;
import X.C268930AZc;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceLynxExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.ExplainCardAnimType;
import com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS89S0210000_30 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS89S0210000_30 aLambdaS89S0210000_30) {
        C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD).LJIIL(null, "toolbar_anim_finish");
        ((AudienceMiniAppAppLogContextService) ((AudienceExplainCardContextService) aLambdaS89S0210000_30.l1).getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLivePopupCardShowAnimEnd(aLambdaS89S0210000_30.z2, false, ExplainCardAnimType.SMALL_CARD);
        ((C1471910oIU) aLambdaS89S0210000_30.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS89S0210000_30 aLambdaS89S0210000_30) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        ((AudienceMiniAppAppLogContextService) ((AudienceLynxExplainCardContextService) aLambdaS89S0210000_30.l1).getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLivePopupCardShowAnimEnd(aLambdaS89S0210000_30.z2, true, ExplainCardAnimType.SMALL_CARD);
        C1471820oIL c1471820oIL = ((AudienceLynxExplainCardContextService) aLambdaS89S0210000_30.l1).a;
        if (c1471820oIL != null) {
            JSONObject jSONObject = (JSONObject) aLambdaS89S0210000_30.l0;
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            c1471820oIL.LIZJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS89S0210000_30 aLambdaS89S0210000_30) {
        Object obj;
        long cardId;
        ShelfCardInfo shelfCardInfoLIZ;
        C268930AZc.LIZJ("AudienceExplainCardContextService", "click explain card");
        AudienceMiniAppAppLogContextService audienceMiniAppAppLogContextService = (AudienceMiniAppAppLogContextService) ((AudienceExplainCardContextService) aLambdaS89S0210000_30.l1).getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class);
        MountedMiniAppSource mountedMiniAppSource = (MountedMiniAppSource) aLambdaS89S0210000_30.l0;
        boolean z = aLambdaS89S0210000_30.z2;
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        audienceMiniAppAppLogContextService.reportMpLivePopupCardClick(mountedMiniAppSource, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("if_high_intention_trigger", obj)));
        AudienceLaunchContextService audienceLaunchContextService = (AudienceLaunchContextService) ((AudienceExplainCardContextService) aLambdaS89S0210000_30.l1).getOpenPlatformContext().LIZIZ(AudienceLaunchContextService.class);
        MountedMiniAppSource mountedMiniAppSource2 = (MountedMiniAppSource) aLambdaS89S0210000_30.l0;
        if (!aLambdaS89S0210000_30.z2) {
            str = "0";
        }
        audienceLaunchContextService.openMiniApp(mountedMiniAppSource2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("if_high_intention_trigger", str)));
        AudienceShelfInfoService audienceShelfInfoService = (AudienceShelfInfoService) ((AudienceExplainCardContextService) aLambdaS89S0210000_30.l1).getOpenPlatformContext().LIZIZ(AudienceShelfInfoService.class);
        AbstractC1461890o2K.d.getClass();
        ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
        if (shelfInfoLIZIZ != null && (shelfCardInfoLIZ = C1469960oFL.LIZ(shelfInfoLIZIZ)) != null) {
            cardId = shelfCardInfoLIZ.getCardId();
        } else {
            cardId = 0;
        }
        audienceShelfInfoService.LJIIJ(1, cardId);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0210000_30(AudienceExplainCardContextService audienceExplainCardContextService, boolean z, C1471910oIU c1471910oIU, int i) {
        super(0);
        this.$t = i;
        this.l1 = audienceExplainCardContextService;
        this.z2 = z;
        this.l0 = c1471910oIU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0210000_30(AudienceExplainCardContextService audienceExplainCardContextService, MountedMiniAppSource mountedMiniAppSource, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = audienceExplainCardContextService;
        this.l0 = mountedMiniAppSource;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0210000_30(AudienceLynxExplainCardContextService audienceLynxExplainCardContextService, boolean z, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = audienceLynxExplainCardContextService;
        this.z2 = z;
        this.l0 = jSONObject;
    }
}
