package com.ss.android.ugc.aweme.feed.detail_page_panel.preload;

import X.C1025120cfr;
import X.C1070760drT;
import X.C1229330hzE;
import X.C1229380hzJ;
import X.C1229410hzM;
import X.C1229530hzY;
import X.C1229970i0G;
import X.C1318760kJT;
import X.C2226908hE;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import bytekn.foundation.logger.Log;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedCoverExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedCoverPreRenderExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedCoverPreloadCountExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes20.dex */
public final class DetailPagePanelDataPreloader {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PreloadSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PreloadSource[] $VALUES;
        public static final PreloadSource ON_DESC_DOWN;
        public static final PreloadSource ON_LAUNCH;
        public static final PreloadSource ON_SMART;
        public static final PreloadSource ON_TOGGLE_DOWN;
        public final int type;

        public static EnumEntries<PreloadSource> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static PreloadSource[] values() {
            return (PreloadSource[]) $VALUES.clone();
        }

        static {
            PreloadSource preloadSource = new PreloadSource("ON_LAUNCH", 0, 0);
            ON_LAUNCH = preloadSource;
            PreloadSource preloadSource2 = new PreloadSource("ON_SMART", 1, 1);
            ON_SMART = preloadSource2;
            PreloadSource preloadSource3 = new PreloadSource("ON_TOGGLE_DOWN", 2, 2);
            ON_TOGGLE_DOWN = preloadSource3;
            PreloadSource preloadSource4 = new PreloadSource("ON_DESC_DOWN", 3, 3);
            ON_DESC_DOWN = preloadSource4;
            PreloadSource[] preloadSourceArr = {preloadSource, preloadSource2, preloadSource3, preloadSource4};
            $VALUES = preloadSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(preloadSourceArr);
        }

        public static PreloadSource valueOf(String str) {
            return (PreloadSource) Enum.valueOf(PreloadSource.class, str);
        }

        public PreloadSource(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public static void LIZ(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        QLiveData<DetailPagePanelFlow> qLiveData;
        DetailPagePanelFlow value;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            C1229530hzY c1229530hzYLIZLLL = C1229410hzM.LIZLLL(c1025120cfr);
            if (c1229530hzYLIZLLL != null && (qLiveData = c1229530hzYLIZLLL.l) != null && (value = qLiveData.getValue()) != null) {
                value.cl1();
            }
            C1070760drT.LIZ("DetailPagePanelPreload", "cancelRefreshFlow", true);
        }
    }

