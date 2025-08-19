package com.ss.android.ugc.aweme.compliance.protection.timingclose.playcontroller.business;

import X.C0ZX5;
import X.C1318880kJf;
import X.InterfaceC1319060kJx;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayAction implements InterfaceC1319060kJx {
    public final Lazy LIZ = FeedDescExternalKt.LIZLLL(AFLambdaS320S0000000_22.get$arr$(725));
    public final Lazy LIZIZ = FeedDescExternalKt.LIZLLL(AFLambdaS317S0000000_19.get$arr$(433));
    public List<LivePlayerReadOnlyContext> LIZJ;

    @Override // X.InterfaceC1319060kJx
    public final boolean LIZ() {
        boolean zIsPlaying = LivePlayer.playerService().isPlaying(null);
        if (zIsPlaying) {
            C1318880kJf.LIZ("直播在后台播放");
        }
        return zIsPlaying;
    }

    @Override // X.InterfaceC1319060kJx
    public final boolean tryPause() {
        String string;
        if (((ILivePlayerService) this.LIZ.getValue()).isPlaying(null)) {
            this.LIZJ = ((ILivePlayerService) this.LIZ.getValue()).stopAllWithShownClientContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("暂停直播，被暂停的播放器列表 ");
            List<LivePlayerReadOnlyContext> list = this.LIZJ;
            if (list == null) {
                string = "[]";
            } else {
                StringBuilder sb2 = new StringBuilder("[");
                for (LivePlayerReadOnlyContext livePlayerReadOnlyContext : list) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('[');
                    sb3.append(C0ZX5.LIZ(livePlayerReadOnlyContext));
                    sb3.append("],");
                    sb2.append(StringBuilderCache.release(sb3));
                }
                sb2.append("]");
                string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            sb.append(string);
            C1318880kJf.LIZ(StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    @Override // X.InterfaceC1319060kJx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r6 = this;
            java.util.List<com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext> r0 = r6.LIZJ
            if (r0 == 0) goto L8f
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 != r1) goto L8f
            java.util.List<com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext> r0 = r6.LIZJ
            r3 = 0
            if (r0 == 0) goto L60
            java.util.Iterator r5 = r0.iterator()
        L16:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r4 = r5.next()
            r2 = r4
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext r2 = (com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext) r2
            kotlin.Lazy r0 = r6.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            java.lang.String r0 = r2.getUseScene()
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L16
        L35:
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext r4 = (com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext) r4
            if (r4 == 0) goto L60
            kotlin.Lazy r0 = r6.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService r0 = (com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService) r0
            r0.playClientByClientContext(r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "恢复小窗直播 "
            r1.append(r0)
            java.lang.String r0 = X.C0ZX5.LIZ(r4)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1318880kJf.LIZ(r0)
        L5b:
            r6.LIZJ = r3
            return
        L5e:
            r4 = r3
            goto L35
        L60:
            java.util.List<com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext> r0 = r6.LIZJ
            if (r0 == 0) goto L5b
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext r2 = (com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext) r2
            if (r2 == 0) goto L5b
            kotlin.Lazy r0 = r6.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService r0 = (com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService) r0
            r0.playClientByClientContext(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "恢复非小窗直播 "
            r1.append(r0)
            java.lang.String r0 = X.C0ZX5.LIZ(r2)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1318880kJf.LIZ(r0)
            goto L5b
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.timingclose.playcontroller.business.LivePlayAction.LIZIZ():void");
    }
}
