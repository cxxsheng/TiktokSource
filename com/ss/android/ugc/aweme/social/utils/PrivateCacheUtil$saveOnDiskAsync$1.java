package com.ss.android.ugc.aweme.social.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.io.FileWriter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.utils.PrivateCacheUtil$saveOnDiskAsync$1", f = "PrivateCacheUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes21.dex */
public final class PrivateCacheUtil$saveOnDiskAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CombineMixListResponse $response;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateCacheUtil$saveOnDiskAsync$1(CombineMixListResponse combineMixListResponse, Continuation<? super PrivateCacheUtil$saveOnDiskAsync$1> continuation) {
        super(2, continuation);
        this.$response = combineMixListResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrivateCacheUtil$saveOnDiskAsync$1(this.$response, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FileWriter fileWriter;
        FileWriter fileWriter2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PrivateCacheUtil privateCacheUtil = PrivateCacheUtil.LIZ;
            CombineMixListResponse combineMixListResponse = this.$response;
            synchronized (privateCacheUtil) {
                try {
                    System.currentTimeMillis();
                    fileWriter = null;
                    try {
                        try {
                            fileWriter2 = new FileWriter(PrivateCacheUtil.LIZ(AccountProxyService.userService().getCurUserId()));
                        } catch (Throwable th) {
                            th = th;
                            fileWriter2 = fileWriter;
                        }
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.ut.PrivateCacheUtil$saveOnDiskAsync$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2, "PrivateCacheUtil_asyncSaveToDisk");
                }
                try {
                    GsonProvider.CC.get().getGson().toJson(combineMixListResponse, fileWriter2);
                    fileWriter2.flush();
                    IOUtils.close(fileWriter2);
                } catch (Exception e3) {
                    e = e3;
                    fileWriter = fileWriter2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.ut.PrivateCacheUtil$saveOnDiskAsync$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "PrivateCacheUtil_asyncSaveToDisk_filewriter");
                    IOUtils.close(fileWriter);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    IOUtils.close(fileWriter2);
                    throw th;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
