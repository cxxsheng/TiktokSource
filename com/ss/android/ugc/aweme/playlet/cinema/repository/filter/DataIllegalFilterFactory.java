package com.ss.android.ugc.aweme.playlet.cinema.repository.filter;

import X.InterfaceC810202zJ;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCardScene;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DataIllegalFilterFactory implements IDataFilterFactory {
    public static DataIllegalFilterFactory LIZIZ() {
        return new DataIllegalFilterFactory();
    }

    @Override // com.ss.android.ugc.aweme.playlet.cinema.repository.filter.IDataFilterFactory
    public final InterfaceC810202zJ LIZ() {
        return new InterfaceC810202zJ() { // from class: X.0Vg8
            @Override // X.InterfaceC810202zJ
            public final boolean LIZ(PlayletCinemaCardFeedStruct source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return true;
            }

            @Override // X.InterfaceC810202zJ
            public final void refresh() {
            }

            @Override // X.InterfaceC810202zJ
            public final boolean LIZIZ(PlayletCinemaCardFeedStruct source) {
                Intrinsics.checkNotNullParameter(source, "source");
                if (source.cardScene != PlayletCardScene.SeriesOnly.getValue() && source.cardScene != PlayletCardScene.SeriesWithAweme.getValue()) {
                    return true;
                }
                return false;
            }
        };
    }
}
