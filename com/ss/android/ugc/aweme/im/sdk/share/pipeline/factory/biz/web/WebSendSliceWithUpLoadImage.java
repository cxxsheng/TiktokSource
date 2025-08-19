package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.web;

import X.AbstractC1744010vNM;
import X.AbstractC580110MiM;
import X.C1847130y3g;
import X.C579520MhP;
import X.C580350Mik;
import X.InterfaceC2397151Ily;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AbsShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.setting.IMWebShareLocalImageSetting;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WebSendSliceWithUpLoadImage extends AbstractC580110MiM<ShareWebContent> {
    public static volatile WebSendSliceWithUpLoadImage LIZ;

    public static WebSendSliceWithUpLoadImage LJII() {
        if (LIZ == null) {
            synchronized (WebSendSliceWithUpLoadImage.class) {
                if (LIZ == null) {
                    LIZ = new WebSendSliceWithUpLoadImage();
                }
            }
        }
        return LIZ;
    }

    @Override // X.AbstractC580110MiM
    public final InterfaceC2397151Ily<C579520MhP<ShareWebContent>, C579520MhP<ShareWebContent>> LJI() {
        return new AbstractC1744010vNM<ShareWebContent>() { // from class: X.0Mii
            @Override // X.AbstractC1744010vNM
            public final void LJ(BaseContent baseContent, UrlModel urlModel) {
                String str;
                AbsShareWebContent t2 = (AbsShareWebContent) baseContent;
                Intrinsics.checkNotNullParameter(t2, "t");
                Intrinsics.checkNotNullParameter(urlModel, "urlModel");
                List<String> urlList = urlModel.getUrlList();
                if (urlList != null && (str = urlList.get(0)) != null) {
                    t2.setImage(str);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        if (Intrinsics.areEqual(shareContext.LIZJ.getItemType(), "web") && (t2 instanceof ShareWebContent) && PlatformAbility.LIZIZ.getShare().isWebSharePackage(shareContext.LIZJ) && C580350Mik.LIZ(t2) && ((Boolean) IMWebShareLocalImageSetting.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
