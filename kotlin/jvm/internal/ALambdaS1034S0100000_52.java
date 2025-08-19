package kotlin.jvm.internal;

import X.C0U2L;
import X.C1ITS;
import X.C2385751IKs;
import X.C2385811IKy;
import X.C500150Jcg;
import X.C705910Rfm;
import android.graphics.Bitmap;
import android.util.Size;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.RealMonitor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes49.dex */
public class ALambdaS1034S0100000_52 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1034S0100000_52(RealMonitor realMonitor, int i) {
        super(3);
        this.$t = i;
        this.l0 = realMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1034S0100000_52(C1ITS c1its, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1its;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1034S0100000_52(Ref.BooleanRef booleanRef, int i) {
        super(3);
        this.$t = i;
        this.l0 = booleanRef;
    }

    public final void invoke$0(WaveNode startNode, Set<WaveNode> traveled, LinkedList<WaveNode> stack) {
        Intrinsics.checkNotNullParameter(startNode, "startNode");
        Intrinsics.checkNotNullParameter(traveled, "traveled");
        Intrinsics.checkNotNullParameter(stack, "stack");
        if (((Ref.BooleanRef) this.l0).element) {
            return;
        }
        if (stack.contains(startNode)) {
            ((Ref.BooleanRef) this.l0).element = true;
            return;
        }
        if (!traveled.contains(startNode)) {
            traveled.add(startNode);
            stack.add(startNode);
            Iterator<WaveNode> it = startNode.LIZ.LIZIZ.iterator();
            while (it.hasNext()) {
                invoke$0(it.next(), traveled, stack);
            }
            stack.removeLast();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1034S0100000_52 aLambdaS1034S0100000_52, Object obj, Object obj2, Object obj3) {
        aLambdaS1034S0100000_52.invoke$0((WaveNode) obj, (Set) obj2, (LinkedList) obj3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1034S0100000_52 aLambdaS1034S0100000_52, Object obj, Object obj2, Object obj3) {
        String path = (String) obj;
        Bitmap bitmap = (Bitmap) obj3;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter((Size) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        C1ITS c1its = (C1ITS) aLambdaS1034S0100000_52.l0;
        c1its.getClass();
        c1its.LJIILIIL = path;
        C1ITS c1its2 = (C1ITS) aLambdaS1034S0100000_52.l0;
        c1its2.LJIILJJIL = bitmap;
        C0U2L.LJ(C0U2L.LIZ(c1its2.LJIILIIL, c1its2.LJFF.LIZIZ), ((C1ITS) aLambdaS1034S0100000_52.l0).LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1034S0100000_52 aLambdaS1034S0100000_52, Object obj, Object obj2, Object obj3) {
        String interactionName = (String) obj;
        C2385751IKs interactionInfo = (C2385751IKs) obj2;
        C2385811IKy pathConfig = (C2385811IKy) obj3;
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(interactionInfo, "interactionInfo");
        Intrinsics.checkNotNullParameter(pathConfig, "pathConfig");
        Object obj4 = ((LinkedHashMap) ((RealMonitor) aLambdaS1034S0100000_52.l0).LIZIZ).get(interactionName);
        Intrinsics.checkNotNull(obj4);
        Map<String, Boolean> map = ((C500150Jcg) obj4).LIZ;
        Boolean bool = map.get(pathConfig.LIZ);
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool, bool2)) {
            List<C705910Rfm> list = interactionInfo.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ipm_is_cold_start_");
            sb.append(pathConfig.LIZ);
            list.add(new C705910Rfm(StringBuilderCache.release(sb), "0"));
        } else {
            List<C705910Rfm> list2 = interactionInfo.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ipm_is_cold_start_");
            sb2.append(pathConfig.LIZ);
            list2.add(new C705910Rfm(StringBuilderCache.release(sb2), ProfileManager.VERSION));
            map.put(pathConfig.LIZ, bool2);
        }
        return Unit.INSTANCE;
    }
}
