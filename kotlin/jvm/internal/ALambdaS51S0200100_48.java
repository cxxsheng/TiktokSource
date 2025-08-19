package kotlin.jvm.internal;

import X.C1DRJ;
import X.C2248251CsO;
import X.C2259601DPn;
import X.C2259781DQf;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelperNew;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.music.aimusic.AIChooseMusicManager;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.ObservableEmitter;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS51S0200100_48 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S0200100_48 aLambdaS51S0200100_48, Object obj) {
        ((AIChooseMusicManager) aLambdaS51S0200100_48.l1).LJIJJ(aLambdaS51S0200100_48.j2, (ObservableEmitter) aLambdaS51S0200100_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS51S0200100_48 aLambdaS51S0200100_48, Object obj) {
        List<MusicBuzModel> listLJIJI = ((AIChooseMusicManager) aLambdaS51S0200100_48.l1).LJIJI();
        ((AIChooseMusicManager) aLambdaS51S0200100_48.l1).LIZIZ = new C1DRJ(listLJIJI, false, System.currentTimeMillis() - aLambdaS51S0200100_48.j2, 1);
        ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS51S0200100_48.l0;
        C1DRJ c1drj = ((AIChooseMusicManager) aLambdaS51S0200100_48.l1).LIZIZ;
        Intrinsics.checkNotNull(c1drj);
        observableEmitter.onNext(c1drj);
        AIChooseMusicManager aIChooseMusicManager = (AIChooseMusicManager) aLambdaS51S0200100_48.l1;
        PublishSubject<C1DRJ> publishSubject = aIChooseMusicManager.LJIIIIZZ;
        C1DRJ c1drj2 = aIChooseMusicManager.LIZIZ;
        Intrinsics.checkNotNull(c1drj2);
        publishSubject.onNext(c1drj2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS51S0200100_48 aLambdaS51S0200100_48, Object obj) {
        C2248251CsO it = (C2248251CsO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_postUnreadToMainTab 更新UI结束", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", Long.valueOf(aLambdaS51S0200100_48.j2)), TuplesKt.to("unreadMap", ((Map) aLambdaS51S0200100_48.l0).toString()), TuplesKt.to("showCount", Integer.valueOf(it.LIZ)), TuplesKt.to("degradeMap", it.LIZJ.toString()), TuplesKt.to("showMap", it.LIZIZ.toString())));
        ((MessageTabDotHelperNew) aLambdaS51S0200100_48.l1).LJI(it);
        ((MessageTabDotHelperNew) aLambdaS51S0200100_48.l1).g.updateUnreadOnShow(it.LIZ);
        int i = it.LIZ;
        ((MessageTabDotHelperNew) aLambdaS51S0200100_48.l1).n.invoke(Integer.valueOf(i));
        ((MessageTabDotHelperNew) aLambdaS51S0200100_48.l1).d = MapsKt__MapsKt.toMap((Map) aLambdaS51S0200100_48.l0);
        IMProxy.get().getMiscService().setUnReadNotification(i);
        FragmentActivity activity = ((MessageTabDotHelperNew) aLambdaS51S0200100_48.l1).a.getActivity();
        if (activity != null) {
            DySearchWidgetServiceImpl.LIZ().updateAppWidgetRedPoint(activity, i);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS51S0200100_48 aLambdaS51S0200100_48, Object obj) {
        int iIntValue;
        int i;
        List<MusicBuzModel> list;
        C2259781DQf c2259781DQf = (C2259781DQf) obj;
        if (c2259781DQf != null) {
            AIChooseMusicManager aIChooseMusicManager = (AIChooseMusicManager) aLambdaS51S0200100_48.l1;
            Integer num = c2259781DQf.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(num, "getCursor(...)");
            aIChooseMusicManager.LIZJ = num.intValue();
            List<MusicBuzModel> list2 = c2259781DQf.LIZ;
            Intrinsics.checkNotNullExpressionValue(list2, "getMusicList(...)");
            for (MusicBuzModel musicBuzModel : list2) {
                musicBuzModel.setLogPb(c2259781DQf.LIZJ);
                musicBuzModel.setComeFrom(1);
            }
            Integer num2 = c2259781DQf.LIZIZ;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 3;
            }
            List<MusicBuzModel> list3 = c2259781DQf.LIZ;
            Boolean bool = c2259781DQf.LJ;
            Intrinsics.checkNotNullExpressionValue(bool, "getHasMore(...)");
            boolean zBooleanValue = bool.booleanValue();
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS51S0200100_48.j2;
            if (iIntValue == 2) {
                i = 2;
            } else {
                i = 3;
            }
            int i2 = 2;
            C1DRJ c1drj = new C1DRJ(list3, zBooleanValue, jCurrentTimeMillis, i);
            ArrayList arrayList = new ArrayList();
            C1DRJ c1drj2 = ((AIChooseMusicManager) aLambdaS51S0200100_48.l1).LIZIZ;
            if (c1drj2 != null && (list = c1drj2.LIZ) != null) {
                arrayList.addAll(list);
            }
            List<MusicBuzModel> list4 = c2259781DQf.LIZ;
            Intrinsics.checkNotNullExpressionValue(list4, "getMusicList(...)");
            arrayList.addAll(list4);
            AIChooseMusicManager aIChooseMusicManager2 = (AIChooseMusicManager) aLambdaS51S0200100_48.l1;
            Boolean bool2 = c2259781DQf.LJ;
            Intrinsics.checkNotNullExpressionValue(bool2, "getHasMore(...)");
            boolean zBooleanValue2 = bool2.booleanValue();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - aLambdaS51S0200100_48.j2;
            C1DRJ c1drj3 = ((AIChooseMusicManager) aLambdaS51S0200100_48.l1).LIZIZ;
            if (c1drj3 != null) {
                i2 = c1drj3.LIZLLL;
            } else if (iIntValue != 2) {
                i2 = 3;
            }
            aIChooseMusicManager2.LIZIZ = new C1DRJ(arrayList, zBooleanValue2, jCurrentTimeMillis2, i2);
            C2259601DPn.LIZIZ(Integer.valueOf((int) jCurrentTimeMillis), 0);
            ((ObservableEmitter) aLambdaS51S0200100_48.l0).onNext(c1drj);
            ((AIChooseMusicManager) aLambdaS51S0200100_48.l1).LJIIIIZZ.onNext(c1drj);
        }
        ((AIChooseMusicManager) aLambdaS51S0200100_48.l1).LJIILL(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS51S0200100_48) (LINE:67239939) kotlin.jvm.internal.ALambdaS51S0200100_48.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS51S0200100_48) (LINE:67239941) kotlin.jvm.internal.ALambdaS51S0200100_48.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS51S0200100_48, kotlin.jvm.internal.Lambda] */
    public ALambdaS51S0200100_48(long j, long j2, Map<Integer, Integer> map, MessageTabDotHelperNew messageTabDotHelperNew) {
        long j3;
        Object obj;
        lambda.$t = messageTabDotHelperNew;
        lambda.j2 = j3;
        lambda.l0 = obj;
        lambda.l1 = map;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS51S0200100_48) (LINE:67305472) kotlin.jvm.internal.ALambdaS51S0200100_48.$t int, block:B:2:0x0000 */
    public ALambdaS51S0200100_48(AIChooseMusicManager aIChooseMusicManager, AIChooseMusicManager aIChooseMusicManager2, ObservableEmitter<C1DRJ> observableEmitter, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = aIChooseMusicManager;
        this.l0 = aIChooseMusicManager2;
        this.j2 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS51S0200100_48) (LINE:67371015) kotlin.jvm.internal.ALambdaS51S0200100_48.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS51S0200100_48(AIChooseMusicManager aIChooseMusicManager, AIChooseMusicManager aIChooseMusicManager2, long j, ObservableEmitter<C1DRJ> observableEmitter) {
        Object obj;
        super(1);
        this.$t = observableEmitter;
        this.l1 = aIChooseMusicManager;
        this.j2 = aIChooseMusicManager2;
        this.l0 = obj;
    }
}
