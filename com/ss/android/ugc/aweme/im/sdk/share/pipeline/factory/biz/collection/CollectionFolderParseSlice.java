package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.collection;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCollectsContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CollectionFolderParseSlice extends AbstractC579130Mgm<ShareCollectsContent> {
    public static volatile CollectionFolderParseSlice LIZIZ;

    public static CollectionFolderParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (CollectionFolderParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CollectionFolderParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("collection_folder", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return ShareCollectsContent.Companion.fromSharePackage(input);
    }
}
