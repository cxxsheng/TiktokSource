package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import com.GlobalProxyLancet;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler$customMappingPath$2$1$1", f = "CKTemplateSocialInfoHandler.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateSocialInfoHandler$customMappingPath$2$1$1 extends SuspendLambda implements Function3<NPCustomSlotInfo, String, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ CKTemplateSocialInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateSocialInfoHandler$customMappingPath$2$1$1(CKTemplateSocialInfoHandler cKTemplateSocialInfoHandler, Continuation<? super CKTemplateSocialInfoHandler$customMappingPath$2$1$1> continuation) {
        super(3, continuation);
        this.this$0 = cKTemplateSocialInfoHandler;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, String str, Continuation<? super String> continuation) {
        CKTemplateSocialInfoHandler$customMappingPath$2$1$1 cKTemplateSocialInfoHandler$customMappingPath$2$1$1 = new CKTemplateSocialInfoHandler$customMappingPath$2$1$1(this.this$0, continuation);
        cKTemplateSocialInfoHandler$customMappingPath$2$1$1.L$0 = nPCustomSlotInfo;
        cKTemplateSocialInfoHandler$customMappingPath$2$1$1.L$1 = str;
        return cKTemplateSocialInfoHandler$customMappingPath$2$1$1.invokeSuspend(Unit.INSTANCE);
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
            NPCustomSlotInfo nPCustomSlotInfo = (NPCustomSlotInfo) this.L$0;
            String str = (String) this.L$1;
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, nPCustomSlotInfo, str, null);
            this.L$0 = null;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler$customMappingPath$2$1$1$1", f = "CKTemplateSocialInfoHandler.kt", i = {1}, l = {54, 56}, m = "invokeSuspend", n = {"avatar"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler$customMappingPath$2$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        public final /* synthetic */ NPCustomSlotInfo $customSlotInfo;
        public final /* synthetic */ String $stickerName;
        public Object L$0;
        public int label;
        public final /* synthetic */ CKTemplateSocialInfoHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CKTemplateSocialInfoHandler cKTemplateSocialInfoHandler, NPCustomSlotInfo nPCustomSlotInfo, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = cKTemplateSocialInfoHandler;
            this.$customSlotInfo = nPCustomSlotInfo;
            this.$stickerName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$customSlotInfo, this.$stickerName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instructions count: 356
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler$customMappingPath$2$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
