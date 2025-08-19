package com.ss.android.ugc.aweme.music.collect;

import X.C538950KyA;
import X.InterfaceC497690JWy;
import X.InterfaceC538890Ky4;
import X.InterfaceC538910Ky6;
import X.InterfaceC538920Ky7;
import X.InterfaceC538990KyE;
import Y.AConsumerS99S0100000_12;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.collect.CollectMusicManager;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.music.network.MusicApiService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS10S1210000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class CollectMusicManager implements ICollectMusicManager {
    public static volatile CollectMusicManager LJIIIZ;
    public InterfaceC538890Ky4 LIZIZ;
    public boolean LJ;
    public int LJFF;
    public String LJI;
    public boolean LJII;
    public final int LIZ = 401;
    public List<MusicBuzModel> LIZJ = new ArrayList();
    public final ArrayList<InterfaceC538920Ky7> LIZLLL = new ArrayList<>();
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(386));

    public static CollectMusicManager LIZ() {
        if (LJIIIZ == null) {
            synchronized (CollectMusicManager.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new CollectMusicManager();
                }
            }
        }
        return LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager
    public final void LJIILJJIL() {
        this.LIZIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager
    public final void LJI() {
        if (!this.LJ) {
            LJII();
            return;
        }
        InterfaceC538890Ky4 interfaceC538890Ky4 = this.LIZIZ;
        if (interfaceC538890Ky4 != null) {
            interfaceC538890Ky4.s();
        }
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager
    public final void LJIIIZ() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new CollectMusicManager$loadMoreCollectMusic$1(this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager
    public final void LJII() {
        this.LJ = true;
        this.LJFF = 0;
        this.LJI = "0";
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new CollectMusicManager$initCollectMusicList$1(this, null), 3, null);
    }

    public CollectMusicManager() {
        IMusicExternalServiceKt.LIZ().LJI().LIZ(new InterfaceC538990KyE() { // from class: X.0Ky5
            @Override // X.InterfaceC538990KyE
            public final void LLJLLL(int i) {
                CollectMusicManager collectMusicManager = this.LIZ;
                if (i == 1 || i == 2) {
                    collectMusicManager.getClass();
                    CollectMusicManager.LIZIZ();
                }
                collectMusicManager.getClass();
            }
        });
    }

    public static CollectedMusicList LIZIZ() {
        String string = C538950KyA.LIZIZ.LIZ.getString("collect_music_list", "");
        if (string != null && string.length() != 0) {
            try {
                return (CollectedMusicList) new Gson().fromJson(string, CollectedMusicList.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.col.col59", "gcol1muca", "java/lang/Exception", ProfileManager.VERSION);
                SharedPreferences.Editor editorEdit = C538950KyA.LIZIZ.LIZ.edit();
                editorEdit.remove("collect_music_list");
                editorEdit.apply();
                return null;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager
    public final void LJIIJ(InterfaceC538890Ky4 interfaceC538890Ky4) {
        this.LIZIZ = interfaceC538890Ky4;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager
    public final void LJIIJJI(InterfaceC538920Ky7 interfaceC538920Ky7) {
        if (interfaceC538920Ky7 != null) {
            this.LIZLLL.remove(interfaceC538920Ky7);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager
    public final void LJIIL(InterfaceC538920Ky7 interfaceC538920Ky7) {
        if (interfaceC538920Ky7 != null) {
            this.LIZLLL.add(interfaceC538920Ky7);
        }
    }

    public final Observable LIZJ(int i, int i2, String str) {
        Lazy lazy = MusicApiService.LIZ;
        if (!((InterfaceC497690JWy) this.LJIIIIZZ.getValue()).isTeenModeOn()) {
            str = null;
        }
        Observable observableSubscribeOn = MusicApiService.LJIIIIZZ(i, i2, str).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager
    public final void LJIILIIL(String musicId, int i, InterfaceC538910Ky6 interfaceC538910Ky6) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        Lazy lazy = MusicApiService.LIZ;
        Observable<BaseResponse> observableSubscribeOn = MusicApiService.LIZJ().collectMusic(musicId, i).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS10S1210000_12(this, interfaceC538910Ky6, z, musicId, 4), 71), new AConsumerS99S0100000_12((Function1) new ALambdaS82S0110000_12(interfaceC538910Ky6, z, 16), 71));
    }
}
