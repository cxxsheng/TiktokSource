package kotlin.jvm.internal;

import X.C19545211Sd;
import X.C19699211vX;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.gamecp.business.download.DownloadOuterService;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceRuleType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public class ALambdaS353S0300000_39 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS353S0300000_39 aLambdaS353S0300000_39, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            DownloadOuterService downloadOuterService = (DownloadOuterService) aLambdaS353S0300000_39.l2;
            Context context = (Context) aLambdaS353S0300000_39.l0;
            C19545211Sd c19545211Sd = (C19545211Sd) aLambdaS353S0300000_39.l1;
            downloadOuterService.getClass();
            DownloadOuterService.LIZIZ(context, c19545211Sd, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS353S0300000_39 aLambdaS353S0300000_39, Object obj, Object obj2) {
        GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (gameIntroduceCardItem != null && zBooleanValue && !((GamePromoteCardWidget) aLambdaS353S0300000_39.l2).b.isCleared()) {
            C19699211vX c19699211vX = ((GamePromoteCardWidget) aLambdaS353S0300000_39.l2).b;
            if (!c19699211vX.V) {
                IntroduceShowType introduceShowType = (IntroduceShowType) aLambdaS353S0300000_39.l1;
                IntroduceShowType introduceShowType2 = IntroduceShowType.RULE;
                if (introduceShowType == introduceShowType2 || !c19699211vX.gl1().getValue().booleanValue()) {
                    IntroduceShowType introduceShowType3 = (IntroduceShowType) aLambdaS353S0300000_39.l1;
                    Intrinsics.checkNotNullParameter(introduceShowType3, "<set-?>");
                    gameIntroduceCardItem.g = introduceShowType3;
                    GamePromoteCardWidget gamePromoteCardWidget = (GamePromoteCardWidget) aLambdaS353S0300000_39.l2;
                    IntroduceRuleType introduceRuleType = (IntroduceRuleType) aLambdaS353S0300000_39.l0;
                    gameIntroduceCardItem.k = false;
                    gamePromoteCardWidget.LJIJJ("tech start", gameIntroduceCardItem, introduceShowType2.getType());
                    CardAnimationControllerPreView.LJIJJ(gamePromoteCardWidget.q, gameIntroduceCardItem, GamePromoteCardWidget.LJIJ(introduceRuleType), null, null, 28);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS353S0300000_39 aLambdaS353S0300000_39, Object obj, Object obj2) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl12;
        GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) obj;
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (gameIntroduceCardItem != null && zBooleanValue2) {
            if (!((GamePromoteCardWidgetV2) aLambdaS353S0300000_39.l2).b.isCleared()) {
                C19699211vX c19699211vX = ((GamePromoteCardWidgetV2) aLambdaS353S0300000_39.l2).b;
                if (!c19699211vX.V) {
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1 = c19699211vX.el1();
                    Boolean bool = Boolean.TRUE;
                    interfaceC1162204ZtEl1.setValue(bool);
                    ((GamePromoteCardWidgetV2) aLambdaS353S0300000_39.l2).b.G = SystemClock.elapsedRealtime();
                    if (!((GamePromoteCardWidgetV2) aLambdaS353S0300000_39.l2).LJIJI(gameIntroduceCardItem.getRoomID())) {
                        RoomContext roomContext = (RoomContext) aLambdaS353S0300000_39.l0;
                        if (roomContext != null && (interfaceC1162204ZtHl12 = roomContext.hl1()) != null) {
                            interfaceC1162204ZtHl12.setValue(bool);
                        }
                        ((GamePromoteCardWidgetV2) aLambdaS353S0300000_39.l2).LJIJ(gameIntroduceCardItem);
                        ((GamePromoteCardWidgetV2) aLambdaS353S0300000_39.l2).b.bl1().setValue(bool);
                        gameIntroduceCardItem.k = ((GamePromoteCardWidgetV2) aLambdaS353S0300000_39.l2).b.bl1().getValue().booleanValue();
                        Boolean bool2 = (Boolean) aLambdaS353S0300000_39.l1;
                        if (bool2 != null) {
                            zBooleanValue = bool2.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        gameIntroduceCardItem.h = zBooleanValue;
                        GamePromoteCardWidgetV2.LJIIZILJ((GamePromoteCardWidgetV2) aLambdaS353S0300000_39.l2, gameIntroduceCardItem);
                        CardAnimationControllerPreView.LJIJJ(((GamePromoteCardWidgetV2) aLambdaS353S0300000_39.l2).n, gameIntroduceCardItem, "card_update_from_enter", null, null, 28);
                    }
                }
            }
        } else {
            ((GamePromoteCardWidgetV2) aLambdaS353S0300000_39.l2).b.el1().setValue(Boolean.FALSE);
            RoomContext roomContext2 = (RoomContext) aLambdaS353S0300000_39.l0;
            if (roomContext2 != null && (interfaceC1162204ZtHl1 = roomContext2.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(Boolean.valueOf(zBooleanValue2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS353S0300000_39(GamePromoteCardWidget gamePromoteCardWidget, IntroduceShowType introduceShowType, IntroduceRuleType introduceRuleType, int i) {
        super(2);
        this.$t = i;
        this.l2 = gamePromoteCardWidget;
        this.l1 = introduceShowType;
        this.l0 = introduceRuleType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS353S0300000_39(GamePromoteCardWidgetV2 gamePromoteCardWidgetV2, RoomContext roomContext, Boolean bool, int i) {
        super(2);
        this.$t = i;
        this.l2 = gamePromoteCardWidgetV2;
        this.l0 = roomContext;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS353S0300000_39(DownloadOuterService downloadOuterService, Context context, C19545211Sd c19545211Sd, int i) {
        super(2);
        this.$t = i;
        this.l2 = downloadOuterService;
        this.l0 = context;
        this.l1 = c19545211Sd;
    }
}
