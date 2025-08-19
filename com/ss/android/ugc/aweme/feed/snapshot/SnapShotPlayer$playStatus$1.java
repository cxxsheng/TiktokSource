package com.ss.android.ugc.aweme.feed.snapshot;

import X.C1267060iy5;
import X.C20226413yN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes36.dex */
public final class SnapShotPlayer$playStatus$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ String $dataFrom;
    public final /* synthetic */ String $stage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapShotPlayer$playStatus$1(String str, String str2) {
        super(0);
        this.$stage = str;
        this.$dataFrom = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        String aid;
        String str = this.$stage;
        if (Intrinsics.areEqual(str, "onRender")) {
            SnapShotPlayer.LIZJ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("快照 ");
            sb.append(this.$stage);
            sb.append(": ");
            Aweme aweme = SnapShotPlayer.LJII;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            C1267060iy5.LIZ(StringBuilderCache.release(sb));
        } else if (Intrinsics.areEqual(str, "onFailed")) {
            SnapShotManager.LIZ().LIZ(SnapShotGestureController.QuitAction.PLAY_FAILED);
        }
        C20226413yN c20226413yN = C20226413yN.LIZ;
        String str2 = this.$stage;
        c20226413yN.getClass();
        C20226413yN.LIZ(str2);
        return Unit.INSTANCE;
    }
}
