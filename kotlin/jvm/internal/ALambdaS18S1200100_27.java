package kotlin.jvm.internal;

import X.C1242880iL5;
import X.C1249490iVk;
import X.C1296300jjF;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.log.TMLogCollector;
import com.bytedance.timon.log.TMLogCollectorWrapper;
import com.bytedance.timon.log.codec_v2.PageTrace;
import com.bytedance.timon.log.codec_v2.TagPacket;
import com.bytedance.timonbase.scene.PageDataManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class ALambdaS18S1200100_27 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S1200100_27 aLambdaS18S1200100_27) {
        super/*com.bytedance.timon.log.TMLogCollector*/.LJ(aLambdaS18S1200100_27.s0, (PageTrace.Lifecycle) aLambdaS18S1200100_27.l1, aLambdaS18S1200100_27.j3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S1200100_27 aLambdaS18S1200100_27) throws JSONException {
        C1249490iVk c1249490iVk = ((TMLogCollector) aLambdaS18S1200100_27.l2).LJIILIIL;
        if (c1249490iVk != null) {
            C1296300jjF c1296300jjF = TagPacket.LIZ;
            c1249490iVk.LIZ(new PageTrace((int) (aLambdaS18S1200100_27.j3 - ((Number) TagPacket.LIZIZ.getValue()).longValue()), aLambdaS18S1200100_27.s0, (PageTrace.Lifecycle) aLambdaS18S1200100_27.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S1200100_27 aLambdaS18S1200100_27) {
        C1242880iL5 c1242880iL5;
        PageDataManager pageDataManager = (PageDataManager) aLambdaS18S1200100_27.l2;
        synchronized (pageDataManager) {
            if (pageDataManager.LIZ.size() < 200 || (c1242880iL5 = pageDataManager.LIZ.poll()) == null) {
                c1242880iL5 = new C1242880iL5("", "", 0L, new LinkedHashMap());
            }
            pageDataManager.LIZ.add(c1242880iL5);
        }
        c1242880iL5.LJ();
        String name = ((Activity) aLambdaS18S1200100_27.l1).getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "activity.javaClass.name");
        c1242880iL5.LIZLLL(name);
        c1242880iL5.LJFF(aLambdaS18S1200100_27.j3);
        c1242880iL5.LIZ().put("status", aLambdaS18S1200100_27.s0);
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.areEqual(aLambdaS18S1200100_27.s0, "onResumed")) {
            Activity activity = (Activity) aLambdaS18S1200100_27.l1;
            if (activity instanceof FragmentActivity) {
                try {
                    FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                    Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "activity.supportFragmentManager");
                    List<Fragment> fragments = supportFragmentManager.getFragments();
                    Intrinsics.checkExpressionValueIsNotNull(fragments, "activity.supportFragmentManager.fragments");
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : fragments) {
                        Fragment it = (Fragment) obj;
                        Intrinsics.checkExpressionValueIsNotNull(it, "it");
                        if (!it.isDetached() && it.isResumed()) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        String name2 = ((Fragment) it2.next()).getClass().getName();
                        Intrinsics.checkExpressionValueIsNotNull(name2, "it.javaClass.name");
                        arrayList.add(name2);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.timonbase.sce.PageDataManager$recordPageInfo$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            c1242880iL5.LIZ().put("fragments", arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1200100_27(TMLogCollector tMLogCollector, long j, String str, PageTrace.Lifecycle lifecycle, int i) {
        super(0);
        this.$t = i;
        this.l2 = tMLogCollector;
        this.j3 = j;
        this.s0 = str;
        this.l1 = lifecycle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1200100_27(PageDataManager pageDataManager, Activity activity, long j, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = pageDataManager;
        this.l1 = activity;
        this.j3 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1200100_27(TMLogCollectorWrapper tMLogCollectorWrapper, String str, PageTrace.Lifecycle lifecycle, long j, int i) {
        super(0);
        this.$t = i;
        this.l2 = tMLogCollectorWrapper;
        this.s0 = str;
        this.l1 = lifecycle;
        this.j3 = j;
    }
}
