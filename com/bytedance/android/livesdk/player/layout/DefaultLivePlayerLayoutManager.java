package com.bytedance.android.livesdk.player.layout;

import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DefaultLivePlayerLayoutManager implements ILivePlayerLayoutManager {
    public ILivePlayerPosition a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(540));

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final String getLayoutName() {
        return "default";
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void reset() {
        this.a = null;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(String str, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        return true;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        return true;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void init(ILivePlayerPosition playPosition) {
        Intrinsics.checkNotNullParameter(playPosition, "playPosition");
        this.a = playPosition;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r9, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r10) {
        /*
            r8 = this;
            kotlin.jvm.functions.Function1 r1 = r10.getPreviewDataEvent()
            if (r1 == 0) goto Le
            com.bytedance.android.live.platformplayer.layout.LivePlayerEvent r0 = new com.bytedance.android.live.platformplayer.layout.LivePlayerEvent
            r0.<init>()
            r1.invoke(r0)
        Le:
            com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition r6 = r8.a
            if (r6 == 0) goto L77
            r1 = -1
            r6.setWidth(r1)
            r6.setHeight(r1)
            int r0 = r10.getVideoWidth()
            r5 = 1
            r4 = 0
            if (r0 == r1) goto L78
            int r0 = r10.getVideoHeight()
            if (r0 == r1) goto L78
            boolean r0 = r10.isPortrait()
            if (r0 == 0) goto L7f
            int r0 = r10.getVideoWidth()
            double r2 = (double) r0
            int r0 = r10.getVideoHeight()
            double r0 = (double) r0
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 <= 0) goto L83
            int r2 = r10.getTopViewHeightPx()
        L3f:
            boolean r0 = r10.isPortrait()
            if (r0 != 0) goto L6b
            kotlin.Lazy r0 = r8.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6b
            X.0ZOw r1 = r10.LJJ
            if (r1 == 0) goto L6b
            float r0 = r1.LIZ
            r6.setTranslationX(r0)
            float r0 = r1.LIZIZ
            r6.setTranslationY(r0)
            float r0 = r1.LIZJ
            r6.setScaleX(r0)
            float r0 = r1.LIZLLL
            r6.setScaleY(r0)
        L6b:
            r6.setScaleType(r4)
            r6.setGravity(r5)
            r6.setTop(r2)
            r6.requestLayout(r9)
        L77:
            return
        L78:
            boolean r0 = r10.isPortrait()
            if (r0 != 0) goto L83
            goto L81
        L7f:
            r5 = 17
        L81:
            r2 = 0
            goto L3f
        L83:
            r5 = 17
            r4 = 2
            r2 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.layout.DefaultLivePlayerLayoutManager.LIZIZ(java.lang.String, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext):void");
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        LIZIZ(from, layoutContext);
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        LIZIZ(from, layoutContext);
    }
}
