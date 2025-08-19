package com.ss.android.ugc.aweme.aigc;

import X.C0GIQ;
import X.C0GTC;
import X.C0GTD;
import X.C418540GMn;
import X.C431840Gpn;
import android.app.Activity;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.AICreationNoticeBannerInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.property.AICreationQueuePushText;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$popTopNotice$1", f = "AigcAbilityServiceImpl.kt", i = {0, 1}, l = {662, 665}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl$popTopNotice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ String $aiCreationSelectedImgPath;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ String $filePath;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcAbilityServiceImpl$popTopNotice$1(String str, Activity activity, String str2, Effect effect, String str3, Continuation<? super AigcAbilityServiceImpl$popTopNotice$1> continuation) {
        super(2, continuation);
        this.$aiCreationSelectedImgPath = str;
        this.$activity = activity;
        this.$creationId = str2;
        this.$effect = effect;
        this.$filePath = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AigcAbilityServiceImpl$popTopNotice$1 aigcAbilityServiceImpl$popTopNotice$1 = new AigcAbilityServiceImpl$popTopNotice$1(this.$aiCreationSelectedImgPath, this.$activity, this.$creationId, this.$effect, this.$filePath, continuation);
        aigcAbilityServiceImpl$popTopNotice$1.L$0 = obj;
        return aigcAbilityServiceImpl$popTopNotice$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$popTopNotice$1$1", f = "AigcAbilityServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$popTopNotice$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Effect $effect;
        public final /* synthetic */ String $filePath;
        public final /* synthetic */ C0GIQ $result;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0GIQ c0giq, String str, Effect effect, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = c0giq;
            this.$filePath = str;
            this.$effect = effect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.$filePath, this.$effect, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C0GIQ c0giq = this.$result;
                if ((c0giq == null || (str = c0giq.LIZLLL) == null) && (str = this.$filePath) == null) {
                    return Unit.INSTANCE;
                }
                IExternalService orNull = IExternalService.Companion.getOrNull();
                String strLJIIJ = null;
                if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                    Effect effect = this.$effect;
                    if (effect != null) {
                        strLJIIJ = C418540GMn.LJIIJ(effect);
                    }
                    C431840Gpn c431840Gpn = AICreationQueuePushText.LIZ;
                    iAICreationQueueServiceAiCreationQueueService.popTopNotice(new AICreationNoticeBannerInfo(strLJIIJ, str, AICreationQueuePushText.LIZJ, AICreationQueuePushText.LIZLLL, null, Boolean.FALSE, null, false, null, null));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        List<UrlModel> covers;
        UrlModel urlModel;
        List<String> url_list;
        String str;
        String str2;
        List<UrlModel> covers2;
        UrlModel urlModel2;
        List<String> url_list2;
        String str3;
        List<UrlModel> covers3;
        UrlModel urlModel3;
        List<String> url_list3;
        Object objCreateFailure;
        C0GIQ c0giq;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    c0giq = (C0GIQ) obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                c0giq = (C0GIQ) obj;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            String str4 = "";
            if (AIGCRetryConfig.LIZ()) {
                String str5 = this.$aiCreationSelectedImgPath;
                if (str5 != null && FileUtils.LIZJ(str5)) {
                    Activity activity = this.$activity;
                    String creationId = this.$creationId;
                    C0GTD c0gtd = new C0GTD();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(creationId, "creationId");
                    try {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str5);
                        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                        Pair pairLIZ = C0GTC.LIZ(activity, creationId, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, true, c0gtd);
                        objCreateFailure = new C0GIQ(true, str5, (String) pairLIZ.getFirst(), (String) pairLIZ.getSecond());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.ut.OverlayMaskImageUtils", "ove1masolocim", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    c0giq = (C0GIQ) objCreateFailure;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("generateForDefault from effect ");
                    Effect effect = this.$effect;
                    if (effect != null && (covers3 = effect.getCovers()) != null && (urlModel3 = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers3)) != null && (url_list3 = urlModel3.getUrl_list()) != null) {
                        str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list3);
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    StringBuilderCache.release(sb);
                    Activity activity2 = this.$activity;
                    String str6 = this.$creationId;
                    Effect effect2 = this.$effect;
                    if (effect2 != null && (covers2 = effect2.getCovers()) != null && (urlModel2 = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers2)) != null && (url_list2 = urlModel2.getUrl_list()) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list2)) != null) {
                        str4 = str3;
                    }
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    obj = C0GTC.LIZJ(activity2, str6, str4, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c0giq = (C0GIQ) obj;
                }
            } else {
                Activity activity3 = this.$activity;
                String str7 = this.$creationId;
                Effect effect3 = this.$effect;
                if (effect3 != null && (covers = effect3.getCovers()) != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers)) != null && (url_list = urlModel.getUrl_list()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list)) != null) {
                    str4 = str;
                }
                this.L$0 = coroutineScope;
                this.label = 2;
                obj = C0GTC.LIZJ(activity3, str7, str4, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c0giq = (C0GIQ) obj;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(c0giq, this.$filePath, this.$effect, null), 2, null);
        return Unit.INSTANCE;
    }
}
