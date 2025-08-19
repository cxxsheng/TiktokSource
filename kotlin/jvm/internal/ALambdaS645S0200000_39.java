package kotlin.jvm.internal;

import X.AbstractC19658911p2;
import X.C19619511ig;
import X.C19622511jA;
import X.C19634111l2;
import X.C19650511ng;
import X.C19661311pQ;
import X.C19661411pR;
import X.C197326122f;
import X.C197347123a;
import X.C1EWE;
import X.InterfaceC1162204Zt;
import X.InterfaceC19618611iX;
import X.InterfaceC19842512dY;
import android.os.SystemClock;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.TitleRightBtnComponent;
import com.bytedance.android.gamecp.business.gamedetail.page.PageBuilder;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS645S0200000_39 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS645S0200000_39(GamePromoteCardWidget gamePromoteCardWidget, Boolean bool, int i) {
        super(3);
        this.$t = i;
        this.l1 = gamePromoteCardWidget;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS645S0200000_39(GamePromoteCardWidgetV2 gamePromoteCardWidgetV2, Boolean bool, int i) {
        super(3);
        this.$t = i;
        this.l1 = gamePromoteCardWidgetV2;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS645S0200000_39(C197326122f c197326122f, C197326122f c197326122f2, Function1<? super Integer, Unit> function1) {
        super(3);
        this.$t = function1;
        this.l1 = c197326122f;
        this.l0 = c197326122f2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS645S0200000_39(PureWidget pureWidget, PureWidget<P> pureWidget2, PageBuilder<P> pageBuilder) {
        super(3);
        this.$t = pageBuilder;
        this.l0 = pureWidget;
        this.l1 = pureWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS645S0200000_39(TitleRightBtnComponent titleRightBtnComponent, TitleRightBtnComponent<P> titleRightBtnComponent2, PureWidget<P> pureWidget) {
        super(3);
        this.$t = pureWidget;
        this.l1 = titleRightBtnComponent;
        this.l0 = titleRightBtnComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS645S0200000_39(InterfaceC19842512dY interfaceC19842512dY, String[] strArr, int i) {
        super(3);
        this.$t = i;
        this.l0 = interfaceC19842512dY;
        this.l1 = strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS645S0200000_39 aLambdaS645S0200000_39, Object obj, Object obj2, Object obj3) {
        C19661311pQ state = (C19661311pQ) obj;
        C19619511ig params = (C19619511ig) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC19618611iX interfaceC19618611iXLIZ = C19622511jA.LIZ((PureWidget) aLambdaS645S0200000_39.l0, C19634111l2.LIZIZ);
        AbstractC19658911p2 abstractC19658911p2 = ((PageBuilder) aLambdaS645S0200000_39.l1).LJFF;
        if (abstractC19658911p2 != null) {
            C19661411pR<JSONObject> c19661411pR = state.LIZ;
            return abstractC19658911p2.LJ(c19661411pR.LIZLLL, params, interfaceC19618611iXLIZ, c19661411pR.LIZ, c19661411pR.LIZIZ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS645S0200000_39 aLambdaS645S0200000_39, Object obj, Object obj2, Object obj3) {
        C19661311pQ state = (C19661311pQ) obj;
        C19619511ig params = (C19619511ig) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC19618611iX interfaceC19618611iXLIZ = C19622511jA.LIZ((PureWidget) aLambdaS645S0200000_39.l0, C19634111l2.LIZIZ);
        AbstractC19658911p2 abstractC19658911p2 = ((PageBuilder) aLambdaS645S0200000_39.l1).LJFF;
        JSONObject jSONObjectOptJSONObject = null;
        if (abstractC19658911p2 == null) {
            return null;
        }
        JSONObject jSONObject = state.LIZ.LIZLLL;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("structure");
        }
        C19661411pR<JSONObject> c19661411pR = state.LIZ;
        return abstractC19658911p2.LJ(jSONObjectOptJSONObject, params, interfaceC19618611iXLIZ, c19661411pR.LIZ, c19661411pR.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS645S0200000_39 aLambdaS645S0200000_39, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((List) obj3, "<unused var>");
        if (zBooleanValue) {
            InterfaceC19842512dY interfaceC19842512dY = (InterfaceC19842512dY) aLambdaS645S0200000_39.l0;
            if (interfaceC19842512dY != null) {
                interfaceC19842512dY.LIZLLL();
            }
        } else {
            InterfaceC19842512dY interfaceC19842512dY2 = (InterfaceC19842512dY) aLambdaS645S0200000_39.l0;
            if (interfaceC19842512dY2 != null) {
                interfaceC19842512dY2.LIZ((String[]) aLambdaS645S0200000_39.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS645S0200000_39 aLambdaS645S0200000_39, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((List) obj3, "<unused var>");
        if (zBooleanValue) {
            InterfaceC19842512dY interfaceC19842512dY = (InterfaceC19842512dY) aLambdaS645S0200000_39.l0;
            if (interfaceC19842512dY != null) {
                interfaceC19842512dY.LIZJ((String[]) aLambdaS645S0200000_39.l1);
            }
        } else {
            InterfaceC19842512dY interfaceC19842512dY2 = (InterfaceC19842512dY) aLambdaS645S0200000_39.l0;
            if (interfaceC19842512dY2 != null) {
                interfaceC19842512dY2.LIZ((String[]) aLambdaS645S0200000_39.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS645S0200000_39 aLambdaS645S0200000_39, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List grantedList = (List) obj2;
        List deniedList = (List) obj3;
        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestResult allGranted=");
        sb.append(zBooleanValue);
        sb.append(",grantedList=");
        sb.append(grantedList);
        sb.append(",deniedList=");
        sb.append(deniedList);
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb));
        if (((C197326122f) aLambdaS645S0200000_39.l1).LJJJJZI("android.permission.ACCESS_COARSE_LOCATION") != 1 && ((C197326122f) aLambdaS645S0200000_39.l1).LJJJJZI("android.permission.ACCESS_FINE_LOCATION") != 1) {
            ((Function1) aLambdaS645S0200000_39.l0).invoke(0);
        } else {
            ((Function1) aLambdaS645S0200000_39.l0).invoke(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS645S0200000_39 aLambdaS645S0200000_39, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) obj;
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((Pair) obj3, "<unused var>");
        if (gameIntroduceCardItem != null) {
            if (!((GamePromoteCardWidget) aLambdaS645S0200000_39.l1).b.isCleared()) {
                GamePromoteCardWidget gamePromoteCardWidget = (GamePromoteCardWidget) aLambdaS645S0200000_39.l1;
                if (!gamePromoteCardWidget.b.V && !gamePromoteCardWidget.LJIL(gameIntroduceCardItem.getRoomID())) {
                    C1EWE.LIZIZ(4, "game-promote-backend", "enter room get preload data, end and success.");
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1 = ((GamePromoteCardWidget) aLambdaS645S0200000_39.l1).b.el1();
                    Boolean bool = Boolean.TRUE;
                    interfaceC1162204ZtEl1.setValue(bool);
                    C19650511ng c19650511ng = RoomContext.g1;
                    GamePromoteCardWidget gamePromoteCardWidget2 = (GamePromoteCardWidget) aLambdaS645S0200000_39.l1;
                    String str = gamePromoteCardWidget2.e;
                    String str2 = gamePromoteCardWidget2.f;
                    String strName = gamePromoteCardWidget2.g.name();
                    c19650511ng.getClass();
                    RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
                    if (roomContextLIZIZ != null && (interfaceC1162204ZtHl1 = roomContextLIZIZ.hl1()) != null) {
                        interfaceC1162204ZtHl1.setValue(Boolean.valueOf(zBooleanValue2));
                    }
                    ((GamePromoteCardWidget) aLambdaS645S0200000_39.l1).b.G = SystemClock.elapsedRealtime();
                    ((GamePromoteCardWidget) aLambdaS645S0200000_39.l1).b.bl1().setValue(bool);
                    ((GamePromoteCardWidget) aLambdaS645S0200000_39.l1).LJIJJLI(gameIntroduceCardItem);
                    gameIntroduceCardItem.k = ((GamePromoteCardWidget) aLambdaS645S0200000_39.l1).b.bl1().getValue().booleanValue();
                    Boolean bool2 = (Boolean) aLambdaS645S0200000_39.l0;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    gameIntroduceCardItem.h = zBooleanValue;
                    ((GamePromoteCardWidget) aLambdaS645S0200000_39.l1).LJIJJ("tech start", gameIntroduceCardItem, null);
                    CardAnimationControllerPreView.LJIJJ(((GamePromoteCardWidget) aLambdaS645S0200000_39.l1).q, gameIntroduceCardItem, "card_update_from_enter_preload", null, null, 28);
                }
            }
        } else {
            C1EWE.LIZIZ(6, "game-promote-backend", "enter room preload  cache null.");
            ((GamePromoteCardWidget) aLambdaS645S0200000_39.l1).LJII((Boolean) aLambdaS645S0200000_39.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f5 A[PHI: r3
      0x00f5: PHI (r3v3 float) = (r3v2 float), (r3v4 float) binds: [B:41:0x00d5, B:43:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS645S0200000_39 r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS645S0200000_39.invoke$0(kotlin.jvm.internal.ALambdaS645S0200000_39, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS645S0200000_39 aLambdaS645S0200000_39, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) obj;
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        Pair preloadDuration = (Pair) obj3;
        Intrinsics.checkNotNullParameter(preloadDuration, "preloadDuration");
        if (gameIntroduceCardItem != null) {
            if (!((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1).b.isCleared()) {
                GamePromoteCardWidgetV2 gamePromoteCardWidgetV2 = (GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1;
                if (!gamePromoteCardWidgetV2.b.V && !gamePromoteCardWidgetV2.LJIJI(gameIntroduceCardItem.getRoomID())) {
                    C1EWE.LIZIZ(4, "game-promote-backend", "enter room get preload data, end and success.");
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1 = ((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1).b.el1();
                    Boolean bool = Boolean.TRUE;
                    interfaceC1162204ZtEl1.setValue(bool);
                    C19650511ng c19650511ng = RoomContext.g1;
                    GamePromoteCardWidgetV2 gamePromoteCardWidgetV22 = (GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1;
                    String str = gamePromoteCardWidgetV22.e;
                    String str2 = gamePromoteCardWidgetV22.f;
                    String strName = gamePromoteCardWidgetV22.g.name();
                    c19650511ng.getClass();
                    RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
                    if (roomContextLIZIZ != null && (interfaceC1162204ZtHl1 = roomContextLIZIZ.hl1()) != null) {
                        interfaceC1162204ZtHl1.setValue(Boolean.valueOf(zBooleanValue2));
                    }
                    ((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1).b.G = SystemClock.elapsedRealtime();
                    ((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1).b.B = ((Number) preloadDuration.getFirst()).longValue();
                    ((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1).b.C = ((Number) preloadDuration.getSecond()).longValue();
                    ((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1).b.bl1().setValue(bool);
                    ((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1).LJIJ(gameIntroduceCardItem);
                    gameIntroduceCardItem.k = ((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1).b.bl1().getValue().booleanValue();
                    Boolean bool2 = (Boolean) aLambdaS645S0200000_39.l0;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    gameIntroduceCardItem.h = zBooleanValue;
                    GamePromoteCardWidgetV2.LJIIZILJ((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1, gameIntroduceCardItem);
                    CardAnimationControllerPreView.LJIJJ(((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1).n, gameIntroduceCardItem, "card_update_from_enter_preload", null, null, 28);
                }
            }
        } else {
            C1EWE.LIZIZ(6, "game-promote-backend", "enter room preload  cache null.");
            ((GamePromoteCardWidgetV2) aLambdaS645S0200000_39.l1).LJII((Boolean) aLambdaS645S0200000_39.l0);
        }
        return Unit.INSTANCE;
    }
}
