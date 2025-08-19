package com.ss.android.ugc.aweme.feed.tag.business;

import X.C03XB;
import com.ss.android.ugc.aweme.feed.tag.ITagBusiness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DreamVideoTagBusiness implements ITagBusiness {
    public static volatile DreamVideoTagBusiness LIZIZ;
    public final int LIZ = 100004;

    public static DreamVideoTagBusiness LJ() {
        if (LIZIZ == null) {
            synchronized (DreamVideoTagBusiness.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DreamVideoTagBusiness();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final void LIZ(C03XB c03xb) {
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZIZ(C03XB c03xb) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZJ(C03XB c03xb) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final int getType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZLLL(C03XB tagContext) {
        Intrinsics.checkNotNullParameter(tagContext, "tagContext");
        return true;
    }
}
