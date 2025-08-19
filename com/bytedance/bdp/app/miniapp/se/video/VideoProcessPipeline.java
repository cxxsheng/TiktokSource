package com.bytedance.bdp.app.miniapp.se.video;

import X.AbstractC1808180x2r;
import X.AbstractC478080IiB;
import X.C1807180x1F;
import X.InterfaceC1807920x2R;
import X.InterfaceC1808190x2s;
import X.RunnableC1807220x1J;
import android.app.Activity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class VideoProcessPipeline<T, CallbackData> implements InterfaceC1808190x2s<T, CallbackData> {
    public final BdpAppContext LIZ;
    public final InterfaceC1807920x2R<CallbackData> LIZIZ;
    public Flow LIZJ;
    public final Lazy LIZLLL;

    public abstract List<AbstractC1808180x2r<T, CallbackData>> LIZJ();

    public abstract AbstractC478080IiB<T> LIZLLL();

    public final void LJ() {
        BdpLogger.i("miniapp_video_process_VideoProcessPipeline", "hideLoading");
        C1807180x1F c1807180x1F = (C1807180x1F) this.LIZLLL.getValue();
        c1807180x1F.getClass();
        BdpThreadUtil.runOnUIThread(new RunnableC1807220x1J(c1807180x1F));
    }

    public final void LJFF(final T t2) {
        boolean z;
        Activity currentActivity = this.LIZ.getCurrentActivity();
        if (currentActivity == null) {
            this.LIZIZ.LIZ(new VideoProcessInternalError("activity is null"));
            return;
        }
        Iterator<T> it = LIZJ().iterator();
        loop0: while (true) {
            z = true;
            while (it.hasNext()) {
                AbstractC1808180x2r abstractC1808180x2r = (AbstractC1808180x2r) it.next();
                if (!z || !abstractC1808180x2r.LIZIZ(t2)) {
                    z = false;
                }
            }
        }
        if (z) {
            BdpLogger.i("miniapp_video_process_VideoProcessPipeline", "showLoading");
            ((C1807180x1F) this.LIZLLL.getValue()).LIZIZ();
        }
        Chain map = Chain.Companion.create().map(new Function2<Flow, Object, T>() { // from class: com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline$startup$chain$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Flow flow, Object obj) {
                Flow map2 = flow;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pipeline start, params: ");
                sb.append(t2);
                BdpLogger.i("miniapp_video_process_VideoProcessPipeline", StringBuilderCache.release(sb));
                return t2;
            }
        });
        Iterator<T> it2 = LIZJ().iterator();
        while (it2.hasNext()) {
            map = map.join(new ALambdaS611S0200000_35((AbstractC1808180x2r) it2.next(), this, 8));
        }
        Chain chainJoin = map.join(new ALambdaS972S0100000_35(this, 6));
        Iterator<T> it3 = LIZJ().iterator();
        while (it3.hasNext()) {
            chainJoin = chainJoin.join(new ALambdaS611S0200000_35((AbstractC1808180x2r) it3.next(), this, 10));
        }
        Chain chainCatchCancel = chainJoin.join(new ALambdaS611S0200000_35((VideoProcessPipeline) this, currentActivity, (Activity) 11)).catchCancel(new ALambdaS972S0100000_35(this, 7));
        final ALambdaS972S0100000_35 aLambdaS972S0100000_35 = new ALambdaS972S0100000_35(this, 8);
        Chain chainCatchJava = chainCatchCancel.catchJava(VideoProcessError.class, new ICnCall() { // from class: X.0Hok
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS972S0100000_35;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
        final VideoProcessPipeline$startup$7 videoProcessPipeline$startup$7 = (VideoProcessPipeline$startup$7) new Function2<Flow, Exception, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline$startup$7
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Exception exc) {
                Exception it4 = exc;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it4, "it");
                BdpLogger.e("miniapp_video_process_VideoProcessPipeline", it4.getMessage());
                return Unit.INSTANCE;
            }
        };
        this.LIZJ = chainCatchJava.catchJava(Exception.class, new ICnCall() { // from class: X.0Hol
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = videoProcessPipeline$startup$7;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    public VideoProcessPipeline(BdpAppContext context, InterfaceC1807920x2R<CallbackData> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = context;
        this.LIZIZ = callback;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 120));
    }

    public static void LIZIZ(Object obj, Object obj2) {
        if (obj != null && !obj.equals(obj2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("params changed: ");
            sb.append(obj2);
            BdpLogger.i("miniapp_video_process_VideoProcessPipeline", StringBuilderCache.release(sb));
        }
    }
}
