package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic;

import X.C1725460utR;
import X.C393520FOh;
import X.C393530FOi;
import android.os.SystemClock;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.api.ITickleApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic$sendTickle$2", f = "TickleServiceLogic.kt", i = {0}, l = {272}, m = "invokeSuspend", n = {"start"}, s = {"J$0"})
/* loaded from: classes54.dex */
public final class TickleServiceLogic$sendTickle$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Message $message;
    public long J$0;
    public int label;
    public final /* synthetic */ TickleServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickleServiceLogic$sendTickle$2(TickleServiceLogic tickleServiceLogic, Message message, Continuation<? super TickleServiceLogic$sendTickle$2> continuation) {
        super(2, continuation);
        this.this$0 = tickleServiceLogic;
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TickleServiceLogic$sendTickle$2(this.this$0, this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [X.0FOg] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int statusCode;
        Object objCreateFailure;
        C393520FOh c393520FOh;
        int i;
        boolean z;
        String strLIZIZ;
        Integer numBoxInt;
        Object objSendTickle = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z2 = true;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    long j = this.J$0;
                    ResultKt.throwOnFailure(objSendTickle);
                    i2 = j;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objSendTickle);
                if (!NetworkUtils.isNetworkAvailable(ApplicationUtil.INSTANCE.getApplication())) {
                    TickleServiceLogic tickleServiceLogic = this.this$0;
                    KProperty<Object>[] kPropertyArr = TickleServiceLogic.f10475m;
                    tickleServiceLogic.LJIILLIIL(null, false);
                    return Unit.INSTANCE;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Message message = this.$message;
                long sender = message.getSender();
                long conversationShortId = message.getConversationShortId();
                String conversationId = message.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                ?? r14 = new Object(sender, conversationShortId, conversationId, message.getConversationType()) { // from class: X.0FOg

                    @SerializedName("to_user_id")
                    public final long LIZ;

                    @SerializedName("conv_short_id")
                    public final long LIZIZ;

                    @SerializedName("conv_id")
                    public String LIZJ;

                    @SerializedName("conv_type")
                    public final int LIZLLL;

                    public final Object[] LIZ() {
                        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
                    }

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (obj2 instanceof C393510FOg) {
                            return CheckNpe.checkEqual(((C393510FOg) obj2).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("TickleSendRequestBody:%s,%s,%s,%s", LIZ());
                    }

                    {
                        Intrinsics.checkNotNullParameter(conversationId, "convId");
                        this.LIZ = sender;
                        this.LIZIZ = conversationShortId;
                        this.LIZJ = conversationId;
                        this.LIZLLL = i;
                    }
                };
                ITickleApi.LIZ.getClass();
                ITickleApi value = ITickleApi.Companion.LIZIZ.getValue();
                this.J$0 = jElapsedRealtime;
                this.label = 1;
                objSendTickle = value.sendTickle(r14, this);
                i2 = jElapsedRealtime;
                if (objSendTickle == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            c393520FOh = (C393530FOi) objSendTickle;
            i = i2;
        } catch (CancellationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tickle.log1.TickleServiceLogic$sendTickle$2", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.SHARED_ALBUM, " catch CancellationException", e);
            throw e;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.tickle.log1.TickleServiceLogic$sendTickle$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof NetworkNotAvailabeException) {
                statusCode = -998;
            } else {
                statusCode = ObjectExtKt.getStatusCode(-999, th);
            }
            try {
                Object objNewInstance = C393530FOi.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                C393520FOh c393520FOh2 = (C393520FOh) objNewInstance;
                c393520FOh2.LIZJ = th;
                c393520FOh2.LIZJ(statusCode);
                objCreateFailure = (C393520FOh) objNewInstance;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.cha.fea.tickle.log1.TickleServiceLogic$sendTickle$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            c393520FOh = (C393520FOh) objCreateFailure;
            i = i2;
        }
        Message message2 = this.$message;
        if (c393520FOh != null && c393520FOh.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String conversationId2 = message2.getConversationId();
            conversationId2.toString();
            C1725460utR.LIZIZ(SystemClock.elapsedRealtime() - i, conversationId2, true, String.valueOf(message2.getSender()), false, null);
        }
        TickleServiceLogic tickleServiceLogic2 = this.this$0;
        Message message3 = this.$message;
        if (c393520FOh == null || !c393520FOh.LIZLLL()) {
            z2 = false;
        }
        if (!z2) {
            if (c393520FOh != null) {
                strLIZIZ = c393520FOh.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            KProperty<Object>[] kPropertyArr2 = TickleServiceLogic.f10475m;
            tickleServiceLogic2.LJIILLIIL(strLIZIZ, false);
            String conversationId3 = message3.getConversationId();
            conversationId3.toString();
            String strValueOf = String.valueOf(message3.getSender());
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - i;
            if (c393520FOh != null) {
                numBoxInt = Boxing.boxInt(c393520FOh.LIZ());
            } else {
                numBoxInt = null;
            }
            C1725460utR.LIZIZ(jElapsedRealtime2, conversationId3, false, strValueOf, false, numBoxInt);
        }
        return Unit.INSTANCE;
    }
}
