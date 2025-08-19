package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.provider;

import X.C030H;
import X.C036U;
import X.C809502zC;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService;
import java.util.Collection;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FeedStatisticsInfoProvider implements ISequenceItemProviderService {
    public static FeedStatisticsInfoProvider LIZIZ() {
        return new FeedStatisticsInfoProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService
    public final Collection<C809502zC> LIZ() {
        return C030H.LIZ(TuplesKt.to("comment_num", new C036U() { // from class: X.0Fo0
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Long.valueOf(statistics.getCommentCount());
                }
                return null;
            }
        }), TuplesKt.to("digg_count", new C036U() { // from class: X.0Fo1
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Long.valueOf(statistics.getDiggCount());
                }
                return null;
            }
        }), TuplesKt.to("digest", new C036U() { // from class: X.0FoA
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return statistics.getVideoDetailAnalyzeData();
                }
                return null;
            }
        }), TuplesKt.to("exposure_count", new C036U() { // from class: X.0Fny
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Long.valueOf(statistics.getExposureCount());
                }
                return null;
            }
        }), TuplesKt.to("download_count", new C036U() { // from class: X.0Fnz
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Long.valueOf(statistics.getDownloadCount());
                }
                return null;
            }
        }), TuplesKt.to("play_count", new C036U() { // from class: X.0Fo2
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Long.valueOf(statistics.getPlayCount());
                }
                return null;
            }
        }), TuplesKt.to("share_count", new C036U() { // from class: X.0Fo3
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Long.valueOf(statistics.getShareCount());
                }
                return null;
            }
        }), TuplesKt.to("collect_count", new C036U() { // from class: X.0Fo4
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Long.valueOf(statistics.getCollectCount());
                }
                return null;
            }
        }), TuplesKt.to("forward_count", new C036U() { // from class: X.0Fo5
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Long.valueOf(statistics.getForwardCount());
                }
                return null;
            }
        }), TuplesKt.to("lose_count", new C036U() { // from class: X.0FlG
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Integer.valueOf(statistics.getLoseCount());
                }
                return null;
            }
        }), TuplesKt.to("lose_comment_count", new C036U() { // from class: X.0FlH
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Integer.valueOf(statistics.getLoseCommentCount());
                }
                return null;
            }
        }), TuplesKt.to("whatsapp_share_count", new C036U() { // from class: X.0Fo6
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return statistics.whatsappShareCount;
                }
                return null;
            }
        }), TuplesKt.to("admire_count", new C036U() { // from class: X.0Fo7
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return statistics.admireCount;
                }
                return null;
            }
        }), TuplesKt.to("friend_digg_count", new C036U() { // from class: X.0FlB
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return statistics.friendDiggCount;
                }
                return null;
            }
        }), TuplesKt.to("flame_send_count", new C036U() { // from class: X.0Fkf
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Long.valueOf(statistics.flameSendCount);
                }
                return null;
            }
        }), TuplesKt.to("flame_amount_simple_str", new C036U() { // from class: X.0Fo8
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return statistics.flameAmountSimpleStr;
                }
                return null;
            }
        }), TuplesKt.to("flame_income_count_str", new C036U() { // from class: X.0Fo9
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return statistics.flameIncomeCountStr;
                }
                return null;
            }
        }), TuplesKt.to("flame_income_count", new C036U() { // from class: X.0Fkb
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    return Long.valueOf(statistics.flameIncomeCount);
                }
                return null;
            }
        }));
    }
}
