package com.ss.android.ugc.aweme.feed.cache.loader.store;

import X.C1240120iGd;
import X.C1240130iGe;
import X.InterfaceC1240140iGf;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.FeedCacheLoadImageAB;
import com.ss.android.ugc.aweme.experiment.FeedCacheLoadSlidesPhotosAB;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig;
import com.ss.android.ugc.aweme.feed.cache.download.VideoDownloaderFactory;
import com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheRefactorAB;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheShortVideoDownloadConfig;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheWifiAndBackgroundDownConfig;
import com.ss.android.ugc.aweme.feed.cache.experiment.VideoProhibitDownloadTime;
import com.ss.android.ugc.aweme.feed.cache.loader.store.ItemInfoSaver;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.ProviderDataChannel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.experiment.ABPhotosLaunchRequestCache;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS250S0300000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class FeedContentFiller {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final List items, final int i, final int i2, final boolean z, final Function1 function1, final Function1 function12, final Function0 completedCallback) {
        boolean z2;
        int iIntValue;
        List listListOf;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(completedCallback, "completedCallback");
        final Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(items, i);
        if (aweme == null) {
            completedCallback.invoke();
            return;
        }
        Lazy lazy = FeedCacheWifiAndBackgroundDownConfig.LIZ;
        if ((((Number) lazy.getValue()).intValue() != -1 && (((((Number) lazy.getValue()).intValue() & 1) <= 0 || NetworkUtils.isWifi(AppContextManager.INSTANCE.getApplicationContext())) && ((((Number) lazy.getValue()).intValue() & 2) <= 0 || AppMonitor.INSTANCE.isAppBackground()))) || FeedCacheShortVideoDownloadConfig.LIZ(aweme) || (FeedCacheRefactorAB.LIZ(8) && ((iIntValue = FeedCacheConfig.LJIIJ.getValue().intValue()) == 4 || iIntValue == 2))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && i < items.size() - i2) {
            listListOf = CollectionsKt__CollectionsKt.emptyList();
        } else {
            final CacheEvaluator cacheEvaluator = CacheEvaluator.LIZ;
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1240140iGf[]{new InterfaceC1240140iGf<C1240120iGd>() { // from class: X.0iGc
                @Override // X.InterfaceC1240140iGf
                public final void LIZ(C1240130iGe<C1240120iGd> pipeline, C1240120iGd c1240120iGd) {
                    Object next;
                    C1240120iGd model = c1240120iGd;
                    Intrinsics.checkNotNullParameter(pipeline, "pipeline");
                    Intrinsics.checkNotNullParameter(model, "model");
                    Aweme aweme2 = model.LIZ;
                    if (aweme2 == null) {
                        C1240130iGe.LIZ(pipeline);
                        return;
                    }
                    Lazy lazy2 = VideoProhibitDownloadTime.LIZ;
                    Object value = lazy2.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    int i3 = 0;
                    if (((String) value).length() != 0) {
                        Object value2 = lazy2.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        Iterator it = StringsKt__StringsKt.split$default((CharSequence) value2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (C020O.LIZ((String) next)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        CharSequence charSequence = (CharSequence) next;
                        if (charSequence != null && charSequence.length() != 0) {
                            C1240130iGe.LIZ(pipeline);
                            return;
                        }
                    }
                    C20047613Pj.LJI(aweme2.getVideo());
                    int iIntValue2 = FeedCacheConfig.LJIIJ.getValue().intValue();
                    if ((((iIntValue2 == 4 || iIntValue2 == 2) && FeedCacheRefactorAB.LIZ(4) && FeedCacheShortVideoDownloadConfig.LIZ(aweme2)) || (i3 = iIntValue2) == 0) && model.LIZIZ) {
                        i3 = 3;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download option: ");
                    sb.append(i3);
                    StringBuilderCache.release(sb);
                    VideoDownloaderFactory.LIZ(i3).LIZ(aweme2, new ALambdaS250S0300000_27(aweme2, (Aweme) pipeline, (C1240130iGe<C1240120iGd>) model, (C1240120iGd) 3));
                }
            }, new InterfaceC1240140iGf<C1240120iGd>() { // from class: X.0iHP
                @Override // X.InterfaceC1240140iGf
                public final void LIZ(C1240130iGe<C1240120iGd> pipeline, C1240120iGd c1240120iGd) {
                    int size;
                    int iIntValue2;
                    UrlModel avatarThumb;
                    C1240120iGd model = c1240120iGd;
                    Intrinsics.checkNotNullParameter(pipeline, "pipeline");
                    Intrinsics.checkNotNullParameter(model, "model");
                    Aweme aweme2 = model.LIZ;
                    if (aweme2 == null) {
                        C1240130iGe.LIZ(pipeline);
                        return;
                    }
                    if (ABManager.getInstance().getBooleanValue(true, "enable_preload_feed_cache_cover", 31744, false)) {
                        C1665180tKD.LIZ(aweme2);
                    }
                    UrlModel coverThumb = null;
                    if (FeedCacheLoadImageAB.LIZ(1)) {
                        User author = aweme2.getAuthor();
                        if (author != null) {
                            avatarThumb = author.getAvatarThumb();
                        } else {
                            avatarThumb = null;
                        }
                        C1665180tKD.LIZIZ(avatarThumb, "avatar");
                    }
                    if (FeedCacheLoadImageAB.LIZ(2)) {
                        Music music = aweme2.getMusic();
                        if (music != null) {
                            coverThumb = music.getCoverThumb();
                        }
                        C1665180tKD.LIZIZ(coverThumb, "music");
                    }
                    if (FeedCacheLoadImageAB.LIZ(4)) {
                        C20076213a9.LIZ(aweme2);
                    }
                    List<ImageUrlStruct> list = aweme2.images;
                    if (list != null && (size = list.size()) != 0 && (iIntValue2 = ((Number) FeedCacheLoadSlidesPhotosAB.LIZ.getValue()).intValue()) != -1) {
                        if (iIntValue2 != 0) {
                            size = RangesKt___RangesKt.coerceAtMost(size, iIntValue2);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cacheSlidesPhotos ");
                        sb.append(aweme2.getAid());
                        sb.append("  count: ");
                        sb.append(size);
                        StringBuilderCache.release(sb);
                        if (ABPhotosLaunchRequestCache.LIZ().getEnable()) {
                            PhotosService.LIZIZ.LJJIFFI(aweme2, ProviderDataChannel.CACHE_REQUEST.getType());
                        }
                        PhotosService.LIZIZ.LJIILJJIL(0, size, aweme2, AppContextManager.INSTANCE.getApplicationContext());
                    }
                    pipeline.LIZIZ(model);
                }
            }, new InterfaceC1240140iGf<C1240120iGd>(cacheEvaluator) { // from class: X.0iGb
                public final InterfaceC1240000iGR LIZ;

                {
                    Intrinsics.checkNotNullParameter(cacheEvaluator, "cacheEvaluator");
                    this.LIZ = cacheEvaluator;
                }

                @Override // X.InterfaceC1240140iGf
                public final void LIZ(C1240130iGe<C1240120iGd> pipeline, C1240120iGd c1240120iGd) {
                    C1240120iGd model = c1240120iGd;
                    Intrinsics.checkNotNullParameter(pipeline, "pipeline");
                    Intrinsics.checkNotNullParameter(model, "model");
                    Aweme aweme2 = model.LIZ;
                    if (aweme2 == null) {
                        C1240130iGe.LIZ(pipeline);
                        return;
                    }
                    try {
                        this.LIZ.LIZ("feed_cache", CollectionsKt__CollectionsJVMKt.listOf(aweme2));
                        ItemInfoSaver.LIZIZ(aweme2);
                    } finally {
                        pipeline.LIZIZ(model);
                    }
                }
            }});
        }
        new C1240130iGe(listListOf, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.FeedContentFiller$processItem$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Function1<Aweme, Unit> function13 = function1;
                if (function13 != null) {
                    function13.invoke(aweme);
                }
                FeedContentFiller.LIZ(items, i + 1, i2, z, function1, function12, completedCallback);
                return Unit.INSTANCE;
            }
        }, new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.FeedContentFiller$processItem$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Function1<Aweme, Unit> function13;
                if (FeedCacheRefactorAB.LIZIZ() && (function13 = function1) != null) {
                    function13.invoke(aweme);
                }
                Function1<Aweme, Unit> function14 = function12;
                if (function14 != null) {
                    function14.invoke(aweme);
                }
                FeedContentFiller.LIZ(items, i + 1, i2, z, function1, function12, completedCallback);
                return Unit.INSTANCE;
            }
        }).LIZIZ(new C1240120iGd(aweme, z));
    }
}
