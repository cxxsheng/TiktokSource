package com.ss.android.ugc.aweme.tools.music;

import X.C0GX3;
import X.C0RQL;
import X.C0RQN;
import X.C0SGR;
import X.C1346820l2j;
import X.C1369780ldl;
import X.C1369790ldm;
import X.C1745370vPY;
import X.C1AOC;
import X.C1AOE;
import X.C1AOH;
import X.C1AOI;
import X.C1AQI;
import X.C1DR2;
import X.C1DR3;
import X.C1DR4;
import X.C1DR9;
import X.C1DRD;
import X.C1DWK;
import X.C1DWL;
import X.C1DWM;
import X.C1DWP;
import X.C1G59;
import X.C2182291AMe;
import X.C2199891Awa;
import X.C2259771DQe;
import X.C2259961DQx;
import X.C2259971DQy;
import X.C2260181DRt;
import X.C2260271DSc;
import X.C423120Gbj;
import X.C432510Gqs;
import X.C467290IEa;
import X.C467330IEe;
import X.C701690RXo;
import X.C721060SAb;
import X.C752420TWr;
import X.InterfaceC1347030l34;
import X.InterfaceC20148213ll;
import X.InterfaceC467300IEb;
import X.InterfaceC500550JdK;
import X.InterfaceC538890Ky4;
import X.InterfaceC679930Qey;
import Y.AActionS575S0100000_9;
import Y.ACListenerS552S0100000_28;
import Y.ACallableS1S1101000_27;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS479S0100000_48;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.choosemusic.KtvMusicService;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicLyricRequest;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.music.network.model.UploadSettingConfig;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.ChooseMusicService;
import com.ss.android.ugc.aweme.music.service.IKtvMusicService;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.MusicList;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.music.music.MusicItemViewHolder;
import com.ss.android.ugc.aweme.tools.music.proxy.CollectMusicItemAdapterProxy;
import com.ss.android.ugc.aweme.tools.music.proxy.OldMusicService;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.gamora.editor.music.MusicApi;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class MusicServiceImpl implements C1AOH {
    public final C2199891Awa LIZ = new C2199891Awa();
    public final IMusicServiceV2 LIZIZ;
    public final Lazy LIZJ;
    public String LIZLLL;
    public final C1DR2 LJ;
    public boolean LJFF;
    public boolean LJI;

    @Override // X.C0RQS
    public final void LJIILLIIL() {
    }

    @Override // X.C1AOH
    public final void LJIJI() {
    }

    @Override // X.C0RQS
    public final boolean LJIL() {
        return this.LJFF;
    }

    @Override // X.C1AOH
    public final String LJJIJ() {
        return this.LIZLLL;
    }

    @Override // X.C1AOH
    public final C2199891Awa LJJJJJL() {
        return this.LIZ;
    }

    @Override // X.C0RQS
    public final boolean LJJJLL() {
        return this.LJI;
    }

    @Override // X.C0RQS
    public final void LIZLLL() {
        OldMusicService.LIZJ().LIZLLL();
    }

    @Override // X.C1AOH
    public final String LJIIJJI() {
        return this.LIZIZ.LJIIJJI();
    }

    @Override // X.C1AOH
    public final void LJJJJZ() {
        this.LIZIZ.LJII();
    }

    @Override // X.C1AOH
    public final void LJI() {
        this.LIZIZ.LJIILL().LJI();
    }

    @Override // X.C0RQS
    public final String LJII() {
        String strLJII = this.LJ.LJII();
        Intrinsics.checkNotNullExpressionValue(strLJII, "getDownloadDir(...)");
        return strLJII;
    }

    @Override // X.C1AOH
    public final void LJIIIZ() {
        this.LIZIZ.LJIILL().LJIIIZ();
    }

    @Override // X.C0RQS
    public final long LJJJIL() {
        UploadSettingConfig uploadSettingConfig = this.LIZIZ.LJJIII().getUploadSettingConfig();
        if (uploadSettingConfig != null) {
            return uploadSettingConfig.f11377m;
        }
        return 0L;
    }

    @Override // X.C1AOH
    public final File getLrcExternalCacheDir() {
        File file = new File(FileHelper.getCacheDir(FileHelper.LJ()), "lrc");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public MusicServiceImpl() {
        IMusicServiceV2 iMusicServiceV2LIZJ = MusicServiceV2Impl.LIZJ();
        Intrinsics.checkNotNullExpressionValue(iMusicServiceV2LIZJ, "getService(...)");
        this.LIZIZ = iMusicServiceV2LIZJ;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(723));
        this.LJ = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMusicService();
    }

    @Override // X.C1AOH
    public final void LJIILIIL(String str) {
        this.LIZLLL = str;
    }

    @Override // X.C0RQS
    public final void LJIJ(boolean z) {
        this.LJI = z;
    }

    @Override // X.C0RQS
    public final void LJJIIZI(boolean z) {
        this.LJFF = z;
    }

    @Override // X.C1AOH
    public final UrlModel LIZIZ(Object obj) {
        return this.LJ.LIZIZ(obj);
    }

    @Override // X.C1AOH
    public final boolean LIZJ(int i) {
        return this.LJ.LIZJ(i);
    }

    @Override // X.C1AOH
    public final void LJJIZ(String str) {
        MusicServiceV2Impl.LIZJ().LJIIL(str);
    }

    @Override // X.C1AOH
    public final void LJJJJIZL(String str) {
        MusicServiceV2Impl.LIZJ().LJIILIIL(str);
    }

    @Override // X.C0RQS
    public final String LJFF(String str) {
        String strLJFF = this.LJ.LJFF(str);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getRhythmMusicFilePath(...)");
        return strLJFF;
    }

    @Override // X.C0RQS
    public final MusicModel LJIIL(AVMusic aVMusic) {
        if (aVMusic == null) {
            return null;
        }
        return C1DWP.LIZ(aVMusic);
    }

    @Override // X.C0RQS
    public final AVMusic LJJII(MusicModel musicModel) {
        if (musicModel == null) {
            return null;
        }
        return new C1DWM().apply(musicModel);
    }

    @Override // X.C1AOH
    public final AVMusic LJJIIJZLJL(MusicModel musicModel) {
        return new C1DWM().apply(musicModel);
    }

    @Override // X.C1AOH
    public final CollectMusicItemAdapterProxy LJJJ(C1AOE onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        return new CollectMusicItemAdapterProxy(onItemClickListener);
    }

    @Override // X.C0RQS
    public final int LJJJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return C721060SAb.LIZIZ(str, null);
    }

    @Override // X.C1AOH
    public final AVChallenge tranformMusicModelToChallenge(Challenge challenge) {
        if (challenge != null) {
            return new C1346820l2j().apply(challenge);
        }
        return null;
    }

    @Override // X.C1AOH
    public final AVMusic LJ(String str) {
        MusicModel musicModelConvertToMusicModel;
        C1DWM c1dwm = new C1DWM();
        Music musicLJ = OldMusicService.LIZJ().LJ(str);
        if (musicLJ != null) {
            musicModelConvertToMusicModel = musicLJ.convertToMusicModel();
        } else {
            musicModelConvertToMusicModel = null;
        }
        return c1dwm.apply(musicModelConvertToMusicModel);
    }

    @Override // X.C0RQS
    public final String LJIJJLI(AVMusic musicModel) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        return MusicServiceV2Impl.LIZJ().LIZ(musicModel.playUrl, musicModel.getMusicId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1DR8] */
    @Override // X.C1AOH
    public final C1DR3 LJJ(final C701690RXo c701690RXo) {
        ?? r1 = new C1DR9() { // from class: X.1DR8
            @Override // X.C1DR9
            public final MusicBuzModel getCurMusic() {
                AVMusic curMusic;
                C1DRB c1drb = c701690RXo;
                if (c1drb != null && (curMusic = c1drb.getCurMusic()) != null) {
                    return C1DWK.LIZIZ(curMusic);
                }
                return null;
            }

            @Override // X.C1DR9
            public final void LIZ(MusicBuzModel musicBuzModel) {
                if (musicBuzModel != null) {
                    C1DRB c1drb = c701690RXo;
                    if (c1drb != null) {
                        c1drb.LIZ(C1DWK.LIZ(musicBuzModel));
                    }
                    Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
                    MusicRecommendControl.LIZLLL(MusicRecommendControl.MusicSource.SLIDE_SHOW, C1DWK.LIZ(musicBuzModel), null);
                }
            }
        };
        this.LIZIZ.LJIJJLI().LIZIZ(r1);
        return new C1DR3(this, r1);
    }

    @Override // X.C1AOH
    public final void LJJIIJ(final C1AOC callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LJIILL().LJIIJ(new InterfaceC538890Ky4() { // from class: X.1AQ3
            @Override // X.InterfaceC538890Ky4
            public final void q() {
                callback.q();
            }

            @Override // X.InterfaceC538890Ky4
            public final void r() {
                callback.r();
            }

            @Override // X.InterfaceC538890Ky4
            public final void s() {
                callback.s();
            }

            @Override // X.InterfaceC538890Ky4
            public final void onRefreshResult(List<MusicBuzModel> musicList, boolean z) {
                Intrinsics.checkNotNullParameter(musicList, "musicList");
                C1AQ2 c1aq2 = callback;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(musicList, 10));
                Iterator<T> it = musicList.iterator();
                while (it.hasNext()) {
                    arrayList.add(C1DWK.LIZ((MusicBuzModel) it.next()));
                }
                c1aq2.onRefreshResult(arrayList, z);
            }
        });
    }

    @Override // X.C1AOH
    public final MusicWaveBean LJJIJIIJIL(AVMusicWaveBean aVMusicWaveBean) {
        if (aVMusicWaveBean == null) {
            return null;
        }
        MusicWaveBean musicWaveBean = new MusicWaveBean();
        musicWaveBean.setMusicWavePointArray(aVMusicWaveBean.getMusicWavePointArray());
        return musicWaveBean;
    }

    @Override // X.C0RQS
    public final Observable queryMusicById(final String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.music.MusicServiceImpl.queryMusicById.1
            public final /* synthetic */ int LIZJ = 0;
            public final /* synthetic */ int LIZLLL = 0;

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<AVMusic> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                MusicServiceImpl.this.LIZIZ.LJIJ(this.LIZJ, this.LIZLLL, musicId).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 1009), 95), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 1010), 95), new AActionS575S0100000_9(emitter, 10));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.C1AOH
    public final Observable LJJI(String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Observable<R> observableFlatMap = this.LIZIZ.fetchMusicDetailWithDownload(musicId, 0, false, null).flatMap(new AFunctionS479S0100000_48((Function1) AFLambdaS362S0000000_9.get$arr$(562), 33));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    @Override // X.C1AOH
    public final AVMusicWaveBean LJJJJI(Serializable serializable) {
        if (serializable == null) {
            return null;
        }
        if (serializable instanceof MusicWaveBean) {
            AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
            float[] musicWavePointArray = ((MusicWaveBean) serializable).getMusicWavePointArray();
            if (musicWavePointArray == null) {
                musicWavePointArray = new float[0];
            }
            aVMusicWaveBean.setMusicWavePointArray(musicWavePointArray);
            return aVMusicWaveBean;
        }
        if (!(serializable instanceof AVMusicWaveBean)) {
            return null;
        }
        return (AVMusicWaveBean) serializable;
    }

    @Override // X.C0RQS
    public final boolean LJJJJLI(AVMusic music) {
        boolean z;
        Intrinsics.checkNotNullParameter(music, "music");
        UrlModel urlModel = music.playUrl;
        if (urlModel != null && !TextUtils.isEmpty(urlModel.getUri()) && !CollectionUtils.isEmpty(music.playUrl.getUrlList()) && music.musicStatus != 0) {
            z = true;
        } else {
            z = false;
        }
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("music (id = ");
        sb.append(music.getMusicId());
        sb.append(") is valid = ");
        sb.append(z);
        C1G59.LIZLLL(c432510Gqs, "music-invalid", StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.C0RQS
    public final String LIZ(UrlModel urlModel, String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        return MusicServiceV2Impl.LIZJ().LIZ(urlModel, musicId);
    }

    @Override // X.C0RQS
    public final int LJJJJZI(AVMusic aVMusic, String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return C721060SAb.LIZ(aVMusic, str);
    }

    @Override // X.C0RQS
    public final boolean LJJJJJ(AVMusic musicModel, Context ameActivity) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(ameActivity, "ameActivity");
        return MusicAbilityServiceImpl.LJ().LIZLLL(C1DWK.LIZIZ(musicModel), ameActivity, false);
    }

    @Override // X.C1AOH
    public final List<AVMusic> LJIIJ(int i, String str) {
        MusicList musicListLJIIJ;
        IMusicService iMusicServiceLIZJ = OldMusicService.LIZJ();
        ArrayList arrayList = null;
        if (iMusicServiceLIZJ == null || (musicListLJIIJ = iMusicServiceLIZJ.LJIIJ(i, str)) == null || CollectionUtils.isEmpty(musicListLJIIJ.getMusicList())) {
            return null;
        }
        List<Music> musicList = musicListLJIIJ.getMusicList();
        if (musicList != null) {
            arrayList = new ArrayList();
            for (Music music : musicList) {
                if (music != null) {
                    arrayList.add(music.convertToMusicModel());
                }
            }
        }
        return C1DWP.LIZIZ(arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ldm] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0ldm] */
    @Override // X.C1AOH
    public final C1369790ldm LJIJJ(List list, final C2182291AMe itemListener) {
        Intrinsics.checkNotNullParameter(itemListener, "itemListener");
        final RecommendForChooseMusic recommendForChooseMusicLIZ = MusicRecommendControl.LIZ(4, false);
        if (CollectionUtils.isEmpty(list)) {
            final ArrayList arrayList = new ArrayList();
            return new C1369780ldl(arrayList, recommendForChooseMusicLIZ, itemListener) { // from class: X.0ldm
                public List<MusicModel> k;

                @Override // X.AbstractC2182261AMb
                public final void LLLLLJIL(List<AVMusic> list2) {
                    if (C676810QZw.LIZ(list2) || !C676810QZw.LIZ(this.k)) {
                        return;
                    }
                    Intrinsics.checkNotNull(list2);
                    for (AVMusic aVMusic : list2) {
                        List<MusicModel> list3 = this.k;
                        Intrinsics.checkNotNull(list3);
                        list3.add(C1DWP.LIZ(aVMusic));
                    }
                    notifyDataSetChanged();
                }

                @Override // X.AbstractC2182261AMb
                public final void LLLLIL(int i, AVMusic aVMusic) {
                    if (C676810QZw.LIZ(this.k)) {
                        this.k = new ArrayList();
                    }
                    if (aVMusic == null) {
                        return;
                    }
                    List<MusicModel> list2 = this.k;
                    Intrinsics.checkNotNull(list2);
                    list2.add(i, C1DWP.LIZ(aVMusic));
                    notifyDataSetChanged();
                }

                @Override // X.C1369780ldl, androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (i == 0) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02ac, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C1367390lZu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02aa, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new MusicItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this) { // from class: X.0ldj
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                        }

                        @Override // com.ss.android.ugc.aweme.tools.music.music.MusicItemViewHolder
                        public final void h2(MusicModel musicModel, boolean z, boolean z2, RecommendForChooseMusic recommendForChooseMusic) {
                            super.h2(musicModel, z, false, recommendForChooseMusic);
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(arrayList, recommendForChooseMusicLIZ, itemListener);
                    Intrinsics.checkNotNullParameter(itemListener, "onItemClickListener");
                    this.k = arrayList;
                }
            };
        }
        final ArrayList arrayList2 = new ArrayList();
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(C1DWP.LIZ((AVMusic) it.next()));
        }
        return new C1369780ldl(arrayList2, recommendForChooseMusicLIZ, itemListener) { // from class: X.0ldm
            public List<MusicModel> k;

            @Override // X.AbstractC2182261AMb
            public final void LLLLLJIL(List<AVMusic> list2) {
                if (C676810QZw.LIZ(list2) || !C676810QZw.LIZ(this.k)) {
                    return;
                }
                Intrinsics.checkNotNull(list2);
                for (AVMusic aVMusic : list2) {
                    List<MusicModel> list3 = this.k;
                    Intrinsics.checkNotNull(list3);
                    list3.add(C1DWP.LIZ(aVMusic));
                }
                notifyDataSetChanged();
            }

            @Override // X.AbstractC2182261AMb
            public final void LLLLIL(int i, AVMusic aVMusic) {
                if (C676810QZw.LIZ(this.k)) {
                    this.k = new ArrayList();
                }
                if (aVMusic == null) {
                    return;
                }
                List<MusicModel> list2 = this.k;
                Intrinsics.checkNotNull(list2);
                list2.add(i, C1DWP.LIZ(aVMusic));
                notifyDataSetChanged();
            }

            @Override // X.C1369780ldl, androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i == 0) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02ac, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1367390lZu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02aa, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new MusicItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this) { // from class: X.0ldj
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.tools.music.music.MusicItemViewHolder
                    public final void h2(MusicModel musicModel, boolean z, boolean z2, RecommendForChooseMusic recommendForChooseMusic) {
                        super.h2(musicModel, z, false, recommendForChooseMusic);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(arrayList2, recommendForChooseMusicLIZ, itemListener);
                Intrinsics.checkNotNullParameter(itemListener, "onItemClickListener");
                this.k = arrayList2;
            }
        };
    }

    public final Object LJJL(String str, Continuation<? super Boolean> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (str != null && str.length() != 0) {
            queryMusicById(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, (MusicServiceImpl) safeContinuation, (Continuation<? super Boolean>) 258), 95), new AConsumerS97S0100000_9((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$isMusicValid$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Continuation<Boolean> continuation2 = safeContinuation;
                    Boolean bool = Boolean.TRUE;
                    Result.m1866constructorimpl(bool);
                    continuation2.resumeWith(bool);
                    return Unit.INSTANCE;
                }
            }, 95));
        } else {
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            Result.m1866constructorimpl(boolBoxBoolean);
            safeContinuation.resumeWith(boolBoxBoolean);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Object LJJLI(String str, Continuation<? super Boolean> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            ((MusicApi) this.LIZJ.getValue()).doGet(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new Function1<TypedInput, Unit>() { // from class: com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$urlDetect$2$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TypedInput typedInput) {
                    Continuation<Boolean> continuation2 = safeContinuation;
                    Boolean bool = Boolean.TRUE;
                    Result.m1866constructorimpl(bool);
                    continuation2.resumeWith(bool);
                    return Unit.INSTANCE;
                }
            }, 95), new AConsumerS97S0100000_9((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.music.MusicServiceImpl$urlDetect$2$disposable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Continuation<Boolean> continuation2 = safeContinuation;
                    Boolean bool = Boolean.FALSE;
                    Result.m1866constructorimpl(bool);
                    continuation2.resumeWith(bool);
                    return Unit.INSTANCE;
                }
            }, 95));
        } else {
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            Result.m1866constructorimpl(boolBoxBoolean);
            safeContinuation.resumeWith(boolBoxBoolean);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // X.C0RQS
    public final void LJIIIIZZ(String musicId, InterfaceC1347030l34 listener, Integer num) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJ.LJIIIIZZ(musicId, listener, num);
    }

    @Override // X.C1AOH
    public final void LJIILJJIL(Context context, C2259961DQx request, C752420TWr listener) {
        IKtvMusicService iKtvMusicServiceLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2259971DQy c2259971DQy = new C2259971DQy(request.LIZ, request.LIZIZ, request.LIZJ, request.LIZLLL, request.LJ, request.LJFF, false, request.LJI, request.LJII);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IKtvMusicService.class, false);
        if (serviceFromMap != null) {
            iKtvMusicServiceLIZIZ = (IKtvMusicService) serviceFromMap;
        } else {
            iKtvMusicServiceLIZIZ = KtvMusicService.LIZIZ();
        }
        iKtvMusicServiceLIZIZ.LIZ(context, c2259971DQy, new C2260181DRt(listener));
    }

    @Override // X.C1AOH
    public final Observable<List<AVMusic>> LJIILL(HashMap<String, String> map, boolean z, Integer num) {
        Observable map2 = this.LIZIZ.LJIIZILJ(0, 10, z, map, num).map(new AFunctionS479S0100000_48((Function1) AFLambdaS405S0000000_46.get$arr$(273), 33));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    @Override // X.C1AOH
    public final Observable<List<AVMusic>> LJJJJL(int i, HashMap<String, String> map, Integer num) {
        Observable<List<AVMusic>> map2 = this.LIZIZ.LIZIZ(0, 10, i, num, map, false).map(new AFunctionS479S0100000_48((Function1) AFLambdaS405S0000000_46.get$arr$(274), 33));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    @Override // X.C0RQS
    public final void LJJJZ(Context context, final MusicModel musicModel, final C0RQN listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMusicServiceV2 iMusicServiceV2LIZJ = MusicServiceV2Impl.LIZJ();
        C2259771DQe c2259771DQe = MusicBuzModel.Companion;
        Music music = musicModel.getMusic();
        Intrinsics.checkNotNullExpressionValue(music, "getMusic(...)");
        c2259771DQe.getClass();
        iMusicServiceV2LIZJ.LJJII(C2259771DQe.LIZ(music), false, new InterfaceC20148213ll() { // from class: X.1DR1
            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
            }

            @Override // X.InterfaceC20148213ll
            public final void onStart() {
                listener.onStart();
                AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMusicService().LIZLLL(musicModel.getMusicId()).LIZ();
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i) {
                listener.onProgress(i);
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                listener.LIZIZ(Integer.valueOf(error.getErrorCode()), error.getErrorMsg());
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                listener.LIZ(musicFile, musicWaveBean);
            }
        });
    }

    @Override // X.C1AOH
    public final void LJIIZILJ(VideoPublishEditModel model, Function2<? super Boolean, ? super String, Unit> clearMusic, Function1<? super String, Unit> onMusicInvalid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(clearMusic, "clearMusic");
        Intrinsics.checkNotNullParameter(onMusicInvalid, "onMusicInvalid");
        if (!model.fromDraft()) {
            return;
        }
        AVMusic aVMusic = model.music;
        if (aVMusic != null && aVMusic.musicType == MusicModel.MusicType.LOCAL.ordinal()) {
            return;
        }
        AdvanceEditorModel advanceEditorModel = model.getAdvanceEditorModel();
        List<Music> musicList = null;
        if (advanceEditorModel != null && advanceEditorModel.getMusicList() != null) {
            AdvanceEditorModel advanceEditorModel2 = model.getAdvanceEditorModel();
            if (advanceEditorModel2 != null) {
                musicList = advanceEditorModel2.getMusicList();
            }
            Intrinsics.checkNotNull(musicList);
            if (!musicList.isEmpty()) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MusicServiceImpl$checkMusicCopyright$1(model, this, clearMusic, onMusicInvalid, null), 3, null);
                return;
            }
        }
        if (model.musicId == null || model.getMusicPath() == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MusicServiceImpl$checkMusicCopyright$2(this, model, clearMusic, onMusicInvalid, null), 3, null);
    }

    @Override // X.C1AOH
    public final void LJJJJ(final String lrcUrl, int i, final C1AOI callback) {
        Intrinsics.checkNotNullParameter(lrcUrl, "lrcUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C467290IEa.LIZJ == null) {
            synchronized (C467290IEa.class) {
                if (C467290IEa.LIZJ == null) {
                    C467290IEa.LIZJ = new C467290IEa();
                }
            }
        }
        final C467290IEa c467290IEa = C467290IEa.LIZJ;
        InterfaceC467300IEb interfaceC467300IEb = new InterfaceC467300IEb() { // from class: X.1AOJ
            @Override // X.InterfaceC467300IEb
            public final void LIZ(int i2, JSONArray jSONArray, String str) {
                callback.LIZ(i2, jSONArray);
            }
        };
        c467290IEa.getClass();
        if (!TextUtils.isEmpty(lrcUrl)) {
            final SoftReference softReference = new SoftReference(interfaceC467300IEb);
            Task.callInBackground(new ACallableS1S1101000_27(c467290IEa, lrcUrl, i, 0)).continueWithTask(new bolts.Continuation<C467330IEe, Task<Void>>() { // from class: X.0IEd
                @Override // bolts.Continuation
                public final Task<Void> then(Task<C467330IEe> task) throws JSONException {
                    JSONArray jSONArray;
                    SoftReference softReference2 = softReference;
                    if (softReference2 != null && softReference2.get() != null) {
                        InterfaceC467300IEb interfaceC467300IEb2 = (InterfaceC467300IEb) softReference.get();
                        int i2 = task.getResult().LIZ;
                        String str = lrcUrl;
                        C467290IEa c467290IEa2 = c467290IEa;
                        List<C467310IEc> list = task.getResult().LIZIZ;
                        c467290IEa2.getClass();
                        if (list != null) {
                            jSONArray = new JSONArray();
                            for (int i3 = 0; i3 < list.size(); i3++) {
                                C467310IEc c467310IEc = list.get(i3);
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("text", c467310IEc.LIZ());
                                    jSONObject.put("timeId", String.valueOf(c467310IEc.LIZIZ()));
                                    jSONArray.put(jSONObject);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.lr.lrc", "gjsonar", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                            interfaceC467300IEb2.LIZ(i2, jSONArray, str);
                        } else {
                            jSONArray = null;
                            interfaceC467300IEb2.LIZ(i2, jSONArray, str);
                        }
                    }
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // X.C0RQS
    public final void LJJIIZ(Activity activity, boolean z, Function0<Unit> clickChange) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clickChange, "clickChange");
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showChangeMusicDialogIfInvalid: isMusicChangable = ");
        sb.append(z);
        C1G59.LIZLLL(c432510Gqs, "music-invalid", StringBuilderCache.release(sb));
        if (z) {
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = activity.getString(R.string.__res_0x7f11218b);
            c1drd.LIZ.LIZ = activity.getString(R.string.__res_0x7f112188);
            c1drd.LIZ(activity.getString(R.string.__res_0x7f112189), null);
            c1drd.LIZIZ(activity.getString(R.string.__res_0x7f11218a), new ACListenerS552S0100000_28(clickChange, 26));
            CreativeStyleDialogFactory.LIZ(activity, 1416, c1drd).show();
            return;
        }
        C1DRD c1drd2 = new C1DRD();
        c1drd2.LIZ.LIZIZ = activity.getString(R.string.__res_0x7f112192);
        c1drd2.LIZ.LIZ = activity.getString(R.string.__res_0x7f112190);
        c1drd2.LIZ(activity.getString(R.string.__res_0x7f112191), null);
        CreativeStyleDialogFactory.LIZ(activity, 1416, c1drd2).show();
    }

    @Override // X.C1AOH
    public final void LJJIFFI(FragmentActivity fragmentActivity, AVChooseMusicRequest requestBean, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        this.LIZIZ.LJJIFFI().LIZJ(fragmentActivity, C0SGR.LIZ(requestBean), new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 492), function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1DQz] */
    @Override // X.C0RQS
    public final void LJJJJLL(Context context, String musicId, UrlModel url, final C0RQL c0rql) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(url, "url");
        MusicServiceV2Impl.LIZJ().LJIILLIIL(musicId, url, new InterfaceC20148213ll() { // from class: X.1DQz
            @Override // X.InterfaceC20148213ll
            public final void onStart() {
                C1DR4 c1dr4 = c0rql;
                if (c1dr4 != null) {
                    c1dr4.onStart();
                }
            }

            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
                C1DR4 c1dr4 = c0rql;
                if (c1dr4 != null) {
                    c1dr4.LIZIZ(-1, "");
                }
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i) {
                C1DR4 c1dr4 = c0rql;
                if (c1dr4 != null) {
                    c1dr4.onProgress(i);
                }
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C1DR4 c1dr4 = c0rql;
                if (c1dr4 != null) {
                    c1dr4.LIZIZ(Integer.valueOf(error.getErrorCode()), error.getErrorMsg());
                }
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                C1DR4 c1dr4 = c0rql;
                if (c1dr4 != null) {
                    c1dr4.LIZ(musicFile, null);
                }
            }
        });
    }

    @Override // X.C1AOH
    public final void LJJIII(CreationData data, Function2<? super Boolean, ? super String, Unit> clearMusic, Function0<Unit> musicInvalid, Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(clearMusic, "clearMusic");
        Intrinsics.checkNotNullParameter(musicInvalid, "musicInvalid");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        AdvanceEditorModel advanceEditorModel = data.getAdvanceEditorModel();
        if (!(!advanceEditorModel.getMusicList().isEmpty())) {
            onSuccess.invoke();
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MusicServiceImpl$checkMusicCopyrightEditProInfini$1(advanceEditorModel, musicInvalid, onSuccess, this, clearMusic, null), 3, null);
        }
    }

    @Override // X.C1AOH
    public final void LJJIJL(VideoPublishEditModel model, Function0<Unit> clearMusic, Function0<Unit> musicInvalid, Function2<? super AVMusic, ? super String, Unit> musicChange) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(clearMusic, "clearMusic");
        Intrinsics.checkNotNullParameter(musicInvalid, "musicInvalid");
        Intrinsics.checkNotNullParameter(musicChange, "musicChange");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MusicServiceImpl$checkMusicValidAndIfNeedChange$1(musicChange, model, clearMusic, this, musicInvalid, null), 3, null);
    }

    @Override // X.C0RQS
    public final void LJJJLZIJ(Activity activity, String text, String title, Function0<Unit> clickChange) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(clickChange, "clickChange");
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = title;
        c2260271DSc.LIZ = text;
        c1drd.LIZ(activity.getString(R.string.__res_0x7f112189), null);
        c1drd.LIZIZ(activity.getString(R.string.__res_0x7f11218a), new ACListenerS552S0100000_28(clickChange, 27));
        CreativeStyleDialogFactory.LIZ(activity, 1416, c1drd).show();
    }

    @Override // X.C1AOH
    public final void LJJIL(FragmentActivity fragmentActivity, AVChooseMusicRequest requestBean, Function1 function1, Function0 function0) {
        MusicBuzModel musicBuzModelLIZIZ;
        int i;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        ChooseMusicService chooseMusicServiceLJJIFFI = this.LIZIZ.LJJIFFI();
        ChooseMusicLyricRequest chooseMusicLyricRequest = new ChooseMusicLyricRequest();
        chooseMusicLyricRequest.setTitle(requestBean.LJJIIZ());
        chooseMusicLyricRequest.setMusicChooseType(requestBean.LJIILL());
        chooseMusicLyricRequest.setPhotoMvMode(requestBean.LJJJI());
        chooseMusicLyricRequest.setCanCancel(requestBean.LIZIZ());
        chooseMusicLyricRequest.setShootMode(requestBean.LJJIFFI());
        chooseMusicLyricRequest.setVeDuration(requestBean.LJJIIZI());
        chooseMusicLyricRequest.setCutLimit(requestBean.LJII());
        AVMusic aVMusicLJJ = requestBean.LJJ();
        if (aVMusicLJJ != null) {
            musicBuzModelLIZIZ = C1DWL.LIZIZ(aVMusicLJJ);
        } else {
            musicBuzModelLIZIZ = null;
        }
        chooseMusicLyricRequest.setSelectMusic(musicBuzModelLIZIZ);
        chooseMusicLyricRequest.setSelectMusicStart(requestBean.LJJI());
        chooseMusicLyricRequest.setShowTip(requestBean.LJJIII());
        chooseMusicLyricRequest.setShootWay(requestBean.LJJII());
        chooseMusicLyricRequest.setCreationId(requestBean.LJI());
        chooseMusicLyricRequest.setPhotoMode(requestBean.LJJJ());
        chooseMusicLyricRequest.setEnterFrom(requestBean.LJIIJ());
        chooseMusicLyricRequest.setPosition(requestBean.LJIJI());
        chooseMusicLyricRequest.setDraftId(requestBean.LJIIIIZZ());
        chooseMusicLyricRequest.setLabel(requestBean.LJIILIIL());
        chooseMusicLyricRequest.setContentSource(requestBean.LJ());
        chooseMusicLyricRequest.setContentType(requestBean.LJFF());
        chooseMusicLyricRequest.setCommercial(requestBean.LJJIJIL());
        chooseMusicLyricRequest.setSupportManuallySetMusicLoop(requestBean.LJJIIJZLJL());
        chooseMusicLyricRequest.setLoopSwitchOn(requestBean.LJJIL());
        chooseMusicLyricRequest.setAutoLoop(requestBean.LJJIJIIJIL());
        chooseMusicLyricRequest.setZipUri(requestBean.LJJIJ());
        if (requestBean.LJII() == 0) {
            Bundle bundleLIZ = requestBean.LIZ();
            if (bundleLIZ != null) {
                i = bundleLIZ.getInt("video_length", 0);
            } else {
                i = 0;
            }
            chooseMusicLyricRequest.setCutLimit(i);
        }
        if (requestBean.LIZIZ()) {
            Bundle bundleLIZ2 = requestBean.LIZ();
            if (bundleLIZ2 != null && !bundleLIZ2.getBoolean("music_allow_clear", true)) {
                chooseMusicLyricRequest.setCanCancel(false);
            }
            Bundle bundleLIZ3 = requestBean.LIZ();
            if (bundleLIZ3 != null && !bundleLIZ3.getBoolean("music_can_cancel", true)) {
                chooseMusicLyricRequest.setCanCancel(false);
            }
        }
        chooseMusicServiceLJJIFFI.LIZIZ(fragmentActivity, chooseMusicLyricRequest, new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 493), function0);
    }

    @Override // X.C0RQS
    public final void LJJJLIIL(Context context, final AVMusic musicModel, int i, boolean z, final C1DR4 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MusicServiceV2Impl.LIZJ().LJJII(C1DWK.LIZIZ(musicModel), z, new InterfaceC20148213ll() { // from class: X.1DR0
            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
            }

            @Override // X.InterfaceC20148213ll
            public final void onStart() {
                listener.onStart();
                AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMusicService().LIZLLL(musicModel.getMusicId()).LIZ();
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i2) {
                listener.onProgress(i2);
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                listener.LIZIZ(Integer.valueOf(error.getErrorCode()), error.getErrorMsg());
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                listener.LIZ(musicFile, musicWaveBean);
            }
        });
    }

    @Override // X.C1AOH
    public final void LJJIJLIJ(AVMusic curMusic, Function2<? super Boolean, ? super String, Unit> clearMusic, Function0<Unit> musicInvalid, Function1<? super List<String>, Unit> musicChange, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(curMusic, "curMusic");
        Intrinsics.checkNotNullParameter(clearMusic, "clearMusic");
        Intrinsics.checkNotNullParameter(musicInvalid, "musicInvalid");
        Intrinsics.checkNotNullParameter(musicChange, "musicChange");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MusicServiceImpl$checkInfiniMusicValid$1(curMusic, clearMusic, this, musicInvalid, function0, musicChange, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.1AQJ] */
    @Override // X.C1AOH
    public final void LJJIJIL(Context context, String musicId, int i, boolean z, InterfaceC679930Qey interfaceC679930Qey, final C1AQI callback) {
        Dialog dialogLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMusicService iMusicServiceLIZJ = OldMusicService.LIZJ();
        if (interfaceC679930Qey != null) {
            dialogLIZ = interfaceC679930Qey.LIZ();
        } else {
            dialogLIZ = null;
        }
        iMusicServiceLIZJ.LJIJI(musicId, i, z, dialogLIZ, new InterfaceC500550JdK() { // from class: X.1AQJ
            @Override // X.InterfaceC500550JdK
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                callback.onFailed(e);
            }

            @Override // X.InterfaceC500550JdK
            public final void LIZ(MusicModel music) {
                Intrinsics.checkNotNullParameter(music, "music");
                C1AQI c1aqi = callback;
                AVMusic aVMusicApply = new C1DWM().apply(music);
                Intrinsics.checkNotNull(aVMusicApply);
                c1aqi.LIZ(aVMusicApply);
            }

            @Override // X.InterfaceC500550JdK
            public final void onSuccess(MusicModel music, String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(music, "music");
                C1AQI c1aqi = callback;
                AVMusic aVMusicApply = new C1DWM().apply(music);
                Intrinsics.checkNotNull(aVMusicApply);
                c1aqi.LIZIZ(aVMusicApply, path);
            }
        });
    }

    @Override // X.C1AOH
    public final void LJJIJIIJI(FragmentActivity activity, FrameLayout rootView, NavigationScene navigationScene, C0GX3 c0gx3, Fragment fragment, AVChooseMusicRequest requestBean, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(navigationScene, "navigationScene");
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        this.LIZIZ.LJJIFFI().LIZLLL(activity, rootView, navigationScene, c0gx3, fragment, C0SGR.LIZ(requestBean), new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 494), function0);
    }
}
