package com.bytedance.android.window.shop.home.tab.tabplugin;

import X.C2021207p9;
import X.C2021407pB;
import X.C337620D5h;
import X.C595980NIz;
import X.C606960NkZ;
import X.C607010Nke;
import X.C612140Nsv;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.window.shop.eventcard.windowability.WindowAnchorAbility;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.tab.datasource.mapping.WindowDataMapper;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowTabCardListOperationPlugin extends ECWindowJsbPlugin {
    public final ECWindowViewModel b;
    public final String c;
    public final Function1<WindowAnchorAbility, Unit> d;
    public final Function1<C2021407pB, Unit> e;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C612140Nsv[]{new C612140Nsv("ecom.window.tab.mix_card_insert", new ECWindowTabCardListOperationPlugin$createJsbActions$1(this)), new C612140Nsv("ecom.window.tab.mix_card_remove", new ECWindowTabCardListOperationPlugin$createJsbActions$2(this))});
    }

    public final boolean LJII(JSONObject jSONObject) {
        if (!ECWindowJsbPlugin.LIZLLL("sec_author_id", this.b.i.getSecAuthorId(), false, jSONObject) || !ECWindowJsbPlugin.LIZLLL("category_id", this.c, false, jSONObject)) {
            return false;
        }
        return true;
    }

    public final void onReceiveWindowCardRemoveEvent(JSONObject jSONObject) {
        int iIntValue;
        if (!LJII(jSONObject)) {
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C2021207p9 c2021207p9 = (C2021207p9) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C2021207p9.class);
        if (c2021207p9 == null) {
            return;
        }
        String strLIZIZ = c2021207p9.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        Integer numLIZ = c2021207p9.LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = -1;
        }
        this.e.invoke(new C2021407pB(strLIZIZ, iIntValue));
    }

    public final void onReceiveWindowCardInsertEvent(JSONObject jSONObject) {
        int size;
        List listLIZJ;
        JsonObject jsonObject;
        Object objFromJson;
        if (!LJII(jSONObject)) {
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C607010Nke c607010Nke = (C607010Nke) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C607010Nke.class);
        if (c607010Nke == null) {
            return;
        }
        String strLIZJ = c607010Nke.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        int iLJFF = C337620D5h.LJFF(-1, c607010Nke.LIZ());
        WindowAnchorAbility.AnchorPosition anchorPositionLIZIZ = c607010Nke.LIZIZ();
        if (anchorPositionLIZIZ == null) {
            anchorPositionLIZIZ = WindowAnchorAbility.AnchorPosition.AFTER;
        }
        Map<Integer, C595980NIz> map = WindowDataMapper.LIZ;
        JsonArray jsonArrayLIZLLL = c607010Nke.LIZLLL();
        if (jsonArrayLIZLLL == null || (size = jsonArrayLIZLLL.size()) == 0) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                JsonElement jsonElement = jsonArrayLIZLLL.get(i);
                if ((jsonElement instanceof JsonObject) && (jsonObject = (JsonObject) jsonElement) != null && (objFromJson = GsonUtil.fromJson(jsonObject, (Class<Object>) C606960NkZ.class)) != null) {
                    arrayList.add(objFromJson);
                }
            }
            listLIZJ = WindowDataMapper.LIZJ(arrayList);
        }
        this.d.invoke(new WindowAnchorAbility(strLIZJ, iLJFF, anchorPositionLIZIZ, listLIZJ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECWindowTabCardListOperationPlugin(ECWindowViewModel viewModel, String categoryId, Function1<? super WindowAnchorAbility, Unit> insertPerformer, Function1<? super C2021407pB, Unit> removePerformer) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(insertPerformer, "insertPerformer");
        Intrinsics.checkNotNullParameter(removePerformer, "removePerformer");
        this.b = viewModel;
        this.c = categoryId;
        this.d = insertPerformer;
        this.e = removePerformer;
    }
}
