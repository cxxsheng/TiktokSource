package com.ss.android.ugc.aweme.poi.anchor.common;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository;
import com.ss.android.ugc.aweme.poi.anchor.common.model.EntranceNoticeInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository$markAlertDialogShowed$1", f = "AnchorRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class AnchorRepository$markAlertDialogShowed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $id;
    public final /* synthetic */ EntranceNoticeInfo.Type $popupType;
    public final /* synthetic */ int $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorRepository$markAlertDialogShowed$1(String str, int i, EntranceNoticeInfo.Type type, Continuation<? super AnchorRepository$markAlertDialogShowed$1> continuation) {
        super(2, continuation);
        this.$id = str;
        this.$source = i;
        this.$popupType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnchorRepository$markAlertDialogShowed$1(this.$id, this.$source, this.$popupType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.16X8] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AnchorRepository.TalentApi value = AnchorRepository.LJFF.getValue();
            if (value != 0) {
                try {
                    ?? r3 = new Object() { // from class: X.16X8

                        @SerializedName("punishment_id")
                        public String LIZ = "";

                        @SerializedName("punishment_source")
                        public int LIZIZ;

                        @SerializedName("ack_type")
                        public int LIZJ;

                        public final void LIZ(int i) {
                            this.LIZJ = i;
                        }

                        public final void LIZIZ(String str) {
                            this.LIZ = str;
                        }

                        public final void LIZJ(int i) {
                            this.LIZIZ = i;
                        }
                    };
                    String str = this.$id;
                    int i = this.$source;
                    EntranceNoticeInfo.Type type = this.$popupType;
                    r3.LIZIZ(str);
                    r3.LIZJ(i);
                    r3.LIZ(type.getValue());
                    ALog.d("AnchorRepository", O.C("ack response is ", value.ackAnchorAlertInfoShow(r3).execute().message()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.AnchorRepository$markAlertDialogShowed$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("AnchorRepository", "send ack alert info failed", e);
                }
                return Unit.INSTANCE;
            }
            "api should be create first".toString();
            throw new IllegalStateException("api should be create first");
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
