package kotlin.jvm.internal;

import X.AbstractC1439930nSu;
import X.AbstractC1620380s9x;
import X.C1295704vQ;
import X.C1443440nYZ;
import X.C1458690nxA;
import X.C1463260o4X;
import X.C1463270o4Y;
import X.C1475110oNe;
import X.C1607290roq;
import X.C1619710s8s;
import X.C1619730s8u;
import X.C1619770s8y;
import X.C1619810s92;
import X.C1620500sA9;
import X.C1621630sBy;
import X.C952503hA;
import X.InterfaceC1620450sA4;
import X.InterfaceC1620630sAM;
import Y.AConsumerS117S0100000_30;
import Y.ASListenerS9S0200000_29;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.common.FullExpandedView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.FullPanelTouchListener;
import com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin;
import com.bytedance.android.live.broadcastgame.opengame.openapi.NetworkRequestMethod$onResponseSuccess$1;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.checker.GameFpsMonitor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.setting.ECReplaySettingItem;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NFA;
import com.bytedance.android.livesdk.strategy.DynamicStrategyRoomObserver;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS1015S0100000_30 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1015S0100000_30(FullExpandedView fullExpandedView, int i) {
        super(3);
        this.$t = i;
        this.l0 = fullExpandedView;
    }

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
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1015S0100000_30(C1463270o4Y c1463270o4Y, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1463270o4Y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1015S0100000_30(GameFpsMonitor gameFpsMonitor, int i) {
        super(3);
        this.$t = i;
        this.l0 = gameFpsMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1015S0100000_30(C1475110oNe c1475110oNe, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1475110oNe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1015S0100000_30(C1463260o4X c1463260o4X, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1463260o4X;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1015S0100000_30(LynxOpenPlugin lynxOpenPlugin, int i) {
        super(3);
        this.$t = i;
        this.l0 = lynxOpenPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1015S0100000_30(ECReplaySettingItem eCReplaySettingItem, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCReplaySettingItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1015S0100000_30(DynamicStrategyRoomObserver dynamicStrategyRoomObserver, int i) {
        super(3);
        this.$t = i;
        this.l0 = dynamicStrategyRoomObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1015S0100000_30(FullPanelTouchListener fullPanelTouchListener, int i) {
        super(3);
        this.$t = i;
        this.l0 = fullPanelTouchListener;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        long id;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        Context context = (Context) obj3;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null) {
            ECReplaySettingItem eCReplaySettingItem = (ECReplaySettingItem) aLambdaS1015S0100000_30.l0;
            Room room = eCReplaySettingItem.r;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            PermissionSwitchUpdateUtil.LIZLLL(fragmentActivityLIZIZ, 1, zBooleanValue, id, new ALambdaS99S0110000_30(eCReplaySettingItem, zBooleanValue, 14), AFLambdaS377S0000000_19.get$arr$(62));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        Context context = (Context) obj3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1443440nYZ.LIZ.getValue().booleanValue()) {
            ((ECReplaySettingItem) aLambdaS1015S0100000_30.l0).LIZLLL(context, zBooleanValue);
        } else {
            ((ECReplaySettingItem) aLambdaS1015S0100000_30.l0).f6366t.setReplaySwitch(zBooleanValue);
            ((ECReplaySettingItem) aLambdaS1015S0100000_30.l0).LIZJ(context, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        long id;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        Context context = (Context) obj3;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null) {
            ECReplaySettingItem eCReplaySettingItem = (ECReplaySettingItem) aLambdaS1015S0100000_30.l0;
            Room room = eCReplaySettingItem.r;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            PermissionSwitchUpdateUtil.LIZLLL(fragmentActivityLIZIZ, 4, zBooleanValue, id, new ALambdaS99S0110000_30(eCReplaySettingItem, zBooleanValue, 15), AFLambdaS377S0000000_19.get$arr$(63));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        JSONObject header = (JSONObject) obj2;
        String data = (String) obj3;
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(data, "data");
        C1475110oNe c1475110oNe = (C1475110oNe) aLambdaS1015S0100000_30.l0;
        c1475110oNe.getClass();
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new NetworkRequestMethod$onResponseSuccess$1(iIntValue, header, c1475110oNe, data));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        JSONObject header = (JSONObject) obj2;
        String data = (String) obj3;
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(data, "data");
        C1475110oNe c1475110oNe = (C1475110oNe) aLambdaS1015S0100000_30.l0;
        c1475110oNe.getClass();
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new NetworkRequestMethod$onResponseSuccess$1(iIntValue, header, c1475110oNe, data));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        RecyclerView recyclerView = (RecyclerView) obj;
        LinearLayoutManager layoutManager = (LinearLayoutManager) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        C1463260o4X c1463260o4X = (C1463260o4X) aLambdaS1015S0100000_30.l0;
        ALambdaS120S0201000_30 aLambdaS120S0201000_30 = new ALambdaS120S0201000_30(c1463260o4X, layoutManager, iIntValue, 1);
        ALambdaS120S0201000_30 aLambdaS120S0201000_302 = new ALambdaS120S0201000_30((C1463260o4X) aLambdaS1015S0100000_30.l0, iIntValue, layoutManager, 2);
        c1463260o4X.getClass();
        recyclerView.addOnScrollListener(new ASListenerS9S0200000_29(aLambdaS120S0201000_30, aLambdaS120S0201000_302, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        RecyclerView recyclerView = (RecyclerView) obj;
        LinearLayoutManager layoutManager = (LinearLayoutManager) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        C1463270o4Y c1463270o4Y = (C1463270o4Y) aLambdaS1015S0100000_30.l0;
        ALambdaS120S0201000_30 aLambdaS120S0201000_30 = new ALambdaS120S0201000_30(c1463270o4Y, layoutManager, iIntValue, 3);
        ALambdaS120S0201000_30 aLambdaS120S0201000_302 = new ALambdaS120S0201000_30((C1463270o4Y) aLambdaS1015S0100000_30.l0, iIntValue, layoutManager, 4);
        c1463270o4Y.getClass();
        recyclerView.addOnScrollListener(new ASListenerS9S0200000_29(aLambdaS120S0201000_30, aLambdaS120S0201000_302, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        float fFloatValue3 = ((Number) obj3).floatValue();
        ViewSize viewSize = ViewSize.LJ;
        C952503hA.LJ(C1458690nxA.LIZ().LIZIZ() * fFloatValue, C1458690nxA.LIZ().LIZ() * fFloatValue2, ((FullExpandedView) aLambdaS1015S0100000_30.l0).LJIIZILJ());
        ((FullExpandedView) aLambdaS1015S0100000_30.l0).LJIJI(new ViewSize((int) (C1458690nxA.LIZ().LIZ * fFloatValue), (int) (C1458690nxA.LIZ().LIZIZ * fFloatValue2), false, false));
        C952503hA.LIZLLL(C1621630sBy.LIZJ(12.0f) * fFloatValue3, ((FullExpandedView) aLambdaS1015S0100000_30.l0).LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        float fFloatValue3 = ((Number) obj3).floatValue();
        ((FullExpandedView) aLambdaS1015S0100000_30.l0).LJIJI(new ViewSize((int) (C1458690nxA.LIZ().LIZ * fFloatValue), (int) (C1458690nxA.LIZ().LIZIZ * fFloatValue2), false, false));
        C952503hA.LIZLLL(C1621630sBy.LIZJ(12.0f) * fFloatValue3, ((FullExpandedView) aLambdaS1015S0100000_30.l0).LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        List<C1619770s8y> list;
        IDynamicStrategyContext iDynamicStrategyContext;
        IDynamicStrategyService iDynamicStrategyService;
        InterfaceC1620450sA4 strategyRule;
        C1619730s8u c1619730s8u = (C1619730s8u) obj;
        if (c1619730s8u != null && (list = c1619730s8u.LIZ) != null) {
            ArrayList arrayList = new ArrayList();
            for (C1619770s8y c1619770s8y : list) {
                Intrinsics.checkNotNull(c1619770s8y);
                Intrinsics.checkNotNullParameter(c1619770s8y, "<this>");
                if (c1619770s8y.LIZLLL == 1 && (iDynamicStrategyService = (IDynamicStrategyService) ServiceManager.getService(IDynamicStrategyService.class)) != null && (strategyRule = iDynamicStrategyService.parseStrategyRule(c1619770s8y)) != null) {
                    arrayList.add(new C1607290roq(strategyRule));
                }
            }
            List<? extends InterfaceC1620630sAM> list2 = CollectionsKt___CollectionsKt.toList(arrayList);
            if (list2 != null && !list2.isEmpty() && (iDynamicStrategyContext = ((DynamicStrategyRoomObserver) aLambdaS1015S0100000_30.l0).b) != null) {
                iDynamicStrategyContext.ca1(list2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        Set<String> setEmptySet;
        List<C1619810s92> list;
        IDynamicStrategyContext iDynamicStrategyContext;
        NFA nfa;
        Map<String, C1619810s92> mockFeature;
        C1619710s8s c1619710s8s = (C1619710s8s) obj;
        IDynamicStrategyService iDynamicStrategyService = (IDynamicStrategyService) ServiceManager.getService(IDynamicStrategyService.class);
        if (iDynamicStrategyService == null || (mockFeature = iDynamicStrategyService.getMockFeature()) == null || (setEmptySet = mockFeature.keySet()) == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        if (c1619710s8s != null && (list = c1619710s8s.LIZ) != null) {
            ArrayList arrayList = new ArrayList();
            for (C1619810s92 c1619810s92 : list) {
                if (!CollectionsKt___CollectionsKt.contains(setEmptySet, c1619810s92.LIZ)) {
                    Intrinsics.checkNotNull(c1619810s92);
                    if (c1619810s92.LJFF != 6 || (nfa = c1619810s92.LJI) == null || nfa.d != 2) {
                        AbstractC1439930nSu abstractC1439930nSuLIZ = C1620500sA9.LIZ(c1619810s92);
                        if (abstractC1439930nSuLIZ != null) {
                            arrayList.add(abstractC1439930nSuLIZ);
                        }
                    }
                }
            }
            List<? extends AbstractC1620380s9x<? extends Object>> list2 = CollectionsKt___CollectionsKt.toList(arrayList);
            if (list2 != null && !list2.isEmpty() && (iDynamicStrategyContext = ((DynamicStrategyRoomObserver) aLambdaS1015S0100000_30.l0).b) != null) {
                iDynamicStrategyContext.Uk0(list2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        float fFloatValue3 = ((Number) obj3).floatValue();
        ViewSize viewSize = ViewSize.LJ;
        float f = C1458690nxA.LIZ().LIZ * fFloatValue;
        float f2 = C1458690nxA.LIZ().LIZIZ * fFloatValue2;
        C952503hA.LJ(C1621630sBy.LIZJ(f), C1621630sBy.LIZJ(f2), ((FullExpandedView) aLambdaS1015S0100000_30.l0).LJIIZILJ());
        C952503hA.LIZLLL(C1621630sBy.LIZJ(12.0f) * fFloatValue3, ((FullExpandedView) aLambdaS1015S0100000_30.l0).LJIIZILJ());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS1015S0100000_30 r6, java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            java.lang.Number r7 = (java.lang.Number) r7
            int r1 = r7.intValue()
            java.lang.Number r8 = (java.lang.Number) r8
            float r5 = r8.floatValue()
            java.lang.Number r9 = (java.lang.Number) r9
            float r4 = r9.floatValue()
            r3 = 1
            if (r1 == r3) goto L51
            r0 = 2
            if (r1 == r0) goto L1e
            r0 = 3
            if (r1 == r0) goto L51
        L1b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1e:
            java.lang.Object r6 = r6.l0
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.FullPanelTouchListener r6 = (com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.FullPanelTouchListener) r6
            X.0nx7 r0 = r6.LIZIZ
            X.0nxD r2 = r0.d
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity r1 = r0.a
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity.LEFT
            if (r1 == r0) goto L2d
            r3 = -1
        L2d:
            int r0 = r2.LIZ
            float r1 = (float) r0
            float r0 = (float) r3
            float r0 = r0 * r5
            float r1 = r1 + r0
            int r5 = (int) r1
            int r0 = r2.LIZIZ
            float r0 = (float) r0
            float r0 = r0 + r4
            int r4 = (int) r0
            X.0nxQ r3 = r6.LIZ
            X.0nxr r2 = new X.0nxr
            int r0 = X.C1458830nxO.LIZ
            X.0ntQ r1 = r3.LIZ()
            r0 = 0
            X.0nx8[] r0 = new X.InterfaceC1458670nx8[r0]
            X.0nxD r0 = X.C1458830nxO.LIZ(r1, r5, r4, r0)
            r2.<init>(r0)
            r3.LIZIZ(r6, r2)
            goto L1b
        L51:
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.FullPanelTouchListener r0 = (com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.FullPanelTouchListener) r0
            r0.LIZ()
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1015S0100000_30.invoke$3(kotlin.jvm.internal.ALambdaS1015S0100000_30, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        String string;
        Bundle bundle = (Bundle) obj3;
        if (bundle != null && (string = bundle.getString("performance_data")) != null) {
            try {
                Double dValueOf = Double.valueOf(LiveSeiUtil.INSTANCE.getRawSeiJsonObject(string).optDouble("fps"));
                if (dValueOf != null && dValueOf.doubleValue() > 1.0d) {
                    ((OpenPlatformMonitorService) ((GameFpsMonitor) aLambdaS1015S0100000_30.l0).LIZIZ.getService(OpenPlatformMonitorService.class)).LJI(dValueOf.doubleValue());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.son1.che.GameFpsMonitor$fpsCheckTask$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        GameFpsMonitor gameFpsMonitor = (GameFpsMonitor) aLambdaS1015S0100000_30.l0;
        gameFpsMonitor.LIZJ++;
        gameFpsMonitor.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1015S0100000_30 aLambdaS1015S0100000_30, Object obj, Object obj2, Object obj3) {
        IOpenLynxComponent iOpenLynxComponent;
        String url;
        String url2;
        String prefix = (String) obj;
        String url3 = (String) obj2;
        String configPath = (String) obj3;
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(url3, "url");
        Intrinsics.checkNotNullParameter(configPath, "configPath");
        LynxOpenPlugin lynxOpenPlugin = (LynxOpenPlugin) aLambdaS1015S0100000_30.l0;
        lynxOpenPlugin.u = prefix;
        lynxOpenPlugin.w = configPath;
        if (!StringsKt__StringsKt.isBlank(configPath)) {
            Observable.just(configPath).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(configPath, (LynxOpenPlugin) aLambdaS1015S0100000_30.l0, 3), 248));
        }
        LynxOpenPlugin lynxOpenPlugin2 = (LynxOpenPlugin) aLambdaS1015S0100000_30.l0;
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(url3, prefix, "", false, 4, (Object) null);
        if (lynxOpenPlugin2.s == null) {
            lynxOpenPlugin2.LJIJI();
        }
        IOpenLynxComponent iOpenLynxComponent2 = lynxOpenPlugin2.s;
        if ((iOpenLynxComponent2 != null && (url2 = iOpenLynxComponent2.getUrl()) != null && StringsKt__StringsJVMKt.endsWith$default(url2, strReplace$default, false, 2, null)) || (iOpenLynxComponent = lynxOpenPlugin2.s) == null || (url = iOpenLynxComponent.getUrl()) == null || url.length() == 0) {
            IOpenLynxComponent iOpenLynxComponent3 = lynxOpenPlugin2.s;
            if (iOpenLynxComponent3 != null) {
                iOpenLynxComponent3.loadUrl(strReplace$default, url3, lynxOpenPlugin2.LJIJ());
            }
        } else {
            for (IOpenLynxComponent iOpenLynxComponent4 : lynxOpenPlugin2.f5717t) {
                if (StringsKt__StringsJVMKt.endsWith$default(iOpenLynxComponent4.getUrl(), strReplace$default, false, 2, null)) {
                    iOpenLynxComponent4.loadUrl(strReplace$default, url3, lynxOpenPlugin2.LJIJ());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
