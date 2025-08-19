package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import X.C0GHO;
import X.C0GIK;
import X.C0GJP;
import X.C1G59;
import X.C417570GIu;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.EventBus;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSaveImgActivity$refreshAdapterData$2", f = "LoraMultiPortraitBigImgActivity.kt", i = {}, l = {422}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LoraMultiPortraitSaveImgActivity$refreshAdapterData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ boolean $isSetDefault;
    public int label;
    public final /* synthetic */ LoraMultiPortraitSaveImgActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitSaveImgActivity$refreshAdapterData$2(LoraMultiPortraitSaveImgActivity loraMultiPortraitSaveImgActivity, String str, boolean z, Continuation<? super LoraMultiPortraitSaveImgActivity$refreshAdapterData$2> continuation) {
        super(2, continuation);
        this.this$0 = loraMultiPortraitSaveImgActivity;
        this.$eventType = str;
        this.$isSetDefault = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraMultiPortraitSaveImgActivity$refreshAdapterData$2(this.this$0, this.$eventType, this.$isSetDefault, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String modeIdImpl;
        AiPortraitModelStruct aiPortraitModelStructLIZIZ;
        String modeIdImpl2;
        AiPortraitModelStruct aiPortraitModelStructLIZIZ2;
        AiPortraitModelStruct aiPortraitModelStructLIZIZ3;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String modeIdImpl3 = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            LoraMultiPortraitSaveImgActivity loraMultiPortraitSaveImgActivity = this.this$0;
            this.label = 1;
            loraMultiPortraitSaveImgActivity.getClass();
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LoraMultiPortraitSaveImgActivity$fetchNewData$2(null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) obj;
        String strLIZLLL = C0GJP.LIZLLL();
        if (strLIZLLL == null || strLIZLLL.length() == 0) {
            if (aiPortraitModelListResponse != null && (aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse)) != null) {
                modeIdImpl = aiPortraitModelStructLIZIZ.getModeIdImpl();
            } else {
                modeIdImpl = null;
            }
            C0GJP.LJIIIIZZ(modeIdImpl);
        }
        if (aiPortraitModelListResponse != null && (aiPortraitModelStructLIZIZ3 = C0GHO.LIZIZ(aiPortraitModelListResponse)) != null) {
            modeIdImpl2 = aiPortraitModelStructLIZIZ3.getModeIdImpl();
        } else {
            modeIdImpl2 = null;
        }
        C0GJP.LJI(modeIdImpl2);
        C1G59.LJIILJJIL(C0GIK.LIZIZ, "LoraMultiPortraitSaveImgActivity", "[PortraitRefreshEvent], refresh data");
        EventBus.getDefault().post(new C417570GIu(aiPortraitModelListResponse, this.$eventType, this.$isSetDefault));
        if (this.$isSetDefault) {
            String strLJ = C0GJP.LJ();
            if (strLJ == null || strLJ.length() == 0) {
                if (aiPortraitModelListResponse != null && (aiPortraitModelStructLIZIZ2 = C0GHO.LIZIZ(aiPortraitModelListResponse)) != null) {
                    modeIdImpl3 = aiPortraitModelStructLIZIZ2.getModeIdImpl();
                }
                C0GJP.LJIIIIZZ(modeIdImpl3);
            }
            return Unit.INSTANCE;
        }
        if (aiPortraitModelListResponse != null && aiPortraitModelListResponse.getStatusCodeImpl() == 0) {
            AiPortraitUserModelStruct modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl();
            if (modelInfoImpl == null) {
                return Unit.INSTANCE;
            }
            List<AiPortraitModelStruct> modelListImpl = modelInfoImpl.getModelListImpl();
            if (modelListImpl != null) {
                Iterator<T> it = modelListImpl.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((AiPortraitModelStruct) next).getModeIdImpl(), C0GJP.LIZLLL())) {
                        if (next == null) {
                            break;
                        }
                    }
                }
            } else {
                Keva keva = C0GJP.LIZ;
                AiPortraitModelStruct aiPortraitModelStructLIZIZ4 = C0GHO.LIZIZ(aiPortraitModelListResponse);
                if (aiPortraitModelStructLIZIZ4 != null) {
                    modeIdImpl3 = aiPortraitModelStructLIZIZ4.getModeIdImpl();
                }
                C0GJP.LJIIIIZZ(modeIdImpl3);
            }
        }
        return Unit.INSTANCE;
    }
}
