package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import X.AbstractC331090Crg;
import X.C0D60;
import X.C329670CpO;
import X.C330320CqR;
import X.C330400CqZ;
import X.C330570Cqq;
import X.C330580Cqr;
import X.C330590Cqs;
import X.C330790CrC;
import X.C330910CrO;
import X.C330960CrT;
import X.C331000CrX;
import X.C331160Crn;
import X.C334320Cwt;
import X.C357840Dtj;
import X.InterfaceC319430CXi;
import X.InterfaceC327120ClH;
import X.InterfaceC328310CnC;
import X.InterfaceC328350CnG;
import X.InterfaceC329720CpT;
import X.InterfaceC330420Cqb;
import X.InterfaceC330490Cqi;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.model.ProductPriceInfo;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.HeadVideoExtraInfo;
import com.bytedance.android.ec.model.response.VideoExtraInfo;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.dto.business.SkuSpecInfo;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VH;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.EventDispatcher;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.HeadAbilityManager;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoAutoPlayController;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.BgDecorLayer;
import com.bytedance.android.shopping.api.host.feed.IECFeedHostService;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class AnchorV4HeadV2VH extends C0D60<AnchorV4HeadV2VO> implements InterfaceC327120ClH, InterfaceC328310CnC, InterfaceC319430CXi {
    public final VisibleLogManager b;
    public final RecyclerView c;
    public final AnchorV4VM d;
    public final HeadAbilityManager e;
    public boolean f;
    public final Set<String> g;
    public boolean h;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.InterfaceC328310CnC
    public final void LLLLILI(boolean z) {
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() {
        super.onDestroy();
        this.e.h.onDestroy();
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ExtensionsKt.LIZIZ((ViewGroup) view, this);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onCreate() {
        super.onCreate();
        this.d.vm1(this);
        this.d.bm1(new ALambdaS891S0100000_7(this, 241));
        this.e.h.LJIILLIIL(new InterfaceC330490Cqi() { // from class: X.0CqY
            public String a;

            @Override // X.InterfaceC330490Cqi
            public final void LIZLLL(boolean z) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJ(int i, boolean z) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJFF(float f) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIIJ(boolean z) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIILL() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIIZILJ(int i, ImageInfo imageInfo, boolean z, int i2) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJ() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJI(int i, Boolean bool) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJJLI() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJ() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJI(int i) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJIFFI(boolean z) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJIJL(int i) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void onDestroy() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void onPause() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void onResume() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIIIIZZ() {
                InterfaceC327280ClX interfaceC327280ClX = this.b.d.l;
                if (interfaceC327280ClX != null) {
                    interfaceC327280ClX.renderFinishFirstImageFrame();
                }
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIILJJIL() {
                InterfaceC333750Cvy interfaceC333750Cvy = this.b.d.f7054X;
                if (interfaceC333750Cvy != null) {
                    interfaceC333750Cvy.LJ();
                }
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJJ(String str) {
                List<SkuSpecInfo> skuSpecInfo;
                if (Intrinsics.areEqual(this.a, str)) {
                    return;
                }
                this.a = str;
                CommonMeta commonMetaBl1 = this.b.d.bl1();
                if (commonMetaBl1 != null && (skuSpecInfo = commonMetaBl1.getSkuSpecInfo()) != null) {
                    int size = skuSpecInfo.size();
                    AnchorV4VM anchorV4VM = this.b.d;
                    SkuRestoreState skuRestoreState = anchorV4VM.k;
                    if (skuRestoreState != null) {
                        if (skuRestoreState.getSelectSkuKeys().length != 0) {
                            skuRestoreState.getSelectSkuKeys()[0] = str;
                        }
                        anchorV4VM.Gl1(skuRestoreState, true);
                    } else {
                        SkuRestoreState skuRestoreState2 = new SkuRestoreState(size);
                        if (skuRestoreState2.getSelectSkuKeys().length != 0) {
                            skuRestoreState2.getSelectSkuKeys()[0] = str;
                        }
                        anchorV4VM.Gl1(skuRestoreState2, true);
                    }
                }
                this.b.d.Ml1(new SkuProductDetailInfo(null, new ProductPriceInfo(null, null, new PromotionDiscountPrice(null, null, "", ""), null, null, 24, null), null, null, true, null, false, 108, null));
            }

            @Override // X.InterfaceC330490Cqi
            public final void onPageSelected(int i) {
                AnchorV4HeadV2VO anchorV4HeadV2VO;
                List<HeaderContentModel> cells;
                HeaderContentModel headerContentModel;
                HeaderMediaModel media;
                String strLIZLLL;
                String productId;
                IECFeedHostService iECFeedHostService;
                AnchorV4HeadV2VH anchorV4HeadV2VH = this.b;
                anchorV4HeadV2VH.getClass();
                if (BusinessSample.LJIIJ() && ECExperiments.LJIL() == 1 && (anchorV4HeadV2VO = anchorV4HeadV2VH.e.g) != null && (cells = anchorV4HeadV2VO.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i)) != null && (media = headerContentModel.getMedia()) != null && media.getPreviewType() == 1 && !anchorV4HeadV2VH.g.contains(String.valueOf(i))) {
                    anchorV4HeadV2VH.g.add(String.valueOf(i));
                    C329630CpK c329630CpKLIZLLL = anchorV4HeadV2VH.e.i.LIZLLL(i);
                    if (c329630CpKLIZLLL != null) {
                        boolean z = C329630CpK.LJ;
                        strLIZLLL = c329630CpKLIZLLL.LIZLLL(false);
                    } else {
                        strLIZLLL = null;
                    }
                    CommonMeta commonMetaBl1 = anchorV4HeadV2VH.d.bl1();
                    if (commonMetaBl1 != null && (productId = commonMetaBl1.getProductId()) != null && (iECFeedHostService = C2399541Ipp.LIZIZ.getIECFeedHostService()) != null) {
                        iECFeedHostService.preloadKolHeadFirstResponse(productId, strLIZLLL, AFLambdaS359S0000000_7.get$arr$(120));
                    }
                }
            }
        });
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onViewHolderPrepared() {
        AbstractC331090Crg abstractC331090Crg;
        RecyclerView recyclerView;
        super.onViewHolderPrepared();
        if (this.h) {
            return;
        }
        this.h = true;
        HeadAbilityManager headAbilityManager = this.e;
        AnchorV4VM anchorV4VM = this.d;
        headAbilityManager.getClass();
        Intrinsics.checkNotNullParameter(anchorV4VM, "<set-?>");
        headAbilityManager.c = anchorV4VM;
        C329670CpO c329670CpO = this.d.y2;
        final C330320CqR c330320CqR = this.e.i;
        c330320CqR.getClass();
        c329670CpO.h = new InterfaceC329720CpT() { // from class: X.0CqK
            @Override // X.InterfaceC329720CpT
            public final void LIZIZ() {
                InterfaceC330420Cqb interfaceC330420Cqb = c330320CqR.LIZ;
                interfaceC330420Cqb.tg(interfaceC330420Cqb.getCurrentPosition(), true);
            }

            @Override // X.InterfaceC329720CpT
            public final C329630CpK getVideoModel() {
                C330320CqR c330320CqR2 = c330320CqR;
                return c330320CqR2.LIZLLL(c330320CqR2.LIZ.getCurrentPosition());
            }

            @Override // X.InterfaceC329720CpT
            public final AbstractC329930Cpo LIZ() {
                C330320CqR c330320CqR2 = c330320CqR;
                PlayerBlock playerBlockLIZIZ = c330320CqR2.LIZIZ(c330320CqR2.LIZ.getCurrentPosition());
                if (playerBlockLIZIZ != null) {
                    return playerBlockLIZIZ.m330getSharePlayer();
                }
                return null;
            }

            @Override // X.InterfaceC329720CpT
            public final boolean isPlaying() {
                C330320CqR c330320CqR2 = c330320CqR;
                PlayerBlock playerBlockLIZIZ = c330320CqR2.LIZIZ(c330320CqR2.LIZ.getCurrentPosition());
                if (playerBlockLIZIZ == null || !playerBlockLIZIZ.isPlaying()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC329720CpT
            public final Map<String, Object> LJ() {
                Map<String, Object> mapEmptyMap;
                String strLJII;
                VideoExtraInfo videoExtraInfoLIZIZ;
                HeadVideoExtraInfo head;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C329630CpK videoModel = getVideoModel();
                if (videoModel == null || (videoExtraInfoLIZIZ = videoModel.LIZIZ()) == null || (head = videoExtraInfoLIZIZ.getHead()) == null || (mapEmptyMap = head.getFloatTrackMeta()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.putAll(mapEmptyMap);
                C329630CpK videoModel2 = getVideoModel();
                if (videoModel2 == null || (strLJII = videoModel2.LJII()) == null) {
                    strLJII = "";
                }
                linkedHashMap.put("video_id", strLJII);
                return linkedHashMap;
            }

            @Override // X.InterfaceC329720CpT
            public final boolean LIZJ() {
                List<HeaderContentModel> cells;
                HeaderContentModel headerContentModel;
                HeaderMediaModel media;
                HeaderContentModel multiPreviewCell;
                HeaderMediaModel media2;
                AnchorV4HeadV2VO anchorV4HeadV2VORS = c330320CqR.LIZ.rS();
                if (anchorV4HeadV2VORS != null && (multiPreviewCell = anchorV4HeadV2VORS.getMultiPreviewCell(c330320CqR.LIZ.getCurrentPosition(), 0)) != null && (media2 = multiPreviewCell.getMedia()) != null && media2.getSupportPreview()) {
                    return true;
                }
                AnchorV4HeadV2VO anchorV4HeadV2VORS2 = c330320CqR.LIZ.rS();
                if (anchorV4HeadV2VORS2 != null && (cells = anchorV4HeadV2VORS2.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, c330320CqR.LIZ.getCurrentPosition())) != null && (media = headerContentModel.getMedia()) != null && media.getSupportPreview()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC329720CpT
            public final boolean LIZLLL() {
                C329630CpK videoModel;
                VideoExtraInfo videoExtraInfoLIZIZ;
                HeadVideoExtraInfo head;
                Integer videoType;
                List<C331490CsK> headerTabs;
                Object next;
                Map<String, Object> mapLJII;
                AnchorV4HeadV2VO anchorV4HeadV2VORS = c330320CqR.LIZ.rS();
                Object obj = null;
                if (anchorV4HeadV2VORS != null && (headerTabs = anchorV4HeadV2VORS.getHeaderTabs()) != null) {
                    C330320CqR c330320CqR2 = c330320CqR;
                    Iterator<T> it = headerTabs.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C331490CsK) next).LIZ(c330320CqR2.LIZ.getCurrentPosition())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C331490CsK c331490CsK = (C331490CsK) next;
                    if (c331490CsK != null && (mapLJII = c331490CsK.LJII()) != null) {
                        obj = mapLJII.get("type");
                    }
                }
                if (Intrinsics.areEqual(obj, "videos") || (videoModel = getVideoModel()) == null || (videoExtraInfoLIZIZ = videoModel.LIZIZ()) == null || (head = videoExtraInfoLIZIZ.getHead()) == null || (videoType = head.getVideoType()) == null || videoType.intValue() != 1) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC329720CpT
            public final void seek(float f, boolean z) {
                C330320CqR c330320CqR2 = c330320CqR;
                PlayerBlock playerBlockLIZIZ = c330320CqR2.LIZIZ(c330320CqR2.LIZ.getCurrentPosition());
                if (playerBlockLIZIZ != null) {
                    if (z) {
                        playerBlockLIZIZ.LJI();
                    }
                    playerBlockLIZIZ.LJJIIZ(f * 100);
                }
            }
        };
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.headv2.container.AnchorV4HeadV2ViewWrapper");
        C330400CqZ c330400CqZ = (C330400CqZ) view;
        c330400CqZ.setHeadAbility(this.e);
        RecyclerView recyclerView2 = this.c;
        C330910CrO c330910CrO = null;
        if ((recyclerView2 instanceof AbstractC331090Crg) && (abstractC331090Crg = (AbstractC331090Crg) recyclerView2) != null) {
            InterfaceC330420Cqb headAbility = c330400CqZ.getHeadAbility();
            if (headAbility != null) {
                recyclerView = headAbility.getRecyclerView();
            } else {
                recyclerView = null;
            }
            if (recyclerView instanceof C330910CrO) {
                c330910CrO = (C330910CrO) recyclerView;
            }
            abstractC331090Crg.setInterceptHandler(c330910CrO);
        }
    }

    @Override // X.InterfaceC328310CnC
    public final void LJIIJ(boolean z) {
        this.e.h.LJIIJ(z);
    }

    @Override // X.InterfaceC328310CnC
    public final void LJJIJL(int i) {
        this.e.h.LJJIJL(i);
    }

    @Override // X.InterfaceC328310CnC
    public final void g1(boolean z) {
        this.e.h.LJJIFFI(z);
    }

    @Override // X.InterfaceC328310CnC
    public final void onOffset(float f) {
        this.e.h.LJFF(f);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0Cqj] */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) throws JSONException {
        AnchorV4HeadV2VO anchorV4HeadV2VO;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        HeaderMediaModel media;
        boolean z;
        BgDecorLayer bgDecorLayer;
        List<HeaderContentModel> cells2;
        HeaderContentModel headerContentModel2;
        C331000CrX multiPreview;
        List<C330960CrT> listLIZ;
        C331000CrX multiPreview2;
        List<C330960CrT> listLIZ2;
        AnchorV4HeadV2VO item = (AnchorV4HeadV2VO) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        HeadAbilityManager headAbilityManager = this.e;
        if (headAbilityManager.g != null && !headAbilityManager.B) {
            return;
        }
        boolean z2 = C331160Crn.LIZ;
        C331160Crn.LIZ = item.getEnableVideoCollection();
        C331160Crn.LIZIZ = item.getEnableAIVideo();
        this.e.g = item;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.headv2.container.AnchorV4HeadV2ViewWrapper");
        C330580Cqr headView = ((C330400CqZ) view).getHeadView();
        if (headView != null) {
            List<HeaderContentModel> cells3 = item.getCells();
            if (cells3 != null && cells3.size() > 0 && (cells2 = item.getCells()) != null && (headerContentModel2 = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells2, 0)) != null && headerContentModel2.getMultiPreview() != null) {
                HeaderContentModel headerContentModel3 = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(item.getCells(), 0);
                if (headerContentModel3 != null && (multiPreview2 = headerContentModel3.getMultiPreview()) != null && (listLIZ2 = multiPreview2.LIZ()) != null && listLIZ2.size() == 2) {
                    headView.a.FA(2);
                } else {
                    HeaderContentModel headerContentModel4 = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(item.getCells(), 0);
                    if (headerContentModel4 != null && (multiPreview = headerContentModel4.getMultiPreview()) != null && (listLIZ = multiPreview.LIZ()) != null && listLIZ.size() == 3) {
                        headView.a.FA(3);
                    }
                }
            } else if (item.getContainerConfig() != null && item.getContainerConfig().LIZ() == 1) {
                headView.a.FA(1);
            }
            Integer numZf = headView.a.zf();
            if ((numZf == null || numZf.intValue() != 0) && headView.a.Mv() == null) {
                VideoModel videoData = item.getVideoData(0, null);
                if (videoData != null) {
                    if (!videoData.getAutoPlay()) {
                        if (videoData.getAutoPlayForBiz()) {
                            HeadVideoAutoPlayController headVideoAutoPlayController = HeadVideoAutoPlayController.LIZ;
                            if (HeadVideoAutoPlayController.LIZIZ(headView.a)) {
                            }
                        }
                        headView.a.ig(Boolean.FALSE);
                    }
                    headView.a.ig(Boolean.TRUE);
                } else {
                    headView.a.ig(Boolean.FALSE);
                }
            }
            if (headView.a.getAnchorV4VM().pl1().LJJIIJ && !headView.f1472m) {
                headView.f1472m = true;
                headView.b.LJ = null;
            }
            if (headView.j != null) {
                if (item.getLocalIsFromJisoo()) {
                    TextView textView = headView.j;
                    if (textView != null) {
                        textView.setBackgroundColor(-16776961);
                    }
                } else if (C334320Cwt.LIZ) {
                    TextView textView2 = headView.j;
                    if (textView2 != null) {
                        textView2.setBackgroundColor(-16711936);
                    }
                } else {
                    TextView textView3 = headView.j;
                    if (textView3 != null) {
                        textView3.setBackgroundColor(-65536);
                    }
                }
            }
            final C330790CrC c330790CrC = headView.f;
            final List<HeaderContentModel> cells4 = item.getCells();
            final ScrollContainerFooter footer = item.getFooter();
            c330790CrC.getClass();
            final ?? r6 = new Runnable() { // from class: X.0Cqj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((ArrayList) c330790CrC.d).clear();
                    List<HeaderContentModel> list = c330790CrC.d;
                    List<HeaderContentModel> listEmptyList = cells4;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    ((ArrayList) list).addAll(listEmptyList);
                    C330790CrC c330790CrC2 = c330790CrC;
                    c330790CrC2.e = footer;
                    c330790CrC2.notifyDataSetChanged();
                }
            };
            if (c330790CrC.c.isComputingLayout()) {
                Lazy lazy = UIUtils.LIZ;
                UIUtils.LIZIZ().post(new Runnable() { // from class: X.0Cqw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!c330790CrC.c.isComputingLayout()) {
                            r6.run();
                        }
                    }
                });
            } else {
                r6.run();
            }
            if (headView.a.L9(null, null) && (bgDecorLayer = headView.l) != null) {
                C330910CrO c330910CrO = headView.c;
                c330910CrO.getClass();
                c330910CrO.l = bgDecorLayer;
            }
            headView.g.LIZ(item.getPendants());
        }
        AnchorV4VM anchorV4VM = this.d;
        HeadAbilityManager headAbility = this.e;
        anchorV4VM.getClass();
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        anchorV4VM.L1 = headAbility;
        Iterator it = ((ArrayList) this.d.H1).iterator();
        while (it.hasNext()) {
            InterfaceC328350CnG interfaceC328350CnG = (InterfaceC328350CnG) it.next();
            if (item.getSizeType() == 1) {
                z = true;
            } else {
                z = false;
            }
            interfaceC328350CnG.k3(z);
        }
        Iterator it2 = ((ArrayList) this.d.H1).iterator();
        while (it2.hasNext()) {
            ((InterfaceC328350CnG) it2.next()).i3();
        }
        List<HeaderContentModel> cells5 = item.getCells();
        if (cells5 == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.firstOrNull((List) cells5)) == null || (media = headerContentModel.getMedia()) == null || media.getImageUrl() == null) {
            Lazy lazy2 = UIUtils.LIZ;
            UIUtils.LIZIZ().postDelayed(new Runnable() { // from class: X.0Cqx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e.h.LJIIIIZZ();
                }
            }, 300L);
        }
        VisibleLogManager.LIZ(this.b, this, item);
        if (!this.f || (anchorV4HeadV2VO = this.e.g) == null || (cells = anchorV4HeadV2VO.getCells()) == null || cells.size() <= 0) {
            return;
        }
        this.f = false;
        if (this.e.bG() != this.e.getCurrentPosition()) {
            HeadAbilityManager headAbilityManager2 = this.e;
            headAbilityManager2.h.LJIJI(headAbilityManager2.bG(), null);
        }
        C330570Cqq c330570Cqq = this.e.x;
        C330590Cqs c330590CqsLIZ = c330570Cqq.LIZ(c330570Cqq.LIZ.getCurrentPosition());
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        if (c330590CqsLIZ.LIZIZ == null) {
            c330590CqsLIZ.LIZIZ = lValueOf;
        }
        c330590CqsLIZ.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4HeadV2VH(Context context, VisibleLogManager logManager, RecyclerView recyclerView, AnchorV4VM anchorV4VM) {
        super(new C330400CqZ(context), false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.b = logManager;
        this.c = recyclerView;
        this.d = anchorV4VM;
        EventDispatcher eventDispatcher = new EventDispatcher();
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.e = new HeadAbilityManager(eventDispatcher, context, itemView);
        this.f = true;
        this.g = new LinkedHashSet();
    }
}
