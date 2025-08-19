package com.ss.android.ugc.aweme.qrcode.logic;

import X.C395590FWg;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.logic.MyQRImageFileCache$saveOnce$1", f = "MyQRImageFileCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MyQRImageFileCache$saveOnce$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ UrlModel $urlModel;
    public int label;
    public final /* synthetic */ MyQRImageFileCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyQRImageFileCache$saveOnce$1(MyQRImageFileCache myQRImageFileCache, UrlModel urlModel, Continuation<? super MyQRImageFileCache$saveOnce$1> continuation) {
        super(2, continuation);
        this.this$0 = myQRImageFileCache;
        this.$urlModel = urlModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyQRImageFileCache$saveOnce$1(this.this$0, this.$urlModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object next;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z2 = true;
            if (Lighten.LIZ() != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.this$0.LIZ);
                sb.append(", skip save because lighten not init");
                RelationLog.i("qr_log", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
            MyQRImageFileCache myQRImageFileCache = this.this$0;
            UrlModel urlModel = this.$urlModel;
            myQRImageFileCache.getClass();
            List<String> urlList = urlModel.getUrlList();
            if (urlList == null) {
                urlList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<T> it = urlList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (C395590FWg.LIZ((String) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String str = (String) next;
            if (str != null && str.length() != 0) {
                z2 = false;
            }
            if (!z2) {
                Set<String> set = MyQRImageFileCache.LIZJ;
                String uri = urlModel.getUri();
                if (uri == null) {
                    uri = "";
                }
                set.add(uri);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(myQRImageFileCache.LIZ);
                sb2.append(", ");
                sb2.append(myQRImageFileCache.LIZIZ);
                sb2.append(", writeToCacheAfterLightenLoaded");
                RelationLog.i("qr_log", StringBuilderCache.release(sb2));
                String absolutePath = new File(FileUtils.LJIIJJI(AppContextManager.INSTANCE.getApplicationContext()), "qrcode").getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("qr_");
                sb3.append(myQRImageFileCache.LIZIZ);
                sb3.append(".png");
                File file = new File(absolutePath, StringBuilderCache.release(sb3));
                String absolutePath2 = file.getAbsolutePath();
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                FileUtils.LJFF(LightenHelper.getImageFilePath(str), absolutePath2);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(myQRImageFileCache.LIZ);
                sb4.append(", ");
                sb4.append(myQRImageFileCache.LIZIZ);
                sb4.append(", writeToCache failed, not downloaded");
                RelationLog.i("qr_log", StringBuilderCache.release(sb4));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