    public static void LIZIZ(List list) {
        int size;
        UrlModel cover;
        List<String> urlList;
        String uri;
        UrlModel cover2;
        UrlModel cover3;
        List<String> urlList2;
        String str;
        Uri uriFromFile;
        if (((Boolean) DPPC2FeedCoverExp.LIZ.getValue()).booleanValue() && list != null && !list.isEmpty()) {
            Lazy lazy = DPPC2FeedCoverPreloadCountExp.LIZ;
            if (((Number) lazy.getValue()).intValue() >= 0) {
                size = Math.min(((Number) lazy.getValue()).intValue(), list.size());
            } else {
                size = list.size();
            }
            for (int i = 0; i < size; i++) {
                Aweme aweme = (Aweme) list.get(i);
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadC2FeedCover index = ");
                sb.append(i);
                sb.append(", aweme = ");
                sb.append(aweme.getDesc());
                log.d("DetailPagePanelPreload", StringBuilderCache.release(sb));
                C2226908hE c2226908hE = null;
                if (((Boolean) DPPC2FeedCoverPreRenderExp.LIZ.getValue()).booleanValue()) {
                    Video video = aweme.getVideo();
                    if (video != null && (cover3 = video.getCover()) != null && (urlList2 = cover3.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList2, 0)) != null) {
                        if (StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
                            uriFromFile = Uri.fromFile(new File(str));
                        } else {
                            uriFromFile = Uri.parse(str);
                        }
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriFromFile);
                        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                        imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
                        imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
                        imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.HIGH);
                        Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestBuilderNewBuilderWithSource.build(), null);
                    }
                } else {
                    Video video2 = aweme.getVideo();
                    if (video2 != null && (cover = video2.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                        Video video3 = aweme.getVideo();
                        if (video3 == null || (cover2 = video3.getCover()) == null || (uri = cover2.getUri()) == null) {
                            uri = "";
                        }
                        c2226908hE = new C2226908hE(uri, urlList);
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
                    lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
                    lightenImageRequestBuilderLoad.callerId("detail_page_panel");
                    lightenImageRequestBuilderLoad.loadBitmap();
                }
            }
        }
    }

    public static void LIZJ(PreloadSource preloadSource, FragmentActivity fragmentActivity, VideoItemParams videoItemParams) {
        Aweme aweme;
        boolean z;
        DetailPagePanelFlow value;
        int i;
        QLiveData<DetailPagePanelFlow> qLiveData;
        QLiveData<DetailPagePanelFlow> qLiveData2;
        if (fragmentActivity == null || videoItemParams == null || (aweme = videoItemParams.getAweme()) == null) {
            return;
        }
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        boolean z2 = false;
        if (c1025120cfr != null && !c1025120cfr.isAdded()) {
            z = true;
        } else {
            z = false;
        }
        String nickname = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload failed: feedItemFragment detached, 当前作者 ");
            User author = aweme.getAuthor();
            if (author != null) {
                nickname = author.getNickname();
            }
            sb.append(nickname);
            C1070760drT.LIZ("DetailPagePanelPreload", StringBuilderCache.release(sb), true);
            return;
        }
        C1229530hzY c1229530hzYLIZLLL = C1229410hzM.LIZLLL(c1025120cfr);
        if (c1229530hzYLIZLLL != null && (qLiveData2 = c1229530hzYLIZLLL.l) != null) {
            value = qLiveData2.getValue();
        } else {
            value = null;
        }
        int i2 = C1229380hzJ.LIZ[preloadSource.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 == 4) {
                i = 1;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = 0;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("panel_refresh", Integer.valueOf(i));
        map.put("is_from_preload", Integer.valueOf(preloadSource.getType()));
        if (value != null && !C1229330hzE.LIZ(value, null)) {
            if (((ArrayList) value.nl1()).isEmpty() && !Intrinsics.areEqual(BaseDataFlowViewModel.this.c.getValue(), Boolean.TRUE)) {
                z2 = true;
            }
            if (!Intrinsics.areEqual(value.M, aweme.getAid())) {
                z2 = true;
            } else {
                if (z2) {
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("refreshFlow by ");
                sb2.append(preloadSource);
                sb2.append(", shouldRefresh: ");
                sb2.append(z2);
                sb2.append(", size: ");
                sb2.append(((ArrayList) value.nl1()).size());
                sb2.append(", isRefreshing: ");
                sb2.append(BaseDataFlowViewModel.this.c.getValue());
                C1070760drT.LIZ("DetailPagePanelPreload", StringBuilderCache.release(sb2), true);
                return;
            }
            value.qU(map);
            if (preloadSource != PreloadSource.ON_LAUNCH) {
                ((Boolean) SingleColumnPreloadOptToastAB.LIZ.getValue()).booleanValue();
            }
            C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(Integer.valueOf(preloadSource.getType()), "dpp_from_preload");
            }
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("refreshFlow by ");
            sb22.append(preloadSource);
            sb22.append(", shouldRefresh: ");
            sb22.append(z2);
            sb22.append(", size: ");
            sb22.append(((ArrayList) value.nl1()).size());
            sb22.append(", isRefreshing: ");
            sb22.append(BaseDataFlowViewModel.this.c.getValue());
            C1070760drT.LIZ("DetailPagePanelPreload", StringBuilderCache.release(sb22), true);
            return;
        }
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        DetailPagePanelFlow detailPagePanelFlowLIZ = C1229970i0G.LIZ(aweme, eventType, false, null, null, null, 60);
        detailPagePanelFlowLIZ.qU(map);
        if (c1229530hzYLIZLLL != null && (qLiveData = c1229530hzYLIZLLL.l) != null) {
            qLiveData.setValue(detailPagePanelFlowLIZ);
        }
        if (preloadSource != PreloadSource.ON_LAUNCH) {
            ((Boolean) SingleColumnPreloadOptToastAB.LIZ.getValue()).booleanValue();
        }
        C1318760kJT c1318760kJT2 = videoItemParams.mDataCenter;
        if (c1318760kJT2 != null) {
            c1318760kJT2.bl1(Integer.valueOf(preloadSource.getType()), "dpp_from_preload");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("refreshFlow do by ");
        sb3.append(preloadSource);
        C1070760drT.LIZ("DetailPagePanelPreload", StringBuilderCache.release(sb3), true);
    }
}
