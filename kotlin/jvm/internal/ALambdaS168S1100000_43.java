package kotlin.jvm.internal;

import X.C12M5;
import X.C17Y2;
import X.C17Y6;
import X.C20951116ry;
import X.C21089117Xy;
import X.C2522409nn;
import X.C641940Ozt;
import X.InterfaceC21048517Ii;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import com.bytedance.android.live.anchorlink.utils.MultiChannelOptManager;
import com.bytedance.android.live.profit.scoreboard.ScoreboardApiClient;
import com.bytedance.android.live.profit.scoreboard.dto.CounterInfo;
import com.bytedance.android.live.profit.scoreboard.dto.CounterPlayer;
import com.bytedance.android.live.profit.scoreboard.dto.GetCounterInfoResponse;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS168S1100000_43 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS168S1100000_43 aLambdaS168S1100000_43, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        InterfaceC21118217dp<GiftSearchDataStore, String> interfaceC21118217dpLJIIJ = ((GiftSearchDataStore) aLambdaS168S1100000_43.l1).LJIIJ();
        String str = aLambdaS168S1100000_43.s0;
        if (str == null) {
            str = "";
        }
        mutateExternal.LIZ(interfaceC21118217dpLJIIJ, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS168S1100000_43 aLambdaS168S1100000_43, Object obj) {
        Integer numValueOf;
        Integer num;
        Integer num2;
        C20951116ry c20951116ryLJJIFFI;
        List<C641940Ozt> listLJJ;
        InterfaceC21048517Ii interfaceC21048517Ii = ((MultiChannelOptManager) aLambdaS168S1100000_43.l1).LIZ;
        Integer numValueOf2 = null;
        if (interfaceC21048517Ii != null && (listLJJ = interfaceC21048517Ii.LJJ()) != null) {
            numValueOf = Integer.valueOf(listLJJ.size());
        } else {
            numValueOf = null;
        }
        InterfaceC21048517Ii interfaceC21048517Ii2 = ((MultiChannelOptManager) aLambdaS168S1100000_43.l1).LIZ;
        if (interfaceC21048517Ii2 != null && (c20951116ryLJJIFFI = interfaceC21048517Ii2.LJJIFFI()) != null) {
            numValueOf2 = Integer.valueOf(c20951116ryLJJIFFI.LIZLLL());
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2) && (((num = ((MultiChannelOptManager) aLambdaS168S1100000_43.l1).LIZIZ) != null && num.intValue() == 2) || ((num2 = ((MultiChannelOptManager) aLambdaS168S1100000_43.l1).LIZIZ) != null && num2.intValue() == 3))) {
            MultiChannelOptManager multiChannelOptManager = (MultiChannelOptManager) aLambdaS168S1100000_43.l1;
            multiChannelOptManager.LIZ(multiChannelOptManager.LIZLLL, aLambdaS168S1100000_43.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS168S1100000_43 aLambdaS168S1100000_43, Object obj) {
        Object next;
        String openId;
        boolean z;
        long roomId;
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ScoreboardApiClient scoreboardApiClient = (ScoreboardApiClient) aLambdaS168S1100000_43.l1;
        CounterInfo counterInfo = ((GetCounterInfoResponse) it.LIZJ).getCounterInfo();
        Intrinsics.checkNotNull(counterInfo);
        String str = aLambdaS168S1100000_43.s0;
        long id = ((ScoreboardApiClient) aLambdaS168S1100000_43.l1).a.k6().getId();
        scoreboardApiClient.getClass();
        Iterator<T> it2 = counterInfo.getPlayers().iterator();
        do {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
        } while (!((CounterPlayer) next).getCreator());
        CounterPlayer counterPlayer = (CounterPlayer) next;
        long counterId = counterInfo.getCounterId();
        if (counterPlayer == null || (openId = counterPlayer.getOpenId()) == null) {
            openId = "";
        }
        if (counterPlayer != null && counterPlayer.getRoomId() == id) {
            z = true;
        } else {
            z = false;
        }
        C17Y2 c17y2 = new C17Y2(str, counterId, null, openId, new C17Y6(z, 0L, 0L));
        long startTime = counterInfo.getStartTime();
        long updateTime = counterInfo.getUpdateTime();
        long expectFinishTime = counterInfo.getExpectFinishTime();
        List<CounterPlayer> players = counterInfo.getPlayers();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(players, 10));
        for (CounterPlayer counterPlayer2 : players) {
            arrayList.add(new C2522409nn(counterPlayer2.getRoomId(), counterPlayer2.getPoints()));
        }
        if (counterPlayer != null) {
            roomId = counterPlayer.getRoomId();
        } else {
            roomId = 0;
        }
        return new C21089117Xy(c17y2, startTime, updateTime, expectFinishTime, arrayList, roomId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S1100000_43(ScoreboardApiClient scoreboardApiClient, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = scoreboardApiClient;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S1100000_43(MultiChannelOptManager multiChannelOptManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiChannelOptManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S1100000_43(GiftSearchDataStore giftSearchDataStore, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = giftSearchDataStore;
        this.s0 = str;
    }
}
