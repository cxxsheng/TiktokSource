package com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo;

import X.C1025120cfr;
import X.C1080210e6i;
import X.C1699130uCy;
import X.C1701790uHG;
import X.C1975307hk;
import X.C2379609Dz;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarIcon;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedBottomMRelatedVideoBarProvider implements IBottomBarProvider {
    public static volatile FeedBottomMRelatedVideoBarProvider b;
    public RelatedVideoStruct a;

    public static FeedBottomMRelatedVideoBarProvider LJIIIZ() {
        if (b == null) {
            synchronized (FeedBottomMRelatedVideoBarProvider.class) {
                if (b == null) {
                    b = new FeedBottomMRelatedVideoBarProvider();
                }
            }
        }
        return b;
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
        return "related_video";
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
        String aid;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        HashMap<String, String> map = new HashMap<>();
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        map.put("group_id", aid);
        if (aweme != null) {
            if (aweme.relatedVideo != null) {
                map.put("bar_type", "douyin");
            }
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo != null && C1699130uCy.LJIIL(mixInfo)) {
                String str2 = mixInfo.mixId;
                if (str2 != null) {
                    str = str2;
                }
                map.put("playlist_id", str);
                map.put("game_content_collection_id", mixInfo.getGameContentCollectionId());
            }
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
            for (Map.Entry<String, String> entry : C2379609Dz.LIZ(relatedVideoStruct).entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0031 A[PHI: r10
      0x0031: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:20:0x002f, B:18:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037 A[PHI: r10
      0x0037: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:20:0x002f, B:22:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIZILJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r33) {
        /*
            r3 = r33
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r3.getAweme()
            r7 = 0
            if (r4 == 0) goto Lb7
            com.ss.ugc.aweme.RelatedVideoStruct r5 = r4.relatedVideo
            if (r5 == 0) goto Lb7
            java.lang.String r6 = r5.awemeId
            if (r6 == 0) goto Lb7
            java.lang.String r15 = r5.source
            if (r15 != 0) goto L17
            java.lang.String r15 = "0"
        L17:
            java.lang.String r9 = r3.getEventType()
            java.lang.String r8 = ""
            if (r9 != 0) goto L20
            r9 = r8
        L20:
            if (r4 == 0) goto L2e
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            if (r0 == 0) goto L2e
            java.lang.String r10 = r0.getSecUid()
            if (r10 != 0) goto L31
        L2e:
            r10 = r8
            if (r4 == 0) goto L37
        L31:
            java.lang.String r12 = r4.getAid()
            if (r12 != 0) goto L38
        L37:
            r12 = r8
        L38:
            int r0 = r5.type
            r2 = 1
            if (r0 == 0) goto Lba
            if (r0 != r2) goto L41
            java.lang.String r8 = "long_video"
        L41:
            com.ss.android.ugc.aweme.model.router.MediumVideoRelatedParams r21 = new com.ss.android.ugc.aweme.model.router.MediumVideoRelatedParams
            java.lang.String r22 = "bottom_bar"
            r1 = 0
            int r0 = r5.type
            if (r0 == 0) goto L4b
            r2 = 0
        L4b:
            if (r4 == 0) goto Lb8
            com.ss.ugc.aweme.RelatedVideoExtraStruct r0 = r4.relatedVideoExtra
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.tags
        L53:
            java.lang.String r27 = "aweme_bottom_bar"
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r4 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion
            com.ss.android.ugc.aweme.IRelatedVideoService r4 = r4.get()
            r4.LJJIJIL()
            X.19Np r4 = X.C21571819Np.LIZ
            boolean r32 = r4.LIZ()
            r24 = 1
            r23 = 0
            r25 = r2
            r26 = r0
            r28 = r1
            r29 = r1
            r30 = r1
            r31 = r1
            r33 = r1
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams r0 = new com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams
            com.ss.android.ugc.aweme.model.router.RelatedAnimationType r4 = com.ss.android.ugc.aweme.model.router.RelatedAnimationType.SLIDE_RIGHT_LEFT
            java.lang.String r2 = ""
            r0.<init>(r4, r1, r7, r2)
            com.ss.android.ugc.aweme.RelatedVideoEnterParams r5 = new com.ss.android.ugc.aweme.RelatedVideoEnterParams
            java.lang.String r16 = "bottom_bar"
            java.lang.String r11 = ""
            java.lang.String r13 = "related"
            r17 = 65
            r19 = -1
            r14 = r7
            r18 = r7
            r20 = r7
            r22 = r7
            r23 = r0
            r24 = r7
            r25 = r7
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            com.bytedance.ies.ugc.aha.util.component.ActivityUtil r0 = r0.activity()
            android.app.Activity r0 = r0.LIZIZ()
            if (r0 != 0) goto Lb4
            X.0tB6 r0 = r3.mFeedContext
            if (r0 == 0) goto Lb7
            android.content.Context r0 = r0.getContextP()
            if (r0 == 0) goto Lb7
        Lb4:
            X.C1700180uEf.LIZ(r0, r5)
        Lb7:
            return
        Lb8:
            r0 = r7
            goto L53
        Lba:
            java.lang.String r8 = "medium_video"
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo.FeedBottomMRelatedVideoBarProvider.LJIIZILJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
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
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
        } else {
            feedItemFragmentVM = null;
        }
        HashMap<String, String> map = new HashMap<>();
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
            for (Map.Entry<String, String> entry : C2379609Dz.LIZ(relatedVideoStruct).entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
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
        String authorUid;
        String str;
        RelatedVideoStruct relatedVideoStruct;
        RelatedVideoStruct relatedVideoStruct2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        Aweme aweme = videoItemParams.getAweme();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", authorUid);
        if (aweme != null && aweme.relatedVideo != null) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("have_related_video", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("related_video_bar_null", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo.FeedBottomMRelatedVideoBarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo.FeedBottomMRelatedVideoBarProvider", "tryMobRelatedVideoNull", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        if (!((Boolean) RelatedMBottomBar2CommonExperiment.LIZ.getValue()).booleanValue() || ((Boolean) ClickDescLayerMaskRelatedCommendExp.LIZJ.getValue()).booleanValue() || aweme == null || aweme.relatedVideo == null) {
            return false;
        }
        if (aweme != null && ((((relatedVideoStruct = aweme.relatedVideo) != null && relatedVideoStruct.type == 1) || ((relatedVideoStruct2 = aweme.relatedVideo) != null && relatedVideoStruct2.type == 0)) && !C1699130uCy.LJIILIIL(aweme) && !C1699130uCy.LJI(aweme))) {
            return true;
        }
        C1080210e6i.LIZ(videoItemParams, barInfo);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJJI(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJ(videoItemParams, view, bottomBarInfo);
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
    public final void LJIIJJI(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String uri;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.kj8);
        BottomBarIcon bottomBarIcon = barInfo.headIcon;
        if (bottomBarIcon == null || (urlModel = bottomBarIcon.iconUrl) == null || (uri = urlModel.getUri()) == null) {
            uri = "";
        }
        if (TextUtils.isEmpty(uri)) {
            FrescoHelper.bindDrawableResource(simpleDraweeView, R.drawable.__res_0x7f081581);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        RelatedVideoStruct relatedVideoStruct;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            relatedVideoStruct = aweme.relatedVideo;
        } else {
            relatedVideoStruct = null;
        }
        this.a = relatedVideoStruct;
        new C1701790uHG(videoItemParams);
        IRelatedVideoService.Companion.get().LJJIJIL();
        if (relatedVideoStruct != null && relatedVideoStruct.type == 0 && C1975307hk.LIZ()) {
            videoItemParams.getAweme().mRelatedVideoSmartClientModel.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        RelatedVideoStruct relatedVideoStruct;
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        final Aweme aweme = videoItemParams.getAweme();
        final FeedItemFragmentVM feedItemFragmentVM = null;
        if (aweme != null) {
            relatedVideoStruct = aweme.relatedVideo;
            if (relatedVideoStruct == null) {
                if (aweme != null) {
                    aweme.relatedVideo = this.a;
                }
                relatedVideoStruct = this.a;
            }
        } else {
            relatedVideoStruct = this.a;
        }
        if (relatedVideoStruct != null && relatedVideoStruct.jumpStyle == 2) {
            Context contextP = videoItemParams.mFeedContext.getContextP();
            if (contextP != null) {
                XiGuaRelativeVideoHelper xiGuaRelativeVideoHelper = new XiGuaRelativeVideoHelper(videoItemParams.getEventType(), contextP);
                Intrinsics.checkNotNull(aweme);
                xiGuaRelativeVideoHelper.LIZIZ(contextP, aweme, new ALambdaS558S0200000_33(this, videoItemParams, 22));
            }
        } else {
            LJIIZILJ(videoItemParams);
        }
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
        }
        TimonTransmit.android_view_View_postDelayed(bar, new Runnable() { // from class: X.07m2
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
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById != null) {
            IRelatedVideoService.Companion.get().LJFF(awemeById);
        }
        return true;
    }
}
