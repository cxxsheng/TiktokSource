package com.ss.android.ugc.aweme.feed.tag.business;

import X.C03XB;
import com.ss.android.ugc.aweme.feed.tag.ITagBusiness;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UnReadVideoTagBusiness implements ITagBusiness {
    public static volatile UnReadVideoTagBusiness LIZIZ;
    public final int LIZ = 93;

    public static UnReadVideoTagBusiness LJ() {
        if (LIZIZ == null) {
            synchronized (UnReadVideoTagBusiness.class) {
                if (LIZIZ == null) {
                    LIZIZ = new UnReadVideoTagBusiness();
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
    public final boolean LIZLLL(C03XB tagContext) {
        Intrinsics.checkNotNullParameter(tagContext, "tagContext");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final int getType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZJ(C03XB c03xb) {
        return IMProxy.get().getExperimentService().LJIIIIZZ(c03xb.LIZ, c03xb.LIZIZ, null, false, false);
    }
}
