package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1031790cqc;
import X.C19KP;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class ArticleFeedsAnchorInfo extends BaseFeedsAnchor {
    public final Activity x;
    public final String y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.ArticleFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.ArticleFeedsAnchorInfo", "mobAnchorShowRealImpl", "()V", "0");
        ((C19KP) this.z.getValue()).LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        super.onClick(view);
        ((C19KP) this.z.getValue()).LIZ(this.x);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.ArticleFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.ArticleFeedsAnchorInfo", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
        ((C19KP) this.z.getValue()).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        AnchorInfo anchorInfo;
        String openUrl;
        IMiniAppService service;
        super.LJIILLIIL(jSONObject, aweme);
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (openUrl = anchorInfo.getOpenUrl()) != null && BdpApiUtils.isAppBrandSchema(openUrl) && (service = MiniAppServiceProxy.inst().getService()) != null) {
            service.preloadMiniApp(openUrl);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArticleFeedsAnchorInfo(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 155));
    }
}
