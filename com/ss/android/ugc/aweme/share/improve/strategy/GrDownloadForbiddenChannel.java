package com.ss.android.ugc.aweme.share.improve.strategy;

import X.AbstractC20673315oG;
import X.C1086910eHW;
import X.C1094220eTJ;
import X.C1280360jJX;
import X.C20724315wU;
import X.C21629519e6;
import X.C21631219eN;
import X.InterfaceC1094210eTI;
import X.InterfaceC20672715oA;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.business.AwemeForwardChannel;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GrDownloadForbiddenChannel extends ForwardChannel {
    public final Aweme b;
    public final String c;

    @Override // com.ss.android.ugc.aweme.sharer.ForwardChannel, com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean s2() {
        if (((this.a instanceof AwemeForwardChannel) && !this.b.getAwemeControl().canForward()) || this.a.s2() || !this.b.getAwemeControl().canShare()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(final Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (s2() && (this.a instanceof AwemeForwardChannel)) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f111f16).show();
            return false;
        }
        if (s2()) {
            return false;
        }
        if (Intrinsics.areEqual(this.a.key(), "weixin") && C21631219eN.LIZIZ.onWechatPanelIconClick(context, this.b, this.c)) {
            return true;
        }
        C1094220eTJ c1094220eTJ = C1094220eTJ.LIZ;
        Aweme aweme = this.b;
        c1094220eTJ.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1086910eHW.LIZJ(aweme)) {
            ShareExtService shareExtServiceExtService = ShareProxyService.extService();
            String aid = this.b.getAid();
            if (aid == null) {
                aid = "";
            }
            shareExtServiceExtService.LJJIIZI(context, aid, true);
            return false;
        }
        if (C21629519e6.LJJIJ(this.b)) {
            String strKey = this.a.key();
            int iHashCode = strKey.hashCode();
            if (iHashCode == -929929834 ? strKey.equals("weixin_moments") : iHashCode == -791575966 ? strKey.equals("weixin") : iHashCode == 3616 ? strKey.equals("qq") : iHashCode == 113011944 && strKey.equals("weibo")) {
                C20724315wU c20724315wU = new C20724315wU(C1280360jJX.LIZIZ(context));
                c20724315wU.LJIILIIL = new InterfaceC20672715oA() { // from class: X.15o9
                    @Override // X.InterfaceC20672715oA
                    public final void LIZ(Uri uri) {
                        InterfaceC1094210eTI interfaceC1094210eTI = this.LIZ.a;
                        Intrinsics.checkNotNull(uri);
                        interfaceC1094210eTI.LJIILIIL(new C20693015rR(uri, UGFileUtilsKt.mediaUriToPath(uri)), context);
                    }
                };
                c20724315wU.LIZLLL(this.b, true);
                return true;
            }
            return this.a.LJI(context, content);
        }
        return this.a.LJI(context, content);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrDownloadForbiddenChannel(InterfaceC1094210eTI channel, Aweme aweme, String eventType) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.b = aweme;
        this.c = eventType;
    }
}
