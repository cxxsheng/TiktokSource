package com.ss.android.ugc.aweme.music.network;

import X.C1234190i74;
import X.C731250SfY;
import X.InterfaceC1346950l2w;
import Y.AFunctionS479S0100000_48;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.abtest.MusicPanelPageSize;
import com.ss.android.ugc.aweme.music.network.api.MusicNetworkApi;
import com.ss.android.ugc.aweme.music.network.bean.MusicListRequestParams;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public final class MusicApiService {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(222));

    public static MusicNetworkApi LIZJ() {
        return (MusicNetworkApi) LIZ.getValue();
    }

    public static boolean LJFF() {
        InterfaceC1346950l2w interfaceC1346950l2wLJII = IMusicExternalServiceKt.LIZ().LJII();
        if (interfaceC1346950l2wLJII != null) {
            return interfaceC1346950l2wLJII.LIZ();
        }
        return false;
    }

    public static Observable LJI(int i, int i2, String str) {
        if (LJFF()) {
            return LIZJ().commerceMusicList(str, i, i2);
        }
        return LIZJ().musicList(str, i, i2, 0, Integer.valueOf(ShootModeConverter.LIZ(0)));
    }

    public static Observable LJIIIIZZ(int i, int i2, String str) {
        if (LJFF()) {
            return LIZJ().userCollectedMusicList(i, 20, "commerce", i2, str);
        }
        return LIZJ().userCollectedMusicList(i, 20, "", i2, str);
    }

    public static Observable LIZLLL(int i, int i2, String similarMusicId) {
        Intrinsics.checkNotNullParameter(similarMusicId, "similarMusicId");
        MusicNetworkApi musicNetworkApiLIZJ = LIZJ();
        MusicListRequestParams musicListRequestParams = new MusicListRequestParams();
        musicListRequestParams.cursor(i);
        musicListRequestParams.count(i2);
        musicListRequestParams.videoDuration(0L);
        musicListRequestParams.shootMode(0);
        musicListRequestParams.scene(0);
        musicListRequestParams.replaceMusicId(similarMusicId);
        Observable<R> map = musicNetworkApiLIZJ.getHotMusicList(musicListRequestParams).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).map(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(103), 21));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LIZIZ(int i, String str, Integer num, String str2, int i2) {
        if ((i2 & 32) != 0) {
            str = null;
        }
        if ((i2 & 64) != 0) {
            num = null;
        }
        if ((i2 & 128) != 0) {
            str2 = null;
        }
        if (LJFF()) {
            return LIZJ().commerceMusicList();
        }
        MusicListRequestParams musicListRequestParams = new MusicListRequestParams();
        musicListRequestParams.cursor(i);
        musicListRequestParams.count(20);
        musicListRequestParams.notDuplicate(false);
        musicListRequestParams.videoDuration(0);
        musicListRequestParams.shootMode(ShootModeConverter.LIZ(0));
        musicListRequestParams.contentType(str);
        musicListRequestParams.creationId(str2);
        if (num != null) {
            musicListRequestParams.channelId(num.intValue());
        }
        musicListRequestParams.scene(0);
        return LIZJ().getHotMusicList(musicListRequestParams);
    }

    public static Observable LJII(String str, String str2, long j, String str3, C731250SfY c731250SfY) {
        C1234190i74.LIZ.LJFF().LJJIJIIJI(StringExtKt.isNotNullOrEmpty(str), c731250SfY, null);
        Observable<R> map = LIZJ().getRecommendLyricMusicListFromAI(0, 50, "shoot_page", str, ProfileManager.VERSION, str2, "aweme_sticker", j, str3).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).map(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(105), 21));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LIZ(int i, int i2, int i3, Integer num, HashMap map, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        Integer intOrNull;
        MusicListRequestParams musicListRequestParams = new MusicListRequestParams();
        musicListRequestParams.cursor(i);
        musicListRequestParams.count(i2);
        musicListRequestParams.notDuplicate(z);
        musicListRequestParams.videoDuration(0L);
        musicListRequestParams.shootMode(0);
        String str5 = null;
        if (map != null) {
            str = (String) map.get("content_type");
        } else {
            str = null;
        }
        musicListRequestParams.contentType(str);
        if (map != null) {
            String str6 = (String) map.get("channel_id");
            if (str6 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str6)) != null) {
                musicListRequestParams.channelId(intOrNull.intValue());
            }
            str2 = (String) map.get("creation_id");
        } else {
            str2 = null;
        }
        musicListRequestParams.creationId(str2);
        musicListRequestParams.scene(i3);
        musicListRequestParams.panelSource(num);
        musicListRequestParams.musicAILabAb(ProfileManager.VERSION);
        if (map != null) {
            str3 = (String) map.get("lab_extra");
        } else {
            str3 = null;
        }
        musicListRequestParams.labExtras(str3);
        if (map != null) {
            str4 = (String) map.get("zip_uri");
        } else {
            str4 = null;
        }
        musicListRequestParams.zipUri(str4);
        if (map != null) {
            str5 = (String) map.get("recommend_extra");
        }
        musicListRequestParams.recommendExtra(str5);
        musicListRequestParams.panelSource(num);
        Observable<R> map2 = LIZJ().getHotMusicList(musicListRequestParams).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).map(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(102), 21));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    public static Observable LJ(int i, String str, String str2, HashMap map, String str3, long j, String str4, Integer num) {
        String str5;
        MusicNetworkApi musicNetworkApiLIZJ = LIZJ();
        int iIntValue = ((Number) MusicPanelPageSize.LIZ.getValue()).intValue();
        String str6 = null;
        if (map != null) {
            str5 = (String) map.get("content_type");
        } else {
            str5 = null;
        }
        if (map != null) {
            str6 = (String) map.get("recommend_extra");
        }
        Observable<R> map2 = musicNetworkApiLIZJ.getRecommendMusicListFromAI(i, iIntValue, "shoot_page", str, ProfileManager.VERSION, str2, str3, j, str4, str5, 100, num, str6).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).map(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(104), 21));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }
}
