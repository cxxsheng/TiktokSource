package com.ss.android.ugc.aweme.dsp;

import X.C2197621Asv;
import X.C2197711At4;
import X.C776960UTb;
import com.ss.android.ugc.aweme.apibean.DiversionMusicianDetailResponse;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.apibean.MusicChartDetailResponse;
import com.ss.android.ugc.aweme.apibean.ShareIdResponse;
import com.ss.android.ugc.aweme.apibean.StarAnchorInfoResponse;
import com.ss.android.ugc.aweme.apibean.UploadImageResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMCheckMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.util.CheckScene;
import com.ss.android.ugc.aweme.miniluna.util.MappingScene;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public interface IDspApiHelper {
    Observable LIZ(String str, long j);

    Observable<UploadImageResponse> LIZIZ(String str, List<? extends File> list);

    Observable<List<C776960UTb>> LIZJ(List<C2197711At4> list, CheckScene checkScene);

    Observable<NetMCheckMediaResponse> LIZLLL(List<NetMedia> list, CheckScene checkScene);

    Observable LJ(int i, int i2, String str);

    Observable LJFF(int i, String str, String str2, boolean z);

    Observable<MusicChartDetailResponse> LJI(C2197621Asv c2197621Asv, Boolean bool, int i);

    Observable<ShareIdResponse> LJII(String str);

    Observable<Map<Long, C2197711At4>> LJIIIIZZ(List<C2197711At4> list, MappingScene mappingScene);

    Observable<GuideUseLunaDialogInfoResponse> LJIIIZ(String str, String str2, String str3, int i, int i2, Function1<? super GuideUseLunaDialogInfoResponse, Unit> function1);

    Observable LJIIJ(int i, int i2, String str, String str2);

    Observable<DiversionMusicianDetailResponse> getArtistInfo(String str);

    Class<?> getNotificationActivityClass();

    Observable<StarAnchorInfoResponse> getStarAnchorInfo(String str);
}
