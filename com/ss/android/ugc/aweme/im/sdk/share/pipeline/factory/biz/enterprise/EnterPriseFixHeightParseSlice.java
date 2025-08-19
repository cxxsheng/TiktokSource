package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.enterprise;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseCustomizedCardWithFixedHeightContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EnterPriseFixHeightParseSlice extends AbstractC579130Mgm<EnterpriseCustomizedCardWithFixedHeightContent> {
    public static volatile EnterPriseFixHeightParseSlice LIZIZ;

    public static EnterPriseFixHeightParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (EnterPriseFixHeightParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new EnterPriseFixHeightParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("enterprise_fixed_height", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return EnterpriseCustomizedCardWithFixedHeightContent.Companion.fromSharePackage(input);
    }
}
