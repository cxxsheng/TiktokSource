package com.ss.android.ugc.aweme.music.aimusic;

import X.C1DRJ;
import X.C1DRK;
import X.C1DTF;
import com.ss.android.ugc.aweme.music.network.model.UploadSettingConfig;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes44.dex */
public interface IAIChooseMusicManager {
    Observable LIZIZ(int i, int i2, int i3, Integer num, HashMap map, boolean z);

    Observable<C1DRJ> LIZJ(String str, boolean z);

    Observable<C1DRJ> LIZLLL(long j, boolean z, String str, String str2, Integer num, boolean z2, HashMap<String, String> map);

    Observable LJ(boolean z, String str, String str2, Integer num, HashMap map);

    void LJFF();

    void LJI();

    void LJIIIIZZ(boolean z);

    Observable<List<MusicBuzModel>> LJIIIZ();

    boolean LJIIJ();

    void LJIIJJI(int i);

    void LJIIL(boolean z, Integer num, String str, C1DTF c1dtf);

    C1DRK LJIILIIL();

    UploadSettingConfig getUploadSettingConfig();

    void reset();

    /* loaded from: classes10.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Observable getMusicListWithCurState$default(IAIChooseMusicManager iAIChooseMusicManager, long j, boolean z, String str, String str2, Integer num, boolean z2, HashMap map, int i, Object obj) {
            if (obj == null) {
                if ((i & 16) != 0) {
                    num = null;
                }
                if ((i & 32) != 0) {
                    z2 = true;
                }
                if ((i & 64) != 0) {
                    map = new HashMap();
                }
                return iAIChooseMusicManager.LIZLLL(j, z, str, str2, num, z2, map);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMusicListWithCurState");
        }
    }
}
