package com.ss.android.ugc.gamora.editor;

import X.C0MDO;
import X.C0R66;
import X.C0S1H;
import X.C0SH6;
import X.C1776250wDM;
import X.C1AOH;
import X.C1DR3;
import X.C1G59;
import X.C2268221DjV;
import X.C501380Jef;
import X.C676810QZw;
import X.C680150QfK;
import X.C680170QfM;
import X.C701580RXd;
import X.C701690RXo;
import X.C715290Ruu;
import X.InterfaceC680210QfQ;
import X.InterfaceC715670RvW;
import X.InterfaceC716050Rw8;
import X.InterfaceC716520Rwt;
import X.InterfaceC716750RxG;
import X.InterfaceC716890RxU;
import X.InterfaceC720390S7m;
import X.InterfaceC722860SGz;
import X.InterfaceC730710Seg;
import Y.AConsumerS104S0100000_17;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarIconProvider;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VEMVAudioInfo;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.VEPreviewMusicParams;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes10.dex */
public class EditMusicController implements InterfaceC716890RxU, InterfaceC680210QfQ, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final FragmentActivity a;
    public final InterfaceC715670RvW b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public String e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13804m;
    public final Lazy n;
    public final CompletableJob o;
    public final CoroutineScope p;

    @Override // X.InterfaceC716890RxU
    public void j6(String str, AVMusic aVMusic, int i, boolean z, boolean z2, boolean z3, boolean z4) {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC716890RxU
    public final String d6() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Job.DefaultImpls.cancel$default((Job) this.o, (CancellationException) null, 1, (Object) null);
    }

    public final InterfaceC720390S7m LIZIZ() {
        return (InterfaceC720390S7m) this.h.getValue();
    }

    public final InterfaceC716750RxG LIZJ() {
        return (InterfaceC716750RxG) this.j.getValue();
    }

    public final InterfaceC716520Rwt LIZLLL() {
        return (InterfaceC716520Rwt) this.k.getValue();
    }

    public final C0SH6 LJ() {
        return (C0SH6) this.f13804m.getValue();
    }

    public final VideoPublishEditModel LJFF() {
        return (VideoPublishEditModel) this.d.getValue(this, q[0]);
    }

    @Override // X.InterfaceC716890RxU
    public final String b6() {
        String strL70;
        C0SH6 c0sh6LJ = LJ();
        if (c0sh6LJ == null || (strL70 = c0sh6LJ.L70()) == null) {
            return "";
        }
        return strL70;
    }

    @Override // X.InterfaceC716890RxU
    public final void f6() {
        LIZLLL().Z31().setValue(C715290Ruu.LIZ());
    }

    @Override // X.InterfaceC716890RxU
    public final void g6() {
        C0SH6 c0sh6 = (C0SH6) this.g.getValue();
        if (c0sh6 != null) {
            c0sh6.is0();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditMusicController.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        q = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0SGZ] */
    @Override // X.InterfaceC716890RxU
    public final void i6() {
        if (LJFF().isMvThemeVideoType()) {
            List<String> listListOf = LJFF().mvCreateVideoData.musicIds;
            if (listListOf == null) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(LJFF().musicId);
            }
            if (LJFF().mvCreateVideoData != null && !C676810QZw.LIZ(listListOf)) {
                C1DR3 c1dr3LJJ = C2268221DjV.LIZ().LJLJLLL().LJJ(C701690RXo.LJ());
                c1dr3LJJ.LIZIZ(new InterfaceC722860SGz() { // from class: X.0SGZ
                    @Override // X.InterfaceC722860SGz
                    public final void LIZ(AVMusic aVMusic, boolean z) {
                        this.LIZ.LJIIIZ(aVMusic, z);
                    }
                });
                c1dr3LJJ.LIZ(listListOf);
            }
        }
    }

    @Override // X.InterfaceC716890RxU
    public void LIZ() {
        C0SH6 c0sh6 = (C0SH6) this.g.getValue();
        if (c0sh6 != null) {
            c0sh6.is0();
        }
        C701690RXo.LJ().LJI(null, false);
        LIZLLL().fG0(new VEPreviewMusicParams());
        this.e = LJFF().getMusicPath();
        LJFF().setMusicPath(null);
        LJFF().musicId = "";
        LJFF().previewStartTime = 0.0f;
        LJFF().mMusicStart = 0;
        LJFF().getEditMusicModel().setCommerceMusic(false);
        LJFF().getEditMusicModel().setOriginalSound(false);
        LJFF().getEditMusicModel().setSelectedFrom("");
        LJFF().getEditMusicModel().setEnableMusicLoop(false);
        LJFF().getEditMusicModel().setMMusicRecType(-1);
        LJFF().getEditMusicModel().setMMusicShowRank(-1);
        C1G59.LIZJ(C1776250wDM.LIZIZ, "SoundLoop, NormalMusic clearMusic isSoundLoop = false");
        Z5(false);
        LJI(true);
        MutableLiveData<C715290Ruu> mutableLiveDataZ31 = LIZLLL().Z31();
        mutableLiveDataZ31.setValue(C715290Ruu.LIZLLL(0L));
        mutableLiveDataZ31.setValue(C715290Ruu.LIZ());
        InterfaceC716750RxG interfaceC716750RxGLIZJ = LIZJ();
        if (interfaceC716750RxGLIZJ != null) {
            interfaceC716750RxGLIZJ.zY0();
        }
        InterfaceC716750RxG interfaceC716750RxGLIZJ2 = LIZJ();
        if (interfaceC716750RxGLIZJ2 != null) {
            interfaceC716750RxGLIZJ2.RT0(null);
        }
        AVChooseMusicResult aVChooseMusicResult = new AVChooseMusicResult();
        aVChooseMusicResult.setCancelCurrentMusic(true);
        LJIIIIZZ(aVChooseMusicResult);
    }

    @Override // X.InterfaceC716890RxU
    public void Z5(boolean z) {
        ((EditToolbarViewModel) this.f.getValue()).hl1(8, z);
    }

    @Override // X.InterfaceC716890RxU
    public final void h6(String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        BuildersKt__Builders_commonKt.launch$default(this.p, null, null, new EditMusicController$checkHasLyricAndAddSticker$1(this, musicId, null), 3, null);
    }

    public final void LJI(boolean z) {
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (z) {
            aVMusic = null;
        }
        boolean z2 = true;
        if (aVMusic == null) {
            EditToolbarViewModel editToolbarViewModel = (EditToolbarViewModel) this.f.getValue();
            Drawable drawable = ContextCompat.getDrawable(this.a, EditToolbarIconProvider.LIZ(1, 2));
            Intrinsics.checkNotNull(drawable);
            editToolbarViewModel.cl1(drawable);
        } else {
            EditToolbarViewModel editToolbarViewModel2 = (EditToolbarViewModel) this.f.getValue();
            Drawable drawable2 = ContextCompat.getDrawable(this.a, EditToolbarIconProvider.LIZ(1, 1));
            Intrinsics.checkNotNull(drawable2);
            editToolbarViewModel2.cl1(drawable2);
        }
        EditToolbarViewModel editToolbarViewModel3 = (EditToolbarViewModel) this.f.getValue();
        if (aVMusic == null) {
            z2 = false;
        }
        editToolbarViewModel3.el1(z2);
    }

    public final void LJIIIIZZ(AVChooseMusicResult result) {
        String musicId;
        String str;
        Intrinsics.checkNotNullParameter(result, "result");
        int smartVideoType = LJFF().getSmartVideoType();
        if (smartVideoType != 0 && smartVideoType != 2) {
            if (smartVideoType == 3) {
                LJFF().voiceVolume = 0.0f;
                InterfaceC716750RxG interfaceC716750RxGLIZJ = LIZJ();
                if (interfaceC716750RxGLIZJ != null) {
                    interfaceC716750RxGLIZJ.ET0();
                }
            }
        } else {
            if (result.getMusic() == null) {
                LJFF().voiceVolume = ((EditMusicViewModel) this.n.getValue()).b;
            } else {
                LJFF().voiceVolume = 0.0f;
            }
            InterfaceC716750RxG interfaceC716750RxGLIZJ2 = LIZJ();
            if (interfaceC716750RxGLIZJ2 != null) {
                interfaceC716750RxGLIZJ2.ET0();
            }
        }
        ChallengeCenter challengeCenter = LJFF().getChallengeCenter();
        if (challengeCenter != null) {
            Iterator<AVChallenge> it = challengeCenter.getChallenges(IChallengeCenter.Type.MUSIC).iterator();
            while (it.hasNext()) {
                AVChallenge next = it.next();
                if (challengeCenter.removeChallenge(next)) {
                    LJFF().removeTitleAndChallenge(next);
                }
            }
            if (!result.isCancelCurrentMusic()) {
                AVMusic music = result.getMusic();
                String str2 = null;
                if (music != null) {
                    musicId = music.getMusicId();
                } else {
                    musicId = null;
                }
                if (!TextUtils.isEmpty(musicId)) {
                    AVMusic music2 = result.getMusic();
                    if (music2 != null) {
                        str = music2.bindChallengeId;
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        AVMusic music3 = result.getMusic();
                        if (music3 != null) {
                            str2 = music3.bindChallengeId;
                        }
                        if (!Intrinsics.areEqual("0", str2)) {
                            C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
                            AVMusic music4 = result.getMusic();
                            Intrinsics.checkNotNull(music4);
                            String musicId2 = music4.getMusicId();
                            Intrinsics.checkNotNullExpressionValue(musicId2, "<get-musicId>(...)");
                            c1aohLJLJLLL.queryMusicById(musicId2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS240S0300000_17(result, challengeCenter, this, 171), 26), new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(277), 26));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a8  */
    @Override // X.InterfaceC716890RxU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a6(com.ss.android.ugc.aweme.music.model.AVChooseMusicResult r4) {
        /*
            r3 = this;
            java.lang.String r0 = "tmp"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.music.model.AVChooseMusicResult r2 = new com.ss.android.ugc.aweme.music.model.AVChooseMusicResult
            r2.<init>()
            boolean r0 = r4.isCancelCurrentMusic()
            r2.setCancelCurrentMusic(r0)
            java.lang.String r0 = r4.getMusicOrigin()
            r2.setMusicOrigin(r0)
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r4.getMusic()
            r2.setMusic(r0)
            java.lang.String r0 = r4.getMusicLocalPath()
            r2.setMusicLocalPath(r0)
            int r0 = r4.getMusicStart()
            r2.setMusicStart(r0)
            boolean r0 = r4.isFromCutMusic()
            r2.setFromCutMusic(r0)
            boolean r0 = r4.isRecommendClip()
            r2.setRecommendClip(r0)
            java.lang.String r0 = r4.getMusicEditedFrom()
            r2.setMusicEditedFrom(r0)
            boolean r0 = r4.isShowTips()
            r2.setShowTips(r0)
            boolean r0 = r4.isLoopSwitchOn()
            if (r0 == 0) goto La8
            com.ss.android.ugc.aweme.shortvideo.AVMusic r1 = r4.getMusic()
            X.0Rwt r0 = r3.LIZLLL()
            int r0 = com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt.LJIJJLI(r0)
            boolean r0 = X.C0S9V.LIZIZ(r0, r1)
            if (r0 == 0) goto La8
            r0 = 1
        L62:
            r2.setLoopSwitchOn(r0)
            boolean r0 = r4.getAddLyricSticker()
            r2.setAddLyricSticker(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r3.LJFF()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r0 = r0.getEditMusicModel()
            r1 = -1
            r0.setMMusicRecType(r1)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r3.LJFF()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r0 = r0.getEditMusicModel()
            r0.setMMusicShowRank(r1)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r3.LJFF()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r1 = r0.getEditMusicModel()
            java.lang.String r0 = "none"
            r1.setEditMusicFrom(r0)
            boolean r0 = r2.isCancelCurrentMusic()
            if (r0 == 0) goto L9a
            r3.LIZ()
        L99:
            return
        L9a:
            java.lang.String r0 = r2.getMusicLocalPath()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L99
            r3.LJII(r2)
            return
        La8:
            r0 = 0
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.EditMusicController.a6(com.ss.android.ugc.aweme.music.model.AVChooseMusicResult):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0438  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJII(com.ss.android.ugc.aweme.music.model.AVChooseMusicResult r20) {
        /*
            Method dump skipped, instructions count: 1277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.EditMusicController.LJII(com.ss.android.ugc.aweme.music.model.AVChooseMusicResult):void");
    }

    public void LJIIIZ(AVMusic aVMusic, boolean z) {
        VEMVAudioInfo vEMVAudioInfoLJJJLL;
        if (z) {
            InterfaceC716750RxG interfaceC716750RxGLIZJ = LIZJ();
            if (interfaceC716750RxGLIZJ != null) {
                interfaceC716750RxGLIZJ.RT0(aVMusic);
            }
            LJFF().musicId = aVMusic.getMusicId();
            LJFF().previewStartTime = aVMusic.getPreviewStartTime();
            LJFF().getEditMusicModel().setCommerceMusic(aVMusic.isCommerceMusic());
            LJFF().getEditMusicModel().setOriginalSound(aVMusic.isOriginalSound());
            C0S1H c0s1h = (C0S1H) LIZLLL().Ll().getValue();
            if (c0s1h != null && (vEMVAudioInfoLJJJLL = c0s1h.LJJJLL()) != null) {
                LJFF().mMusicStart = vEMVAudioInfoLJJJLL.trimIn;
                LJFF().mMusicEnd = vEMVAudioInfoLJJJLL.trimOut;
            } else {
                LJFF().mMusicStart = 0;
                LJFF().mMusicEnd = Math.min(aVMusic.getPresenterDuration(), 60000);
            }
            LJFF().getEditMusicModel().setSelectedFrom("mv_default");
        }
    }

    public EditMusicController(FragmentActivity activity, EditRootScene musicCallback, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicCallback, "musicCallback");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.b = musicCallback;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 866));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 864));
        this.h = GamoraAlsExtKt.LIZ(this, InterfaceC720390S7m.class);
        this.i = GamoraAlsExtKt.LIZ(this, InterfaceC716050Rw8.class);
        this.j = GamoraAlsExtKt.LIZIZ(this, InterfaceC716750RxG.class);
        this.k = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.l = GamoraAlsExtKt.LIZ(this, InterfaceC730710Seg.class);
        this.f13804m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 865));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 867));
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.o = completableJobJob$default;
        this.p = CoroutineScopeKt.CoroutineScope(C0MDO.LIZ.plus(completableJobJob$default).plus(new C501380Jef(CoroutineExceptionHandler.Key)));
        C0R66.LJIIIIZZ(diContainer, activity).getLifecycle().addObserver(this);
    }

    @Override // X.InterfaceC716890RxU
    public final void e6(boolean z, int i, MusicEditMobParams musicEditMobParams) {
        String str;
        String str2;
        int duration;
        String str3;
        boolean z2;
        boolean z3;
        String str4;
        String str5;
        String id;
        String type;
        MvCreateVideoData mvCreateVideoData;
        List<String> list;
        AVChallenge aVChallenge;
        List listSplit$default;
        String stickers = LJFF().getStickers();
        String extra = null;
        if (stickers != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickers, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        } else {
            str = null;
        }
        List<AVChallenge> challenges = LJFF().getChallenges();
        if (challenges != null && (aVChallenge = (AVChallenge) CollectionsKt___CollectionsKt.getOrNull(challenges, 0)) != null) {
            str2 = aVChallenge.cid;
        } else {
            str2 = null;
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        C0S1H c0s1h = (C0S1H) LIZLLL().Ll().getValue();
        if (c0s1h != null) {
            duration = c0s1h.getDuration();
        } else {
            duration = 0;
        }
        Bundle bundle = new Bundle();
        AVChallenge aVChallenge2 = C701580RXd.LIZ;
        if (aVChallenge2 != null) {
            bundle.putString("challenge", aVChallenge2.cid);
        } else if (str2 != null) {
            bundle.putString("challenge", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("first_sticker_id", str);
        }
        if (LJFF().useMusicBeatSticker()) {
            bundle.putBoolean("hide_cancel_music_ui", true);
        }
        if (LJFF().isMvThemeVideoType() && (mvCreateVideoData = LJFF().mvCreateVideoData) != null && (list = mvCreateVideoData.musicIds) != null) {
            str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            str3 = null;
        }
        Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
        RecommendForChooseMusic recommendForChooseMusicLIZ = MusicRecommendControl.LIZ(LJFF().getVideoEditorType(), LJFF().getEditContextModel().isClassicMvMode());
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        FragmentActivity fragmentActivity = this.a;
        AVChooseMusicRequest aVChooseMusicRequest = new AVChooseMusicRequest();
        String string = this.a.getString(R.string.__res_0x7f11113d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        aVChooseMusicRequest.LJLJJLL(string);
        aVChooseMusicRequest.LJJJJLI(this.a.getString(R.string.__res_0x7f11079a));
        aVChooseMusicRequest.LJLIIIL(aVMusic);
        aVChooseMusicRequest.LJJLIIIJLLLLLLLZ(0);
        aVChooseMusicRequest.LJJJJZ(VideoPublishEditModelExtKt.LJIJJ(LJFF()));
        aVChooseMusicRequest.LJJLJLI(!VideoPublishEditModelExt.LIZJ(LJFF()));
        if (LJFF().isAllowClearMusic() && VideoPublishEditModelExt.LIZJ(LJFF())) {
            z2 = true;
        } else {
            z2 = false;
        }
        aVChooseMusicRequest.LJJJJJL(z2);
        aVChooseMusicRequest.LJJJJJ(bundle);
        aVChooseMusicRequest.LJLILLLLZI(LJFF().getEditReportModel().getShootWay());
        aVChooseMusicRequest.LJJJLIIL(LJFF().getEditContextModel().getCreationId());
        aVChooseMusicRequest.LJJJJZI(VideoPublishEditModelExtKt.LJIL(LJFF()));
        if (!LJFF().isImageEditMode() && !LJFF().isOriginTextMode()) {
            z3 = false;
        } else {
            z3 = true;
        }
        aVChooseMusicRequest.LJJLIIIJ(z3);
        if (musicEditMobParams != null) {
            str4 = musicEditMobParams.LIZLLL;
        } else {
            str4 = null;
        }
        if (Intrinsics.areEqual(str4, "slideshow")) {
            aVChooseMusicRequest.LJLJL(0);
        } else {
            aVChooseMusicRequest.LJLJL(i);
        }
        aVChooseMusicRequest.LJJJLL(duration);
        if (musicEditMobParams != null) {
            str5 = musicEditMobParams.LIZJ;
        } else {
            str5 = null;
        }
        aVChooseMusicRequest.LJLILLLLZI(str5);
        aVChooseMusicRequest.LJLIL(LJFF().getEditContextModel().getShootMode());
        aVChooseMusicRequest.LJJJJZI(LJFF().getEditReportModel().getContentType());
        aVChooseMusicRequest.LJJJJZ(LJFF().getEditReportModel().getContentSource());
        aVChooseMusicRequest.LJJLIIIJLJLI(MobUtilsKt.LJJJJLL(LJFF()));
        aVChooseMusicRequest.LJJLL(Integer.valueOf(C2268221DjV.LIZ().LJLJJL().LJII()));
        aVChooseMusicRequest.LJJJLIIL(LJFF().getEditContextModel().getCreationId());
        aVChooseMusicRequest.LJJL("video_edit_page");
        aVChooseMusicRequest.LJJLJ(Boolean.valueOf(LJFF().getEditContextModel().isPhotoMvMode()));
        aVChooseMusicRequest.LJJZ();
        aVChooseMusicRequest.LJJJLZIJ(String.valueOf(LJFF().getEditReportModel().getDraftId()));
        aVChooseMusicRequest.LJJLIIIJJI();
        if (C2268221DjV.LIZ().getCommerceService().shouldUseCommerceMusic()) {
            aVChooseMusicRequest.LJJJJLL();
        }
        aVChooseMusicRequest.LJJLIL(str3);
        if (recommendForChooseMusicLIZ != null) {
            id = recommendForChooseMusicLIZ.getId();
        } else {
            id = null;
        }
        aVChooseMusicRequest.LJJZZIII(id);
        if (recommendForChooseMusicLIZ != null) {
            type = recommendForChooseMusicLIZ.getType();
        } else {
            type = null;
        }
        aVChooseMusicRequest.LJL(type);
        if (recommendForChooseMusicLIZ != null) {
            extra = recommendForChooseMusicLIZ.getExtra();
        }
        aVChooseMusicRequest.LJJZZI(extra);
        aVChooseMusicRequest.LJLIIL(LJFF().mMusicStart);
        aVChooseMusicRequest.LJLJJL(VideoPublishEditModelExt.LJIIL(LJFF()));
        aVChooseMusicRequest.LJJLIIIJL(LJFF().getEditMusicModel().getEnableMusicLoop());
        aVChooseMusicRequest.LJJJJI(false);
        aVChooseMusicRequest.LJJJZ(!VideoPublishEditModelExt.LJJIIZI(LJFF()));
        aVChooseMusicRequest.LJJLIIJ(LJFF().getEditReportModel().getNonCommerceAnchor());
        c1aohLJLJLLL.LJJIFFI(fragmentActivity, aVChooseMusicRequest, new ALambdaS86S0110000_16(z, this, 46), new ALambdaS848S0100000_17(this, 863));
    }

    @Override // X.InterfaceC716890RxU
    public final void c6(AVMusic aVMusic, boolean z, boolean z2, Function0<Unit> function0) {
        String lrcUrl;
        String musicId;
        String effectId;
        Effect effectFI0;
        Effect effectFI02 = null;
        if (aVMusic != null && (lrcUrl = aVMusic.getLrcUrl()) != null && lrcUrl.length() != 0 && aVMusic != null && (musicId = aVMusic.getMusicId()) != null) {
            if (z) {
                h6(musicId);
                return;
            }
            String lrcUrl2 = aVMusic.getLrcUrl();
            if (lrcUrl2 == null || lrcUrl2.length() == 0) {
                return;
            }
            C0SH6 c0sh6LJ = LJ();
            if (c0sh6LJ == null || (effectFI0 = c0sh6LJ.FI0()) == null || (effectId = effectFI0.getEffectId()) == null) {
                effectId = "";
            }
            StickerMobParams stickerMobParams = new StickerMobParams("music", "lyric", -1, "", "", "", effectId, "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
            C0SH6 c0sh6LJ2 = LJ();
            if (c0sh6LJ2 == null) {
                return;
            }
            C0SH6 c0sh6LJ3 = LJ();
            if (c0sh6LJ3 != null) {
                effectFI02 = c0sh6LJ3.FI0();
            }
            c0sh6LJ2.d71(aVMusic, effectFI02, null, z2, stickerMobParams, function0);
        }
    }
}
