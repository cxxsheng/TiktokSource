package com.ss.android.ugc.aweme.shortvideo.cocreate.impl;

import com.ss.android.ugc.aweme.services.cocreator.FeedCoCreatorInfo;
import com.ss.android.ugc.aweme.services.cocreator.ICoCreatorService;
import com.ss.android.ugc.aweme.shortvideo.cocreate.api.CoSettingsFetcher;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSettingDataStruct;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* loaded from: classes2.dex */
public final class CoCreatorServiceImpl implements ICoCreatorService {
    public static volatile CoCreatorServiceImpl LIZIZ;
    public final CoSettingsFetcher LIZ = new CoSettingsFetcher();

    public static CoCreatorServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (CoCreatorServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CoCreatorServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.cocreator.ICoCreatorService
    public final FeedCoCreatorInfo getCoSettingsData() {
        CoSettingDataStruct coSettingDataStructLIZJ = this.LIZ.LIZJ();
        return new FeedCoCreatorInfo(coSettingDataStructLIZJ.LJ(), coSettingDataStructLIZJ.LJIIL());
    }

    @Override // com.ss.android.ugc.aweme.services.cocreator.ICoCreatorService
    public final Object fetchCoSettings(int i, String str, Continuation<? super Unit> continuation) {
        Object objLIZIZ = this.LIZ.LIZIZ(new CoCreateMobParam(str, null, null, null, Boxing.boxInt(i)), continuation);
        if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZIZ;
        }
        return Unit.INSTANCE;
    }
}
