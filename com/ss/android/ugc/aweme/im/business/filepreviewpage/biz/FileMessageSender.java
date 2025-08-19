package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.AbstractC525080Kbn;
import X.C1724660us9;
import X.C1745320vPT;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C525060Kbl;
import X.C525070Kbm;
import X.C525090Kbo;
import X.C525110Kbq;
import X.C558620Lon;
import X.C579600MhX;
import X.InterfaceC525100Kbp;
import X.InterfaceC579760Mhn;
import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedFileItem;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Triple;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public final class FileMessageSender {
    public static final FileMessageSender LIZ = new FileMessageSender();
    public static final Map<String, Uploader> LIZIZ = new LinkedHashMap();

    /* loaded from: classes5.dex */
    public static final class Uploader implements InterfaceC579760Mhn {
        public final C579600MhX a;
        public final String b;
        public final MutableStateFlow<AbstractC525080Kbn> c;
        public final long d;
        public final Set<String> e;
        public final Map<String, InterfaceC525100Kbp> f;
        public long g;

        public final CoroutineScope LJIIIIZZ() {
            return LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get());
        }

        @Override // X.InterfaceC579760Mhn
        public final void onCancel() {
            BuildersKt__Builders_commonKt.launch$default(LJIIIIZZ(), null, null, new FileMessageSender$Uploader$onCancel$1(this, null), 3, null);
        }

        @Override // X.InterfaceC558370LoO
        public final void LIZIZ(double d) {
            BuildersKt__Builders_commonKt.launch$default(LJIIIIZZ(), null, null, new FileMessageSender$Uploader$onProgress$1(this, d, null), 3, null);
        }

        @Override // X.InterfaceC558370LoO
        public final void LIZJ(C558620Lon c558620Lon) {
            BuildersKt__Builders_commonKt.launch$default(LJIIIIZZ(), null, null, new FileMessageSender$Uploader$onError$1(this, c558620Lon, null), 3, null);
        }

        @Override // X.InterfaceC579760Mhn
        public final void LJIILLIIL(EncryptedFileItem fileItem) {
            Intrinsics.checkNotNullParameter(fileItem, "fileItem");
            BuildersKt__Builders_commonKt.launch$default(LJIIIIZZ(), null, null, new FileMessageSender$Uploader$onComplete$1(this, fileItem, null), 3, null);
        }

        public final void LJIILJJIL(Triple<Boolean, Integer, String> triple) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(this.a.LIZJ, "file_size");
            String str = this.a.LIZIZ;
            if (str.length() == 0) {
                str = "file";
            }
            c1849320y7D.LJJIFFI("file_type", str);
            c1849320y7D.LJIL(triple.getFirst().booleanValue() ? 1 : 0, "is_success");
            c1849320y7D.LJIJJLI(SystemClock.elapsedRealtime() - this.g, "upload_duration");
            c1849320y7D.LJJIFFI("entrance", "chat_panel_file");
            if (!triple.getFirst().booleanValue()) {
                c1849320y7D.LJIL(triple.getSecond().intValue(), "error_code");
                c1849320y7D.LJJIFFI("error_msg", triple.getThird());
            }
            C1866710yZG.LJFF("im_file_upload", c1849320y7D.builder());
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            /*
                Method dump skipped, instructions count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender.Uploader.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
        }

        public Uploader(C579600MhX fileItem, String md5) {
            Intrinsics.checkNotNullParameter(fileItem, "fileItem");
            Intrinsics.checkNotNullParameter(md5, "md5");
            this.a = fileItem;
            this.b = md5;
            this.c = StateFlowKt.MutableStateFlow(new C525070Kbm(0.0d));
            this.d = SystemClock.elapsedRealtime();
            this.e = new LinkedHashSet();
            this.f = new LinkedHashMap();
            this.g = SystemClock.elapsedRealtime();
        }

        public final void LJIILIIL(Message message, C525110Kbq l) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(l, "l");
            if (this.e.contains(message.getUuid())) {
                this.f.put(message.getUuid(), l);
                AbstractC525080Kbn value = this.c.getValue();
                if (value instanceof C525090Kbo) {
                    l.onComplete();
                } else if (value instanceof C525060Kbl) {
                    l.LIZLLL();
                } else {
                    if (value instanceof C525070Kbm) {
                        l.LIZIZ(((C525070Kbm) value).LIZ);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    public static void LIZ() {
        Map<String, Uploader> map = LIZIZ;
        synchronized (map) {
            ((LinkedHashMap) map).clear();
        }
    }

    public static void LIZLLL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), null, null, new FileMessageSender$resendFileMessage$1(message, null), 3, null);
    }

    public static void LJI(Message message) {
        FileContent fileContent;
        String originMD5;
        if (message != null && (fileContent = (FileContent) GsonUtil.LJII(FileContent.class, message.getContent())) != null && (originMD5 = fileContent.getOriginMD5()) != null) {
            Map<String, Uploader> map = LIZIZ;
            synchronized (map) {
                Uploader uploader = (Uploader) ((LinkedHashMap) map).get(originMD5);
                if (uploader != null) {
                    uploader.f.remove(message.getUuid());
                }
            }
        }
    }

    public static void LJFF(String conversationId, FileContent fileContent, C1724660us9 mobParams) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(fileContent, "fileContent");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), null, null, new FileMessageSender$shareFileMessage$1(conversationId, fileContent, mobParams, null), 3, null);
    }

    public static Object LJII(final Message message, UpdateMessageParam updateMessageParam, ContinuationImpl continuationImpl) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        C1745320vPT.LIZ().LJIILIIL(message, new IRequestListener<Message>() { // from class: X.0Jib
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                Boolean bool = Boolean.FALSE;
                Result.m1866constructorimpl(bool);
                cancellableContinuation.resumeWith(bool);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update ");
                sb.append(message.toSimpleString());
                sb.append(" failed due to ");
                sb.append(iMError);
                IMLog.i("FileMessageSender", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Message message2) {
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                Boolean bool = Boolean.TRUE;
                Result.m1866constructorimpl(bool);
                cancellableContinuation.resumeWith(bool);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update ");
                sb.append(message.toSimpleString());
                sb.append(" success");
                IMLog.i("FileMessageSender", StringBuilderCache.release(sb));
            }
        }, updateMessageParam);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0164 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0184 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0286 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(android.content.Context r19, com.bytedance.im.core.model.Message r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender.LIZIZ(android.content.Context, com.bytedance.im.core.model.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJ(Context context, String conversationId, C579600MhX file, C1724660us9 mobParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), null, null, new FileMessageSender$sendFileMessage$1(context, conversationId, file, mobParams, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(java.lang.String r15, X.C579600MhX r16, com.bytedance.im.core.model.Message r17, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedFileItem> r18) {
        /*
            r14 = this;
            r3 = r18
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$uploadFile$1
            if (r0 == 0) goto L8c
            r5 = r3
            com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$uploadFile$1 r5 = (com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$uploadFile$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8c
            int r2 = r2 - r1
            r5.label = r2
        L14:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            r9 = 0
            if (r0 == 0) goto L32
            if (r0 != r3) goto L92
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            boolean r0 = r1 instanceof X.C525090Kbo
            if (r0 == 0) goto L30
            X.0Kbo r1 = (X.C525090Kbo) r1
        L2b:
            if (r1 == 0) goto L2f
            com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedFileItem r9 = r1.LIZ
        L2f:
            return r9
        L30:
            r1 = r9
            goto L2b
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader> r6 = com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender.LIZIZ
            monitor-enter(r6)
            r0 = r6
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r7 = r0.get(r15)     // Catch: java.lang.Throwable -> L9a
            com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader r7 = (com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender.Uploader) r7     // Catch: java.lang.Throwable -> L9a
            if (r7 == 0) goto L4d
            kotlinx.coroutines.flow.MutableStateFlow<X.0Kbn> r0 = r7.c     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L9a
            boolean r0 = r0 instanceof X.C525060Kbl     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L66
        L4d:
            com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader r7 = new com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader     // Catch: java.lang.Throwable -> L9a
            r0 = r16
            r7.<init>(r0, r15)     // Catch: java.lang.Throwable -> L9a
            kotlinx.coroutines.CoroutineScope r8 = r7.LJIIIIZZ()     // Catch: java.lang.Throwable -> L9a
            com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$start$1 r11 = new com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader$start$1     // Catch: java.lang.Throwable -> L9a
            r11.<init>(r7, r9)     // Catch: java.lang.Throwable -> L9a
            r12 = 3
            r10 = r9
            r13 = r9
            kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L9a
            r6.put(r15, r7)     // Catch: java.lang.Throwable -> L9a
        L66:
            java.lang.String r0 = "message"
            r1 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> L9a
            java.util.Set<java.lang.String> r2 = r7.e     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = r1.getUuid()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = "getUuid(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L9a
            r2.add(r1)     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r6)
            kotlinx.coroutines.flow.MutableStateFlow<X.0Kbn> r1 = r7.c
            com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$uploadFile$2 r0 = new com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$uploadFile$2
            r0.<init>(r9)
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.flow.FlowKt.first(r1, r0, r5)
            if (r1 != r4) goto L25
            return r4
        L8c:
            com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$uploadFile$1 r5 = new com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$uploadFile$1
            r5.<init>(r14, r3)
            goto L14
        L92:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L9a:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender.LJIIIIZZ(java.lang.String, X.0MhX, com.bytedance.im.core.model.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0200 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.content.Context r12, java.lang.String r13, X.C579600MhX r14, X.C1724660us9 r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender.LIZJ(android.content.Context, java.lang.String, X.0MhX, X.0us9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
