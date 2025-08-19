package com.ss.android.ugc.aweme.social;

import X.C0GHO;
import X.C0LBU;
import X.C0LBV;
import X.C0LBX;
import X.C0LCE;
import X.C0RE4;
import X.C0S8H;
import X.C2252381Cz3;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C420420GTt;
import X.C424410Gdo;
import X.C424420Gdp;
import X.C430240GnD;
import X.C500770Jdg;
import X.C505080Jkd;
import X.C505290Jky;
import X.C542950LBa;
import X.C543030LBi;
import X.C750130TNw;
import X.InterfaceC497690JWy;
import X.InterfaceC499970JcO;
import X.InterfaceC679930Qey;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.ToolAddScTextRootScene;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.IComposerSafeCheckService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.IOldSchemaCheckService;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.camera.DuetMovieCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigCompat;
import com.ss.android.ugc.aweme.services.composer.common.InspireEffectAlbumModel;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.composer.common.PublishSettingCompat;
import com.ss.android.ugc.aweme.services.composer.common.StartPage;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.IComposerDaftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.publish.ISilentPublishJob;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishJob;
import com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraCreatePortraitOnlyWithCheckJumper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.StartPublishPageFrom;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.creationrouter.MvDataRouter;
import com.ss.android.ugc.aweme.social.creationrouter.OpenAlbumOnlyRouter;
import com.ss.android.ugc.aweme.social.creationrouter.OpenTextPageRouter;
import com.ss.android.ugc.aweme.social.log.ComposerLogUtils;
import com.ss.android.ugc.aweme.social.schemacheck.ComposerSafeCheckService;
import com.ss.android.ugc.aweme.social.schemacheck.OldSchemaCheckDialog;
import com.ss.android.ugc.aweme.social.tools.ComposerToolsService;
import com.ss.android.ugc.aweme.social.track.TrackingContextExtKt$asTrackingContext$1;
import com.ss.android.ugc.aweme.social.util.ComposerMobUtilKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.EditorResource;
import com.ss.ugc.aweme.creation.AIGCConfig;
import com.ss.ugc.aweme.creation.AIScene;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.DuetMovie;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creation.publish.PublishSettings;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.effect.EditorAIGCEffect;
import com.ss.ugc.aweme.effect.EditorEffect;
import com.ss.ugc.aweme.music.Music;
import dmt.av.video.router.CreativeRouterBlockManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS0S01000000_12;
import kotlin.jvm.internal.ALambdaS0S01100000_12;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS188S1100000_12;
import kotlin.jvm.internal.ALambdaS1S0800000_9;
import kotlin.jvm.internal.ALambdaS1S0900000_9;
import kotlin.jvm.internal.ALambdaS25S0500000_12;
import kotlin.jvm.internal.ALambdaS2S0700000_9;
import kotlin.jvm.internal.ALambdaS2S0800000_12;
import kotlin.jvm.internal.ALambdaS2S0900000_12;
import kotlin.jvm.internal.ALambdaS35S1400000_9;
import kotlin.jvm.internal.ALambdaS3S0400100_12;
import kotlin.jvm.internal.ALambdaS3S0700000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.ALambdaS9S0600000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ComposerServiceImpl implements IComposerService, C0LBX {
    public static final ComposerServiceImpl LJI = new ComposerServiceImpl();
    public static volatile ComposerServiceImpl LJII;
    public final C543030LBi LIZ = new C543030LBi();
    public final C505290Jky LIZIZ = new C505290Jky();
    public final List<C0LBV> LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public InterfaceC679930Qey LJFF;

    public static ComposerServiceImpl LJII() {
        if (LJII == null) {
            synchronized (ComposerServiceImpl.class) {
                if (LJII == null) {
                    LJII = new ComposerServiceImpl();
                }
            }
        }
        return LJII;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final IComposerSafeCheckService getComposerSafeCheckService() {
        return ComposerSafeCheckService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final ICallbackService callbackService() {
        C505080Jkd c505080Jkd = C505080Jkd.LJ;
        return C505080Jkd.LJ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final IOldSchemaCheckService getOldSchemaCheckService() {
        return new IOldSchemaCheckService() { // from class: X.08gN
            @Override // com.ss.android.ugc.aweme.services.composer.IOldSchemaCheckService
            public final boolean needCheckSchema(String schema, Uri uri) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(uri, "uri");
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                if (!(listEmptyList instanceof Collection) || !listEmptyList.isEmpty()) {
                    Iterator it = listEmptyList.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) it.next(), (CharSequence) schema, false, 2, (Object) null)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IOldSchemaCheckService
            public final void showCheckDialog(Context context, final Function0<Unit> onContinue) {
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(onContinue, "onContinue");
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    Activity validTopActivity2 = ActivityStack.getValidTopActivity();
                    Intrinsics.checkNotNullExpressionValue(validTopActivity2, "getValidTopActivity(...)");
                    OldSchemaCheckDialog oldSchemaCheckDialog = new OldSchemaCheckDialog(validTopActivity2, new AnonymousClass0540() { // from class: X.08gO
                        @Override // X.AnonymousClass0540
                        public final void LIZ() {
                            onContinue.invoke();
                        }
                    });
                    Activity validTopActivity3 = ActivityStack.getValidTopActivity();
                    Intrinsics.checkNotNullExpressionValue(validTopActivity3, "getValidTopActivity(...)");
                    C08GU.LIZ(validTopActivity3, oldSchemaCheckDialog, supportFragmentManager, false);
                    return;
                }
                onContinue.invoke();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final IComposerToolsService toolsService() {
        ComposerToolsService composerToolsService = ComposerToolsService.LIZLLL;
        return ComposerToolsService.LIZLLL;
    }

    public final void LJIIIZ() {
        InterfaceC679930Qey interfaceC679930Qey = this.LJFF;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        this.LJFF = null;
        this.LIZLLL = false;
    }

    public ComposerServiceImpl() {
        Map<TrackParamsCondition, List<String>> mapLIZIZ;
        ArrayList arrayList = new ArrayList();
        this.LIZJ = arrayList;
        arrayList.add(new MvDataRouter());
        arrayList.add(new C0LBV() { // from class: X.0GRE
            @Override // X.C0LBV
            public final boolean LIZ(Creation creation) {
                Intrinsics.checkNotNullParameter(creation, "creation");
                return false;
            }

            @Override // X.C0LBV
            public final boolean LIZIZ(Creation creation) {
                Intrinsics.checkNotNullParameter(creation, "creation");
                DataConfig dataConfig = creation.getDataConfig();
                if (dataConfig != null && dataConfig.getAigcConfig() != null) {
                    return true;
                }
                return false;
            }

            @Override // X.C0LBV
            public final void LIZJ(Activity activity, Creation creation) {
                DataConfig dataConfig;
                AIGCConfig aigcConfig;
                BizData bizData;
                final String shootWay;
                final String enterFrom;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(creation, "creation");
                if ((activity instanceof FragmentActivity) && (dataConfig = creation.getDataConfig()) != null && (aigcConfig = dataConfig.getAigcConfig()) != null && (bizData = creation.getBizData()) != null && (shootWay = bizData.getShootWay()) != null && aigcConfig.getAiScene() == AIScene.THIRD_PARTY_APP_CREATE_TO_MANAGE_PORTRAIT) {
                    if (aigcConfig.getExternalUid() != null && Intrinsics.areEqual(aigcConfig.getExternalUid(), C2268221DjV.LIZ().getAccountService().getCurrentUserID())) {
                        final FragmentActivity fragmentActivity = (FragmentActivity) activity;
                        BizData bizData2 = creation.getBizData();
                        if (bizData2 != null) {
                            enterFrom = bizData2.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        final String aiEntrance = aigcConfig.getAiEntrance();
                        if (aiEntrance == null) {
                            aiEntrance = shootWay;
                        }
                        new AIGCLoraCreatePortraitOnlyWithCheckJumper(C0GLL.LIZ(fragmentActivity, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), new C0GMP(new AICreationLoraCreatePortraitOnly(false, shootWay, enterFrom, (String) null, C091V.LIZIZ(fragmentActivity, new IAIGCLoraService.ICreateModelCallback() { // from class: com.ss.android.ugc.aweme.social.creationrouter.AIGCConfigRouter$registerCallbackAndJumpToCreatePortrait$callback$1
                            @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                            public void onFailed(Integer num) {
                            }

                            @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                            public boolean onPause(String str, Function0<Unit> continuation) {
                                Intrinsics.checkNotNullParameter(continuation, "continuation");
                                continuation.invoke();
                                return false;
                            }

                            @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                            public void onSuccess(String str, AiPortraitModelListResponse aiPortraitModelListResponse) {
                                if (aiPortraitModelListResponse != null && aiPortraitModelListResponse.getStatusCodeImpl() == 0 && C0GHO.LJ(aiPortraitModelListResponse) != null) {
                                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "//tools/ai_creation/portrait");
                                    smartRouteBuildRoute.withParam("force_dark", false);
                                    smartRouteBuildRoute.withParam("enter_from", enterFrom);
                                    smartRouteBuildRoute.withParam("shoot_way", shootWay);
                                    smartRouteBuildRoute.withParam("ai_entrance", aiEntrance);
                                    smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponse);
                                    smartRouteBuildRoute.open();
                                }
                            }
                        }), (IAIGCLoraService.Business) null, 104), 0, "create_role", null, false, 26)).LIZ();
                        return;
                    }
                    if (!Intrinsics.areEqual(shootWay, "xiangsu_to_create_ai_portrait")) {
                        return;
                    }
                    CreativeStyleToastFactory.LIZJ(activity, "像塑与抖音登录账号不一致");
                }
            }
        });
        arrayList.add(new C0LBV() { // from class: X.0kxT
            @Override // X.C0LBV
            public final boolean LIZ(Creation creation) {
                Intrinsics.checkNotNullParameter(creation, "creation");
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
            @Override // X.C0LBV
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZIZ(com.ss.android.ugc.aweme.services.composer.common.Creation r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "creation"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    com.ss.ugc.aweme.creation.DataConfig r1 = r5.getDataConfig()
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.services.composer.common.DataConfigCompat
                    r3 = 0
                    if (r0 == 0) goto L16
                    com.ss.android.ugc.aweme.services.composer.common.DataConfigCompat r1 = (com.ss.android.ugc.aweme.services.composer.common.DataConfigCompat) r1
                    if (r1 == 0) goto L16
                    com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo r3 = r1.getAiCreationStickerInfo()
                L16:
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.AigcPlusRecordEnterMainCameraOrAlbumFix.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    r2 = 1
                    if (r0 == 0) goto L64
                    if (r3 == 0) goto L72
                    java.lang.Boolean r0 = r3.isAI()
                    if (r0 == 0) goto L64
                    if (r3 == 0) goto L72
                    java.lang.Boolean r1 = r3.isAI()
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                L39:
                    com.ss.android.ugc.aweme.services.outside.IAvOutsideService r0 = com.ss.android.ugc.aweme.AvOutsideServiceImpl.LIZ()
                    com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService r0 = r0.abTestService()
                    boolean r0 = r0.abAICreationEnable()
                    if (r0 == 0) goto L72
                    if (r1 == 0) goto L72
                    java.lang.String r0 = r3.getAiCreationStickerId()
                    boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
                    if (r0 == 0) goto L72
                    java.lang.String r1 = r3.getInitialNavigationPage()
                    com.ss.android.ugc.aweme.aicreation.AIGCInitialNavigationPage r0 = com.ss.android.ugc.aweme.aicreation.AIGCInitialNavigationPage.Record
                    java.lang.String r0 = r0.getValue()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L72
                    return r2
                L64:
                    if (r3 == 0) goto L72
                    boolean r0 = r3.isAIGCSticker()
                    if (r0 != r2) goto L6e
                    r1 = 1
                    goto L39
                L6e:
                    r1 = 0
                    if (r3 == 0) goto L72
                    goto L39
                L72:
                    r2 = 0
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1343560kxT.LIZIZ(com.ss.android.ugc.aweme.services.composer.common.Creation):boolean");
            }

            @Override // X.C0LBV
            public final void LIZJ(final Activity activity, final Creation creation) {
                MainShootBizData mainShootBizData;
                final AICreationStickerInfo aiCreationStickerInfo;
                final Effect effect;
                final String string;
                final String string2;
                Object value;
                LoraUgcPrompt loraUgcPrompt;
                DataConfigCompat dataConfigCompat;
                DataConfigCompat dataConfigCompat2;
                BizDataCompat bizDataCompat;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(creation, "creation");
                final BizData bizData = creation.getBizData();
                Intrinsics.checkNotNull(bizData);
                if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
                    mainShootBizData = bizDataCompat.getMainShootBizData();
                } else {
                    mainShootBizData = null;
                }
                RecordPresetResource recordPresetResource = new RecordPresetResource(null, null, null, null, null, null, null, null, null, null, null, null);
                if (mainShootBizData != null && mainShootBizData.getResourceExtraMap() != null) {
                    mainShootBizData.setRecordPresetResource(recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, mainShootBizData.getResourceExtraMap()));
                }
                DataConfig dataConfig = creation.getDataConfig();
                if ((dataConfig instanceof DataConfigCompat) && (dataConfigCompat2 = (DataConfigCompat) dataConfig) != null) {
                    aiCreationStickerInfo = dataConfigCompat2.getAiCreationStickerInfo();
                } else {
                    aiCreationStickerInfo = null;
                }
                Intrinsics.checkNotNull(aiCreationStickerInfo);
                DataConfig dataConfig2 = creation.getDataConfig();
                if ((dataConfig2 instanceof DataConfigCompat) && (dataConfigCompat = (DataConfigCompat) dataConfig2) != null) {
                    effect = dataConfigCompat.getEffect();
                } else {
                    effect = null;
                }
                Map<String, Object> extra = aiCreationStickerInfo.getExtra();
                if (extra != null) {
                    string = FormatExtensionKtKt.getString(extra, "aigc_resource_type");
                } else {
                    string = null;
                }
                Map<String, Object> extra2 = aiCreationStickerInfo.getExtra();
                if (extra2 != null) {
                    string2 = FormatExtensionKtKt.getString(extra2, "aigc_reference_image");
                } else {
                    string2 = null;
                }
                Map<String, Object> extra3 = aiCreationStickerInfo.getExtra();
                if (extra3 != null) {
                    value = MapsKt__MapsKt.getValue(extra3, "aigc_ugc_tags");
                } else {
                    value = null;
                }
                if (value instanceof LoraUgcPrompt) {
                    loraUgcPrompt = (LoraUgcPrompt) value;
                } else {
                    loraUgcPrompt = null;
                }
                IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
                String shootWay = bizData.getShootWay();
                Intrinsics.checkNotNull(shootWay);
                final MainShootBizData mainShootBizData2 = mainShootBizData;
                final LoraUgcPrompt loraUgcPrompt2 = loraUgcPrompt;
                orDefault$default.asyncServiceWithActivity(activity, shootWay, new SimpleServiceLoadCallback() { // from class: X.0GZx
                    /* JADX WARN: Removed duplicated region for block: B:52:0x00f1  */
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onLoad(com.ss.android.ugc.aweme.services.AsyncAVService r83, long r84) {
                        /*
                            Method dump skipped, instructions count: 509
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C422020GZx.onLoad(com.ss.android.ugc.aweme.services.AsyncAVService, long):void");
                    }
                });
            }
        });
        arrayList.add(new C0LBV() { // from class: X.0GtH
            @Override // X.C0LBV
            public final boolean LIZ(Creation creation) {
                Intrinsics.checkNotNullParameter(creation, "creation");
                return false;
            }

            @Override // X.C0LBV
            public final boolean LIZIZ(Creation creation) {
                Intrinsics.checkNotNullParameter(creation, "creation");
                DataConfig dataConfig = creation.getDataConfig();
                if (dataConfig != null && dataConfig.getOneClickFilmConfig() != null) {
                    return true;
                }
                return false;
            }

            @Override // X.C0LBV
            public final void LIZJ(Activity activity, Creation creation) {
                String string;
                String creationId;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(creation, "creation");
                BizData bizData = creation.getBizData();
                if (bizData != null && (creationId = bizData.getCreationId()) != null && creationId.length() != 0) {
                    BizData bizData2 = creation.getBizData();
                    string = bizData2 != null ? bizData2.getCreationId() : null;
                } else {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (creation.getBizData() != null) {
                        BizData bizData3 = creation.getBizData();
                        Intrinsics.checkNotNull(bizData3);
                        bizData3.setCreationId(string);
                    } else {
                        creation.setBizData(new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, string, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null));
                    }
                }
                CreativeMonitorExperiment.LJFF("shoot", new TrackingContextExtKt$asTrackingContext$1(creation), new ALambdaS135S1100000_9(string, creation, 46));
                C2268221DjV.LIZ().LJLJJL().LJIIIIZZ(activity, null, "composer", creation);
            }
        });
        if (ToolAddScTextRootScene.LIZ()) {
            arrayList.add(new OpenTextPageRouter());
        }
        arrayList.add(new OpenAlbumOnlyRouter());
        arrayList.add(new C0LBV(this) { // from class: X.0LBW
            public final C0LBX LIZ;

            @Override // X.C0LBV
            public final boolean LIZ(Creation creation) {
                Intrinsics.checkNotNullParameter(creation, "creation");
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(this, "attach");
                this.LIZ = this;
            }

            @Override // X.C0LBV
            public final boolean LIZIZ(Creation creation) {
                Intrinsics.checkNotNullParameter(creation, "creation");
                StartPage startPage = creation.getStartPage();
                if (startPage != null && startPage.getPage() != null) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // X.C0LBV
            public final void LIZJ(Activity activity, Creation creation) {
                String page;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(creation, "creation");
                StartPage startPage = creation.getStartPage();
                if (startPage == null || (page = startPage.getPage()) == null) {
                    return;
                }
                switch (page.hashCode()) {
                    case -1367751899:
                        if (page.equals("camera")) {
                            this.LIZ.LJ(activity, creation);
                            break;
                        }
                        break;
                    case -1307827859:
                        if (page.equals("editor")) {
                            if (creation.getOldEditor() != null) {
                                this.LIZ.LIZ(activity, creation);
                                break;
                            } else {
                                this.LIZ.LIZLLL(activity, creation, false);
                                break;
                            }
                        }
                        break;
                    case -842613072:
                        if (page.equals("rich_text")) {
                            this.LIZ.LJFF(activity, creation);
                            break;
                        }
                        break;
                    case 92896879:
                        if (page.equals("album")) {
                            this.LIZ.LIZJ(activity, creation);
                            break;
                        }
                        break;
                    case 1210924404:
                        if (page.equals("aigc_album")) {
                            this.LIZ.LIZIZ(activity, creation);
                            break;
                        }
                        break;
                }
            }
        });
        HashMap map = new HashMap();
        C0LBU c0lbuMobService = C2252381Cz3.LIZIZ.mobService();
        if (c0lbuMobService != null && (mapLIZIZ = c0lbuMobService.LIZIZ()) != null) {
            map.putAll(mapLIZIZ);
        }
        map.putAll(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(new TrackParamsCondition() { // from class: X.0LBk
            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition
            public final Map<String, String> getPresetEventTrackParams(TrackingContext trackingContext) {
                InspireEffectAlbumModel inspireEffectAlbumModel;
                BizDataCompat bizDataCompat;
                Intrinsics.checkNotNullParameter(trackingContext, "trackingContext");
                BizData bizData = trackingContext.getBizData();
                String categoryName = null;
                if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
                    inspireEffectAlbumModel = bizDataCompat.getInspireEffectAlbumModel();
                } else {
                    inspireEffectAlbumModel = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prop_inspiration_");
                if (inspireEffectAlbumModel != null) {
                    categoryName = inspireEffectAlbumModel.getCategoryName();
                }
                sb.append(categoryName);
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("prop_selected_from", StringBuilderCache.release(sb)));
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition
            public final boolean shouldAppendParams(TrackingContext trackingContext, Map<String, String> currentParams) {
                BizDataCompat bizDataCompat;
                Intrinsics.checkNotNullParameter(trackingContext, "trackingContext");
                Intrinsics.checkNotNullParameter(currentParams, "currentParams");
                BizData bizData = trackingContext.getBizData();
                if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && bizDataCompat.getInspireEffectAlbumModel() != null) {
                    return true;
                }
                return false;
            }
        }, CollectionsKt__CollectionsJVMKt.listOf("enter_album_page"))));
        for (Map.Entry entry : map.entrySet()) {
            registerTrackCondition((TrackParamsCondition) entry.getKey(), (List) entry.getValue());
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startPublish$3", f = "ComposerServiceImpl.kt", i = {0, 2, 2}, l = {819, 833, 839, 844}, m = "invokeSuspend", n = {"configParser", "infiniComposer", "creationData"}, s = {"L$0", "L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.social.ComposerServiceImpl$startPublish$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Creation $creation;
        public final /* synthetic */ long $curTime;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ ComposerServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Activity activity, Creation creation, long j, ComposerServiceImpl composerServiceImpl, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$creation = creation;
            this.$curTime = j;
            this.this$0 = composerServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$activity, this.$creation, this.$curTime, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startPublish$3$2", f = "ComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.social.ComposerServiceImpl$startPublish$3$2, reason: invalid class name */
        /* loaded from: classes45.dex */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ ComposerServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ComposerServiceImpl composerServiceImpl, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = composerServiceImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.LJIIIZ();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startPublish$3$5", f = "ComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.social.ComposerServiceImpl$startPublish$3$5, reason: invalid class name */
        public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Activity $activity;
            public final /* synthetic */ Creation $creation;
            public final /* synthetic */ CreationData $creationData;
            public final /* synthetic */ long $curTime;
            public final /* synthetic */ InfiniComposer $infiniComposer;
            public int label;
            public final /* synthetic */ ComposerServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(ComposerServiceImpl composerServiceImpl, Creation creation, long j, Activity activity, InfiniComposer infiniComposer, CreationData creationData, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = composerServiceImpl;
                this.$creation = creation;
                this.$curTime = j;
                this.$activity = activity;
                this.$infiniComposer = infiniComposer;
                this.$creationData = creationData;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.this$0, this.$creation, this.$curTime, this.$activity, this.$infiniComposer, this.$creationData, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String creationId;
                String reactId;
                String reactId2;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ComposerServiceImpl composerServiceImpl = this.this$0;
                    if (composerServiceImpl.LJ) {
                        composerServiceImpl.LJ = false;
                        ToolsLogUtil.i(ToolsLogBusiness.ComposerScheme.LIZIZ, "startPublish user canceled");
                        ComposerMobUtilKt.LIZ("publish", this.$creation, 0, "", System.currentTimeMillis() - this.$curTime);
                        BizData bizData = this.$creation.getBizData();
                        if (bizData != null && (reactId2 = bizData.getReactId()) != null) {
                            this.this$0.getClass();
                            ComposerServiceImpl.LJIILL(reactId2, false);
                        }
                        return Unit.INSTANCE;
                    }
                    C2268221DjV.LIZ().LJJIIJ().LJIJJ(this.$activity, this.$infiniComposer, this.$creationData, StartPublishPageFrom.OUTER);
                    String shootWay = null;
                    ComposerLogUtils.LogText logTextLIZ = ComposerLogUtils.LIZ(new ComposerLogUtils(), true, null, 6);
                    ComposerLogUtils.ComposerStage composerStage = ComposerLogUtils.ComposerStage.PUBLISH;
                    BizData bizData2 = this.$creation.getBizData();
                    if (bizData2 != null) {
                        creationId = bizData2.getCreationId();
                    } else {
                        creationId = null;
                    }
                    BizData bizData3 = this.$creation.getBizData();
                    if (bizData3 != null) {
                        shootWay = bizData3.getShootWay();
                    }
                    C0LCE.LIZ(logTextLIZ, composerStage, creationId, shootWay);
                    ComposerMobUtilKt.LIZ("publish", this.$creation, 1, "", System.currentTimeMillis() - this.$curTime);
                    BizData bizData4 = this.$creation.getBizData();
                    if (bizData4 != null && (reactId = bizData4.getReactId()) != null) {
                        this.this$0.getClass();
                        ComposerServiceImpl.LJIILL(reactId, true);
                    }
                    this.this$0.LJIIIZ();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00c9 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerServiceImpl.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static void LJIIIIZZ(Creation creation) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().toolsService().hookAfterCreationInit(creation);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final List<TrackParamsCondition> getTrackConditions(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C505290Jky c505290Jky = this.LIZIZ;
        c505290Jky.getClass();
        List<TrackParamsCondition> list = c505290Jky.LIZIZ.get(eventName);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void registerFlowControlCallback(IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2268221DjV.LIZ().LJL().registerFlowControlCallback(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void registerFlowControlService(IFlowControlService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        C2268221DjV.LIZ().LJL().registerFlowControlService(service);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void unRegisterFlowControlCallback(String callbackTag) {
        Intrinsics.checkNotNullParameter(callbackTag, "callbackTag");
        C2268221DjV.LIZ().LJL().unRegisterFlowControlCallback(callbackTag);
    }

    public static String LJIIJJI(Creation creation) {
        String id;
        String effectId;
        EditorEffect effect;
        com.ss.ugc.aweme.creation.camera.Effect effect2;
        CameraComposer camera = creation.getCamera();
        if (camera != null && (effect2 = camera.getEffect()) != null) {
            id = effect2.getId();
        } else {
            id = null;
        }
        if (!TextUtils.isEmpty(id)) {
            return id;
        }
        EditorComposer infiniEditor = creation.getInfiniEditor();
        if (infiniEditor != null && (effect = infiniEditor.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (TextUtils.isEmpty(effectId)) {
            return null;
        }
        return effectId;
    }

    public final void LJIILLIIL(Activity activity) {
        if (activity == null) {
            return;
        }
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ.LIZJ = activity.getApplicationContext().getResources().getString(R.string.__res_0x7f116cb7);
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJI = new DialogInterface.OnCancelListener() { // from class: X.0LBZ
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.LJ = true;
            }
        };
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1801, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        this.LJFF = interfaceC679930QeyLIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void start(Activity activity, Creation creation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        LJIJ(activity, creation);
    }

    @Override // X.C0LBX
    @Deprecated(message = "不再维护")
    public final void LJFF(Activity activity, Creation creation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        LJI(activity, "rich_text", creation, new ALambdaS537S0200000_12(creation, activity, 81));
    }

    public static void LJIILL(String str, boolean z) {
        int i;
        DefaultXReadableMapImpl defaultXReadableMapImpl;
        HashMap map = new HashMap();
        map.put("react_id", str);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        map.put("success", Integer.valueOf(i));
        JSONObject jSONObjectMap2Json = Json.INSTANCE.map2Json(map);
        if (jSONObjectMap2Json != null) {
            defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObjectMap2Json);
        } else {
            defaultXReadableMapImpl = null;
        }
        EventCenter.enqueueEvent(new Event("composer_landing_callback", System.currentTimeMillis(), defaultXReadableMapImpl));
    }

    @Override // X.C0LBX
    @Deprecated(message = "不再维护")
    public final void LIZ(Activity activity, Creation creation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        long jCurrentTimeMillis = System.currentTimeMillis();
        VideoComposer oldEditor = creation.getOldEditor();
        if (oldEditor != null) {
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS3S0400100_12(creation, activity, oldEditor, jCurrentTimeMillis, this, 1));
        }
    }

    public final void LJIJI(Fragment fragment, Creation creation) {
        String creationId;
        String shootWay;
        BizData bizData;
        Mob mob;
        String page;
        LJIIIIZZ(creation);
        BizData bizData2 = creation.getBizData();
        String page2 = null;
        if (bizData2 != null) {
            creationId = bizData2.getCreationId();
        } else {
            creationId = null;
        }
        BizData bizData3 = creation.getBizData();
        if (bizData3 == null || (shootWay = bizData3.getShootWay()) == null) {
            VideoComposer oldEditor = creation.getOldEditor();
            if (oldEditor != null && (mob = oldEditor.getMob()) != null) {
                shootWay = mob.getShootWay();
            } else {
                EditComposerCompat editor = creation.getEditor();
                if (editor != null && (bizData = editor.getBizData()) != null) {
                    shootWay = bizData.getShootWay();
                } else {
                    shootWay = null;
                }
            }
        }
        StartPage startPage = creation.getStartPage();
        if (startPage != null) {
            page = startPage.getPage();
        } else {
            page = null;
        }
        LJIIJJI(creation);
        ComposerMobUtilKt.LJ(new C542950LBa(creationId, shootWay, page));
        StartPage startPage2 = creation.getStartPage();
        if (startPage2 != null) {
            page2 = startPage2.getPage();
        }
        if (Intrinsics.areEqual(page2, "album")) {
            LIZJ(fragment, creation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void associateCondition(Class<? extends TrackParamsCondition> conditionType, List<String> eventNames) {
        Object objPutIfAbsent;
        TrackParamsCondition trackParamsConditionPutIfAbsent;
        Intrinsics.checkNotNullParameter(conditionType, "conditionType");
        Intrinsics.checkNotNullParameter(eventNames, "eventNames");
        C505290Jky c505290Jky = this.LIZIZ;
        c505290Jky.getClass();
        ConcurrentHashMap<Class<? extends TrackParamsCondition>, TrackParamsCondition> concurrentHashMap = c505290Jky.LIZ;
        TrackParamsCondition trackParamsConditionNewInstance = concurrentHashMap.get(conditionType);
        if (trackParamsConditionNewInstance == null && (trackParamsConditionPutIfAbsent = concurrentHashMap.putIfAbsent(conditionType, (trackParamsConditionNewInstance = conditionType.newInstance()))) != null) {
            trackParamsConditionNewInstance = trackParamsConditionPutIfAbsent;
        }
        for (Object obj : eventNames) {
            ConcurrentHashMap<String, List<TrackParamsCondition>> concurrentHashMap2 = c505290Jky.LIZIZ;
            Object arrayList = concurrentHashMap2.get(obj);
            if (arrayList == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(obj, (arrayList = new ArrayList()))) != null) {
                arrayList = objPutIfAbsent;
            }
            Intrinsics.checkNotNull(trackParamsConditionNewInstance);
            ((List) arrayList).add(trackParamsConditionNewInstance);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final <D extends IComposerDaftModel, C extends Serializable> Function1<D, C> findConfigBuilder(ComposerType<D, C> type, String str) {
        Map<ComposerType<?, ?>, C500770Jdg> map;
        Function1<D, C> function1Create;
        Intrinsics.checkNotNullParameter(type, "type");
        C543030LBi c543030LBi = this.LIZ;
        c543030LBi.getClass();
        if (str != null) {
            synchronized (c543030LBi) {
                if (c543030LBi.LIZ == null) {
                    c543030LBi.LIZ = new LinkedHashMap();
                    c543030LBi.LIZ();
                }
                map = c543030LBi.LIZ;
                Intrinsics.checkNotNull(map);
            }
            C500770Jdg c500770Jdg = (C500770Jdg) ((LinkedHashMap) map).get(type);
            if (c500770Jdg != null) {
                InterfaceC499970JcO interfaceC499970JcO = (InterfaceC499970JcO) ((LinkedHashMap) c500770Jdg.LIZ).get(str);
                if (interfaceC499970JcO != null) {
                    function1Create = interfaceC499970JcO.create();
                } else {
                    function1Create = null;
                }
                if (TypeIntrinsics.isFunctionOfArity(function1Create, 1)) {
                    return function1Create;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void registerTrackCondition(TrackParamsCondition condition, List<String> eventNames) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(eventNames, "eventNames");
        C505290Jky c505290Jky = this.LIZIZ;
        c505290Jky.getClass();
        c505290Jky.LIZ.put(condition.getClass(), condition);
        for (Object obj : eventNames) {
            ConcurrentHashMap<String, List<TrackParamsCondition>> concurrentHashMap = c505290Jky.LIZIZ;
            Object arrayList = concurrentHashMap.get(obj);
            if (arrayList == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(obj, (arrayList = new ArrayList()))) != null) {
                arrayList = objPutIfAbsent;
            }
            ((List) arrayList).add(condition);
        }
    }

    @Override // X.C0LBX
    public final void LIZIZ(Object context, Creation creation) {
        EditorComposer infiniEditor;
        EditorAIGCEffect aigcEffect;
        String effectId;
        Context contextRequireContext;
        EditorAIGCEffect aigcEffect2;
        String effectId2;
        String reactId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJIIIIZZ(creation);
        if (((context instanceof Activity) || (context instanceof Fragment)) && (infiniEditor = creation.getInfiniEditor()) != null && (aigcEffect = infiniEditor.getAigcEffect()) != null && (effectId = aigcEffect.getEffectId()) != null && effectId.length() != 0) {
            if (context instanceof Fragment) {
                contextRequireContext = ((Fragment) context).requireContext();
            } else {
                contextRequireContext = (Context) context;
            }
            Intrinsics.checkNotNull(contextRequireContext);
            EditorComposer infiniEditor2 = creation.getInfiniEditor();
            if (infiniEditor2 != null && (aigcEffect2 = infiniEditor2.getAigcEffect()) != null && (effectId2 = aigcEffect2.getEffectId()) != null) {
                LJI(contextRequireContext, "aigc_album", creation, new ALambdaS35S1400000_9(creation, this, effectId2, contextRequireContext, context, 5));
                return;
            }
            return;
        }
        ComposerMobUtilKt.LIZ("aigc_album", creation, 0, "illegal context or param", System.currentTimeMillis() - jCurrentTimeMillis);
        BizData bizData = creation.getBizData();
        if (bizData != null && (reactId = bizData.getReactId()) != null) {
            LJIILL(reactId, false);
        }
    }

    @Override // X.C0LBX
    public final void LIZJ(Object context, Creation creation) {
        Context contextRequireContext;
        AlbumComposerCompat albumComposerCompat;
        String reactId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJIIIIZZ(creation);
        boolean z = context instanceof Activity;
        if ((z || (context instanceof Fragment)) && creation.getAlbum() != null) {
            if (z) {
                ComposerSchemaServiceImpl composerSchemaServiceImpl = ComposerSchemaServiceImpl.LIZ;
                if (ComposerSchemaServiceImpl.LIZIZ((Activity) context, creation.getDataConfig(), creation.getBizData(), creation.getAlbum(), creation.getInfiniEditor(), creation.getPublish(), creation.getCallback())) {
                    return;
                }
            }
            if (context instanceof Fragment) {
                contextRequireContext = ((Fragment) context).requireContext();
            } else {
                contextRequireContext = (Context) context;
            }
            Intrinsics.checkNotNull(contextRequireContext);
            AlbumComposer album = creation.getAlbum();
            if (album == null) {
                return;
            }
            ALambdaS9S0600000_16 aLambdaS9S0600000_16 = new ALambdaS9S0600000_16(creation, new InfiniComposerConfigParser(contextRequireContext, creation), album, this, contextRequireContext, context, 1);
            if ((album instanceof AlbumComposerCompat) && (albumComposerCompat = (AlbumComposerCompat) album) != null && Intrinsics.areEqual(albumComposerCompat.getSkipCheckLogin(), Boolean.TRUE)) {
                aLambdaS9S0600000_16.invoke();
                return;
            } else {
                LJI(contextRequireContext, "album", creation, aLambdaS9S0600000_16);
                return;
            }
        }
        ComposerMobUtilKt.LIZ("album", creation, 0, "illegal context or album", System.currentTimeMillis() - jCurrentTimeMillis);
        BizData bizData = creation.getBizData();
        if (bizData != null && (reactId = bizData.getReactId()) != null) {
            LJIILL(reactId, false);
        }
    }

    public final void LJIJ(Activity activity, Creation creation) {
        String page;
        boolean z;
        String creationId;
        String shootWay;
        BizData bizData;
        Mob mob;
        String page2;
        Map mutableMap;
        IExternalService orNull;
        IAVMonitorService iAVMonitorServiceMonitorService;
        IAVMobService iAVMobServiceProvideMobService;
        BizDataSchemaCompat bizDataSchemaCompat;
        Map<String, Map<String, String>> composerMob;
        Map<String, String> map;
        ToolsLogUtil.i(ToolsLogBusiness.ComposerScheme.LIZIZ, "startCreation");
        LJIIIIZZ(creation);
        StartPage startPage = creation.getStartPage();
        Object obj = null;
        if (startPage != null) {
            page = startPage.getPage();
        } else {
            page = null;
        }
        if (Intrinsics.areEqual(page, "editor") && creation.getOldEditor() == null) {
            z = true;
        } else {
            z = false;
        }
        BizData bizData2 = creation.getBizData();
        if (bizData2 != null) {
            creationId = bizData2.getCreationId();
        } else {
            creationId = null;
        }
        BizData bizData3 = creation.getBizData();
        if (bizData3 == null || (shootWay = bizData3.getShootWay()) == null) {
            VideoComposer oldEditor = creation.getOldEditor();
            if (oldEditor != null && (mob = oldEditor.getMob()) != null) {
                shootWay = mob.getShootWay();
            } else {
                EditComposerCompat editor = creation.getEditor();
                if (editor != null && (bizData = editor.getBizData()) != null) {
                    shootWay = bizData.getShootWay();
                } else {
                    shootWay = null;
                }
            }
        }
        StartPage startPage2 = creation.getStartPage();
        if (startPage2 != null) {
            page2 = startPage2.getPage();
        } else {
            page2 = null;
        }
        LJIIJJI(creation);
        BizData bizData4 = creation.getBizData();
        if ((bizData4 instanceof BizDataDsl) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData4) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("custom_record_video")) != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(map);
        } else {
            mutableMap = null;
        }
        ComposerMobUtilKt.LJ(new C542950LBa(creationId, shootWay, page2, mutableMap, z));
        C2252381Cz3.LIZIZ.LIZLLL().LJIIJJI(creation);
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C0LBV) next).LIZIZ(creation)) {
                obj = next;
                break;
            }
        }
        C0LBV c0lbv = (C0LBV) obj;
        if (c0lbv != null) {
            if (c0lbv.LIZ(creation) && (orNull = IExternalService.Companion.getOrNull()) != null && (iAVMonitorServiceMonitorService = orNull.monitorService()) != null && (iAVMobServiceProvideMobService = iAVMonitorServiceMonitorService.provideMobService()) != null) {
                iAVMobServiceProvideMobService.mobShoot(creation);
            }
            c0lbv.LIZJ(activity, creation);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0179  */
    @Override // X.C0LBX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.app.Activity r15, com.ss.android.ugc.aweme.services.composer.common.Creation r16) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerServiceImpl.LJ(android.app.Activity, com.ss.android.ugc.aweme.services.composer.common.Creation):void");
    }

    public static VideoPublishEditModel LJIIJ(Context context, Intent intent, Creation creation) {
        VideoPublishEditModel videoPublishEditModelLJIIIIZZ = (VideoPublishEditModel) intent.getParcelableExtra("args");
        if (videoPublishEditModelLJIIIIZZ == null) {
            if (context instanceof FragmentActivity) {
                C0S8H.LIZ.getClass();
                videoPublishEditModelLJIIIIZZ = C0S8H.LIZJ((FragmentActivity) context, intent).LIZ;
            } else {
                videoPublishEditModelLJIIIIZZ = C750130TNw.LJIIIIZZ(intent);
            }
        }
        videoPublishEditModelLJIIIIZZ.setCreation(creation);
        EditComposerCompat editor = creation.getEditor();
        if (editor != null) {
            ComposerExt.LJIIJ(editor, videoPublishEditModelLJIIIIZZ);
        }
        PublishComposer publish = creation.getPublish();
        if (publish != null) {
            ComposerExt.LJIIL(publish, videoPublishEditModelLJIIIIZZ);
        }
        BizData bizData = creation.getBizData();
        if (bizData != null) {
            if (bizData instanceof BizDataCompat) {
                ComposerExt.LJIIIIZZ((BizDataCompat) bizData, videoPublishEditModelLJIIIIZZ, null);
            } else {
                ComposerExt.LJIIIZ(bizData, videoPublishEditModelLJIIIIZZ);
            }
        }
        if (videoPublishEditModelLJIIIIZZ.mVideoCanvasWidth == 0) {
            videoPublishEditModelLJIIIIZZ.mVideoCanvasWidth = intent.getIntExtra("extra_video_canvas_width", 0);
        }
        if (videoPublishEditModelLJIIIIZZ.mVideoCanvasHeight == 0) {
            videoPublishEditModelLJIIIIZZ.mVideoCanvasHeight = intent.getIntExtra("extra_video_canvas_height", 0);
        }
        videoPublishEditModelLJIIIIZZ.getEditReportModel().setCreationModel(C0RE4.LJJIIZ(creation));
        return videoPublishEditModelLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final <D extends IComposerDaftModel, C extends Serializable> void registerConfigBuilder(ComposerType<D, C> type, String tag, Function1<? super D, ? extends C> builder) {
        Map<ComposerType<?, ?>, C500770Jdg> map;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(builder, "builder");
        C543030LBi c543030LBi = this.LIZ;
        final ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(builder, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 313);
        c543030LBi.getClass();
        synchronized (c543030LBi) {
            if (c543030LBi.LIZ == null) {
                c543030LBi.LIZ = new LinkedHashMap();
                c543030LBi.LIZ();
            }
            map = c543030LBi.LIZ;
            Intrinsics.checkNotNull(map);
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object c500770Jdg = linkedHashMap.get(type);
        if (c500770Jdg == null) {
            c500770Jdg = new C500770Jdg();
            linkedHashMap.put(type, c500770Jdg);
        }
        ((C500770Jdg) c500770Jdg).LIZ.put(tag, new InterfaceC499970JcO<Object, Object>(aLambdaS843S0100000_12) { // from class: X.0Jde
            public final Lazy LIZ;

            @Override // X.InterfaceC499970JcO
            public final Function1<Object, Object> create() {
                return (Function1) this.LIZ.getValue();
            }

            {
                this.LIZ = LazyKt__LazyJVMKt.lazy(aLambdaS843S0100000_12);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    @Override // X.C0LBX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.app.Activity r20, com.ss.android.ugc.aweme.services.composer.common.Creation r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerServiceImpl.LIZLLL(android.app.Activity, com.ss.android.ugc.aweme.services.composer.common.Creation, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIZILJ(android.app.Activity r17, com.ss.android.ugc.aweme.services.composer.common.Creation r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerServiceImpl.LJIIZILJ(android.app.Activity, com.ss.android.ugc.aweme.services.composer.common.Creation, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void composerInfiniEditIntent(Activity activity, Creation creation, String callbackId, Callback callback) {
        BizDataCompat bizDataCompat;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BizData bizData = creation.getBizData();
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
            bizDataCompat.setCallbackBusinessId(callbackId);
        }
        C505080Jkd.LJ.setCallback(callbackId, callback);
        LIZLLL(activity, creation, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJI(Context context, String str, Creation creation, Function0 function0) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (!zIsLogin) {
            CreativeLoginDSLKt.LIZIZ(CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(context, "composer_service", "composer", 8)), new ALambdaS537S0200000_12(function0, (Function0<Unit>) creation, (Creation) 79)), new ALambdaS188S1100000_12(str, creation, 11));
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            function0.invoke();
            ComposerMobUtilKt.LIZ(str, creation, 1, "", 0L);
            t3 = Unit.INSTANCE;
        }
        c420420GTt.LIZIZ = t3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIL(android.content.Context r6, com.ss.android.ugc.aweme.services.composer.common.Creation r7, com.ss.android.ugc.aweme.social.bind.ComposerBindSourceParser.LandingPage r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseBindResource$1
            if (r0 == 0) goto L20
            r4 = r9
            com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseBindResource$1 r4 = (com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseBindResource$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L32
            if (r1 != r0) goto L2a
            goto L26
        L20:
            com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseBindResource$1 r4 = new com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseBindResource$1
            r4.<init>(r5, r9)
            goto L12
        L26:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L44
            goto L6d
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.social.bind.ComposerBindSourceParser r1 = new com.ss.android.ugc.aweme.social.bind.ComposerBindSourceParser
            r1.<init>(r6, r7)
            r4.label = r0     // Catch: java.lang.Throwable -> L44
            r0 = 0
            java.lang.Object r0 = r1.LIZ(r8, r0, r4)     // Catch: java.lang.Throwable -> L44
            if (r0 != r2) goto L6d
            return r2
        L44:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.so.com40"
            java.lang.String r2 = "pabires2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.log.ToolsLogBusiness$ComposerScheme r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.ComposerScheme.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parseBindResource error: "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L63
            java.lang.String r0 = ""
        L63:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.e(r2, r0)
        L6d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerServiceImpl.LJIIL(android.content.Context, com.ss.android.ugc.aweme.services.composer.common.Creation, com.ss.android.ugc.aweme.social.bind.ComposerBindSourceParser$LandingPage, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(android.content.Context r6, com.ss.android.ugc.aweme.services.composer.common.Creation r7, boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseEditorResource$1
            if (r0 == 0) goto L24
            r4 = r9
            com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseEditorResource$1 r4 = (com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseEditorResource$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L37
            if (r0 != r1) goto L2f
            java.lang.Object r7 = r4.L$0
            com.ss.android.ugc.aweme.services.composer.common.Creation r7 = (com.ss.android.ugc.aweme.services.composer.common.Creation) r7
            goto L2a
        L24:
            com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseEditorResource$1 r4 = new com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseEditorResource$1
            r4.<init>(r5, r9)
            goto L12
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L53
            goto Lb0
        L2f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L37:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.ugc.aweme.EditorComposer r0 = r7.getInfiniEditor()
            if (r0 != 0) goto L43
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L43:
            com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser r0 = new com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser
            r0.<init>(r6, r7, r8)
            r4.L$0 = r7     // Catch: java.lang.Throwable -> L53
            r4.label = r1     // Catch: java.lang.Throwable -> L53
            java.lang.Object r0 = r0.LIZ(r4)     // Catch: java.lang.Throwable -> L53
            if (r0 != r2) goto Lb0
            return r2
        L53:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.so.com40"
            java.lang.String r0 = "paedires2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.log.ToolsLogBusiness$ComposerScheme r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.ComposerScheme.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parseEditorResource error: "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L72
            java.lang.String r0 = ""
        L72:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.e(r2, r0)
            java.lang.String r2 = r4.getMessage()
            com.ss.ugc.aweme.creation.BizData r1 = r7.getBizData()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat
            r4 = 0
            if (r0 == 0) goto Lb7
            com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat r1 = (com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat) r1
        L8b:
            if (r1 == 0) goto Lb5
            java.lang.String r1 = r1.getRawSchema()
        L91:
            com.ss.android.ugc.aweme.social.log.ComposerLogUtils$LogText r3 = new com.ss.android.ugc.aweme.social.log.ComposerLogUtils$LogText
            r0 = 0
            r3.<init>(r0, r2, r1)
            com.ss.android.ugc.aweme.social.log.ComposerLogUtils$ComposerStage r2 = com.ss.android.ugc.aweme.social.log.ComposerLogUtils.ComposerStage.EDITOR_RESOURCE
            com.ss.ugc.aweme.creation.BizData r0 = r7.getBizData()
            if (r0 == 0) goto Lb3
            java.lang.String r1 = r0.getCreationId()
        La3:
            com.ss.ugc.aweme.creation.BizData r0 = r7.getBizData()
            if (r0 == 0) goto Lad
            java.lang.String r4 = r0.getShootWay()
        Lad:
            X.C0LCE.LIZ(r3, r2, r1, r4)
        Lb0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb3:
            r1 = r4
            goto La3
        Lb5:
            r1 = r4
            goto L91
        Lb7:
            r1 = r4
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerServiceImpl.LJIILJJIL(android.content.Context, com.ss.android.ugc.aweme.services.composer.common.Creation, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void composeIntent(Activity activity, EditComposerCompat editor, PublishComposer publishComposer, BizData bizData, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        LIZLLL(activity, CreationDslKt.creation(new ALambdaS90S0400000_12(editor, publishComposer, bizData, callback, 19)), true);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final Object silentPublish(Activity activity, String str, String str2, Callback callback, Continuation<? super ISilentPublishJob> continuation) {
        SilentPublishCallback silentPublishCallback;
        if (!(activity instanceof FragmentActivity)) {
            ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("silentPublish activity it must be FragmentActivity, now is ");
            sb.append(activity);
            ToolsLogUtil.i(composerScheme, StringBuilderCache.release(sb));
            return null;
        }
        if (callback != null) {
            silentPublishCallback = callback.getSilentPublishCallback();
        } else {
            silentPublishCallback = null;
        }
        SilentPublishJob.ActionHandler actionHandler = new SilentPublishJob.ActionHandler();
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ComposerServiceImpl$silentPublish$job$3(str, silentPublishCallback, actionHandler, activity, str2, null), 3, null);
        if (silentPublishCallback == null || !silentPublishCallback.isControlProcessByUser()) {
            return null;
        }
        return new SilentPublishJob(jobLaunch$default, actionHandler);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILIIL(android.content.Context r7, com.ss.android.ugc.aweme.services.composer.common.Creation r8, boolean r9, boolean r10, kotlin.coroutines.Continuation<? super android.content.Intent> r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseEditorIntent$1
            if (r0 == 0) goto L25
            r4 = r11
            com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseEditorIntent$1 r4 = (com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseEditorIntent$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L25
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            r5 = 0
            if (r0 == 0) goto L33
            if (r0 != r1) goto L2b
            java.lang.Object r8 = r4.L$0
            com.ss.android.ugc.aweme.services.composer.common.Creation r8 = (com.ss.android.ugc.aweme.services.composer.common.Creation) r8
            goto L59
        L25:
            com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseEditorIntent$1 r4 = new com.ss.android.ugc.aweme.social.ComposerServiceImpl$parseEditorIntent$1
            r4.<init>(r6, r11)
            goto L12
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat r0 = r8.getEditor()
            if (r0 != 0) goto L43
            com.ss.ugc.aweme.EditorComposer r0 = r8.getInfiniEditor()
            if (r0 != 0) goto L43
            return r5
        L43:
            X.0GqB r0 = new X.0GqB
            r0.<init>(r7, r8, r9, r10)
            X.0LBY r0 = r0.LIZ()
            if (r0 == 0) goto Lbb
            r4.L$0 = r8     // Catch: java.lang.Throwable -> L5f
            r4.label = r1     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r3 = r0.LIZIZ(r4)     // Catch: java.lang.Throwable -> L5f
            if (r3 != r2) goto L5c
            return r2
        L59:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L5f
        L5c:
            android.content.Intent r3 = (android.content.Intent) r3     // Catch: java.lang.Throwable -> L5f
            return r3
        L5f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.so.com40"
            java.lang.String r2 = "paediint2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.log.ToolsLogBusiness$ComposerScheme r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.ComposerScheme.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parseEditorIntent error: "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L7e
            java.lang.String r0 = ""
        L7e:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.e(r2, r0)
            java.lang.String r2 = r4.getMessage()
            com.ss.ugc.aweme.creation.BizData r1 = r8.getBizData()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat r1 = (com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat) r1
        L96:
            if (r1 == 0) goto Lc0
            java.lang.String r1 = r1.getRawSchema()
        L9c:
            com.ss.android.ugc.aweme.social.log.ComposerLogUtils$LogText r3 = new com.ss.android.ugc.aweme.social.log.ComposerLogUtils$LogText
            r0 = 0
            r3.<init>(r0, r2, r1)
            com.ss.android.ugc.aweme.social.log.ComposerLogUtils$ComposerStage r2 = com.ss.android.ugc.aweme.social.log.ComposerLogUtils.ComposerStage.EDITOR_RESOURCE
            com.ss.ugc.aweme.creation.BizData r0 = r8.getBizData()
            if (r0 == 0) goto Lbe
            java.lang.String r1 = r0.getCreationId()
        Lae:
            com.ss.ugc.aweme.creation.BizData r0 = r8.getBizData()
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.getShootWay()
        Lb8:
            X.C0LCE.LIZ(r3, r2, r1, r0)
        Lbb:
            return r5
        Lbc:
            r0 = r5
            goto Lb8
        Lbe:
            r1 = r5
            goto Lae
        Lc0:
            r1 = r5
            goto L9c
        Lc2:
            r1 = r5
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerServiceImpl.LJIILIIL(android.content.Context, com.ss.android.ugc.aweme.services.composer.common.Creation, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void silentPublish(Activity activity, Intent editorIntent, PublishComposer publish, BizData bizData, Callback callback) {
        String creationId;
        String shootWay;
        String creationId2;
        SilentPublishCallback silentPublishCallback;
        boolean z;
        Integer shootCameraSource;
        String shootWay2;
        boolean zBooleanValue;
        boolean z2;
        boolean z3;
        boolean z4;
        String enterFrom;
        String reactId;
        PublishSettingCompat publishSettingCompat;
        PublishSettingCompat publishSettingCompat2;
        String shootWay3;
        String enterFrom2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editorIntent, "editorIntent");
        Intrinsics.checkNotNullParameter(publish, "publish");
        if (bizData != null) {
            creationId = bizData.getCreationId();
            shootWay = bizData.getShootWay();
        } else {
            creationId = null;
            shootWay = null;
        }
        ComposerMobUtilKt.LJ(new C542950LBa(creationId, shootWay, "publish"));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Creation creation = CreationDslKt.creation(new ALambdaS485S0200000_12(publish, bizData, 284));
        BizData bizData2 = creation.getBizData();
        if (bizData2 != null) {
            creationId2 = bizData2.getCreationId();
        } else {
            creationId2 = null;
        }
        if (creationId2 != null && !StringsKt__StringsKt.isBlank(creationId2)) {
            BizData bizData3 = creation.getBizData();
            String str = "composer";
            if (bizData3 == null || (shootWay3 = bizData3.getShootWay()) == null) {
                shootWay3 = "composer";
            }
            BizData bizData4 = creation.getBizData();
            if (bizData4 != null && (enterFrom2 = bizData4.getEnterFrom()) != null) {
                str = enterFrom2;
            }
            C424420Gdp.LIZ = new C424410Gdo(shootWay3, creationId2, str);
        }
        if (callback != null) {
            silentPublishCallback = callback.getSilentPublishCallback();
        } else {
            silentPublishCallback = null;
        }
        VideoPublishEditModel videoPublishEditModelLJIIJ = LJIIJ(activity, editorIntent, creation);
        PublishModel publishModel = videoPublishEditModelLJIIJ.getPublishModel();
        if (editorIntent.getIntExtra("edit_page_button_style", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        publishModel.setFromShortCutPublish(z);
        videoPublishEditModelLJIIJ.getEditReportModel().setSilentPublish(true);
        PublishModel publishModel2 = videoPublishEditModelLJIIJ.getPublishModel();
        PublishSettings settings = publish.getSettings();
        if ((settings instanceof PublishSettingCompat) && (publishSettingCompat2 = (PublishSettingCompat) settings) != null) {
            shootCameraSource = publishSettingCompat2.getShootCameraSource();
        } else {
            shootCameraSource = null;
        }
        publishModel2.setShootCameraSource(shootCameraSource);
        BizData bizData5 = creation.getBizData();
        if (bizData5 != null) {
            shootWay2 = bizData5.getShootWay();
        } else {
            shootWay2 = null;
        }
        if (!CreativeRouterBlockManager.LIZ("silentPublish", shootWay2)) {
            if (silentPublishCallback != null) {
                silentPublishCallback.onPublishAction(new String());
                return;
            }
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        Boolean needSaveDraft = videoPublishEditModelLJIIJ.getEditContextModel().getNeedSaveDraft();
        if (needSaveDraft != null) {
            zBooleanValue = needSaveDraft.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (editorIntent.getIntExtra("edit_page_button_style", -1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        PublishSettings settings2 = publish.getSettings();
        if ((settings2 instanceof PublishSettingCompat) && (publishSettingCompat = (PublishSettingCompat) settings2) != null) {
            z3 = !publishSettingCompat.getDisableSaveLocal();
        } else {
            z3 = true;
        }
        LandingStrategy landingStrategy = publish.getLandingStrategy();
        if (landingStrategy != null && landingStrategy.getNoLanding()) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (bizData != null) {
            enterFrom = bizData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        new EditorComposerPublishEntrance(fragmentActivity, videoPublishEditModelLJIIJ, zBooleanValue, z2, z3, z4, enterFrom, new ALambdaS896S0100000_12(silentPublishCallback, 828)).realPublish();
        ComposerMobUtilKt.LIZ("publish", creation, 1, "", System.currentTimeMillis() - jCurrentTimeMillis);
        BizData bizData6 = creation.getBizData();
        if (bizData6 != null && (reactId = bizData6.getReactId()) != null) {
            LJIILL(reactId, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startEditor(Activity activity, VideoComposer editor, PublishComposer publishComposer, BizData bizData, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS90S0400000_12(editor, publishComposer, bizData, callback, 22)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final Object silentPublish(Activity activity, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, Callback callback, Continuation<? super ISilentPublishJob> continuation) {
        String creationId;
        SilentPublishCallback silentPublishCallback;
        String shootWay;
        Music music;
        String shootWay2;
        String enterFrom;
        if (!(activity instanceof FragmentActivity)) {
            ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("silentPublish activity it must be FragmentActivity, now is ");
            sb.append(activity);
            ToolsLogUtil.i(composerScheme, StringBuilderCache.release(sb));
            return null;
        }
        Creation creation = CreationDslKt.creation(new ALambdaS90S0400000_12(editorComposer, publishComposer, bizData, callback, 21));
        BizData bizData2 = creation.getBizData();
        if (bizData2 != null) {
            creationId = bizData2.getCreationId();
        } else {
            creationId = null;
        }
        if (creationId != null && !StringsKt__StringsKt.isBlank(creationId)) {
            BizData bizData3 = creation.getBizData();
            String str = "composer";
            if (bizData3 == null || (shootWay2 = bizData3.getShootWay()) == null) {
                shootWay2 = "composer";
            }
            BizData bizData4 = creation.getBizData();
            if (bizData4 != null && (enterFrom = bizData4.getEnterFrom()) != null) {
                str = enterFrom;
            }
            C424420Gdp.LIZ = new C424410Gdo(shootWay2, creationId, str);
        }
        EditorComposer infiniEditor = creation.getInfiniEditor();
        if (infiniEditor != null && (music = infiniEditor.getMusic()) != null) {
            music.setPostDownload(Boxing.boxBoolean(false));
        }
        if (callback != null) {
            silentPublishCallback = callback.getSilentPublishCallback();
        } else {
            silentPublishCallback = null;
        }
        BizData bizData5 = creation.getBizData();
        if (bizData5 != null) {
            shootWay = bizData5.getShootWay();
        } else {
            shootWay = null;
        }
        if (!CreativeRouterBlockManager.LIZ("silentPublish", shootWay)) {
            if (silentPublishCallback != null) {
                silentPublishCallback.onPublishAction(new String());
            }
            return null;
        }
        SilentPublishJob.ActionHandler actionHandler = new SilentPublishJob.ActionHandler();
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ComposerServiceImpl$silentPublish$job$2(activity, creation, silentPublishCallback, actionHandler, bizData, null), 3, null);
        if (silentPublishCallback == null || !silentPublishCallback.isControlProcessByUser()) {
            return null;
        }
        return new SilentPublishJob(jobLaunch$default, actionHandler);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startPublish(Activity activity, EditorComposer editor, PublishComposer publish, BizData bizData, DataConfig dataConfig, Callback callback) {
        String creationId;
        String shootWay;
        List<EditorInstance> instances;
        BizDataSchemaCompat bizDataSchemaCompat;
        Map<String, Map<String, String>> composerMob;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(publish, "publish");
        Map mutableMap = null;
        if (bizData != null) {
            creationId = bizData.getCreationId();
            shootWay = bizData.getShootWay();
        } else {
            creationId = null;
            shootWay = null;
        }
        if ((bizData instanceof BizDataDsl) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("custom_record_video")) != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(map);
        }
        ComposerMobUtilKt.LJ(new C542950LBa(creationId, shootWay, "publish", mutableMap, true));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Creation creation = CreationDslKt.creation(new ALambdaS25S0500000_12(publish, bizData, dataConfig, editor, callback, 10));
        EditorComposer infiniEditor = creation.getInfiniEditor();
        if (infiniEditor != null && (instances = infiniEditor.getInstances()) != null && (!(instances instanceof Collection) || !instances.isEmpty())) {
            Iterator<T> it = instances.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                EditorResource resource = ((EditorInstance) it.next()).getResource();
                if (resource != null && Intrinsics.areEqual(resource.isLocal(), Boolean.FALSE)) {
                    this.LIZLLL = true;
                    this.LJ = false;
                    MapModeKtxKt.runOnUiThread(this, 500L, new ALambdaS843S0100000_12(this, 315));
                    break;
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass3(activity, creation, jCurrentTimeMillis, this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final Object silentPublish(Activity activity, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Callback callback, Continuation<? super ISilentPublishJob> continuation) {
        String creationId;
        String shootWay;
        String creationId2;
        SilentPublishCallback silentPublishCallback;
        String shootWay2;
        String shootWay3;
        String enterFrom;
        String reactId;
        if (bizData != null) {
            creationId = bizData.getCreationId();
            shootWay = bizData.getShootWay();
        } else {
            creationId = null;
            shootWay = null;
        }
        ComposerMobUtilKt.LJ(new C542950LBa(creationId, shootWay, "publish"));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Creation creation = CreationDslKt.creation(new ALambdaS90S0400000_12(editComposerCompat, publishComposer, bizData, callback, 20));
        if (!(activity instanceof FragmentActivity)) {
            ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("silentPublish activity it must be FragmentActivity, now is ");
            sb.append(activity);
            ToolsLogUtil.i(composerScheme, StringBuilderCache.release(sb));
            ComposerMobUtilKt.LIZ("publish", creation, 0, "not FragmentActivity", System.currentTimeMillis() - jCurrentTimeMillis);
            BizData bizData2 = creation.getBizData();
            if (bizData2 != null && (reactId = bizData2.getReactId()) != null) {
                LJIILL(reactId, false);
            }
            return null;
        }
        BizData bizData3 = creation.getBizData();
        if (bizData3 != null) {
            creationId2 = bizData3.getCreationId();
        } else {
            creationId2 = null;
        }
        if (creationId2 != null && !StringsKt__StringsKt.isBlank(creationId2)) {
            BizData bizData4 = creation.getBizData();
            String str = "composer";
            if (bizData4 == null || (shootWay3 = bizData4.getShootWay()) == null) {
                shootWay3 = "composer";
            }
            BizData bizData5 = creation.getBizData();
            if (bizData5 != null && (enterFrom = bizData5.getEnterFrom()) != null) {
                str = enterFrom;
            }
            C424420Gdp.LIZ = new C424410Gdo(shootWay3, creationId2, str);
        }
        if (callback != null) {
            silentPublishCallback = callback.getSilentPublishCallback();
        } else {
            silentPublishCallback = null;
        }
        SilentPublishJob.ActionHandler actionHandler = new SilentPublishJob.ActionHandler();
        BizData bizData6 = creation.getBizData();
        if (bizData6 != null) {
            shootWay2 = bizData6.getShootWay();
        } else {
            shootWay2 = null;
        }
        if (CreativeRouterBlockManager.LIZ("silentPublish", shootWay2)) {
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ComposerServiceImpl$silentPublish$job$1(this, activity, creation, editComposerCompat, publishComposer, bizData, jCurrentTimeMillis, silentPublishCallback, actionHandler, null), 3, null);
            if (silentPublishCallback != null && silentPublishCallback.isControlProcessByUser()) {
                return new SilentPublishJob(jobLaunch$default, actionHandler);
            }
            return null;
        }
        if (silentPublishCallback != null) {
            silentPublishCallback.onPublishAction(new String());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startEditor(Activity activity, final EditComposerCompat editor, final PublishComposer publishComposer, final BizData bizData, final FeatureConfig featureConfig, final FlowConfig flowConfig, final Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        LJIJ(activity, CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.social.ComposerServiceImpl.startEditor.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Creation creation) {
                Creation creation2 = creation;
                Intrinsics.checkNotNullParameter(creation2, "$this$creation");
                creation2.setEditor(editor);
                creation2.setPublish(publishComposer);
                creation2.setBizData(bizData);
                creation2.setCallback(callback);
                creation2.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(729)));
                creation2.setFeatureConfig(featureConfig);
                creation2.setFlowConfig(flowConfig);
                return Unit.INSTANCE;
            }
        }));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startAlbum(Fragment fragment, AlbumComposer album, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(album, "album");
        LJIJI(fragment, CreationDslKt.creation(new ALambdaS2S0700000_9(album, editComposerCompat, publishComposer, bizData, callback, featureConfig, flowConfig, 2)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startCamera(Activity activity, CameraComposer camera, VideoComposer videoComposer, PublishComposer publishComposer, BizData bizData, Callback callback, AlbumComposer albumComposer, FlowConfig flowConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS3S0700000_12(camera, videoComposer, publishComposer, bizData, callback, albumComposer, flowConfig, 2)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startAlbum(Activity activity, AlbumComposer album, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS2S0700000_9(album, editComposerCompat, publishComposer, bizData, callback, featureConfig, flowConfig, 1)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startAIGCAlbum(Activity activity, CameraComposer cameraComposer, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS2S0900000_12(album, cameraComposer, editorComposer, publishComposer, bizData, callback, this, featureConfigDraftModel, flowConfigDraftModel, 1)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startAlbum(Fragment fragment, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(album, "album");
        LJIJI(fragment, CreationDslKt.creation(new ALambdaS2S0900000_12(album, editorComposer, publishComposer, bizData, dataConfig, callback, this, featureConfigDraftModel, flowConfigDraftModel, 2)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startCamera(Activity activity, CameraComposer camera, EditComposerCompat editor, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(editor, "editor");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS1S0800000_9(camera, editor, publishComposer, albumComposer, bizData, callback, featureConfig, flowConfig, 3)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startAIGCAlbum(Activity activity, CameraComposer cameraComposer, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS1S0800000_9(album, cameraComposer, editorComposer, publishComposer, bizData, callback, featureConfig, flowConfig, 0)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startEditor(Activity activity, EditorComposer infiniEditor, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback, ComposerFeature composerFeature) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniEditor, "infiniEditor");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS2S0900000_12(infiniEditor, publishComposer, bizData, dataConfig, callback, this, featureConfigDraftModel, flowConfigDraftModel, composerFeature, 3)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startEditor(Activity activity, EditorComposer infiniEditor, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, ComposerFeature composerFeature) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniEditor, "infiniEditor");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS2S0800000_12(infiniEditor, publishComposer, bizData, dataConfig, callback, featureConfig, flowConfig, composerFeature, 3)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startAlbum(Fragment fragment, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(album, "album");
        LJIJI(fragment, CreationDslKt.creation(new ALambdaS1S0800000_9(album, editorComposer, publishComposer, bizData, dataConfig, callback, featureConfig, flowConfig, 2)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startAlbum(Activity activity, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS1S0800000_9(album, editorComposer, publishComposer, bizData, dataConfig, callback, featureConfig, flowConfig, 1)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startCamera(Activity activity, CameraComposer camera, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, AlbumComposer albumComposer, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS0S01000000_12(camera, editorComposer, publishComposer, bizData, dataConfig, callback, this, featureConfigDraftModel, flowConfigDraftModel, albumComposer, 2)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startDuet(Activity activity, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, EditorComposer editorComposer, PublishComposer publishComposer, AlbumComposer albumComposer, BizData bizData, CommonData commonData, FeatureConfig featureConfig, Callback callback) {
        String awemeId;
        Aweme duetFromAweme;
        String awemeId2;
        String awemeId3;
        String duetOrigin;
        Integer duetVideoDuration;
        Boolean enableMicrophoneOnStart;
        String stickerId;
        Integer originDuetPhotosCurPos;
        DuetMovieCompat duetMovieCompat;
        DuetMovieCompat duetMovieCompat2;
        DuetMovieCompat duetMovieCompat3;
        DuetMovieCompat duetMovieCompat4;
        DuetMovieCompat duetMovieCompat5;
        DuetMovieCompat duetMovieCompat6;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraComposer, "cameraComposer");
        Intrinsics.checkNotNullParameter(editComposerCompat, "editComposerCompat");
        Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
        Intrinsics.checkNotNullParameter(albumComposer, "albumComposer");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        DuetMovie duetMovie = cameraComposer.getDuetMovie();
        String commerceDataJson = null;
        if (duetMovie != null) {
            awemeId = duetMovie.getAwemeId();
        } else {
            awemeId = null;
        }
        if (TextUtils.isEmpty(awemeId)) {
            DuetMovie duetMovie2 = cameraComposer.getDuetMovie();
            if (!(duetMovie2 instanceof DuetMovieCompat) || (duetMovieCompat6 = (DuetMovieCompat) duetMovie2) == null || duetMovieCompat6.getDuetFromAweme() == null) {
                return;
            }
        }
        C2268221DjV.LIZ().LJFF().LIZLLL();
        DuetMovie duetMovie3 = cameraComposer.getDuetMovie();
        if (duetMovie3 != null) {
            DuetRecordShortcutConfig.Builder builder = new DuetRecordShortcutConfig.Builder();
            DuetMovie duetMovie4 = cameraComposer.getDuetMovie();
            if ((duetMovie4 instanceof DuetMovieCompat) && (duetMovieCompat5 = (DuetMovieCompat) duetMovie4) != null) {
                duetFromAweme = duetMovieCompat5.getDuetFromAweme();
            } else {
                duetFromAweme = null;
            }
            builder.duetFromAweme(duetFromAweme);
            DuetMovie duetMovie5 = cameraComposer.getDuetMovie();
            if (duetMovie5 != null) {
                awemeId2 = duetMovie5.getAwemeId();
            } else {
                awemeId2 = null;
            }
            builder.duetFromAwemeId(awemeId2);
            DuetMovie duetMovie6 = cameraComposer.getDuetMovie();
            if (duetMovie6 == null || (awemeId3 = duetMovie6.getDuetGroupId()) == null) {
                DuetMovie duetMovie7 = cameraComposer.getDuetMovie();
                if (duetMovie7 != null) {
                    awemeId3 = duetMovie7.getAwemeId();
                } else {
                    awemeId3 = null;
                }
            }
            builder.duetGroupId(awemeId3);
            DuetMovie duetMovie8 = cameraComposer.getDuetMovie();
            if (duetMovie8 == null || (duetOrigin = duetMovie8.getDuetOriginalGroupId()) == null) {
                DuetMovie duetMovie9 = cameraComposer.getDuetMovie();
                if (duetMovie9 != null) {
                    duetOrigin = duetMovie9.getDuetOrigin();
                } else {
                    duetOrigin = null;
                }
            }
            builder.duetOriginalGroupId(duetOrigin);
            DuetMovie duetMovie10 = cameraComposer.getDuetMovie();
            if ((duetMovie10 instanceof DuetMovieCompat) && (duetMovieCompat4 = (DuetMovieCompat) duetMovie10) != null) {
                duetVideoDuration = duetMovieCompat4.getDuetVideoDuration();
            } else {
                duetVideoDuration = null;
            }
            builder.duetVideoDuration(duetVideoDuration);
            builder.context(activity);
            builder.enterFrom(bizData.getEnterFrom());
            builder.shootWay(bizData.getShootWay());
            builder.enterMethod(bizData.getEnterMethod());
            builder.isDuetSing(duetMovie3.isDuetSing());
            DuetMovie duetMovie11 = cameraComposer.getDuetMovie();
            if (duetMovie11 != null) {
                enableMicrophoneOnStart = duetMovie11.getEnableMicrophoneOnStart();
            } else {
                enableMicrophoneOnStart = null;
            }
            builder.enableMicOnStart(enableMicrophoneOnStart);
            DuetMovie duetMovie12 = cameraComposer.getDuetMovie();
            if ((duetMovie12 instanceof DuetMovieCompat) && (duetMovieCompat3 = (DuetMovieCompat) duetMovie12) != null) {
                stickerId = duetMovieCompat3.getStickerId();
            } else {
                stickerId = null;
            }
            builder.stickerId(stickerId);
            DuetMovie duetMovie13 = cameraComposer.getDuetMovie();
            if ((duetMovie13 instanceof DuetMovieCompat) && (duetMovieCompat2 = (DuetMovieCompat) duetMovie13) != null) {
                originDuetPhotosCurPos = duetMovieCompat2.getOriginDuetPhotosCurPos();
            } else {
                originDuetPhotosCurPos = null;
            }
            builder.originDuetPhotosCurPos(originDuetPhotosCurPos);
            DuetMovie duetMovie14 = cameraComposer.getDuetMovie();
            if ((duetMovie14 instanceof DuetMovieCompat) && (duetMovieCompat = (DuetMovieCompat) duetMovie14) != null) {
                commerceDataJson = duetMovieCompat.getCommerceDataJson();
            }
            builder.commerceModel(commerceDataJson);
            C2317371Fga.LJJIFFI.goComposerDuetWithMovie(builder.build(), cameraComposer, editComposerCompat, publishComposer, bizData, featureConfig, callback);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startCamera(Activity activity, CameraComposer camera, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS1S0900000_9(camera, editorComposer, publishComposer, bizData, dataConfig, callback, featureConfig, flowConfig, albumComposer, 0)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startAlbumWithDraftModel(Activity activity, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS0S01000000_12(album, editorComposer, publishComposer, bizData, dataConfig, callback, featureConfig, flowConfig, featureConfigDraftModel, flowConfigDraftModel, 1)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startCamera(Activity activity, CameraComposer cameraComposer, CameraComposerDraftModel cameraComposerDraftModel, InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, PublishComposerDraftModel publishComposerDraftModel, BizDataComposerDraftModel bizDataComposerDraftModel, DataConfigComposerDraftModel dataConfigComposerDraftModel, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, AlbumComposerDraftModel albumComposerDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIJ(activity, CreationDslKt.creation(new ALambdaS0S01100000_12(cameraComposer, this, cameraComposerDraftModel, infiniEditorComposerDraftModel, publishComposerDraftModel, bizDataComposerDraftModel, dataConfigComposerDraftModel, callback, featureConfigDraftModel, flowConfigDraftModel, albumComposerDraftModel, 0)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public final void startEditor(Activity activity, final InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, final PublishComposerDraftModel publishComposerDraftModel, final BizDataComposerDraftModel bizDataComposerDraftModel, final DataConfigComposerDraftModel dataConfigComposerDraftModel, final FeatureConfigDraftModel featureConfigDraftModel, final FlowConfigDraftModel flowConfigDraftModel, final EditorComposer editorComposer, final PublishComposer publishComposer, final BizData bizData, final DataConfig dataConfig, final FeatureConfig featureConfig, final FlowConfig flowConfig, final Callback callback, final ComposerFeature composerFeature) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIJ(activity, CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.social.ComposerServiceImpl.startEditor.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Creation creation) {
                String tag;
                String tag2;
                String tag3;
                String tag4;
                String tag5;
                String tag6;
                Creation creation2 = creation;
                Intrinsics.checkNotNullParameter(creation2, "$this$creation");
                EditorComposer editorComposer2 = editorComposer;
                FlowConfig flowConfig2 = null;
                if (editorComposer2 == null) {
                    ComposerServiceImpl composerServiceImpl = this;
                    ComposerType.EditorType editorType = ComposerType.EditorType.INSTANCE;
                    InfiniEditorComposerDraftModel infiniEditorComposerDraftModel2 = infiniEditorComposerDraftModel;
                    if (infiniEditorComposerDraftModel2 != null) {
                        tag6 = infiniEditorComposerDraftModel2.getTag();
                    } else {
                        tag6 = null;
                    }
                    Function1 function1FindConfigBuilder = composerServiceImpl.findConfigBuilder(editorType, tag6);
                    if (function1FindConfigBuilder != null) {
                        editorComposer2 = (EditorComposer) function1FindConfigBuilder.invoke(infiniEditorComposerDraftModel);
                    } else {
                        editorComposer2 = null;
                    }
                }
                creation2.setInfiniEditor(editorComposer2);
                PublishComposer publishComposer2 = publishComposer;
                if (publishComposer2 == null) {
                    ComposerServiceImpl composerServiceImpl2 = this;
                    ComposerType.PublishType publishType = ComposerType.PublishType.INSTANCE;
                    PublishComposerDraftModel publishComposerDraftModel2 = publishComposerDraftModel;
                    if (publishComposerDraftModel2 != null) {
                        tag5 = publishComposerDraftModel2.getTag();
                    } else {
                        tag5 = null;
                    }
                    Function1 function1FindConfigBuilder2 = composerServiceImpl2.findConfigBuilder(publishType, tag5);
                    if (function1FindConfigBuilder2 != null) {
                        publishComposer2 = (PublishComposer) function1FindConfigBuilder2.invoke(publishComposerDraftModel);
                    } else {
                        publishComposer2 = null;
                    }
                }
                creation2.setPublish(publishComposer2);
                BizData bizData2 = bizData;
                if (bizData2 == null) {
                    ComposerServiceImpl composerServiceImpl3 = this;
                    ComposerType.BizDataType bizDataType = ComposerType.BizDataType.INSTANCE;
                    BizDataComposerDraftModel bizDataComposerDraftModel2 = bizDataComposerDraftModel;
                    if (bizDataComposerDraftModel2 != null) {
                        tag4 = bizDataComposerDraftModel2.getTag();
                    } else {
                        tag4 = null;
                    }
                    Function1 function1FindConfigBuilder3 = composerServiceImpl3.findConfigBuilder(bizDataType, tag4);
                    if (function1FindConfigBuilder3 != null) {
                        bizData2 = (BizData) function1FindConfigBuilder3.invoke(bizDataComposerDraftModel);
                    } else {
                        bizData2 = null;
                    }
                }
                creation2.setBizData(bizData2);
                DataConfig dataConfig2 = dataConfig;
                if (dataConfig2 == null) {
                    ComposerServiceImpl composerServiceImpl4 = this;
                    ComposerType.DataConfigType dataConfigType = ComposerType.DataConfigType.INSTANCE;
                    DataConfigComposerDraftModel dataConfigComposerDraftModel2 = dataConfigComposerDraftModel;
                    if (dataConfigComposerDraftModel2 != null) {
                        tag3 = dataConfigComposerDraftModel2.getTag();
                    } else {
                        tag3 = null;
                    }
                    Function1 function1FindConfigBuilder4 = composerServiceImpl4.findConfigBuilder(dataConfigType, tag3);
                    if (function1FindConfigBuilder4 != null) {
                        dataConfig2 = (DataConfig) function1FindConfigBuilder4.invoke(dataConfigComposerDraftModel);
                    } else {
                        dataConfig2 = null;
                    }
                }
                creation2.setDataConfig(dataConfig2);
                creation2.setCallback(callback);
                creation2.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(732)));
                FeatureConfig featureConfig2 = featureConfig;
                if (featureConfig2 == null) {
                    ComposerServiceImpl composerServiceImpl5 = this;
                    ComposerType.FeatureConfigType featureConfigType = ComposerType.FeatureConfigType.INSTANCE;
                    FeatureConfigDraftModel featureConfigDraftModel2 = featureConfigDraftModel;
                    if (featureConfigDraftModel2 != null) {
                        tag2 = featureConfigDraftModel2.getTag();
                    } else {
                        tag2 = null;
                    }
                    Function1 function1FindConfigBuilder5 = composerServiceImpl5.findConfigBuilder(featureConfigType, tag2);
                    if (function1FindConfigBuilder5 != null) {
                        featureConfig2 = (FeatureConfig) function1FindConfigBuilder5.invoke(featureConfigDraftModel);
                    } else {
                        featureConfig2 = null;
                    }
                }
                creation2.setFeatureConfig(featureConfig2);
                FlowConfig flowConfig3 = flowConfig;
                if (flowConfig3 == null) {
                    ComposerServiceImpl composerServiceImpl6 = this;
                    ComposerType.FlowConfigType flowConfigType = ComposerType.FlowConfigType.INSTANCE;
                    FlowConfigDraftModel flowConfigDraftModel2 = flowConfigDraftModel;
                    if (flowConfigDraftModel2 != null) {
                        tag = flowConfigDraftModel2.getTag();
                    } else {
                        tag = null;
                    }
                    Function1 function1FindConfigBuilder6 = composerServiceImpl6.findConfigBuilder(flowConfigType, tag);
                    if (function1FindConfigBuilder6 != null) {
                        flowConfig2 = (FlowConfig) function1FindConfigBuilder6.invoke(flowConfigDraftModel);
                    }
                } else {
                    flowConfig2 = flowConfig3;
                }
                creation2.setFlowConfig(flowConfig2);
                creation2.setComposerFeature(composerFeature);
                creation2.setBizDataComposerDraftModel(bizDataComposerDraftModel);
                creation2.setDataConfigComposerDraftModel(dataConfigComposerDraftModel);
                creation2.setInfiniEditorComposerDraftModel(infiniEditorComposerDraftModel);
                creation2.setPublishComposerDraftModel(publishComposerDraftModel);
                creation2.setFeatureConfigDraftModel(featureConfigDraftModel);
                creation2.setFlowConfigDraftModel(flowConfigDraftModel);
                return Unit.INSTANCE;
            }
        }));
    }
}
