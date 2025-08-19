package com.ss.android.ugc.aweme.social;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.social.log.ComposerLogUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.music.Music;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startAIGCAlbumWithCreation$2$3$1$1", f = "ComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ComposerServiceImpl$startAIGCAlbumWithCreation$2$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BizData $bizData;
    public final /* synthetic */ Object $context;
    public final /* synthetic */ Creation $creation;
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ Effect $it;
    public final /* synthetic */ Ref.ObjectRef<AiPortraitModelListResponse> $multiPortraitModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$startAIGCAlbumWithCreation$2$3$1$1(Object obj, BizData bizData, Creation creation, Effect effect, Ref.ObjectRef<AiPortraitModelListResponse> objectRef, String str, Continuation<? super ComposerServiceImpl$startAIGCAlbumWithCreation$2$3$1$1> continuation) {
        super(2, continuation);
        this.$context = obj;
        this.$bizData = bizData;
        this.$creation = creation;
        this.$it = effect;
        this.$multiPortraitModel = objectRef;
        this.$effectId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposerServiceImpl$startAIGCAlbumWithCreation$2$3$1$1(this.$context, this.$bizData, this.$creation, this.$it, this.$multiPortraitModel, this.$effectId, continuation);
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
            IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
            Object obj2 = this.$context;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.content.Context");
            Context context = (Context) obj2;
            String shootWay = this.$bizData.getShootWay();
            if (shootWay == null) {
                shootWay = "";
            }
            final Object obj3 = this.$context;
            final Creation creation = this.$creation;
            final BizData bizData = this.$bizData;
            final Effect effect = this.$it;
            final Ref.ObjectRef<AiPortraitModelListResponse> objectRef = this.$multiPortraitModel;
            final String str = this.$effectId;
            orDefault$default.asyncServiceWithActivity(context, shootWay, new SimpleServiceLoadCallback() { // from class: X.0GaA
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    String creationId;
                    String vidFeatures;
                    Music music;
                    Intrinsics.checkNotNullParameter(service, "service");
                    if (obj3 instanceof Activity) {
                        IRecordService iRecordServiceRecordService = service.uiService().recordService();
                        Activity activity = (Activity) obj3;
                        Creation creation2 = creation;
                        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        String shootEnterFrom = bizData.getShootEnterFrom();
                        String str2 = "";
                        if (shootEnterFrom == null) {
                            shootEnterFrom = "";
                        }
                        String musicId = null;
                        String strLJJL = null;
                        String shootWay2 = null;
                        AIGCMobData aIGCMobData = new AIGCMobData("", AIGCMobUtils.LJIIJJI("", shootEnterFrom), null, "inspiration", null);
                        String aIType = EditReportModelKt.getAIType(effect);
                        if (aIType != null) {
                            strLJJL = C418540GMn.LJJL(Integer.valueOf(EditReportModelKt.aigcType(aIType)));
                        }
                        EditorComposer infiniEditor = creation.getInfiniEditor();
                        if (infiniEditor != null && (music = infiniEditor.getMusic()) != null) {
                            musicId = music.getMusicId();
                        }
                        AiPortraitModelListResponse aiPortraitModelListResponse = objectRef.element;
                        String strLIZLLL = C0RQX.LIZLLL(effect);
                        String strLJJIFFI = C418540GMn.LJJIFFI(effect);
                        Effect effect2 = effect;
                        String str3 = str;
                        AICreationModel aICreationModel = new AICreationModel(true, effect2, str3, listEmptyList, null, null, str3, "aicreation_record_enter_from_schema", musicId, str3, aIGCMobData, strLJJL, null, null, null, null, null, null, null, null, aiPortraitModelListResponse, null, null, null, null, null, null, strLJJIFFI, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), strLIZLLL, null, null, null, null, null);
                        String enterFrom = bizData.getEnterFrom();
                        if (enterFrom != null) {
                            str2 = enterFrom;
                        }
                        HashMap map = new HashMap();
                        AlbumComposer album = creation.getAlbum();
                        if (album != null && (vidFeatures = album.getVidFeatures()) != null && !StringsKt__StringsKt.isBlank(vidFeatures)) {
                            map.put("extra_features_json", vidFeatures);
                        }
                        IRecordService.DefaultImpls.startAICreationPage$default(iRecordServiceRecordService, activity, creation2, aICreationModel, str2, null, false, false, null, null, null, null, map, 2032, null);
                        ComposerLogUtils.LogText logTextLIZ = ComposerLogUtils.LIZ(new ComposerLogUtils(), true, null, 6);
                        ComposerLogUtils.ComposerStage composerStage = ComposerLogUtils.ComposerStage.AIGC;
                        BizData bizData2 = creation.getBizData();
                        if (bizData2 != null) {
                            creationId = bizData2.getCreationId();
                        } else {
                            creationId = null;
                        }
                        BizData bizData3 = creation.getBizData();
                        if (bizData3 != null) {
                            shootWay2 = bizData3.getShootWay();
                        }
                        C0LCE.LIZ(logTextLIZ, composerStage, creationId, shootWay2);
                    }
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
