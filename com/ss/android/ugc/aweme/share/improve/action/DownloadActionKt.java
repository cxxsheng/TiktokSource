package com.ss.android.ugc.aweme.share.improve.action;

import X.C20671215nv;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.VideoShareLinkParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.config.ShareLinkConfig;
import com.ss.android.ugc.aweme.share.link.ShareLinkManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DownloadActionKt {
    public static final void LIZ(Aweme aweme, SharePackage sharePackage) {
        String desc;
        String longUrl;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareInfo shareInfo = aweme.getShareInfo();
        if (shareInfo == null || (desc = shareInfo.getShareLinkDesc()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sharePackage.getDescription());
            sb.append(' ');
            desc = StringBuilderCache.release(sb);
        }
        ShareInfo shareInfo2 = aweme.getShareInfo();
        if (shareInfo2 == null || (longUrl = shareInfo2.getShareUrl()) == null) {
            longUrl = sharePackage.getUrl();
        }
        C20671215nv c20671215nv = new C20671215nv();
        Intrinsics.checkNotNullParameter(longUrl, "longUrl");
        c20671215nv.LIZ = longUrl;
        Intrinsics.checkNotNullParameter(desc, "desc");
        c20671215nv.LJIIIIZZ = desc;
        String belong = VideoShareLinkParams.INSTANCE.LJIIJ(sharePackage);
        Intrinsics.checkNotNullParameter(belong, "belong");
        c20671215nv.LIZLLL = belong;
        c20671215nv.LJIILLIIL = sharePackage.getIdentifier();
        String string = sharePackage.getExtras().getString("enter_from", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c20671215nv.LIZ(string);
        c20671215nv.LJIIIZ = -1;
        ShareLinkManager.LIZIZ(new ShareLinkConfig(c20671215nv), UGFileUtilsKt.getContext(), AFLambdaS386S0000000_28.get$arr$(137));
        CrashlyticsWrapper.log(4, "shareLinkWhenCanNotDownload", "can not download video, copy link instead.");
    }
}
