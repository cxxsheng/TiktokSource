package com.ss.android.ugc.gamora.editor.image;

import X.C0S9V;
import X.C0SH0;
import X.C0SH3;
import X.C1776250wDM;
import X.C1AOH;
import X.C1G59;
import X.C2259911DQs;
import X.C2268221DjV;
import X.C639020OvB;
import X.C701580RXd;
import X.C701690RXo;
import X.C715650RvU;
import X.C720990S9u;
import X.C721060SAb;
import X.C722610SGa;
import X.InterfaceC680210QfQ;
import X.InterfaceC716050Rw8;
import X.InterfaceC716300RwX;
import X.InterfaceC716750RxG;
import X.InterfaceC716890RxU;
import X.InterfaceC720390S7m;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarIconProvider;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.VEPreviewMusicParams;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class ImageEditingMusicController implements InterfaceC716890RxU, InterfaceC680210QfQ {
    public final FragmentActivity a;
    public final ObjectContainer b;
    public final VideoPublishEditModel c;
    public final Function2<AVMusic, Boolean, Unit> d;
    public final InterfaceC716300RwX e;
    public final EditToolbarViewModel f;
    public boolean g;
    public AVMusic h;
    public String i;
    public String j;
    public AVMusic k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13837m;
    public int n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final int r;

    @Override // X.InterfaceC716890RxU
    public final void a6(AVChooseMusicResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.InterfaceC716890RxU
    public final String b6() {
        return "";
    }

    @Override // X.InterfaceC716890RxU
    public final void c6(AVMusic aVMusic, boolean z, boolean z2, Function0<Unit> function0) {
    }

    @Override // X.InterfaceC716890RxU
    public final void g6() {
    }

    @Override // X.InterfaceC716890RxU
    public final void h6(String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
    }

    @Override // X.InterfaceC716890RxU
    public final void i6() {
    }

    @Override // X.InterfaceC716890RxU
    public final String d6() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC716890RxU
    public final void LIZ() {
        j6(null, null, -1, false, false, false, false);
    }

    @Override // X.InterfaceC716890RxU
    public final void f6() {
        if (C715650RvU.LIZ()) {
            this.e.tc(true, false, true);
            return;
        }
        InterfaceC716750RxG interfaceC716750RxG = (InterfaceC716750RxG) this.o.getValue();
        if (interfaceC716750RxG != null) {
            interfaceC716750RxG.LIZ(false);
        }
        this.e.tc(false, false, false);
    }

    @Override // X.InterfaceC716890RxU
    public final void Z5(boolean z) {
        InterfaceC716750RxG interfaceC716750RxG = (InterfaceC716750RxG) this.o.getValue();
        if (interfaceC716750RxG != null) {
            interfaceC716750RxG.Z5(z);
        }
    }

    public final void LIZJ(AVMusic aVMusic) {
        boolean z = true;
        if (aVMusic == null) {
            EditToolbarViewModel editToolbarViewModel = this.f;
            Drawable drawable = ContextCompat.getDrawable(this.a, EditToolbarIconProvider.LIZ(1, 2));
            Intrinsics.checkNotNull(drawable);
            editToolbarViewModel.cl1(drawable);
        } else {
            EditToolbarViewModel editToolbarViewModel2 = this.f;
            Drawable drawable2 = ContextCompat.getDrawable(this.a, EditToolbarIconProvider.LIZ(1, 1));
            Intrinsics.checkNotNull(drawable2);
            editToolbarViewModel2.cl1(drawable2);
        }
        EditToolbarViewModel editToolbarViewModel3 = this.f;
        if (aVMusic == null) {
            z = false;
        }
        editToolbarViewModel3.el1(z);
    }

    @Override // X.InterfaceC716890RxU
    public final void e6(boolean z, int i, MusicEditMobParams musicEditMobParams) {
        String str;
        String str2;
        String id;
        String type;
        String extra;
        String str3;
        String str4;
        Function0<String> function0;
        AVChallenge aVChallenge;
        List listSplit$default;
        String str5 = this.c.mStickerID;
        String strInvoke = null;
        if (str5 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str5, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        } else {
            str = null;
        }
        List<AVChallenge> challenges = this.c.getChallenges();
        if (challenges != null && (aVChallenge = (AVChallenge) CollectionsKt___CollectionsKt.getOrNull(challenges, 0)) != null) {
            str2 = aVChallenge.cid;
        } else {
            str2 = null;
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
        RecommendForChooseMusic recommendForChooseMusicLIZ = MusicRecommendControl.LIZ(this.c.getVideoEditorType(), this.c.getEditContextModel().isClassicMvMode());
        Bundle bundle = new Bundle();
        AVChallenge aVChallenge2 = C701580RXd.LIZ;
        if (aVChallenge2 != null) {
            bundle.putString("challenge", aVChallenge2.cid);
        } else if (str2 != null) {
            bundle.putString("challenge", str2);
        }
        if (!TextUtils.isEmpty(this.c.getEditMusicModel().getFirstStickerMusicIds())) {
            bundle.putString("first_sticker_music_ids", this.c.getEditMusicModel().getFirstStickerMusicIds());
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("first_sticker_id", str);
        }
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        FragmentActivity fragmentActivity = this.a;
        AVChooseMusicRequest aVChooseMusicRequest = new AVChooseMusicRequest();
        String string = this.a.getString(R.string.__res_0x7f11113d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        aVChooseMusicRequest.LJLJJLL(string);
        aVChooseMusicRequest.LJJJJLI(this.a.getString(R.string.__res_0x7f11079a));
        aVChooseMusicRequest.LJLIIIL(aVMusic);
        aVChooseMusicRequest.LJJLIIIJLLLLLLLZ(0);
        aVChooseMusicRequest.LJJLJLI(!VideoPublishEditModelExt.LIZJ(this.c));
        aVChooseMusicRequest.LJJJJJL(true);
        aVChooseMusicRequest.LJJJJJ(bundle);
        aVChooseMusicRequest.LJLILLLLZI(this.c.getEditReportModel().getShootWay());
        aVChooseMusicRequest.LJLIL(this.c.getEditContextModel().getShootMode());
        aVChooseMusicRequest.LJJJLIIL(this.c.getEditContextModel().getCreationId());
        aVChooseMusicRequest.LJLJL(i);
        aVChooseMusicRequest.LJJJLL(i);
        aVChooseMusicRequest.LJJJJL(true);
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
        } else {
            extra = null;
        }
        aVChooseMusicRequest.LJJZZI(extra);
        if (musicEditMobParams != null) {
            str3 = musicEditMobParams.LIZJ;
        } else {
            str3 = null;
        }
        aVChooseMusicRequest.LJLILLLLZI(str3);
        if (musicEditMobParams != null) {
            str4 = musicEditMobParams.LIZ;
        } else {
            str4 = null;
        }
        aVChooseMusicRequest.LJJJLIIL(str4);
        if (musicEditMobParams != null && (function0 = musicEditMobParams.LJ) != null) {
            strInvoke = function0.invoke();
        }
        aVChooseMusicRequest.LJJL(strInvoke);
        aVChooseMusicRequest.LJJLJ(Boolean.valueOf(this.c.getEditContextModel().isPhotoMvMode()));
        aVChooseMusicRequest.LJJLIIIJLJLI(MobUtilsKt.LJJJJLL(this.c));
        aVChooseMusicRequest.LJJJJZI(VideoPublishEditModelExtKt.LJIL(this.c));
        aVChooseMusicRequest.LJJZ();
        aVChooseMusicRequest.LJJJLZIJ(String.valueOf(this.c.getEditReportModel().getDraftId()));
        aVChooseMusicRequest.LJJLIIIJJI();
        if (C2268221DjV.LIZ().getCommerceService().shouldUseCommerceMusic()) {
            aVChooseMusicRequest.LJJJJLL();
        }
        aVChooseMusicRequest.LJLIIL(this.c.mMusicStart);
        aVChooseMusicRequest.LJJLIIIJ(true);
        aVChooseMusicRequest.LJJLIIIJILLIZJL();
        aVChooseMusicRequest.LJLI();
        aVChooseMusicRequest.LJLJJI(true);
        aVChooseMusicRequest.LJJJJ(this.c.getEditMusicModel().getUseWholeMusic());
        aVChooseMusicRequest.LJJLIIIIJ(this.r);
        c1aohLJLJLLL.LJJIFFI(fragmentActivity, aVChooseMusicRequest, new ALambdaS901S0100000_17(this, 805), new ALambdaS848S0100000_17(this, 925));
    }

    public final void LIZLLL(final int i, final AVMusic aVMusic, String str, final boolean z, final boolean z2) {
        if (!((InterfaceC720390S7m) this.p.getValue()).isShowing()) {
            C0SH0 c0sh0 = C0SH0.LJI;
            FragmentActivity fragmentActivity = this.a;
            c0sh0.LJFF((int) UIUtils.dip2Px(fragmentActivity, 36.0f), fragmentActivity);
        }
        C0SH0.LJI.LIZLLL = VideoPublishEditModelExt.LJIJJLI(this.e);
        if (aVMusic != null && aVMusic.getMusicWaveData() != null) {
            ((InterfaceC720390S7m) this.p.getValue()).oA0(new C720990S9u(C0SH0.LIZ(aVMusic), aVMusic, i, VideoPublishEditModelExt.LJIJJLI(this.e), z, false, null, Boolean.valueOf(z2), 96));
        } else {
            if (str == null) {
                return;
            }
            C0SH0.LIZLLL(str, new C0SH3() { // from class: X.0SGS
                @Override // X.C0SH3
                public final void LIZ(AVMusicWaveBean aVMusicWaveBean) {
                    ((InterfaceC720390S7m) this.LIZ.p.getValue()).oA0(new C720990S9u(aVMusicWaveBean, aVMusic, i, VideoPublishEditModelExt.LJIJJLI(this.LIZ.e), z, false, null, Boolean.valueOf(z2), 96));
                }
            });
        }
    }

    public final void LIZIZ(int i, AVMusic aVMusic, String str, boolean z, boolean z2) {
        float f;
        ChallengeCenter challengeCenter;
        String strLIZ = C722610SGa.LIZ(aVMusic);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getMusicId(...)");
        if (TextUtils.isEmpty(this.c.musicId) && TextUtils.isEmpty(this.c.getMusicPath())) {
            f = 1.0f;
        } else {
            f = this.c.musicVolume;
        }
        this.d.invoke(aVMusic, Boolean.valueOf(this.g));
        this.c.musicVolume = f;
        int iLIZ = C721060SAb.LIZ(aVMusic, str);
        if (!z2) {
            iLIZ = Math.min(iLIZ, this.r);
        }
        VEPreviewMusicParams vEPreviewMusicParams = new VEPreviewMusicParams();
        vEPreviewMusicParams.a = str;
        vEPreviewMusicParams.b = i;
        vEPreviewMusicParams.f = strLIZ;
        vEPreviewMusicParams.j = 0.0f;
        vEPreviewMusicParams.c = iLIZ;
        vEPreviewMusicParams.d = iLIZ;
        vEPreviewMusicParams.o = z;
        vEPreviewMusicParams.p = this.c.getRecordBgmDelay();
        this.e.fG0(vEPreviewMusicParams);
        CreativeMonitorExperiment.LJII("use_music", new ALambdaS141S1100000_16(this, strLIZ, 67));
        this.i = this.c.getMusicPath();
        this.c.setMusicPath(str);
        VideoPublishEditModel videoPublishEditModel = this.c;
        videoPublishEditModel.musicId = strLIZ;
        videoPublishEditModel.mMusicStart = i;
        videoPublishEditModel.mMusicEnd = i + iLIZ;
        videoPublishEditModel.getEditMusicModel().setRecommendClip(false);
        this.c.getEditMusicModel().setEnableMusicLoop(z);
        this.c.getEditMusicModel().setUseWholeMusic(z2);
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoundLoop, AiMusic MusicChoose isSoundLoop = ");
        sb.append(z);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        ((InterfaceC716050Rw8) this.q.getValue()).As0((int) (100 * f), false);
        InterfaceC716300RwX interfaceC716300RwX = this.e;
        VEVolumeChangeOp vEVolumeChangeOpOfMusic = VEVolumeChangeOp.ofMusic(f);
        Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfMusic, "ofMusic(...)");
        interfaceC716300RwX.XL0(vEVolumeChangeOpOfMusic);
        LIZJ(aVMusic);
        this.c.mCurMusicLength = C721060SAb.LIZ(aVMusic, str);
        this.h = aVMusic;
        ChallengeCenter challengeCenter2 = this.c.getChallengeCenter();
        if (challengeCenter2 != null) {
            Iterator<AVChallenge> it = challengeCenter2.getChallenges(IChallengeCenter.Type.MUSIC).iterator();
            while (it.hasNext()) {
                AVChallenge next = it.next();
                if (challengeCenter2.removeChallenge(next)) {
                    this.c.removeTitleAndChallenge(next);
                }
            }
        }
        AVChallenge aVChallenge = aVMusic.challenge;
        if (aVChallenge != null && (challengeCenter = this.c.getChallengeCenter()) != null) {
            challengeCenter.offerChallenge(IChallengeCenter.Type.MUSIC, IChallengeCenter.Status.EDIT, aVChallenge);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImageEditingMusicController(FragmentActivity activity, ObjectContainer diContainer, VideoPublishEditModel mModel, Function2<? super AVMusic, ? super Boolean, Unit> musicChosenCallback, InterfaceC716300RwX editPreviewApi, EditToolbarViewModel editToolbarViewModel) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(musicChosenCallback, "musicChosenCallback");
        Intrinsics.checkNotNullParameter(editPreviewApi, "editPreviewApi");
        Intrinsics.checkNotNullParameter(editToolbarViewModel, "editToolbarViewModel");
        this.a = activity;
        this.b = diContainer;
        this.c = mModel;
        this.d = musicChosenCallback;
        this.e = editPreviewApi;
        this.f = editToolbarViewModel;
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null) {
            str = aVMusic.path;
        } else {
            str = null;
        }
        this.j = str;
        this.k = C701690RXo.LJ().LIZ;
        this.l = true;
        this.o = GamoraAlsExtKt.LIZIZ(this, InterfaceC716750RxG.class);
        this.p = GamoraAlsExtKt.LIZ(this, InterfaceC720390S7m.class);
        this.q = GamoraAlsExtKt.LIZ(this, InterfaceC716050Rw8.class);
        this.r = 60000;
    }

    @Override // X.InterfaceC716890RxU
    public final void j6(String str, AVMusic aVMusic, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        String str2;
        String strLIZJ;
        String strLIZJ2;
        UrlModel urlModel;
        int iLongValue = 0;
        if (z2 && C0S9V.LIZIZ(VideoPublishEditModelExt.LJIJJLI(this.e), aVMusic)) {
            z5 = true;
        } else {
            z5 = false;
        }
        Z5(VideoPublishEditModelExt.LIZ(this.c, str, aVMusic));
        String imprId = null;
        if (aVMusic == null) {
            C701690RXo.LJ().LJI(null, false);
            this.e.fG0(new VEPreviewMusicParams());
            this.i = this.c.getMusicPath();
            this.c.setMusicPath(null);
            VideoPublishEditModel videoPublishEditModel = this.c;
            videoPublishEditModel.musicId = "";
            videoPublishEditModel.getSocialData().setDeliveredMusicId("");
            VideoPublishEditModel videoPublishEditModel2 = this.c;
            videoPublishEditModel2.mMusicStart = 0;
            videoPublishEditModel2.getEditMusicModel().setEnableMusicLoop(false);
            this.c.getEditMusicModel().setUseWholeMusic(false);
            this.c.getEditMusicModel().setSelectedFrom("");
            this.c.getEditMusicModel().setMMusicRecType(-1);
            this.c.getEditMusicModel().setMMusicShowRank(-1);
            C1G59.LIZJ(C1776250wDM.LIZIZ, "SoundLoop, AiMusic PreviewMusicRemove isSoundLoop = false ");
            LIZJ(C701690RXo.LJ().LIZ);
            InterfaceC716750RxG interfaceC716750RxG = (InterfaceC716750RxG) this.o.getValue();
            if (interfaceC716750RxG != null) {
                interfaceC716750RxG.RT0(null);
            }
            this.h = null;
            this.g = false;
        } else {
            AVMusic aVMusic2 = this.h;
            if (aVMusic2 != null && aVMusic.id == aVMusic2.id) {
                UrlModel urlModel2 = aVMusic.playUrl;
                if (urlModel2 != null) {
                    strLIZJ = C2259911DQs.LIZJ(urlModel2);
                } else {
                    strLIZJ = null;
                }
                AVMusic aVMusic3 = this.h;
                if (aVMusic3 != null && (urlModel = aVMusic3.playUrl) != null) {
                    strLIZJ2 = C2259911DQs.LIZJ(urlModel);
                } else {
                    strLIZJ2 = null;
                }
                if (Intrinsics.areEqual(strLIZJ, strLIZJ2)) {
                    return;
                }
            }
            aVMusic.path = str;
            C701690RXo.LJ().LJI(aVMusic, false);
            InterfaceC716750RxG interfaceC716750RxG2 = (InterfaceC716750RxG) this.o.getValue();
            if (interfaceC716750RxG2 != null) {
                interfaceC716750RxG2.RT0(aVMusic);
            }
            this.g = true;
            if (!z4) {
                this.c.getEditMusicModel().setMMusicRecType(-1);
                this.c.getEditMusicModel().setMMusicShowRank(-1);
            }
            EditMusicModel editMusicModel = this.c.getEditMusicModel();
            if (z) {
                str2 = "edit_page_auto_load";
            } else if (i == 2) {
                str2 = "edit_page_recommend_favourite";
            } else if (i == 3) {
                str2 = "edit_page_recent";
            } else {
                str2 = "edit_page_recommend";
            }
            editMusicModel.setSelectedFrom(str2);
            C721060SAb.LIZ(aVMusic, str);
            aVMusic.getChorus();
            aVMusic.getPreviewStartTime();
            iLongValue = (int) ((Number) C639020OvB.LIZIZ().getFirst()).longValue();
            this.j = str;
            this.k = aVMusic;
            this.l = z5;
            this.f13837m = z3;
            this.n = iLongValue;
            LIZIZ(iLongValue, aVMusic, str, z5, z3);
            if (i == 0) {
                EditMusicModel editMusicModel2 = this.c.getEditMusicModel();
                LogPbBean logPb = aVMusic.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                }
                editMusicModel2.setAiMusicLogPbImprId(imprId);
                this.c.getEditMusicModel().setComFrom(aVMusic.getComeFromForMod());
            }
        }
        LIZLLL(iLongValue, aVMusic, str, z5, z3);
    }
}
