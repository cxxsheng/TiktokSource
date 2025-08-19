package com.ss.android.ugc.aweme.fe.method.share;

import X.AbstractC20673315oG;
import X.InterfaceC537170KvI;
import android.content.Context;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.share.QrCodeSharePlatformChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class JsbQrCodeChannel extends QrCodeWrapperChannel {
    public final WebSharePackage b;
    public final BaseCommonJavaMethod.IReturn c;
    public final InterfaceC537170KvI d;

    @Override // com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel
    public final void LJ(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        WebSharePackage webSharePackage = this.b;
        if (StringsKt__StringsKt.isBlank(webSharePackage.getDescription())) {
            SharePackage.Builder builder = webSharePackage.toBuilder();
            builder.LIZ(webSharePackage.getTitle());
            webSharePackage = new WebSharePackage(builder);
        }
        new QrCodeSharePlatformChannel(webSharePackage, this.a).LJI(context, content);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsbQrCodeChannel(IntentChannel channel, WebSharePackage sharePackage, BaseCommonJavaMethod.IReturn iReturn, InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(channel);
        iReturn = (i & 8) != 0 ? null : iReturn;
        interfaceC537170KvI = (i & 16) != 0 ? null : interfaceC537170KvI;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = sharePackage;
        this.c = iReturn;
        this.d = interfaceC537170KvI;
    }
}
