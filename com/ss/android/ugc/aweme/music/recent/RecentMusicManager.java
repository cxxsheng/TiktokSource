package com.ss.android.ugc.aweme.music.recent;

import X.C02SC;
import X.InterfaceC2239781Cej;
import X.InterfaceC538990KyE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.music.aimusic.IRecentMusicManager;
import com.ss.android.ugc.aweme.music.model.RecentMusicData;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.recent.RecentMusicManager;
import com.ss.android.ugc.aweme.music.uipack.panel.settings.SaveRecentMusic;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS172S1200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RecentMusicManager implements IRecentMusicManager {
    public static volatile RecentMusicManager LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(132));
    public String LIZIZ = IMusicExternalServiceKt.LIZ().LJI().getCurUserId();
    public final List<RecentMusicData> LIZJ = LJFF();
    public final List<InterfaceC2239781Cej> LIZLLL = new ArrayList();

    public static RecentMusicManager LJ() {
        if (LJ == null) {
            synchronized (RecentMusicManager.class) {
                if (LJ == null) {
                    LJ = new RecentMusicManager();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IRecentMusicManager
    public final List<RecentMusicData> LIZJ() {
        return this.LIZJ;
    }

    public RecentMusicManager() {
        IMusicExternalServiceKt.LIZ().LJI().LIZ(new InterfaceC538990KyE() { // from class: X.1Cek
            @Override // X.InterfaceC538990KyE
            public final void LLJLLL(int i) {
                if (i != 1 && i != 2) {
                    return;
                }
                this.LIZ.LIZIZ = IMusicExternalServiceKt.LIZ().LJI().getCurUserId();
                this.LIZ.LIZJ.clear();
                RecentMusicManager recentMusicManager = this.LIZ;
                recentMusicManager.LIZJ.addAll(recentMusicManager.LJFF());
            }
        });
    }

    public final List<RecentMusicData> LJFF() {
        try {
            Object value = this.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            List<RecentMusicData> list = (List) new Gson().fromJson(((Keva) value).getString(this.LIZIZ, ""), new TypeToken<List<RecentMusicData>>() { // from class: X.1Cel
            }.getType());
            if (list == null) {
                return new ArrayList();
            }
            return list;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.rec19.rec85", "grec5muidlifke", "java/lang/Exception", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IRecentMusicManager
    public final void LIZ(InterfaceC2239781Cej listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZLLL).add(listener);
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IRecentMusicManager
    public final boolean LIZIZ(String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        for (RecentMusicData recentMusicData : this.LIZJ) {
            if (Intrinsics.areEqual(recentMusicData.getMusicId(), musicId)) {
                this.LIZJ.remove(recentMusicData);
                String json = GsonProtectorUtils.toJson(new Gson(), this.LIZJ);
                Object value = this.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((Keva) value).storeString(this.LIZIZ, json);
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IRecentMusicManager
    public final void LIZLLL(String str, MusicBuzModel music) {
        Intrinsics.checkNotNullParameter(music, "music");
        if (!((Boolean) SaveRecentMusic.LIZ.getValue()).booleanValue()) {
            return;
        }
        C02SC.LIZ(new ALambdaS172S1200000_48(music, this, str, 7));
    }
}
