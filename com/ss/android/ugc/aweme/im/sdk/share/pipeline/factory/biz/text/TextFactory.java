package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.text;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextFactory extends AbstractC579130Mgm<TextContent> {
    public static volatile TextFactory LIZIZ;

    public static TextFactory LJI() {
        if (LIZIZ == null) {
            synchronized (TextFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TextFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("text", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        String string = input.getExtras().getString("share_text");
        if (string == null) {
            string = "";
        }
        return TextContent.obtain(string);
    }
}
