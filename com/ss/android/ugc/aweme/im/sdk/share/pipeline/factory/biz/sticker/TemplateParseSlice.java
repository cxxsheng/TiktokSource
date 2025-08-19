package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.sticker;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTemplateContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TemplateParseSlice extends AbstractC579130Mgm<ShareTemplateContent> {
    public static volatile TemplateParseSlice LIZIZ;

    public static TemplateParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (TemplateParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TemplateParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("template", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return ShareTemplateContent.Companion.fromSharePackage(input);
    }
}
