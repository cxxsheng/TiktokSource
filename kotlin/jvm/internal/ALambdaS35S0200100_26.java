package kotlin.jvm.internal;

import X.AbstractC1193640h3f;
import X.C0ZCK;
import X.C1193520h3T;
import X.C1193590h3a;
import X.C1193600h3b;
import X.C407360FrP;
import X.C898070Z4w;
import X.C898510Z6o;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTab;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTabManager;
import com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabPageController;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPPSearchVideoSnapshotModule;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ALambdaS35S0200100_26 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0200100_26 aLambdaS35S0200100_26, Object obj) {
        NextLiveData<Boolean> nextLiveData;
        AbstractC1193640h3f it = (AbstractC1193640h3f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1193520h3T c1193520h3T = ((HotSpotDynamicTabManager) aLambdaS35S0200100_26.l1).LIZIZ;
        if (c1193520h3T != null && (nextLiveData = c1193520h3T.c) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        C0ZCK c0zck = ((HotSpotDynamicTabManager) aLambdaS35S0200100_26.l1).LJII.LIZJ;
        if (c0zck != null) {
            c0zck.LLJJIJI();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0200100_26.j2;
        if (it instanceof C1193590h3a) {
            C1193590h3a c1193590h3a = (C1193590h3a) it;
            ((HotSpotDynamicTabManager) aLambdaS35S0200100_26.l1).LJFF(c1193590h3a.LIZ);
            HotSpotDynamicTabPageController hotSpotDynamicTabPageController = ((HotSpotDynamicTabManager) aLambdaS35S0200100_26.l1).LJII;
            C898510Z6o model = c1193590h3a.LIZ;
            hotSpotDynamicTabPageController.getClass();
            Intrinsics.checkNotNullParameter(model, "model");
            C0ZCK c0zck2 = hotSpotDynamicTabPageController.LIZJ;
            if (c0zck2 != null) {
                c0zck2.LLLZI(C898070Z4w.LJI(model));
            }
            ((HotSpotDynamicTabManager) aLambdaS35S0200100_26.l1).LJ((HotSpotDynamicTab) aLambdaS35S0200100_26.l0);
            ((HotSpotDynamicTabManager) aLambdaS35S0200100_26.l1).LJII.LIZLLL();
            HotSpotDynamicTabManager hotSpotDynamicTabManager = (HotSpotDynamicTabManager) aLambdaS35S0200100_26.l1;
            hotSpotDynamicTabManager.LJII((HotSpotDynamicTab) aLambdaS35S0200100_26.l0, hotSpotDynamicTabManager.LIZ(c1193590h3a.LIZ), null);
            HotSpotDynamicTabManager hotSpotDynamicTabManager2 = (HotSpotDynamicTabManager) aLambdaS35S0200100_26.l1;
            HotSpotDynamicTabManager.LIZJ(hotSpotDynamicTabManager2, c1193590h3a.LIZIZ, hotSpotDynamicTabManager2.LJFF, (HotSpotDynamicTab) aLambdaS35S0200100_26.l0, 3, jCurrentTimeMillis, null, 32);
        }
        if (it instanceof C1193600h3b) {
            ((HotSpotDynamicTabManager) aLambdaS35S0200100_26.l1).LJI();
            HotSpotDynamicTabManager hotSpotDynamicTabManager3 = (HotSpotDynamicTabManager) aLambdaS35S0200100_26.l1;
            C1193600h3b c1193600h3b = (C1193600h3b) it;
            HotSpotDynamicTabManager.LIZJ(hotSpotDynamicTabManager3, c1193600h3b.LIZ, hotSpotDynamicTabManager3.LJFF, (HotSpotDynamicTab) aLambdaS35S0200100_26.l0, 3, 0L, c1193600h3b.LIZIZ, 16);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0200100_26 aLambdaS35S0200100_26, Object obj) {
        String aid;
        String authorUid;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Context context = (Context) ((Ref.ObjectRef) aLambdaS35S0200100_26.l0).element;
        Aweme aweme = ((LPPSearchVideoSnapshotModule) aLambdaS35S0200100_26.l1).getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = ((LPPSearchVideoSnapshotModule) aLambdaS35S0200100_26.l1).getAweme();
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        String str = ((LPPSearchVideoSnapshotModule) aLambdaS35S0200100_26.l1).LJIL().b;
        String strLIZ = C407360FrP.LIZ(((LPPSearchVideoSnapshotModule) aLambdaS35S0200100_26.l1).getAweme());
        LPPSearchVideoSnapshotModule lPPSearchVideoSnapshotModule = (LPPSearchVideoSnapshotModule) aLambdaS35S0200100_26.l1;
        SearchVTagInfo searchVTagInfo = lPPSearchVideoSnapshotModule.p;
        Integer num = lPPSearchVideoSnapshotModule.h;
        String str2 = lPPSearchVideoSnapshotModule.r;
        execute.LLLLLJLJLL(context, new VisualSearchParams(str, "video_visual_longpress", null, "video_visual_longpress", null, aid, authorUid, "result", 0, Float.valueOf(-1.0f), null, null, 1, 1, Boolean.FALSE, searchVTagInfo, "video_visual_longpress", num, Long.valueOf(aLambdaS35S0200100_26.j2), null, null, strLIZ, Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, str2, null, null, null, null, null, null, 0, null, null), ((LPPSearchVideoSnapshotModule) aLambdaS35S0200100_26.l1).g);
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0200100_26(HotSpotDynamicTabManager hotSpotDynamicTabManager, long j, HotSpotDynamicTab hotSpotDynamicTab, int i) {
        super(1);
        this.$t = i;
        this.l1 = hotSpotDynamicTabManager;
        this.j2 = j;
        this.l0 = hotSpotDynamicTab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS35S0200100_26) (LINE:67305472) kotlin.jvm.internal.ALambdaS35S0200100_26.$t int, block:B:2:0x0000 */
    public ALambdaS35S0200100_26(Ref.ObjectRef objectRef, Ref.ObjectRef<FragmentActivity> objectRef2, LPPSearchVideoSnapshotModule lPPSearchVideoSnapshotModule, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = objectRef;
        this.l1 = objectRef2;
        this.j2 = lPPSearchVideoSnapshotModule;
    }
}
