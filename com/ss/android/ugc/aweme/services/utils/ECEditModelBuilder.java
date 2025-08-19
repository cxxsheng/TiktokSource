package com.ss.android.ugc.aweme.services.utils;

import X.C0GGK;
import X.C2268221DjV;
import X.C416000GCt;
import X.C426320Ggt;
import X.C502410JgK;
import X.C520050KKy;
import android.app.Activity;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.services.external.draft.FunExtKt;
import com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniECModel;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class ECEditModelBuilder {
    public static final ECEditModelBuilder INSTANCE = new ECEditModelBuilder();
    public static final Map<String, Function2<Boolean, String, Unit>> ecPublishMap = new LinkedHashMap();

    @JvmStatic
    public static final Function2<Boolean, String, Unit> getStashedCallback(String str) {
        return ecPublishMap.get(str);
    }

    @JvmStatic
    public static final void removeStashedECCallback(String createID) {
        Intrinsics.checkNotNullParameter(createID, "createID");
        ecPublishMap.remove(createID);
    }

    @JvmStatic
    public static final boolean isCommerceDetailShare(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        return Intrinsics.areEqual(editModel.getEditReportModel().getShootWay(), "product_detail_share");
    }

    @JvmStatic
    public static final boolean isCommerceSuccessShare(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        return Intrinsics.areEqual(editModel.getEditReportModel().getShootWay(), "comment_success_page_commerce_share");
    }

    @JvmStatic
    public static final boolean isCommerceDetailShare(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "product_detail_share");
    }

    @JvmStatic
    public static final boolean isCommerceSuccessShare(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "comment_success_page_commerce_share");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder$saveDraft$1", f = "ECEditModelBuilder.kt", i = {}, l = {332}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder$saveDraft$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2433471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ VideoPublishEditModel $model;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433471(VideoPublishEditModel videoPublishEditModel, Continuation<? super C2433471> continuation) {
            super(2, continuation);
            this.$model = videoPublishEditModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2433471(this.$model, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C2268221DjV.LIZ().LJJLIIIJL();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                VideoPublishEditModel videoPublishEditModel = this.$model;
                SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.EC_PUBLISH_FAIL, AFLambdaS362S0000000_9.get$arr$(210));
                this.label = 1;
                if (draftSaveService.mo960saveDraft0E7RQCE(videoPublishEditModel, saveRequestSave, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder$saveDraft$2", f = "ECEditModelBuilder.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder$saveDraft$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2433482 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CreationData $creationData;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433482(CreationData creationData, Continuation<? super C2433482> continuation) {
            super(2, continuation);
            this.$creationData = creationData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2433482(this.$creationData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C2268221DjV.LIZ().LJJLIIIJL();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                CreationData creationData = this.$creationData;
                SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.EC_PUBLISH_FAIL, AFLambdaS362S0000000_9.get$arr$(211));
                this.label = 1;
                if (draftSaveService.mo960saveDraft0E7RQCE(creationData, saveRequestSave, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder$saveEcDraft$1", f = "ECEditModelBuilder.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder$saveEcDraft$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2433491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AwemeDraft>, Object> {
        public final /* synthetic */ HashMap<String, String> $anchorExtra;
        public final /* synthetic */ CreationData $creationData;
        public final /* synthetic */ DraftSaveFrom $saveFrom;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433491(CreationData creationData, DraftSaveFrom draftSaveFrom, HashMap<String, String> map, Continuation<? super C2433491> continuation) {
            super(2, continuation);
            this.$creationData = creationData;
            this.$saveFrom = draftSaveFrom;
            this.$anchorExtra = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2433491(this.$creationData, this.$saveFrom, this.$anchorExtra, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AwemeDraft> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo960saveDraft0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objMo960saveDraft0E7RQCE = ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C2268221DjV.LIZ().LJJLIIIJL();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                CreationData creationData = this.$creationData;
                InvisibleSaveRequest invisibleSaveRequestInvisibleSave = SaveRequestKt.invisibleSave(this.$saveFrom, new ALambdaS482S0200000_9(creationData, (CreationData) this.$anchorExtra, (HashMap<String, String>) 63));
                this.label = 1;
                objMo960saveDraft0E7RQCE = draftSaveService.mo960saveDraft0E7RQCE(creationData, invisibleSaveRequestInvisibleSave, this);
                if (objMo960saveDraft0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (Result.m1872isFailureimpl(objMo960saveDraft0E7RQCE)) {
                return null;
            }
            return objMo960saveDraft0E7RQCE;
        }
    }

    @JvmStatic
    public static final PublishCallback createECPublishCallback(final CreationData creationData, final AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(draft, "draft");
        return new PublishCallback() { // from class: com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder.createECPublishCallback.2
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "shopping_order_publish_task";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) {
                String aid;
                CreateAwemeResponse createAwemeResponse;
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    return;
                }
                Aweme aweme = null;
                String str = "";
                if (result instanceof C502410JgK) {
                    CreativeStyleToastFactory.LIZJ(topActivity, topActivity.getString(R.string.__res_0x7f1128b5));
                    try {
                        TerminalMonitor.monitorStatusRate("aweme_commerce_share_order_publish_rate", 1, new JSONObject());
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ut.ECEditModelBuilder$createECPublishCallback$2", "ofin1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                    if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null) {
                        aweme = createAwemeResponse.aweme;
                    }
                    if (ECEditModelBuilder.isCommerceDetailShare(creationData)) {
                        CommercePublishShareUtils.INSTANCE.tryShowImShareDialog(topActivity, aweme, null);
                    }
                    Function2<Boolean, String, Unit> function2 = ECEditModelBuilder.ecPublishMap.get(model.getCreationId());
                    if (function2 != null) {
                        Boolean bool = Boolean.TRUE;
                        if (aweme != null && (aid = aweme.getAid()) != null) {
                            str = aid;
                        }
                        function2.invoke(bool, str);
                    }
                    ECEditModelBuilder.removeStashedECCallback(model.getCreationId());
                    return;
                }
                if (result instanceof C520050KKy) {
                    try {
                        TerminalMonitor.monitorStatusRate("aweme_commerce_share_order_publish_rate", 0, new JSONObject());
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser.ut.ECEditModelBuilder$createECPublishCallback$2", "ofin1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (ECEditModelBuilder.isCommerceDetailShare(creationData)) {
                        CommercePublishShareUtils.INSTANCE.tryShowUploadRecover(topActivity, draft);
                        ECEditModelBuilder.INSTANCE.saveDraft(topActivity, creationData, draft);
                    } else {
                        DraftServiceOld.LIZ.LIZJ(draft, "publish_auto_trigger", true, true);
                    }
                    Function2<Boolean, String, Unit> function22 = ECEditModelBuilder.ecPublishMap.get(model.getCreationId());
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, "");
                        return;
                    }
                    return;
                }
                ECEditModelBuilder.removeStashedECCallback(model.getCreationId());
                Function2<Boolean, String, Unit> function23 = ECEditModelBuilder.ecPublishMap.get(model.getCreationId());
                if (function23 != null) {
                    function23.invoke(Boolean.FALSE, "");
                }
                if (!ECEditModelBuilder.isCommerceDetailShare(creationData)) {
                    DraftServiceOld.LIZ.LIZJ(draft, "publish_auto_trigger", true, true);
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            @Deprecated(message = "请使用onStageUpdateV2")
            public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
            }
        };
    }

    @JvmStatic
    public static final void stashPublishData(String createID, Function2<? super Boolean, ? super String, Unit> callBack) {
        Intrinsics.checkNotNullParameter(createID, "createID");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ecPublishMap.put(createID, callBack);
    }

    @JvmStatic
    public static final AwemeDraft createDraft(CreationData creationData, HashMap<String, String> anchorExtra) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(anchorExtra, "anchorExtra");
        AwemeDraft awemeDraftLIZLLL = CreationDataDraftExtKt.LIZLLL(null, creationData, "to_publish");
        if (!isCommerceDetailShare(creationData)) {
            awemeDraftLIZLLL.LLLLLLZ(50);
        }
        attachCommerceAnchor(awemeDraftLIZLLL, anchorExtra);
        return awemeDraftLIZLLL;
    }

    @JvmStatic
    public static final PublishCallback createECPublishCallback(final VideoPublishEditModel editModel, final AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(draft, "draft");
        return new PublishCallback() { // from class: com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder.createECPublishCallback.1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "shopping_order_publish_task";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) {
                Aweme aweme;
                String aid;
                CreateAwemeResponse createAwemeResponse;
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    return;
                }
                String str = "";
                if (result instanceof C502410JgK) {
                    CreativeStyleToastFactory.LIZJ(topActivity, topActivity.getString(R.string.__res_0x7f1128b5));
                    try {
                        TerminalMonitor.monitorStatusRate("aweme_commerce_share_order_publish_rate", 1, new JSONObject());
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ut.ECEditModelBuilder$createECPublishCallback$1", "ofin1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                    if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null) {
                        aweme = createAwemeResponse.aweme;
                    } else {
                        aweme = null;
                    }
                    if (ECEditModelBuilder.isCommerceDetailShare(editModel)) {
                        CommercePublishShareUtils.INSTANCE.tryShowImShareDialog(topActivity, aweme, null);
                    }
                    Function2<Boolean, String, Unit> function2 = ECEditModelBuilder.ecPublishMap.get(model.getCreationId());
                    if (function2 != null) {
                        Boolean bool = Boolean.TRUE;
                        if (aweme != null && (aid = aweme.getAid()) != null) {
                            str = aid;
                        }
                        function2.invoke(bool, str);
                    }
                    ECEditModelBuilder.removeStashedECCallback(model.getCreationId());
                } else if (result instanceof C520050KKy) {
                    try {
                        TerminalMonitor.monitorStatusRate("aweme_commerce_share_order_publish_rate", 0, new JSONObject());
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser.ut.ECEditModelBuilder$createECPublishCallback$1", "ofin1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (ECEditModelBuilder.isCommerceDetailShare(editModel)) {
                        CommercePublishShareUtils.INSTANCE.tryShowUploadRecover(topActivity, draft);
                        ECEditModelBuilder.INSTANCE.saveDraft(topActivity, editModel, draft);
                    }
                    Function2<Boolean, String, Unit> function22 = ECEditModelBuilder.ecPublishMap.get(model.getCreationId());
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, "");
                    }
                } else {
                    ECEditModelBuilder.removeStashedECCallback(model.getCreationId());
                    Function2<Boolean, String, Unit> function23 = ECEditModelBuilder.ecPublishMap.get(model.getCreationId());
                    if (function23 != null) {
                        function23.invoke(Boolean.FALSE, "");
                    }
                }
                if (!ECEditModelBuilder.isCommerceDetailShare(editModel)) {
                    DraftServiceOld.LIZ.LIZJ(draft, "publish_auto_trigger", true, true);
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            @Deprecated(message = "请使用onStageUpdateV2")
            public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
            }
        };
    }

    @JvmStatic
    public static final Bundle buildParams(Bundle bundle, VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        bundle.putSerializable("extra_video_publish_args", editModel);
        bundle.putBoolean("enter_record_from_other_platform", true);
        bundle.putBoolean("is_from_comment_page", false);
        if (editModel.isImageEditMode()) {
            bundle.putBoolean("image_album_story", true);
        }
        return bundle;
    }

    @JvmStatic
    public static final AwemeDraft createDraft(VideoPublishEditModel editModel, HashMap<String, String> anchorExtra) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(anchorExtra, "anchorExtra");
        AwemeDraft awemeDraftLIZIZ = PublishExtKt.LIZIZ(editModel, "to_publish");
        if (!isCommerceDetailShare(editModel)) {
            awemeDraftLIZIZ.LLLLLLZ(50);
        }
        attachCommerceAnchor(awemeDraftLIZIZ, anchorExtra);
        return awemeDraftLIZIZ;
    }

    @JvmStatic
    public static final Bundle buildParams(Bundle bundle, CreationData creationData) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        bundle.putSerializable("extra_infini_publish_args", creationData);
        bundle.putBoolean("enter_record_from_other_platform", true);
        bundle.putBoolean("is_from_comment_page", false);
        if (CreationReviewerExtKt.LLLLLLZ(creationData)) {
            bundle.putBoolean("image_album_story", true);
        }
        return bundle;
    }

    @JvmStatic
    public static final void attachCommerceAnchor(AwemeDraft draft, HashMap<String, String> anchorExtra) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(anchorExtra, "anchorExtra");
        if (draft.LJJIJ().getCommerce() != null && anchorExtra.containsKey("anchor")) {
            try {
                JSONObject jSONObject = new JSONObject(anchorExtra.get("anchor"));
                Anchor anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
                anchor.setType(JSONObjectProtectorUtils.getInt(jSONObject, "type"));
                anchor.setId(JSONObjectProtectorUtils.getString(jSONObject, "id"));
                anchor.setContent(JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_CONTENT));
                anchor.setSource(JSONObjectProtectorUtils.getInt(jSONObject, "source"));
                anchor.setFrom("outer_add");
                CommerceModel commerce = draft.LJJIJ().getCommerce();
                if (commerce != null) {
                    commerce.setAnchor(anchor);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.ut.ece7", "attcom7anc", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    @JvmStatic
    public static final AwemeDraft saveEcDraft(CreationData creationData, DraftSaveFrom saveFrom, HashMap<String, String> anchorExtra) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        Intrinsics.checkNotNullParameter(anchorExtra, "anchorExtra");
        AwemeDraft awemeDraft = (AwemeDraft) FunExtKt.syncGet(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new C2433491(creationData, saveFrom, anchorExtra, null));
        if (awemeDraft == null) {
            return createDraft(creationData, anchorExtra);
        }
        return awemeDraft;
    }

    public final void saveDraft(Activity activity, CreationData creationData, AwemeDraft awemeDraft) {
        if (!C416000GCt.LIZ()) {
            C2268221DjV.LIZ().LJIJI().LIZ(activity, new C426320Ggt<>(DraftSaveFrom.EC_PUBLISH_FAIL, awemeDraft, creationData, null), true, null, AFLambdaS365S0000000_12.get$arr$(677), AFLambdaS425S0000000_12.get$arr$(25));
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new C2433482(creationData, null), 2, null);
        }
    }

    public final void saveDraft(Activity activity, VideoPublishEditModel videoPublishEditModel, AwemeDraft awemeDraft) {
        if (!C416000GCt.LIZ()) {
            C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(DraftSaveFrom.EC_PUBLISH_FAIL, awemeDraft, videoPublishEditModel, null);
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld.LIZ.LJIJJLI(true, c426320Ggt, null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new C2433471(videoPublishEditModel, null), 2, null);
    }

    @JvmStatic
    public static final CreationData buildCreationData(Bundle bundle, HashMap<String, String> anchorExtra, Object obj) {
        AVMusic music;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(anchorExtra, "anchorExtra");
        if (obj instanceof CreationData) {
            CreationData creationData = (CreationData) obj;
            if (creationData != null) {
                creationData.setEcModel(new InfiniECModel(true, false, null));
                InfiniECModel ecModel = creationData.getEcModel();
                if (ecModel != null) {
                    ecModel.setNeedPoiData(false);
                }
                String string = bundle.getString("music_id", "");
                Intrinsics.checkNotNull(string);
                if (string.length() > 0 && (music = creationData.getEditorData().getAudioData().getMusic()) != null) {
                    music.mid = string;
                }
                String string2 = bundle.getString("text", "");
                Intrinsics.checkNotNull(string2);
                if (string2.length() > 0) {
                    creationData.getPublishModel().setText(string2);
                }
                InfiniECModel ecModel2 = creationData.getEcModel();
                if (ecModel2 != null) {
                    ecModel2.setCommerceShowOffVideo(true);
                }
                InfiniECModel ecModel3 = creationData.getEcModel();
                if (ecModel3 != null) {
                    ecModel3.setEcVideoArgs(anchorExtra);
                }
                if (isCommerceDetailShare(creationData) || CreationReviewerExtKt.m(creationData)) {
                    creationData.getPublishModel().setFromShortCutPublish(true);
                }
                if (isCommerceDetailShare(creationData)) {
                    creationData.getEditReportModel().setShootWay("product_detail_share");
                } else {
                    if (isCommerceSuccessShare(creationData)) {
                        creationData.getEditReportModel().setShootWay("comment_success_page_commerce_share");
                        return creationData;
                    }
                    creationData.getEditReportModel().setShootWay("commerce_share");
                    return creationData;
                }
            }
            return creationData;
        }
        return null;
    }

    @JvmStatic
    public static final VideoPublishEditModel buildEditModel(Bundle bundle, HashMap<String, String> anchorExtra, Object obj) {
        VideoPublishEditModel videoPublishEditModel;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(anchorExtra, "anchorExtra");
        String filePath = bundle.getString("local_video_path", "");
        if (!(obj instanceof VideoPublishEditModel) || (videoPublishEditModel = (VideoPublishEditModel) obj) == null) {
            Intrinsics.checkNotNull(filePath);
            ECEditModelBuilder$buildEditModel$editModel$1 callback = new IAVPublishService.EncodeSynthetiseCallback() { // from class: com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder$buildEditModel$editModel$1
                @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService.EncodeSynthetiseCallback
                public final void onCallback(String str, String str2) {
                }
            };
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(callback, "callback");
            videoPublishEditModel = new VideoPublishEditModel();
            VideoPublishEditModelExtKt.LJJLIIIJ(videoPublishEditModel, filePath, callback);
            VideoPublishEditModelExtKt.LJIILL(videoPublishEditModel, AwemePermissionModifierTag.THIRD_LINK_PATH_CONSTRUCT_VIDEO);
        }
        videoPublishEditModel.needPoiData = false;
        String string = bundle.getString("music_id", "");
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            videoPublishEditModel.musicId = string;
        }
        String string2 = bundle.getString("text", "");
        Intrinsics.checkNotNull(string2);
        if (string2.length() > 0) {
            videoPublishEditModel.getPublishModel().setText(string2);
        }
        videoPublishEditModel.setCommerceShowOffVideo(true);
        videoPublishEditModel.setEcVideoArgs(anchorExtra);
        if (isCommerceDetailShare(videoPublishEditModel) || videoPublishEditModel.isSocialExpressStory()) {
            videoPublishEditModel.getPublishModel().setFromShortCutPublish(true);
        }
        if (isCommerceDetailShare(videoPublishEditModel)) {
            videoPublishEditModel.getEditReportModel().setShootWay("product_detail_share");
        } else if (isCommerceSuccessShare(videoPublishEditModel)) {
            videoPublishEditModel.getEditReportModel().setShootWay("comment_success_page_commerce_share");
        } else {
            videoPublishEditModel.getEditReportModel().setShootWay("commerce_share");
        }
        videoPublishEditModel.getEditReportModel().setActivityExtraJson(bundle.getString("activity_extra_json"));
        videoPublishEditModel.getEditReportModel().getPublishTrackJson().put("shaidan_source_page", bundle.getString("shaidan_source_page", ""));
        return videoPublishEditModel;
    }
}
