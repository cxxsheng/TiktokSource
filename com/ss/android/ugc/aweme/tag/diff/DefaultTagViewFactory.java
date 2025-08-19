package com.ss.android.ugc.aweme.tag.diff;

import X.C1396570mKy;
import X.C1396660mL7;
import X.C1G4I;
import X.C20795816Jd;
import X.C741830Swc;
import X.C743150Syk;
import X.InterfaceC1327640kXn;
import X.InterfaceC20796016Jf;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.services.PoiSearchService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.aweme.tag.datasource.TagPanelDataCenter;
import com.ss.android.ugc.aweme.tag.widget.pagerview.CustomTagContainerView;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectUserTagContainerView;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DefaultTagViewFactory implements C1G4I {
    @Override // X.C1G4I
    public final TagPanelDataCenter LJI() {
        return new TagPanelDataCenter();
    }

    @Override // X.C1G4I
    public final CustomTagContainerView LIZ(Context context, TagStickerController mTagStickerController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mTagStickerController, "mTagStickerController");
        return new CustomTagContainerView(context, mTagStickerController);
    }

    @Override // X.C1G4I
    public final void LIZIZ(View contentView, View emptyView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(emptyView, "emptyView");
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.uje);
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        builderNewBuilder.setEmptyView(emptyView);
        dmtStatusView.setBuilder(builderNewBuilder);
    }

    @Override // X.C1G4I
    public final void LJII(View view, String inputContent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(inputContent, "inputContent");
        if (view instanceof CustomTagContainerView) {
            ((CustomTagContainerView) view).LJ(new C1396660mL7(null, 0, inputContent, "", "", 0, null));
        }
    }

    @Override // X.C1G4I
    public final C1396570mKy LIZLLL(Function0 onFooterBind, Function1 onSelect, Function1 onBind) {
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        Intrinsics.checkNotNullParameter(onFooterBind, "onFooterBind");
        return new C1396570mKy(onSelect, onBind, onFooterBind);
    }

    @Override // X.C1G4I
    public final SelectUserTagContainerView LJFF(Context context, TagStickerController mTagStickerController, C743150Syk config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mTagStickerController, "mTagStickerController");
        Intrinsics.checkNotNullParameter(config, "config");
        return new SelectUserTagContainerView(context, mTagStickerController, config);
    }

    @Override // X.C1G4I
    public final C741830Swc LJIIIIZZ(Context context, InteractStickerStruct struct, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(struct, "struct");
        TagInteractionStickerStruct tagInteractionStickerStruct = struct.tagInteraction;
        if (tagInteractionStickerStruct == null) {
            tagInteractionStickerStruct = new TagInteractionStickerStruct();
        }
        return new C741830Swc(context, tagInteractionStickerStruct, i);
    }

    @Override // X.C1G4I
    public final void LIZJ(Context context, InterfaceC1327640kXn view, View emptyView, Function0<Unit> onRetry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emptyView, "emptyView");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyView(emptyView);
        builderCreateDefaultBuilder.setColorMode(1);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f1187ad, new ACListenerS40S0100000_2(onRetry, 4087));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
    }

    @Override // X.C1G4I
    public final View LJ(Context context, Function1<? super View, Unit> emptyViewBuilder, final Function1<? super PoiStruct, Unit> onPoiSelect, final Function0<Unit> onEmptyFooterClick, final Function2<? super Boolean, ? super String, Unit> onPoiRequestFinish, final Function1<? super PoiStruct, Unit> onPoiItemShow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(emptyViewBuilder, "emptyViewBuilder");
        Intrinsics.checkNotNullParameter(onPoiSelect, "onPoiSelect");
        Intrinsics.checkNotNullParameter(onEmptyFooterClick, "onEmptyFooterClick");
        Intrinsics.checkNotNullParameter(onPoiRequestFinish, "onPoiRequestFinish");
        Intrinsics.checkNotNullParameter(onPoiItemShow, "onPoiItemShow");
        C20795816Jd c20795816JdLJ = PoiSearchService.LJII().LJ(context, new ALambdaS885S0100000_1(emptyViewBuilder, (Function1<? super Boolean, Unit>) 278), new InterfaceC20796016Jf() { // from class: X.0otb
            @Override // X.InterfaceC20796016Jf
            public final void LIZJ() {
                onEmptyFooterClick.invoke();
            }

            @Override // X.InterfaceC20796016Jf
            public final void LIZIZ(PoiStruct poiStruct) {
                onPoiSelect.invoke(poiStruct);
            }

            @Override // X.InterfaceC20796016Jf
            public final void LIZLLL(PoiStruct poiStruct) {
                onPoiItemShow.invoke(poiStruct);
            }

            @Override // X.InterfaceC20796016Jf
            public final void LIZ(String str, boolean z) {
                onPoiRequestFinish.invoke(Boolean.valueOf(z), str);
            }
        });
        Intrinsics.checkNotNull(c20795816JdLJ);
        return c20795816JdLJ;
    }
}
