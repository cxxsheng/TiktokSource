package kotlin.jvm.internal;

import X.C13S7;
import android.os.SystemClock;
import android.util.LruCache;
import com.bytedance.android.ug.legacy.material.MaterialLynxGeckoPreloader;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.model.ProfileVideoModel;
import com.ss.android.ugc.aweme.utils.LvVideoAwemeLoader;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS37S0000100_40 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0000100_40(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0000100_40 aLambdaS37S0000100_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MaterialLynxGeckoPreloader.LIZ = false;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS37S0000100_40.j0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload fail, time_cost=");
        sb.append(jElapsedRealtime);
        sb.append(", e=");
        sb.append(it);
        sb.append(", isLoading=");
        sb.append(MaterialLynxGeckoPreloader.LIZ);
        CrashlyticsWrapper.log(6, "MaterialLynxGeckoPreloader", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S0000100_40 aLambdaS37S0000100_40, Object obj) {
        System.currentTimeMillis();
        Aweme aweme = ((ProfileVideoModel) obj).getAweme();
        if (aweme != null) {
            LvVideoAwemeLoader.LIZ.put(aweme.getAid(), aweme);
            LruCache<String, Aweme> lruCache = LvVideoAwemeLoader.LIZ;
            C13S7.LJIIJ(512000L, aweme);
        }
        LvVideoAwemeLoader.LIZIZ = null;
        return Unit.INSTANCE;
    }
}
