package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;

/* loaded from: classes15.dex */
public final class VideoCommentShareCollectAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile VideoCommentShareCollectAbilityFactory LIZ;

    public static VideoCommentShareCollectAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (VideoCommentShareCollectAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new VideoCommentShareCollectAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "VideoCommentShareCollectAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new VideoCommentShareCollectAbility();
    }
}
