package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C2232161CHz;
import android.graphics.Path;
import android.graphics.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$2", f = "DanmakuMaskCompat.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuMaskCompat$maskPathFlow$2 extends SuspendLambda implements Function4<Rect, Rect, BarrageMaskData, Continuation<? super Path>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public int label;
    public final /* synthetic */ DanmakuMaskCompat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuMaskCompat$maskPathFlow$2(DanmakuMaskCompat danmakuMaskCompat, Continuation<? super DanmakuMaskCompat$maskPathFlow$2> continuation) {
        super(4, continuation);
        this.this$0 = danmakuMaskCompat;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Rect rect, Rect rect2, BarrageMaskData barrageMaskData, Continuation<? super Path> continuation) {
        DanmakuMaskCompat$maskPathFlow$2 danmakuMaskCompat$maskPathFlow$2 = new DanmakuMaskCompat$maskPathFlow$2(this.this$0, continuation);
        danmakuMaskCompat$maskPathFlow$2.L$0 = rect;
        danmakuMaskCompat$maskPathFlow$2.L$1 = rect2;
        danmakuMaskCompat$maskPathFlow$2.L$2 = barrageMaskData;
        return danmakuMaskCompat$maskPathFlow$2.invokeSuspend(Unit.INSTANCE);
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$2$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<List<? extends String>, Path> {
        public AnonymousClass2(Object obj) {
            super(1, obj, DanmakuMaskCompat.class, "pathBuilder", "pathBuilder(Ljava/util/List;)Landroid/graphics/Path;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Path invoke(List<? extends String> list) {
            return invoke2((List<String>) list);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Path invoke2(List<String> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            Path path = new Path();
            Iterator<T> it = p0.iterator();
            while (it.hasNext()) {
                path.addPath(C2232161CHz.LIZLLL((String) it.next()));
            }
            return path;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IDanmakuALog warnALog;
        IDanmakuALog verboseALog;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Rect rect = (Rect) this.L$0;
            Rect rect2 = (Rect) this.L$1;
            BarrageMaskData barrageMaskData = (BarrageMaskData) this.L$2;
            if (barrageMaskData == null) {
                return null;
            }
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 2 && (verboseALog = danmakuLogInstanceHolder.getVerboseALog()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append("] parsing mask ");
                sb.append(barrageMaskData.LIZJ);
                sb.append(" danmakuRect=");
                sb.append(rect2);
                sb.append(", videoRect=");
                sb.append(rect);
                IDanmakuALog.DefaultImpls.log$default(verboseALog, "DanmakuMaskCompat", StringBuilderCache.release(sb), null, 4, null);
            }
            try {
                DanmakuMaskCompat danmakuMaskCompat = this.this$0;
                String str = barrageMaskData.LIZJ;
                Intrinsics.checkNotNullExpressionValue(str, "getInfo(...)");
                Pair pairLIZIZ = danmakuMaskCompat.LIZIZ(str, new AnonymousClass2(this.this$0));
                Path path = (Path) pairLIZIZ.getFirst();
                this.this$0.LIZJ(path, (Rect) pairLIZIZ.getSecond(), rect, rect2);
                return path;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ul.com10.DanmakuMaskCompat$maskPathFlow$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                DanmakuLogInstanceHolder danmakuLogInstanceHolder2 = DanmakuLogInstanceHolder.INSTANCE;
                if (danmakuLogInstanceHolder2.getLevel() > 5 || (warnALog = danmakuLogInstanceHolder2.getWarnALog()) == null) {
                    return null;
                }
                warnALog.log("DanmakuMaskCompat", "postTransform: ", e);
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
