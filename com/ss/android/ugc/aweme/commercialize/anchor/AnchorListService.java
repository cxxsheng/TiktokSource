package com.ss.android.ugc.aweme.commercialize.anchor;

import X.C20846016b1;
import X.C765490Ttg;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorListService implements IAnchorListManager {
    public static volatile AnchorListService LIZIZ;
    public final /* synthetic */ C20846016b1 LIZ = C20846016b1.LIZIZ;

    public static AnchorListService LJIIIZ() {
        if (LIZIZ == null) {
            synchronized (AnchorListService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AnchorListService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final AnchorListTip LIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return this.LIZ.LIZ(userId);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final List<AnchorPublishStruct> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LIZJ(ICommonFeedService.ItemSignature itemSignature, String zipUri, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        Intrinsics.checkNotNullParameter(zipUri, "zipUri");
        this.LIZ.LIZJ(itemSignature, zipUri, c765490Ttg);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LIZLLL(Function1<? super Boolean, Unit> function1) {
        this.LIZ.LIZLLL(function1);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final List<AnchorPublishStruct> LJ(ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        return this.LIZ.LJ(extensionMisc);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJFF() {
        this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJI(BDNetworkTagContextProviderAdapter provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ.LJI(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJII(ICommonFeedService.ItemSignature itemSignature, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        this.LIZ.LJII(itemSignature, c765490Ttg);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final List<AnchorPublishStruct> getAnchorList() {
        return this.LIZ.getAnchorList();
    }

    public static IAnchorListManager LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAnchorListManager.class, false);
        if (serviceFromMap != null) {
            return (IAnchorListManager) serviceFromMap;
        }
        return LJIIIZ();
    }
}
