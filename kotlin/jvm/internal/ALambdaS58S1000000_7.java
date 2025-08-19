package kotlin.jvm.internal;

import X.C0E6Y;
import X.C337620D5h;
import X.InterfaceC330490Cqi;
import X.InterfaceC354600DoV;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedState;
import com.bytedance.android.ui.ec.widget.tools.UnitExtensionKt;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundCollectState;
import com.ss.android.ugc.aweme.setting.model.AuthInfoModel;
import com.ss.android.ugc.aweme.setting.viewmodel.AuthInfoState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS58S1000000_7 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S1000000_7(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIJJ(aLambdaS58S1000000_7.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        boolean zContains;
        Set<String> setKeySet;
        InterfaceC354600DoV renderObject = (InterfaceC354600DoV) obj;
        Intrinsics.checkNotNullParameter(renderObject, "renderObject");
        Map<String, Object> mapLIZIZ = renderObject.LIZIZ();
        if (mapLIZIZ != null && (setKeySet = mapLIZIZ.keySet()) != null) {
            zContains = setKeySet.contains(aLambdaS58S1000000_7.s0);
        } else {
            zContains = false;
        }
        return Boolean.valueOf(zContains);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) throws JSONException {
        JSONObject updateMarketAddress = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(updateMarketAddress, "$this$updateMarketAddress");
        updateMarketAddress.put("address_detail", aLambdaS58S1000000_7.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPrefixText(aLambdaS58S1000000_7.s0);
        priceBuilder.setPrefixTextSizeRatio(0.6666667f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        C0E6Y getRenderObjectByPredicate = (C0E6Y) obj;
        Intrinsics.checkNotNullParameter(getRenderObjectByPredicate, "$this$getRenderObjectByPredicate");
        NodeData nodeData = getRenderObjectByPredicate.getNodeInfo().getNodeData();
        Object obj2 = null;
        if (nodeData != null) {
            Object objLJIIIZ = nodeData.LJIIIZ("component_id", Reflection.getOrCreateKotlinClass(String.class));
            if (objLJIIIZ instanceof String) {
                obj2 = objLJIIIZ;
            }
        }
        return Boolean.valueOf(Intrinsics.areEqual(obj2, aLambdaS58S1000000_7.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        Map<String, Boolean> collectStatus;
        XGroundCollectState it = (XGroundCollectState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (it.status_code != 0 || (collectStatus = it.getCollectStatus()) == null || !Intrinsics.areEqual(collectStatus.get(aLambdaS58S1000000_7.s0), Boolean.TRUE)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateSuccess: ");
        sb.append(aLambdaS58S1000000_7.s0);
        sb.append('}');
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        Boolean boolValueOf;
        Set<String> setKeySet;
        InterfaceC354600DoV renderObject = (InterfaceC354600DoV) obj;
        Intrinsics.checkNotNullParameter(renderObject, "renderObject");
        Map<String, Object> mapLIZIZ = renderObject.LIZIZ();
        if (mapLIZIZ != null && (setKeySet = mapLIZIZ.keySet()) != null) {
            boolValueOf = Boolean.valueOf(setKeySet.contains(aLambdaS58S1000000_7.s0));
        } else {
            boolValueOf = null;
        }
        return Boolean.valueOf(C337620D5h.LJIIIIZZ(boolValueOf));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS58S1000000_7 r2, java.lang.Object r3) {
        /*
            X.0E6Y r3 = (X.C0E6Y) r3
            java.lang.String r0 = "$this$getRenderObjectByPredicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r2 = r2.s0
            X.0E6m r0 = r3.getNodeInfo()
            com.bytedance.android.ec.yata.common.protocol.data.NodeData r1 = r0.getNodeData()
            if (r1 == 0) goto L29
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r1 = r1.LJIIIZ(r2, r0)
            boolean r0 = r1 instanceof java.lang.Object
            if (r0 == 0) goto L29
            if (r1 == 0) goto L29
            r0 = 1
        L24:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L29:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS58S1000000_7.invoke$8(kotlin.jvm.internal.ALambdaS58S1000000_7, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        int iDp2px;
        float f;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf((long) (Float.parseFloat(aLambdaS58S1000000_7.s0) * 100)));
        it.setHideYuanSymbol(true);
        it.setSuffixText("元");
        it.setPriceDecimalTextSizeRatio(1.0f);
        it.setPriceBold(true);
        int length = aLambdaS58S1000000_7.s0.length();
        if (length != 1) {
            if (length != 2) {
                if (length != 3) {
                    if (length != 4) {
                        f = 12.0f;
                        it.setBasePriceTextSize(f);
                        return Unit.INSTANCE;
                    }
                    iDp2px = UnitExtensionKt.dp2px(12);
                } else {
                    iDp2px = UnitExtensionKt.dp2px(14);
                }
            } else {
                iDp2px = UnitExtensionKt.dp2px(16);
            }
        } else {
            iDp2px = UnitExtensionKt.dp2px(18);
        }
        f = iDp2px;
        it.setBasePriceTextSize(f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        ProductFeedState setState = (ProductFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.navBtnVO, setState.activityVO, setState.isLoadingMore, setState.hasMore, setState.headerList, setState.guessULikeList, setState.firstLoadGuessULikeResourceCardList, setState.isRecommendUpdateRequest, setState.isResourceCardLoaded, setState.cardList, setState.topicCardPosition, setState.mallDivertResourceCard, setState.isFloatMallIconVisible, setState.searchCard, setState.goodPriceCards, setState.goodPriceStrips, aLambdaS58S1000000_7.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS58S1000000_7 aLambdaS58S1000000_7, Object obj) {
        AuthInfoState setState = (AuthInfoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ListState<AuthInfoModel, Payload> listState = setState.getListState();
        List<AuthInfoModel> list = setState.getListState().getList();
        String str = aLambdaS58S1000000_7.s0;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!Intrinsics.areEqual(((AuthInfoModel) obj2).getClientKey(), str)) {
                arrayList.add(obj2);
            }
        }
        return setState.copy(listState.copy(listState.payload, arrayList, listState.refresh, listState.loadMore, listState.isEmpty));
    }
}
