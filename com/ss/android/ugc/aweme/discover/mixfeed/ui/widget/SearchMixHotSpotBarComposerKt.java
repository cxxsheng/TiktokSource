package com.ss.android.ugc.aweme.discover.mixfeed.ui.widget;

import X.C1344930kzg;
import X.C1344980kzl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.LandingStrategyDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.setting.HashTagStickerNewStyle;
import com.ss.android.ugc.aweme.topic.ab.UGCHashtagAlbumSearchAB;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creation.album.AlbumSearchTagType;
import com.ss.ugc.aweme.creation.album.SearchTagConfig;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS2S4300000_28;
import kotlin.jvm.internal.ALambdaS6S1010000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SearchMixHotSpotBarComposerKt {
    public static final BizDataCompat LIZ(C1344930kzg params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        String str2 = params.LJ;
        String str3 = params.LJFF;
        String str4 = params.LJJII;
        if (params.LJIIIZ) {
            str = params.LJIILIIL;
        } else {
            str = params.LIZLLL;
        }
        return CreationDslKt.bizData(new ALambdaS2S4300000_28(str2, str3, str4, (String) params, (C1344930kzg) params.LIZIZ, params.LIZJ, (Map<String, String>) str, (String) 0));
    }

    public static final PublishComposerCompat LIZIZ(final C1344930kzg params) {
        final String str;
        final boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        final String str2 = params.LJIIIIZZ;
        final boolean z2 = params.LJIIIZ;
        if (z2) {
            str = params.LJIILIIL;
        } else {
            str = params.LIZLLL;
        }
        final boolean z3 = params.LJJIJ;
        if (params.LJJIIJZLJL && StringExtKt.isNotNullOrEmpty(params.LIZLLL) && HashTagStickerNewStyle.getEnable()) {
            z = true;
        } else {
            z = false;
        }
        return CreationDslKt.publish(new Function1<PublishComposerDsl, Unit>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixHotSpotBarComposerKt$getCameraPublishComposer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PublishComposerDsl publishComposerDsl) {
                PublishComposerDsl publish = publishComposerDsl;
                Intrinsics.checkNotNullParameter(publish, "$this$publish");
                if (!params.LJIILJJIL.isEmpty()) {
                    if (!z) {
                        publish.challenge(new ALambdaS896S0100000_12(params, 213));
                    }
                } else {
                    publish.text(new ALambdaS6S1010000_12(str, z2, 3));
                }
                final boolean z4 = z2;
                final boolean z5 = z3;
                publish.landingStrategy(new Function1<LandingStrategyDsl, Unit>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixHotSpotBarComposerKt$getCameraPublishComposer$1.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LandingStrategyDsl landingStrategyDsl) {
                        Boolean bool;
                        boolean z6;
                        LandingStrategyDsl landingStrategy = landingStrategyDsl;
                        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
                        if (z4 && !z5) {
                            bool = Boolean.TRUE;
                        } else {
                            bool = null;
                        }
                        landingStrategy.setNoLandingForDraft(bool);
                        if (z4) {
                            z6 = z5;
                        } else {
                            z6 = true;
                        }
                        landingStrategy.setNoLanding(z6);
                        return Unit.INSTANCE;
                    }
                });
                if (z2) {
                    publish.hotspot(new ALambdaS22S2000000_12(str, str2, 5));
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final SearchTagConfig LIZJ(C1344930kzg params) {
        IComposerService iComposerServiceComposerService;
        IComposerToolsService iComposerToolsService;
        Intrinsics.checkNotNullParameter(params, "params");
        SearchTagConfig searchTagConfig = new SearchTagConfig(0, AlbumSearchTagType.TEXT, "", new ArrayList(), null, null, null, null, null, null, null, null, null, null, null);
        searchTagConfig.setScene(2);
        C1344980kzl c1344980kzl = (C1344980kzl) UGCHashtagAlbumSearchAB.LIZIZ.getValue();
        if (c1344980kzl.LJ() > 0) {
            searchTagConfig.setSearchBarScanLimit(Integer.valueOf(c1344980kzl.LJ()));
        }
        String str = params.LIZLLL;
        if (str == null) {
            str = "";
        }
        if (c1344980kzl.LIZJ() && StringExtKt.isNotNullOrEmpty(str)) {
            if (c1344980kzl.LIZLLL()) {
                int iLJ = c1344980kzl.LJ();
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (iComposerServiceComposerService = orNull.composerService()) != null && (iComposerToolsService = iComposerServiceComposerService.toolsService()) != null && iComposerToolsService.checkCanShowAlbumSearch(iLJ)) {
                    iComposerToolsService.albumSearchPreSplit(str, 2);
                }
            }
            searchTagConfig.setTagType(AlbumSearchTagType.TEXT);
            searchTagConfig.setTagText(str);
            searchTagConfig.setSearchPageShowTag(Boolean.TRUE);
            searchTagConfig.setSearchPageShowTagTitle(c1344980kzl.LJFF());
            searchTagConfig.setAlbumPageShowTag(Boolean.valueOf(c1344980kzl.LIZ()));
        }
        return searchTagConfig;
    }
}
