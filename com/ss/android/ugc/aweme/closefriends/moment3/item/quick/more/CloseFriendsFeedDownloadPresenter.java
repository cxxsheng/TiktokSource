package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.more;

import X.C1400850mRs;
import X.C968603jl;
import Y.AObjectS166S0100000_29;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CloseFriendsFeedDownloadPresenter extends MomentSyncPresenter {
    public CloseFriendsFeedDownloadPresenter() {
        super(0);
    }

    public static String Z(UrlModel urlModel) {
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null && urlList.size() > 0) {
            String str = urlList.get(0);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            return str;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C968603jl c968603jl = this.a.LIZJ;
        if (c968603jl != null) {
            c968603jl.a.observe(fragment, new AObjectS166S0100000_29(this, 76));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0171  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.ss.android.ugc.aweme.closefriends.moment3.item.quick.more.CloseFriendsFeedDownloadPresenter$saveUrlToLocal$mediaListener$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b0(java.lang.Object r21, final java.lang.String r22, final boolean r23, com.ss.android.ugc.aweme.feed.model.Aweme r24) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.item.quick.more.CloseFriendsFeedDownloadPresenter.b0(java.lang.Object, java.lang.String, boolean, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static void a0(CloseFriendsFeedDownloadPresenter closeFriendsFeedDownloadPresenter, long j, String str, boolean z, Throwable th, boolean z2) {
        String str2;
        String str3;
        String message;
        closeFriendsFeedDownloadPresenter.getClass();
        long jNanoTime = (System.nanoTime() - j) / 1000000;
        Pair[] pairArr = new Pair[6];
        String str4 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("url", str);
        pairArr[1] = TuplesKt.to("duration", String.valueOf(jNanoTime));
        pairArr[2] = TuplesKt.to("is_downloaded", String.valueOf(z));
        if (th == null) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("status", str2);
        if (th != null && (message = th.getMessage()) != null) {
            str4 = message;
        }
        pairArr[4] = TuplesKt.to("error", str4);
        if (z2) {
            str3 = UGCMonitor.TYPE_VIDEO;
        } else {
            str3 = UGCMonitor.TYPE_PHOTO;
        }
        pairArr[5] = TuplesKt.to("type", str3);
        C1400850mRs.LIZ("close_friends_image_download", MapsKt__MapsKt.mapOf(pairArr));
    }
}
