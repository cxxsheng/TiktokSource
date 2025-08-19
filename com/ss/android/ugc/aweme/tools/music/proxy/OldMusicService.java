package com.ss.android.ugc.aweme.tools.music.proxy;

import X.AnonymousClass0153;
import X.C1344850kzY;
import X.C1AQJ;
import X.C1DNM;
import X.C1DQ2;
import X.C1DQG;
import X.C2199721AwJ;
import X.InterfaceC2199501Avx;
import Y.AConsumerS135S0100000_48;
import android.app.Dialog;
import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.music.ab.MusicPlayerRefactor;
import com.ss.android.ugc.aweme.music.api.MusicApi;
import com.ss.android.ugc.aweme.music.core.player.AsyncTTMusicPlayer;
import com.ss.android.ugc.aweme.music.core.player.MusicPlayerManager;
import com.ss.android.ugc.aweme.music.core.player.UniMusicPlayerBizScene;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.music.util.KevaUtils;
import com.ss.android.ugc.aweme.shortvideo.model.MusicList;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class OldMusicService implements IMusicService {
    public static volatile OldMusicService LIZJ;
    public Disposable LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(661));

    public static OldMusicService LJII() {
        if (LIZJ == null) {
            synchronized (OldMusicService.class) {
                if (LIZJ == null) {
                    LIZJ = new OldMusicService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final void LIZLLL() {
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final int LJI() {
        return AnonymousClass0153.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final void LJIILJJIL() {
        MusicPlayerManager musicPlayerManager = MusicPlayerManager.LIZ;
        MusicPlayerManager.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final void initService() {
        TTSettingDataManager.INSTANCE.registerTTSettingDataJSONObjectCallback(new TTSettingJSONObjectCallback() { // from class: X.0knJ
            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onSuccess(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2 = null;
                if (jSONObject != null) {
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("aweme_third_party_music_cover");
                    jSONObjectOptJSONObject2 = jSONObject.optJSONObject("aweme_third_party_music_icon");
                } else {
                    jSONObjectOptJSONObject = null;
                }
                if (jSONObjectOptJSONObject != null) {
                    try {
                        Gson gson = KevaUtils.LIZ;
                        C1337250knI.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), "third_music_cover_info", "music_sp");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mu.ut.PartnerMusicHelper$fetchThirdPartyMusicSetting$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        C399601aB.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                }
                if (jSONObjectOptJSONObject2 != null) {
                    try {
                        Gson gson2 = KevaUtils.LIZ;
                        C1337250knI.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2), "third_music_icon_info", "music_sp");
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.mu.ut.PartnerMusicHelper$fetchThirdPartyMusicSetting$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                        C399601aB.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    }
                }
            }
        });
    }

    public static IMusicService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicService.class, false);
        if (serviceFromMap != null) {
            return (IMusicService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final void LJFF() {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.Guide);
        if (c1dnmLIZLLL != null) {
            c1dnmLIZLLL.get("show_coupon_guide_dialog", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final void LJIIJJI() {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.Guide);
        if (c1dnmLIZLLL != null) {
            c1dnmLIZLLL.LIZIZ("show_upload_img_tip_dialog", false);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final void LJIIL() {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.Guide);
        if (c1dnmLIZLLL != null) {
            c1dnmLIZLLL.LIZJ("cold_start_times", c1dnmLIZLLL.get("cold_start_times") + 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final boolean LJIILL() {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.Guide);
        if (c1dnmLIZLLL == null) {
            return false;
        }
        return c1dnmLIZLLL.get("show_coupon_guide_dialog", false);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final boolean LJIILLIIL() {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.Guide);
        if (c1dnmLIZLLL == null) {
            return false;
        }
        return c1dnmLIZLLL.get("show_coupon_guide_pop", false);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final void LJIIZILJ() {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.Guide);
        if (c1dnmLIZLLL != null) {
            c1dnmLIZLLL.LIZIZ("show_coupon_guide_pop", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final boolean LJIJJ() {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.Guide);
        if (c1dnmLIZLLL != null) {
            return c1dnmLIZLLL.get("show_upload_img_tip_dialog", true);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final void LJIJJLI() {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.Guide);
        if (c1dnmLIZLLL != null) {
            c1dnmLIZLLL.LIZIZ("show_coupon_guide_dialog", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final boolean LJIL() {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.Guide);
        if (c1dnmLIZLLL == null) {
            return false;
        }
        return c1dnmLIZLLL.get("show_coupon_guide_dialog", false);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final InterfaceC2199501Avx LJIILIIL(C2199721AwJ downloadPlayView) {
        Intrinsics.checkNotNullParameter(downloadPlayView, "downloadPlayView");
        return new C1DQG(downloadPlayView);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final C1DQ2 LJIIIIZZ(String str) {
        if (MusicPlayerRefactor.LIZ(str)) {
            return new UniMusicPlayerBizScene(str);
        }
        return new AsyncTTMusicPlayer(str);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final Music LJ(String str) {
        String strTrim = str;
        try {
            MusicApi.MusicService musicServiceLIZ = MusicApi.LIZ();
            if (strTrim != null) {
                strTrim = strTrim.trim();
            }
            return musicServiceLIZ.queryMusicWithLyricType(strTrim, true, 10, 0, 1).get().getMusic();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.pro15.old8", "fetmubidandlyrty", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final void LJIJ(TextView textView, Music music) {
        C1344850kzY.LIZ(textView, music, false);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final MusicList LJIIJ(int i, String str) throws ExecutionException, InterruptedException {
        MusicList musicList;
        if (IMusicExternalServiceKt.LIZ().LJII() != null && IMusicExternalServiceKt.LIZ().LJII().LIZ()) {
            musicList = MusicApi.LIZ().fetchCommerceStickPointMusicList(0, 20, i, str).get();
        } else {
            musicList = MusicApi.LIZ().fetchStickPointMusicList(0, 20, i, str).get();
        }
        Intrinsics.checkNotNullExpressionValue(musicList, "fetchStickPointMusicList(...)");
        return musicList;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final boolean LIZ(MusicModel musicModel, Context context, boolean z) {
        return MusicAbilityServiceImpl.LJ().LIZ(musicModel, context, z);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final boolean LIZIZ(MusicModel musicModel, Context context, boolean z, boolean z2) {
        return MusicAbilityServiceImpl.LJ().LIZIZ(musicModel, context, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicService
    public final void LJIJI(String str, int i, boolean z, Dialog dialog, C1AQJ c1aqj) {
        IMusicServiceV2 iMusicServiceV2 = (IMusicServiceV2) this.LIZIZ.getValue();
        if (str == null) {
            str = "";
        }
        this.LIZ = iMusicServiceV2.fetchMusicDetailWithDownload(str, i, z, dialog).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS896S0100000_12(c1aqj, 1079), 106), new AConsumerS135S0100000_48((Function1) new ALambdaS896S0100000_12(c1aqj, 1080), 106));
    }
}
