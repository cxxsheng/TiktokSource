package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.file;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FileParseSlice extends AbstractC579130Mgm<FileContent> {
    public static volatile FileParseSlice LIZIZ;

    public static FileParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (FileParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FileParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return Intrinsics.areEqual("file", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return FileContent.Companion.fromSharePackage(input);
    }
}
