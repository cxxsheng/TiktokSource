package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy;

import X.C02HL;
import X.C0LST;
import X.C0LSV;
import X.C547560LSt;
import Y.AComparatorS67S0000000_13;
import android.content.Context;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy.HttpUpload$upload$1", f = "HttpUpload.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HttpUpload$upload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Object> $appendQuery;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C0LSV $rawData;
    public int label;
    public final /* synthetic */ HttpUpload this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpUpload$upload$1(HttpUpload httpUpload, C0LSV c0lsv, Context context, Map<String, ? extends Object> map, Continuation<? super HttpUpload$upload$1> continuation) {
        super(2, continuation);
        this.this$0 = httpUpload;
        this.$rawData = c0lsv;
        this.$context = context;
        this.$appendQuery = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HttpUpload$upload$1(this.this$0, this.$rawData, this.$context, this.$appendQuery, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String strRelease;
        boolean z2;
        boolean z3;
        HashSet hashSet;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            HttpUpload httpUpload = this.this$0;
            C0LSV c0lsv = this.$rawData;
            httpUpload.getClass();
            String str = c0lsv.LIZJ;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(httpUpload.b.nextInt(100));
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = c0lsv.LIZJ;
            }
            Integer numValueOf = Integer.valueOf(c0lsv.LIZ);
            String str2 = c0lsv.LIZIZ;
            long serverTime = httpUpload.a.getServerTime() * 1000;
            if (serverTime <= 0) {
                serverTime = System.currentTimeMillis();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("server time: ");
            sb2.append(serverTime);
            CrashlyticsWrapper.log("HttpUpload", StringBuilderCache.release(sb2));
            UploadMsgData uploadMsgData = new UploadMsgData(numValueOf, str2, strRelease, Long.valueOf(serverTime), Boolean.TRUE);
            uploadMsgData.setLogId(c0lsv.LIZJ);
            UploadMsgData uploadMsgDataCopy = uploadMsgData.copy(uploadMsgData.type, uploadMsgData.data, uploadMsgData.messageId, uploadMsgData.ts, uploadMsgData.firstUpload);
            uploadMsgDataCopy.setFirstUpload(Boxing.boxBoolean(false));
            uploadMsgDataCopy.setLogId(uploadMsgData.getLogId());
            synchronized (this.this$0) {
                C02HL c02hl = C02HL.LIZ;
                List<UploadMsgData> listLIZ = c02hl.LIZ();
                int iLIZIZ = C547560LSt.LIZIZ(0, C0LST.LIZ.getMaxCacheNum());
                if (listLIZ == null || listLIZ.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && listLIZ.size() >= iLIZIZ) {
                    if (listLIZ.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(listLIZ, new AComparatorS67S0000000_13(2));
                    }
                    listLIZ.remove(0);
                }
                if (listLIZ == null || listLIZ.isEmpty()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    hashSet = new HashSet();
                } else {
                    hashSet = new HashSet(listLIZ);
                }
                hashSet.add(uploadMsgDataCopy);
                c02hl.LIZIZ(hashSet);
            }
            HttpUpload httpUpload2 = this.this$0;
            Context context = this.$context;
            List<UploadMsgData> listListOf = CollectionsKt__CollectionsJVMKt.listOf(uploadMsgData);
            Map<String, ? extends Object> map = this.$appendQuery;
            this.label = 1;
            httpUpload2.getClass();
            UploadRequest uploadRequest = new UploadRequest(httpUpload2, context, false);
            httpUpload2.c.add(uploadRequest);
            Object objLIZIZ = uploadRequest.LIZIZ(listListOf, map, this);
            if (objLIZIZ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objLIZIZ = Unit.INSTANCE;
            }
            if (objLIZIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
