package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag;

import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.TagRelationLabel99ReverseScenes;

/* loaded from: classes.dex */
public final class TagRelationLabel99ReverseScenesImpl implements ITagLocalReverseScenes {
    public static volatile TagRelationLabel99ReverseScenesImpl LIZ;

    public static TagRelationLabel99ReverseScenesImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (TagRelationLabel99ReverseScenesImpl.class) {
                if (LIZ == null) {
                    LIZ = new TagRelationLabel99ReverseScenesImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ITagLocalReverseScenes
    public final String LIZ() {
        return "tag_relation_label_99_reverse_scenes";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ITagLocalReverseScenes
    public final String[] value() {
        String[] strArr = TagRelationLabel99ReverseScenes.LIZ;
        return (String[]) TagRelationLabel99ReverseScenes.LIZIZ.getValue();
    }
}
