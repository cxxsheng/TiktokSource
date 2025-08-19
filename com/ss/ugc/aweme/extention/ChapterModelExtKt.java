package com.ss.ugc.aweme.extention;

import com.ss.ugc.aweme.creative.Chapter;

/* loaded from: classes11.dex */
public final class ChapterModelExtKt {
    public static final boolean isNotEmptyChapter(Chapter chapter) {
        return !LIZ(chapter);
    }

    public static final boolean LIZ(Chapter chapter) {
        if (chapter != null && chapter.getChapterDetails().size() != 0) {
            return false;
        }
        return true;
    }
}
