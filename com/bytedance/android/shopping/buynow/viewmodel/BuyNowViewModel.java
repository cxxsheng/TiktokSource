package com.bytedance.android.shopping.buynow.viewmodel;

import X.C0E62;
import X.C349650DgW;
import X.C350060DhB;
import X.C352440Dl1;
import X.C352460Dl3;
import X.C352760DlX;
import X.C352810Dlc;
import X.C353740Dn7;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyParams;
import com.bytedance.android.shopping.sku.common.ability.SkuAbilityType;
import com.bytedance.android.shopping.sku.common.ability.SkuCommonAbility;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import java.util.Map;
import java.util.Stack;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BuyNowViewModel extends JediViewModel<BuyNowState> {
    public final C352460Dl3 a = new C352460Dl3(0);
    public final SkuPageState b = new SkuPageState();
    public final C353740Dn7 c = new C353740Dn7(this);
    public final SkuCommonAbility d;
    public YaTaInstance e;
    public Boolean f;
    public Map<?, ?> g;
    public String h;
    public Integer i;
    public String j;
    public final Stack<String> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f7084m;
    public C352440Dl1 n;
    public boolean o;
    public long p;
    public String q;
    public JSONObject r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public UltimateBuyParams f7085t;
    public C350060DhB u;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new BuyNowState(null, null);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        C349650DgW.LJ = null;
        super.onCleared();
    }

    public BuyNowViewModel() {
        SkuAbilityType type = SkuAbilityType.BUYNOW;
        Intrinsics.checkNotNullParameter(type, "type");
        this.d = new SkuCommonAbility(type);
        new JSONObject();
        this.h = "Init";
        this.j = "loading";
        this.k = new Stack<>();
        this.l = true;
        this.q = "";
        this.r = new JSONObject();
        this.s = true;
        this.u = new C350060DhB(false, 3);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.Map] */
    public final void Yk1() {
        if (this.r.length() <= 0) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = MapsKt__MapsKt.emptyMap();
        C352810Dlc.LJ(this.c, "receive_params_from_jsb", null, new ALambdaS532S0200000_7(objectRef, (Ref.ObjectRef<Map<String, Object>>) this, (BuyNowViewModel) 93));
        YaTaInstance yaTaInstance = this.e;
        if (yaTaInstance != null) {
            yaTaInstance.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(yaTaInstance, null, C352760DlX.LIZ, this.r.optString("type"), (Map) objectRef.element, "handleAsyncEvent"));
        }
        this.r = new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(com.bytedance.android.ec.yata.common.protocol.data.DownLinkData r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r2 = "tracker_common_params"
            r1 = 0
            if (r8 == 0) goto Lb4
            X.0Dl3 r0 = r6.a
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb4
            boolean r0 = com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt.LJIIIIZZ()
            if (r0 == 0) goto Lb4
            if (r7 == 0) goto Lb1
            java.util.Map r0 = r7.getGlobal()
            if (r0 == 0) goto Lb1
            java.lang.Object r2 = r0.get(r2)
        L1f:
            boolean r0 = r2 instanceof java.util.Map
            if (r0 == 0) goto Lae
            java.util.Map r2 = (java.util.Map) r2
        L25:
            java.util.Set<java.lang.String> r0 = X.C349570DgO.LIZJ
            X.0Dl3 r1 = r6.a
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r1.LJIIIZ
            java.lang.String r5 = r1.LJIIJ
            if (r0 == 0) goto La7
            if (r2 != 0) goto L74
            r2 = r0
        L32:
            java.lang.String r1 = "all_forbidden"
            r0 = 0
            r3 = 2
            boolean r1 = com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt.getBoolean(r2, r1, r0)
            r0 = 1
            if (r1 == 0) goto L6f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L41:
            r6.i = r0
            kotlin.Lazy r0 = com.bytedance.android.shopping.buynow.tracker.BuyNowLog.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateTrackerCommonParams "
            r1.append(r0)
            java.lang.Integer r0 = r6.i
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BuyNowFragment"
            com.bytedance.android.shopping.buynow.tracker.BuyNowLog.LIZLLL(r0, r1)
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L6e
            X.0Dn7 r0 = r6.c
            r0.getClass()
            com.bytedance.android.shopping.base.event.EventActionImpl r0 = r0.LJ
            r0.LIZ(r2)
        L6e:
            return
        L6f:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            goto L41
        L74:
            java.util.Map r4 = kotlin.collections.MapsKt.toMutableMap(r0)
            X.C616002Lr.LIZ(r4, r0, r2)
            boolean r0 = com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt.LIZIZ()
            if (r0 == 0) goto La6
            if (r5 == 0) goto La6
            java.lang.String r3 = "recommend_info"
            r4.put(r3, r5)
            java.lang.String r2 = "entrance_info"
            java.lang.Object r1 = r4.get(r2)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto La6
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto La6
            org.json.JSONObject r0 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r1)
            if (r0 == 0) goto La6
            com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt.safePut(r0, r3, r5)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            r4.put(r2, r0)
        La6:
            r2 = r4
        La7:
            if (r2 != 0) goto L32
            java.util.Map r2 = kotlin.collections.MapsKt.emptyMap()
            goto L32
        Lae:
            r2 = r1
            goto L25
        Lb1:
            r2 = r1
            goto L1f
        Lb4:
            if (r7 == 0) goto Lcf
            java.util.Map r0 = r7.getGlobal()
            if (r0 == 0) goto Lcf
            java.lang.Object r2 = r0.get(r2)
        Lc0:
            boolean r0 = r2 instanceof java.util.Map
            if (r0 == 0) goto Lc8
            java.util.Map r2 = (java.util.Map) r2
            if (r2 != 0) goto L32
        Lc8:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            goto L32
        Lcf:
            r2 = r1
            goto Lc0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel.Zk1(com.bytedance.android.ec.yata.common.protocol.data.DownLinkData, boolean):void");
    }
}
