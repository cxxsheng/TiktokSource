package com.ss.android.ugc.aweme.trade.goods.share;

import X.AbstractC20673315oG;
import X.C20673115oE;
import X.InterfaceC1094210eTI;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.trade.goods.entity.QrCodeShareInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodsSharePackage extends SharePackage {
    public static final /* synthetic */ int e = 0;
    public final QrCodeShareInfo a;
    public final Map<String, String> b;
    public String c;
    public String d;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SharePackage
    public final AbstractC20673315oG selectContent(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        String url = getUrl();
        getUrlV2();
        getUrlV2Version();
        C20673115oE c20673115oE = new C20673115oE(url, getTitle(), getDescription());
        String imageFilePath = FrescoHelper.getImageFilePath(this.c);
        if (!TextUtils.isEmpty(imageFilePath)) {
            Intrinsics.checkNotNull(imageFilePath);
            c20673115oE.LIZLLL("thumb_path", imageFilePath);
        }
        return c20673115oE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsSharePackage(SharePackage.Builder builder, QrCodeShareInfo qrCodeShareInfo, Map<String, String> map) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = qrCodeShareInfo;
        this.b = map;
    }
}
