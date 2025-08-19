package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.config;

import X.C889503Sw;
import X.C889803Sz;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.CommentSecondarySequenceConfig;
import com.ss.android.ugc.aweme.feed.service.IFeedSecondarySequenceConfigProvider;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;

/* loaded from: classes12.dex */
public final class CommentInnerSingleColumnSequenceConfig implements IFeedSecondarySequenceConfigProvider {
    public static CommentInnerSingleColumnSequenceConfig LIZ() {
        return new CommentInnerSingleColumnSequenceConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedSecondarySequenceConfigProvider
    public final C889503Sw provideSequenceConfig() {
        Lazy lazy = CommentSecondarySequenceConfig.LIZIZ;
        if (((C889803Sz) lazy.getValue()).LIZIZ() > 0 && ((C889803Sz) lazy.getValue()).LIZLLL() > 0 && ((C889803Sz) lazy.getValue()).LIZJ().length != 0) {
            C889803Sz c889803Sz = (C889803Sz) lazy.getValue();
            return new C889503Sw(c889803Sz.LJ(), c889803Sz.LIZLLL(), c889803Sz.LJFF(), c889803Sz.LIZ(), ArraysKt___ArraysKt.toSet(c889803Sz.LIZJ()), 32);
        }
        return null;
    }
}
