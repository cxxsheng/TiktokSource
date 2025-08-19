package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo;

import android.net.Uri;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.control.VideoControl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class HybridVideoBoxForLynx$seek$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ boolean $optBoolean;
    public final /* synthetic */ int $optInt;
    public final /* synthetic */ HybridVideoBoxForLynx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HybridVideoBoxForLynx$seek$1(HybridVideoBoxForLynx hybridVideoBoxForLynx, boolean z, int i) {
        super(0);
        this.this$0 = hybridVideoBoxForLynx;
        this.$optBoolean = z;
        this.$optInt = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        int duration;
        Video video;
        HybridVideoBoxForLynx hybridVideoBoxForLynx = this.this$0;
        final VideoControl videoControl = hybridVideoBoxForLynx.A;
        if (videoControl != null) {
            int i = this.$optInt;
            boolean z = this.$optBoolean;
            float f = i;
            Aweme aweme = hybridVideoBoxForLynx.d;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                IPlayerManager iPlayerManager = videoControl.LIZIZ;
                if (iPlayerManager != null) {
                    duration = (int) iPlayerManager.getDuration();
                } else {
                    duration = 100;
                }
            }
            float f2 = (f / duration) * 100;
            hybridVideoBoxForLynx.LJIIL("onSeeked", MapsKt__MapsKt.hashMapOf(TuplesKt.to("progress", Integer.valueOf(i))));
            if (f2 >= 100.0f) {
                if (hybridVideoBoxForLynx.r) {
                    hybridVideoBoxForLynx.onPlayCompleted(hybridVideoBoxForLynx.o);
                } else {
                    Uri uri = hybridVideoBoxForLynx.c;
                    String queryParameter = null;
                    if (uri != null && Boolean.valueOf(uri.isHierarchical()).booleanValue()) {
                        queryParameter = uri.getQueryParameter("play_url");
                    }
                    hybridVideoBoxForLynx.onPlayCompleted(queryParameter);
                }
            } else {
                IPlayerManager iPlayerManager2 = videoControl.LIZIZ;
                if (iPlayerManager2 != null) {
                    iPlayerManager2.seek(f2);
                }
            }
            if (!z) {
                TimonTransmit.android_view_View_postDelayed(hybridVideoBoxForLynx, new Runnable() { // from class: X.144C
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        videoControl.LJFF();
                    }
                }, 500L);
            }
        }
        this.this$0.z = !this.$optBoolean;
        return Unit.INSTANCE;
    }
}
