package com.ss.android.ugc.aweme.share;

import X.C1094360eTX;
import X.C20671215nv;
import X.C20673215oF;
import android.content.Context;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.config.ShareLinkConfig;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LinkOutWrapChannel extends ForwardChannel {
    public final int b;
    public final SharePackage c;

    @Override // com.ss.android.ugc.aweme.sharer.ForwardChannel, X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.b;
        SharePackage sharePackage = this.c;
        Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
        ShareLinkParams shareLinkParamsLIZ = C1094360eTX.LIZ(i);
        if (shareLinkParamsLIZ != null) {
            IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
            C20671215nv c20671215nv = new C20671215nv();
            String longUrl = shareLinkParamsLIZ.LJIILIIL(sharePackage);
            Intrinsics.checkNotNullParameter(longUrl, "longUrl");
            c20671215nv.LIZ = longUrl;
            c20671215nv.LJFF = i;
            HashMap<String, String> extraParams = shareLinkParamsLIZ.LJIIL(sharePackage);
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            c20671215nv.LIZJ = extraParams;
            String belong = shareLinkParamsLIZ.LJIIJ(sharePackage);
            Intrinsics.checkNotNullParameter(belong, "belong");
            c20671215nv.LIZLLL = belong;
            c20671215nv.LJIILIIL = false;
            c20671215nv.LJIILLIIL = sharePackage.getIdentifier();
            String string = sharePackage.getExtras().getString("enter_from", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c20671215nv.LIZ(string);
            iShareUtilServiceLJJJLIIL.LJJIIJ(new ShareLinkConfig(c20671215nv), context, new ALambdaS265S0300000_42(content, this, context, 11));
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkOutWrapChannel(IntentChannel channel, int i, SharePackage sharePackage) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = i;
        this.c = sharePackage;
    }
}
