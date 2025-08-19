package com.ss.android.ugc.aweme.playlet.tab.tag;

import X.C14FR;
import X.C14FV;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory;
import com.ss.ugc.aweme.LabelCandidate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayletTabRevisitTagFactory implements ICommonTagBusinessComponentFactory {
    public static volatile PlayletTabRevisitTagFactory LIZ;

    public static PlayletTabRevisitTagFactory LIZLLL() {
        if (LIZ == null) {
            synchronized (PlayletTabRevisitTagFactory.class) {
                if (LIZ == null) {
                    LIZ = new PlayletTabRevisitTagFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZ() {
        return "series_revist";
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final C14FR LIZIZ() {
        return new C14FV() { // from class: X.02vc
            @Override // X.C14FV, X.C14FR
            public final boolean LJIIL(Aweme aweme, String str, LabelCandidate labelCandidate) {
                Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
                if (!TextUtils.equals(str, "homepage_playlet_stream") && !TextUtils.equals(str, "playlet_center_page_stream")) {
                    return false;
                }
                return super.LJIIL(aweme, str, labelCandidate);
            }
        };
    }
}
