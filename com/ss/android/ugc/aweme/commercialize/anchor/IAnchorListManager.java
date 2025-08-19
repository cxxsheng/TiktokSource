package com.ss.android.ugc.aweme.commercialize.anchor;

import X.C765490Ttg;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public interface IAnchorListManager {
    AnchorListTip LIZ(String str);

    List<AnchorPublishStruct> LIZIZ();

    void LIZJ(ICommonFeedService.ItemSignature itemSignature, String str, C765490Ttg c765490Ttg);

    void LIZLLL(Function1<? super Boolean, Unit> function1);

    List<AnchorPublishStruct> LJ(ExtensionMisc extensionMisc);

    void LJFF();

    void LJI(BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter);

    void LJII(ICommonFeedService.ItemSignature itemSignature, C765490Ttg c765490Ttg);

    List<AnchorPublishStruct> getAnchorList();
}
