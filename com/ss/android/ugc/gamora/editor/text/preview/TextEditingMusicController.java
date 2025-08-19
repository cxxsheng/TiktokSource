package com.ss.android.ugc.gamora.editor.text.preview;

import X.C0S9V;
import X.C0SH0;
import X.C1776250wDM;
import X.C1AOH;
import X.C1G59;
import X.C2259911DQs;
import X.C2268221DjV;
import X.C639020OvB;
import X.C680150QfK;
import X.C680170QfM;
import X.C701580RXd;
import X.C701690RXo;
import X.C703480Rbr;
import X.C715650RvU;
import X.C720990S9u;
import X.C721060SAb;
import X.InterfaceC680210QfQ;
import X.InterfaceC716050Rw8;
import X.InterfaceC716300RwX;
import X.InterfaceC716750RxG;
import X.InterfaceC716890RxU;
import X.InterfaceC719990S5y;
import X.InterfaceC720000S5z;
import X.InterfaceC720390S7m;
import Y.AConsumerS104S0100000_17;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.VEPreviewMusicParams;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class TextEditingMusicController implements InterfaceC716890RxU, InterfaceC680210QfQ {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13886t;
    public final FragmentActivity a;
    public final ObjectContainer b;
    public final VideoPublishEditModel c;
    public boolean d;
    public AVMusic e;
    public String f;
    public String g;
    public AVMusic h;
    public boolean i;
    public boolean j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13887m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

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
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC716890RxU
    public final void LIZ() {
        j6(null, null, -1, false, false, false, false);
    }

    public final InterfaceC716750RxG LIZIZ() {
        return (InterfaceC716750RxG) this.o.getValue();
    }

    public final InterfaceC716300RwX LIZJ() {
        return (InterfaceC716300RwX) this.r.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextEditingMusicController.class, "compositeDisposable", "getCompositeDisposable()Lio/reactivex/disposables/CompositeDisposable;", 0);
        Reflection.property1(propertyReference1Impl);
        f13886t = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC716890RxU
    public final void f6() {
        if (C715650RvU.LIZ()) {
            LIZJ().tc(true, false, true);
            return;
        }
        InterfaceC716750RxG interfaceC716750RxGLIZIZ = LIZIZ();
        if (interfaceC716750RxGLIZIZ != null) {
            interfaceC716750RxGLIZIZ.LIZ(false);
        }
        LIZJ().tc(false, false, false);
    }

    public final void LJI() {
        AVMusic aVMusic;
        InterfaceC716750RxG interfaceC716750RxGLIZIZ;
        this.d = true;
        if (!this.l || (((interfaceC716750RxGLIZIZ = LIZIZ()) != null && interfaceC716750RxGLIZIZ.isShowing()) || !Intrinsics.areEqual(((InterfaceC720000S5z) this.n.getValue()).F2().getValue(), Boolean.TRUE) || C703480Rbr.LIZ())) {
            if (this.e == null && (aVMusic = this.h) != null) {
                LJ(this.c.mMusicStart, aVMusic, this.g, this.c.getEditMusicModel().getEnableMusicLoop(), this.j);
                return;
            }
            return;
        }
        Object objLJII = this.b.LJII(null, StaticImageVideoAutoMusicLoader.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = (StaticImageVideoAutoMusicLoader) objLJII;
        staticImageVideoAutoMusicLoader.LIZLLL = new ALambdaS901S0100000_17(this, 875);
        Context applicationContext = this.a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        staticImageVideoAutoMusicLoader.LIZJ(applicationContext, this.c);
        ((CompositeDisposable) this.f13887m.getValue(this, f13886t[0])).add(staticImageVideoAutoMusicLoader.LIZLLL().subscribe(new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(307), 32), new AConsumerS104S0100000_17(AFLambdaS356S0000000_4.get$arr$(653), 32)));
    }

    @Override // X.InterfaceC716890RxU
    public final void Z5(boolean z) {
        InterfaceC716750RxG interfaceC716750RxGLIZIZ = LIZIZ();
        if (interfaceC716750RxGLIZIZ != null) {
            interfaceC716750RxGLIZIZ.Z5(z);
        }
    }

    public final int LIZLLL(String str) {
        boolean z;
        int iLIZ = C721060SAb.LIZ(this.h, str);
        String str2 = this.c.musicId;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || iLIZ == 0) {
            return 60000;
        }
        if (iLIZ < 5000) {
            return 5000;
        }
        return Math.min(iLIZ, 60000);
    }

    public final void LJFF(AVMusic aVMusic, boolean z) {
        String musicId;
        InterfaceC716750RxG interfaceC716750RxGLIZIZ = LIZIZ();
        if (interfaceC716750RxGLIZIZ != null) {
            interfaceC716750RxGLIZIZ.RT0(aVMusic);
        }
        C701690RXo.LJ().LJI(aVMusic, false);
        VideoPublishEditModel videoPublishEditModel = this.c;
        if (aVMusic != null) {
            musicId = aVMusic.getMusicId();
        } else {
            musicId = null;
        }
        videoPublishEditModel.musicId = musicId;
        if (!z) {
            if (C715650RvU.LIZ()) {
                LIZJ().tc(true, false, true);
                return;
            }
            InterfaceC716750RxG interfaceC716750RxGLIZIZ2 = LIZIZ();
            if (interfaceC716750RxGLIZIZ2 != null) {
                interfaceC716750RxGLIZIZ2.LIZ(false);
            }
            LIZJ().tc(false, false, false);
        }
    }

    public TextEditingMusicController(FragmentActivity activity, ObjectContainer diContainer, VideoPublishEditModel mModel) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        this.a = activity;
        this.b = diContainer;
        this.c = mModel;
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null) {
            str = aVMusic.path;
        } else {
            str = null;
        }
        this.g = str;
        this.h = C701690RXo.LJ().LIZ;
        this.i = true;
        this.l = C701690RXo.LJ().LIZ == null;
        this.f13887m = C680170QfM.LIZ(diContainer, CompositeDisposable.class);
        this.n = GamoraAlsExtKt.LIZ(this, InterfaceC720000S5z.class);
        this.o = GamoraAlsExtKt.LIZIZ(this, InterfaceC716750RxG.class);
        this.p = GamoraAlsExtKt.LIZ(this, InterfaceC720390S7m.class);
        this.q = GamoraAlsExtKt.LIZ(this, InterfaceC716050Rw8.class);
        this.r = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.s = GamoraAlsExtKt.LIZ(this, InterfaceC719990S5y.class);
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
        String stickers = this.c.getStickers();
        boolean z2 = false;
        String strInvoke = null;
        if (stickers != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickers, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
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
        aVChooseMusicRequest.LJLIIIL(aVMusic);
        aVChooseMusicRequest.LJJLIIIJLLLLLLLZ(0);
        aVChooseMusicRequest.LJJJJJ(bundle);
        aVChooseMusicRequest.LJLILLLLZI(this.c.getEditReportModel().getShootWay());
        aVChooseMusicRequest.LJLIL(this.c.getEditContextModel().getShootMode());
        aVChooseMusicRequest.LJJJLIIL(this.c.getEditContextModel().getCreationId());
        aVChooseMusicRequest.LJLJL(i);
        aVChooseMusicRequest.LJJJLL(i);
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
        if (this.c.isImageEditMode() || this.c.isOriginTextMode()) {
            z2 = true;
        }
        aVChooseMusicRequest.LJJLIIIJ(z2);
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
        aVChooseMusicRequest.LJLI();
        c1aohLJLJLLL.LJJIFFI(fragmentActivity, aVChooseMusicRequest, new ALambdaS901S0100000_17(this, 874), new ALambdaS848S0100000_17(this, 1040));
    }

    public final void LJII(int i, AVMusic aVMusic, String str, boolean z, boolean z2) {
        if (!((InterfaceC720390S7m) this.p.getValue()).isShowing()) {
            C0SH0 c0sh0 = C0SH0.LJI;
            FragmentActivity fragmentActivity = this.a;
            c0sh0.LJFF((int) UIUtils.dip2Px(fragmentActivity, 36.0f), fragmentActivity);
        }
        C0SH0.LJI.LIZLLL = LIZLLL(str);
        if (aVMusic != null && aVMusic.getMusicWaveData() != null) {
            ((InterfaceC720390S7m) this.p.getValue()).oA0(new C720990S9u(C0SH0.LIZ(aVMusic), aVMusic, i, LIZLLL(str), z, false, null, Boolean.valueOf(z2), 96));
        } else {
            if (str == null) {
                return;
            }
            ((InterfaceC720390S7m) this.p.getValue()).oA0(new C720990S9u(null, aVMusic, i, LIZLLL(str), z, false, null, Boolean.valueOf(z2), 96));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r8, com.ss.android.ugc.aweme.shortvideo.AVMusic r9, java.lang.String r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.text.preview.TextEditingMusicController.LJ(int, com.ss.android.ugc.aweme.shortvideo.AVMusic, java.lang.String, boolean, boolean):void");
    }

    @Override // X.InterfaceC716890RxU
    public final void j6(String str, AVMusic aVMusic, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        String str2;
        int iLongValue;
        String strLIZJ;
        String strLIZJ2;
        UrlModel urlModel;
        this.l = false;
        if (z2 && C0S9V.LIZIZ(LIZLLL(str), aVMusic)) {
            z5 = true;
        } else {
            z5 = false;
        }
        Z5(VideoPublishEditModelExt.LIZ(this.c, str, aVMusic));
        String imprId = null;
        if (aVMusic == null) {
            C701690RXo.LJ().LJI(null, false);
            LIZJ().fG0(new VEPreviewMusicParams());
            this.f = this.c.getMusicPath();
            this.c.setMusicPath(null);
            VideoPublishEditModel videoPublishEditModel = this.c;
            videoPublishEditModel.musicId = "";
            videoPublishEditModel.getSocialData().setDeliveredMusicId("");
            VideoPublishEditModel videoPublishEditModel2 = this.c;
            videoPublishEditModel2.mMusicStart = 0;
            videoPublishEditModel2.mMusicEnd = 0;
            videoPublishEditModel2.getEditMusicModel().setEnableMusicLoop(false);
            this.c.getEditMusicModel().setUseWholeMusic(false);
            this.c.getEditMusicModel().setSelectedFrom("");
            this.c.getEditMusicModel().setMMusicRecType(-1);
            this.c.getEditMusicModel().setMMusicShowRank(-1);
            C1G59.LIZJ(C1776250wDM.LIZIZ, "SoundLoop, AiMusic PreviewMusicRemove isSoundLoop = false ");
            InterfaceC716750RxG interfaceC716750RxGLIZIZ = LIZIZ();
            if (interfaceC716750RxGLIZIZ != null) {
                interfaceC716750RxGLIZIZ.RT0(null);
            }
            this.e = null;
            this.d = false;
            this.h = null;
            iLongValue = 0;
        } else {
            AVMusic aVMusic2 = this.e;
            if (aVMusic2 != null && aVMusic.id == aVMusic2.id) {
                UrlModel urlModel2 = aVMusic.playUrl;
                if (urlModel2 != null) {
                    strLIZJ = C2259911DQs.LIZJ(urlModel2);
                } else {
                    strLIZJ = null;
                }
                AVMusic aVMusic3 = this.e;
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
            InterfaceC716750RxG interfaceC716750RxGLIZIZ2 = LIZIZ();
            if (interfaceC716750RxGLIZIZ2 != null) {
                interfaceC716750RxGLIZIZ2.RT0(aVMusic);
            }
            this.d = true;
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
            C721060SAb.LIZ(C701690RXo.LJ().LIZ, str);
            aVMusic.getChorus();
            aVMusic.getPreviewStartTime();
            iLongValue = (int) ((Number) C639020OvB.LIZIZ().getFirst()).longValue();
            this.g = str;
            this.h = aVMusic;
            this.i = z5;
            this.j = z3;
            this.k = iLongValue;
            LJ(iLongValue, aVMusic, str, z5, z3);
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
        LJII(iLongValue, aVMusic, str, z5, z3);
    }
}
