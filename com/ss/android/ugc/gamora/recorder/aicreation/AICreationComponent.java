package com.ss.android.ugc.gamora.recorder.aicreation;

import X.AbstractC694000R3z;
import X.C0GDR;
import X.C0GHQ;
import X.C0GL0;
import X.C0GL1;
import X.C0GL2;
import X.C0GL3;
import X.C0GLC;
import X.C0GLE;
import X.C0GMG;
import X.C0GNC;
import X.C0GO7;
import X.C0GRG;
import X.C0GRI;
import X.C0GRN;
import X.C0GWF;
import X.C0R1H;
import X.C0R40;
import X.C0RQX;
import X.C2274291DtI;
import X.C418540GMn;
import X.C418580GMr;
import X.C420150GSs;
import X.C422010GZw;
import X.C422030GZy;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC420160GSt;
import X.InterfaceC424010GdA;
import X.InterfaceC429690GmK;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC688480Qsl;
import X.InterfaceC688550Qss;
import Y.AObjectS282S0100000_9;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateList;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.property.AICreationPreloadSwitch;
import com.ss.android.ugc.aweme.property.AIGCShootSameJumperAICreationComponentOpt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingEffectBlackList;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCEffectAlbumActivityJumper;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUgcJumper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent;
import com.ss.android.ugc.gamora.recorder.inspire.InterceptEnterFrom;
import com.ss.android.vesdk.VEListener;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AICreationComponent extends UIStateComponent<InterfaceC424010GdA, C420150GSs, C0GRN> implements InterfaceC424010GdA, InterfaceC680210QfQ, InterfaceC420160GSt, InterfaceC429690GmK {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13958m;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final Lazy g;
    public final Lazy h;
    public final List<AICategory> i;
    public String j;
    public final Function0<C420150GSs> k;
    public final Function0<C0GRN> l;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C420150GSs> getDefaultStates() {
        return this.k;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GRN> getSceneActions() {
        return this.l;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.b.getValue(this, f13958m[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C0GWF c0gwf = (C0GWF) this.e.getValue(this, f13958m[3]);
        if (c0gwf != null) {
            InterceptEnterFrom interceptEnterFrom = InterceptEnterFrom.NONE;
            c0gwf.ro0();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICreationComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AICreationComponent.class, "effectPlatform", "getEffectPlatform()Lcom/ss/android/ugc/tools/effectplatform/api/IEffectPlatformPrimitive;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AICreationComponent.class, "portraitManagerApi", "getPortraitManagerApi()Lcom/ss/android/ugc/gamora/recorder/aicreation/portrait/LoraPortraitManagerUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AICreationComponent.class, "effectInterceptExitApi", "getEffectInterceptExitApi()Lcom/ss/android/ugc/gamora/recorder/inspire/EffectInterceptExitApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AICreationComponent.class, "multiPortraitManagerApi", "getMultiPortraitManagerApi()Lcom/ss/android/ugc/gamora/recorder/aicreation/multi_portrait/LoraMultiPortraitManagerUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        f13958m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yY8;
        C694510R5y c694510R5yY82;
        C694510R5y c694510R5yHr0;
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC688550Qss.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688550Qss.class, new ALambdaS893S0100000_9(this, 1086));
        }
        if (this.a.LIZLLL(InterfaceC688480Qsl.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688480Qsl.class, new ALambdaS893S0100000_9(this, 1087));
        }
        C680160QfL c680160QfL = this.d;
        KProperty<?>[] kPropertyArr = f13958m;
        C0GRI c0gri = (C0GRI) c680160QfL.getValue(this, kPropertyArr[2]);
        if (c0gri != null && (c694510R5yHr0 = c0gri.Hr0()) != null) {
            c694510R5yHr0.observe(this, new AObjectS282S0100000_9(this, 54));
        }
        C0GRI c0gri2 = (C0GRI) this.d.getValue(this, kPropertyArr[2]);
        if (c0gri2 != null && (c694510R5yY82 = c0gri2.y8()) != null) {
            c694510R5yY82.observe(this, new AObjectS282S0100000_9(this, 55));
        }
        C0GO7 c0go7 = (C0GO7) this.f.getValue(this, kPropertyArr[4]);
        if (c0go7 != null && (c694510R5yY8 = c0go7.y8()) != null) {
            c694510R5yY8.observe(this, new AObjectS282S0100000_9(this, 56));
        }
    }

    @Override // X.InterfaceC429690GmK
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        setState(new ALambdaS893S0100000_9(newConfig, 1085));
    }

    public AICreationComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.c = C680170QfM.LIZ(diContainer, C0GDR.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0GRI.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0GWF.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0GO7.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 516));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 515));
        this.i = new ArrayList();
        this.j = "";
        this.k = new ALambdaS840S0100000_9(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE);
        this.l = new ALambdaS840S0100000_9(this, 517);
    }

    @Override // X.InterfaceC424010GdA
    public final void Q20(String inspirationTabName) {
        Intrinsics.checkNotNullParameter(inspirationTabName, "inspirationTabName");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(C2274291DtI.LJ(this), "//tools/ai_creation/add");
        smartRouteBuildRoute.withParam("force_dark", true);
        smartRouteBuildRoute.withParam("is_full_screen", true);
        smartRouteBuildRoute.withParam("top_margin", ((Number) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent$gotoAICreatePage$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C420150GSs) obj).LIZ);
            }
        }).getValue()).intValue());
        smartRouteBuildRoute.withParam("aigc_create_way", "create_page_card");
        smartRouteBuildRoute.withParam("enter_from", getShortVideoContext().getEditReportModel().getEnterFrom());
        smartRouteBuildRoute.withParam("shoot_way", getShortVideoContext().getEditReportModel().getShootWay());
        smartRouteBuildRoute.withParam("shoot_enter_from", getShortVideoContext().getEditReportModel().getShootEnterFrom());
        smartRouteBuildRoute.withParam("shoot_mode", getShortVideoContext().x2);
        smartRouteBuildRoute.withParam("creation_id", getShortVideoContext().F);
        smartRouteBuildRoute.withParam("key_short_video_context", getShortVideoContext());
        smartRouteBuildRoute.withParam("ai_creation_queue_tab_name", inspirationTabName);
        smartRouteBuildRoute.open();
    }

    @Override // X.InterfaceC420160GSt
    public final void LLIIIZ(AiPortraitModelStruct model, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        C0GRI c0gri = (C0GRI) findReadyComponent(this, C0GRI.class);
        if (c0gri != null) {
            c0gri.RO0(model, i, -1, -1, "aigc_create_hot_page", null);
        }
    }

    @Override // X.InterfaceC420160GSt
    public final void LLLIIIIL(Effect effect, String str) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        LJJJJLI(effect, effect.getEffectId(), CollectionsKt__CollectionsKt.emptyList(), null, "aicreation_record_enter_from_tab", str, null);
    }

    public static final void t0(Effect effect, AICreationComponent aICreationComponent, String str) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationComponent$startAICreationOld$jumpToMultiPortrait$1(str, effect, aICreationComponent, null), 3, null);
    }

    @Override // X.InterfaceC424010GdA
    public final void CD(AiPortraitModelListResponse aiPortraitModelListResponse, String aiEnterFrom, String tabName) {
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        new C0GL1(C0GL3.LIZ(C2274291DtI.LJ(this), getShortVideoContext(), true, true, null, null, null, tabName, null, aiEnterFrom, "lora_ai_banner", null, null, aiPortraitModelListResponse, null, new AIGCMobData(null, null, null, "inspiration", null), null, 439024), new C0GLE((Integer) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent$gotoAICustomLoraPage$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C420150GSs) obj).LIZ);
            }
        }).getValue(), null, 2)).LIZ();
    }

    public final void s0(Effect effect, String str, List<String> list, String str2, String str3, String str4, InteractStickerStruct interactStickerStruct) {
        RecordPresetResource recordPresetResource;
        MusicModel musicModel;
        String musicId;
        List<AigcRefImageResource> listLJ;
        List<String> url_list;
        UrlModel urlModel;
        String shootWay = getShortVideoContext().getEditReportModel().getShootWay();
        if (shootWay != null) {
            String str5 = "aigc_create_page";
            String str6 = null;
            if (C418540GMn.LJJJJL(effect)) {
                Activity activityLJ = C2274291DtI.LJ(this);
                ShortVideoContext shortVideoContext = getShortVideoContext();
                if (str2 != null) {
                    str5 = str2;
                }
                AIGCUgcFusionToolsData aIGCUgcFusionToolsDataLJJJZ = C418540GMn.LJJJZ(effect, AIGCUgcFusionToolsData.Flow.TO_ALBUM_THEN_LOADING, AIGCUgcFusionToolsData.ContentType.Medias);
                String strLJJIFFI = C418540GMn.LJJIFFI(effect);
                if (strLJJIFFI != null) {
                    List<UrlModel> covers = effect.getCovers();
                    if (covers != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers)) != null) {
                        url_list = urlModel.getUrl_list();
                    } else {
                        url_list = null;
                    }
                    listLJ = C0GHQ.LJ(strLJJIFFI, url_list);
                } else {
                    listLJ = null;
                }
                new C422010GZw(C0GNC.LIZ(activityLJ, shortVideoContext, effect, C418540GMn.LJIIJJI(effect, null), null, str5, aIGCUgcFusionToolsDataLJJJZ.copy(aIGCUgcFusionToolsDataLJJJZ.fromFusionToolsPage, aIGCUgcFusionToolsDataLJJJZ.fusionFlow, aIGCUgcFusionToolsDataLJJJZ.needGenerateSticker, aIGCUgcFusionToolsDataLJJJZ.createObjectType, aIGCUgcFusionToolsDataLJJJZ.aigcUgcPrompts, listLJ, aIGCUgcFusionToolsDataLJJJZ.referenceEffectId, aIGCUgcFusionToolsDataLJJJZ.needIntentDetect, aIGCUgcFusionToolsDataLJJJZ.isHelperWrite, aIGCUgcFusionToolsDataLJJJZ.intentWorkFlow, aIGCUgcFusionToolsDataLJJJZ.postProcessResources, aIGCUgcFusionToolsDataLJJJZ.aiAutoExtraInfo, aIGCUgcFusionToolsDataLJJJZ.preloadPostFirstProcessEffect, aIGCUgcFusionToolsDataLJJJZ.aigcUgcFusionPreloadPostFirstProcessEffect, aIGCUgcFusionToolsDataLJJJZ.resultAlgorithmLabel, aIGCUgcFusionToolsDataLJJJZ.isAiProcessUgcFusion, aIGCUgcFusionToolsDataLJJJZ.highlightUgcPrompts, aIGCUgcFusionToolsDataLJJJZ.saveLocalMedias, aIGCUgcFusionToolsDataLJJJZ.needRequestMultiSlotTemplate), str2, 3000), new C418580GMr(false, 0, null, null, 14)).LIZ();
                return;
            }
            Activity activityLJ2 = C2274291DtI.LJ(this);
            String str7 = getShortVideoContext().m5;
            ShortVideoContext shortVideoContext2 = getShortVideoContext();
            RecordPresetResource recordPresetResource2 = getShortVideoContext().L1;
            if ((recordPresetResource2 == null || (musicId = recordPresetResource2.getMusicId()) == null) && ((recordPresetResource = getShortVideoContext().L1) == null || (musicModel = recordPresetResource.getMusicModel()) == null || (musicId = musicModel.getMusicId()) == null)) {
                List<String> music = effect.getMusic();
                if (music != null) {
                    str6 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music);
                }
            } else {
                str6 = musicId;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prop_ai_creator_");
            sb.append(str4);
            C0GL0 c0gl0LIZ = C0GRG.LIZ(activityLJ2, shortVideoContext2, effect, str, list, str6, null, new AIGCMobData(null, StringBuilderCache.release(sb), null, "inspiration", null), str7, null, str3, 1344);
            if (str2 != null) {
                str5 = str2;
            }
            new AIGCEffectAlbumActivityJumper(c0gl0LIZ, new C422030GZy(str5, shootWay, null, null, null, null, null, null, interactStickerStruct, 1788)).LIZ();
        }
    }

    @Override // X.InterfaceC420160GSt
    public final void LJJJJLI(final Effect effect, final String effectList, final List<String> keyword, String str, final String str2, final String str3, AiPortraitModelListResponse aiPortraitModelListResponse) {
        boolean z;
        UrlModel urlModel;
        List<AigcRefImageResource> listLJ;
        UrlModel urlModel2;
        List<String> url_list;
        UrlModel urlModel3;
        List<MultiLoraTemplateItem> list;
        List<AigcRefImageResource> listLJ2;
        String strLIZLLL;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData;
        AIGCUgcFusionToolsData.Flow flow;
        AIGCUgcFusionToolsData.ContentType contentType;
        UrlModel urlModel4;
        List<String> url_list2;
        UrlModel urlModel5;
        final String str4 = str;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        String str5 = "";
        InteractStickerStruct flashMobStruct = null;
        url_list = null;
        List<String> url_list3 = null;
        List<AigcRefImageResource> listLJ3 = null;
        url_list = null;
        List<String> url_list4 = null;
        List<AigcRefImageResource> listLJ4 = null;
        url_list = null;
        List<String> url_list5 = null;
        List<AigcRefImageResource> listLJ5 = null;
        if (((Boolean) AIGCShootSameJumperAICreationComponentOpt.LIZ.getValue()).booleanValue()) {
            if (C418540GMn.LJJJJJL(effect)) {
                ServiceManagerExt.loadService(Reflection.getOrCreateKotlinClass(IExternalService.class)).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0Gev
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                    public final void onSuccess(Object obj, String str6) {
                        ((IExternalService) obj).composerService().startEditor(C2274291DtI.LJ(this), CreationDslKt.editor(new ALambdaS485S0200000_12(effect, this, 402)), null, CreationDslKt.bizData(new ALambdaS60S1000000_9(str4, 57)), null, null, null);
                    }
                }).requireByUser("");
                return;
            }
            Activity context = C2274291DtI.LJ(this);
            ShortVideoContext shortVideoContext = getShortVideoContext();
            LoraUgcPrompt loraUgcPromptLJJIIZI = C418540GMn.LJJIIZI(effect);
            String effectId = effect.getEffectId();
            String strLJJIFFI = C418540GMn.LJJIFFI(effect);
            if (strLJJIFFI != null) {
                List<UrlModel> covers = effect.getCovers();
                if (covers != null && (urlModel5 = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers)) != null) {
                    url_list2 = urlModel5.getUrl_list();
                } else {
                    url_list2 = null;
                }
                listLJ2 = C0GHQ.LJ(strLJJIFFI, url_list2);
            } else {
                listLJ2 = null;
            }
            if (C418540GMn.LJJJJL(effect)) {
                strLIZLLL = C418540GMn.LJIIJJI(effect, null);
            } else {
                strLIZLLL = C0RQX.LIZLLL(effect);
            }
            if (C418540GMn.LJJJJL(effect)) {
                if (!C418540GMn.LJJIJLIJ(effect) && !C418540GMn.LJJJIL(effect)) {
                    flow = AIGCUgcFusionToolsData.Flow.TO_ALBUM_THEN_LOADING;
                } else {
                    flow = null;
                }
                String effectId2 = effect.getEffectId();
                if (!C418540GMn.LJJIJLIJ(effect) && !C418540GMn.LJJJIL(effect)) {
                    contentType = AIGCUgcFusionToolsData.ContentType.Medias;
                } else {
                    contentType = AIGCUgcFusionToolsData.ContentType.Portrait;
                }
                LoraUgcPrompt loraUgcPromptLJJIIZI2 = C418540GMn.LJJIIZI(effect);
                if (loraUgcPromptLJJIIZI2 == null) {
                    loraUgcPromptLJJIIZI2 = C418540GMn.LJJLI(effect);
                }
                String strLJJIFFI2 = C418540GMn.LJJIFFI(effect);
                if (strLJJIFFI2 != null) {
                    List<UrlModel> covers2 = effect.getCovers();
                    if (covers2 != null && (urlModel4 = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers2)) != null) {
                        url_list3 = urlModel4.getUrl_list();
                    }
                    listLJ3 = C0GHQ.LJ(strLJJIFFI2, url_list3);
                }
                aIGCUgcFusionToolsData = new AIGCUgcFusionToolsData(false, flow, Boolean.FALSE, contentType, loraUgcPromptLJJIIZI2, listLJ3, effectId2, null, null, null, null, null, null, null, null, C418540GMn.LJJJLIIL(effect), null, null, null);
            } else {
                aIGCUgcFusionToolsData = null;
            }
            String strLJIJ = C418540GMn.LJIJ(effect);
            String strLJIIJ = C418540GMn.LJIIJ(effect);
            String creationId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(creationId, "creationId");
            if (effectId != null) {
                str5 = effectId;
            }
            C0GL0 c0gl0LIZ = C0GL2.LIZ(context, shortVideoContext, strLJIJ, effect, str5, null, strLJIIJ, null, null, null, false, loraUgcPromptLJJIIZI, str3, null, null, null, null, listLJ2, null, null, str4, str4, null, strLIZLLL, null, null, null, null, creationId, null, aiPortraitModelListResponse, null, aIGCUgcFusionToolsData, false, str4, 1552278432, 0);
            if (str4 == null) {
                str4 = "aigc_create_page";
            }
            new AIGCRecordServiceJumper(c0gl0LIZ, new C0GMG(null, str4, null, null, null, new ALambdaS893S0100000_9(this, 1089), 28)).LIZ();
            return;
        }
        MultiLoraTemplateList multiLoraTemplateListLJIL = C418540GMn.LJIL(effect);
        if (multiLoraTemplateListLJIL != null && (list = multiLoraTemplateListLJIL.a) != null) {
            z = !list.isEmpty();
        } else {
            z = false;
        }
        if (!SupportUnifyAIGCEditLoadingEffectBlackList.INSTANCE.getList().contains(effect.getEffectId()) && ((C418540GMn.LJJIJLIJ(effect) || C418540GMn.LJJJIL(effect)) && C418540GMn.LJJIIJ(effect))) {
            if (z) {
                t0(effect, this, str4);
                return;
            }
            Context contextLJFF = C2274291DtI.LJFF(this);
            ShortVideoContext shortVideoContext2 = getShortVideoContext();
            LoraUgcPrompt loraUgcPromptLJJIIZI3 = C418540GMn.LJJIIZI(effect);
            String effectId3 = effect.getEffectId();
            String strLJJIFFI3 = C418540GMn.LJJIFFI(effect);
            if (strLJJIFFI3 != null) {
                List<UrlModel> covers3 = effect.getCovers();
                if (covers3 != null && (urlModel3 = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers3)) != null) {
                    url_list = urlModel3.getUrl_list();
                } else {
                    url_list = null;
                }
                listLJ = C0GHQ.LJ(strLJJIFFI3, url_list);
            } else {
                listLJ = null;
            }
            String strLIZLLL2 = C0RQX.LIZLLL(effect);
            String effectId4 = effect.getEffectId();
            AIGCUgcFusionToolsData.ContentType contentType2 = AIGCUgcFusionToolsData.ContentType.Portrait;
            LoraUgcPrompt loraUgcPromptLJJIIZI4 = C418540GMn.LJJIIZI(effect);
            if (loraUgcPromptLJJIIZI4 == null) {
                loraUgcPromptLJJIIZI4 = C418540GMn.LJJLI(effect);
            }
            String strLJJIFFI4 = C418540GMn.LJJIFFI(effect);
            if (strLJJIFFI4 != null) {
                List<UrlModel> covers4 = effect.getCovers();
                if (covers4 != null && (urlModel2 = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers4)) != null) {
                    url_list4 = urlModel2.getUrl_list();
                }
                listLJ4 = C0GHQ.LJ(strLJJIFFI4, url_list4);
            }
            new C0GL1(C0GL3.LIZ(contextLJFF, shortVideoContext2, false, false, loraUgcPromptLJJIIZI3, effectId3, effect, str3, strLIZLLL2, str4, null, null, listLJ, aiPortraitModelListResponse, null, null, new AIGCUgcFusionToolsData(false, null, Boolean.FALSE, contentType2, loraUgcPromptLJJIIZI4, listLJ4, effectId4, null, null, null, null, null, null, null, null, C418540GMn.LJJJLIIL(effect), null, null, null), 235536)).LIZ();
            return;
        }
        if (C418540GMn.LJJIJLIJ(effect)) {
            if (z) {
                t0(effect, this, str4);
                return;
            }
            Context context2 = C2274291DtI.LJFF(this);
            String strLJIJ2 = C418540GMn.LJIJ(effect);
            String effectId5 = effect.getEffectId();
            ShortVideoContext shortVideoContext3 = getShortVideoContext();
            String strLJIIJ2 = C418540GMn.LJIIJ(effect);
            Intrinsics.checkNotNullParameter(context2, "context");
            if (effectId5 != null) {
                str5 = effectId5;
            }
            new AIGCLoraOldJumper(C0GL2.LIZ(context2, shortVideoContext3, strLJIJ2, effect, str5, null, strLJIIJ2, null, null, null, false, null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, aiPortraitModelListResponse, null, null, false, "aigc_create_page", 2108157856, 7)).LIZ();
            return;
        }
        if (C418540GMn.LJJJIL(effect)) {
            if (z) {
                t0(effect, this, str4);
                return;
            }
            Context contextLJFF2 = C2274291DtI.LJFF(this);
            ShortVideoContext shortVideoContext4 = getShortVideoContext();
            LoraUgcPrompt loraUgcPromptLJJIIZI5 = C418540GMn.LJJIIZI(effect);
            String effectId6 = effect.getEffectId();
            String strLJJIFFI5 = C418540GMn.LJJIFFI(effect);
            if (strLJJIFFI5 != null) {
                List<UrlModel> covers5 = effect.getCovers();
                if (covers5 != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers5)) != null) {
                    url_list5 = urlModel.getUrl_list();
                }
                listLJ5 = C0GHQ.LJ(strLJJIFFI5, url_list5);
            }
            new AIGCLoraUgcJumper(C0GLC.LIZ(contextLJFF2, shortVideoContext4, effect, effectId6, false, loraUgcPromptLJJIIZI5, str3, listLJ5, null, null, aiPortraitModelListResponse, false, str4, 3712)).LIZ();
            return;
        }
        if (AICreationPreloadSwitch.LIZ()) {
            ThreadExtensionKt.LIZIZ(new ALambdaS840S0100000_9(effect, 518));
        }
        if (C418540GMn.LJJJJJL(effect)) {
            ServiceManagerExt.loadService(Reflection.getOrCreateKotlinClass(IExternalService.class)).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0Gew
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                public final void onSuccess(Object obj, String str6) {
                    ((IExternalService) obj).composerService().startEditor(C2274291DtI.LJ(this), CreationDslKt.editor(new ALambdaS485S0200000_12(effect, this, 403)), null, CreationDslKt.bizData(new ALambdaS60S1000000_9(str4, 58)), null, null, null);
                }
            }).requireByUser("");
            return;
        }
        C0R1H c0r1h = (C0R1H) findReadyComponent(this, InterfaceC687550QrG.class);
        if (c0r1h != null) {
            IMediaController.DefaultImpls.stopPrePlay$default(c0r1h.l0().getMediaController(), null, 1, null);
            c0r1h.DM0(new VEListener.VECallListener() { // from class: X.0GRH
                @Override // com.ss.android.vesdk.VEListener.VECallListener
                public final void onDone(int i) {
                    InteractStickerStruct flashMobStruct2;
                    AICreationComponent aICreationComponent = this.LIZ;
                    Effect effect2 = effect;
                    String str6 = effectList;
                    List<String> list2 = keyword;
                    String str7 = str4;
                    String str8 = str2;
                    String str9 = str3;
                    EditReportModel editReportModel = aICreationComponent.getShortVideoContext().getEditReportModel();
                    if (editReportModel != null) {
                        flashMobStruct2 = editReportModel.getFlashMobStruct();
                    } else {
                        flashMobStruct2 = null;
                    }
                    aICreationComponent.s0(effect2, str6, list2, str7, str8, str9, flashMobStruct2);
                }
            });
        } else {
            EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
            if (editReportModel != null) {
                flashMobStruct = editReportModel.getFlashMobStruct();
            }
            s0(effect, effectList, keyword, str4, str2, null, flashMobStruct);
        }
    }

    @Override // X.InterfaceC420160GSt
    public final void LLLLIILL(Integer num, String str, String str2, String str3, String str4, String str5, String str6, Integer num2) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(C2274291DtI.LJ(this), "//tools/ai_creation/add");
        smartRouteBuildRoute.withParam("force_dark", true);
        smartRouteBuildRoute.withParam("aigc_create_way", "create_page_icon");
        smartRouteBuildRoute.withParam("enter_from", str2);
        smartRouteBuildRoute.withParam("shoot_way", str);
        smartRouteBuildRoute.withParam("shoot_enter_from", str3);
        smartRouteBuildRoute.withParam("activity_video_type", num);
        smartRouteBuildRoute.withParam("activity_extra_json", str4);
        smartRouteBuildRoute.withParam("activity_mob_json", str5);
        smartRouteBuildRoute.withParam("activity_feed_json", str6);
        smartRouteBuildRoute.withParam("shoot_mode", num2);
        smartRouteBuildRoute.open();
    }
}
