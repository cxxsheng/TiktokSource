package com.ss.android.ugc.aweme.music.tools;

import X.C1093580eSH;
import X.C1281390jLC;
import X.C1336620kmH;
import X.C1337100kn3;
import X.C1337820koD;
import X.C1337900koL;
import X.C1652006Sd;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS22S1100100_28;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS42S1300000_9;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailBottomController {
    public final FragmentActivity LIZ;
    public final MusicDetailFragmentData LIZIZ;
    public final C1337820koD LIZJ;
    public final ViewModelProvider LIZLLL;
    public long LJ;
    public String LJFF;
    public MDMusic LJI;
    public DoubleBallLoadingDialog LJII;
    public long LJIIIIZZ;
    public String LJIIIZ;
    public List<String> LJIIJ;
    public Boolean LJIIJJI;
    public final HashMap<String, String> LJIIL;
    public MusicDetail LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;

    public final void LIZ() {
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.LJII;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isShowing()) {
            try {
                DoubleBallLoadingDialog doubleBallLoadingDialog2 = this.LJII;
                if (doubleBallLoadingDialog2 != null) {
                    doubleBallLoadingDialog2.dismiss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.t.mus19", "dispro2di", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LJII = null;
        }
    }

    public final Effect LJFF() {
        Effect effect = this.LIZJ.LIZLLL;
        if (effect == null || (!Intrinsics.areEqual(effect.getEffectId(), this.LJIIIZ) && !Intrinsics.areEqual(effect.getOriginal_effect_id(), this.LJIIIZ))) {
            return null;
        }
        return effect;
    }

    public final void LJ() {
        Integer numValueOf;
        String str;
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).xRtcSDKAbilityService().getClass();
        Integer numValueOf2 = null;
        if (XrtcProxyServiceImpl.LJJIJ().LJIIJJI()) {
            DuxToast.showToast(this.LIZ, R.string.__res_0x7f115fde, (Drawable) null);
            return;
        }
        this.LJFF = UUID.randomUUID().toString();
        C1281390jLC c1281390jLC = new C1281390jLC("music_detail_page", "handleShareMusicToStoryClick", "音乐详情页");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.execute(new ALambdaS912S0100000_28(this, 261));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
        eventMapBuilderNewBuilder.appendParam("from_group_id", this.LIZIZ.getAwemeId());
        eventMapBuilderNewBuilder.appendParam("music_id", this.LIZIZ.getMusicId());
        eventMapBuilderNewBuilder.appendParam("enter_method", "music_detail");
        Boolean boolIsPromote = this.LIZIZ.isPromote();
        if (boolIsPromote != null) {
            numValueOf = Integer.valueOf(ObjectExtKt.toInt(boolIsPromote.booleanValue()));
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_promote", numValueOf);
        Boolean boolIsHighFollow = this.LIZIZ.isHighFollow();
        if (boolIsHighFollow != null) {
            numValueOf2 = Integer.valueOf(ObjectExtKt.toInt(boolIsHighFollow.booleanValue()));
        }
        eventMapBuilderNewBuilder.appendParam("is_high_follow", numValueOf2);
        eventMapBuilderNewBuilder.appendParam("share_to_story_type", "music");
        MDMusic mDMusic = this.LJI;
        if (mDMusic != null && mDMusic.isOriginalSound()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_original_song", str);
        eventMapBuilderNewBuilder.appendParam("share_to_story_enter_from", this.LIZIZ.getFrom());
        if (this.LIZIZ.getCandidateMusic() != null) {
            eventMapBuilderNewBuilder.appendParam("is_similar_music", 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_similar_music", 0);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1093580eSH.LIZIZ.LJFF().cacheMob(this.LIZ, mapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_to_diary", mapBuilder, "com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController", "com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController", "doShareMusicToStory", "()V", "0");
    }

    public final void LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        MDMusic mDMusic = this.LJI;
        if (mDMusic == null) {
            return;
        }
        Intrinsics.checkNotNull(mDMusic);
        MusicModel musicModelConvertToMusicModel = mDMusic.convertToMusicModel();
        C1281390jLC c1281390jLC = new C1281390jLC("music_detail_page", "handleOneClickFilmAction", "音乐详情页");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.execute(new ALambdaS42S1300000_9(musicModelConvertToMusicModel, this, schema, c1281390jLC, 1));
    }

    public final void LIZLLL(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        MDMusic mDMusic = this.LJI;
        if (mDMusic == null) {
            return;
        }
        Intrinsics.checkNotNull(mDMusic);
        MusicModel musicModelConvertToMusicModel = mDMusic.convertToMusicModel();
        C1281390jLC c1281390jLC = new C1281390jLC("music_detail_page", "handleStartRecordClick", "音乐详情页");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.execute(new ALambdaS42S1300000_9(musicModelConvertToMusicModel, this, schema, c1281390jLC, 2));
    }

    public final void LJIIIIZZ(C1337100kn3 bottomView) {
        Intrinsics.checkNotNullParameter(bottomView, "bottomView");
        ((C1336620kmH) this.LJIILJJIL.getValue()).a.observe(this.LIZ, new C1652006Sd(new ALambdaS912S0100000_28(bottomView, 263)));
    }

    public static ShareContext LJI(String str) {
        Bundle bundle = new Bundle();
        C1337900koL c1337900koLLJIIIIZZ = DspMusicSettings.LJIIJ().LJIIIIZZ();
        C1337900koL.LJ.getClass();
        if (c1337900koLLJIIIIZZ == null) {
            c1337900koLLJIIIIZZ = new C1337900koL();
        }
        if (c1337900koLLJIIIIZZ.LIZ() == null) {
            c1337900koLLJIIIIZZ.LJ();
        }
        if (c1337900koLLJIIIIZZ.LIZJ() == null) {
            c1337900koLLJIIIIZZ.LJI();
        }
        if (c1337900koLLJIIIIZZ.LIZLLL() == null) {
            c1337900koLLJIIIIZZ.LJII();
        }
        if (c1337900koLLJIIIIZZ.LIZIZ() == null) {
            c1337900koLLJIIIIZZ.LJFF();
        }
        bundle.putString("_aweme_open_sdk_params_client_key", c1337900koLLJIIIIZZ.LIZ());
        if (str != null) {
            bundle.putString("_aweme_open_sdk_params_state", str);
        }
        ShareContext shareContext = new ShareContext(bundle);
        shareContext.mNeedShowDialog = false;
        return shareContext;
    }

    public final void LIZJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LJ < 1000) {
            return;
        }
        this.LJFF = creationId;
        C1281390jLC c1281390jLC = new C1281390jLC("music_detail_page", "handleStartRecordClick", "音乐详情页");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.execute(new ALambdaS22S1100100_28(this, jCurrentTimeMillis, creationId, 1));
    }

    public final void LJII(MusicModel musicModel, Bundle bundle) {
        C1281390jLC c1281390jLC = new C1281390jLC("music_detail_page", "goToMusicStareCompose", "音乐详情页");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        asyncServiceAsyncSpi.execute(new ALambdaS251S0300000_28(this, musicModel, bundle, 13));
    }

    public MusicDetailBottomController(FragmentActivity activity, MusicDetailFragmentData pageData, C1337820koD downloadHelper, ViewModelProvider viewModelProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(downloadHelper, "downloadHelper");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.LIZ = activity;
        this.LIZIZ = pageData;
        this.LIZJ = downloadHelper;
        this.LIZLLL = viewModelProvider;
        this.LJIIL = new HashMap<>();
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 438));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 439));
    }
}
