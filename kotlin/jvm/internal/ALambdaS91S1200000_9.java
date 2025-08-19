package kotlin.jvm.internal;

import X.AnonymousClass0108;
import X.C0G0D;
import X.C0G78;
import X.C0G9D;
import X.C0GDR;
import X.C0GFS;
import X.C0GIP;
import X.C0GIW;
import X.C0GMB;
import X.C0GNG;
import X.C0GNX;
import X.C1AOH;
import X.C1G59;
import X.C21575419Oz;
import X.C2317371Fga;
import X.C412870G0s;
import X.C416630GFe;
import X.C416920GGh;
import X.C418540GMn;
import X.C419500GQf;
import X.C419590GQo;
import X.C424620Ge9;
import X.C425320GfH;
import X.C425680Gfr;
import X.C425890GgC;
import X.C426560GhH;
import X.C427880GjP;
import X.C750150TNy;
import X.InterfaceC1347030l34;
import X.InterfaceC410620Fwf;
import X.InterfaceC418710GNe;
import X.InterfaceC419650GQu;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareAwemeDetailsResp;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareHostRecommendModel;
import com.ss.android.ugc.aweme.inspire.model.InspireSearchSugResponse;
import com.ss.android.ugc.aweme.inspire.model.SearchSugDetail;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.LyricStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.ui.ChangeBanMusicConfig;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.EditorHelperStatus;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageSnapshot;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AsyncTemplateUtilKt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper$buildInfiniComposer$1$1$2;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerFilter;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.ss.android.ugc.aweme.tools.draft.database.ext.DraftAttachmentsError;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.HistoryUnifyAIGCEditUpdateHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$1$2$1$1$1;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbnailMobUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.EffectPrefetchComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.ContextModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.Job;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ALambdaS91S1200000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(C0GNG c0gng, String str, Long l, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gng;
        this.s0 = str;
        this.l2 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(InterfaceC419650GQu interfaceC419650GQu, String str, AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC419650GQu;
        this.s0 = str;
        this.l2 = aIGCUgcFusionToolsPageSnapshot;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(Activity activity, String str, RecordConfig recordConfig, int i) {
        super(1);
        this.$t = i;
        this.l2 = activity;
        this.s0 = str;
        this.l1 = recordConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(Context context, RecordConfig.Builder builder, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = context;
        this.l1 = builder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(Context context, Context context2, Function1<? super String, Unit> function1, String str) {
        super(1);
        this.$t = str;
        this.l1 = context;
        this.l2 = context2;
        this.s0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(Intent intent, String str, VideoPublishEditModel videoPublishEditModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = intent;
        this.s0 = str;
        this.l2 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(View view, RecordConfig.Builder builder, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = view;
        this.l1 = builder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(AwemeDraft awemeDraft, AwemeDraft awemeDraft2, String str, ObservableEmitter<C427880GjP> observableEmitter) {
        super(1);
        this.$t = observableEmitter;
        this.l2 = awemeDraft;
        this.s0 = awemeDraft2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(AwemeDraft awemeDraft, String str, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeDraft;
        this.s0 = str;
        this.l2 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(LongPressDialogConfig longPressDialogConfig, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = longPressDialogConfig;
        this.l2 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(LyricStickerConfigCompat lyricStickerConfigCompat, LyricStickerConfigCompat lyricStickerConfigCompat2, String str, Continuation<? super Unit> continuation) {
        super(1);
        this.$t = continuation;
        this.l1 = lyricStickerConfigCompat;
        this.s0 = lyricStickerConfigCompat2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity, AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity2, List<AICreationLoraImageCheckResult> list, String str) {
        super(1);
        this.$t = str;
        this.l2 = aICreationLoraUploadResultActivity;
        this.l1 = aICreationLoraUploadResultActivity2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(AIGCUgcFusionToEditPageJumper aIGCUgcFusionToEditPageJumper, String str, TEImageFactory.ImageInfo imageInfo, int i) {
        super(1);
        this.$t = i;
        this.l2 = aIGCUgcFusionToEditPageJumper;
        this.s0 = str;
        this.l1 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(VideoPublishEditModel videoPublishEditModel, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.l2 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(CreationData creationData, EditPageSlideEffectMobModel editPageSlideEffectMobModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = creationData;
        this.l1 = editPageSlideEffectMobModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(DefaultStickerFilter defaultStickerFilter, DefaultStickerFilter defaultStickerFilter2, String str, List<? extends C0G78> list) {
        super(1);
        this.$t = list;
        this.l2 = defaultStickerFilter;
        this.s0 = defaultStickerFilter2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(InfiniAICreationCommonLogicComponent infiniAICreationCommonLogicComponent, InfiniAICreationCommonLogicComponent infiniAICreationCommonLogicComponent2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = infiniAICreationCommonLogicComponent;
        this.s0 = infiniAICreationCommonLogicComponent2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(InfiniAICreationCommonLogicComponent infiniAICreationCommonLogicComponent, InfiniAICreationCommonLogicComponent infiniAICreationCommonLogicComponent2, String str, Function1<? super Effect, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = infiniAICreationCommonLogicComponent;
        this.s0 = infiniAICreationCommonLogicComponent2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, C416920GGh c416920GGh, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = unifyAIGCEditLoadingUIComponent;
        this.l1 = c416920GGh;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, AICreationTaskInfo aICreationTaskInfo, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = unifyAIGCEditLoadingUIComponent;
        this.l1 = aICreationTaskInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent2, String str, Continuation<? super C416630GFe> continuation) {
        super(1);
        this.$t = continuation;
        this.l2 = unifyAIGCEditTaskLogicComponent;
        this.s0 = unifyAIGCEditTaskLogicComponent2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(EffectPrefetchComponent effectPrefetchComponent, EffectPrefetchComponent effectPrefetchComponent2, String str, Function1<? super Effect, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = effectPrefetchComponent;
        this.s0 = effectPrefetchComponent2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, C0GIP c0gip, C0GIP c0gip2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0gip;
        this.l2 = c0gip2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, TEImageFactory.ImageInfo imageInfo, HistoryUnifyAIGCEditUpdateHelper historyUnifyAIGCEditUpdateHelper, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = imageInfo;
        this.l2 = historyUnifyAIGCEditUpdateHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, TEImageFactory.ImageInfo imageInfo, InfiniAICreationNewComponent infiniAICreationNewComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = imageInfo;
        this.l2 = infiniAICreationNewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, TEImageFactory.ImageInfo imageInfo, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = imageInfo;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, AigcProcessResponse aigcProcessResponse, UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aigcProcessResponse;
        this.l2 = unifyAIGCEditLoadingUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, ChangeBanMusicConfig changeBanMusicConfig, VEUtils.VEVideoFileInfo vEVideoFileInfo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = changeBanMusicConfig;
        this.l2 = vEVideoFileInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, VideoPublishEditModel videoPublishEditModel, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = videoPublishEditModel;
        this.l2 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, CreationData creationData, C425680Gfr c425680Gfr, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = creationData;
        this.l2 = c425680Gfr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, VEUtils.VEVideoFileInfo vEVideoFileInfo, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = vEVideoFileInfo;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(String str, String str2, List<SearchSugDetail> list, InspireSearchSugResponse inspireSearchSugResponse) {
        super(1);
        this.$t = inspireSearchSugResponse;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(String str, String str2, Function2<? super AICreationTaskInfo, ? super AigcProcessTaskInfoResponse, Unit> function2, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(String str, String str2, Ref.ObjectRef<String> objectRef, C426560GhH c426560GhH) {
        super(1);
        this.$t = c426560GhH;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(Map map, Map<String, String> map2, String str, Effect effect) {
        super(1);
        this.$t = effect;
        this.l2 = map;
        this.s0 = map2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(Function0 function0, Function0<Unit> function02, FeedShareHostRecommendModel feedShareHostRecommendModel, String str) {
        super(1);
        this.$t = str;
        this.l1 = function0;
        this.l2 = function02;
        this.s0 = feedShareHostRecommendModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(Ref.ObjectRef objectRef, Ref.ObjectRef<Creation> objectRef2, ShortVideoContext shortVideoContext, String str) {
        super(1);
        this.$t = str;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.s0 = shortVideoContext;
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
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        C0GNX path = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.LIZ((C0GNG) aLambdaS91S1200000_9.l1, false, new ALambdaS135S1100000_9(aLambdaS91S1200000_9.s0, (Long) aLambdaS91S1200000_9.l2, 26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        MapModeKtxKt.runOnUiThread((InfiniAICreationCommonLogicComponent) aLambdaS91S1200000_9.l2, 0L, new ALambdaS138S1200000_9(aLambdaS91S1200000_9.s0, (String) aLambdaS91S1200000_9.l1, (Function1<? super Effect, Unit>) effect, (Effect) 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        MapModeKtxKt.runOnUiThread((InfiniAICreationCommonLogicComponent) aLambdaS91S1200000_9.l2, 0L, new ALambdaS138S1200000_9(aLambdaS91S1200000_9.s0, (String) obj, (ExceptionResult) aLambdaS91S1200000_9.l1, (Function0<Unit>) 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS91S1200000_9(aLambdaS91S1200000_9.s0, (ChangeBanMusicConfig) aLambdaS91S1200000_9.l1, (VEUtils.VEVideoFileInfo) aLambdaS91S1200000_9.l2, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        Effect effect = (Effect) obj;
        ((HashMap) ((EffectPrefetchComponent) aLambdaS91S1200000_9.l2).d.getValue()).put(aLambdaS91S1200000_9.s0, effect);
        ((Function1) aLambdaS91S1200000_9.l1).invoke(effect);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Context context = (Context) aLambdaS91S1200000_9.l2;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS91S1200000_9.l1;
        final String str = aLambdaS91S1200000_9.s0;
        execute.asyncServiceWithActivity(context, "flash_mob_feed", new IExternalService.ServiceLoadCallback() { // from class: X.0GdF
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                try {
                    builder.creationId(str);
                    service.uiService().recordService().startRecord(context, builder.build());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.fla1.FlashMobFeedUtils$startRecord$4$1", "olo", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        EventBusWrapper.post(new DeleteAwemeEvent(((LongPressDialogConfig) aLambdaS91S1200000_9.l1).LIZLLL(), ((LongPressDialogConfig) aLambdaS91S1200000_9.l1).LJIIIZ(), "PoiMallDislikeAction.doClick"));
        DmtToast.makePositiveToast(ViewUtils.getActivity((Context) aLambdaS91S1200000_9.l2), aLambdaS91S1200000_9.s0).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.publishService().addAVNationalTaskTips(null);
        final Activity activity = (Activity) aLambdaS91S1200000_9.l2;
        String str = aLambdaS91S1200000_9.s0;
        final RecordConfig recordConfig = (RecordConfig) aLambdaS91S1200000_9.l1;
        execute.asyncService(activity, str, new IExternalService.ServiceLoadCallback() { // from class: X.0GdL
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                service.uiService().recordService().startRecord(activity, recordConfig);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Context context = ((View) aLambdaS91S1200000_9.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS91S1200000_9.l1;
        final String str = aLambdaS91S1200000_9.s0;
        final View view = (View) aLambdaS91S1200000_9.l2;
        execute.asyncServiceWithActivity(context, "flash_mob_feed", new IExternalService.ServiceLoadCallback() { // from class: X.0GdD
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                try {
                    builder.creationId(str);
                    RecordConfig recordConfigBuild = builder.build();
                    IRecordService iRecordServiceRecordService = service.uiService().recordService();
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    iRecordServiceRecordService.startRecord(context2, recordConfigBuild);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.q.fla1.FeedButtonFlashMobPresenter$clickButtonWithFlashMob$2$1", "olo", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS135S1100000_9(aLambdaS91S1200000_9.s0, (TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l2, 15));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        pack.aiCreationComposer(new ALambdaS135S1100000_9((Effect) aLambdaS91S1200000_9.l1, aLambdaS91S1200000_9.s0, 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS60S1000000_9(aLambdaS91S1200000_9.s0, 20));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        pack.aiCreationComposer(new ALambdaS91S1200000_9((AICreationLoraUploadResultActivity) aLambdaS91S1200000_9.l2, (AICreationLoraUploadResultActivity) aLambdaS91S1200000_9.l1, (List<AICreationLoraImageCheckResult>) aLambdaS91S1200000_9.s0, (String) 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C750150TNy c750150TNyLJJJJI = ((AwemeDraft) aLambdaS91S1200000_9.l2).LJJJJI();
        if (c750150TNyLJJJJI != null) {
            c750150TNyLJJJJI.LLLLLLZZ(aLambdaS91S1200000_9.s0);
        }
        ((ObservableEmitter) aLambdaS91S1200000_9.l1).onNext(new C427880GjP(bitmap, aLambdaS91S1200000_9.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        AIGCPerfMonitor.Builder pathStart = (AIGCPerfMonitor.Builder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        pathStart.step(AIGCPerfMonitor.LIZIZ(aLambdaS91S1200000_9.s0, true), (Long) aLambdaS91S1200000_9.l2);
        Function1 function1 = (Function1) aLambdaS91S1200000_9.l1;
        if (function1 != null) {
            function1.invoke(pathStart);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        final Effect effect = (Effect) obj;
        ((LyricStickerConfigCompat) aLambdaS91S1200000_9.l1).setEffect(effect);
        String str = aLambdaS91S1200000_9.s0;
        if (str != null && effect != null) {
            final LyricStickerConfigCompat lyricStickerConfigCompat = (LyricStickerConfigCompat) aLambdaS91S1200000_9.l1;
            final Continuation continuation = (Continuation) aLambdaS91S1200000_9.l2;
            final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.social.util.SourceUtils$fetchLyricStickerEffect$4$1$onSuccess$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    bool.booleanValue();
                    Continuation<Unit> continuation2 = continuation;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    continuation2.resumeWith(unit);
                    return Unit.INSTANCE;
                }
            };
            C2317371Fga.LJII.LJIIIIZZ(str, new InterfaceC1347030l34() { // from class: X.0Sr1
                @Override // X.InterfaceC1347030l34
                public final void LIZ(Exception exc) {
                    function1.invoke(Boolean.FALSE);
                }

                @Override // X.InterfaceC1347030l34
                public final void LIZIZ(final AVMusic aVMusic) {
                    if (aVMusic != null) {
                        final Effect curEffect = effect;
                        final LyricStickerConfigCompat compat = lyricStickerConfigCompat;
                        final Function1<Boolean, Unit> next = function1;
                        Intrinsics.checkNotNullParameter(curEffect, "curEffect");
                        Intrinsics.checkNotNullParameter(compat, "compat");
                        Intrinsics.checkNotNullParameter(next, "next");
                        if (TextUtils.isEmpty(aVMusic.getLrcUrl())) {
                            next.invoke(Boolean.FALSE);
                            return;
                        }
                        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
                        String lrcUrl = aVMusic.getLrcUrl();
                        Intrinsics.checkNotNullExpressionValue(lrcUrl, "getLrcUrl(...)");
                        c1aohLJLJLLL.LJJJJ(lrcUrl, aVMusic.getLrcType(), new C1AOI() { // from class: X.0Sqz
                            @Override // X.C1AOI
                            public final void LIZ(int i, JSONArray jSONArray) throws JSONException {
                                String extra;
                                if (jSONArray != null && !jSONArray.isNull(0)) {
                                    AVMusic aVMusic2 = aVMusic;
                                    Effect effect2 = curEffect;
                                    LyricStickerConfigCompat lyricStickerConfigCompat2 = compat;
                                    JSONObject jSONObjectPut = new JSONObject().put("header", new JSONObject().put(MiPushMessage.KEY_TITLE, aVMusic2.musicName).put("artist", aVMusic2.getSinger()).put("musicBy", "").put("writtenBy", "")).put(MiPushMessage.KEY_CONTENT, jSONArray);
                                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                    C738270Sqs.LIZ(jSONArray, jSONObjectPut);
                                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                                    if (effect2 != null && (extra = effect2.getExtra()) != null) {
                                        try {
                                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(JSONObjectProtectorUtils.getString(new JSONObject(extra), "LyricsStyleDefaultColor"));
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.uti.sou2", "alyrstinex", "java/lang/Exception", ProfileManager.VERSION);
                                            e.toString();
                                        }
                                    }
                                    lyricStickerConfigCompat2.setLyricColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                                    lyricStickerConfigCompat2.setLyricInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
                                    lyricStickerConfigCompat2.setPreviewStartTime((int) (aVMusic2.getPreviewStartTime() * 1000));
                                    next.invoke(Boolean.TRUE);
                                    return;
                                }
                                next.invoke(Boolean.FALSE);
                            }
                        });
                        return;
                    }
                    function1.invoke(Boolean.FALSE);
                }
            }, null);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS91S1200000_9.l2;
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            continuation2.resumeWith(unit);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS91S1200000_9(aLambdaS91S1200000_9.s0, (TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1, (HistoryUnifyAIGCEditUpdateHelper) aLambdaS91S1200000_9.l2, 36));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS91S1200000_9(aLambdaS91S1200000_9.s0, (TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1, (InfiniAICreationNewComponent) aLambdaS91S1200000_9.l2, 40));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        String str = aLambdaS91S1200000_9.s0;
        AigcProcessResponse aigcProcessResponse = (AigcProcessResponse) aLambdaS91S1200000_9.l1;
        UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = (UnifyAIGCEditLoadingUIComponent) aLambdaS91S1200000_9.l2;
        businessMobParams.setErrorCode(str);
        String taskIdImpl = aigcProcessResponse.getTaskIdImpl();
        if (taskIdImpl == null && (taskIdImpl = unifyAIGCEditLoadingUIComponent.p) == null) {
            taskIdImpl = "";
        }
        businessMobParams.setTaskId(taskIdImpl);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(true);
        save.setOnPreSave(new UnifyAIGCEditTaskLogicComponent$saveDraftListener$1$2$1$1$1(aLambdaS91S1200000_9.s0, (C0GIP) aLambdaS91S1200000_9.l1, (C0GIP) aLambdaS91S1200000_9.l2, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        String bizExtra;
        CKGenericTemplateModel genericTemplateModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS91S1200000_9.l2);
        String str = aLambdaS91S1200000_9.s0;
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate((Effect) aLambdaS91S1200000_9.l1);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            bizExtra = genericTemplateModel.getBizExtra();
        } else {
            bizExtra = null;
        }
        C425320GfH.LIZJ(str, bizExtra, creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        EffectPrefetchComponent effectPrefetchComponent = (EffectPrefetchComponent) aLambdaS91S1200000_9.l2;
        String str = aLambdaS91S1200000_9.s0;
        ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1((Function1) aLambdaS91S1200000_9.l1, (Function1<? super Boolean, Unit>) 338);
        ((C0GDR) effectPrefetchComponent.c.getValue()).LJIIJJI(str, null, new C412870G0s(new ALambdaS893S0100000_9((Function1) aLambdaS91S1200000_9.l1, 1079), aLambdaS885S0100000_1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        String imprId;
        C424620Ge9 setState = (C424620Ge9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String str = aLambdaS91S1200000_9.s0;
        List list = (List) aLambdaS91S1200000_9.l1;
        LogPb logPb = ((InspireSearchSugResponse) aLambdaS91S1200000_9.l2).getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        return C424620Ge9.LIZ(setState, null, null, null, null, null, null, new Triple(str, list, imprId), NitaOptAB.OPEN_ALL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        C21575419Oz.LIZ("/aweme/v1/series/popup/", aLambdaS91S1200000_9.s0, true, (Map) aLambdaS91S1200000_9.l1, 0, "0", System.currentTimeMillis() - ((Ref.LongRef) aLambdaS91S1200000_9.l2).element, "", "");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.copyFrom((Creation) ((Ref.ObjectRef) aLambdaS91S1200000_9.l1).element);
        creation.setAlbum(CreationDslKt.album(new ALambdaS893S0100000_9((Ref.ObjectRef) aLambdaS91S1200000_9.l1, (Ref.ObjectRef<Creation>) 32)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS482S0200000_9((Ref.ObjectRef) aLambdaS91S1200000_9.l1, (Ref.ObjectRef<Creation>) aLambdaS91S1200000_9.l2, (ShortVideoContext) 1)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS135S1100000_9((Ref.ObjectRef) aLambdaS91S1200000_9.l1, (Ref.ObjectRef<Creation>) aLambdaS91S1200000_9.s0, (String) 3)));
        creation.setCallback(CreationDslKt.callback(new ALambdaS937S0100000_53((ShortVideoContext) aLambdaS91S1200000_9.l2, 54)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        AigcRefImageResource aigcRefImageResource;
        AigcMediaEnum aigcMediaEnum;
        EditorHelperStatus editorHelperStatus;
        boolean z;
        List<AigcRefImageResource> list;
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        InterfaceC419650GQu interfaceC419650GQu = (InterfaceC419650GQu) aLambdaS91S1200000_9.l1;
        C419590GQo c419590GQo = new C419590GQo(aLambdaS91S1200000_9.s0, true);
        AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot = (AIGCUgcFusionToolsPageSnapshot) aLambdaS91S1200000_9.l2;
        if (aIGCUgcFusionToolsPageSnapshot != null && (list = aIGCUgcFusionToolsPageSnapshot.LJFF) != null) {
            aigcRefImageResource = (AigcRefImageResource) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            aigcRefImageResource = null;
        }
        AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot2 = (AIGCUgcFusionToolsPageSnapshot) aLambdaS91S1200000_9.l2;
        if (aIGCUgcFusionToolsPageSnapshot2 == null || (aigcMediaEnum = aIGCUgcFusionToolsPageSnapshot2.LIZLLL) == null) {
            aigcMediaEnum = setState.LIZLLL;
        }
        if (((InterfaceC419650GQu) aLambdaS91S1200000_9.l1) != null && aLambdaS91S1200000_9.s0.length() != 0) {
            editorHelperStatus = EditorHelperStatus.OPT;
        } else {
            editorHelperStatus = EditorHelperStatus.GENERATE;
        }
        if (((InterfaceC419650GQu) aLambdaS91S1200000_9.l1) == null && setState.LJIIIIZZ) {
            z = true;
        } else {
            z = false;
        }
        return C419500GQf.LIZ(setState, interfaceC419650GQu, c419590GQo, aigcRefImageResource, aigcMediaEnum, null, editorHelperStatus, null, null, z, false, null, null, null, false, 16080);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUri(aLambdaS91S1200000_9.s0);
        clip.setFileUrl(aLambdaS91S1200000_9.s0);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l2).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l2).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l2).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l2).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setAigcEffectId(((CreationData) aLambdaS91S1200000_9.l1).getRecordPropModel().getPropId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUri(aLambdaS91S1200000_9.s0);
        clip.setFileUrl(aLambdaS91S1200000_9.s0);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l2).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l2).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l2).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l2).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setAigcEffectId(((CreationData) aLambdaS91S1200000_9.l1).getRecordPropModel().getPropId());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS91S1200000_9 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.services.composer.editor.ClipComposer r3 = (com.ss.android.ugc.aweme.services.composer.editor.ClipComposer) r3
            java.lang.String r0 = "$this$clip"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom.UPLOAD
            r3.setFrom(r0)
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.VIDEO
            r3.setType(r0)
            java.lang.String r0 = r2.s0
            r3.setFileUri(r0)
            java.lang.String r0 = r2.s0
            r3.setFileUrl(r0)
            r0 = 1
            r3.setFastImport(r0)
            java.lang.Object r0 = r2.l2
            com.ss.android.vesdk.VEUtils$VEVideoFileInfo r0 = (com.ss.android.vesdk.VEUtils.VEVideoFileInfo) r0
            if (r0 == 0) goto L6c
            int r0 = r0.duration
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L6c
            int r0 = r1.intValue()
        L35:
            r3.setDuration(r0)
            int r0 = r3.getDuration()
            r3.setEndTime(r0)
            java.lang.Object r0 = r2.l2
            com.ss.android.vesdk.VEUtils$VEVideoFileInfo r0 = (com.ss.android.vesdk.VEUtils.VEVideoFileInfo) r0
            r1 = 540(0x21c, float:7.57E-43)
            if (r0 == 0) goto L69
            int r0 = r0.width
        L49:
            r3.setOriginWidth(r0)
            java.lang.Object r0 = r2.l2
            com.ss.android.vesdk.VEUtils$VEVideoFileInfo r0 = (com.ss.android.vesdk.VEUtils.VEVideoFileInfo) r0
            if (r0 == 0) goto L54
            int r1 = r0.height
        L54:
            r3.setOriginHeight(r1)
            java.lang.Object r0 = r2.l1
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r0
            com.ss.ugc.aweme.creative.RecordPropModel r0 = r0.getRecordPropModel()
            java.lang.String r0 = r0.getPropId()
            r3.setAigcEffectId(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L69:
            r0 = 540(0x21c, float:7.57E-43)
            goto L49
        L6c:
            r0 = 10000(0x2710, float:1.4013E-41)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS91S1200000_9.invoke$18(kotlin.jvm.internal.ALambdaS91S1200000_9, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene:");
        sb.append(aLambdaS91S1200000_9.s0);
        sb.append(" downloadAigcTemplateResource fail");
        AsyncTemplateUtilKt.LIZJ(StringBuilderCache.release(sb));
        AICreationQueueServiceImpl.LIZ.updateTaskInfoStatus(CollectionsKt__CollectionsKt.mutableListOf(AICreationTaskInfo.LIZ((AICreationTaskInfo) aLambdaS91S1200000_9.l2, null, null, 1, null, 0, null, null, false, 16777207)));
        ((Function1) aLambdaS91S1200000_9.l1).invoke(it);
        MobExtensionKt.LIZ(0, aLambdaS91S1200000_9.s0, ((AICreationTaskInfo) aLambdaS91S1200000_9.l2).getEffectId(), "downloadAigcTemplateResource fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        AIGCUgcFusionToolsData.ContentType createObjectType;
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS135S1100000_9(aLambdaS91S1200000_9.s0, (TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1, 35));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        AIGCUgcFusionToEditPageJumper aIGCUgcFusionToEditPageJumper = (AIGCUgcFusionToEditPageJumper) aLambdaS91S1200000_9.l2;
        AIGCUgcFusionToEditPageJumper$buildInfiniComposer$1$1$2 aIGCUgcFusionToEditPageJumper$buildInfiniComposer$1$1$2 = new AIGCUgcFusionToEditPageJumper$buildInfiniComposer$1$1$2(pack);
        String str = aLambdaS91S1200000_9.s0;
        AIGCUgcFusionToolsData fusionToolsData = aIGCUgcFusionToEditPageJumper.LIZ.LIZJ.getFusionToolsData();
        if (fusionToolsData != null && (createObjectType = fusionToolsData.getCreateObjectType()) != null && C0GMB.LIZ[createObjectType.ordinal()] == 2) {
            aIGCUgcFusionToEditPageJumper$buildInfiniComposer$1$1$2.invoke((Function1<? super AICreationComposer, ? extends Unit>) new ALambdaS135S1100000_9(aIGCUgcFusionToEditPageJumper, str, 34));
        } else {
            aIGCUgcFusionToEditPageJumper$buildInfiniComposer$1$1$2.invoke((Function1<? super AICreationComposer, ? extends Unit>) new ALambdaS893S0100000_9(aIGCUgcFusionToEditPageJumper, 507));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", "replace_music");
        creativeMobEvent.appendParam("aweme_type", ((Intent) aLambdaS91S1200000_9.l1).getIntExtra("aweme_type", -1));
        creativeMobEvent.appendParam("enter_from", "music_replace_page");
        String str = aLambdaS91S1200000_9.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("group_id", str);
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS91S1200000_9.l2).getEditContextModel().getCreationId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        Integer num;
        final Effect effect = (Effect) obj;
        String str = aLambdaS91S1200000_9.s0;
        if (str != null && effect != null) {
            final C0G9D c0g9d = (C0G9D) aLambdaS91S1200000_9.l2;
            c0g9d.LIZ = effect;
            final Continuation continuation = (Continuation) aLambdaS91S1200000_9.l1;
            final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.social.util.SourceUtils$fetchLyricStickerEffect$2$1$onSuccess$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    bool.booleanValue();
                    Continuation<Unit> continuation2 = continuation;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    continuation2.resumeWith(unit);
                    return Unit.INSTANCE;
                }
            };
            C1AOH c1aoh = C2317371Fga.LJII;
            InterfaceC1347030l34 interfaceC1347030l34 = new InterfaceC1347030l34() { // from class: X.0Sr0
                @Override // X.InterfaceC1347030l34
                public final void LIZ(Exception exc) {
                    function1.invoke(Boolean.FALSE);
                }

                @Override // X.InterfaceC1347030l34
                public final void LIZIZ(final AVMusic aVMusic) {
                    if (aVMusic != null) {
                        final Effect curEffect = effect;
                        final C0G9D lyricSticker = c0g9d;
                        final Function1<Boolean, Unit> next = function1;
                        Intrinsics.checkNotNullParameter(curEffect, "curEffect");
                        Intrinsics.checkNotNullParameter(lyricSticker, "lyricSticker");
                        Intrinsics.checkNotNullParameter(next, "next");
                        if (TextUtils.isEmpty(aVMusic.getLrcUrl())) {
                            next.invoke(Boolean.FALSE);
                            return;
                        }
                        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
                        String lrcUrl = aVMusic.getLrcUrl();
                        Intrinsics.checkNotNullExpressionValue(lrcUrl, "getLrcUrl(...)");
                        c1aohLJLJLLL.LJJJJ(lrcUrl, aVMusic.getLrcType(), new C1AOI() { // from class: X.0Sqy
                            @Override // X.C1AOI
                            public final void LIZ(int i, JSONArray jSONArray) throws JSONException {
                                String extra;
                                if (jSONArray != null && !jSONArray.isNull(0)) {
                                    AVMusic aVMusic2 = aVMusic;
                                    Effect effect2 = curEffect;
                                    C0G9D c0g9d2 = lyricSticker;
                                    JSONObject jSONObjectPut = new JSONObject().put("header", new JSONObject().put(MiPushMessage.KEY_TITLE, aVMusic2.musicName).put("artist", aVMusic2.getSinger()).put("musicBy", "").put("writtenBy", "")).put(MiPushMessage.KEY_CONTENT, jSONArray);
                                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                    C738270Sqs.LIZ(jSONArray, jSONObjectPut);
                                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                                    if (effect2 != null && (extra = effect2.getExtra()) != null) {
                                        try {
                                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(JSONObjectProtectorUtils.getString(new JSONObject(extra), "LyricsStyleDefaultColor"));
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.uti.sou2", "alyrstinex", "java/lang/Exception", ProfileManager.VERSION);
                                            e.toString();
                                        }
                                    }
                                    c0g9d2.LJIIIIZZ = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                                    c0g9d2.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
                                    c0g9d2.LJIIJ = (int) (aVMusic2.getPreviewStartTime() * 1000);
                                    next.invoke(Boolean.TRUE);
                                    return;
                                }
                                next.invoke(Boolean.FALSE);
                            }
                        });
                        return;
                    }
                    function1.invoke(Boolean.FALSE);
                }
            };
            if (Intrinsics.areEqual(c0g9d.LJI.getEffectIdentifer(), AnonymousClass0108.LIZ())) {
                num = 401;
            } else {
                num = null;
            }
            c1aoh.LJIIIIZZ(str, interfaceC1347030l34, num);
        } else {
            if (Intrinsics.areEqual(((C0G9D) aLambdaS91S1200000_9.l2).LJI.getEffectIdentifer(), AnonymousClass0108.LIZ())) {
                ((C0G9D) aLambdaS91S1200000_9.l2).LIZ = effect;
            }
            Continuation continuation2 = (Continuation) aLambdaS91S1200000_9.l1;
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            continuation2.resumeWith(unit);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        boolean z;
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultStickerFilter defaultStickerFilter = (DefaultStickerFilter) aLambdaS91S1200000_9.l2;
        String category = aLambdaS91S1200000_9.s0;
        List<C0G78> list = (List) aLambdaS91S1200000_9.l1;
        defaultStickerFilter.getClass();
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            for (C0G78 c0g78 : list) {
                c0g78.getClass();
                Intrinsics.checkNotNullParameter(category, "category");
                z = true;
                if (c0g78.LIZ(it, category)) {
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS91S1200000_9 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.enterprise.profile.EnterpriseWeChatBindInfo r6 = (com.ss.android.ugc.aweme.enterprise.profile.EnterpriseWeChatBindInfo) r6
            r2 = 0
            if (r6 == 0) goto L26
            java.lang.Boolean r1 = r6.isBind()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L26
            java.lang.Object r1 = r5.l1
            android.content.Context r1 = (android.content.Context) r1
            r0 = 2131824187(0x7f110e3b, float:1.9281195E38)
            java.lang.String r0 = com.bytedance.commerce.base.res.ResUtilKt.getString(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0, r2)
            r0.show()
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            java.lang.Object r0 = r5.l2
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            if (r0 == 0) goto L23
            if (r6 == 0) goto L56
            java.lang.String r4 = r6.getJumpUrl()
            if (r4 == 0) goto L56
            java.lang.String r3 = r5.s0
            java.lang.Object r2 = r5.l2
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            int r0 = r4.length()
            if (r0 <= 0) goto L56
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r0 = "jump_url"
            r1.put(r0, r4)
            r0 = 8
            java.lang.String r0 = X.C028L.LIZ(r3, r1, r1, r0)
            if (r0 == 0) goto L23
            r2.invoke(r0)
            goto L23
        L56:
            java.lang.Object r1 = r5.l2
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.String r0 = r5.s0
            r1.invoke(r0)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS91S1200000_9.invoke$3(kotlin.jvm.internal.ALambdaS91S1200000_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        SQLiteDatabase writeDB = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(writeDB, "$this$writeDB");
        int iDelete = writeDB.delete("local_draft", "video_path = ?", new String[]{aLambdaS91S1200000_9.s0});
        if (iDelete <= 0) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS91S1200000_9.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete failed, result: ");
            sb.append(iDelete);
            objectRef.element = StringBuilderCache.release(sb);
            ((C426560GhH) aLambdaS91S1200000_9.l2).LIZIZ((String) ((Ref.ObjectRef) aLambdaS91S1200000_9.l1).element);
            return Boolean.FALSE;
        }
        C426560GhH c426560GhH = (C426560GhH) aLambdaS91S1200000_9.l2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("delete draft success : ");
        sb2.append(aLambdaS91S1200000_9.s0);
        c426560GhH.LIZJ(StringBuilderCache.release(sb2));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("error_desc", aLambdaS91S1200000_9.s0);
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS91S1200000_9.l2).LJJIII());
        creativeMobEvent.appendParam("shoot_way", ((AwemeDraft) aLambdaS91S1200000_9.l2).LJLZ());
        creativeMobEvent.appendParam("content_type", ((AwemeDraft) aLambdaS91S1200000_9.l2).LJJI());
        creativeMobEvent.appendParam("content_source", ((AwemeDraft) aLambdaS91S1200000_9.l2).LJJ());
        creativeMobEvent.appendParam("draft_type", ((AwemeDraft) aLambdaS91S1200000_9.l2).LJJIJIL());
        ((Function1) aLambdaS91S1200000_9.l1).invoke(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS91S1200000_9.s0);
        clip.setFileUri(aLambdaS91S1200000_9.s0);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setAigcEffectId(((HistoryUnifyAIGCEditUpdateHelper) aLambdaS91S1200000_9.l2).LIZ().getRecordPropModel().getPropId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setType(InfiniResourceMode.VIDEO);
        clip.setFileUrl(aLambdaS91S1200000_9.s0);
        clip.setFileUri(aLambdaS91S1200000_9.s0);
        clip.setVoicePath(((ChangeBanMusicConfig) aLambdaS91S1200000_9.l1).getVoicePath());
        clip.setOriginFps(((VEUtils.VEVideoFileInfo) aLambdaS91S1200000_9.l2).fps);
        clip.setOriginCodeId(((VEUtils.VEVideoFileInfo) aLambdaS91S1200000_9.l2).codec);
        clip.setDuration(((VEUtils.VEVideoFileInfo) aLambdaS91S1200000_9.l2).duration);
        clip.setEndTime(((VEUtils.VEVideoFileInfo) aLambdaS91S1200000_9.l2).duration);
        clip.setOriginWidth(((VEUtils.VEVideoFileInfo) aLambdaS91S1200000_9.l2).width);
        clip.setOriginHeight(((VEUtils.VEVideoFileInfo) aLambdaS91S1200000_9.l2).height);
        clip.setOriginBitrate(((VEUtils.VEVideoFileInfo) aLambdaS91S1200000_9.l2).bitrate);
        clip.setOriginRotation(((VEUtils.VEVideoFileInfo) aLambdaS91S1200000_9.l2).rotation);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS91S1200000_9.s0);
        clip.setFileUri(aLambdaS91S1200000_9.s0);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS91S1200000_9.l1).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setAigcEffectId(((InfiniAICreationNewComponent) aLambdaS91S1200000_9.l2).getCreationData().getRecordPropModel().getPropId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        Job job;
        AICreationTaskInfo aICreationTaskInfo;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((UnifyAIGCEditTaskLogicComponent) aLambdaS91S1200000_9.l2).E0("[queryTaskStatus] querySuccess");
        C0GIW c0giw = (C0GIW) ((LinkedHashMap) ((UnifyAIGCEditTaskLogicComponent) aLambdaS91S1200000_9.l2).g).get(aLambdaS91S1200000_9.s0);
        if (c0giw != null && (job = c0giw.LIZIZ) != null && job.isActive()) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                aICreationTaskInfo = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfo(aLambdaS91S1200000_9.s0);
            } else {
                aICreationTaskInfo = null;
            }
            Continuation continuation = (Continuation) aLambdaS91S1200000_9.l1;
            C416630GFe c416630GFe = new C416630GFe(true, false, aICreationTaskInfo, null, null, null, 100);
            Result.m1866constructorimpl(c416630GFe);
            continuation.resumeWith(c416630GFe);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS91S1200000_9.l1;
            C416630GFe c416630GFe2 = new C416630GFe(false, false, null, null, null, null, 100);
            Result.m1866constructorimpl(c416630GFe2);
            continuation2.resumeWith(c416630GFe2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        Object next;
        Integer source;
        List effects = (List) obj;
        Intrinsics.checkNotNullParameter(effects, "effects");
        String str = aLambdaS91S1200000_9.s0;
        Iterator it = effects.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InfoStickerEffect infoStickerEffect = (InfoStickerEffect) next;
                if (Intrinsics.areEqual(infoStickerEffect.getEffectId(), str) && (source = infoStickerEffect.getSource()) != null && source.intValue() == 1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfoStickerEffect infoStickerEffect2 = (InfoStickerEffect) next;
        if (infoStickerEffect2 != null) {
            ((Function1) aLambdaS91S1200000_9.l1).invoke(new Effect(infoStickerEffect2.getLoki_effect()));
        } else {
            EffectPrefetchComponent effectPrefetchComponent = (EffectPrefetchComponent) aLambdaS91S1200000_9.l2;
            String str2 = aLambdaS91S1200000_9.s0;
            Function1 function1 = (Function1) aLambdaS91S1200000_9.l1;
            ((C0GDR) effectPrefetchComponent.c.getValue()).LJIIJJI(str2, null, new C412870G0s(new ALambdaS893S0100000_9(function1, 1078), new ALambdaS885S0100000_1(function1, (Function1<? super Boolean, Unit>) 337)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        Throwable th = (Throwable) obj;
        String str = "";
        if (th instanceof ApiServerException) {
            String str2 = aLambdaS91S1200000_9.s0;
            long jCurrentTimeMillis = System.currentTimeMillis() - ((Ref.LongRef) aLambdaS91S1200000_9.l2).element;
            ApiException apiException = (ApiException) th;
            String strValueOf = String.valueOf(apiException.getErrorCode());
            String message = apiException.getMessage();
            if (message != null) {
                str = message;
            }
            C21575419Oz.LIZ("/aweme/v1/series/popup/", str2, false, (Map) aLambdaS91S1200000_9.l1, 0, "0", jCurrentTimeMillis, strValueOf, str);
        } else {
            String str3 = aLambdaS91S1200000_9.s0;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - ((Ref.LongRef) aLambdaS91S1200000_9.l2).element;
            String message2 = th.getMessage();
            if (message2 != null) {
                str = message2;
            }
            C21575419Oz.LIZ("/aweme/v1/series/popup/", str3, false, (Map) aLambdaS91S1200000_9.l1, 0, "0", jCurrentTimeMillis2, GeckoXAdapter.INVALID_BUCKET_ID, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        String message;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAigcAsyncService queryTask fail WTF taskId=");
        sb.append(aLambdaS91S1200000_9.s0);
        sb.append(" msg:");
        sb.append(it.getMessage());
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        if ((it instanceof CronetIOException) && (message = it.getMessage()) != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "ERR_TTNET_APP_TIMED_OUT", false, 2, (Object) null) && ((CronetIOException) it).getCronetInternalErrorCode() == -199) {
            ((Function2) aLambdaS91S1200000_9.l2).invoke(new AICreationTaskInfo(null, null, aLambdaS91S1200000_9.s0, 1, null, 0, null, null, 0L, null, null, null, null, null, null, 0, 0, false, 16777203), null);
        } else {
            Function1 function1 = (Function1) aLambdaS91S1200000_9.l1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("server error error=");
            sb2.append(it.getMessage());
            sb2.append("  throwable=");
            sb2.append(it.getCause());
            function1.invoke(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getImageAlbumData().getImageAlbumItems().size());
        Integer num = (Integer) aLambdaS91S1200000_9.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        creativeMobEvent.appendParam("tag_type", aLambdaS91S1200000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS91S1200000_9.s0);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getImageAlbumData().getImageAlbumItems().size());
        Integer num = (Integer) aLambdaS91S1200000_9.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS91S1200000_9.s0);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getImageAlbumData().getImageAlbumItems().size());
        Integer num = (Integer) aLambdaS91S1200000_9.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS91S1200000_9.s0);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS91S1200000_9.l1));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS91S1200000_9.l1).getImageAlbumData().getImageAlbumItems().size());
        Integer num = (Integer) aLambdaS91S1200000_9.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        DraftAttachmentsError draftAttachmentsError;
        String message;
        String strLIZIZ;
        Integer numValueOf;
        Integer numValueOf2;
        long jLIZLLL;
        C425890GgC c425890GgCLIZ;
        Integer numLJI;
        DraftAttachmentsError draftAttachmentsError2;
        String extra;
        C425890GgC c425890GgCLIZ2;
        C425890GgC c425890GgCLIZ3;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("draft_error_tag", aLambdaS91S1200000_9.s0);
        Throwable th = (Throwable) aLambdaS91S1200000_9.l2;
        Integer numValueOf3 = null;
        if (th instanceof DraftAttachmentsError) {
            draftAttachmentsError = (DraftAttachmentsError) th;
        } else {
            draftAttachmentsError = null;
        }
        String str = "error";
        if ((draftAttachmentsError == null || (message = draftAttachmentsError.getMsg()) == null) && (message = ((Throwable) aLambdaS91S1200000_9.l2).getMessage()) == null) {
            message = "error";
        }
        creativeMobEvent.appendParam("draft_error_msg", message);
        BriefAwemeDraft briefAwemeDraft = (BriefAwemeDraft) aLambdaS91S1200000_9.l1;
        if (briefAwemeDraft != null) {
            strLIZIZ = briefAwemeDraft.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        creativeMobEvent.appendParam("creation_id", strLIZIZ);
        BriefAwemeDraft briefAwemeDraft2 = (BriefAwemeDraft) aLambdaS91S1200000_9.l1;
        if (briefAwemeDraft2 == null || (c425890GgCLIZ3 = briefAwemeDraft2.LIZ()) == null || (numValueOf = c425890GgCLIZ3.LIZJ()) == null) {
            BriefAwemeDraft briefAwemeDraft3 = (BriefAwemeDraft) aLambdaS91S1200000_9.l1;
            if (briefAwemeDraft3 instanceof AwemeDraft) {
                numValueOf = Integer.valueOf(((AwemeDraft) briefAwemeDraft3).LJJIJIL());
            } else {
                numValueOf = null;
            }
        }
        creativeMobEvent.appendParam("draft_type", numValueOf);
        BriefAwemeDraft briefAwemeDraft4 = (BriefAwemeDraft) aLambdaS91S1200000_9.l1;
        if (briefAwemeDraft4 == null || (c425890GgCLIZ2 = briefAwemeDraft4.LIZ()) == null || (numValueOf2 = c425890GgCLIZ2.LJIIIIZZ()) == null) {
            BriefAwemeDraft briefAwemeDraft5 = (BriefAwemeDraft) aLambdaS91S1200000_9.l1;
            if (briefAwemeDraft5 instanceof AwemeDraft) {
                numValueOf2 = Integer.valueOf(((AwemeDraft) briefAwemeDraft5).LJLJLLL());
            } else {
                numValueOf2 = null;
            }
        }
        creativeMobEvent.appendParam("publish_step", numValueOf2);
        Throwable th2 = (Throwable) aLambdaS91S1200000_9.l2;
        if ((th2 instanceof DraftAttachmentsError) && (draftAttachmentsError2 = (DraftAttachmentsError) th2) != null && (extra = draftAttachmentsError2.getExtra()) != null) {
            str = extra;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_EXTRA, str);
        BriefAwemeDraft briefAwemeDraft6 = (BriefAwemeDraft) aLambdaS91S1200000_9.l1;
        if (briefAwemeDraft6 != null && (c425890GgCLIZ = briefAwemeDraft6.LIZ()) != null && (numLJI = c425890GgCLIZ.LJI()) != null) {
            numValueOf3 = numLJI;
        } else {
            BriefAwemeDraft briefAwemeDraft7 = (BriefAwemeDraft) aLambdaS91S1200000_9.l1;
            if (briefAwemeDraft7 instanceof AwemeDraft) {
                numValueOf3 = Integer.valueOf(((AwemeDraft) briefAwemeDraft7).LJJIJIIJIL());
            }
        }
        creativeMobEvent.appendParam("save_draft_from", numValueOf3);
        BriefAwemeDraft briefAwemeDraft8 = (BriefAwemeDraft) aLambdaS91S1200000_9.l1;
        if (briefAwemeDraft8 != null) {
            jLIZLLL = briefAwemeDraft8.LIZLLL();
        } else {
            jLIZLLL = 0;
        }
        creativeMobEvent.appendParam("update_time", jLIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        String strLJJIJIIJI;
        Integer numValueOf;
        ContextModel contextModelLJJIFFI;
        ContextModel contextModelLJJIFFI2;
        String createAppVersion;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS91S1200000_9.l1;
        Long longOrNull = null;
        if (awemeDraft != null) {
            strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        } else {
            strLJJIJIIJI = null;
        }
        creativeMobEvent.appendParam("creation_id", strLJJIJIIJI);
        AwemeDraft awemeDraft2 = (AwemeDraft) aLambdaS91S1200000_9.l1;
        if (awemeDraft2 != null) {
            numValueOf = Integer.valueOf(awemeDraft2.LJJIJIL());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("draft_type", numValueOf);
        AwemeDraft awemeDraft3 = (AwemeDraft) aLambdaS91S1200000_9.l1;
        if (awemeDraft3 != null && (contextModelLJJIFFI2 = awemeDraft3.LJJIFFI()) != null && (createAppVersion = contextModelLJJIFFI2.getCreateAppVersion()) != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(createAppVersion);
        }
        creativeMobEvent.appendParam("create_app_version", longOrNull);
        AwemeDraft awemeDraft4 = (AwemeDraft) aLambdaS91S1200000_9.l1;
        int i = 0;
        if (awemeDraft4 != null && (contextModelLJJIFFI = awemeDraft4.LJJIFFI()) != null && contextModelLJJIFFI.isVideoComposerCreation()) {
            i = 1;
        }
        creativeMobEvent.appendParam("is_from_composer", i);
        creativeMobEvent.appendParam("error_msg", aLambdaS91S1200000_9.s0);
        Throwable th = (Throwable) aLambdaS91S1200000_9.l2;
        if (th != null) {
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            creativeMobEvent.appendParam("call_trace", stackTraceString);
            C1G59.LJI(C0GFS.LIZIZ, stackTraceString);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        String strJoinToString$default;
        String str;
        Integer numValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[7];
        String shootWay = ((CreationData) aLambdaS91S1200000_9.l2).getEditReportModel().getShootWay();
        String str2 = "";
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[0] = TuplesKt.to("shoot_way", shootWay);
        String aigcCreateWay = ((EditPageSlideEffectMobModel) aLambdaS91S1200000_9.l1).getAigcCreateWay();
        if (aigcCreateWay == null) {
            aigcCreateWay = "";
        }
        pairArr[1] = TuplesKt.to("aigc_create_way", aigcCreateWay);
        List<String> customizedKeywords = ((EditPageSlideEffectMobModel) aLambdaS91S1200000_9.l1).getCustomizedKeywords();
        if (customizedKeywords == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(customizedKeywords, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
            strJoinToString$default = "";
        }
        pairArr[2] = TuplesKt.to("key_words_list", strJoinToString$default);
        String customizedPropId = aLambdaS91S1200000_9.s0;
        if (customizedPropId == null && (customizedPropId = ((EditPageSlideEffectMobModel) aLambdaS91S1200000_9.l1).getCustomizedPropId()) == null) {
            customizedPropId = "";
        }
        pairArr[3] = TuplesKt.to("prop_id", customizedPropId);
        String templateId = ((EditPageSlideEffectMobModel) aLambdaS91S1200000_9.l1).getTemplateId();
        if (templateId == null) {
            templateId = "";
        }
        pairArr[4] = TuplesKt.to("original_prop_id", templateId);
        if (((EditPageSlideEffectMobModel) aLambdaS91S1200000_9.l1).isAICreationProp()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[5] = TuplesKt.to("is_sticker_aigc", str);
        AICreationEditModel aiCreationEditModel = ((EditPageSlideEffectMobModel) aLambdaS91S1200000_9.l1).getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            numValueOf = Integer.valueOf(aiCreationEditModel.getAigcType());
        } else {
            numValueOf = null;
        }
        String strLJJL = C418540GMn.LJJL(numValueOf);
        if (strLJJL != null) {
            str2 = strLJJL;
        }
        pairArr[6] = TuplesKt.to("aigc_type", str2);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        AigcClickType aigcClickType;
        String taskId;
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        InterfaceC418710GNe interfaceC418710GNe = ((UnifyAIGCEditLoadingUIComponent) aLambdaS91S1200000_9.l2).v;
        if (interfaceC418710GNe != null) {
            interfaceC418710GNe.LIZLLL(setAIGCMobParams, (AICreationTaskInfo) aLambdaS91S1200000_9.l1, aLambdaS91S1200000_9.s0);
        }
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        String value = aLambdaS91S1200000_9.s0;
        UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = (UnifyAIGCEditLoadingUIComponent) aLambdaS91S1200000_9.l2;
        AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) aLambdaS91S1200000_9.l1;
        AigcClickType.Companion.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        AigcClickType[] aigcClickTypeArrValues = AigcClickType.values();
        int length = aigcClickTypeArrValues.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                aigcClickType = aigcClickTypeArrValues[i2];
                if (Intrinsics.areEqual(aigcClickType.getValue(), value)) {
                    break;
                }
                i2++;
            } else {
                aigcClickType = null;
                break;
            }
        }
        businessMobParams.setExitMethod(aigcClickType);
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        if (!UnifyAIGCEffectConfig.LJIILL(unifyAIGCEditLoadingUIComponent.getCreationData())) {
            businessMobParams.setAsync(unifyAIGCEditLoadingUIComponent.I0());
        }
        if (!Intrinsics.areEqual(value, AigcClickType.NEXT.getValue())) {
            i = -2;
        }
        businessMobParams.setStatus(i);
        if ((aICreationTaskInfo == null || (taskId = aICreationTaskInfo.getTaskId()) == null) && (taskId = unifyAIGCEditLoadingUIComponent.p) == null) {
            taskId = "";
        }
        businessMobParams.setTaskId(taskId);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$45(kotlin.jvm.internal.ALambdaS91S1200000_9 r9, java.lang.Object r10) {
        /*
            r8 = r10
            com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState r8 = (com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState) r8
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent) r0
            boolean r0 = r0.gg()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent) r0
            boolean r0 = r0.u0()
            if (r0 != 0) goto L29
            boolean r0 = com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig.LIZ()
            if (r0 != 0) goto L29
            java.lang.Object r1 = r9.l2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r1 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent) r1
            java.lang.String r0 = r9.s0
            r1.X0(r8, r0)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r7 = r9.l2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r7 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent) r7
            java.lang.Object r6 = r9.l1
            X.0GGh r6 = (X.C416920GGh) r6
            java.lang.String r9 = r9.s0
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r7.k
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            r5 = 0
            if (r0 == 0) goto L95
            java.util.List r0 = r0.getModelIdList()
        L40:
            boolean r4 = X.C1748690vUu.LIZIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r7.k
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L92
            java.util.List r3 = X.C418540GMn.LJ(r0)
            r2 = 1
            if (r3 == 0) goto L93
            int r0 = r3.size()
            if (r0 != r2) goto L93
            java.lang.String r0 = "record"
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L93
        L61:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[setRetryBtnState] setRetryBtnStateForError: "
            r1.append(r0)
            if (r6 == 0) goto L6e
            X.0GID r5 = r6.LIZJ
        L6e:
            r1.append(r5)
            java.lang.String r0 = " scenario:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.N0(r0)
            if (r4 != 0) goto L97
            if (r2 != 0) goto L97
            androidx.lifecycle.LifecycleCoroutineScope r0 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r7)
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1 r5 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r0.launchWhenCreated(r5)
            goto L26
        L92:
            r3 = r5
        L93:
            r2 = 0
            goto L61
        L95:
            r0 = r5
            goto L40
        L97:
            r7.X0(r8, r9)
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS91S1200000_9.invoke$45(kotlin.jvm.internal.ALambdaS91S1200000_9, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        String str;
        Map<String, String> map;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str2 = aLambdaS91S1200000_9.s0;
        CreationData creationData = (CreationData) aLambdaS91S1200000_9.l1;
        InfiniThumbnailMobUtils.LIZ(creationData, creativeMobEvent);
        Map<String, Map<String, String>> composerMob = creationData.getPassThroughData().getComposerMob();
        if (composerMob != null && (map = composerMob.get(str2)) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        creativeMobEvent.appendParam("is_delete", ((C425680Gfr) aLambdaS91S1200000_9.l2).LIZJ);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("pre_multi_content", ((C425680Gfr) aLambdaS91S1200000_9.l2).LIZLLL);
        if (CreationReviewerExtKt.LLLLZLLIL((CreationData) aLambdaS91S1200000_9.l1)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_note", str);
        C425680Gfr c425680Gfr = (C425680Gfr) aLambdaS91S1200000_9.l2;
        if (c425680Gfr.LIZJ == 0) {
            creativeMobEvent.appendParam("to_loc", c425680Gfr.LIZ);
            creativeMobEvent.appendParam("pre_loc", ((C425680Gfr) aLambdaS91S1200000_9.l2).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS91S1200000_9 aLambdaS91S1200000_9, Object obj) {
        Long longOrNull;
        FeedShareAwemeDetailsResp feedShareAwemeDetailsResp = (FeedShareAwemeDetailsResp) obj;
        List<Aweme> items = feedShareAwemeDetailsResp.getItems();
        if (items != null && !items.isEmpty()) {
            ((FeedShareHostRecommendModel) aLambdaS91S1200000_9.l2).getClass();
            List<Aweme> items2 = feedShareAwemeDetailsResp.getItems();
            Aweme aweme = null;
            if (items2 != null) {
                String str = aLambdaS91S1200000_9.s0;
                FeedShareHostRecommendModel feedShareHostRecommendModel = (FeedShareHostRecommendModel) aLambdaS91S1200000_9.l2;
                for (Aweme aweme2 : items2) {
                    if (Intrinsics.areEqual(aweme2.getAid(), str)) {
                        aweme = aweme2;
                    } else {
                        String aid = aweme2.getAid();
                        if (aid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid)) != null) {
                            feedShareHostRecommendModel.g.put(Long.valueOf(longOrNull.longValue()), aweme2);
                        }
                    }
                }
                if (aweme != null) {
                    FeedShareHostRecommendModel feedShareHostRecommendModel2 = (FeedShareHostRecommendModel) aLambdaS91S1200000_9.l2;
                    aweme.setRequestId("");
                    ?? feedItemList = new FeedItemList();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aweme);
                    feedItemList.setItems(arrayList);
                    feedShareHostRecommendModel2.mData = feedItemList;
                    feedShareHostRecommendModel2.LJJI(C0G0D.LIZIZ(feedItemList.getItems()));
                    List<InterfaceC410620Fwf> list = feedShareHostRecommendModel2.mNotifyListeners;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC410620Fwf) it.next()).onSuccess();
                        }
                    }
                }
            }
            Function0 function0 = (Function0) aLambdaS91S1200000_9.l1;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            Function0 function02 = (Function0) aLambdaS91S1200000_9.l1;
            if (function02 != null) {
                function02.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS91S1200000_9 r77, java.lang.Object r78) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS91S1200000_9.invoke$14(kotlin.jvm.internal.ALambdaS91S1200000_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(String str, String str2, AwemeDraft awemeDraft, Function1<? super EventMapBuilder, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(String str, String str2, AICreationTaskInfo aICreationTaskInfo, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = aICreationTaskInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(String str, String str2, AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity, List<AICreationLoraImageCheckResult> list) {
        super(1);
        this.$t = list;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = aICreationLoraUploadResultActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(String str, String str2, Ref.LongRef longRef, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(String str, String str2, Long l, Function1<? super C0GNX, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S1200000_9(String str, String str2, C0G9D c0g9d, Continuation<? super Unit> continuation) {
        super(1);
        this.$t = continuation;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = c0g9d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, Throwable th, BriefAwemeDraft briefAwemeDraft, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = th;
        this.l1 = briefAwemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1200000_9(String str, TEImageFactory.ImageInfo imageInfo, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = imageInfo;
        this.l1 = creationData;
    }
}
