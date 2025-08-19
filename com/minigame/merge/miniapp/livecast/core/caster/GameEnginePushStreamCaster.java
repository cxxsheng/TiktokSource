package com.minigame.merge.miniapp.livecast.core.caster;

import X.C0JA6;
import X.C0JA8;
import android.app.Activity;
import android.graphics.Rect;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS24S0202000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GameEnginePushStreamCaster extends C0JA6 {
    @Override // X.C0JA6
    public final Chain<Throwable> LIZ() {
        return Chain.Companion.create().join(new ALambdaS948S0100000_11(this, 445)).certain(new ALambdaS998S0100000_11(this, 39));
    }

    @Override // X.C0JA6
    public final Chain<Throwable> LIZJ() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(this.LIZLLL);
        Chain chainJoin = chainCreate.join(new ALambdaS948S0100000_11(this, 446));
        chainJoin.unlock(this.LIZLLL);
        return chainJoin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameEnginePushStreamCaster(BdpAppContext context, String appId, C0JA8 frameReader) {
        super(context, appId, frameReader);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(frameReader, "frameReader");
    }

    @Override // X.C0JA6
    public final Chain<Throwable> LIZIZ(Activity activity, Rect cropRect, int i, int i2) {
        Intrinsics.checkNotNullParameter(cropRect, "cropRect");
        synchronized (this.LIZLLL) {
            Boolean boolValueOf = null;
            if (activity != null) {
                if (!activity.isFinishing()) {
                    if (this.LJ) {
                        return Chain.Companion.simple(null);
                    }
                    Chain<Object> chainCreate = Chain.Companion.create();
                    chainCreate.lock(this.LIZLLL);
                    Chain<Throwable> chainCertain = chainCreate.join(new ALambdaS24S0202000_11(this, i, i2, cropRect, 1)).map(AFLambdaS424S0000000_11.get$arr$(BalanceExecutionNormalLow.ID)).certain(new ALambdaS998S0100000_11(this, 40));
                    chainCertain.unlock(this.LIZLLL);
                    return chainCertain;
                }
            }
            Chain.Companion companion = Chain.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illegal state activity :");
            sb.append(activity);
            sb.append(' ');
            if (activity != null) {
                boolValueOf = Boolean.valueOf(activity.isFinishing());
            }
            sb.append(boolValueOf);
            return companion.simple(new IllegalStateException(StringBuilderCache.release(sb)));
        }
    }
}
