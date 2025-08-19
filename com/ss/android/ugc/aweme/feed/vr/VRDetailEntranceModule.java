package com.ss.android.ugc.aweme.feed.vr;

import X.C21629519e6;
import X.C793080Ux5;
import X.InterfaceC792730UwW;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VRDetailEntranceModule extends QUIModule implements InterfaceC792730UwW {
    public final C793080Ux5 a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "middle_entrance";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VRDetailEntranceModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 99;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Ux5] */
    public VRDetailEntranceModule() {
        super(-1, null);
        this.a = new FeedKtAsyncPresenter() { // from class: X.0Ux5
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                VideoItemParams videoItemParams;
                Aweme aweme;
                Video video;
                List<BitRate> bitRate;
                BitRate bitRate2;
                String str;
                Intrinsics.checkNotNullParameter(view, "view");
                if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (video = aweme.getVideo()) != null && (bitRate = video.getBitRate()) != null && (bitRate2 = (BitRate) CollectionsKt___CollectionsKt.getOrNull(bitRate, 0)) != null && (str = bitRate2.videoExtra) != null && str.length() <= 1) {
                    Exception exc = new Exception("Invalid VideoExtra For VRVideo");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("req_id: ");
                    sb.append(aweme.getRequestId());
                    sb.append(", aid: ");
                    sb.append(aweme.getAid());
                    sb.append(", video_extra: ");
                    sb.append(str);
                    Ensure.ensureNotReachHere(exc, StringBuilderCache.release(sb));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (C21629519e6.LJJLIIIJLLLLLLLZ(videoItemParams.getAweme())) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(videoItemParams.getAweme());
                if ((awemeRawAdLIZIZ == null || !awemeRawAdLIZIZ.getFeedVideoVREntryHidden()) && Build.VERSION.SDK_INT > 26) {
                    return 0;
                }
                return 8;
            }
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d09f4);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        Iterator<QUIModule> it = conflictModule.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object obj = (QUIModule) it.next();
            if (obj instanceof InterfaceC792730UwW) {
                if (((InterfaceC792730UwW) obj).priority() >= 99) {
                    return QUIAction.HIDE;
                }
            } else {
                return QUIAction.HIDE;
            }
        }
        return QUIAction.REPLACE;
    }
}
