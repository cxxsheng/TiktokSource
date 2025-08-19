package com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner;

import X.C393520FOh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.ITransferOwnerApi;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher$transferGroupOwner$1", f = "TransferOwnerPickerLauncher.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TransferOwnerPickerLauncher$transferGroupOwner$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IMContact $contact;
    public int label;
    public final /* synthetic */ TransferOwnerPickerLauncher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferOwnerPickerLauncher$transferGroupOwner$1(TransferOwnerPickerLauncher transferOwnerPickerLauncher, IMContact iMContact, Continuation<? super TransferOwnerPickerLauncher$transferGroupOwner$1> continuation) {
        super(2, continuation);
        this.this$0 = transferOwnerPickerLauncher;
        this.$contact = iMContact;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferOwnerPickerLauncher$transferGroupOwner$1(this.this$0, this.$contact, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher$transferGroupOwner$1$1", f = "TransferOwnerPickerLauncher.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher$transferGroupOwner$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C393520FOh>, Object> {
        public final /* synthetic */ IMContact $contact;
        public int label;
        public final /* synthetic */ TransferOwnerPickerLauncher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TransferOwnerPickerLauncher transferOwnerPickerLauncher, IMContact iMContact, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = transferOwnerPickerLauncher;
            this.$contact = iMContact;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$contact, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C393520FOh> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int statusCode;
            Object objCreateFailure;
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
                    TransferOwnerPickerLauncher transferOwnerPickerLauncher = this.this$0;
                    IMContact iMContact = this.$contact;
                    ITransferOwnerApi.LIZ.getClass();
                    ITransferOwnerApi value = ITransferOwnerApi.Companion.LIZIZ.getValue();
                    String str = transferOwnerPickerLauncher.d;
                    String uidS = iMContact.getUidS();
                    this.label = 1;
                    obj = value.transferOwner(str, uidS, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return (C393520FOh) obj;
            } catch (CancellationException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.transferowner.TransferOwnerPickerLauncher$transferGroupOwner$1$1", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.SHARED_ALBUM, " catch CancellationException", e);
                throw e;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.transferowner.TransferOwnerPickerLauncher$transferGroupOwner$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof NetworkNotAvailabeException) {
                    statusCode = -998;
                } else {
                    statusCode = ObjectExtKt.getStatusCode(-999, th);
                }
                try {
                    Object objNewInstance = C393520FOh.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    C393520FOh c393520FOh = (C393520FOh) objNewInstance;
                    c393520FOh.LIZJ = th;
                    c393520FOh.LIZJ(statusCode);
                    objCreateFailure = (C393520FOh) objNewInstance;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.transferowner.TransferOwnerPickerLauncher$transferGroupOwner$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    return null;
                }
                return objCreateFailure;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r4 = 0
            r8 = 1
            if (r0 == 0) goto Lb3
            if (r0 != r8) goto Lcc
            kotlin.ResultKt.throwOnFailure(r10)
        Lf:
            X.0FOh r10 = (X.C393520FOh) r10
            com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher r3 = r9.this$0
            com.ss.android.ugc.aweme.im.service.model.IMContact r2 = r9.$contact
            r7 = 0
            if (r10 == 0) goto Lb0
            boolean r0 = r10.LIZLLL()
            if (r0 != r8) goto Lb0
            r0 = 1
        L1f:
            java.lang.String r5 = " toUserId:"
            if (r0 == 0) goto L4f
            X.0vBy r0 = X.C579310Mh4.LIZJ()
            r0.getClass()
            X.C1736950vBy.LJ()
            r3.LJJ(r8, r2, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "transferGroupOwner success: convId:"
            r1.append(r0)
            java.lang.String r0 = r3.d
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = r2.getUidS()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0FEZ.LIZIZ(r0)
        L4f:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher r6 = r9.this$0
            com.ss.android.ugc.aweme.im.service.model.IMContact r3 = r9.$contact
            if (r10 == 0) goto L61
            boolean r0 = r10.LIZLLL()
            if (r0 == r8) goto Lab
            java.lang.String r2 = r10.LIZIZ()
            if (r2 != 0) goto L68
        L61:
            r0 = 2131837466(0x7f11421a, float:1.9308128E38)
            java.lang.String r2 = X.C817760Vvn.LJFF(r0)
        L68:
            com.bytedance.commerce.base.context.ApplicationUtil r0 = com.bytedance.commerce.base.context.ApplicationUtil.INSTANCE
            android.app.Application r1 = r0.getApplication()
            r0 = 12
            X.C1745020vOz.LJIIIIZZ(r1, r2, r7, r0)
            r6.LJJ(r7, r3, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "transferGroupOwner error: code:"
            r1.append(r0)
            if (r10 == 0) goto Lae
            int r0 = r10.LIZ()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
        L89:
            r1.append(r0)
            java.lang.String r0 = " convId:"
            r1.append(r0)
            java.lang.String r0 = r6.d
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = r3.getUidS()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r10 == 0) goto La8
            java.lang.Throwable r4 = r10.LIZJ
        La8:
            X.C0FEZ.LIZ(r0, r4)
        Lab:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lae:
            r0 = r4
            goto L89
        Lb0:
            r0 = 0
            goto L1f
        Lb3:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.CoroutineDispatcher r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher$transferGroupOwner$1$1 r2 = new com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher$transferGroupOwner$1$1
            com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher r1 = r9.this$0
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = r9.$contact
            r2.<init>(r1, r0, r4)
            r9.label = r8
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r9)
            if (r10 != r5) goto Lf
            return r5
        Lcc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher$transferGroupOwner$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
