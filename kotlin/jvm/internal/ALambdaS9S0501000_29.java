package kotlin.jvm.internal;

import X.C1379050lsi;
import X.C1379320lt9;
import X.C1379600ltb;
import X.C1379810ltw;
import X.C1380200luZ;
import X.InterfaceC1379660lth;
import X.InterfaceC1379800ltv;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.InfoStickerListView;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.IMStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.InfoStickerRecyclerViewAdapter;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class ALambdaS9S0501000_29 extends Lambda implements Function0 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0501000_29 aLambdaS9S0501000_29) {
        ((InfoStickerListView) aLambdaS9S0501000_29.l3).getUiAction().LJI.invoke(((InfoStickerListView) aLambdaS9S0501000_29.l3).getCategory(), (Effect) aLambdaS9S0501000_29.l2, (C1380200luZ) aLambdaS9S0501000_29.l0, ((Ref.ObjectRef) aLambdaS9S0501000_29.l1).element, Integer.valueOf(aLambdaS9S0501000_29.i5), new ALambdaS554S0200000_29((InfoStickerListView.FunctionalInfoStickerViewHolder) aLambdaS9S0501000_29.l4, (C1380200luZ) aLambdaS9S0501000_29.l0, 112));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0501000_29 aLambdaS9S0501000_29) {
        String url;
        String string;
        ((C1379320lt9) aLambdaS9S0501000_29.l3).c.setVisibility(4);
        InterfaceC1379660lth interfaceC1379660lth = ((IMStickerRecyclerViewContainer) aLambdaS9S0501000_29.l4).c;
        DownloadInfo downloadInfo = (DownloadInfo) aLambdaS9S0501000_29.l0;
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        if (interfaceC1379660lth.LJ(url)) {
            InterfaceC1379800ltv stickerClickListener = ((IMStickerRecyclerViewContainer) aLambdaS9S0501000_29.l4).getStickerClickListener();
            CustomSticker customSticker = (CustomSticker) aLambdaS9S0501000_29.l2;
            String absolutePath = ((File) aLambdaS9S0501000_29.l1).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            StickerMobParams.Companion.getClass();
            StickerMobParams stickerMobParamsLIZ = C1379810ltw.LIZ(true);
            IMStickerRecyclerViewContainer iMStickerRecyclerViewContainer = (IMStickerRecyclerViewContainer) aLambdaS9S0501000_29.l4;
            CustomSticker customSticker2 = (CustomSticker) aLambdaS9S0501000_29.l2;
            int i = aLambdaS9S0501000_29.i5;
            String creationId = iMStickerRecyclerViewContainer.d.getEditContextModel().getCreationId();
            String str = "";
            if (creationId == null) {
                creationId = "";
            }
            stickerMobParamsLIZ.setCreationId(creationId);
            stickerMobParamsLIZ.setTabName("IM");
            C1379050lsi category = iMStickerRecyclerViewContainer.getCategory();
            if (category == null || (string = Long.valueOf(category.LIZ).toString()) == null) {
                string = "";
            }
            stickerMobParamsLIZ.setTabId(string);
            stickerMobParamsLIZ.setStickerType("custom");
            stickerMobParamsLIZ.setPropId(customSticker2.getId());
            stickerMobParamsLIZ.setPanelPosition(i);
            String shootWay = iMStickerRecyclerViewContainer.d.getEditReportModel().getShootWay();
            if (shootWay != null) {
                str = shootWay;
            }
            stickerMobParamsLIZ.setShootWay(str);
            stickerMobParamsLIZ.setContentType(iMStickerRecyclerViewContainer.d.getContentType());
            stickerMobParamsLIZ.setContentSource(iMStickerRecyclerViewContainer.d.getContentSource());
            stickerMobParamsLIZ.setMultiContent(iMStickerRecyclerViewContainer.d.LIZ());
            stickerClickListener.LIZJ(customSticker, absolutePath, stickerMobParamsLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS9S0501000_29 aLambdaS9S0501000_29) {
        ((C1379600ltb) aLambdaS9S0501000_29.l3).c.setVisibility(4);
        InterfaceC1379800ltv stickerClickListener = ((MyStickerRecyclerViewContainer) aLambdaS9S0501000_29.l4).getStickerClickListener();
        CustomSticker customSticker = (CustomSticker) aLambdaS9S0501000_29.l0;
        String absolutePath = ((File) aLambdaS9S0501000_29.l1).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        StickerMobParams.Companion.getClass();
        StickerMobParams stickerMobParamsLIZ = C1379810ltw.LIZ(true);
        MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = (MyStickerRecyclerViewContainer) aLambdaS9S0501000_29.l4;
        InfoStickerItem infoStickerItem = (InfoStickerItem) aLambdaS9S0501000_29.l2;
        int i = aLambdaS9S0501000_29.i5;
        String creationId = myStickerRecyclerViewContainer.c.getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        stickerMobParamsLIZ.setCreationId(creationId);
        stickerMobParamsLIZ.setTabName("IM");
        stickerMobParamsLIZ.setTabId("我的");
        stickerMobParamsLIZ.setStickerType("custom");
        stickerMobParamsLIZ.setPropId(infoStickerItem.getEffectId());
        stickerMobParamsLIZ.setPanelPosition(i);
        String shootWay = myStickerRecyclerViewContainer.c.getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        stickerMobParamsLIZ.setShootWay(str);
        stickerMobParamsLIZ.setContentType(myStickerRecyclerViewContainer.c.getContentType());
        stickerMobParamsLIZ.setContentSource(myStickerRecyclerViewContainer.c.getContentSource());
        stickerMobParamsLIZ.setMultiContent(myStickerRecyclerViewContainer.c.LIZ());
        stickerClickListener.LIZJ(customSticker, absolutePath, stickerMobParamsLIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS9S0501000_29 r15) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS9S0501000_29.invoke$2(kotlin.jvm.internal.ALambdaS9S0501000_29):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S0501000_29(InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter, InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter2, Ref.ObjectRef<String> objectRef, int i, InfoStickerEffect infoStickerEffect, Effect effect, InfoStickerRecyclerViewAdapter.FunctionalInfoStickerViewHolder functionalInfoStickerViewHolder) {
        super(0);
        this.$t = functionalInfoStickerViewHolder;
        this.l3 = infoStickerRecyclerViewAdapter;
        this.l1 = infoStickerRecyclerViewAdapter2;
        this.i5 = objectRef;
        this.l0 = i;
        this.l2 = infoStickerEffect;
        this.l4 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0501000_29(C1379600ltb c1379600ltb, MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, CustomSticker customSticker, File file, InfoStickerItem infoStickerItem, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = c1379600ltb;
        this.l4 = myStickerRecyclerViewContainer;
        this.l0 = customSticker;
        this.l1 = file;
        this.l2 = infoStickerItem;
        this.i5 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S0501000_29(InfoStickerListView infoStickerListView, InfoStickerListView infoStickerListView2, Effect effect, C1380200luZ c1380200luZ, Ref.ObjectRef<String> objectRef, int i, InfoStickerListView.FunctionalInfoStickerViewHolder functionalInfoStickerViewHolder) {
        super(0);
        this.$t = functionalInfoStickerViewHolder;
        this.l3 = infoStickerListView;
        this.l2 = infoStickerListView2;
        this.l0 = effect;
        this.l1 = c1380200luZ;
        this.i5 = objectRef;
        this.l4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0501000_29(C1379320lt9 c1379320lt9, IMStickerRecyclerViewContainer iMStickerRecyclerViewContainer, DownloadInfo downloadInfo, CustomSticker customSticker, File file, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = c1379320lt9;
        this.l4 = iMStickerRecyclerViewContainer;
        this.l0 = downloadInfo;
        this.l2 = customSticker;
        this.l1 = file;
        this.i5 = i;
    }
}
