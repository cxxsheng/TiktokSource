package com.ss.android.ugc.aweme.feed.tag;

import X.C14FR;
import X.C14FV;
import com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory;

/* loaded from: classes12.dex */
public final class UserRelationTagFactory implements ICommonTagBusinessComponentFactory {
    public static volatile UserRelationTagFactory LIZ;

    public static UserRelationTagFactory LIZLLL() {
        if (LIZ == null) {
            synchronized (UserRelationTagFactory.class) {
                if (LIZ == null) {
                    LIZ = new UserRelationTagFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZ() {
        return "user_relation";
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final C14FR LIZIZ() {
        return new C14FV() { // from class: X.02sc
        };
    }
}
