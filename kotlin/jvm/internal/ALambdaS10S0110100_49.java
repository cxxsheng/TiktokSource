package kotlin.jvm.internal;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_impl.feed.NovelTabFragment;
import com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment;
import com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$lifeCycle$1;
import com.bytedance.novel.open_novel_impl.report.NovelTabReport;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.xtab.skylight.LiveXTabSkyLightPresenter;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes46.dex */
public class ALambdaS10S0110100_49 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0110100_49 aLambdaS10S0110100_49, Object obj) throws JSONException {
        INovelService it = (INovelService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - aLambdaS10S0110100_49.j2;
        NovelTabReport novelTabReport = NovelTabReport.LIZ;
        boolean z = ((NovelTabFragment) aLambdaS10S0110100_49.l0).E;
        novelTabReport.getClass();
        NovelTabReport.LJI(j, "", true, "novelTab", z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load novel plugin endtime:");
        sb.append(jElapsedRealtime);
        sb.append(".cost:");
        sb.append(j);
        ALog.i("NovelTabFragment", StringBuilderCache.release(sb));
        Uri uri = Uri.parse(((NovelTabFragment) aLambdaS10S0110100_49.l0).v);
        if (!it.isInit()) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(uri);
            it.initInTab(applicationContext, uri, (NovelTabFragment) aLambdaS10S0110100_49.l0);
        }
        it.preLoadUrl(((NovelTabFragment) aLambdaS10S0110100_49.l0).v);
        NovelTabFragment novelTabFragment = (NovelTabFragment) aLambdaS10S0110100_49.l0;
        Intrinsics.checkNotNull(uri);
        if (aLambdaS10S0110100_49.z1) {
            BulletContainerView bulletContainerView = novelTabFragment.l;
            if (bulletContainerView != null) {
                IBulletContainer.DefaultImpls.loadUri$default(bulletContainerView, uri, null, novelTabFragment.I, 2, null);
            }
        } else {
            Disposable disposable = novelTabFragment.G;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            Context context = novelTabFragment.getContext();
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            novelTabFragment.G = it.injectChannelStorageData(context, string, new ALambdaS518S0200000_46(uri, novelTabFragment, 17));
        }
        NovelTabFragment novelTabFragment2 = (NovelTabFragment) aLambdaS10S0110100_49.l0;
        if (!novelTabFragment2.H) {
            novelTabFragment2.H = true;
            it.notifyNovelTabOpen(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0110100_49 aLambdaS10S0110100_49, Object obj) throws JSONException {
        INovelService it = (INovelService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - aLambdaS10S0110100_49.j2;
        NovelTabReport novelTabReport = NovelTabReport.LIZ;
        NovelBaseTabFragment novelBaseTabFragment = (NovelBaseTabFragment) aLambdaS10S0110100_49.l0;
        boolean z = novelBaseTabFragment.y;
        String strBV = novelBaseTabFragment.BV();
        novelTabReport.getClass();
        NovelTabReport.LJI(j, "", true, strBV, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load novel plugin endtime:");
        sb.append(jElapsedRealtime);
        sb.append(".cost:");
        sb.append(j);
        ALog.i("NovelBaseTabFragment", StringBuilderCache.release(sb));
        Uri uri = Uri.parse(((NovelBaseTabFragment) aLambdaS10S0110100_49.l0).s);
        if (!it.isInit()) {
            it.init(AppContextManager.INSTANCE.getApplicationContext());
        }
        it.preLoadUrl(((NovelBaseTabFragment) aLambdaS10S0110100_49.l0).s);
        NovelBaseTabFragment novelBaseTabFragment2 = (NovelBaseTabFragment) aLambdaS10S0110100_49.l0;
        Intrinsics.checkNotNull(uri);
        NovelBaseTabFragment$lifeCycle$1 lifeCycle = ((NovelBaseTabFragment) aLambdaS10S0110100_49.l0).A;
        novelBaseTabFragment2.getClass();
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        BulletContainerView bulletContainerView = novelBaseTabFragment2.l;
        if (bulletContainerView != null) {
            IBulletContainer.DefaultImpls.loadUri$default(bulletContainerView, uri, null, lifeCycle, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS10S0110100_49 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS10S0110100_49.invoke$2(kotlin.jvm.internal.ALambdaS10S0110100_49, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0110100_49(long j, NovelTabFragment novelTabFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = novelTabFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0110100_49(long j, NovelBaseTabFragment novelBaseTabFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = novelBaseTabFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0110100_49(LiveXTabSkyLightPresenter liveXTabSkyLightPresenter, long j, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveXTabSkyLightPresenter;
        this.j2 = j;
        this.z1 = z;
    }
}
