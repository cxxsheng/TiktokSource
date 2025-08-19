package kotlin.jvm.internal;

import O.O;
import X.C1868270ybm;
import Y.AComparatorS796S0100000_12;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.als.recommend.AlbumRecommendLogicComponent;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic$Companion$dataContext$1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS19S1210000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S1210000_12 aLambdaS19S1210000_12) {
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BaseSessionListLogic_addHiddenPageChangedListener", MapsKt__MapsKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(((BaseSessionListLogic$Companion$dataContext$1) aLambdaS19S1210000_12.l2).hashCode())), TuplesKt.to("id", aLambdaS19S1210000_12.s0)));
        ((Function1) aLambdaS19S1210000_12.l1).invoke(Boolean.valueOf(aLambdaS19S1210000_12.z3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S1210000_12 aLambdaS19S1210000_12) {
        ArrayList arrayList;
        try {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(((AlbumRecommendLogicComponent) aLambdaS19S1210000_12.l2).u0((List) aLambdaS19S1210000_12.l1), new AComparatorS796S0100000_12(AFLambdaS425S0000000_12.get$arr$(5), 0));
            ChooseMediaViewModel chooseMediaViewModelT0 = ((AlbumRecommendLogicComponent) aLambdaS19S1210000_12.l2).t0();
            if (((AlbumRecommendLogicComponent) aLambdaS19S1210000_12.l2).l) {
                arrayList = new ArrayList(listSortedWith);
            } else {
                arrayList = new ArrayList();
            }
            chooseMediaViewModelT0.Kl1(aLambdaS19S1210000_12.s0, aLambdaS19S1210000_12.z3, arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.als.rec2.AlbumRecommendLogicComponent$updateRecommendMediaModel$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1868270ybm.LIZJ.LJFF("AlbumRecommendApi", O.C("search error: ", Log.getStackTraceString(e)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S1210000_12(AlbumRecommendLogicComponent albumRecommendLogicComponent, AlbumRecommendLogicComponent albumRecommendLogicComponent2, List<MyMediaModel> list, boolean z, String str) {
        super(0);
        this.$t = str;
        this.l2 = albumRecommendLogicComponent;
        this.l1 = albumRecommendLogicComponent2;
        this.z3 = list;
        this.s0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S1210000_12(BaseSessionListLogic$Companion$dataContext$1 baseSessionListLogic$Companion$dataContext$1, BaseSessionListLogic$Companion$dataContext$1 baseSessionListLogic$Companion$dataContext$12, String str, Function1<? super Boolean, Unit> function1, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l2 = baseSessionListLogic$Companion$dataContext$1;
        this.s0 = baseSessionListLogic$Companion$dataContext$12;
        this.l1 = str;
        this.z3 = function1;
    }
}
