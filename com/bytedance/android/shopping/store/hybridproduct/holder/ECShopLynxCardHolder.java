package com.bytedance.android.shopping.store.hybridproduct.holder;

import X.C0NN8;
import X.C0NN9;
import X.C0NNA;
import X.C0NNF;
import X.C346330DbA;
import X.C596560NLf;
import X.C596600NLj;
import X.C602430NdG;
import X.InterfaceC596590NLi;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.hybrid.bridge.LynxStatefulBridgeProxy;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.list.entity.ECLynxCardPage;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.utils.playable.PlayAbleType;
import com.bytedance.android.shopping.store.hybridproduct.holder.ECShopLynxCardHolder;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECShopLynxCardHolder extends ECLynxCardHolder implements C0NN9 {
    public final ViewGroup R;
    public final ECStoreViewModel S;
    public boolean T;
    public float U;
    public String V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public C0NNF f7259X;

    /* renamed from: Y, reason: collision with root package name */
    public String f7260Y;
    public final C596560NLf Z;

    @Override // X.C0NN9
    public final Rect LJJLIIIIJ() {
        return null;
    }

    @Override // X.C0NN9
    public final void LJJIFFI() {
        C0NNA.LIZ(this);
    }

    @Override // X.C0NN9
    public final void LJJIJIIJIL() {
        C0NNA.LIZJ(this);
    }

    @Override // X.C0NN9
    public final void LJJLIIIJ() {
        C0NNA.LIZIZ(this);
    }

    @Override // X.C0NN9
    public final PlayAbleType LJLJJLL() {
        return PlayAbleType.VIDEO;
    }

    @Override // X.C0NN9
    public final C0NNF LJLL() {
        return this.f7259X;
    }

    @Override // X.C0NN9
    public final boolean isPlaying() {
        return this.W;
    }

    @Override // X.C0NN9
    public final void LIZLLL() throws JSONException {
        LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.C0NN9
    public final void LJJIJ() throws JSONException {
        w2(PlayStatus.PAUSE);
    }

    @Override // X.C0NN9
    public final void pausePlay() throws JSONException {
        LJJIJ();
        LJJIFFI();
    }

    @Override // X.C0NN9
    public final void stopPlay() throws JSONException {
        LJJLIIIJILLIZJL();
        LJJIJIIJIL();
    }

    @Override // X.C0NN9
    public final void LJJJLL() throws JSONException {
        this.W = true;
        w2(PlayStatus.PLAY);
    }

    @Override // X.C0NN9
    public final void LJJLIIIJILLIZJL() throws JSONException {
        this.W = false;
        w2(PlayStatus.STOP);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() {
        super.onUnbind();
        this.S.b4 = null;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder
    public final Map<String, IDLXBridgeMethod> u2() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("shop.lynx.play", new LynxStatefulBridgeProxy(new ALambdaS898S0100000_14(this, 320), "shop.lynx.play")));
    }

    @Override // X.C0NN9
    public final void U1(C0NN8 c0nn8) {
        this.f7259X = c0nn8;
    }

    public final void w2(PlayStatus playStatus) throws JSONException {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("作品播控");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("itemId:");
        sb.append(this.V);
        sb.append(",status:");
        sb.append(playStatus.getStatus());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("itemId", this.V);
        jSONObject.put("status", playStatus.getStatus());
        ECLynxCard lynxCard = getLynxCard();
        if (lynxCard != null) {
            lynxCard.sendEventByJSON("shop_lynx_play", jSONObject);
        }
    }

    @Override // X.C0NN9
    public final List<C0NN9> LJJJJIZL(Rect visibleArea) {
        ECStoreViewModel eCStoreViewModel;
        boolean z;
        IAdapterService iAdapterService;
        ECLynxCard lynxCard;
        View viewKitRealView;
        ECLynxCard lynxCard2;
        IVideoFloatWindowAdapter liveWindowService;
        C602430NdG<Float> c602430NdG;
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        if (!this.T) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ECStoreViewModel eCStoreViewModel2 = this.S;
        if ((eCStoreViewModel2 != null && eCStoreViewModel2.bl1()) || ((eCStoreViewModel = this.S) != null && eCStoreViewModel.al1())) {
            z = true;
        } else {
            z = false;
        }
        ECStoreViewModel eCStoreViewModel3 = this.S;
        Float value = null;
        if (eCStoreViewModel3 != null && (c602430NdG = eCStoreViewModel3.C1) != null) {
            value = c602430NdG.getValue();
        }
        float f = 1.0f;
        boolean zAreEqual = Intrinsics.areEqual(value, 1.0f);
        if ((z && !zAreEqual) || ((iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null && liveWindowService.isFloatWindowShowing())) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        String str = this.f7260Y;
        if ((str == null || (lynxCard2 = getLynxCard()) == null || (viewKitRealView = lynxCard2.tryFindElementByName(str)) == null) && ((lynxCard = getLynxCard()) == null || (viewKitRealView = lynxCard.kitRealView()) == null)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (this.W) {
            f = this.U;
        }
        if (!C596600NLj.LIZ(viewKitRealView, visibleArea, f)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0NLf] */
    public ECShopLynxCardHolder(C346330DbA layout, String sceneId, ECStoreViewModel storeViewModel) {
        super(layout, sceneId, ECLynxCardPage.Default.INSTANCE, null, null, null, MapsKt__MapsKt.emptyMap(), null, null, true);
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.R = layout;
        this.S = storeViewModel;
        this.U = 0.5f;
        this.Z = new InterfaceC596590NLi() { // from class: X.0NLf
            @Override // X.InterfaceC596590NLi
            public void onEvent(String eventName, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                ECShopLynxCardHolder eCShopLynxCardHolder = this.LIZ;
                eCShopLynxCardHolder.getClass();
                ECLynxCard lynxCard = eCShopLynxCardHolder.getLynxCard();
                if (lynxCard != null) {
                    lynxCard.sendEventByJSON(eventName, jSONObject);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(java.lang.Object r8, java.lang.String r9, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO.ECHybridListItemConfig r10) {
        /*
            r7 = this;
            java.lang.String r0 = "itemId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            super.onBind(r8, r9, r10)
            r3 = 1
            r1 = 0
            if (r10 == 0) goto L80
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListLynxItemConfigVO r0 = r10.getLynxConfig()
            if (r0 == 0) goto L2d
            double r5 = r0.getPredictHeight()
            android.view.ViewGroup r4 = r7.R
            boolean r0 = r4 instanceof X.C346330DbA
            if (r0 == 0) goto L2d
            com.bytedance.android.ec.hybrid.list.view.ECPredictHeightLayout r4 = (com.bytedance.android.ec.hybrid.list.view.ECPredictHeightLayout) r4
            if (r4 == 0) goto L2d
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r2 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            java.lang.Double r0 = java.lang.Double.valueOf(r5)
            int r0 = r2.getDp(r0)
            r4.predictHeight(r0, r3)
        L2d:
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListLynxItemConfigVO r0 = r10.getLynxConfig()
            if (r0 == 0) goto L80
            java.util.HashMap r2 = r0.getExtra()
            if (r2 == 0) goto L81
            java.lang.String r0 = "play_area_rate"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L81
            java.lang.Float r0 = kotlin.text.StringsKt.toFloatOrNull(r0)
            if (r0 == 0) goto L81
            float r0 = r0.floatValue()
        L4d:
            r7.U = r0
            if (r2 == 0) goto L7e
            java.lang.String r0 = "player_item_types"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L7e
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L7e
            int r0 = r0.intValue()
            if (r0 != r3) goto L7e
        L67:
            r7.T = r3
            if (r2 == 0) goto L73
            java.lang.String r0 = "play_name"
            java.lang.Object r1 = r2.get(r0)
            java.lang.String r1 = (java.lang.String) r1
        L73:
            r7.f7260Y = r1
            r7.V = r9
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r1 = r7.S
            X.0NLf r0 = r7.Z
            r1.b4 = r0
            return
        L7e:
            r3 = 0
            goto L67
        L80:
            r2 = r1
        L81:
            float r0 = r7.U
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.hybridproduct.holder.ECShopLynxCardHolder.onBind(java.lang.Object, java.lang.String, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO$ECHybridListItemConfig):void");
    }
}
