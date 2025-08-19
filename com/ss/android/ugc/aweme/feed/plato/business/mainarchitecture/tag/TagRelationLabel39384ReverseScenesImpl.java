package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag;

import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.TagRelationLabel39384ReverseScenes;

/* loaded from: classes.dex */
public final class TagRelationLabel39384ReverseScenesImpl implements ITagLocalReverseScenes {
    public static volatile TagRelationLabel39384ReverseScenesImpl LIZ;

    public static TagRelationLabel39384ReverseScenesImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (TagRelationLabel39384ReverseScenesImpl.class) {
                if (LIZ == null) {
                    LIZ = new TagRelationLabel39384ReverseScenesImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ITagLocalReverseScenes
    public final String LIZ() {
        return "tag_relation_label_39384_reverse_scenes";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ITagLocalReverseScenes
    public final String[] value() {
        String[] strArr = TagRelationLabel39384ReverseScenes.LIZ;
        return (String[]) TagRelationLabel39384ReverseScenes.LIZIZ.getValue();
    }
}
