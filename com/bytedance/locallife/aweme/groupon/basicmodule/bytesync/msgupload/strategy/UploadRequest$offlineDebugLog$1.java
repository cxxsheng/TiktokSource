package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy;

import X.C021T;
import X.C2401111IsM;
import X.C547560LSt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeUploadMessageStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy.UploadRequest$offlineDebugLog$1", f = "UploadRequest.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UploadRequest$offlineDebugLog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Pair<Boolean, List<UploadMsgData>>> $result;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UploadRequest$offlineDebugLog$1(List<? extends Pair<Boolean, ? extends List<UploadMsgData>>> list, Continuation<? super UploadRequest$offlineDebugLog$1> continuation) {
        super(2, continuation);
        this.$result = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadRequest$offlineDebugLog$1(this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Integer type;
        String data;
        Integer type2;
        String str;
        Integer type3;
        Integer type4;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator<T> it = this.$result.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                List list = (List) pair.getSecond();
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (true) {
                        i = 5;
                        Integer type5 = null;
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        UploadMsgData uploadMsgData = (UploadMsgData) next;
                        if (uploadMsgData != null) {
                            type4 = uploadMsgData.getType();
                        } else {
                            type4 = null;
                        }
                        int iLIZIZ = C547560LSt.LIZIZ(0, type4);
                        if (iLIZIZ != 3 && iLIZIZ != 2) {
                            if (uploadMsgData != null) {
                                type5 = uploadMsgData.getType();
                            }
                            int iLIZIZ2 = C547560LSt.LIZIZ(0, type5);
                            if (iLIZIZ2 == 1 || iLIZIZ2 == 5) {
                            }
                        }
                        arrayList.add(next);
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        UploadMsgData uploadMsgData2 = (UploadMsgData) it3.next();
                        if (uploadMsgData2 != null) {
                            type = uploadMsgData2.getType();
                        } else {
                            type = null;
                        }
                        int iLIZIZ3 = C547560LSt.LIZIZ(0, type);
                        if (uploadMsgData2 != null) {
                            data = uploadMsgData2.getData();
                        } else {
                            data = null;
                        }
                        try {
                            String strLIZJ = C021T.LIZJ(new LifeNoticeUploadMessageStruct(iLIZIZ3, data));
                            if (strLIZJ != null) {
                                if (uploadMsgData2 != null) {
                                    type2 = uploadMsgData2.getType();
                                } else {
                                    type2 = null;
                                }
                                int iLIZIZ4 = C547560LSt.LIZIZ(0, type2);
                                if (iLIZIZ4 != 1 && iLIZIZ4 != i) {
                                    str = "card_show_upload";
                                } else {
                                    str = "bubble_show_upload";
                                }
                                C2401111IsM.LIZIZ.LJJJJIZL("offline_byte_sync_send", str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", String.valueOf(((Boolean) pair.getFirst()).booleanValue())), TuplesKt.to("msg", strLIZJ), TuplesKt.to("upload_type", "2")));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("offlineDebugLog type: ");
                                if (uploadMsgData2 != null) {
                                    type3 = uploadMsgData2.getType();
                                } else {
                                    type3 = null;
                                }
                                sb.append(type3);
                                sb.append("  result: ");
                                sb.append(((Boolean) pair.getFirst()).booleanValue());
                                StringBuilderCache.release(sb);
                                i = 5;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.byt3.msg4.str.UploadRequest$offlineDebugLog$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                            CrashlyticsWrapper.log("UploadRequest", "encode mall card impression msg error");
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
