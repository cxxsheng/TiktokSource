package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C525090Kbo;
import X.C525130Kbs;
import X.InterfaceC525100Kbp;
import Y.ACallableS6S1100000_12;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedFileItem;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$onComplete$1", f = "FileMessageSender.kt", i = {}, l = {521}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileMessageSender$Uploader$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EncryptedFileItem $fileItem;
    public int label;
    public final /* synthetic */ FileMessageSender.Uploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$Uploader$onComplete$1(FileMessageSender.Uploader uploader, EncryptedFileItem encryptedFileItem, Continuation<? super FileMessageSender$Uploader$onComplete$1> continuation) {
        super(2, continuation);
        this.this$0 = uploader;
        this.$fileItem = encryptedFileItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileMessageSender$Uploader$onComplete$1(this.this$0, this.$fileItem, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$onComplete$1$2", f = "FileMessageSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$onComplete$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ EncryptedFileItem $fileItem;
        public int label;
        public final /* synthetic */ FileMessageSender.Uploader this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FileMessageSender.Uploader uploader, EncryptedFileItem encryptedFileItem, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = uploader;
            this.$fileItem = encryptedFileItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$fileItem, continuation);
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
                ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
                String originMd5 = this.this$0.b;
                EncryptedFileItem fileEncryptedFileItem = this.$fileItem;
                Intrinsics.checkNotNullParameter(originMd5, "originMd5");
                Intrinsics.checkNotNullParameter(fileEncryptedFileItem, "fileEncryptedFileItem");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveToDB fileEncryptedFileItem= ");
                sb.append(fileEncryptedFileItem);
                IMLog.i("ImResCacheManager-im-media", StringBuilderCache.release(sb));
                ImTask.callInBackground("ImResCacheManager_saveToDB", new ACallableS6S1100000_12(fileEncryptedFileItem, originMd5, 10));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            this.this$0.c.setValue(new C525090Kbo(this.$fileItem));
            this.this$0.LJIILJJIL(new Triple<>(Boxing.boxBoolean(true), Boxing.boxInt(0), ""));
            Iterator it = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.this$0.f).values()).iterator();
            while (it.hasNext()) {
                ((InterfaceC525100Kbp) it.next()).onComplete();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Success to upload ");
            sb.append(this.$fileItem);
            sb.append(' ');
            sb.append(this.$fileItem);
            IMLog.i("FileMessageSender", StringBuilderCache.release(sb));
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$fileItem, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
