package com.ss.android.ugc.aweme.feed.tag.business;

import X.C03XB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.tag.ITagBusiness;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PublicWelfareTagBusiness implements ITagBusiness {
    public static volatile PublicWelfareTagBusiness LIZIZ;
    public final int LIZ = 100002;

    public static PublicWelfareTagBusiness LJ() {
        if (LIZIZ == null) {
            synchronized (PublicWelfareTagBusiness.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PublicWelfareTagBusiness();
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
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final int getType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZJ(C03XB c03xb) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        Aweme aweme = c03xb.LIZ;
        if (aweme != null) {
            CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
            if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && commonAnchorBasicInfoStruct.type == 11002) {
                return true;
            }
            if (aweme.getAnchorInfo() != null && aweme.getAnchorType() == 11002) {
                return true;
            }
            return false;
        }
        return false;
    }
}
