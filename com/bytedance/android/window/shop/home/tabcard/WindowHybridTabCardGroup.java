package com.bytedance.android.window.shop.home.tabcard;

import X.C0NG1;
import X.C0NKN;
import X.C607960NmB;
import X.C612140Nsv;
import androidx.fragment.app.Fragment;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class WindowHybridTabCardGroup {
    public final Fragment LIZ;
    public final ECHybridListContainer LIZIZ;
    public final C0NKN LIZJ;
    public final ECWindowViewModel LIZLLL;
    public final Lazy LJ;
    public final C607960NmB LJFF;
    public final Function1<ECHybridListVO, Unit> LJI;
    public ECHybridListVO LJII;
    public final Lazy LJIIIIZZ;

    public final class WindowNotifyShakePlugin extends ECWindowJsbPlugin {
        @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
        public final List<C612140Nsv> LIZIZ() {
            return CollectionsKt__CollectionsJVMKt.listOf(new C612140Nsv("ecom.window.forward_event", new WindowHybridTabCardGroup$WindowNotifyShakePlugin$createJsbActions$1(this)));
        }

        public WindowNotifyShakePlugin() {
        }

        public final void onForwardEvent(JSONObject jSONObject) throws JSONException {
            String strTakeIfNotEmpty;
            ECLynxCardHolder eCLynxCardHolder;
            if (!ECWindowJsbPlugin.LJI(WindowHybridTabCardGroup.this.LIZLLL.i.getSecAuthorId(), jSONObject) || (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(jSONObject.optString("forward_event"))) == null) {
                return;
            }
            jSONObject.optInt("receiver_type");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("forward_param");
            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
            Map<String, Object> mapLJFF = StringExtensionsKt.LJFF(jSONObjectOptJSONObject);
            BaseViewHolder baseViewHolderFindViewHolderById = ((ECHybridListEngine) WindowHybridTabCardGroup.this.LJIIIIZZ.getValue()).findViewHolderById("coupon_list_card", "52011_0");
            if ((baseViewHolderFindViewHolderById instanceof C0NG1) && (eCLynxCardHolder = (ECLynxCardHolder) baseViewHolderFindViewHolderById) != null) {
                JSONObject jSONObjectSafeToJson = KtSafeMethodExtensionKt.safeToJson(mapLJFF);
                ECLynxCard lynxCard = eCLynxCardHolder.getLynxCard();
                if (lynxCard != null) {
                    lynxCard.sendEventByJSON(strTakeIfNotEmpty, jSONObjectSafeToJson);
                }
            }
        }
    }

    public WindowHybridTabCardGroup(Fragment fragment, ECHybridListContainer container, C0NKN tabCardViewModel, ECWindowViewModel shopViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(tabCardViewModel, "tabCardViewModel");
        Intrinsics.checkNotNullParameter(shopViewModel, "shopViewModel");
        this.LIZ = fragment;
        this.LIZIZ = container;
        this.LIZJ = tabCardViewModel;
        this.LIZLLL = shopViewModel;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(483));
        this.LJFF = new C607960NmB();
        this.LJI = new ALambdaS898S0100000_14(this, 468);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 755));
    }
}
