package com.bytedance.android.window.shop.home.tabcard;

import X.C0NJY;
import X.C0NKM;
import X.C0NPE;
import X.C607960NmB;
import X.C612140Nsv;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.window.shop.holder.WindowLynxHolder;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.presenter.lynxCard.ECLynxCardPresenter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class WindowTabCardGroup {
    public final Fragment LIZ;
    public final LinearLayout LIZIZ;
    public final C0NKM LIZJ;
    public final ECWindowViewModel LIZLLL;
    public final C607960NmB LJ;
    public final Function1<Map<Integer, ? extends C0NPE>, Unit> LJFF;
    public final LinkedHashMap<Integer, Pair<C0NPE, WindowLynxHolder>> LJI;

    public final class WindowNotifyShakePlugin extends ECWindowJsbPlugin {
        @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
        public final List<C612140Nsv> LIZIZ() {
            return CollectionsKt__CollectionsJVMKt.listOf(new C612140Nsv("ecom.window.forward_event", new WindowTabCardGroup$WindowNotifyShakePlugin$createJsbActions$1(this)));
        }

        public WindowNotifyShakePlugin() {
        }

        public final void onForwardEvent(JSONObject jSONObject) {
            String strTakeIfNotEmpty;
            ECLynxCard eCLynxCardW;
            if (!ECWindowJsbPlugin.LJI(WindowTabCardGroup.this.LIZLLL.i.getSecAuthorId(), jSONObject) || (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(jSONObject.optString("forward_event"))) == null) {
                return;
            }
            int iOptInt = jSONObject.optInt("receiver_type");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("forward_param");
            Set<Map.Entry<Integer, Pair<C0NPE, WindowLynxHolder>>> setEntrySet = WindowTabCardGroup.this.LJI.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                WindowLynxHolder windowLynxHolder = (WindowLynxHolder) ((Pair) ((Map.Entry) it.next()).getValue()).getSecond();
                C0NJY c0njy = windowLynxHolder.B;
                if (c0njy != null && c0njy.a == iOptInt && (eCLynxCardW = ((ECLynxCardPresenter) windowLynxHolder.C.getValue()).W()) != null) {
                    eCLynxCardW.sendEventByJSON(strTakeIfNotEmpty, jSONObjectOptJSONObject);
                }
            }
        }
    }

    public WindowTabCardGroup(Fragment fragment, LinearLayout container, C0NKM tabCardViewModel, ECWindowViewModel shopViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(tabCardViewModel, "tabCardViewModel");
        Intrinsics.checkNotNullParameter(shopViewModel, "shopViewModel");
        this.LIZ = fragment;
        this.LIZIZ = container;
        this.LIZJ = tabCardViewModel;
        this.LIZLLL = shopViewModel;
        this.LJ = new C607960NmB();
        this.LJFF = new ALambdaS898S0100000_14(this, 469);
        this.LJI = new LinkedHashMap<>();
    }
}
