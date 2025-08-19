package com.ss.android.ugc.aweme.im.service.share;

import X.AbstractC20673315oG;
import X.C20673115oE;
import X.InterfaceC1094210eTI;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImWebSharePackage extends SharePackage {
    public String a;
    public boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImWebSharePackage(SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.b = true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SharePackage
    public final AbstractC20673315oG selectContent(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        String url = getUrl();
        getUrlV2();
        getUrlV2Version();
        C20673115oE c20673115oE = new C20673115oE(url, getTitle(), getDescription());
        String imageFilePath = IMInternalProxy.get().getUtilService().getImageFilePath(this.a);
        if (!TextUtils.isEmpty(imageFilePath)) {
            c20673115oE.LIZLLL("thumb_path", imageFilePath);
        }
        return c20673115oE;
    }
}
