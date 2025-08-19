package com.ss.android.ugc.aweme.lvideo.videotask.flower;

import X.C1032550crq;
import X.C832370WeG;
import X.C832380WeH;
import X.C832390WeI;
import X.C832400WeJ;
import X.C832450WeO;
import X.InterfaceC1977607i7;
import X.InterfaceC832430WeM;
import android.app.Activity;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes14.dex */
public final class VideoTaskFlowerImpl {
    public static final VideoTaskFlowerImpl LIZIZ = new VideoTaskFlowerImpl();
    public static CoroutineScope LIZJ = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(C832450WeO.LIZ));
    public static final C832400WeJ LIZLLL = new C832400WeJ(new InterfaceC832430WeM() { // from class: com.ss.android.ugc.aweme.lvideo.videotask.flower.VideoTaskFlowerImpl$countDownCallback$1
        @Override // X.InterfaceC832430WeM
        public final void LIZIZ() {
            VideoTaskFlowerImpl.LIZIZ.LIZ.LIZ.log("clear task", null);
            CoroutineScopeKt.cancel$default(VideoTaskFlowerImpl.LIZJ, null, 1, null);
        }

        @Override // X.InterfaceC832430WeM
        public final void LIZ(boolean z) {
            ComponentActivity componentActivity;
            LifecycleCoroutineScope lifecycleScope;
            VideoTaskFlowerImpl videoTaskFlowerImpl = VideoTaskFlowerImpl.LIZIZ;
            C832390WeI c832390WeI = videoTaskFlowerImpl.LIZ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("float window click, isFinished=");
            sb.append(z);
            c832390WeI.log(StringBuilderCache.release(sb), null);
            if (z) {
                VideoTaskFlowerImpl.LIZLLL.LIZ();
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null && (topActivity instanceof InterfaceC1977607i7)) {
                    Activity previousActivity = ActivityStack.getPreviousActivity();
                    if ((previousActivity instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) previousActivity) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(componentActivity)) != null) {
                        lifecycleScope.launchWhenResumed(new VideoTaskFlowerImpl$countDownCallback$1$onClick$2$1(null));
                    }
                    topActivity.finish();
                    return;
                }
                C832390WeI c832390WeI2 = videoTaskFlowerImpl.LIZ.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("竖屏打开弹窗 ");
                sb2.append(VideoTaskFlowerImpl.LJ);
                c832390WeI2.log(StringBuilderCache.release(sb2), null);
                C1032550crq.LIZ(VideoTaskFlowerImpl.LJ);
            }
        }
    }, new Object() { // from class: X.0WeN
        {
            new FrameLayout.LayoutParams(-2, -2);
        }
    });
    public static String LJ = "";
    public final /* synthetic */ C832380WeH LIZ = C832370WeG.LIZ("flower");
}
