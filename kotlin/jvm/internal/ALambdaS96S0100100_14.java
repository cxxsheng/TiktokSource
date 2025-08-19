package kotlin.jvm.internal;

import X.C0NBA;
import X.C1046803wN;
import X.C587290Mtw;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.model.live.ECUICountDown;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class ALambdaS96S0100100_14 extends Lambda implements Function2 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0100100_14(ECMallFeed eCMallFeed, long j, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCMallFeed;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0100100_14(long j, ECCustomizedElementView eCCustomizedElementView, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = eCCustomizedElementView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS96S0100100_14 aLambdaS96S0100100_14, Object obj, Object obj2) {
        ECUICountDown countDown = (ECUICountDown) obj;
        C1046803wN view = (C1046803wN) obj2;
        Intrinsics.checkNotNullParameter(countDown, "countDown");
        Intrinsics.checkNotNullParameter(view, "view");
        long startTime = countDown.getStartTime();
        if (aLambdaS96S0100100_14.j1 < countDown.getEndTime() && startTime <= aLambdaS96S0100100_14.j1) {
            view.LJIJJ(countDown.getEndTime() - aLambdaS96S0100100_14.j1);
        } else {
            Function0<Unit> function0 = ((ECCustomizedElementView) aLambdaS96S0100100_14.l0).e;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS96S0100100_14 aLambdaS96S0100100_14, Object obj, Object obj2) throws JSONException {
        Object objCreateFailure;
        final String str;
        View view;
        HomePageDTO data = (HomePageDTO) obj;
        ECHybridNetworkVO vo = (ECHybridNetworkVO) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(vo, "vo");
        final ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS96S0100100_14.l0;
        final long j = aLambdaS96S0100100_14.j1;
        eCMallFeed.getClass();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = -1;
        try {
            objectRef.element = eCMallFeed.LJJII("", vo, "load_more", data);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm2", "randapgul1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBA c0nba = C0NBA.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load more success error is ");
            sb.append(thM1869exceptionOrNullimpl);
            ECMallLogUtil.LIZLLL(c0nba, StringBuilderCache.release(sb));
        }
        if (eCMallFeed.LJIILIIL() || eCMallFeed.LJIIJJI() != null || eCMallFeed.LJIILL()) {
            QmiHandler.removeCallbacks2(eCMallFeed.LJIIZILJ, eCMallFeed.LLIILII);
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C0NBA c0nba2 = C0NBA.LIZIZ;
        ECMallLogUtil.LIZLLL(c0nba2, "handle load more success end");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Integer num = (Integer) objectRef.element;
        if (num != null && num.intValue() == -1011) {
            str = "sid_not_match";
        } else {
            str = null;
        }
        int[] iArr = new int[2];
        C587290Mtw c587290Mtw = eCMallFeed.LJJJJZI;
        if (c587290Mtw != null && (view = c587290Mtw.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        final int i = iArr[1];
        if (((Boolean) eCMallFeed.LJJIII.getValue()).booleanValue()) {
            final long j2 = eCMallFeed.LJJJJZ;
            eCMallFeed.LJIIZILJ.post(new Runnable() { // from class: X.0Mrs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    eCMallFeed.LJJJJI(1, j, Long.valueOf(jCurrentTimeMillis), objectRef.element, str, i, Long.valueOf(j2));
                }
            });
        } else {
            eCMallFeed.LJJJJI(1, j, Long.valueOf(jCurrentTimeMillis), (Integer) objectRef.element, str, i, null);
        }
        C587290Mtw c587290Mtw2 = eCMallFeed.LJJJJZI;
        if (c587290Mtw2 != null) {
            c587290Mtw2.LIZ(!eCMallFeed.LJJJIL);
        }
        ECMallLogUtil.LIZLLL(c0nba2, "unlock gul fetch loading");
        eCMallFeed.LJIIZILJ.post(new Runnable() { // from class: X.0Mrt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECMallFeed eCMallFeed2 = eCMallFeed;
                eCMallFeed2.LLFFF = true;
                eCMallFeed2.LJJJZ();
            }
        });
        return Unit.INSTANCE;
    }
}
