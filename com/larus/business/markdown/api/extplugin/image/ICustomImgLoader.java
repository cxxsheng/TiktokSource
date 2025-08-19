package com.larus.business.markdown.api.extplugin.image;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface ICustomImgLoader {

    public static final class DefaultImpls {
        public static void handleSuccessImgClick(ICustomImgLoader iCustomImgLoader, ImageLoaderInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
        }
    }

    boolean getEnableCustomHandle();

    boolean getEnableSuccessImgClick();

    void handle(ImageLoaderInfo imageLoaderInfo);

    void handleSuccessImgClick(ImageLoaderInfo imageLoaderInfo);

    void setEnableCustomHandle(boolean z);

    void setEnableSuccessImgClick(boolean z);
}
