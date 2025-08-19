package com.ss.android.ugc.aweme.watchlater.utils;

import X.C1690690tzM;
import X.C1693360u3f;
import X.C2199921Awd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterStruct;
import com.ss.android.ugc.aweme.watchlater.service.IWatchLaterNetApiService;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.utils.DataOperator$upsertWatchLaterData$watchLaterResp$1", f = "DataOperatorExt.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DataOperator$upsertWatchLaterData$watchLaterResp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WatchLaterStruct>, Object> {
    public final /* synthetic */ int $actionType;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ boolean $isFromPanel;
    public final /* synthetic */ Ref.ObjectRef<String> $itemId;
    public final /* synthetic */ Ref.IntRef $loopCount;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataOperator$upsertWatchLaterData$watchLaterResp$1(Ref.IntRef intRef, Aweme aweme, boolean z, Ref.ObjectRef<String> objectRef, int i, Continuation<? super DataOperator$upsertWatchLaterData$watchLaterResp$1> continuation) {
        super(2, continuation);
        this.$loopCount = intRef;
        this.$aweme = aweme;
        this.$isFromPanel = z;
        this.$itemId = objectRef;
        this.$actionType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataOperator$upsertWatchLaterData$watchLaterResp$1(this.$loopCount, this.$aweme, this.$isFromPanel, this.$itemId, this.$actionType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WatchLaterStruct> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Ref.IntRef intRef = this.$loopCount;
                String str = C1693360u3f.LIZ;
                intRef.element = C1693360u3f.LIZIZ(this.$aweme.getAid());
                Ref.IntRef intRef2 = this.$loopCount;
                if (intRef2.element <= 0 && !this.$isFromPanel) {
                    intRef2.element = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIILJJIL();
                }
                Ref.IntRef intRef3 = this.$loopCount;
                if (intRef3.element < 0) {
                    intRef3.element = 0;
                }
                long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                if (this.$loopCount.element == 0 && C2199921Awd.LIZIZ.LJ(currentPosition, this.$aweme)) {
                    this.$loopCount.element = 1;
                }
                if (this.$aweme.isCopyRightLongVideo() && (currentPosition * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() >= 0.8f) {
                    this.$loopCount.element = 1;
                }
                IWatchLaterNetApiService iWatchLaterNetApiServiceLIZLLL = C2199921Awd.LIZIZ.LIZLLL();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Ref.ObjectRef<String> objectRef = this.$itemId;
                Ref.IntRef intRef4 = this.$loopCount;
                int i2 = this.$actionType;
                String str2 = objectRef.element;
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put("aid", str2);
                linkedHashMap.put("play_duration", Boxing.boxLong(currentPosition));
                linkedHashMap.put("loop_status", Boxing.boxInt(intRef4.element));
                linkedHashMap.put("action_type", Boxing.boxInt(i2));
                this.label = 1;
                obj = iWatchLaterNetApiServiceLIZLLL.LIZJ(linkedHashMap, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (WatchLaterStruct) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.ut.DataOperator$upsertWatchLaterData$watchLaterResp$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("DataOperatorExt", "upsertWatchLaterData failed");
            return null;
        }
    }
}
