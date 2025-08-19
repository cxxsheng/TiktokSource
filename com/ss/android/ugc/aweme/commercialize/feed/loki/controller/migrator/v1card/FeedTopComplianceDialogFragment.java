package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card;

import X.AbstractC1520880pZT;
import X.C1525440pgp;
import X.C1565490qjQ;
import X.C1565550qjW;
import X.C1567810qnA;
import X.C1568020qnV;
import X.C1573640qwZ;
import X.C1573670qwc;
import X.C1574780qyP;
import X.C191Z;
import X.C195J;
import X.InterfaceC1504680p9L;
import X.InterfaceC1519340pWz;
import X.InterfaceC21510018zv;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiXBridgeMethodFinderImpl;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.FeedTopComplianceDialogFragment;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.loki.LokiServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class FeedTopComplianceDialogFragment extends DialogFragment implements SceneInterface {
    public static final C1573670qwc Companion = new C1573670qwc();
    public static int complianceUserSelect;
    public Aweme aweme;
    public int clickFrom;
    public String componentId = "card_9";
    public final LokiLayoutParams defaultLayoutParams = new LokiLayoutParams("default", 270, 295, Boolean.FALSE, null, null, null, null, null, null, null, null, 0, null, null, 0, 0, 0, "", null, null);
    public C191Z lokiHandler;
    public int userSelection;
    public C195J v1CardVM;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commercialize/feed/loki/controller/migrator/v1card/FeedTopComplianceDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FeedTopComplianceDialogFragment";
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final int getClickFrom() {
        return this.clickFrom;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final LokiLayoutParams getDefaultLayoutParams() {
        return this.defaultLayoutParams;
    }

    public final C195J getV1CardVM() {
        return this.v1CardVM;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setClickFrom(int i) {
        this.clickFrom = i;
    }

    public final void setV1CardVM(C195J c195j) {
        this.v1CardVM = c195j;
    }

    private final InterfaceC1504680p9L createUserSelectedReceiver(final Aweme aweme) {
        return new InterfaceC1504680p9L() { // from class: X.0qwX
            @Override // X.InterfaceC1504680p9L
            public final void LIZ(int i) {
                C1673830tYA<Boolean> c1673830tYA;
                C1673830tYA<C1573630qwY> c1673830tYA2;
                FeedTopComplianceDialogFragment.Companion.getClass();
                FeedTopComplianceDialogFragment.complianceUserSelect = i;
                C1573660qwb.LIZ(i, aweme);
                C1573630qwY c1573630qwY = new C1573630qwY(i, this.getClickFrom(), 1);
                C195J v1CardVM = this.getV1CardVM();
                if (v1CardVM != null && (c1673830tYA2 = v1CardVM.f4491t) != null) {
                    c1673830tYA2.postValue(c1573630qwY);
                }
                FeedTopComplianceDialogFragment feedTopComplianceDialogFragment = this;
                feedTopComplianceDialogFragment.userSelection = i;
                C195J v1CardVM2 = feedTopComplianceDialogFragment.getV1CardVM();
                if (v1CardVM2 != null && (c1673830tYA = v1CardVM2.o) != null) {
                    c1673830tYA.setValue(Boolean.FALSE);
                }
                C1573670qwc.LIZ(this.getContext(), this.getAweme(), c1573630qwY);
                this.dismiss();
            }
        };
    }

    public final void setComponentId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.componentId = str;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        return dialogOnCreateDialog;
    }

    private final List<String> getLokiData(Aweme aweme) {
        ArrayList arrayList = new ArrayList();
        Gson gson = GsonUtil.getGson();
        if (gson == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        CardStruct cardStructLJIJ = CommonAdDataBaseUtils.LJIJ(aweme);
        if (cardStructLJIJ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        LokiComponentData lokiComponentData = new LokiComponentData();
        lokiComponentData.setComponentId(this.componentId);
        lokiComponentData.setLayout(this.defaultLayoutParams);
        lokiComponentData.setTemplateUrl(cardStructLJIJ.getCardUrl());
        HashMap map = new HashMap();
        map.put("font_scale_type", 1);
        lokiComponentData.setHostData(map);
        lokiComponentData.setComponentType(2);
        String json = GsonProtectorUtils.toJson(gson, lokiComponentData);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        arrayList.add(json);
        return arrayList;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        C1573640qwZ c1573640qwZLIZIZ;
        InterfaceC21510018zv interfaceC21510018zvLIZLLL;
        IComponentView iComponentViewLJIIJ;
        View viewRealView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final Context context = getContext();
        if (context == null || (aweme = this.aweme) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (c1573640qwZLIZIZ = LokiServiceImpl.LIZJ().LIZIZ()) == null) {
            return;
        }
        Map<String, Class<? extends InterfaceC1519340pWz>> mapLIZ = C1568020qnV.LIZ();
        C1567810qnA c1567810qnA = new C1567810qnA();
        c1567810qnA.LIZ = context;
        c1567810qnA.LIZJ = aweme;
        ((ContextProviderFactory) c1567810qnA.LJIIIIZZ.LIZIZ.getValue()).registerHolder(InterfaceC1504680p9L.class, createUserSelectedReceiver(aweme));
        c1573640qwZLIZIZ.LIZ.LIZ = context;
        c1573640qwZLIZIZ.LIZ.LIZIZ = getLokiData(aweme);
        final LokiXBridgeMethodFinderImpl lokiXBridgeMethodFinderImpl = new LokiXBridgeMethodFinderImpl();
        c1573640qwZLIZIZ.LIZ.LJII = new C1525440pgp(mapLIZ, c1567810qnA, new AbstractC1520880pZT(context, lokiXBridgeMethodFinderImpl) { // from class: X.0qpH
            @Override // X.InterfaceC1519330pWy
            public final Map<String, InterfaceC1519340pWz> LIZIZ() {
                return MapsKt__MapsKt.plus(new ArrayMap(), MapsKt__MapsKt.emptyMap());
            }
        });
        c1573640qwZLIZIZ.LIZ.LIZJ = new C1565490qjQ(C1565550qjW.LIZ(), 2);
        Map<String, Object> monitorParams = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("rit", Integer.valueOf(awemeRawAdLIZIZ.getRit())), TuplesKt.to("value", awemeRawAdLIZIZ.getCreativeIdStr()));
        Intrinsics.checkNotNullParameter(monitorParams, "monitorParams");
        C1574780qyP c1574780qyP = c1573640qwZLIZIZ.LIZ;
        c1574780qyP.LJIIIIZZ = monitorParams;
        C191Z c191zLIZ = c1574780qyP.LIZ();
        this.lokiHandler = c191zLIZ;
        if (c191zLIZ != null) {
            c191zLIZ.render();
        }
        C191Z c191z = this.lokiHandler;
        if (c191z != null && (interfaceC21510018zvLIZLLL = c191z.LIZLLL(this.componentId)) != null && (iComponentViewLJIIJ = interfaceC21510018zvLIZLLL.LJIIJ()) != null && (viewRealView = iComponentViewLJIIJ.realView()) != null) {
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container)).addView(viewRealView, 0, new ViewGroup.LayoutParams(UnitUtils.dp2px(270.0d), UnitUtils.dp2px(295.0d)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close), new ACListenerS40S0100000_2(this, 1673));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f89, viewGroup, false);
    }
}
