package com.ss.android.ugc.aweme.sharefeed.subScene;

import X.C1085290eEu;
import X.C1086290eGW;
import X.InterfaceC1085420eF7;
import X.InterfaceC1086620eH3;
import X.InterfaceC1086640eH5;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RelationChannelSceneIntercept implements InterfaceC1086640eH5 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(617));

    @Override // X.InterfaceC1086640eH5
    public final void intercept(List<String> channelList, String channelName) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        if (Intrinsics.areEqual(channelName, "actions")) {
            List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
            C1086290eGW.LIZ(channelList, (List) this.LIZ.getValue());
        }
    }

    @Override // X.InterfaceC1086640eH5
    public final boolean isIntercept(SharePackage sharePackage, InterfaceC1085420eF7 model) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof C1085290eEu) {
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if (RelationService.INSTANCE.sharePanelEntryService().LJIIIZ(c1085290eEu.LIZIZ) && c1085290eEu.LJ != 3 && Intrinsics.areEqual(c1085290eEu.LJFF, "common")) {
                return false;
            }
            return true;
        }
        return true;
    }
}
