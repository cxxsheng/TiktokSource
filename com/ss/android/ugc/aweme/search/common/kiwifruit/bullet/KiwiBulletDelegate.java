package com.ss.android.ugc.aweme.search.common.kiwifruit.bullet;

import X.C09BC;
import X.C0LX6;
import X.C0YD0;
import X.C1211300hW9;
import X.C1527330pjs;
import X.C875950YHu;
import X.C876030YIc;
import X.C877770YOu;
import X.C890900YqT;
import X.C892520Yt5;
import X.C893000Ytr;
import X.C893480Yud;
import X.C893510Yug;
import X.C896300YzB;
import X.C899050Z8q;
import X.InterfaceC373400Edj;
import X.InterfaceC893040Ytv;
import X.InterfaceC896230Yz4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bullet.utils.JsonExtKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class KiwiBulletDelegate extends KiwiBaseBulletDelegate implements Observer<C09BC> {
    public Map<String, ? extends Object> A;
    public ItemMobParam B;
    public SearchStateViewModel C;
    public InterfaceC896230Yz4 D;
    public Integer E;
    public final Lazy F;

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBaseBulletDelegate, X.InterfaceC893040Ytv
    public final void LJIL(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBaseBulletDelegate, com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final ItemMobParam LJIIZILJ() {
        ItemMobParam itemMobParam = this.B;
        if (itemMobParam != null) {
            return itemMobParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJIIJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "show");
        LJII("pageScroll", jSONObject);
    }

    public final void LJIILJJIL() {
        FragmentActivity fragmentActivity = this.f;
        if (fragmentActivity != null && this.x == null) {
            this.x = C893480Yud.LIZ(fragmentActivity);
        }
        FragmentActivity fragmentActivity2 = this.f;
        if (fragmentActivity2 != null && this.C == null) {
            this.C = SearchStateViewModel.Yk1(fragmentActivity2);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer, X.InterfaceC373400Edj
    public final Map<String, Object> OD() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (SettingsManager.getInstance().getIntValue("ecom_search_lynx_apptheme_enabled", 1) == 1) {
            linkedHashMap.put("appTheme", "light");
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBaseBulletDelegate
    public final Map<String, Object> LJIILIIL() {
        Context applicationContext;
        if (C899050Z8q.LIZ) {
            C0LX6 c0lx6 = this.a;
            if (c0lx6 == null || (applicationContext = c0lx6.getContext()) == null) {
                applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            }
            if (C1211300hW9.LJ(applicationContext)) {
                Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(super.LJIILIIL());
                mutableMap.put("containerWidth", Integer.valueOf(UnitUtils.px2dp(C896300YzB.LIZ)));
                return mutableMap;
            }
        }
        return super.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBaseBulletDelegate, com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final JSONObject LIZJ() throws JSONException {
        JSONObject jSONObjectLIZJ = super.LIZJ();
        jSONObjectLIZJ.put("searchId", LJIIZILJ().LJIIL);
        jSONObjectLIZJ.put("keyword", LJIIZILJ().LJFF);
        Context context = this.a.getContext();
        Map<String, ? extends Object> map = null;
        if ((context instanceof FragmentActivity) && context != null) {
            jSONObjectLIZJ.put("pageTheme", "light");
        }
        Map<String, ? extends Object> map2 = this.A;
        if (map2 != null) {
            map = map2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("commonExtraParam");
        }
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            jSONObjectLIZJ.putOpt(entry.getKey(), entry.getValue());
        }
        return jSONObjectLIZJ;
    }

    public final void LJIILL() {
        C890900YqT c890900YqTLJIJI;
        int iLIZ = -1;
        this.b = -1;
        if (this.D == null) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ != null) {
                c890900YqTLJIJI = iCommodityBusinessServiceLIZ.LJIJI();
            } else {
                c890900YqTLJIJI = null;
            }
            this.D = c890900YqTLJIJI;
        }
        InterfaceC896230Yz4 interfaceC896230Yz4 = this.D;
        if (interfaceC896230Yz4 != null) {
            interfaceC896230Yz4.LIZIZ();
        }
        DynamicPatch dynamicPatch = this.o;
        if (dynamicPatch != null) {
            InterfaceC896230Yz4 interfaceC896230Yz42 = this.D;
            if (interfaceC896230Yz42 != null) {
                C0YD0 c0yd0 = new C0YD0(dynamicPatch);
                c0yd0.LIZLLL = LJIIZILJ();
                c0yd0.LJIIJJI = (C875950YHu) this.F.getValue();
                c0yd0.LJIIL = -1;
                c0yd0.LJIILL = this.e;
                c0yd0.LJIIZILJ = new WeakReference<>(this.a);
                c0yd0.LJIJ = this.E;
                interfaceC896230Yz42.LIZJ(c0yd0);
            }
            InterfaceC896230Yz4 interfaceC896230Yz43 = this.D;
            if (interfaceC896230Yz43 != null) {
                iLIZ = interfaceC896230Yz43.LIZ();
            }
            this.b = iLIZ;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KiwiBulletDelegate(C0LX6 itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(475));
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C876030YIc.LIZ.LIZIZ(this.b);
        super.onViewDetachedFromWindow(v);
        C893510Yug c893510Yug = this.x;
        if (c893510Yug != null) {
            c893510Yug.dl1(this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        String str;
        String str2;
        C09BC c09bc = (C09BC) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KiwiBulletDelegate onChange key = ");
        Object obj2 = null;
        if (c09bc != null) {
            str = c09bc.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        Logger.d("KiwiFruitDebug", StringBuilderCache.release(sb));
        if (c09bc != null && Intrinsics.areEqual(c09bc.LIZ, "search_fragment_status")) {
            Object obj3 = c09bc.LIZIZ;
            if (obj3 != null) {
                obj2 = obj3;
            }
            C893000Ytr c893000Ytr = (C893000Ytr) obj2;
            if (TextUtils.equals(c893000Ytr.LIZ, LJIIZILJ().LJ)) {
                boolean z = c893000Ytr.LIZIZ;
                this.k = z;
                if (z) {
                    LJIIJJI();
                } else if (!TextUtils.equals(this.i, "viewDisappear")) {
                    LJII("viewDisappear", new JSONObject());
                    this.i = "viewDisappear";
                }
                String tabType = c893000Ytr.LIZ;
                boolean z2 = this.k;
                Intrinsics.checkNotNullParameter(tabType, "tabType");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tabType", tabType);
                if (z2) {
                    str2 = "show";
                } else {
                    str2 = "hide";
                }
                jSONObject.put("type", str2);
                LJII("tabChange", jSONObject);
            }
        }
    }

    public final ContextProviderFactory LJIILLIIL(LynxInitDataWrapper templateData) throws JSONException {
        ContextProviderFactory contextProviderFactoryLJJIL;
        int iIntValue;
        DynamicPatch dynamicPatch;
        ICommodityBusinessService iCommodityBusinessServiceLIZ;
        byte[] bArrLJJIIZ;
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ2 = C877770YOu.LIZ();
        String imprId = null;
        if (iCommodityBusinessServiceLIZ2 == null || (contextProviderFactoryLJJIL = iCommodityBusinessServiceLIZ2.LJJIL(this.o)) == null) {
            return null;
        }
        if (this.g && (dynamicPatch = this.o) != null && dynamicPatch.getIsSSR() && (iCommodityBusinessServiceLIZ = C877770YOu.LIZ()) != null && (bArrLJJIIZ = iCommodityBusinessServiceLIZ.LJJIIZ(dynamicPatch.templateSource)) != null) {
            JSONObject jSONObjectLIZJ = LIZJ();
            LogPbBean logPbBean = this.n;
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            }
            jSONObjectLIZJ.put("impr_id", imprId);
            contextProviderFactoryLJJIL.registerHolder(C1527330pjs.class, new C1527330pjs(JsonExtKt.toMap(jSONObjectLIZJ), bArrLJJIIZ));
        }
        JSONObject jSONObjectLIZJ2 = LIZJ();
        Iterator<String> itKeys = jSONObjectLIZJ2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            templateData.put(next, jSONObjectLIZJ2.get(next));
        }
        contextProviderFactoryLJJIL.registerHolder(LynxInitDataWrapper.class, templateData);
        contextProviderFactoryLJJIL.registerHolder(InterfaceC893040Ytv.class, this);
        Integer num = this.d;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        contextProviderFactoryLJJIL.registerHolder(C892520Yt5.class, new C892520Yt5(iIntValue, this.b, 4));
        contextProviderFactoryLJJIL.registerHolder(IBulletPerfClient.class, new IBulletPerfClient.Base() { // from class: X.0Yz2
            @Override // com.bytedance.ies.bullet.core.IBulletPerfClient.Base, com.bytedance.ies.bullet.core.IBulletPerfClient
            public final void onSetup(JSONObject engineMetrics, JSONObject bulletMetrics) {
                Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
                Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
                this.getClass();
            }
        });
        contextProviderFactoryLJJIL.registerHolder(InterfaceC373400Edj.class, this);
        return contextProviderFactoryLJJIL;
    }
}
