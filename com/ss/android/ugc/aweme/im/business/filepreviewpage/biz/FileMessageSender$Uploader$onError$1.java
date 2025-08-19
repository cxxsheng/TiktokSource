package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.AbstractC525080Kbn;
import X.C525060Kbl;
import X.C558620Lon;
import X.InterfaceC525100Kbp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$onError$1", f = "FileMessageSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileMessageSender$Uploader$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C558620Lon $info;
    public int label;
    public final /* synthetic */ FileMessageSender.Uploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$Uploader$onError$1(FileMessageSender.Uploader uploader, C558620Lon c558620Lon, Continuation<? super FileMessageSender$Uploader$onError$1> continuation) {
        super(2, continuation);
        this.this$0 = uploader;
        this.$info = c558620Lon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileMessageSender$Uploader$onError$1(this.this$0, this.$info, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iLongValue;
        String str;
        Long l;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<AbstractC525080Kbn> mutableStateFlow = this.this$0.c;
            C558620Lon c558620Lon = this.$info;
            String str2 = null;
            if (c558620Lon != null) {
                str2 = c558620Lon.LIZJ;
            }
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            mutableStateFlow.setValue(new C525060Kbl(str2));
            FileMessageSender.Uploader uploader = this.this$0;
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            C558620Lon c558620Lon2 = this.$info;
            if (c558620Lon2 != null && (l = c558620Lon2.LIZIZ) != null) {
                iLongValue = (int) l.longValue();
            } else {
                iLongValue = -1;
            }
            Integer numBoxInt = Boxing.boxInt(iLongValue);
            C558620Lon c558620Lon3 = this.$info;
            if (c558620Lon3 != null && (str = c558620Lon3.LIZJ) != null) {
                str3 = str;
            }
            uploader.LJIILJJIL(new Triple<>(boolBoxBoolean, numBoxInt, str3));
            Iterator it = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.this$0.f).values()).iterator();
            while (it.hasNext()) {
                ((InterfaceC525100Kbp) it.next()).LIZLLL();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to upload  ");
            sb.append(this.this$0.a);
            sb.append(' ');
            sb.append(this.$info);
            IMLog.i("FileMessageSender", StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
