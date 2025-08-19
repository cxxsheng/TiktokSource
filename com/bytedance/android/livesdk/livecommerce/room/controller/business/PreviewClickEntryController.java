package com.bytedance.android.livesdk.livecommerce.room.controller.business;

import X.C0OXR;
import X.C2214471Bf0;
import X.C2214481Bf1;
import X.C2345541Gkv;
import X.C330280CqN;
import X.C622280OMd;
import X.C623780ORx;
import X.C624110OTe;
import X.C624500OUr;
import X.C624540OUv;
import X.InterfaceC625260OXp;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.model.ECVideoFloatManagerListener;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PreviewClickEntryController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class PreviewClickEntryController extends C0OXR {
    public boolean c;
    public boolean d;
    public boolean e;
    public ExplainCardViewModel f;
    public final List<String> g;
    public final C330280CqN h;
    public final C624500OUr i;
    public final Function0<Unit> j;
    public final C624540OUv k;

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onPause() {
        this.d = false;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onExitRoom() {
        super.onExitRoom();
        this.f = null;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onResume() {
        this.d = true;
        if (this.c) {
            ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
            if (iLiveCommerceService != null) {
                iLiveCommerceService.showCurrentInteractionUIOrExitRoom(LJJIIJZLJL());
            }
            this.c = false;
        }
    }

    public final void LJJIJL(ExplainCardViewModel instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.f = instance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0CqN] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0OUr] */
    public PreviewClickEntryController(InterfaceC625260OXp roomResources) {
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
        this.g = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"AnchorV4Fragment", "LivePromotionListFragment", "SkuFragment", "SkuPanelOptimizeFragment", "SkuYataFragment", "BuyNowFragment", "BuyNowHalfScreenDialogFragment", "LiveAnnieFragment", "MatchPurchaseFragment"});
        this.h = new ECVideoFloatManagerListener() { // from class: X.0CqN
            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onReturnClick() {
                ECVideoFloatManagerListener.DefaultImpls.onReturnClick(this);
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onShow() {
                ECVideoFloatManagerListener.DefaultImpls.onShow(this);
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onClick() {
                this.LIZ.e = true;
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onClose(boolean z) {
                ECVideoFloatManagerListener.DefaultImpls.onClose(this, z);
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onMuteButtonClick(boolean z) {
                ECVideoFloatManagerListener.DefaultImpls.onMuteButtonClick(this, z);
            }
        };
        this.i = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0OUr
            public final List<Integer> a = new ArrayList();

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                IVideoFloatWindowAdapter liveWindowService;
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentViewDestroyed(fm, f);
                if (((ArrayList) this.a).contains(Integer.valueOf(f.hashCode()))) {
                    ((ArrayList) this.a).remove(Integer.valueOf(f.hashCode()));
                }
                if (((ArrayList) this.a).size() == 0) {
                    Context contextLJIIIZ = this.b.LJIIIZ();
                    if ((contextLJIIIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLJIIIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                        supportFragmentManager.unregisterFragmentLifecycleCallbacks(this);
                    }
                    PreviewClickEntryController previewClickEntryController = this.b;
                    if (previewClickEntryController.e) {
                        previewClickEntryController.e = false;
                        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                            liveWindowService.removeVideoFloatManagerListener(this.b.h);
                        }
                        this.b.j.invoke();
                        return;
                    }
                    if (previewClickEntryController.d) {
                        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
                        if (iLiveCommerceService == null) {
                            return;
                        }
                        iLiveCommerceService.showCurrentInteractionUIOrExitRoom(this.b.LJJIIJZLJL());
                        return;
                    }
                    previewClickEntryController.c = true;
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                IAdapterService iAdapterService;
                IVideoFloatWindowAdapter liveWindowService;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentCreated(fm, f, bundle);
                String name = f.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Iterator<T> it = this.b.g.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) it.next(), false, 2, (Object) null)) {
                        ((ArrayList) this.a).add(Integer.valueOf(f.hashCode()));
                        String name2 = f.getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) "AnchorV4Fragment", false, 2, (Object) null) && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                            liveWindowService.addVideoFloatManagerListener(this.b.h);
                            return;
                        }
                        return;
                    }
                }
            }
        };
        this.j = new ALambdaS845S0100000_14(this, 189);
        this.k = new C624540OUv(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJIL(String clickFrom, final View view) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        FragmentActivity fragmentActivity2;
        FragmentManager supportFragmentManager2;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(view, "view");
        LiveRoomProvider liveRoomProvider = LiveRoomProvider.INSTANCE;
        if (Intrinsics.areEqual(liveRoomProvider.getEnterRoomInfo().LIZ, clickFrom)) {
            IPromotionJumpDispatcher iPromotionJumpDispatcherFl1 = null;
            if (Intrinsics.areEqual(clickFrom, "shopping_cart")) {
                C624540OUv c624540OUv = this.k;
                Bundle businessArg = liveRoomProvider.getEnterRoomInfo().LIZIZ;
                c624540OUv.getClass();
                Intrinsics.checkNotNullParameter(businessArg, "businessArg");
                ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
                if (iLiveCommerceService != null) {
                    iLiveCommerceService.showInteractionMask(c624540OUv.LIZ.LJJIIJZLJL());
                }
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(view);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                String str = null;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object[] objArr3 = 0;
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c366460.d75972", pageFinderVia, null);
                Context contextLJIIIZ = c624540OUv.LIZ.LJIIIZ();
                if ((contextLJIIIZ instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) contextLJIIIZ) != null && (supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager()) != null) {
                    supportFragmentManager2.registerFragmentLifecycleCallbacks(c624540OUv.LIZ.i, true);
                }
                c624540OUv.LIZ.LJJIIJ().LJJIJL().LLJLILLLLZIIL(c624540OUv.LIZ.LJIIIZ(), "live_preview_shopping_cart", new C624110OTe("live_preview_shopping_cart", false, false), new C2345541Gkv(str, false, (String) (objArr3 == true ? 1 : 0), strCreateJumpSourceBtmToken, (C622280OMd) (objArr2 == true ? 1 : 0), (JSONObject) (objArr == true ? 1 : 0), 111), true, null, null, new ALambdaS898S0100000_14(c624540OUv.LIZ, 197));
            } else if (Intrinsics.areEqual(clickFrom, "explain_card")) {
                C624540OUv c624540OUv2 = this.k;
                Bundle businessArg2 = liveRoomProvider.getEnterRoomInfo().LIZIZ;
                c624540OUv2.getClass();
                Intrinsics.checkNotNullParameter(businessArg2, "businessArg");
                ILiveCommerceService iLiveCommerceService2 = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
                if (iLiveCommerceService2 != null) {
                    iLiveCommerceService2.showInteractionMask(c624540OUv2.LIZ.LJJIIJZLJL());
                }
                Context contextLJIIIZ2 = c624540OUv2.LIZ.LJIIIZ();
                if ((contextLJIIIZ2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLJIIIZ2) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    supportFragmentManager.registerFragmentLifecycleCallbacks(c624540OUv2.LIZ.i, true);
                }
                String string = businessArg2.getString("bundle_key_click_area");
                final ECUIPromotion eCUIPromotionRemove = C623780ORx.LIZ.remove(Integer.valueOf(businessArg2.getInt("bundle_key_explain_card_preview_ui_promotion")));
                PreviewClickEntryController previewClickEntryController = c624540OUv2.LIZ;
                ExplainCardViewModel explainCardViewModel = previewClickEntryController.f;
                if (eCUIPromotionRemove != null) {
                    if (explainCardViewModel != null) {
                        iPromotionJumpDispatcherFl1 = explainCardViewModel.fl1(previewClickEntryController.LJIIIZ(), null, true);
                    }
                    final PreviewClickEntryController previewClickEntryController2 = c624540OUv2.LIZ;
                    UtilityKotlinExtentionsKt.LJ(explainCardViewModel, iPromotionJumpDispatcherFl1, string, new Function3<ExplainCardViewModel, IPromotionJumpDispatcher, String, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.controller.business.PreviewClickEntryController$previewClickJumpDispatcher$1$clickFromExplainCard$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ExplainCardViewModel explainCardViewModel2, IPromotionJumpDispatcher iPromotionJumpDispatcher, String str2) {
                            ExplainCardViewModel viewModel = explainCardViewModel2;
                            IPromotionJumpDispatcher jumpHelper = iPromotionJumpDispatcher;
                            String clickArea = str2;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            Intrinsics.checkNotNullParameter(jumpHelper, "jumpHelper");
                            Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                            String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(view));
                            jumpHelper.LJII(previewClickEntryController2.LJIIIZ(), clickArea, viewModel.al1(eCUIPromotionRemove), BtmUtilsKt.LIZLLL(PageFinder.via(pageId), "c366460.d75972"), null, null, null);
                            return Unit.INSTANCE;
                        }
                    });
                    C2214481Bf1.LIZ.getClass();
                    C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("explain_card_");
                    sb.append(string);
                    String strRelease = StringBuilderCache.release(sb);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("promotion_id", eCUIPromotionRemove.getPromotionId());
                    c2214471Bf0LIZ.LIZLLL(linkedHashMap, "explain_card", strRelease);
                }
            }
            liveRoomProvider.clearEnterRoomInfo();
        }
    }
}
