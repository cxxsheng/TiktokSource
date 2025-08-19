package com.ss.android.ugc.aweme.interaction.tag;

import X.C14FR;
import X.C20351514dS;
import com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory;

/* loaded from: classes12.dex */
public final class RelationPrivacyFeedTagComponentFactory implements ICommonTagBusinessComponentFactory {
    public static volatile RelationPrivacyFeedTagComponentFactory LIZ;

    public static RelationPrivacyFeedTagComponentFactory LIZLLL() {
        if (LIZ == null) {
            synchronized (RelationPrivacyFeedTagComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new RelationPrivacyFeedTagComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZ() {
        return "relation_privacy";
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final C14FR LIZIZ() {
        return C20351514dS.LIZ;
    }
}
