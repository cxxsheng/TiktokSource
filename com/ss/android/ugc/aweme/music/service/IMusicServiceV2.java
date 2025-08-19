package com.ss.android.ugc.aweme.music.service;

import X.C1DQ2;
import X.C1DQL;
import X.C1DQU;
import X.C1DR5;
import X.C2259781DQf;
import X.C2259981DQz;
import X.InterfaceC20148213ll;
import X.InterfaceC2199901Awb;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.aimusic.IRecentMusicManager;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.ui.DoubleBallLoadingDialog;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.Pair;

/* loaded from: classes44.dex */
public interface IMusicServiceV2 {
    String LIZ(UrlModel urlModel, String str);

    Observable LIZIZ(int i, int i2, int i3, Integer num, HashMap map, boolean z);

    void LJFF();

    void LJII();

    C1DQ2 LJIIIIZZ(String str);

    String LJIIJJI();

    void LJIIL(String str);

    void LJIILIIL(String str);

    InterfaceC2199901Awb LJIILJJIL();

    ICollectMusicManager LJIILL();

    void LJIILLIIL(String str, UrlModel urlModel, C2259981DQz c2259981DQz);

    Observable<C2259781DQf> LJIIZILJ(int i, int i2, boolean z, HashMap<String, String> map, Integer num);

    Observable LJIJ(int i, int i2, String str);

    DoubleBallLoadingDialog LJIJI(Context context);

    IRecentMusicManager LJIJJ();

    C1DR5 LJIJJLI();

    C1DQL LJIL(C1DQU c1dqu);

    void LJJ();

    String LJJI(long j);

    ChooseMusicService LJJIFFI();

    void LJJII(MusicBuzModel musicBuzModel, boolean z, InterfaceC20148213ll interfaceC20148213ll);

    IAIChooseMusicManager LJJIII();

    void LJJIIJ();

    CollectedMusicList LJJIIJZLJL(int i, int i2, String str, String str2);

    Observable<Pair<MusicBuzModel, String>> fetchMusicDetailWithDownload(String str, int i, boolean z, Dialog dialog);

    Observable queryMusicById(String str);
}
