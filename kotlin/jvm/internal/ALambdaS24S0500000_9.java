package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C0SG4;
import X.C1776250wDM;
import X.C1G59;
import X.C418320GLr;
import X.C420510GUc;
import X.C420520GUd;
import X.C426320Ggt;
import X.C761230Tmo;
import X.InterfaceC419010GOi;
import X.InterfaceC426970Ghw;
import X.InterfaceC428940Gl7;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.AvAlbumConfig;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.property.AigcFixClearEffectCacheError;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager;
import com.ss.android.ugc.aweme.social.composer.SilentPublishRouter$startComposer$1$1;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.HistoryUnifyAIGCEditUpdateHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.MultiModeAIGCEditUpdateHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.AIGCCommonEditorNode;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.AIGCLivePhotoEditorNode;
import com.ss.android.ugc.aweme.tools.mvtemplate.ImuseTemplateEntranceService;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public class ALambdaS24S0500000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0500000_9(C426320Ggt c426320Ggt, C426320Ggt<VideoPublishEditModel> c426320Ggt2, Ref.ObjectRef<Job> objectRef, InterfaceC426970Ghw interfaceC426970Ghw, Ref.ObjectRef<Dialog> objectRef2, IDraftSaveCallback iDraftSaveCallback) {
        super(1);
        this.$t = iDraftSaveCallback;
        this.l4 = c426320Ggt;
        this.l3 = c426320Ggt2;
        this.l0 = objectRef;
        this.l2 = interfaceC426970Ghw;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0500000_9(Activity activity, Activity activity2, Bundle bundle, View view, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = activity;
        this.l1 = activity2;
        this.l4 = bundle;
        this.l3 = view;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(ClipComposer clipComposer, InterfaceC741680SwN interfaceC741680SwN, PackComposer packComposer, MultiModeAIGCEditUpdateHelper multiModeAIGCEditUpdateHelper, InfiniWindowsPreviewApi infiniWindowsPreviewApi, int i) {
        super(1);
        this.$t = i;
        this.l3 = clipComposer;
        this.l2 = interfaceC741680SwN;
        this.l1 = packComposer;
        this.l4 = multiModeAIGCEditUpdateHelper;
        this.l0 = infiniWindowsPreviewApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(ClipComposer clipComposer, InterfaceC741680SwN interfaceC741680SwN, PackComposer packComposer, AIGCLivePhotoEditorNode aIGCLivePhotoEditorNode, InfiniWindowsPreviewApi infiniWindowsPreviewApi, int i) {
        super(1);
        this.$t = i;
        this.l3 = clipComposer;
        this.l2 = interfaceC741680SwN;
        this.l1 = packComposer;
        this.l4 = aIGCLivePhotoEditorNode;
        this.l0 = infiniWindowsPreviewApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(HistoryUnifyAIGCEditUpdateHelper historyUnifyAIGCEditUpdateHelper, ClipComposer clipComposer, InfiniWindowsPreviewApi infiniWindowsPreviewApi, ClipGenericTemplateDecoration clipGenericTemplateDecoration, PackEditorRuntime packEditorRuntime, int i) {
        super(1);
        this.$t = i;
        this.l4 = historyUnifyAIGCEditUpdateHelper;
        this.l0 = clipComposer;
        this.l2 = infiniWindowsPreviewApi;
        this.l1 = clipGenericTemplateDecoration;
        this.l3 = packEditorRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(AlbumComposer albumComposer, EditorComposer editorComposer, BizData bizData, PublishComposer publishComposer, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l0 = albumComposer;
        this.l3 = editorComposer;
        this.l1 = bizData;
        this.l4 = publishComposer;
        this.l2 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(Ref.IntRef intRef, Activity activity, AvAlbumConfig avAlbumConfig, Creation creation, AvAlbumConfig avAlbumConfig2, int i) {
        super(1);
        this.$t = i;
        this.l2 = intRef;
        this.l1 = activity;
        this.l3 = avAlbumConfig;
        this.l4 = creation;
        this.l0 = avAlbumConfig2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor((EditorComposer) aLambdaS24S0500000_9.l3);
        creation.setPublish((PublishComposer) aLambdaS24S0500000_9.l4);
        creation.setBizData((BizDataCompat) aLambdaS24S0500000_9.l0);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(288)));
        creation.setDataConfig((DataConfig) aLambdaS24S0500000_9.l1);
        creation.setFeatureConfig((FeatureConfig) aLambdaS24S0500000_9.l2);
        creation.setFlowConfig(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        NewMvItem it = (NewMvItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImuseTemplateEntranceService.LJFF((Activity) aLambdaS24S0500000_9.l0, it, (Bundle) aLambdaS24S0500000_9.l1, (View) aLambdaS24S0500000_9.l4, (Function0) aLambdaS24S0500000_9.l3, (Function2) aLambdaS24S0500000_9.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum((AlbumComposer) aLambdaS24S0500000_9.l0);
        creation.setInfiniEditor((EditorComposer) aLambdaS24S0500000_9.l3);
        creation.setBizData((BizData) aLambdaS24S0500000_9.l1);
        creation.setPublish((PublishComposer) aLambdaS24S0500000_9.l4);
        creation.setCallback((Callback) aLambdaS24S0500000_9.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new SilentPublishRouter$startComposer$1$1(execute, (Activity) aLambdaS24S0500000_9.l0, (EditComposerCompat) aLambdaS24S0500000_9.l3, (PublishComposer) aLambdaS24S0500000_9.l4, (BizData) aLambdaS24S0500000_9.l1, (Callback) aLambdaS24S0500000_9.l2, null), 3, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ArrayList) aLambdaS24S0500000_9.l3).add((C420510GUc) aLambdaS24S0500000_9.l1);
            ((AtomicInteger) aLambdaS24S0500000_9.l0).incrementAndGet();
            ((SavePhotoStickerManager) aLambdaS24S0500000_9.l4).LIZIZ((List) aLambdaS24S0500000_9.l2, (AtomicInteger) aLambdaS24S0500000_9.l0, (ArrayList) aLambdaS24S0500000_9.l3);
        } else {
            SavePhotoStickerManager savePhotoStickerManager = (SavePhotoStickerManager) aLambdaS24S0500000_9.l4;
            ArrayList arrayList = (ArrayList) aLambdaS24S0500000_9.l3;
            savePhotoStickerManager.getClass();
            if (!arrayList.isEmpty()) {
                C420520GUd.LIZJ(savePhotoStickerManager.LJ);
            }
            savePhotoStickerManager.LIZIZ.onResult(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        ClipComposer clipComposer = (ClipComposer) aLambdaS24S0500000_9.l3;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS24S0500000_9.l2;
        InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE;
        RenderBuz renderBuz = RenderBuz.AIGC;
        updateClipList.LIZLLL(null, clipComposer, interfaceC741680SwN, packFrom, C761230Tmo.LIZ(renderBuz, RenderOp.REPLACE_TRACK), false);
        updateClipList.LIZIZ((PackComposer) aLambdaS24S0500000_9.l1, 1, (InterfaceC741680SwN) aLambdaS24S0500000_9.l2, new RenderChangeFrom(renderBuz, RenderOp.ADD));
        if (AigcFixClearEffectCacheError.LIZIZ()) {
            Object objLJII = ((MultiModeAIGCEditUpdateHelper) aLambdaS24S0500000_9.l4).LIZIZ.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) ((InterfaceC419010GOi) objLJII).B41(InfiniSaveDraftApi.class);
            if (infiniSaveDraftApi != null) {
                infiniSaveDraftApi.tL(true);
            }
            C0SG4 c0sg4LIZJ = ((MultiModeAIGCEditUpdateHelper) aLambdaS24S0500000_9.l4).LIZJ();
            if (c0sg4LIZJ != null) {
                c0sg4LIZJ.LIZ(((InfiniWindowsPreviewApi) aLambdaS24S0500000_9.l0).r5().getData(), DataDiff$Stage.INIT);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS24S0500000_9.l0, ((InfiniWindowsPreviewApi) aLambdaS24S0500000_9.l2).r5(), InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK), false);
        AIGCCommonEditorNode aIGCCommonEditorNode = (AIGCCommonEditorNode) aLambdaS24S0500000_9.l4;
        C0SG4 c0sg4 = (C0SG4) aIGCCommonEditorNode.LJIIIZ.getValue(aIGCCommonEditorNode, AIGCCommonEditorNode.LJIIJJI[4]);
        if (c0sg4 != null) {
            c0sg4.LIZ(((InfiniWindowsPreviewApi) aLambdaS24S0500000_9.l2).r5().getData(), DataDiff$Stage.INIT);
        }
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = (ClipGenericTemplateDecoration) aLambdaS24S0500000_9.l1;
        if (clipGenericTemplateDecoration != null) {
            ((PackEditorRuntime) aLambdaS24S0500000_9.l3).LJIIJ().LJJLIIIIJ().LJJIIZ(clipGenericTemplateDecoration);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS232S0300000_9((Ref.IntRef) aLambdaS24S0500000_9.l2, (Activity) aLambdaS24S0500000_9.l1, (AvAlbumConfig) aLambdaS24S0500000_9.l3, 50)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS893S0100000_9((Creation) aLambdaS24S0500000_9.l4, 585)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS922S0100000_38((AvAlbumConfig) aLambdaS24S0500000_9.l0, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((EventMapBuilder) aLambdaS24S0500000_9.l0).builder());
        Integer num = (Integer) aLambdaS24S0500000_9.l4;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("is_text_template_used", iIntValue);
        Boolean bool = (Boolean) aLambdaS24S0500000_9.l2;
        Boolean bool2 = Boolean.TRUE;
        creativeMobEvent.appendParam("is_text_scale_changed", Intrinsics.areEqual(bool, bool2) ? 1 : 0);
        creativeMobEvent.appendParam("is_text_style_changed", Intrinsics.areEqual((Boolean) aLambdaS24S0500000_9.l3, bool2) ? 1 : 0);
        creativeMobEvent.appendParam("is_text_font_changed", Intrinsics.areEqual((Boolean) aLambdaS24S0500000_9.l1, bool2) ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        String strLJJIII;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[saveDraft]: ");
        sb.append(((C426320Ggt) aLambdaS24S0500000_9.l4).LIZ);
        sb.append(" creation id = ");
        AwemeDraft awemeDraft = ((C426320Ggt) aLambdaS24S0500000_9.l4).LIZIZ;
        if (awemeDraft != null) {
            strLJJIII = awemeDraft.LJJIII();
        } else {
            strLJJIII = null;
        }
        sb.append(strLJJIII);
        sb.append(" save failed errorMsg = ");
        sb.append(th.getMessage());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        DraftServiceOld.LJIIJ((Job) ((Ref.ObjectRef) aLambdaS24S0500000_9.l3).element, (InterfaceC426970Ghw) aLambdaS24S0500000_9.l0, (Dialog) ((Ref.ObjectRef) aLambdaS24S0500000_9.l2).element);
        IDraftSaveCallback iDraftSaveCallback = (IDraftSaveCallback) aLambdaS24S0500000_9.l1;
        if (iDraftSaveCallback != null) {
            iDraftSaveCallback.onDraftSaveFailed(th.getMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        C1G59.LJII(C1776250wDM.LIZIZ, "AICreation_aigc_unify_2", "updateClipList");
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ = ((HistoryUnifyAIGCEditUpdateHelper) aLambdaS24S0500000_9.l4).LIZIZ();
        if (infiniWindowsPreviewApiLIZIZ != null) {
            infiniWindowsPreviewApiLIZIZ.rV("aigcClientRender", false);
        }
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS24S0500000_9.l0, ((InfiniWindowsPreviewApi) aLambdaS24S0500000_9.l2).r5(), InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK), false);
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = (ClipGenericTemplateDecoration) aLambdaS24S0500000_9.l1;
        if (clipGenericTemplateDecoration != null) {
            ((PackEditorRuntime) aLambdaS24S0500000_9.l3).LJIIJ().LJJLIIIIJ().LJJIIZ(clipGenericTemplateDecoration);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS24S0500000_9.l0, ((InfiniWindowsPreviewApi) aLambdaS24S0500000_9.l2).r5(), InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK), false);
        C0SG4 c0sg4LIZJ = ((MultiModeAIGCEditUpdateHelper) aLambdaS24S0500000_9.l4).LIZJ();
        if (c0sg4LIZJ != null) {
            c0sg4LIZJ.LIZ(((InfiniWindowsPreviewApi) aLambdaS24S0500000_9.l2).r5().getData(), DataDiff$Stage.INIT);
        }
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = (ClipGenericTemplateDecoration) aLambdaS24S0500000_9.l1;
        if (clipGenericTemplateDecoration != null) {
            ((PackEditorRuntime) aLambdaS24S0500000_9.l3).LJIIJ().LJJLIIIIJ().LJJIIZ(clipGenericTemplateDecoration);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        ClipComposer clipComposer = (ClipComposer) aLambdaS24S0500000_9.l3;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS24S0500000_9.l2;
        InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE;
        RenderBuz renderBuz = RenderBuz.AIGC;
        updateClipList.LIZLLL(null, clipComposer, interfaceC741680SwN, packFrom, C761230Tmo.LIZ(renderBuz, RenderOp.REPLACE_TRACK), false);
        updateClipList.LIZIZ((PackComposer) aLambdaS24S0500000_9.l1, 1, (InterfaceC741680SwN) aLambdaS24S0500000_9.l2, new RenderChangeFrom(renderBuz, RenderOp.ADD));
        if (AigcFixClearEffectCacheError.LIZIZ()) {
            Object objLJII = ((AIGCLivePhotoEditorNode) aLambdaS24S0500000_9.l4).LIZ.LIZIZ.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) ((InterfaceC419010GOi) objLJII).B41(InfiniSaveDraftApi.class);
            if (infiniSaveDraftApi != null) {
                infiniSaveDraftApi.tL(true);
            }
            AIGCLivePhotoEditorNode aIGCLivePhotoEditorNode = (AIGCLivePhotoEditorNode) aLambdaS24S0500000_9.l4;
            C0SG4 c0sg4 = (C0SG4) aIGCLivePhotoEditorNode.LJII.getValue(aIGCLivePhotoEditorNode, AIGCLivePhotoEditorNode.LJIIIIZZ[4]);
            if (c0sg4 != null) {
                c0sg4.LIZ(((InfiniWindowsPreviewApi) aLambdaS24S0500000_9.l0).r5().getData(), DataDiff$Stage.INIT);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS24S0500000_9 aLambdaS24S0500000_9, Object obj) {
        InfiniEditEffectData editPageEffectData;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS24S0500000_9.l0;
        if (objectRef.element == 0) {
            objectRef.element = new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null);
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniBusinessRootComponent) aLambdaS24S0500000_9.l3).p.getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
                editPageEffectData.setEditPageSlideEffectMobModel((EditPageSlideEffectMobModel) ((Ref.ObjectRef) aLambdaS24S0500000_9.l0).element);
            }
        }
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS24S0500000_9.l2;
        T t2 = ((Ref.ObjectRef) aLambdaS24S0500000_9.l0).element;
        Intrinsics.checkNotNull(t2);
        UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = new UnifyAIGCEditLoadingUIComponent(it, abstractC2274651Dts, new C418320GLr((EditPageSlideEffectMobModel) t2));
        ((AlsComponentBuilder) aLambdaS24S0500000_9.l4).getClass();
        unifyAIGCEditLoadingUIComponent.afterInit$als_release(jUptimeMillis);
        return unifyAIGCEditLoadingUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(ClipComposer clipComposer, InfiniWindowsPreviewApi infiniWindowsPreviewApi, MultiModeAIGCEditUpdateHelper multiModeAIGCEditUpdateHelper, ClipGenericTemplateDecoration clipGenericTemplateDecoration, PackEditorRuntime packEditorRuntime, int i) {
        super(1);
        this.$t = i;
        this.l0 = clipComposer;
        this.l2 = infiniWindowsPreviewApi;
        this.l4 = multiModeAIGCEditUpdateHelper;
        this.l1 = clipGenericTemplateDecoration;
        this.l3 = packEditorRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(ClipComposer clipComposer, InfiniWindowsPreviewApi infiniWindowsPreviewApi, AIGCCommonEditorNode aIGCCommonEditorNode, ClipGenericTemplateDecoration clipGenericTemplateDecoration, PackEditorRuntime packEditorRuntime, int i) {
        super(1);
        this.$t = i;
        this.l0 = clipComposer;
        this.l2 = infiniWindowsPreviewApi;
        this.l4 = aIGCCommonEditorNode;
        this.l1 = clipGenericTemplateDecoration;
        this.l3 = packEditorRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(EventMapBuilder eventMapBuilder, Integer num, Boolean bool, Boolean bool2, Boolean bool3, int i) {
        super(1);
        this.$t = i;
        this.l0 = eventMapBuilder;
        this.l4 = num;
        this.l2 = bool;
        this.l3 = bool2;
        this.l1 = bool3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(EditorComposer editorComposer, PublishComposer publishComposer, BizDataCompat bizDataCompat, DataConfig dataConfig, FeatureConfig featureConfig, int i) {
        super(1);
        this.$t = i;
        this.l3 = editorComposer;
        this.l4 = publishComposer;
        this.l0 = bizDataCompat;
        this.l1 = dataConfig;
        this.l2 = featureConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0500000_9(ArrayList arrayList, ArrayList<C420510GUc> arrayList2, C420510GUc c420510GUc, AtomicInteger atomicInteger, SavePhotoStickerManager savePhotoStickerManager, List<C420510GUc> list) {
        super(1);
        this.$t = list;
        this.l3 = arrayList;
        this.l1 = arrayList2;
        this.l0 = c420510GUc;
        this.l4 = atomicInteger;
        this.l2 = savePhotoStickerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, Ref.ObjectRef objectRef, InfiniBusinessRootComponent infiniBusinessRootComponent, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gw1;
        this.l4 = alsComponentBuilder;
        this.l0 = objectRef;
        this.l3 = infiniBusinessRootComponent;
        this.l2 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0500000_9(Activity activity, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l3 = editComposerCompat;
        this.l4 = publishComposer;
        this.l1 = bizData;
        this.l2 = callback;
    }
}
