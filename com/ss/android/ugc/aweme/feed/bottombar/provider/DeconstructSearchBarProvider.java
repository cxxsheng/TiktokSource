package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.C1080210e6i;
import X.C1091000eO7;
import X.C1190020gxp;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DeconstructSearchBarProvider implements IBottomBarProvider {
    public static volatile DeconstructSearchBarProvider c;
    public final Map<String, VideoDeconstructSearchExtra> a = new LinkedHashMap();
    public boolean b;

    static {
        new C1190020gxp();
    }

    public static DeconstructSearchBarProvider LJ() {
        if (c == null) {
            synchronized (DeconstructSearchBarProvider.class) {
                if (c == null) {
                    c = new DeconstructSearchBarProvider();
                }
            }
        }
        return c;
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
        return "video_deconstruct_search";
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
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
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

    public final DeconstructEntity LJIIZILJ(BottomBarInfo bottomBarInfo) {
        List<DeconstructEntity> gsEntities;
        VideoDeconstructSearchExtra videoDeconstructSearchExtraLJIJJ = LJIJJ(bottomBarInfo);
        if (videoDeconstructSearchExtraLJIJJ != null && (gsEntities = videoDeconstructSearchExtraLJIJJ.getGsEntities()) != null) {
            return gsEntities.get(0);
        }
        return null;
    }

    public final VideoDeconstructSearchExtra LJIJJ(BottomBarInfo bottomBarInfo) {
        String str = bottomBarInfo.extra;
        if (str == null) {
            return null;
        }
        VideoDeconstructSearchExtra videoDeconstructSearchExtra = (VideoDeconstructSearchExtra) ((LinkedHashMap) this.a).get(str);
        if (videoDeconstructSearchExtra == null) {
            this.a.put(str, C1190020gxp.LJ(bottomBarInfo));
            return (VideoDeconstructSearchExtra) ((LinkedHashMap) this.a).get(str);
        }
        return videoDeconstructSearchExtra;
    }

    public final HashMap<String, String> LJIIIZ(BottomBarInfo bottomBarInfo) {
        String reason;
        String entity;
        String queryId;
        Pair[] pairArr = new Pair[4];
        DeconstructEntity deconstructEntityLJIIZILJ = LJIIZILJ(bottomBarInfo);
        String suggestQuery = null;
        if (deconstructEntityLJIIZILJ != null) {
            suggestQuery = deconstructEntityLJIIZILJ.getSuggestQuery();
        }
        String str = "";
        if (suggestQuery == null) {
            suggestQuery = "";
        }
        pairArr[0] = TuplesKt.to("words_content", suggestQuery);
        DeconstructEntity deconstructEntityLJIIZILJ2 = LJIIZILJ(bottomBarInfo);
        if (deconstructEntityLJIIZILJ2 == null || (reason = deconstructEntityLJIIZILJ2.getReason()) == null) {
            reason = "";
        }
        pairArr[1] = TuplesKt.to("words_reason", reason);
        DeconstructEntity deconstructEntityLJIIZILJ3 = LJIIZILJ(bottomBarInfo);
        if (deconstructEntityLJIIZILJ3 == null || (entity = deconstructEntityLJIIZILJ3.getEntity()) == null) {
            entity = "";
        }
        pairArr[2] = TuplesKt.to("words_entity", entity);
        DeconstructEntity deconstructEntityLJIIZILJ4 = LJIIZILJ(bottomBarInfo);
        if (deconstructEntityLJIIZILJ4 != null && (queryId = deconstructEntityLJIIZILJ4.getQueryId()) != null) {
            str = queryId;
        }
        pairArr[3] = TuplesKt.to("words_content_id", str);
        return MapsKt__MapsKt.hashMapOf(pairArr);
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
        if (bottomBarInfo != null) {
            return LJIIIZ(bottomBarInfo);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (bottomBarInfo != null) {
            return LJIIIZ(bottomBarInfo);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo barInfo, VideoItemParams videoItemParams) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1091000eO7 c1091000eO7 = VideoSearchBarType.Companion;
        VideoDeconstructSearchExtra videoDeconstructSearchExtraLJIJJ = LJIJJ(barInfo);
        if (videoDeconstructSearchExtraLJIJJ != null) {
            numValueOf = Integer.valueOf(videoDeconstructSearchExtraLJIJJ.getEntryType());
        } else {
            numValueOf = null;
        }
        c1091000eO7.getClass();
        if (C1091000eO7.LIZ(numValueOf) != VideoSearchBarType.LONG_PRESS_ENTRY) {
            return true;
        }
        return false;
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
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJII(videoItemParams, view, bottomBarInfo);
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
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String aid;
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        VideoDeconstructSearchExtra videoDeconstructSearchExtraLJIJJ = LJIJJ(barInfo);
        String eventType = videoItemParams.getEventType();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        BottomBarContent bottomBarContent = barInfo.mainContent;
        if (bottomBarContent != null) {
            str = bottomBarContent.text;
        } else {
            str = null;
        }
        C1190020gxp.LIZLLL(videoDeconstructSearchExtraLJIJJ, eventType, aid, str, "bottom_bar", null);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        DeconstructEntity deconstructEntity;
        List<DeconstructEntity> gsEntities;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        VideoDeconstructSearchExtra videoDeconstructSearchExtraLJIJJ = LJIJJ(barInfo);
        List<DeconstructEntity> gsEntities2 = null;
        if (videoDeconstructSearchExtraLJIJJ != null && (gsEntities = videoDeconstructSearchExtraLJIJJ.getGsEntities()) != null) {
            deconstructEntity = gsEntities.get(0);
        } else {
            deconstructEntity = null;
        }
        C1190020gxp.LIZJ(deconstructEntity, videoItemParams.getEventType(), videoItemParams.getAweme().getAid(), "bottom_bar", null);
        if (!this.b) {
            this.b = true;
            Context context = bar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Aweme aweme = videoItemParams.getAweme();
            VideoDeconstructSearchExtra videoDeconstructSearchExtraLJIJJ2 = LJIJJ(barInfo);
            if (videoDeconstructSearchExtraLJIJJ2 != null) {
                gsEntities2 = videoDeconstructSearchExtraLJIJJ2.getGsEntities();
            }
            String eventType = videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            C1190020gxp.LIZ(context, aweme, gsEntities2, eventType, "visual_video_deconstruct_search_bottom", "video_deconstruct_search_bottom", new ALambdaS908S0100000_24(this, 383), 64);
        }
        return true;
    }
}
