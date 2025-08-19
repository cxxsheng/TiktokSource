package kotlin.jvm.internal;

import X.AbstractC1652570szs;
import X.C1486800ogV;
import X.C1597780rZV;
import X.C1597880rZf;
import X.C1643770slg;
import X.C1645770sou;
import X.C1651970syu;
import X.C2594709zS;
import X.InterfaceC1597590rZC;
import X.InterfaceC21118117do;
import com.bytedance.android.live.base.model.message.ITrayEffectMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnTabItemVisibleChanged;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITabViewModel;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.common.CommonTrayPSTopView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class ALambdaS26S0410000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0410000_32 aLambdaS26S0410000_32) {
        String str;
        IntRange currentShowRange = ((OnTabItemVisibleChanged) ((GiftAction) aLambdaS26S0410000_32.l0)).getCurrentShowRange();
        C1651970syu c1651970syu = (C1651970syu) aLambdaS26S0410000_32.l2;
        GiftTabViewState giftTabViewState = (GiftTabViewState) aLambdaS26S0410000_32.l1;
        GiftMVITabViewModel giftMVITabViewModel = (GiftMVITabViewModel) aLambdaS26S0410000_32.l3;
        boolean z = aLambdaS26S0410000_32.z4;
        Iterator<Integer> it = currentShowRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (iNextInt >= 0) {
                InterfaceC21118117do<GiftTabViewState, GiftTabItem> giftTabItemList = giftTabViewState.getGiftTabItemList();
                c1651970syu.getClass();
                if (iNextInt < AbstractC1652570szs.LIZ(giftTabItemList)) {
                    int iLJJIZ = giftMVITabViewModel.LJJIZ(iNextInt);
                    if (!giftMVITabViewModel.M.contains(Integer.valueOf(iLJJIZ))) {
                        giftMVITabViewModel.M.add(Integer.valueOf(iLJJIZ));
                        C1645770sou c1645770sou = giftMVITabViewModel.v;
                        c1645770sou.getClass();
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(iLJJIZ));
                        pairArr[1] = TuplesKt.to("tab_location", String.valueOf(iNextInt + 1));
                        pairArr[2] = TuplesKt.to("gift_panel_session_id", c1645770sou.y);
                        if (c1645770sou.g.isAnchor()) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        pairArr[3] = TuplesKt.to("is_anchor", str);
                        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        c1645770sou.LJIIIZ(mapMutableMapOf);
                        c1645770sou.LJJLI("livesdk_gift_tab_show", mapMutableMapOf, true ^ z);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0410000_32 aLambdaS26S0410000_32) {
        long jLongValue;
        Long l;
        C1597880rZf c1597880rZf = ((CommonTrayPSTopView) aLambdaS26S0410000_32.l3).LJIILL;
        if (c1597880rZf != null) {
            c1597880rZf.setTranslationX(0.0f);
        }
        C1597880rZf c1597880rZf2 = ((CommonTrayPSTopView) aLambdaS26S0410000_32.l3).LJIILL;
        if (c1597880rZf2 != null) {
            c1597880rZf2.setTranslationY(0.0f);
        }
        C1597880rZf c1597880rZf3 = ((CommonTrayPSTopView) aLambdaS26S0410000_32.l3).LJIILL;
        if (c1597880rZf3 != null) {
            c1597880rZf3.setAlpha(1.0f);
        }
        if (aLambdaS26S0410000_32.z4) {
            C1597780rZV c1597780rZV = ((CommonTrayPSTopView) aLambdaS26S0410000_32.l3).LJIILIIL;
            ITrayEffectMessage.ComboInfo comboInfo = (ITrayEffectMessage.ComboInfo) aLambdaS26S0410000_32.l0;
            Intrinsics.checkNotNull(comboInfo);
            c1597780rZV.LIZ = comboInfo.seqId;
            C1597780rZV c1597780rZV2 = ((CommonTrayPSTopView) aLambdaS26S0410000_32.l3).LJIILIIL;
            List<Long> list = ((ITrayEffectMessage.ComboInfo) aLambdaS26S0410000_32.l0).numList;
            if (list != null && (l = (Long) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            c1597780rZV2.LIZIZ = jLongValue;
            C1597880rZf c1597880rZf4 = (C1597880rZf) aLambdaS26S0410000_32.l2;
            ITrayEffectMessage.ComboInfo comboInfo2 = (ITrayEffectMessage.ComboInfo) aLambdaS26S0410000_32.l0;
            ALambdaS557S0200000_32 aLambdaS557S0200000_32 = new ALambdaS557S0200000_32((CommonTrayPSTopView) aLambdaS26S0410000_32.l3, (InterfaceC1597590rZC) aLambdaS26S0410000_32.l1, 60);
            c1597880rZf4.getClass();
            Intrinsics.checkNotNullParameter(comboInfo2, "comboInfo");
            List<Long> list2 = comboInfo2.numList;
            List<Long> list3 = comboInfo2.durationList;
            if (list2 != null && !list2.isEmpty() && list3 != null && !list3.isEmpty()) {
                ALogger.i("CommonTrayView", "start combo");
                if (c1597880rZf4.g) {
                    c1597880rZf4.LIZIZ();
                }
                c1597880rZf4.j = aLambdaS557S0200000_32;
                c1597880rZf4.e = comboInfo2.seqId;
                c1597880rZf4.f = 0;
                ((ArrayList) c1597880rZf4.h).clear();
                ((ArrayList) c1597880rZf4.i).clear();
                ((ArrayList) c1597880rZf4.h).addAll(list2);
                ((ArrayList) c1597880rZf4.i).addAll(list3);
                c1597880rZf4.d.setText(String.valueOf(list2.get(0).longValue()));
                c1597880rZf4.c.setVisibility(0);
                c1597880rZf4.g = true;
                TimonTransmit.android_view_View_post(c1597880rZf4, c1597880rZf4.getComboRunnable());
            }
        } else {
            long jLIZ = C2594709zS.LIZ((ITrayEffectMessage) ((CommonTrayPSTopView) aLambdaS26S0410000_32.l3).LJIIL);
            CommonTrayPSTopView commonTrayPSTopView = (CommonTrayPSTopView) aLambdaS26S0410000_32.l3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter anim end. showDuration=");
            sb.append(jLIZ);
            commonTrayPSTopView.LJIILL(StringBuilderCache.release(sb));
            if (jLIZ <= 0) {
                ((InterfaceC1597590rZC) aLambdaS26S0410000_32.l1).LJ((CommonTrayPSTopView) aLambdaS26S0410000_32.l3);
            } else {
                final CommonTrayPSTopView commonTrayPSTopView2 = (CommonTrayPSTopView) aLambdaS26S0410000_32.l3;
                TransmitHandler transmitHandler = commonTrayPSTopView2.LJIILJJIL;
                final InterfaceC1597590rZC interfaceC1597590rZC = (InterfaceC1597590rZC) aLambdaS26S0410000_32.l1;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0rZh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        commonTrayPSTopView2.LJIILL("timeout");
                        commonTrayPSTopView2.LJIILLIIL(interfaceC1597590rZC);
                    }
                }, jLIZ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0410000_32(CommonTrayPSTopView commonTrayPSTopView, boolean z, ITrayEffectMessage.ComboInfo comboInfo, C1597880rZf c1597880rZf, InterfaceC1597590rZC interfaceC1597590rZC, int i) {
        super(0);
        this.$t = i;
        this.l3 = commonTrayPSTopView;
        this.z4 = z;
        this.l0 = comboInfo;
        this.l2 = c1597880rZf;
        this.l1 = interfaceC1597590rZC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S0410000_32(GiftAction giftAction, GiftAction giftAction2, C1651970syu<GiftTabViewState> c1651970syu, GiftTabViewState giftTabViewState, GiftMVITabViewModel giftMVITabViewModel, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = giftAction;
        this.l2 = giftAction2;
        this.l1 = c1651970syu;
        this.l3 = giftTabViewState;
        this.z4 = giftMVITabViewModel;
    }
}
