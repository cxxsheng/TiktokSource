package kotlin.jvm.internal;

import X.AbstractC1633080sUR;
import X.C0G0D;
import X.C0GU1;
import X.C1337930koO;
import X.C1343670kxe;
import X.C1343680kxf;
import X.C752490TWy;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ab.FollowShotAutoPlayMusicExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.tools.download.MusicAndEffectDownload__MusicAndEffectDownloadExtensionKt$provideEffectDownloadObservable$1;
import com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicInterestViewModel;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creation.camera.AutoPlayType;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.SearchParams;
import io.reactivex.ObservableEmitter;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S1600000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS1S1600000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S1600000_28 aLambdaS1S1600000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final MusicModel musicModel = (MusicModel) aLambdaS1S1600000_28.l3;
        final MusicDetailFragmentData musicDetailFragmentData = (MusicDetailFragmentData) aLambdaS1S1600000_28.l4;
        final Context context = (Context) aLambdaS1S1600000_28.l1;
        final MusicInterestViewModel musicInterestViewModel = (MusicInterestViewModel) aLambdaS1S1600000_28.l6;
        final List list = (List) aLambdaS1S1600000_28.l5;
        final String str = aLambdaS1S1600000_28.s0;
        final Music music = (Music) aLambdaS1S1600000_28.l2;
        execute.asyncService("MusicDetail", new SimpleServiceLoadCallback() { // from class: X.0klv
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                if (!MusicDetailShootUtils.LIZ(musicModel, musicDetailFragmentData, context)) {
                    return;
                }
                Context context2 = context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                MusicDetailShootUtils.LIZLLL(service, (Activity) context2, musicModel, musicInterestViewModel.getCreationId(), musicDetailFragmentData, list, new RecordPresetResource(null, null, null, musicModel, musicDetailFragmentData.getAwemeId(), null, null, null, null, null, null, null), str, null, null, null);
                MusicDetailShootUtils.LJI(musicInterestViewModel.getCreationId(), musicDetailFragmentData, music, list, str, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1600000_28 aLambdaS1S1600000_28, Object obj) {
        final IAVEffectService iAVEffectServiceEffectService;
        IAbilityService iAbilityServiceAbilityService;
        IExternalService it = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAbilityServiceAbilityService = orNull.abilityService()) != null) {
            iAVEffectServiceEffectService = iAbilityServiceAbilityService.effectService();
        } else {
            iAVEffectServiceEffectService = null;
        }
        Effect effect = (Effect) aLambdaS1S1600000_28.l2;
        if (effect == null) {
            if (iAVEffectServiceEffectService == null) {
                return null;
            }
            final Context context = (Context) aLambdaS1S1600000_28.l1;
            final String str = aLambdaS1S1600000_28.s0;
            final Map map = (Map) aLambdaS1S1600000_28.l4;
            final AbstractC1633080sUR abstractC1633080sUR = (AbstractC1633080sUR) aLambdaS1S1600000_28.l6;
            final ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS1S1600000_28.l3;
            final ReuseMobParamModel reuseMobParamModel = (ReuseMobParamModel) aLambdaS1S1600000_28.l5;
            iAVEffectServiceEffectService.buildEffectPlatform(context, new IAVEffectService.IAVEffectReadyCallback<C0GU1>() { // from class: X.0kxm
                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
                public final void finish(C0GU1 c0gu1) {
                    C0GU1 c0gu12 = c0gu1;
                    if (c0gu12 != null) {
                        String str2 = str;
                        Intrinsics.checkNotNull(str2);
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str2);
                        final Map<String, String> map2 = map;
                        final IAVEffectService iAVEffectService = iAVEffectServiceEffectService;
                        final Context context2 = context;
                        final AbstractC1633080sUR<C1343670kxe> abstractC1633080sUR2 = abstractC1633080sUR;
                        final String str3 = str;
                        final ObservableEmitter<C1343680kxf> observableEmitter2 = observableEmitter;
                        final ReuseMobParamModel reuseMobParamModel2 = reuseMobParamModel;
                        c0gu12.LIZJ(listListOf, false, map2, new IFetchEffectListListener() { // from class: X.0kxn
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                            public final void onFail(ExceptionResult exceptionResult) {
                                ALambdaS1S1600000_28.invoke$downloadEffectRes$0(iAVEffectService, context2, abstractC1633080sUR2, str3, map2, observableEmitter2, reuseMobParamModel2, null);
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(List<Effect> list) {
                                Effect effect2;
                                List<Effect> list2 = list;
                                if (list2 != null && (effect2 = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                                    ALambdaS1S1600000_28.invoke$downloadEffectRes$0(iAVEffectService, context2, abstractC1633080sUR2, str3, map2, observableEmitter2, reuseMobParamModel2, effect2);
                                }
                            }
                        });
                    }
                }
            }, null);
            return Unit.INSTANCE;
        }
        invoke$downloadEffectRes$0(iAVEffectServiceEffectService, (Context) aLambdaS1S1600000_28.l1, (AbstractC1633080sUR) aLambdaS1S1600000_28.l6, aLambdaS1S1600000_28.s0, (Map) aLambdaS1S1600000_28.l4, (ObservableEmitter) aLambdaS1S1600000_28.l3, (ReuseMobParamModel) aLambdaS1S1600000_28.l5, effect);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1600000_28 aLambdaS1S1600000_28, Object obj) throws JSONException {
        AutoPlayType autoPlayType;
        String str;
        Boolean boolValueOf;
        String string;
        String string2;
        String speakId;
        Boolean isUseMusic;
        Boolean boolValueOf2;
        String str2;
        MainShootBizData mainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
        mainShoot.setRecordPresetResource((RecordPresetResource) aLambdaS1S1600000_28.l4);
        mainShoot.setTrackingParams(aLambdaS1S1600000_28.s0);
        mainShoot.setReuseMobParamModel((ReuseMobParamModel) aLambdaS1S1600000_28.l5);
        Lazy lazy = FollowShotAutoPlayMusicExperiment.LIZIZ;
        boolean zLIZIZ = ((C1337930koO) lazy.getValue()).LIZIZ();
        boolean zLIZ = ((C1337930koO) lazy.getValue()).LIZ();
        if (zLIZIZ) {
            if (zLIZ) {
                autoPlayType = AutoPlayType.AUTO_PLAY_TYPE_FIRST_APPLY_AND_SWITCH;
            } else {
                autoPlayType = AutoPlayType.AUTO_PLAY_TYPE_FIRST_APPLY_ONLY;
            }
        } else {
            autoPlayType = AutoPlayType.AUTO_PLAY_TYPE_DEFAULT;
        }
        mainShoot.setAutoPlayMusicType(autoPlayType);
        mainShoot.setReshootConfig(new ReshootConfig(true, Boolean.TRUE));
        mainShoot.setTranslationType(7);
        mainShoot.setNewSelectedMethod(((MusicDetailFragmentData) aLambdaS1S1600000_28.l3).getNewSelectedMethod());
        mainShoot.setMusicOrigin("single_song");
        mainShoot.setMagicReportData(C752490TWy.LIZ(((MusicDetailFragmentData) aLambdaS1S1600000_28.l3).getEnterRouteUri()));
        mainShoot.setOriginVideoLength(((MusicDetailFragmentData) aLambdaS1S1600000_28.l3).getVideoLength());
        if (((MusicDetailFragmentData) aLambdaS1S1600000_28.l3).isShowGuideText()) {
            str = "music_cover_change";
        } else {
            str = "music_detail";
        }
        mainShoot.setMusicPublishFrom(str);
        if (!((MusicDetailFragmentData) aLambdaS1S1600000_28.l3).getUseMergeMusic()) {
            mainShoot.setMusicCutStart(Integer.valueOf(((MusicDetailFragmentData) aLambdaS1S1600000_28.l3).getMusicStart()));
        }
        if (((MusicDetailFragmentData) aLambdaS1S1600000_28.l3).getCandidateMusic() != null) {
            Music candidateMusic = ((MusicDetailFragmentData) aLambdaS1S1600000_28.l3).getCandidateMusic();
            Intrinsics.checkNotNull(candidateMusic);
            mainShoot.setSimilarMusicId(candidateMusic.getMid());
        }
        Aweme aweme = (Aweme) aLambdaS1S1600000_28.l2;
        SearchParams searchParams = null;
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(aweme.isImageBeat);
        } else {
            boolValueOf = null;
        }
        mainShoot.setImageBeat(C0G0D.LIZLLL(boolValueOf));
        StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
        List<InteractStickerStruct> list = (List) aLambdaS1S1600000_28.l6;
        if (list != null) {
            Aweme aweme2 = (Aweme) aLambdaS1S1600000_28.l2;
            for (InteractStickerStruct interactStickerStruct : list) {
                if (interactStickerStruct.getType() == 24) {
                    FlashMobInfoStruct flashMobInfoStruct = interactStickerStruct.flashMobInfo;
                    if (flashMobInfoStruct != null) {
                        Intrinsics.checkNotNull(flashMobInfoStruct);
                        flashMobInfoStruct.isJoinMode = true;
                        FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStruct.flashMobInfo;
                        if (flashMobInfoStruct2 != null) {
                            if (aweme2 != null) {
                                str2 = aweme2.flashMobSpeakId;
                            } else {
                                str2 = null;
                            }
                            flashMobInfoStruct2.setSpeakId(str2);
                        }
                        FlashMobInfoStruct flashMobInfoStruct3 = interactStickerStruct.flashMobInfo;
                        if (flashMobInfoStruct3 != null) {
                            if (aweme2 != null) {
                                boolValueOf2 = Boolean.valueOf(aweme2.isUseMusic);
                            } else {
                                boolValueOf2 = null;
                            }
                            flashMobInfoStruct3.setIsUseMusic(boolValueOf2);
                        }
                        FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
                        flashMobExtraData.setMode(1);
                        FlashMobInfoStruct flashMobInfoStruct4 = interactStickerStruct.flashMobInfo;
                        Intrinsics.checkNotNull(flashMobInfoStruct4);
                        flashMobExtraData.setFlashMobId(flashMobInfoStruct4.id);
                        FlashMobInfoStruct flashMobInfoStruct5 = interactStickerStruct.flashMobInfo;
                        if (flashMobInfoStruct5 != null) {
                            speakId = flashMobInfoStruct5.getSpeakId();
                        } else {
                            speakId = null;
                        }
                        flashMobExtraData.setFlashMobSpeakId(speakId);
                        FlashMobInfoStruct flashMobInfoStruct6 = interactStickerStruct.flashMobInfo;
                        if (flashMobInfoStruct6 != null) {
                            isUseMusic = flashMobInfoStruct6.getIsUseMusic();
                        } else {
                            isUseMusic = null;
                        }
                        flashMobExtraData.setUseMusic(isUseMusic);
                        stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
                    }
                    stickerVideoConfig.setFlashMobStickerStruct(interactStickerStruct);
                } else if (interactStickerStruct.getType() == 27) {
                    stickerVideoConfig.setMusicStickerStruct(interactStickerStruct);
                }
            }
        }
        mainShoot.setStickerVideoConfig(stickerVideoConfig);
        TTSAndVCRefIDsModel ttsAndVCRefIDsModel = ((MusicDetailFragmentData) aLambdaS1S1600000_28.l3).getTtsAndVCRefIDsModel();
        if (ttsAndVCRefIDsModel != null) {
            mainShoot.setTtsVoiceIDs(ttsAndVCRefIDsModel.getTtsVoiceIDs());
            mainShoot.setTtsVoiceRefIDs(ttsAndVCRefIDsModel.getTtsVoiceRefIDs());
            mainShoot.setVcVoiceIDs(ttsAndVCRefIDsModel.getVcVoiceIDs());
            mainShoot.setVcVoiceRefIDs(ttsAndVCRefIDsModel.getVcVoiceRefIDs());
        }
        String searchParams2 = ((MusicDetailFragmentData) aLambdaS1S1600000_28.l3).getSearchParams();
        if (searchParams2 != null) {
            try {
                searchParams = (SearchParams) GsonUtil.fromJson(searchParams2, SearchParams.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ut.MusicDetailShootUtils$gotoRecordPageWithoutLoadResourceWithComposer$creation$1$3$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            mainShoot.setSearchParams(searchParams);
        }
        JSONObject jSONObject = new JSONObject();
        MusicDetailFragmentData musicDetailFragmentData = (MusicDetailFragmentData) aLambdaS1S1600000_28.l3;
        Boolean boolIsPromote = musicDetailFragmentData.isPromote();
        String str3 = "0";
        if (boolIsPromote == null || (string = Integer.valueOf(ObjectExtKt.toInt(boolIsPromote.booleanValue())).toString()) == null) {
            string = "0";
        }
        jSONObject.put("is_promote", string);
        Boolean boolIsHighFollow = musicDetailFragmentData.isHighFollow();
        if (boolIsHighFollow != null && (string2 = Integer.valueOf(ObjectExtKt.toInt(boolIsHighFollow.booleanValue())).toString()) != null) {
            str3 = string2;
        }
        jSONObject.put("is_high_follow", str3);
        mainShoot.setMusicChartParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Boolean bool = (Boolean) aLambdaS1S1600000_28.l1;
        if (bool != null) {
            mainShoot.setEnableAutoApplyEffect(Boolean.valueOf(bool.booleanValue()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1600000_28(MusicModel musicModel, MusicModel musicModel2, MusicDetailFragmentData musicDetailFragmentData, Context context, MusicInterestViewModel musicInterestViewModel, List<? extends InteractStickerStruct> list, String str, Music music) {
        super(1);
        this.$t = music;
        this.l3 = musicModel;
        this.l4 = musicModel2;
        this.l1 = musicDetailFragmentData;
        this.l6 = context;
        this.l5 = musicInterestViewModel;
        this.s0 = list;
        this.l2 = str;
    }

    public static final void invoke$downloadEffectRes$0(final IAVEffectService iAVEffectService, Context context, final AbstractC1633080sUR<C1343670kxe> abstractC1633080sUR, final String str, final Map<String, String> map, final ObservableEmitter<C1343680kxf> observableEmitter, final ReuseMobParamModel reuseMobParamModel, final Effect effect) {
        if (iAVEffectService != null) {
            iAVEffectService.buildEffectPlatform(context, new IAVEffectService.IAVEffectReadyCallback<C0GU1>() { // from class: X.0kxl
                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
                public final void finish(C0GU1 c0gu1) {
                    C0GU1 c0gu12 = c0gu1;
                    if (c0gu12 != null) {
                        abstractC1633080sUR.onNext(new C1343670kxe(-101, 0, -1L, effect));
                        if (c0gu12.LJJIIJZLJL(effect, true, false)) {
                            MusicAndEffectDownload__MusicAndEffectDownloadExtensionKt$provideEffectDownloadObservable$1.LIZIZ(observableEmitter, reuseMobParamModel, effect);
                            return;
                        }
                        final AbstractC1633080sUR<C1343670kxe> abstractC1633080sUR2 = abstractC1633080sUR;
                        final ObservableEmitter<C1343680kxf> observableEmitter2 = observableEmitter;
                        final ReuseMobParamModel reuseMobParamModel2 = reuseMobParamModel;
                        IEffectDownloadProgressListener iEffectDownloadProgressListener = new IEffectDownloadProgressListener() { // from class: X.0kxk
                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(Effect effect2) {
                                Effect effect3 = effect2;
                                Intrinsics.checkNotNullParameter(effect3, "effect");
                                MusicAndEffectDownload__MusicAndEffectDownloadExtensionKt$provideEffectDownloadObservable$1.LIZIZ(observableEmitter2, reuseMobParamModel2, effect3);
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onStart(Effect effect2) {
                                Intrinsics.checkNotNullParameter(effect2, "effect");
                                abstractC1633080sUR2.onNext(new C1343670kxe(-101, -102, effect2, 8));
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onFail(Effect effect2, ExceptionResult e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                MusicAndEffectDownload__MusicAndEffectDownloadExtensionKt$provideEffectDownloadObservable$1.LIZ(observableEmitter2, reuseMobParamModel2, effect2, e);
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                            public final void onProgress(Effect effect2, int i, long j) {
                                Intrinsics.checkNotNullParameter(effect2, "effect");
                                abstractC1633080sUR2.onNext(new C1343670kxe(-101, i, j, effect2));
                            }
                        };
                        Effect effect2 = effect;
                        if (effect2 != null) {
                            iAVEffectService.downloadEffectWithMusic(effect2, c0gu12, iEffectDownloadProgressListener);
                            return;
                        }
                        IAVEffectService iAVEffectService2 = iAVEffectService;
                        String str2 = str;
                        Intrinsics.checkNotNull(str2);
                        iAVEffectService2.fetchEffectResource(str2, true, map, c0gu12, iEffectDownloadProgressListener);
                    }
                }
            }, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1600000_28(Effect effect, Effect effect2, Context context, String str, Map<String, String> map, AbstractC1633080sUR<C1343670kxe> abstractC1633080sUR, ObservableEmitter<C1343680kxf> observableEmitter, ReuseMobParamModel reuseMobParamModel) {
        super(1);
        this.$t = reuseMobParamModel;
        this.l2 = effect;
        this.l1 = effect2;
        this.s0 = context;
        this.l4 = str;
        this.l6 = map;
        this.l3 = abstractC1633080sUR;
        this.l5 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1600000_28(RecordPresetResource recordPresetResource, RecordPresetResource recordPresetResource2, String str, ReuseMobParamModel reuseMobParamModel, MusicDetailFragmentData musicDetailFragmentData, Aweme aweme, List<? extends InteractStickerStruct> list, Boolean bool) {
        super(1);
        this.$t = bool;
        this.l4 = recordPresetResource;
        this.s0 = recordPresetResource2;
        this.l5 = str;
        this.l3 = reuseMobParamModel;
        this.l2 = musicDetailFragmentData;
        this.l6 = aweme;
        this.l1 = list;
    }
}
