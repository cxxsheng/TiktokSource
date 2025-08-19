package kotlin.jvm.internal;

import X.C1002310c54;
import X.C1015280cPz;
import X.C15L6;
import X.C16MM;
import X.C2340461Gcj;
import X.C2340471Gck;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListListingPresenter;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.im.sparktoyguide.GuideRewardPopupKt;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class ALambdaS218S1100000_42 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS218S1100000_42 aLambdaS218S1100000_42) {
        ((PoiPublishExtension) aLambdaS218S1100000_42.l1).LJJ(aLambdaS218S1100000_42.s0, "quit");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS218S1100000_42 aLambdaS218S1100000_42) {
        GuideRewardPopupKt.LIZIZ(new C15L6(aLambdaS218S1100000_42.s0, false, null, null), (Function1) aLambdaS218S1100000_42.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS218S1100000_42 aLambdaS218S1100000_42) {
        String str = aLambdaS218S1100000_42.s0;
        if (str != null && str.length() != 0) {
            ECToast.INSTANCE.showToast(((LivePromotionListListingPresenter) aLambdaS218S1100000_42.l1).getQContext().context(), aLambdaS218S1100000_42.s0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS218S1100000_42 aLambdaS218S1100000_42) {
        HostServiceUtilsKt.LJJJJI().openSchema(LiveLifeSaaSUtil.LIZLLL().getCurrentActivity(), aLambdaS218S1100000_42.s0);
        if (C2340471Gck.LIZJ(((C16MM) aLambdaS218S1100000_42.l1).getClickEventName()) && (((C16MM) aLambdaS218S1100000_42.l1).getClickEventParams() instanceof Map)) {
            String clickEventName = ((C16MM) aLambdaS218S1100000_42.l1).getClickEventName();
            if (clickEventName == null) {
                clickEventName = "";
            }
            Object clickEventParams = ((C16MM) aLambdaS218S1100000_42.l1).getClickEventParams();
            Intrinsics.checkNotNull(clickEventParams, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            C1015280cPz.LIZJ(clickEventName, (Map) clickEventParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS218S1100000_42 aLambdaS218S1100000_42) {
        SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), aLambdaS218S1100000_42.s0).open();
        if (C2340461Gcj.LIZJ(((C16MM) aLambdaS218S1100000_42.l1).getClickEventName()) && (((C16MM) aLambdaS218S1100000_42.l1).getClickEventParams() instanceof Map)) {
            String clickEventName = ((C16MM) aLambdaS218S1100000_42.l1).getClickEventName();
            if (clickEventName == null) {
                clickEventName = "";
            }
            Object clickEventParams = ((C16MM) aLambdaS218S1100000_42.l1).getClickEventParams();
            Intrinsics.checkNotNull(clickEventParams, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            C1002310c54.LIZJ(clickEventName, (Map) clickEventParams);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS218S1100000_42(String str, LivePromotionListListingPresenter livePromotionListListingPresenter, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = livePromotionListListingPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS218S1100000_42(String str, C16MM c16mm, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c16mm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS218S1100000_42(String str, String str2, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS218S1100000_42(PoiPublishExtension poiPublishExtension, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = poiPublishExtension;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS218S1100000_42(String str, Object obj, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }
}
