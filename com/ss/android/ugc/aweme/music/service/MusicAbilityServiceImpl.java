package com.ss.android.ugc.aweme.music.service;

import X.C2259771DQe;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.utils.MusicBaseUtil;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicAbilityServiceImpl implements IMusicAbilityService {
    public static volatile MusicAbilityServiceImpl LIZ;

    public static MusicAbilityServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (MusicAbilityServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicAbilityServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IMusicAbilityService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicAbilityService.class, false);
        if (serviceFromMap != null) {
            return (IMusicAbilityService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicAbilityService
    public final boolean LIZLLL(MusicBuzModel musicBuzModel, Context context, boolean z) {
        return MusicBaseUtil.LIZ(musicBuzModel, context, z, false);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicAbilityService
    public final void LIZJ(Context context, Music music, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        MusicBaseUtil.LIZIZ(context, music, z);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicAbilityService
    public final boolean LIZ(MusicModel musicModel, Context context, boolean z) {
        if (musicModel == null) {
            return false;
        }
        Lazy lazy = MusicBaseUtil.LIZ;
        MusicBuzModel.Companion.getClass();
        return MusicBaseUtil.LIZ(C2259771DQe.LIZIZ(musicModel), context, z, false);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicAbilityService
    public final boolean LIZIZ(MusicModel musicModel, Context context, boolean z, boolean z2) {
        if (musicModel == null) {
            return false;
        }
        Lazy lazy = MusicBaseUtil.LIZ;
        MusicBuzModel.Companion.getClass();
        return MusicBaseUtil.LIZ(C2259771DQe.LIZIZ(musicModel), context, z, z2);
    }
}
