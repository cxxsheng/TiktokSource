package com.ss.android.ugc.aweme.tools.draftui.draftbox.utils;

import X.C2268221DjV;
import X.C2317371Fga;
import X.C545340LKf;
import X.C545480LKt;
import X.C701580RXd;
import X.C701690RXo;
import X.C702250RZs;
import X.C702680RaZ;
import X.C756900Tfp;
import X.C757940ThV;
import X.InterfaceC679930Qey;
import X.InterfaceC704170Rcy;
import X.InterfaceC744940T3x;
import Y.AActionS582S0100000_18;
import Y.ACListenerS46S0100000_9;
import Y.AConsumerS105S0100000_18;
import Y.AFunctionS451S0100000_18;
import Y.AOSubscribeS85S1100000_18;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMusicHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.album.SearchTagConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class ReopenRecordNavigatorByDataProvider {
    public final Activity LIZ;
    public final InterfaceC744940T3x LIZIZ;
    public final Function0<Unit> LIZJ;
    public final int LIZLLL;
    public final InterfaceC704170Rcy LJ;
    public final AVMusic LJFF;
    public final Integer LJI;
    public final String LJII;
    public Disposable LJIIIIZZ;

    public final void LIZ() {
        Intent intent = new Intent();
        intent.addFlags(335544320);
        Activity activity = this.LIZ;
        C2268221DjV.LIZ().getApplicationService().getClass();
        intent.setClass(activity, MainActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intent);
    }

    public final void LIZIZ() {
        Observable<C545340LKf> observableJust;
        String str;
        Observable observableOnErrorReturn;
        List listSplit$default;
        if (!((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().checkIsAlreadyPublished(this.LIZ)) {
            LIZ();
            return;
        }
        if (ActivityStack.isAppBackGround()) {
            ToolsLogUtil.LIZLLL("app is running background, go to mainActivity.");
            LIZ();
            return;
        }
        if (this.LIZLLL == 1) {
            if (!C2268221DjV.LIZ().LJIILLIIL().closeVideoRecordPage()) {
                ToolsLogUtil.LIZLLL("go to record failed, due to record page is recycled by system.");
                LIZ();
                return;
            }
            InterfaceC704170Rcy interfaceC704170Rcy = this.LJ;
            if (interfaceC704170Rcy != null) {
                interfaceC704170Rcy.V81();
            }
            Class<? extends FragmentActivity> clsLIZJ = C2268221DjV.LIZ().LJLJJLL().LIZJ();
            if (clsLIZJ != null) {
                C2317371Fga.LJJIJ.LIZ(clsLIZJ);
            }
        }
        Activity activity = this.LIZ;
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ.LIZJ = this.LIZ.getString(R.string.__res_0x7f11854f);
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS46S0100000_9(this, 48);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1011, creativeStyleProgressBuilder);
        C701690RXo.LJ().LJI(this.LJFF, false);
        AVMusic aVMusic = this.LJFF;
        if (aVMusic != null && aVMusic.getMid() != null) {
            Activity activity2 = this.LIZ;
            AVMusic aVMusic2 = this.LJFF;
            Intrinsics.checkNotNull(aVMusic2);
            observableJust = DraftMusicHelper.LIZ(activity2, aVMusic2, interfaceC679930QeyLIZ);
        } else {
            observableJust = null;
        }
        String str2 = this.LJII;
        if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty()) {
            str = (String) CollectionsKt___CollectionsKt.last(listSplit$default);
        } else {
            str = "";
        }
        if (str.length() == 0) {
            observableOnErrorReturn = null;
        } else {
            observableOnErrorReturn = Observable.create(new AOSubscribeS85S1100000_18(this, str, 1)).onErrorReturn(new AFunctionS451S0100000_18(AFLambdaS375S0000000_18.get$arr$(184), 11));
        }
        if (observableJust == null && observableOnErrorReturn == null) {
            LIZJ(new C757940ThV(new C545340LKf(null, null, null, null), new C545480LKt(null, null)));
            return;
        }
        if (observableJust == null) {
            observableJust = Observable.just(new C545340LKf(null, null, null, null));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        }
        if (observableOnErrorReturn == null) {
            observableOnErrorReturn = Observable.just(new C545480LKt(null, null));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "just(...)");
        }
        interfaceC679930QeyLIZ.show();
        final AFLambdaS431S0000000_18 aFLambdaS431S0000000_18 = AFLambdaS431S0000000_18.get$arr$(8);
        this.LJIIIIZZ = Observable.zip(observableJust, observableOnErrorReturn, new BiFunction(aFLambdaS431S0000000_18) { // from class: X.0ThX
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS431S0000000_18, "function");
                this.LIZ = aFLambdaS431S0000000_18;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS582S0100000_18(interfaceC679930QeyLIZ, 2)).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 429), 39), new AConsumerS105S0100000_18((Function1) new ALambdaS893S0100000_9(this, 758), 39));
    }

    public final void LIZJ(C757940ThV c757940ThV) {
        AlbumComposer album;
        Creation creationSr;
        AlbumComposer album2;
        SearchTagConfig searchTagConfig;
        FeatureConfig featureConfig;
        VideoPublishEditModel videoPublishEditModel;
        CreationData creationData;
        C545340LKf c545340LKf;
        AVMusicWaveBean aVMusicWaveBean;
        C545480LKt c545480LKt;
        Effect effect;
        Intent intent = new Intent();
        intent.putExtra("music_start", this.LJI);
        intent.putExtra("translation_type", 1);
        if (c757940ThV != null && (c545480LKt = c757940ThV.LIZIZ) != null && (effect = c545480LKt.LIZ) != null) {
            Intrinsics.checkNotNull(effect, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("first_sticker", (Parcelable) effect);
            Effect effect2 = c545480LKt.LIZ;
            Intrinsics.checkNotNull(effect2);
            intent.putExtra("reuse_sticker_ids", CollectionsKt__CollectionsKt.arrayListOf(effect2.getEffectId()));
        }
        int i = this.LIZLLL;
        if (i == 1) {
            this.LIZIZ.getEditReportModel().setEnterFrom("edit_draft_back");
        } else if (i == 0) {
            this.LIZIZ.getEditReportModel().setEnterFrom("record_draft_back");
        }
        intent.putExtra("extra_start_record_time", System.currentTimeMillis());
        intent.putExtra("extra_from_save_draft_back_to_record", true);
        if (c757940ThV != null && (c545340LKf = c757940ThV.LIZ) != null && (aVMusicWaveBean = c545340LKf.LIZ) != null) {
            intent.putExtra("music_wave_data", aVMusicWaveBean);
        }
        intent.putExtra("restore", 0);
        EditReportModel editReportModel = this.LIZIZ.getEditReportModel();
        if (editReportModel != null) {
            editReportModel.setFlashMobStruct(null);
        }
        C702680RaZ.LJIIIIZZ(intent, this.LIZIZ.getEditReportModel());
        intent.putExtra("creation_id", UUID.randomUUID().toString());
        if (this.LIZIZ.getEditContextModel().getShootMode() == 26) {
            intent.putExtra("record_default_tab", 17);
        } else if (this.LIZIZ.dj()) {
            intent.putExtra("record_default_tab", 18);
        }
        C701580RXd.LIZ = null;
        InterfaceC744940T3x interfaceC744940T3x = this.LIZIZ;
        ChallengeCenter challengeCenterLJJIIZ = interfaceC744940T3x.LJJIIZ();
        if (challengeCenterLJJIIZ != null) {
            for (AVChallenge aVChallenge : challengeCenterLJJIIZ.getChallenges(IChallengeCenter.Status.EDIT)) {
                if (challengeCenterLJJIIZ.removeChallenge(aVChallenge)) {
                    BaseShortVideoContext baseShortVideoContextRi = interfaceC744940T3x.Ri();
                    if ((baseShortVideoContextRi instanceof CreationData) && (creationData = (CreationData) baseShortVideoContextRi) != null) {
                        CreationReviewerExtKt.a0(creationData, aVChallenge);
                    }
                    BaseShortVideoContext baseShortVideoContextRi2 = interfaceC744940T3x.Ri();
                    if ((baseShortVideoContextRi2 instanceof VideoPublishEditModel) && (videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContextRi2) != null) {
                        videoPublishEditModel.removeTitleAndChallenge(aVChallenge);
                    }
                }
            }
        }
        AVChallenge recordChallenge = this.LIZIZ.getRecordChallenge();
        if (!(recordChallenge instanceof Parcelable)) {
            recordChallenge = null;
        }
        intent.putExtra("extra_open_record_challenge", (Parcelable) recordChallenge);
        C701690RXo.LJ().LIZLLL = null;
        C701690RXo.LJ().LJ = null;
        C701690RXo.LJ().LJFF = null;
        InterfaceC744940T3x interfaceC744940T3x2 = this.LIZIZ;
        Creation creationSr2 = interfaceC744940T3x2.sr();
        if (creationSr2 != null && (featureConfig = creationSr2.getFeatureConfig()) != null && Intrinsics.areEqual(featureConfig.getInMainShoot(), Boolean.TRUE)) {
            intent.putExtra("select_social_story", true);
        } else {
            Creation creationSr3 = interfaceC744940T3x2.sr();
            if (creationSr3 != null && (album = creationSr3.getAlbum()) != null && album.getSearchTagConfig() != null && (creationSr = interfaceC744940T3x2.sr()) != null && (album2 = creationSr.getAlbum()) != null && (searchTagConfig = album2.getSearchTagConfig()) != null) {
                intent.putExtra("extra_refill_album_search_tag", (Parcelable) searchTagConfig);
            }
        }
        C702250RZs.LIZ(intent, this.LIZIZ.getEditReportModel().getShootWay());
        int i2 = this.LIZLLL;
        if (i2 != 0) {
            if (i2 != 1) {
                LIZ();
                return;
            }
            intent.addFlags(335544320);
            if (!this.LIZIZ.dj()) {
                if (Intrinsics.areEqual(Boolean.TRUE, this.LIZIZ.Hq().isFromFragmentRecordPage()) && ToolVideoRecordFragment.LIZ() && ActivityStack.getMainActivity() != null) {
                    C756900Tfp.LIZ().LJI(this.LIZ, intent);
                } else {
                    C756900Tfp.LIZ().LJIIJJI(this.LIZ, intent);
                }
            }
            this.LIZ.overridePendingTransition(0, 0);
            this.LIZJ.invoke();
            return;
        }
        this.LIZJ.invoke();
        if (Intrinsics.areEqual(Boolean.TRUE, this.LIZIZ.Hq().isFromFragmentRecordPage()) && ToolVideoRecordFragment.LIZ() && ActivityStack.getMainActivity() != null) {
            C756900Tfp.LIZ().LJI(this.LIZ, intent);
        } else {
            C756900Tfp.LIZ().LJIIJJI(this.LIZ, intent);
        }
        this.LIZ.overridePendingTransition(0, 0);
    }

    public ReopenRecordNavigatorByDataProvider(Activity context, InterfaceC704170Rcy interfaceC704170Rcy, AwemeDraft draft, InterfaceC744940T3x model, Function0 activityFinisher) {
        AVMusic aVMusicM967clone;
        int iLJJZZIII;
        Pair pair;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(activityFinisher, "activityFinisher");
        this.LIZ = context;
        this.LIZIZ = model;
        this.LIZJ = activityFinisher;
        this.LIZLLL = 1;
        this.LJ = interfaceC704170Rcy;
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "ReopenRecordNavigatorByDataProvider_<init>_handler");
        if (draft.LLJJIII()) {
            pair = new Pair(null, 0);
        } else {
            AVMusic aVMusicLJJZ = draft.LJJZ();
            if (aVMusicLJJZ != null) {
                aVMusicM967clone = aVMusicLJJZ.m967clone();
                if (aVMusicM967clone != null) {
                    aVMusicM967clone.setMusicPriority(99);
                    aVMusicM967clone.musicType = 1;
                    C701690RXo.LJ().LJI(aVMusicM967clone, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toVideoRecord() called with: path = [");
                    sb.append(aVMusicM967clone.getPath());
                    sb.append("], context = [], musicModel = [");
                    sb.append(aVMusicM967clone);
                    sb.append("], start = [");
                    sb.append(draft.LJJZZIII());
                    sb.append(']');
                    CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
                    iLJJZZIII = draft.LJJZZIII();
                }
                pair = new Pair(aVMusicM967clone, Integer.valueOf(iLJJZZIII));
            } else {
                aVMusicM967clone = null;
            }
            iLJJZZIII = 0;
            pair = new Pair(aVMusicM967clone, Integer.valueOf(iLJJZZIII));
        }
        this.LJFF = (AVMusic) pair.getFirst();
        this.LJI = (Integer) pair.getSecond();
        String strLLFFF = draft.LLFFF();
        this.LJII = (strLLFFF == null || StringsKt__StringsKt.isBlank(strLLFFF) || TextUtils.equals(strLLFFF, "0")) ? "" : strLLFFF;
    }
}
