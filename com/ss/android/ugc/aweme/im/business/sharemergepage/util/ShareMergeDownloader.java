package com.ss.android.ugc.aweme.im.business.sharemergepage.util;

import X.C1740710vI2;
import X.C20950082n;
import Y.AFunctionS445S0100000_12;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgInfo;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShareMergeDownloader {
    public static final ShareMergeDownloader LIZ = new ShareMergeDownloader();
    public static final String LIZIZ = "ShareMergeDownloader_share_merge_new";
    public static final RenamedLruCache<String, Observable<List<MergeMsgInfo>>> LIZJ = new RenamedLruCache<>(10);

    public static File LIZIZ() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()), "im/copy_share_merge");
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return file;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.sharemergepage.uti.ShareMergeDownloader", "getFolder", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return file;
        }
    }

    public static File LIZ(String str) {
        File fileLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".enc");
        return new File(fileLIZIZ, StringBuilderCache.release(sb));
    }

    public static final class RequestUrl {
        public static Observable LIZ(Message originMsg, String url) {
            Intrinsics.checkNotNullParameter(originMsg, "originMsg");
            Intrinsics.checkNotNullParameter(url, "url");
            ShareMergeUtils.LIZ.getClass();
            Observable<R> observableFlatMap = ChatRoomApiUtil.LIZ.getMergeMsgGetObjUrl(new C20950082n(url, ShareMergeUtils.LIZIZ(originMsg))).flatMap(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(367), 17));
            Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
            return observableFlatMap;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.util.List<java.lang.String> r16, com.bytedance.im.core.model.Message r17, java.lang.String r18, kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgInfo>> r19) {
        /*
            r15 = this;
            r3 = r19
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader$syncDownload$1
            if (r0 == 0) goto La1
            r5 = r3
            com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader$syncDownload$1 r5 = (com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader$syncDownload$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La1
            int r2 = r2 - r1
            r5.label = r2
        L14:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L51
            if (r0 != r3) goto Laf
            java.lang.Object r7 = r5.L$2
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.Object r1 = r5.L$1
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r0 = r5.L$0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.ResultKt.throwOnFailure(r2)
        L30:
            r7.add(r2)
            r7 = r0
        L34:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r1.next()
            kotlinx.coroutines.Deferred r0 = (kotlinx.coroutines.Deferred) r0
            r5.L$0 = r7
            r5.L$1 = r1
            r5.L$2 = r7
            r5.label = r3
            java.lang.Object r2 = r0.await(r5)
            if (r2 != r4) goto L4f
            return r4
        L4f:
            r0 = r7
            goto L30
        L51:
            kotlin.ResultKt.throwOnFailure(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r6 = 10
            r1 = r16
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r6)
            r2.<init>(r0)
            java.util.Iterator r7 = r1.iterator()
        L65:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            androidx.lifecycle.ProcessLifecycleOwner$Companion r0 = androidx.lifecycle.ProcessLifecycleOwner.Companion
            androidx.lifecycle.LifecycleOwner r0 = r0.get()
            androidx.lifecycle.LifecycleCoroutineScope r9 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r0)
            kotlinx.coroutines.CoroutineDispatcher r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            r11 = 0
            com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader$syncDownload$2$1 r12 = new com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader$syncDownload$2$1
            r0 = r18
            r8 = r17
            r12.<init>(r1, r0, r8, r11)
            r13 = 2
            r14 = r11
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r9, r10, r11, r12, r13, r14)
            r2.add(r0)
            goto L65
        L93:
            java.util.ArrayList r7 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r6)
            r7.<init>(r0)
            java.util.Iterator r1 = r2.iterator()
            goto L34
        La1:
            com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader$syncDownload$1 r5 = new com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader$syncDownload$1
            r5.<init>(r15, r3)
            goto L14
        La8:
            java.util.List r7 = (java.util.List) r7
            java.util.List r0 = kotlin.collections.CollectionsKt.flatten(r7)
            return r0
        Laf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader.LIZJ(java.util.List, com.bytedance.im.core.model.Message, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
