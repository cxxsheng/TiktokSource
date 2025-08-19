package com.ss.android.ugc.aweme.playlet.cinema.repository.filter;

import X.InterfaceC810202zJ;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCardScene;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayletRepeatFilterFactory implements IDataFilterFactory {
    public static PlayletRepeatFilterFactory LIZIZ() {
        return new PlayletRepeatFilterFactory();
    }

    @Override // com.ss.android.ugc.aweme.playlet.cinema.repository.filter.IDataFilterFactory
    public final InterfaceC810202zJ LIZ() {
        return new InterfaceC810202zJ() { // from class: X.0Vg9
            public final Set<String> LIZ = new LinkedHashSet();

            @Override // X.InterfaceC810202zJ
            public final void refresh() {
                this.LIZ.clear();
            }

            @Override // X.InterfaceC810202zJ
            public final boolean LIZ(PlayletCinemaCardFeedStruct source) {
                Intrinsics.checkNotNullParameter(source, "source");
                if (source.cardScene != PlayletCardScene.SeriesOnly.getValue() && source.cardScene != PlayletCardScene.SeriesWithAweme.getValue()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC810202zJ
            public final boolean LIZIZ(PlayletCinemaCardFeedStruct source) {
                Intrinsics.checkNotNullParameter(source, "source");
                SeriesStructV2 seriesStructV2 = source.seriesInfo;
                if (seriesStructV2 == null || this.LIZ.contains(seriesStructV2.seriesId)) {
                    return true;
                }
                Set<String> set = this.LIZ;
                String seriesId = seriesStructV2.seriesId;
                Intrinsics.checkNotNullExpressionValue(seriesId, "seriesId");
                set.add(seriesId);
                return false;
            }
        };
    }
}
