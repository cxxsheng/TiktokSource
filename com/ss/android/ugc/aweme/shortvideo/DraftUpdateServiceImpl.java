package com.ss.android.ugc.aweme.shortvideo;

import X.C1DR2;
import X.C2260031DRe;
import X.C2268221DjV;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.draft.model.DraftUpdateService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class DraftUpdateServiceImpl implements DraftUpdateService {
    public static final C2260031DRe Companion = new Object() { // from class: X.1DRe
    };
    public static final Lazy<Gson> gson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(586));
    public static volatile DraftUpdateServiceImpl singletonServiceImplInstanceOfSPI;

    public static DraftUpdateServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (DraftUpdateServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new DraftUpdateServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static DraftUpdateService createDraftUpdateServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(DraftUpdateService.class, z);
        if (serviceFromMap != null) {
            return (DraftUpdateService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.draft.model.DraftUpdateService
    public AVMusic transformNewAVMusic(String musicString) {
        Intrinsics.checkNotNullParameter(musicString, "musicString");
        Companion.getClass();
        Object objFromJson = GsonProtectorUtils.fromJson(gson$delegate.getValue(), musicString, (Class<Object>) MusicModel.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        MusicModel musicModel = (MusicModel) objFromJson;
        if (musicModel.getName() == null && musicModel.getMusicType() == null) {
            Object objFromJson2 = GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), musicString, (Class<Object>) AVMusic.class);
            Intrinsics.checkNotNull(objFromJson2);
            return (AVMusic) objFromJson2;
        }
        AVMusic aVMusicLIZ = ((C1DR2) ServiceManager.get().getService(C1DR2.class)).LIZ(musicModel);
        Intrinsics.checkNotNull(aVMusicLIZ);
        return aVMusicLIZ;
    }
}
