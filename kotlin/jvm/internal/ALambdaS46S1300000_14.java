package kotlin.jvm.internal;

import X.C0OJA;
import X.C587130Mtg;
import X.C587240Mtr;
import X.C622090OLk;
import X.C622230OLy;
import android.view.View;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.IronListHeaderInfoLayout;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Job;

/* loaded from: classes7.dex */
public class ALambdaS46S1300000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S1300000_14 aLambdaS46S1300000_14, Object obj) {
        IECHostRouterManager iECHostRouterManager;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IronListHeaderInfoLayout ironListHeaderInfoLayout = (IronListHeaderInfoLayout) aLambdaS46S1300000_14.l3;
        String str = aLambdaS46S1300000_14.s0;
        C622090OLk c622090OLk = (C622090OLk) aLambdaS46S1300000_14.l2;
        C0OJA c0oja = (C0OJA) aLambdaS46S1300000_14.l1;
        String str2 = c0oja.LIZJ;
        Map<String, String> map = c0oja.LIZLLL;
        ironListHeaderInfoLayout.getClass();
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null && (iECHostRouterManager = iECHostService.getIECHostRouterManager()) != null) {
            iECHostRouterManager.openSchema(ironListHeaderInfoLayout.getContext(), str);
        }
        if (c622090OLk != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("click");
            C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), c622090OLk);
            c622230OLy.LIZLLL(map);
            c622230OLy.LJII("a1.b0715.c9204.d975243");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S1300000_14 aLambdaS46S1300000_14, Object obj) {
        Object completed;
        C587130Mtg c587130Mtg;
        Throwable th = (Throwable) obj;
        if (th == null && ((Job) aLambdaS46S1300000_14.l2).isCompleted()) {
            try {
                C587240Mtr c587240MtrLJIILJJIL = ((ECMallFavoriteSectionHelper) aLambdaS46S1300000_14.l3).LJIILJJIL();
                String requestKey = aLambdaS46S1300000_14.s0;
                c587240MtrLJIILJJIL.getClass();
                Intrinsics.checkNotNullParameter(requestKey, "requestKey");
                CompletableDeferred<Object> completableDeferred = c587240MtrLJIILJJIL.LIZ.get(requestKey);
                if (completableDeferred == null || (completed = completableDeferred.getCompleted()) == null) {
                    completed = null;
                }
                c587130Mtg = (C587130Mtg) completed;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.ECMallFavoriteSectionHelper$innerRequestFavoriteFeed$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (c587130Mtg == null) {
                Function1 function1 = (Function1) aLambdaS46S1300000_14.l1;
                if (function1 != null) {
                    function1.invoke(new C587130Mtg(false, "favorite_feed", null, aLambdaS46S1300000_14.s0, null, new Throwable("")));
                }
            } else {
                Function1 function12 = (Function1) aLambdaS46S1300000_14.l1;
                if (function12 != null) {
                    function12.invoke(c587130Mtg);
                }
            }
        } else {
            Function1 function13 = (Function1) aLambdaS46S1300000_14.l1;
            if (function13 != null) {
                function13.invoke(new C587130Mtg(false, "favorite_feed", null, aLambdaS46S1300000_14.s0, null, th));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S1300000_14(IronListHeaderInfoLayout ironListHeaderInfoLayout, String str, C622090OLk c622090OLk, C0OJA c0oja, int i) {
        super(1);
        this.$t = i;
        this.l3 = ironListHeaderInfoLayout;
        this.s0 = str;
        this.l2 = c622090OLk;
        this.l1 = c0oja;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S1300000_14(Job job, Job job2, ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper, String str, Function1<? super C587130Mtg, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = job;
        this.l3 = job2;
        this.s0 = eCMallFavoriteSectionHelper;
        this.l1 = str;
    }
}
