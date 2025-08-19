package com.ss.android.ugc.aweme.share.improve.strategy;

import X.AbstractC1082920eB5;
import X.C1094360eTX;
import X.C20671215nv;
import X.C20673215oF;
import X.C21692819oJ;
import android.content.Context;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.config.ShareLinkConfig;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LinkShareChannel extends ForwardChannel {
    public final AbstractC1082920eB5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkShareChannel(WechatChannel channel, AbstractC1082920eB5 commonModel) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        this.b = commonModel;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ForwardChannel, X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJI = this.b.LJI();
        SharePackage sharePackageLIZIZ = this.b.LIZIZ();
        Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
        ShareLinkParams shareLinkParamsLIZ = C1094360eTX.LIZ(iLJI);
        if (shareLinkParamsLIZ != null) {
            IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
            C20671215nv c20671215nv = new C20671215nv();
            String longUrl = shareLinkParamsLIZ.LJIILIIL(sharePackageLIZIZ);
            Intrinsics.checkNotNullParameter(longUrl, "longUrl");
            c20671215nv.LIZ = longUrl;
            c20671215nv.LJFF = iLJI;
            String desc = C21692819oJ.LIZ(iLJI, shareLinkParamsLIZ.LJIIJJI(sharePackageLIZIZ));
            Intrinsics.checkNotNullParameter(desc, "desc");
            c20671215nv.LJIIIIZZ = desc;
            c20671215nv.LJIILL = C21692819oJ.LIZJ(iLJI);
            HashMap<String, String> activityInfo = shareLinkParamsLIZ.LJIIIZ(sharePackageLIZIZ);
            Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
            c20671215nv.LIZIZ = activityInfo;
            HashMap<String, String> extraParams = shareLinkParamsLIZ.LJIIL(sharePackageLIZIZ);
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            c20671215nv.LIZJ = extraParams;
            c20671215nv.LJIIL = shareLinkParamsLIZ.LJIILJJIL(sharePackageLIZIZ);
            HashMap<String, String> extraParams2 = shareLinkParamsLIZ.LJIIL(sharePackageLIZIZ);
            Intrinsics.checkNotNullParameter(extraParams2, "extraParams");
            c20671215nv.LIZJ = extraParams2;
            String belong = shareLinkParamsLIZ.LJIIJ(sharePackageLIZIZ);
            Intrinsics.checkNotNullParameter(belong, "belong");
            c20671215nv.LIZLLL = belong;
            c20671215nv.LJIILIIL = false;
            c20671215nv.LJIILLIIL = sharePackageLIZIZ.getIdentifier();
            String string = sharePackageLIZIZ.getExtras().getString("enter_from", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c20671215nv.LIZ(string);
            iShareUtilServiceLJJJLIIL.LJJIIJ(new ShareLinkConfig(c20671215nv), context, new ALambdaS515S0200000_42(this, context, 87));
            return true;
        }
        return true;
    }
}
