package com.bytedance.ies.ugc.aweme.classroom.homework.viewmodel;

import X.C0X0O;
import X.C1831770xeu;
import X.C1831840xf1;
import X.C1831850xf2;
import X.C859500Xgv;
import X.InterfaceC859530Xgy;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.classroom.classroom_base.router.model.PaperEditRouterParam;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostALog;
import com.bytedance.classroom.sdk.platform.util.GsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse;
import com.bytedance.ies.ugc.aweme.classroom.homework.api.IHomeworkApi;
import com.bytedance.ies.ugc.aweme.classroom.homework.constant.SubmitStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.homework.viewmodel.PaperEditVM$submit$4", f = "PaperEditVM.kt", i = {0}, l = {235}, m = "invokeSuspend", n = {"itemAnswerJson"}, s = {"L$0"})
/* loaded from: classes14.dex */
public final class PaperEditVM$submit$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1831770xeu $itemAnswer;
    public final /* synthetic */ String $textContent;
    public Object L$0;
    public int label;
    public final /* synthetic */ PaperEditVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaperEditVM$submit$4(C1831770xeu c1831770xeu, PaperEditVM paperEditVM, String str, Continuation<? super PaperEditVM$submit$4> continuation) {
        super(2, continuation);
        this.$itemAnswer = c1831770xeu;
        this.this$0 = paperEditVM;
        this.$textContent = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaperEditVM$submit$4(this.$itemAnswer, this.this$0, this.$textContent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [X.0Xgx] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final String strLIZ;
        Object objSubmitStudentAnswer = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        C859500Xgv c859500Xgv = null;
        try {
            if (i != 0) {
                if (i == 1) {
                    strLIZ = (String) this.L$0;
                    ResultKt.throwOnFailure(objSubmitStudentAnswer);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objSubmitStudentAnswer);
                Lazy lazy = GsonUtils.LIZ;
                strLIZ = GsonUtils.LIZ(this.$itemAnswer);
                IHomeworkApi iHomeworkApi = (IHomeworkApi) ((InterfaceC859530Xgy) C0X0O.LIZJ(InterfaceC859530Xgy.class)).create(IHomeworkApi.class);
                PaperEditRouterParam paperEditRouterParam = this.this$0.b;
                if (paperEditRouterParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("routerParam");
                    paperEditRouterParam = null;
                }
                final long paperId = paperEditRouterParam.getPaperId();
                ?? r4 = new Object(paperId, strLIZ) { // from class: X.0Xgx

                    @SerializedName("student_paper_id")
                    public long LIZ;

                    @SerializedName("answer")
                    public String LIZIZ;

                    {
                        this.LIZ = paperId;
                        this.LIZIZ = strLIZ;
                    }
                };
                this.L$0 = strLIZ;
                this.label = 1;
                objSubmitStudentAnswer = iHomeworkApi.submitStudentAnswer(r4, this);
                if (objSubmitStudentAnswer == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            c859500Xgv = (C859500Xgv) ((ClassroomApiResponse) objSubmitStudentAnswer).getData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.hom52.vie1.PaperEditVM$submit$4", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            ((IBaseHostALog) C0X0O.LIZJ(IHostALog.class)).e("log_tag_homework", "PaperEditVM.submit -> Submit student answer error:");
            IBaseHostALog iBaseHostALog = (IBaseHostALog) C0X0O.LIZJ(IHostALog.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" -paperId: ");
            PaperEditRouterParam paperEditRouterParam2 = this.this$0.b;
            PaperEditRouterParam paperEditRouterParam3 = paperEditRouterParam2;
            if (paperEditRouterParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("routerParam");
                paperEditRouterParam3 = c859500Xgv;
            }
            sb.append(paperEditRouterParam3.getPaperId());
            iBaseHostALog.e("log_tag_homework", StringBuilderCache.release(sb));
            IBaseHostALog iBaseHostALog2 = (IBaseHostALog) C0X0O.LIZJ(IHostALog.class);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" -itemAnswerJson: ");
            sb2.append(strLIZ);
            iBaseHostALog2.e("log_tag_homework", StringBuilderCache.release(sb2));
            IBaseHostALog iBaseHostALog3 = (IBaseHostALog) C0X0O.LIZJ(IHostALog.class);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" -errorMsg: ");
            sb3.append(e.getMessage());
            iBaseHostALog3.e("log_tag_homework", StringBuilderCache.release(sb3));
        }
        if (c859500Xgv == null) {
            this.this$0.h.postValue(new C1831840xf1(SubmitStatus.FailReason.REQUEST_FAILED));
            return Unit.INSTANCE;
        }
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject((Gson) GsonUtils.LIZ.getValue(), c859500Xgv.LIZ());
            this.this$0.al1(this.$textContent, false);
            MutableLiveData<SubmitStatus> mutableLiveData = this.this$0.h;
            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
            mutableLiveData.postValue(new C1831850xf2(jSONObjectAnyToJSONObject));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.hom52.vie1.PaperEditVM$submit$4", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.this$0.h.postValue(new C1831840xf1(SubmitStatus.FailReason.REQUEST_FAILED));
            ((IBaseHostALog) C0X0O.LIZJ(IHostALog.class)).e("log_tag_homework", "PaperEditVM.submit -> Transform json fail:");
            ((IBaseHostALog) C0X0O.LIZJ(IHostALog.class)).e("log_tag_homework", " -answer: " + c859500Xgv.LIZ());
            ((IBaseHostALog) C0X0O.LIZJ(IHostALog.class)).e("log_tag_homework", " -errorMsg: " + e2.getMessage());
        }
        return Unit.INSTANCE;
    }
}
