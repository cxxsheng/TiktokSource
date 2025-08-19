package com.ss.android.ugc.aweme.poi.detail.bottom;

import X.C16EF;
import X.C20739615yx;
import X.C20741615zH;
import X.C20744015zf;
import X.C2128408Fj;
import X.C21621719cq;
import X.InterfaceC20742615zR;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel;
import com.ss.android.ugc.aweme.poi.model.Address;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiGrouponIndirectPoiInfo;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class NormalPoiDetailFeedPanel implements C16EF {
    public BottomPoiWidget LIZ;
    public PoiStruct LIZIZ;
    public PoiStruct LIZJ;
    public InterfaceC20742615zR LIZLLL;
    public boolean LJ = true;

    @Override // X.C16EF
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C16EF
    public final boolean LJ() {
        return false;
    }

    @Override // X.C16EF
    public final void LJIIIIZZ() {
    }

    @Override // X.C16EF
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // X.C16EF
    public final void LJIIJ() {
    }

    @Override // X.C16EF
    public final void onPageSelected(int i) {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-PoiDetailFeedPanel_onPageSelect_calculate_distance_from_cache", "");
        try {
            LJIIL();
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // X.C16EF
    public final Object LJI() {
        return this.LIZ;
    }

    @Override // X.C16EF
    public final void onDestroyView() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.C16EF
    public final void LIZ() {
        BottomPoiWidget bottomPoiWidget = this.LIZ;
        if (bottomPoiWidget != null) {
            bottomPoiWidget.k = true;
        }
    }

    public final void LJIIL() {
        final Aweme awemeLJIL;
        PoiStruct poiStruct;
        String aid;
        InterfaceC20742615zR interfaceC20742615zR = this.LIZLLL;
        PoiStruct poiStruct2 = null;
        if (interfaceC20742615zR != null) {
            awemeLJIL = interfaceC20742615zR.LJIL();
            if (awemeLJIL != null && C21621719cq.LJIILIIL(awemeLJIL)) {
                BottomPoiWidget bottomPoiWidget = this.LIZ;
                if (bottomPoiWidget != null) {
                    bottomPoiWidget.setVisibility(8);
                    return;
                }
                return;
            }
        } else {
            awemeLJIL = null;
        }
        BottomPoiWidget bottomPoiWidget2 = this.LIZ;
        if (bottomPoiWidget2 != null) {
            bottomPoiWidget2.setVisibility(0);
        }
        BottomPoiWidget bottomPoiWidget3 = this.LIZ;
        if (bottomPoiWidget3 != null) {
            if (awemeLJIL == null || (aid = awemeLJIL.getAid()) == null) {
                aid = "";
            }
            bottomPoiWidget3.setAwemeId(aid);
        }
        BottomPoiWidget bottomPoiWidget4 = this.LIZ;
        if (bottomPoiWidget4 != null) {
            bottomPoiWidget4.setCurAweme(awemeLJIL);
        }
        LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-PoiDetailFeedPanel_onPageSelect_calculate_distance_from_cache"));
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (awemeLJIL != null) {
            poiStruct = awemeLJIL.getPoiStruct();
        } else {
            poiStruct = null;
        }
        PoiGrouponIndirectPoiInfo poiGrouponIndirectPoiInfoLJJJJZI = iPoiServiceLLJJJJLIIL.LJJJJZI(locationFromCache, poiStruct);
        if (poiGrouponIndirectPoiInfoLJJJJZI == null) {
            if (awemeLJIL != null) {
                poiStruct2 = awemeLJIL.getPoiStruct();
            }
        } else {
            poiStruct2 = poiGrouponIndirectPoiInfoLJJJJZI.getPoiStruct();
        }
        this.LIZJ = poiStruct2;
        BottomPoiWidget bottomPoiWidget5 = this.LIZ;
        if (bottomPoiWidget5 != null) {
            TimonTransmit.android_view_View_post(bottomPoiWidget5, new Runnable() { // from class: com.ss.android.ugc.aweme.poi.detail.bottom.NormalPoiDetailFeedPanel.onPageSelected.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NormalPoiDetailFeedPanel normalPoiDetailFeedPanel;
                    BottomPoiWidget bottomPoiWidget6;
                    Aweme aweme = awemeLJIL;
                    if (aweme != null && (bottomPoiWidget6 = (normalPoiDetailFeedPanel = this).LIZ) != null) {
                        bottomPoiWidget6.LJ(normalPoiDetailFeedPanel.LIZJ, aweme.getPoiBizStruct(), new AnonymousClass1(this), true);
                    }
                }

                /* renamed from: com.ss.android.ugc.aweme.poi.detail.bottom.NormalPoiDetailFeedPanel$onPageSelected$3$1, reason: invalid class name */
                public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<PoiStruct, C20739615yx> {
                    public AnonymousClass1(Object obj) {
                        super(1, obj, NormalPoiDetailFeedPanel.class, "buildPoiEnterPageParams", "buildPoiEnterPageParams(Lcom/ss/android/ugc/aweme/poi/model/PoiStruct;)Lcom/ss/android/ugc/aweme/poi/model/feed/PoiEnterServicePageParams;", 0);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final C20739615yx invoke(PoiStruct poiStruct) {
                        return ((NormalPoiDetailFeedPanel) this.receiver).LJIIJJI(poiStruct);
                    }
                }
            });
        }
    }

    @Override // X.C16EF
    public final void LJII() {
        ViewGroup.LayoutParams layoutParams;
        Double doubleOrNull;
        Double doubleOrNull2;
        InterfaceC20742615zR interfaceC20742615zR = this.LIZLLL;
        if (interfaceC20742615zR != null) {
            Fragment fragmentLJ = interfaceC20742615zR.LJ();
            View view = fragmentLJ.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) view;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.txa) == null) {
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                BottomPoiWidget bottomPoiWidget = new BottomPoiWidget(context, interfaceC20742615zR.LJJLJLI());
                bottomPoiWidget.setId(R.id.txa);
                SceneContextHookUtil.setViewInvokePoint(bottomPoiWidget, "com.ss.android.ugc.aweme.poi.detail.bottom.NormalPoiDetailFeedPanel.initViewIfNeed()");
                boolean zIsFromPoiFEFeed = interfaceC20742615zR.LJJLJLI().isFromPoiFEFeed();
                bottomPoiWidget.f = new C20741615zH(fragmentLJ, bottomPoiWidget.a);
                bottomPoiWidget.setCollectViewModel((PoiFeedCollectViewModel) ViewModelProviders.of(fragmentLJ.requireActivity()).get(PoiFeedCollectViewModel.class));
                bottomPoiWidget.A.setFromFE(zIsFromPoiFEFeed);
                FeedParam feedParamLJJLJLI = interfaceC20742615zR.LJJLJLI();
                PoiStruct fallbackPoiStruct = feedParamLJJLJLI.getPoiFeedParam().getFallbackPoiStruct();
                if (fallbackPoiStruct == null) {
                    fallbackPoiStruct = new PoiStruct();
                    fallbackPoiStruct.poiId = feedParamLJJLJLI.getPoiId();
                    fallbackPoiStruct.poiName = feedParamLJJLJLI.getPoiName();
                    fallbackPoiStruct.coverItem = feedParamLJJLJLI.getCover();
                    String curPoiLat = feedParamLJJLJLI.getCurPoiLat();
                    Address address = null;
                    if (curPoiLat != null) {
                        doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(curPoiLat);
                    } else {
                        doubleOrNull = null;
                    }
                    fallbackPoiStruct.poiLatitude = doubleOrNull;
                    String curPoiLng = feedParamLJJLJLI.getCurPoiLng();
                    if (curPoiLng != null) {
                        doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(curPoiLng);
                    } else {
                        doubleOrNull2 = null;
                    }
                    fallbackPoiStruct.poiLongitude = doubleOrNull2;
                    Boolean boolIsCity = feedParamLJJLJLI.isCity();
                    Intrinsics.checkNotNullExpressionValue(boolIsCity, "isCity(...)");
                    fallbackPoiStruct.isAdminArea = boolIsCity.booleanValue();
                    fallbackPoiStruct.collectCount = feedParamLJJLJLI.getCollectCount();
                    fallbackPoiStruct.viewCount = feedParamLJJLJLI.getViewCount();
                    fallbackPoiStruct.setCollectStatus(feedParamLJJLJLI.isCollected().booleanValue() ? 1 : 0);
                    fallbackPoiStruct.setBackendType(new PoiBackendType(feedParamLJJLJLI.getBackendType(), ""));
                    PoiAddress address2 = feedParamLJJLJLI.getAddress();
                    if (address2 != null) {
                        address = address2.toAddress();
                    }
                    fallbackPoiStruct.address = address;
                }
                this.LIZIZ = fallbackPoiStruct;
                Aweme awemeLJIL = interfaceC20742615zR.LJIL();
                PoiStruct poiStruct = this.LIZIZ;
                bottomPoiWidget.c = poiStruct;
                bottomPoiWidget.i = awemeLJIL;
                bottomPoiWidget.d = poiStruct;
                bottomPoiWidget.setVisibility(8);
                this.LIZ = bottomPoiWidget;
                interfaceC20742615zR.LJLL();
                if (viewGroup instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(UIUtils.getScreenWidth(viewGroup.getContext()), -2);
                    layoutParams2.addRule(12);
                    layoutParams = layoutParams2;
                } else if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(UIUtils.getScreenWidth(viewGroup.getContext()), -2);
                    layoutParams3.gravity = 80;
                    layoutParams = layoutParams3;
                } else {
                    layoutParams = new ViewGroup.LayoutParams(UIUtils.getScreenWidth(viewGroup.getContext()), -2);
                }
                viewGroup.addView(bottomPoiWidget, layoutParams);
            }
        }
    }

    @Override // X.C16EF
    public final void LIZJ(PoiStruct poiStruct) {
        BottomPoiWidget bottomPoiWidget = this.LIZ;
        if (bottomPoiWidget != null) {
            bottomPoiWidget.setBackupPoiStruct(poiStruct);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.poi.detail.bottom.NormalPoiDetailFeedPanel$onCollectEvent$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<PoiStruct, C20739615yx> {
        public AnonymousClass1(Object obj) {
            super(1, obj, NormalPoiDetailFeedPanel.class, "buildPoiEnterPageParams", "buildPoiEnterPageParams(Lcom/ss/android/ugc/aweme/poi/model/PoiStruct;)Lcom/ss/android/ugc/aweme/poi/model/feed/PoiEnterServicePageParams;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final C20739615yx invoke(PoiStruct poiStruct) {
            return ((NormalPoiDetailFeedPanel) this.receiver).LJIIJJI(poiStruct);
        }
    }

    @Override // X.C16EF
    public final void LJFF(InterfaceC20742615zR panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZLLL = panel;
        EventBusWrapper.register(this);
    }

    @Override // X.C16EF
    public final void onViewCreated(View view) {
        FragmentActivity activity;
        Fragment fragmentLJ;
        CleanModeExecutor cleanModeExecutor = CleanModeExecutor.INSTANCE;
        InterfaceC20742615zR interfaceC20742615zR = this.LIZLLL;
        if (interfaceC20742615zR != null && (fragmentLJ = interfaceC20742615zR.LJ()) != null) {
            activity = fragmentLJ.getActivity();
        } else {
            activity = null;
        }
        cleanModeExecutor.observeNonHolderClean(activity, new AObjectS166S0100000_29(this, 195));
    }

    @Override // X.C16EF
    public final void LIZLLL(boolean z) {
        BottomPoiWidget bottomPoiWidget = this.LIZ;
        if (bottomPoiWidget != null) {
            InterfaceC20742615zR interfaceC20742615zR = this.LIZLLL;
            if (interfaceC20742615zR != null && interfaceC20742615zR.LJLJI() == 7 && z) {
                C2128408Fj.LIZ(bottomPoiWidget.getAlpha(), 0.0f, bottomPoiWidget);
            }
            InterfaceC20742615zR interfaceC20742615zR2 = this.LIZLLL;
            if (interfaceC20742615zR2 != null && interfaceC20742615zR2.LJLJI() == -1) {
                C2128408Fj.LIZ(bottomPoiWidget.getAlpha(), 1.0f, bottomPoiWidget);
            }
        }
    }

    @Subscribe
    public final void onCollectEvent(C20744015zf event) {
        String str;
        String str2;
        boolean z;
        String str3;
        BottomPoiWidget bottomPoiWidget;
        Aweme awemeLJIL;
        Intrinsics.checkNotNullParameter(event, "event");
        PoiStruct poiStruct = event.LIZIZ;
        if (poiStruct != null && (str = poiStruct.poiId) != null && str.length() != 0) {
            String str4 = poiStruct.poiId;
            PoiStruct poiStruct2 = this.LIZIZ;
            PoiBizStruct poiBizStruct = null;
            if (poiStruct2 != null) {
                str2 = poiStruct2.poiId;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str4, str2)) {
                PoiStruct poiStruct3 = this.LIZIZ;
                if (poiStruct3 != null) {
                    poiStruct3.setCollectStatus(event.LIZ);
                }
                z = true;
            } else {
                z = false;
            }
            PoiStruct poiStruct4 = this.LIZJ;
            if (poiStruct4 != null) {
                str3 = poiStruct4.poiId;
            } else {
                str3 = null;
            }
            if (Intrinsics.areEqual(str4, str3)) {
                PoiStruct poiStruct5 = this.LIZJ;
                if (poiStruct5 != null) {
                    poiStruct5.setCollectStatus(event.LIZ);
                }
                z = true;
            }
            InterfaceC20742615zR interfaceC20742615zR = this.LIZLLL;
            if (interfaceC20742615zR != null && interfaceC20742615zR.LJLJLJ() && event.LIZJ != 1 && z && (bottomPoiWidget = this.LIZ) != null) {
                PoiStruct poiStruct6 = this.LIZJ;
                InterfaceC20742615zR interfaceC20742615zR2 = this.LIZLLL;
                if (interfaceC20742615zR2 != null && (awemeLJIL = interfaceC20742615zR2.LJIL()) != null) {
                    poiBizStruct = awemeLJIL.getPoiBizStruct();
                }
                bottomPoiWidget.LJ(poiStruct6, poiBizStruct, new AnonymousClass1(this), false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20739615yx LJIIJJI(com.ss.android.ugc.aweme.poi.model.PoiStruct r14) {
        /*
            r13 = this;
            X.15zR r0 = r13.LIZLLL
            r11 = 0
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIL()
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.poi.model.PoiBizStruct r0 = r0.getPoiBizStruct()
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.feed.model.PoiServiceButtonStruct r3 = r0.getPoiServiceButtonStruct()
        L15:
            X.15zR r0 = r13.LIZLLL
            if (r0 == 0) goto Lc5
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.LJIL()
        L1d:
            com.ss.android.ugc.aweme.poi.model.PoiSpu r5 = new com.ss.android.ugc.aweme.poi.model.PoiSpu
            if (r3 == 0) goto Lc1
            java.lang.Integer r1 = r3.getSchemaType()
            java.lang.String r0 = r3.getUrl()
        L29:
            r8 = 0
            r9 = r11
            r5.<init>(r1, r0, r11)
            if (r3 == 0) goto Lbe
            java.lang.String r6 = r3.getProductId()
            java.lang.Integer r8 = r3.getProductType()
            int r0 = r3.getPlatformSource()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        L40:
            X.167a r2 = new X.167a
            r2.<init>()
            if (r14 == 0) goto Lbc
            java.lang.String r0 = r14.poiId
        L49:
            r2.LJII = r0
            X.15zR r0 = r13.LIZLLL
            if (r0 == 0) goto Lba
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIL()
            if (r0 == 0) goto Lba
            java.lang.String r0 = r0.getAid()
        L59:
            r2.LJJIFFI = r0
            if (r14 == 0) goto Lb8
            java.lang.String r0 = r14.getBackendTypeCode()
        L61:
            r2.LJJJLIIL = r0
            if (r14 == 0) goto Lb6
            java.lang.String r0 = r14.getCityCode()
        L69:
            r2.LJJJLL = r0
            java.lang.String r0 = "poi_page"
            r2.LJIILIIL = r0
            X.15zR r0 = r13.LIZLLL
            if (r0 == 0) goto Lb4
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJLJLI()
            if (r0 == 0) goto Lb4
            com.ss.android.ugc.aweme.feed.param.PoiFeedParam r0 = r0.getPoiFeedParam()
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r0.getSessionId()
        L83:
            r2.LLJIJIL = r0
            if (r14 == 0) goto Lb2
            com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct r0 = r14.poiJsonStruct
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct r0 = r0.getPoiItemExtStruct()
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo r0 = r0.getPoiItemAnchorInfo()
            if (r0 == 0) goto Lb2
            boolean r1 = r0.getHasMpSpu()
            r0 = 1
            if (r1 != r0) goto Lb2
        L9e:
            r2.LJLJLLL = r0
            com.ss.android.ugc.aweme.poi.model.PoiBundle r10 = r2.LJI()
            if (r3 == 0) goto Laa
            java.lang.String r11 = r3.getUrl()
        Laa:
            X.15yx r3 = new X.15yx
            r12 = 128(0x80, float:1.794E-43)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r3
        Lb2:
            r0 = 0
            goto L9e
        Lb4:
            r0 = r11
            goto L83
        Lb6:
            r0 = r11
            goto L69
        Lb8:
            r0 = r11
            goto L61
        Lba:
            r0 = r11
            goto L59
        Lbc:
            r0 = r11
            goto L49
        Lbe:
            r6 = r11
            r7 = r11
            goto L40
        Lc1:
            r1 = r11
            r0 = r11
            goto L29
        Lc5:
            r4 = r11
            goto L1d
        Lc8:
            r3 = r11
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.detail.bottom.NormalPoiDetailFeedPanel.LJIIJJI(com.ss.android.ugc.aweme.poi.model.PoiStruct):X.15yx");
    }

    @Override // X.C16EF
    public final void onPageScrolled(int i, float f, int i2) {
        if (this.LJ && f == 0.0f && i2 == 0) {
            onPageSelected(i);
            this.LJ = false;
        }
    }
}
