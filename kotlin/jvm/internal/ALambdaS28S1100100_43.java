package kotlin.jvm.internal;

import X.C17XG;
import X.C17XJ;
import X.C21087417Xh;
import X.C21223317um;
import X.InterfaceC1474810oNA;
import X.InterfaceC21087517Xi;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.profit.fansclub.FansClubRepository;
import com.bytedance.android.live.profit.scoreboard.EventName;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS28S1100100_43 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S1100100_43 aLambdaS28S1100100_43, Object obj) {
        InterfaceC21087517Xi interfaceC21087517Xi = (InterfaceC21087517Xi) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscription event: ");
        sb.append(aLambdaS28S1100100_43.s0);
        sb.append(' ');
        sb.append(aLambdaS28S1100100_43.j2);
        sb.append(" start");
        C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
        InterfaceC1474810oNA interfaceC1474810oNA = (InterfaceC1474810oNA) aLambdaS28S1100100_43.l1;
        EventName eventName = EventName.ON_ROUND_MESSAGE_START;
        Intrinsics.checkNotNull(interfaceC21087517Xi);
        interfaceC1474810oNA.onEvent(eventName, C21087417Xh.LIZIZ(interfaceC21087517Xi));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S1100100_43 aLambdaS28S1100100_43, Object obj) {
        PropertyOwner<C17XG> propertyOwner = ((FansClubRepository) aLambdaS28S1100100_43.l1).l;
        C17XG c17xg = new C17XG();
        String str = aLambdaS28S1100100_43.s0;
        long j = aLambdaS28S1100100_43.j2;
        C17XJ c17xj = new C17XJ();
        c17xj.LIZIZ = 0;
        c17xj.LIZJ = false;
        c17xj.LIZ = 0;
        c17xg.LIZ = c17xj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_lynx_ecommerce_fans_club%2Fentrance%2Ftemplate.js&load_taro=0&type=popup&height_percent=100&width_percent=100&open_animate=1&show_dim=0&top_level=1&author_id=");
        sb.append(str);
        sb.append("&room_id=");
        sb.append(j);
        sb.append("&scene=1");
        c17xg.LIZIZ = StringBuilderCache.release(sb);
        propertyOwner.LIZJ(c17xg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S1100100_43 aLambdaS28S1100100_43, Object obj) {
        InterfaceC21087517Xi interfaceC21087517Xi = (InterfaceC21087517Xi) obj;
        if (interfaceC21087517Xi.isFinished()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscription event: ");
            sb.append(aLambdaS28S1100100_43.s0);
            sb.append(' ');
            sb.append(aLambdaS28S1100100_43.j2);
            sb.append(" finish");
            C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
            InterfaceC1474810oNA interfaceC1474810oNA = (InterfaceC1474810oNA) aLambdaS28S1100100_43.l1;
            EventName eventName = EventName.ON_ROUND_MESSAGE_FINISH;
            Intrinsics.checkNotNull(interfaceC21087517Xi);
            interfaceC1474810oNA.onEvent(eventName, C21087417Xh.LIZIZ(interfaceC21087517Xi));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("subscription event: ");
            sb2.append(aLambdaS28S1100100_43.s0);
            sb2.append(' ');
            sb2.append(aLambdaS28S1100100_43.j2);
            sb2.append(" change");
            C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb2));
            InterfaceC1474810oNA interfaceC1474810oNA2 = (InterfaceC1474810oNA) aLambdaS28S1100100_43.l1;
            EventName eventName2 = EventName.ON_ROUND_MESSAGE_SCORE_CHANGE;
            Intrinsics.checkNotNull(interfaceC21087517Xi);
            interfaceC1474810oNA2.onEvent(eventName2, C21087417Xh.LIZIZ(interfaceC21087517Xi));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1100100_43(FansClubRepository fansClubRepository, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = fansClubRepository;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1100100_43(String str, long j, InterfaceC1474810oNA interfaceC1474810oNA, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = interfaceC1474810oNA;
    }
}
