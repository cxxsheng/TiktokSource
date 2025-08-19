package com.ss.android.ugc.aweme.tools.music;

import X.C1DNM;
import X.C1DQS;
import X.C1DRW;
import X.C1DRX;
import X.InterfaceC1234170i72;
import X.InterfaceC1346950l2w;
import X.InterfaceC2259521DPf;
import X.InterfaceC2259851DQm;
import X.InterfaceC2260231DRy;
import X.InterfaceC538980KyD;
import android.app.Application;
import android.content.SharedPreferences;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.AVCommerceMediaServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicExternalServiceImpl implements IMusicExternalService {
    public static volatile MusicExternalServiceImpl LJIIJJI;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(679));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(678));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(676));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1399));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(677));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(515));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(651));
    public final HashMap<IMusicExternalService.SPKey, C1DNM> LJII = new HashMap<>();
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(681));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(680));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(350));

    public static MusicExternalServiceImpl LJIIL() {
        if (LJIIJJI == null) {
            synchronized (MusicExternalServiceImpl.class) {
                if (LJIIJJI == null) {
                    LJIIJJI = new MusicExternalServiceImpl();
                }
            }
        }
        return LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC1346950l2w LJII() {
        return new InterfaceC1346950l2w() { // from class: X.0l3C
            @Override // X.InterfaceC1346950l2w
            public final boolean isCommerceUser() {
                return AVCommerceMediaServiceImpl.createICommerceMediaServicebyMonsterPlugin(false).isCommerceUser();
            }

            @Override // X.InterfaceC1346950l2w
            public final boolean LIZ() {
                if (!AVCommerceMediaServiceImpl.createICommerceMediaServicebyMonsterPlugin(false).shouldUseCommerceMusic() && !AVCommerceMediaServiceImpl.createICommerceMediaServicebyMonsterPlugin(false).isFromTCMUploadShootWay()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1346950l2w
            public final boolean isNotCommerceMusic(Music music) {
                return AVCommerceMediaServiceImpl.createICommerceMediaServicebyMonsterPlugin(false).isNotCommerceMusic(music);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC1234170i72 LIZ() {
        return (InterfaceC1234170i72) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC2260231DRy LIZIZ() {
        return (InterfaceC2260231DRy) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC2259521DPf LIZJ() {
        return (InterfaceC2259521DPf) this.LJIIIIZZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC2259851DQm LJ() {
        return (InterfaceC2259851DQm) this.LJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final C1DRX LJFF() {
        return (C1DRX) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC538980KyD LJI() {
        return (InterfaceC538980KyD) this.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final C1DRW LJIIIIZZ() {
        return (C1DRW) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final IMusicSettingConfig LJIIIZ() {
        return (IMusicSettingConfig) this.LJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final C1DQS LJIIJ() {
        return (C1DQS) this.LJ.getValue();
    }

    public static IMusicExternalService LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicExternalService.class, false);
        if (serviceFromMap != null) {
            return (IMusicExternalService) serviceFromMap;
        }
        return LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final C1DNM LIZLLL(final IMusicExternalService.SPKey spKey) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        if (IExternalService.Companion.getOrNull() == null) {
            return null;
        }
        if (this.LJII.get(spKey) == null) {
            this.LJII.put(spKey, new C1DNM(spKey) { // from class: X.1Azx
                public final SharedPreferences LIZ;

                @Override // X.C1DNM
                public final String get() {
                    String string = this.LIZ.getString("choose_music_cut_recommend_user_save", "null");
                    if (string == null) {
                        return "";
                    }
                    return string;
                }

                @Override // X.C1DNM
                public final void LIZ(String input) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    this.LIZ.edit().putString("choose_music_cut_recommend_user_save", input).apply();
                }

                @Override // X.C1DNM
                public final int get(String str) {
                    Intrinsics.checkNotNullParameter(str, "str");
                    return this.LIZ.getInt(str, 0);
                }

                {
                    if (C2179121A9z.LIZ[spKey.ordinal()] == 1) {
                        C2268221DjV.LIZ().getSpService().getClass();
                    }
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    C2268221DjV.LIZ().getSpService().getClass();
                    this.LIZ = KevaSpAopHook.getSharedPreferences(applicationLIZIZ, "guide", 0);
                }

                @Override // X.C1DNM
                public final void LIZIZ(String str, boolean z) {
                    Intrinsics.checkNotNullParameter(str, "str");
                    this.LIZ.edit().putBoolean(str, z).apply();
                }

                @Override // X.C1DNM
                public final void LIZJ(String str, int i) {
                    Intrinsics.checkNotNullParameter(str, "str");
                    this.LIZ.edit().putInt(str, i).apply();
                }

                @Override // X.C1DNM
                public final boolean get(String str, boolean z) {
                    Intrinsics.checkNotNullParameter(str, "str");
                    return this.LIZ.getBoolean(str, z);
                }
            });
        }
        return this.LJII.get(spKey);
    }
}
