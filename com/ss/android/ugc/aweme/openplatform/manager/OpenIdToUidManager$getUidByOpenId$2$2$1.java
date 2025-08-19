package com.ss.android.ugc.aweme.openplatform.manager;

import X.C1288300jWL;
import X.C528120Kgh;
import X.C545210LJs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.manager.db.OpenPlatformDbHelper;
import java.util.Random;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager$getUidByOpenId$2$2$1", f = "OpenIdToUidManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class OpenIdToUidManager$getUidByOpenId$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $clientKey;
    public final /* synthetic */ String $openId;
    public final /* synthetic */ C528120Kgh $openUidData;
    public int label;
    public final /* synthetic */ OpenIdToUidManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenIdToUidManager$getUidByOpenId$2$2$1(C528120Kgh c528120Kgh, OpenIdToUidManager openIdToUidManager, String str, String str2, Continuation<? super OpenIdToUidManager$getUidByOpenId$2$2$1> continuation) {
        super(2, continuation);
        this.$openUidData = c528120Kgh;
        this.this$0 = openIdToUidManager;
        this.$clientKey = str;
        this.$openId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenIdToUidManager$getUidByOpenId$2$2$1(this.$openUidData, this.this$0, this.$clientKey, this.$openId, continuation);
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
            C528120Kgh c528120Kgh = this.$openUidData;
            if (c528120Kgh.LIZ == 0) {
                String str = c528120Kgh.LIZIZ;
                int i = 0;
                if (str != null && str.length() > 0) {
                    OpenIdToUidManager openIdToUidManager = this.this$0;
                    String clientKey = this.$clientKey;
                    String openId = this.$openId;
                    String str2 = this.$openUidData.LIZIZ;
                    openIdToUidManager.getClass();
                    try {
                        OpenPlatformDbHelper value = OpenPlatformDbHelper.LIZIZ.getValue();
                        value.getClass();
                        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
                        Intrinsics.checkNotNullParameter(openId, "openId");
                        C545210LJs c545210LJsLIZLLL = value.LIZ.LIZJ().LIZLLL(clientKey, openId);
                        Random random = new Random();
                        StringBuffer stringBuffer = new StringBuffer();
                        do {
                            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
                            i++;
                        } while (i < 16);
                        String string = stringBuffer.toString();
                        String strLIZIZ = C1288300jWL.LIZIZ(string, str2);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (c545210LJsLIZLLL == null) {
                            OpenPlatformDbHelper value2 = OpenPlatformDbHelper.LIZIZ.getValue();
                            Intrinsics.checkNotNull(strLIZIZ);
                            Intrinsics.checkNotNull(string);
                            value2.LIZ(jCurrentTimeMillis, clientKey, openId, strLIZIZ, string);
                        } else {
                            OpenPlatformDbHelper value3 = OpenPlatformDbHelper.LIZIZ.getValue();
                            Intrinsics.checkNotNull(strLIZIZ);
                            Intrinsics.checkNotNull(string);
                            value3.LIZIZ(jCurrentTimeMillis, clientKey, openId, strLIZIZ, string);
                        }
                        OpenPlatformDbHelper.LIZIZ.getValue().LIZ.LIZJ().LIZJ(jCurrentTimeMillis - 7776000000L);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.man.ope16", "sauid", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
