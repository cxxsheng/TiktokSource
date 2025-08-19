package kotlin.jvm.internal;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_impl.feed.NovelTabFragment;
import com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment;
import com.bytedance.novel.open_novel_impl.feed.xtab.XTabFragment;
import com.bytedance.novel.open_novel_impl.report.NovelTabReport;
import com.ss.android.agilelogger.ALog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* loaded from: classes46.dex */
public class ALambdaS100S0100100_49 extends Lambda implements Function2 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0100100_49(long j, XTabFragment xTabFragment, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = xTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0100100_49(long j, NovelTabFragment novelTabFragment, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = novelTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0100100_49(long j, NovelBaseTabFragment novelBaseTabFragment, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = novelBaseTabFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS100S0100100_49 aLambdaS100S0100100_49, Object obj, Object obj2) throws JSONException {
        String message;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Throwable th = (Throwable) obj2;
        if (!zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadNovelPlugin error:");
            String message2 = null;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            ALog.e("NovelTabFragment", StringBuilderCache.release(sb));
            NovelTabReport novelTabReport = NovelTabReport.LIZ;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS100S0100100_49.j1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error:");
            if (th != null) {
                message2 = th.getMessage();
            }
            sb2.append(message2);
            String strRelease = StringBuilderCache.release(sb2);
            boolean z = ((NovelTabFragment) aLambdaS100S0100100_49.l0).E;
            novelTabReport.getClass();
            NovelTabReport.LJI(jElapsedRealtime, strRelease, zBooleanValue, "novelTab", z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS100S0100100_49 aLambdaS100S0100100_49, Object obj, Object obj2) throws JSONException {
        String message;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Throwable th = (Throwable) obj2;
        if (!zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadNovelPlugin error:");
            String message2 = null;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            ALog.e("NovelBaseTabFragment", StringBuilderCache.release(sb));
            NovelTabReport novelTabReport = NovelTabReport.LIZ;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS100S0100100_49.j1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error:");
            if (th != null) {
                message2 = th.getMessage();
            }
            sb2.append(message2);
            String strRelease = StringBuilderCache.release(sb2);
            NovelBaseTabFragment novelBaseTabFragment = (NovelBaseTabFragment) aLambdaS100S0100100_49.l0;
            boolean z = novelBaseTabFragment.y;
            String strBV = novelBaseTabFragment.BV();
            novelTabReport.getClass();
            NovelTabReport.LJI(jElapsedRealtime, strRelease, zBooleanValue, strBV, z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS100S0100100_49 aLambdaS100S0100100_49, Object obj, Object obj2) throws JSONException {
        String message;
        String message2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Throwable th = (Throwable) obj2;
        if (!zBooleanValue) {
            XTabFragment.N.getClass();
            String value = XTabFragment.f8088O.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadNovelPlugin error:");
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            ALog.e(value, StringBuilderCache.release(sb));
            NovelTabReport novelTabReport = NovelTabReport.LIZ;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS100S0100100_49.j1;
            if (th == null || (message2 = th.getMessage()) == null) {
                message2 = "";
            }
            boolean z = ((XTabFragment) aLambdaS100S0100100_49.l0).I;
            novelTabReport.getClass();
            NovelTabReport.LJI(jElapsedRealtime, message2, zBooleanValue, "novel_xtab", z);
        }
        return Unit.INSTANCE;
    }
}
