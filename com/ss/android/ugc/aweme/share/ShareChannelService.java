package com.ss.android.ugc.aweme.share;

import X.InterfaceC1094210eTI;
import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.improve.strategy.GrDownloadForbiddenChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;

/* loaded from: classes18.dex */
public interface ShareChannelService {
    GrDownloadForbiddenChannel LIZ(Aweme aweme, SharePackage sharePackage, ArrayList arrayList, String str);

    GrDownloadForbiddenChannel LIZIZ(Aweme aweme, AwemeSharePackage awemeSharePackage, String str);

    GrDownloadForbiddenChannel LIZJ(Activity activity, Aweme aweme, SharePackage sharePackage, String str);

    InterfaceC1094210eTI LIZLLL(SharePackage sharePackage, String str, int i, Callback<RelationPanelData> callback);

    GrDownloadForbiddenChannel LJ(Aweme aweme);
}
