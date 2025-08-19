package com.bytedance.ies.ugc.aweme.photos.feed.uimodule;

import X.C1080210e6i;
import X.C21629519e6;
import X.C996940bwP;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class PhotoNetflowIncentiveBottomBarProvider implements IBottomBarProvider {
    public static volatile PhotoNetflowIncentiveBottomBarProvider b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS322S0000000_24.get$arr$(31));

    public static PhotoNetflowIncentiveBottomBarProvider LJIIIZ() {
        if (b == null) {
            synchronized (PhotoNetflowIncentiveBottomBarProvider.class) {
                if (b == null) {
                    b = new PhotoNetflowIncentiveBottomBarProvider();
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
        return "image_netflow_incentive";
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

    public final HashMap<String, String> LJ(VideoItemParams videoItemParams) {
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

    public final HashMap<String, String> LJIIZILJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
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
        LJIIZILJ(videoItemParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LJ(videoItemParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo barInfo, VideoItemParams videoItemParams) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        if (!TextUtils.equals(videoItemParams.getEventType(), "personal_homepage") || !TextUtils.equals(videoItemParams.LJJ().getTabName(), "output")) {
            return false;
        }
        Aweme aweme = videoItemParams.getAweme();
        if (!C21629519e6.LJJJIL(aweme)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bar_click_");
        sb.append(aweme.getAid());
        String strRelease = StringBuilderCache.release(sb);
        if (((Keva) this.a.getValue()).contains(strRelease) && ((fragment = videoItemParams.fragment) == null || ((Keva) this.a.getValue()).getInt(strRelease, -1) != fragment.hashCode())) {
            return false;
        }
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
    public final void onBarShow(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIIZ(videoItemParams, view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        UrlModel cover;
        List<String> urlList;
        Object orNull;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Pair[] pairArr = new Pair[2];
        Video video = aweme.getVideo();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (video != null) {
            if (C996940bwP.LIZ(video.getOptimizedCover())) {
                cover = video.getOptimizedCover();
            } else {
                cover = video.getCover();
            }
            if (cover != null && (urlList = cover.getUrlList()) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    Result.m1866constructorimpl(jSONObject.put("cover_url", orNull));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.f.uim.pho57", "gcovur", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            }
        }
        pairArr[0] = TuplesKt.to("video_rewarded_info_client", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        pairArr[1] = TuplesKt.to("container_bg_color", "FFFFFFFF");
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        String aid = videoItemParams.getAweme().getAid();
        Keva keva = (Keva) this.a.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bar_click_");
        sb.append(aid);
        String strRelease = StringBuilderCache.release(sb);
        Fragment fragment = videoItemParams.fragment;
        if (fragment != null) {
            iHashCode = fragment.hashCode();
        } else {
            iHashCode = 0;
        }
        keva.storeInt(strRelease, iHashCode);
        C1080210e6i.LJIIIIZZ(videoItemParams, bar, barInfo);
        return false;
    }
}
