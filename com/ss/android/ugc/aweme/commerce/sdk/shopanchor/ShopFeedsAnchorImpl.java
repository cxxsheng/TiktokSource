package com.ss.android.ugc.aweme.commerce.sdk.shopanchor;

import X.C1029730cnI;
import X.C946520ad5;
import X.InterfaceC1013660cNN;
import X.InterfaceC21639419fh;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IListenerHandle;
import com.bytedance.android.ec.common.api.IPageStateListener;
import com.bytedance.android.ec.common.api.IPageStateService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.ECAnchorComponent;
import com.ss.android.ugc.aweme.commerce.sdk.shopanchor.ShopFeedsAnchorImpl;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.service.AdFeedAnchorEventServiceImpl;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.core.event.DetailPageState;
import com.ss.android.ugc.aweme.feed.core.event.EntryName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ShopFeedsAnchorImpl implements IFeedAnchorFrameworkService, InterfaceC1013660cNN {
    public static volatile ShopFeedsAnchorImpl j;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(275));
    public VideoItemParams b;
    public CommonAnchorBasicInfoStruct c;
    public View d;
    public QUIModuleBusinessScene e;
    public long f;
    public IListenerHandle g;
    public String h;
    public String i;

    public static ShopFeedsAnchorImpl LIZLLL() {
        if (j == null) {
            synchronized (ShopFeedsAnchorImpl.class) {
                if (j == null) {
                    j = new ShopFeedsAnchorImpl();
                }
            }
        }
        return j;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return AnchorBusinessType.SHOP.getTYPE();
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return new InterfaceC21639419fh() { // from class: X.0cnK
            @Override // X.InterfaceC21639419fh
            public final void LIZLLL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
                Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
            }

            @Override // X.InterfaceC21639419fh
            public final void LIZJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
                Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
                C1029730cnI.LIZIZ.LIZJ(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo);
                if (videoItemParams.getAweme().isAd()) {
                    AdFeedAnchorEventServiceImpl.LJFF().LIZIZ(this.a.LIZ(), System.currentTimeMillis() - this.a.f, videoItemParams, commonAnchorInfo);
                }
            }
        };
    }

    @Override // X.InterfaceC1013660cNN
    public final void LIZJ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShopFeedsAnchorImpl_openAnchorPage");
        transmitHandler.post(new Runnable() { // from class: X.0cnJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObjectLJJIJIIJIL;
                Aweme aweme;
                C1029730cnI c1029730cnI = C1029730cnI.LIZIZ;
                ShopFeedsAnchorImpl shopFeedsAnchorImpl = this.a;
                c1029730cnI.LIZLLL(shopFeedsAnchorImpl.d, shopFeedsAnchorImpl.b, shopFeedsAnchorImpl.e, shopFeedsAnchorImpl.c, null);
                C1027220cjF.LIZIZ().verifyABtestAnchor();
                VideoItemParams videoItemParams = this.a.b;
                if (videoItemParams != null) {
                    jSONObjectLJJIJIIJIL = videoItemParams.LJJIJIIJIL();
                } else {
                    jSONObjectLJJIJIIJIL = null;
                }
                if (C1028830clq.LJ(jSONObjectLJJIJIIJIL)) {
                    VideoItemParams videoItemParams2 = this.a.b;
                    if (videoItemParams2 != null) {
                        aweme = videoItemParams2.getAweme();
                    } else {
                        aweme = null;
                    }
                    ShopFeedsAnchorImpl shopFeedsAnchorImpl2 = this.a;
                    c1029730cnI.LJ(null, null, false, aweme, shopFeedsAnchorImpl2.b, shopFeedsAnchorImpl2.d, shopFeedsAnchorImpl2.c, shopFeedsAnchorImpl2.e, null);
                }
            }
        });
    }

    @Override // X.InterfaceC1013660cNN
    public final String getAwemeId() {
        Aweme aweme;
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            return aweme.getAid();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZJ(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return !C1029730cnI.LIZIZ.LJI(videoItemParams.getAweme(), videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJFF(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIIZZ(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJ(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo);
        this.b = videoItemParams;
        this.c = commonAnchorInfo;
        this.e = mUiModuleBusinessScene;
        this.d = anchorView;
        C1029730cnI.LIZIZ.LJFF(anchorView, videoItemParams, commonAnchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIJJI(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo);
        if (Intrinsics.areEqual(videoItemParams.getEventType(), "homepage_hot")) {
            ECAnchorComponent.j = null;
        }
        IAnchorsService iAnchorsService = (IAnchorsService) this.a.getValue();
        if (iAnchorsService != null) {
            iAnchorsService.resetVideoPlayTaskManager();
        }
        if (videoItemParams.getAweme().isAd()) {
            AdFeedAnchorEventServiceImpl.LJFF().LIZLLL(LIZ(), this.f, videoItemParams, commonAnchorInfo);
        }
        IListenerHandle iListenerHandle = this.g;
        if (iListenerHandle != null) {
            iListenerHandle.remove();
        }
        this.g = null;
        this.h = null;
        this.i = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
        IListenerHandle pageStateListener;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIZ(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo);
        C1029730cnI.LIZIZ.LIZIZ((IAnchorsService) this.a.getValue(), videoItemParams, anchorView, commonAnchorInfo, mUiModuleBusinessScene);
        if (Intrinsics.areEqual(videoItemParams.getEventType(), "homepage_hot")) {
            ECAnchorComponent.j = new WeakReference<>(this);
        }
        this.f = System.currentTimeMillis();
        final String aid = videoItemParams.getAweme().getAid();
        if (aid == null) {
            aid = "";
        }
        IListenerHandle iListenerHandle = this.g;
        if (iListenerHandle != null) {
            iListenerHandle.remove();
        }
        String id = null;
        this.g = null;
        this.h = null;
        this.i = null;
        IPageStateListener iPageStateListener = new IPageStateListener() { // from class: X.0cse
            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onCreate(Map<String, ? extends Object> map) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onPageDidClose(Map<String, ? extends Object> map) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onPageDidOpen(Map<String, ? extends Object> map) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onPageExpandedStateChange(Map<String, ? extends Object> map, boolean z) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onPageHeightChange(Map<String, ? extends Object> map, int i, int i2, float f) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onPageScroll(Map<String, ? extends Object> map, int i) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onPageWillClose(Map<String, ? extends Object> map) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onPageWillOpen(Map<String, ? extends Object> map) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onPause(Map<String, ? extends Object> map) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onResume(Map<String, ? extends Object> map) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onStart(Map<String, ? extends Object> map) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onStop(Map<String, ? extends Object> map) {
            }

            @Override // com.bytedance.android.ec.common.api.IPageStateListener
            public final void onDestroy(Map<String, ? extends Object> map) {
                EntryName entryName = EntryName.Anchor;
                ShopFeedsAnchorImpl shopFeedsAnchorImpl = this.LIZ;
                String str = shopFeedsAnchorImpl.i;
                String strValueOf = String.valueOf(shopFeedsAnchorImpl.LIZ());
                DetailPageState detailPageState = DetailPageState.CLOSE_EVENT;
                String str2 = aid;
                if (str2 == null) {
                    str2 = "";
                }
                C21642219g9.LIZIZ.LIZ(new C21642419gB(entryName, str, strValueOf, detailPageState, str2));
            }
        };
        IPageStateService iPageStateService = (IPageStateService) ECSdk.INSTANCE.getService(IPageStateService.class);
        if (iPageStateService != null) {
            pageStateListener = iPageStateService.setPageStateListener(iPageStateListener);
        } else {
            pageStateListener = null;
        }
        this.g = pageStateListener;
        if (pageStateListener != null) {
            id = pageStateListener.getId();
        }
        this.h = id;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo, String str) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.i = str;
        C1029730cnI.LIZIZ.LIZ(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo, this.h);
        return true;
    }
}
