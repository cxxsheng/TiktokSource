package com.ss.android.ugc.aweme.feed.model.common;

import X.C1020750cYo;
import X.C1024040ce7;
import X.C1024940cfZ;
import X.C1024980cfd;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.familiar.performance.gson.FamiliarFeedCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FTTypeAdapterRefreshingStopOptSettings;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "FTFeedFailHandler#handleBeforeResult", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarBeforeResultHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        Long lBoxLong = Boxing.boxLong(SystemClock.elapsedRealtime());
        if (C1024980cfd.LIZIZ || (!C1024980cfd.LIZ && C1024980cfd.LJFF == null)) {
            C1024980cfd.LJFF = lBoxLong;
        }
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 1) {
            C1024940cfZ.LIZIZ = -1;
        }
        BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModelLIZIZ = interfaceC1020340cY9.LIZIZ();
        Set<String> set = C1024040ce7.LIZ;
        baseFamiliarModelLIZIZ.LJLI(C1024040ce7.LIZ(interfaceC1020340cY9.LIZIZ().getData()));
        if (!((Boolean) FTTypeAdapterRefreshingStopOptSettings.LIZ.getValue()).booleanValue()) {
            FamiliarFeedCollectionTypeAdapterFactory.a = false;
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
