package com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo;

import X.C01IR;
import X.C1025120cfr;
import X.C1080210e6i;
import X.C1697090u9g;
import X.C1699130uCy;
import X.C2379609Dz;
import X.C2386609Gr;
import X.InterfaceC1659530tB6;
import Y.AConsumerS111S0100000_24;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionHelper;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaRelativeVideoHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.RelatedVideoStruct;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS307S0300000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedBottomLongRelatedBarProvider implements IBottomBarProvider {
    public static volatile FeedBottomLongRelatedBarProvider e;
    public Disposable a;
    public String b;
    public String c;
    public String d;

    public static FeedBottomLongRelatedBarProvider LJIIIZ() {
        if (e == null) {
            synchronized (FeedBottomLongRelatedBarProvider.class) {
                if (e == null) {
                    e = new FeedBottomLongRelatedBarProvider();
                }
            }
        }
        return e;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final List<String> LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        return "related_aweme_long";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        return C1080210e6i.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Map<String, Object> mapLIZIZ;
        RelatedVideoStruct relatedVideoStruct;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        String aid = null;
        if (aweme != null && (relatedVideoStruct = aweme.relatedVideo) != null) {
            mapLIZIZ = C2379609Dz.LIZIZ(relatedVideoStruct);
        } else {
            mapLIZIZ = null;
        }
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("bar_name", "related_video");
        if (aid == null) {
            aid = "";
        }
        map.put("group_id", aid);
        if (mapLIZIZ != null) {
            Map<String, String> mapLIZ = C01IR.LIZ(mapLIZIZ);
            if (mapLIZ == null) {
                mapLIZ = MapsKt__MapsKt.emptyMap();
            }
            map.putAll(mapLIZ);
        }
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 != null && aweme3.relatedVideo != null) {
            map.put("bar_type", "douyin");
        }
        Map<String, String> mapLJII = C1697090u9g.LJII(videoItemParams.getEventType(), "bar_stay_time", MapsKt__MapsKt.emptyMap(), videoItemParams.getAweme(), null, Boolean.FALSE);
        if (mapLJII != null) {
            map.putAll(mapLJII);
        }
        return map;
    }

    public final HashMap<String, String> LJ(VideoItemParams videoItemParams) {
        RelatedVideoStruct relatedVideoStruct;
        FeedItemFragmentVM feedItemFragmentVM;
        boolean z;
        String str;
        QLiveData<Float> qLiveData;
        Float value;
        String string;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        String str2 = null;
        if (aweme != null) {
            relatedVideoStruct = aweme.relatedVideo;
        } else {
            relatedVideoStruct = null;
        }
        HashMap<String, String> map = new HashMap<>();
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
        } else {
            feedItemFragmentVM = null;
        }
        map.put("bar_name", "related_video");
        if (relatedVideoStruct != null) {
            str2 = relatedVideoStruct.barName;
        }
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        map.put("related_video_title", str2);
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.u2) != null && (value = qLiveData.getValue()) != null && (string = Float.valueOf(value.floatValue() / 100.0f).toString()) != null) {
            str3 = string;
        }
        map.put("play_percent", str3);
        if (relatedVideoStruct != null && relatedVideoStruct.jumpStyle == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_direct_bar", str);
        if (XiGuaDiversionHelper.LIZ(relatedVideoStruct)) {
            map.put("if_kuaduan", ProfileManager.VERSION);
        }
        if (relatedVideoStruct != null) {
            for (Map.Entry<String, Object> entry : C2379609Dz.LIZIZ(relatedVideoStruct).entrySet()) {
                if (entry.getValue() != null) {
                    map.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
        Map<String, String> mapLJII = C1697090u9g.LJII(videoItemParams.getEventType(), "bottom_bar_click", MapsKt__MapsKt.emptyMap(), videoItemParams.getAweme(), null, Boolean.FALSE);
        if (mapLJII != null) {
            map.putAll(mapLJII);
        }
        return map;
    }

    public final HashMap<String, String> LJIJJ(VideoItemParams videoItemParams) {
        RelatedVideoStruct relatedVideoStruct;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        String str2 = null;
        if (aweme != null) {
            relatedVideoStruct = aweme.relatedVideo;
        } else {
            relatedVideoStruct = null;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("bar_name", "related_video");
        if (relatedVideoStruct != null) {
            str2 = relatedVideoStruct.barName;
        }
        if (str2 == null) {
            str2 = "";
        }
        map.put("related_video_title", str2);
        if (relatedVideoStruct != null && relatedVideoStruct.jumpStyle == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_direct_bar", str);
        map.put("all_title_show", "2");
        map.put("impr_id", "");
        if (XiGuaDiversionHelper.LIZ(relatedVideoStruct)) {
            map.put("if_kuaduan", ProfileManager.VERSION);
        }
        if (relatedVideoStruct != null) {
            for (Map.Entry<String, Object> entry : C2379609Dz.LIZIZ(relatedVideoStruct).entrySet()) {
                if (entry.getValue() != null) {
                    map.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
        Map<String, String> mapLJII = C1697090u9g.LJII(videoItemParams.getEventType(), "bottom_bar_show", MapsKt__MapsKt.emptyMap(), videoItemParams.getAweme(), null, Boolean.FALSE);
        if (mapLJII != null) {
            map.putAll(mapLJII);
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIILL(VideoItemParams videoItemParams, String str) {
        C1080210e6i.LJI(str, videoItemParams);
        return str;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJIIL(View view, BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LIZLLL(view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIJ(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final int LJIL(int i, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJIFFI(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJIJJ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo barInfo, VideoItemParams videoItemParams) {
        RelatedVideoStruct relatedVideoStruct;
        RelatedVideoStruct relatedVideoStruct2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        Aweme aweme = videoItemParams.getAweme();
        if (!((Boolean) RelatedLBottomBar2CommonExperiment.LIZ.getValue()).booleanValue() || ((Boolean) ClickDescLayerMaskRelatedCommendExp.LIZJ.getValue()).booleanValue()) {
            return false;
        }
        if (aweme != null && ((((relatedVideoStruct = aweme.relatedVideo) != null && relatedVideoStruct.type == 1) || ((relatedVideoStruct2 = aweme.relatedVideo) != null && relatedVideoStruct2.type == 0)) && !C1699130uCy.LJIILIIL(aweme) && !C1699130uCy.LJI(aweme))) {
            return true;
        }
        C1080210e6i.LIZ(videoItemParams, barInfo);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0083 A[PHI: r17
      0x0083: PHI (r17v4 java.lang.String) = (r17v0 java.lang.String), (r17v5 java.lang.String) binds: [B:37:0x0081, B:35:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089 A[PHI: r17
      0x0089: PHI (r17v3 java.lang.String) = (r17v0 java.lang.String), (r17v4 java.lang.String) binds: [B:37:0x0081, B:39:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r34, com.ss.ugc.aweme.RelatedVideoStruct r35) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo.FeedBottomLongRelatedBarProvider.LJIIZILJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.ugc.aweme.RelatedVideoStruct):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJ(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIL(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJI(ArrayList<QUIModule> arrayList, QModel qModel, QUIAction qUIAction) {
        C1080210e6i.LJFF(arrayList, qUIAction);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        C1080210e6i.LIZIZ(videoItemParams, aweme);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View bar, BottomBarInfo bottomBarInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        C1080210e6i.LJIIJJI(videoItemParams, bar);
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIJ(videoItemParams, bar, barInfo);
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.ss.android.ugc.aweme.feed.model.VideoItemParams r5, android.view.View r6, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r7) {
        /*
            r4 = this;
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "bar"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "barInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 2131380142(0x7f0a47ae, float:1.8380565E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            com.facebook.drawee.view.SimpleDraweeView r1 = (com.facebook.drawee.view.SimpleDraweeView) r1
            com.ss.android.ugc.aweme.feed.model.BottomBarIcon r0 = r7.headIcon
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.iconUrl
            if (r0 == 0) goto L26
            java.lang.String r0 = r0.getUri()
            if (r0 != 0) goto L28
        L26:
            java.lang.String r0 = ""
        L28:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L34
            r0 = 2131236225(0x7f081581, float:1.8088666E38)
            com.ss.android.ugc.aweme.base.FrescoHelper.bindDrawableResource(r1, r0)
        L34:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            r3 = 0
            if (r0 == 0) goto L78
            com.ss.ugc.aweme.RelatedVideoStruct r0 = r0.relatedVideo
            if (r0 == 0) goto L78
            java.util.Map r2 = X.C2379609Dz.LIZIZ(r0)
            if (r2 == 0) goto L79
            java.lang.String r0 = "album_id"
            java.lang.Object r1 = r2.get(r0)
        L4b:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L76
            java.lang.String r1 = (java.lang.String) r1
        L51:
            r4.b = r1
            if (r2 == 0) goto L74
            java.lang.String r0 = "episode_id"
            java.lang.Object r1 = r2.get(r0)
        L5b:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L72
            java.lang.String r1 = (java.lang.String) r1
        L61:
            r4.c = r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L6f
            com.ss.ugc.aweme.RelatedVideoStruct r0 = r0.relatedVideo
            if (r0 == 0) goto L6f
            java.lang.String r3 = r0.awemeId
        L6f:
            r4.d = r3
            return
        L72:
            r1 = r3
            goto L61
        L74:
            r1 = r3
            goto L5b
        L76:
            r1 = r3
            goto L51
        L78:
            r2 = r3
        L79:
            r1 = r3
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo.FeedBottomLongRelatedBarProvider.LJIIJJI(com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View, com.ss.android.ugc.aweme.feed.model.BottomBarInfo):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        videoItemParams.getClass();
        String str3 = this.b;
        if (str3 != null && str3.length() > 0 && (str = this.c) != null && str.length() > 0 && (str2 = this.d) != null && str2.length() > 0) {
            IRelatedVideoService iRelatedVideoServiceLIZ = RelatedVideoServiceImpl.LIZ();
            Disposable disposable = this.a;
            if (disposable != null) {
                disposable.dispose();
            }
            String str4 = this.d;
            Intrinsics.checkNotNull(str4);
            String str5 = this.b;
            Intrinsics.checkNotNull(str5);
            String str6 = this.c;
            Intrinsics.checkNotNull(str6);
            this.a = iRelatedVideoServiceLIZ.LJJIJL(str4, str5, str6, videoItemParams.getEventType()).subscribe(new AConsumerS111S0100000_24(AFLambdaS391S0000000_33.get$arr$(123), 37), new AConsumerS111S0100000_24(AFLambdaS383S0000000_25.get$arr$(325), 37));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        RelatedVideoStruct relatedVideoStruct;
        String str;
        Aweme awemeById;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        final Aweme aweme = videoItemParams.getAweme();
        final FeedItemFragmentVM feedItemFragmentVM = null;
        if (aweme != null) {
            relatedVideoStruct = aweme.relatedVideo;
        } else {
            relatedVideoStruct = null;
        }
        if (relatedVideoStruct != null && relatedVideoStruct.jumpStyle == 2) {
            Context contextLIZIZ = AhaUtil.Companion.activity().LIZIZ();
            if (contextLIZIZ != null || ((interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (contextLIZIZ = interfaceC1659530tB6.getContextP()) != null)) {
                new XiGuaRelativeVideoHelper(videoItemParams.getEventType(), contextLIZIZ).LIZIZ(contextLIZIZ, aweme, new ALambdaS307S0300000_33(this, videoItemParams, relatedVideoStruct, 3));
            }
        } else {
            LJIIZILJ(videoItemParams, relatedVideoStruct);
        }
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
        }
        TimonTransmit.android_view_View_postDelayed(bar, new Runnable() { // from class: X.07m1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                QLiveData<Pair<String, String>> qLiveData;
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                Pair<String, String> pair = new Pair<>(aid, "");
                FeedItemFragmentVM feedItemFragmentVM2 = feedItemFragmentVM;
                if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b5) != null) {
                    qLiveData.postValue(pair);
                }
            }
        }, 1000L);
        if (relatedVideoStruct == null || (str = relatedVideoStruct.awemeId) == null) {
            str = "";
        }
        IRelatedVideoService iRelatedVideoServiceLIZ = RelatedVideoServiceImpl.LIZ();
        C2386609Gr c2386609GrLJI = iRelatedVideoServiceLIZ.LJI(this.b, this.c);
        if (c2386609GrLJI != null && c2386609GrLJI.LIZ != null) {
            C2386609Gr c2386609GrLJI2 = iRelatedVideoServiceLIZ.LJI(this.b, this.c);
            if (c2386609GrLJI2 != null) {
                awemeById = c2386609GrLJI2.LIZ;
            }
            return true;
        }
        awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById != null) {
            IRelatedVideoService.Companion.get().LJIIIZ(awemeById);
        }
        return true;
    }
}
