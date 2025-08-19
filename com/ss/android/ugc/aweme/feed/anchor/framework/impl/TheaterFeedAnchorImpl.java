package com.ss.android.ugc.aweme.feed.anchor.framework.impl;

import X.C193I;
import X.C946520ad5;
import X.InterfaceC21639419fh;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class TheaterFeedAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile TheaterFeedAnchorImpl a;

    public static TheaterFeedAnchorImpl LIZJ() {
        if (a == null) {
            synchronized (TheaterFeedAnchorImpl.class) {
                if (a == null) {
                    a = new TheaterFeedAnchorImpl();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 13061;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    public static HashMap LIZLLL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        String eventType;
        String aid;
        String authorUid;
        String str;
        String str2;
        String string;
        String string2;
        String string3;
        String string4;
        AwemeRawAd awemeRawAdLIZIZ;
        String str3;
        String str4;
        String eventType2;
        AwemeRawAd awemeRawAdLIZIZ2;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        List<Integer> list;
        Integer num;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew;
        LVideoBriefStruct lVideoBriefStruct3;
        AlbumInfoStruct albumInfoStruct2;
        LVideoBriefStruct lVideoBriefStruct4;
        EpisodeInfoStructNew episodeInfoStructNew2;
        LVideoBriefStruct lVideoBriefStruct5;
        AlbumInfoStruct albumInfoStruct3;
        Pair[] pairArr = new Pair[15];
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        String str5 = "";
        if (feedParamLJJ == null || (eventType = feedParamLJJ.getEventType()) == null) {
            eventType = "";
        }
        boolean z = false;
        pairArr[0] = TuplesKt.to("enter_from", eventType);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        pairArr[1] = TuplesKt.to("group_id", aid);
        int i = 2;
        pairArr[2] = TuplesKt.to("enter_method", "click_label");
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        pairArr[3] = TuplesKt.to("author_id", authorUid);
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 == null || (lVideoBriefStruct5 = aweme3.lvideoBrief) == null || (albumInfoStruct3 = lVideoBriefStruct5.albumInfo) == null || (str = albumInfoStruct3.albumId) == null) {
            str = "";
        }
        pairArr[4] = TuplesKt.to("album_id", str);
        Aweme aweme4 = videoItemParams.getAweme();
        if (aweme4 == null || (lVideoBriefStruct4 = aweme4.lvideoBrief) == null || (episodeInfoStructNew2 = lVideoBriefStruct4.episodeInfo) == null || (str2 = episodeInfoStructNew2.episodeId) == null) {
            str2 = "";
        }
        pairArr[5] = TuplesKt.to("episode_id", str2);
        Aweme aweme5 = videoItemParams.getAweme();
        if (aweme5 == null || (lVideoBriefStruct3 = aweme5.lvideoBrief) == null || (albumInfoStruct2 = lVideoBriefStruct3.albumInfo) == null || (string = Integer.valueOf(albumInfoStruct2.groupSource).toString()) == null) {
            string = "";
        }
        pairArr[6] = TuplesKt.to("group_source", string);
        Aweme aweme6 = videoItemParams.getAweme();
        if (aweme6 == null || (lVideoBriefStruct2 = aweme6.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) == null || (string2 = Long.valueOf(episodeInfoStructNew.episodeType).toString()) == null) {
            string2 = "";
        }
        pairArr[7] = TuplesKt.to("episode_type", string2);
        Aweme aweme7 = videoItemParams.getAweme();
        if (aweme7 == null || (lVideoBriefStruct = aweme7.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (list = albumInfoStruct.typeList) == null || (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (string3 = num.toString()) == null) {
            string3 = "";
        }
        pairArr[8] = TuplesKt.to("album_type", string3);
        Aweme aweme8 = videoItemParams.getAweme();
        if (aweme8 == null || (string4 = Integer.valueOf(aweme8.getAwemeType()).toString()) == null) {
            string4 = "";
        }
        pairArr[9] = TuplesKt.to("aweme_type", string4);
        Aweme aweme9 = videoItemParams.getAweme();
        if (aweme9 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme9);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (C193I.LJI(awemeRawAdLIZIZ)) {
            str3 = "dou_plus";
        } else if (C193I.LJFF(videoItemParams.getAweme())) {
            str3 = "effective_ad";
        } else {
            str3 = "natural";
        }
        pairArr[10] = TuplesKt.to("is_ad_channel", str3);
        Aweme aweme10 = videoItemParams.getAweme();
        if (aweme10 != null && AwemeRawAdExtensions.LIZIZ(aweme10) != null) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme10);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ3);
            if (awemeRawAdLIZIZ3.getDouPlusType() == 2) {
                i = 1;
            }
        } else {
            i = 0;
        }
        pairArr[11] = TuplesKt.to("is_from_ad", String.valueOf(i));
        Aweme aweme11 = videoItemParams.getAweme();
        if (aweme11 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme11)) != null && awemeRawAdLIZIZ2.isDoubleStock()) {
            z = true;
        }
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        pairArr[12] = TuplesKt.to("is_double_stock", str4);
        pairArr[13] = TuplesKt.to("enter_position", "in_video_tag");
        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
        if (feedParamLJJ2 != null && (eventType2 = feedParamLJJ2.getEventType()) != null) {
            str5 = eventType2;
        }
        pairArr[14] = TuplesKt.to("enter_from_merge", str5);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        try {
            HashMap map = (HashMap) GsonUtil.fromJson(commonAnchorBasicInfoStruct.tracerInfo, (Class) new HashMap().getClass());
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    mapHashMapOf.put(entry.getKey(), entry.getValue().toString());
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.the8", "pro12ep", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        mapHashMapOf.put("anchor_type", "variety_show");
        return mapHashMapOf;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LIZLLL(videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIJJI(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    @Deprecated(message = "推荐使用 onPageSelect with 4 params")
    public final void LJIJI(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIIZZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LIZLLL(videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String aid;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        ILongVideoPlusService.LIZ.getClass();
        ILongVideoPlusService iLongVideoPlusServiceLIZ = ILongVideoPlusService.Companion.LIZ();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        iLongVideoPlusServiceLIZ.LJIIZILJ(aid);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String eventType;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Pair[] pairArr = new Pair[1];
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        if (feedParamLJJ == null || (eventType = feedParamLJJ.getEventType()) == null) {
            eventType = "";
        }
        pairArr[0] = TuplesKt.to("from_page", eventType);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }
}
