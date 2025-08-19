package kotlin.jvm.internal;

import X.C19542011Qx;
import X.C19545211Sd;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ALambdaS95S0210000_39 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS95S0210000_39 aLambdaS95S0210000_39) {
        IGamePromoteCard iGamePromoteCardLJI = ((GamePromoteCardWidget) aLambdaS95S0210000_39.l1).LJI();
        if (iGamePromoteCardLJI != null) {
            iGamePromoteCardLJI.onCardShow((GameIntroduceCardItem) aLambdaS95S0210000_39.l0, aLambdaS95S0210000_39.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS95S0210000_39 aLambdaS95S0210000_39) {
        IGamePromoteCard iGamePromoteCardLJI = ((GamePromoteCardWidgetV2) aLambdaS95S0210000_39.l1).LJI();
        if (iGamePromoteCardLJI != null) {
            iGamePromoteCardLJI.onCardShow((GameIntroduceCardItem) aLambdaS95S0210000_39.l0, aLambdaS95S0210000_39.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS95S0210000_39 aLambdaS95S0210000_39) {
        C19542011Qx c19542011Qx = ((C19545211Sd) aLambdaS95S0210000_39.l0).LJLJJLL;
        c19542011Qx.LIZLLL = 0L;
        c19542011Qx.LJ = 0L;
        if (aLambdaS95S0210000_39.z2) {
            ((IGameDownloadListener) aLambdaS95S0210000_39.l1).onUpdate();
        } else {
            ((IGameDownloadListener) aLambdaS95S0210000_39.l1).onReady();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0210000_39(GamePromoteCardWidgetV2 gamePromoteCardWidgetV2, GameIntroduceCardItem gameIntroduceCardItem, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCardWidgetV2;
        this.l0 = gameIntroduceCardItem;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0210000_39(C19545211Sd c19545211Sd, boolean z, IGameDownloadListener iGameDownloadListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19545211Sd;
        this.z2 = z;
        this.l1 = iGameDownloadListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0210000_39(GamePromoteCardWidget gamePromoteCardWidget, GameIntroduceCardItem gameIntroduceCardItem, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCardWidget;
        this.l0 = gameIntroduceCardItem;
        this.z2 = z;
    }
}
