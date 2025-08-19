package com.ss.android.ugc.aweme.share;

import X.C1081320e8V;
import X.C19427210sl;
import X.C20673215oF;
import X.C20693115rS;
import X.C20696915s4;
import X.C20705415tR;
import X.C20722815wF;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.ext.InstagramChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class VideoOutWrapChannel extends ForwardChannel {
    public final Activity b;
    public final Aweme c;
    public final SharePackage d;

    @Override // com.ss.android.ugc.aweme.sharer.ForwardChannel, X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        LJIIJJI(new C20693115rS(null, 63), context);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ForwardChannel, X.InterfaceC1094210eTI
    public final boolean LJIIJJI(C20693115rS content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        ShareDependService.LIZ.getClass();
        int i = C19427210sl.LIZ[C20722815wF.LIZIZ.LJ(C1081320e8V.LIZ().LJJLI(this.c)).LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadAction hidden but invoke ");
                    sb.append(this.c.getAid());
                    CrashlyticsWrapper.log(6, "DownloadAction", StringBuilderCache.release(sb));
                    return true;
                }
                throw new NoWhenBranchMatchedException();
            }
            Activity context2 = this.b;
            Map<Integer, TokenCert> map = C20696915s4.LIZ;
            TokenCert cert = C20696915s4.LIZIZ(this.c);
            ALambdaS567S0200000_42 aLambdaS567S0200000_42 = new ALambdaS567S0200000_42(this, context, 47);
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(cert, "cert");
            UGFileUtilsKt.doWithStoragePermission(context2, cert, new C20705415tR(aLambdaS567S0200000_42));
            return true;
        }
        DmtToast.makeNeutralToast(context, "该视频不支持分享").show();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoOutWrapChannel(Activity activity, InstagramChannel channel, Aweme aweme, SharePackage sharePackage) {
        super(channel);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = activity;
        this.c = aweme;
        this.d = sharePackage;
    }
}
