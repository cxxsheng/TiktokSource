package kotlin.jvm.internal;

import X.C0N4C;
import X.C587130Mtg;
import android.view.View;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.api.mall.ILegouMallService;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.CornerType;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO;
import com.ss.android.ugc.aweme.commerce.sdk.mall.legou.impl.LegouMallServiceDefaultImpl;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS62S0301000_14 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS62S0301000_14 aLambdaS62S0301000_14) {
        String componentId;
        ToolVO toolVO = (ToolVO) aLambdaS62S0301000_14.l1;
        if (toolVO == null || (componentId = toolVO.getComponentId()) == null) {
            componentId = "";
        }
        if (componentId.length() > 0 && !((C0N4C) aLambdaS62S0301000_14.l2).LIZIZ.contains(componentId)) {
            ((C0N4C) aLambdaS62S0301000_14.l2).LIZIZ.add(componentId);
            ((C0N4C) aLambdaS62S0301000_14.l2).LIZIZ(aLambdaS62S0301000_14.i3, (ToolVO) aLambdaS62S0301000_14.l1, (Map) aLambdaS62S0301000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S0301000_14 aLambdaS62S0301000_14) throws JSONException {
        Integer numValueOf;
        BaseViewHolder baseViewHolderLIZ;
        View view;
        Integer num = ((ECMallFeed) aLambdaS62S0301000_14.l2).LJJJJJ;
        if ((num == null || num.intValue() == 0) && ((ECMallFeed) aLambdaS62S0301000_14.l2).LJZ) {
            ILegouMallService iLegouMallServiceLIZ = LegouMallServiceDefaultImpl.LIZ();
            ECHybridListEngine eCHybridListEngine = ((ECMallFeed) aLambdaS62S0301000_14.l2).LJJIL;
            if (eCHybridListEngine != null && (baseViewHolderLIZ = eCHybridListEngine.LIZ(0, "multi_in_one_section")) != null && (view = baseViewHolderLIZ.itemView) != null) {
                numValueOf = Integer.valueOf(view.getTop());
            } else {
                numValueOf = null;
            }
            iLegouMallServiceLIZ.LJIILJJIL();
            if (numValueOf != null) {
                if (numValueOf.intValue() == aLambdaS62S0301000_14.i3) {
                    iLegouMallServiceLIZ.LJIILJJIL();
                    ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS62S0301000_14.l2;
                    eCMallFeed.LJJJJLL.LJJ(eCMallFeed.LJJIL, (C587130Mtg) aLambdaS62S0301000_14.l1, false, new ALambdaS539S0200000_14(eCMallFeed, (JSONObject) aLambdaS62S0301000_14.l0, 45));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS62S0301000_14 aLambdaS62S0301000_14) {
        String componentId;
        String title;
        String badge;
        String title2;
        String title3;
        String componentId2;
        String string;
        Long longOrNull;
        ToolVO.Corner corner;
        ToolVO toolVO = (ToolVO) aLambdaS62S0301000_14.l1;
        String text = "";
        if (toolVO == null || (componentId = toolVO.getComponentId()) == null) {
            componentId = "";
        }
        if (componentId.length() > 0) {
            Pair[] pairArr = new Pair[12];
            ToolVO toolVO2 = (ToolVO) aLambdaS62S0301000_14.l1;
            String type = null;
            if (toolVO2 != null) {
                title = toolVO2.getTitle();
            } else {
                title = null;
            }
            pairArr[0] = TuplesKt.to("module_name", title);
            pairArr[1] = TuplesKt.to("module_type", "icon");
            ToolVO toolVO3 = (ToolVO) aLambdaS62S0301000_14.l1;
            if (toolVO3 != null && toolVO3.getCorner() != null) {
                ToolVO.Corner corner2 = ((ToolVO) aLambdaS62S0301000_14.l1).getCorner();
                text = corner2 != null ? corner2.getText() : null;
            } else {
                ToolVO toolVO4 = (ToolVO) aLambdaS62S0301000_14.l1;
                if (toolVO4 != null && (badge = toolVO4.getBadge()) != null) {
                    text = badge;
                }
            }
            pairArr[2] = TuplesKt.to("notice_name", text);
            pairArr[3] = TuplesKt.to("position", "top");
            pairArr[4] = TuplesKt.to("btm_index", Integer.valueOf(aLambdaS62S0301000_14.i3 + 1));
            ToolVO toolVO5 = (ToolVO) aLambdaS62S0301000_14.l1;
            if (toolVO5 != null) {
                title2 = toolVO5.getTitle();
            } else {
                title2 = null;
            }
            pairArr[5] = TuplesKt.to("btm_desc", title2);
            ToolVO toolVO6 = (ToolVO) aLambdaS62S0301000_14.l1;
            if (toolVO6 != null) {
                title3 = toolVO6.getTitle();
            } else {
                title3 = null;
            }
            pairArr[6] = TuplesKt.to("btm_module_name", title3);
            ToolVO toolVO7 = (ToolVO) aLambdaS62S0301000_14.l1;
            if (toolVO7 != null) {
                componentId2 = toolVO7.getComponentId();
            } else {
                componentId2 = null;
            }
            pairArr[7] = TuplesKt.to("component_id", componentId2);
            ToolVO toolVO8 = (ToolVO) aLambdaS62S0301000_14.l1;
            if (toolVO8 != null && (corner = toolVO8.getCorner()) != null) {
                type = corner.getType();
            }
            pairArr[8] = TuplesKt.to("has_red_dot", Integer.valueOf(Intrinsics.areEqual(type, CornerType.DOT.getValue()) ? 1 : 0));
            pairArr[9] = TuplesKt.to("is_new_layout", 0);
            pairArr[10] = TuplesKt.to("is_more_tool", 0);
            pairArr[11] = TuplesKt.to("relative_index", -1);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Object obj = ((Map) aLambdaS62S0301000_14.l0).get("initPageTime");
            if (obj != null && (string = obj.toString()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string)) != null) {
                mapMutableMapOf.put("duration", Long.valueOf(System.currentTimeMillis() - longOrNull.longValue()));
            }
            C0N4C.LIZ((C0N4C) aLambdaS62S0301000_14.l2, true, mapMutableMapOf, aLambdaS62S0301000_14.i3, (Map) aLambdaS62S0301000_14.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0301000_14(ECMallFeed eCMallFeed, int i, C587130Mtg c587130Mtg, JSONObject jSONObject, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = eCMallFeed;
        this.i3 = i;
        this.l1 = c587130Mtg;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0301000_14(ToolVO toolVO, ToolVO toolVO2, C0N4C c0n4c, int i, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l1 = toolVO;
        this.l2 = toolVO2;
        this.i3 = c0n4c;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS62S0301000_14(ToolVO toolVO, ToolVO toolVO2, int i, C0N4C c0n4c, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l1 = toolVO;
        this.i3 = toolVO2;
        this.l2 = i;
        this.l0 = c0n4c;
    }
}
