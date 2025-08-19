package kotlin.jvm.internal;

import X.C1576990r1y;
import X.C1581080r8Z;
import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS0S1310200_32 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public long j6;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1310200_32 aLambdaS0S1310200_32, Object obj) {
        String str;
        Object next;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("entrance_type", TextUtils.join("|", (List) aLambdaS0S1310200_32.l3));
        if (aLambdaS0S1310200_32.z4) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        sendEvent.put("is_memory", str);
        String str2 = aLambdaS0S1310200_32.s0;
        if (str2 == null) {
            str2 = "";
        }
        sendEvent.put("detail_message", str2);
        sendEvent.put("open_report_duration", String.valueOf(System.currentTimeMillis() - aLambdaS0S1310200_32.j5));
        sendEvent.put(MiPushMessage.KEY_CONTENT, TextUtils.join("|", (List) aLambdaS0S1310200_32.l2));
        sendEvent.put("show_duration", String.valueOf(System.currentTimeMillis() - aLambdaS0S1310200_32.j6));
        Iterator it = ((List) aLambdaS0S1310200_32.l1).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1581080r8Z) next).LIZ == 3) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1581080r8Z c1581080r8Z = (C1581080r8Z) next;
        if (c1581080r8Z != null) {
            try {
                String str3 = c1581080r8Z.LIZLLL.get("fusion_emoji_list");
                if (str3 != null) {
                    C1576990r1y.LIZ.getClass();
                    Pair pairLIZJ = C1576990r1y.LIZJ(str3);
                    sendEvent.put("fusion", pairLIZJ.getFirst());
                    sendEvent.put("original_emoji_list", pairLIZJ.getSecond());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.inp.wordassociation.ut.WordAssociationAppLogger$sendAssociationEntranceDismissEvent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "FusionEmoji,fun sendAssociationEntranceDismissEvent occurs error");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1310200_32 aLambdaS0S1310200_32, Object obj) {
        String str;
        String str2;
        Object next;
        String str3;
        String str4;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        List list = (List) aLambdaS0S1310200_32.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            Map<String, String> map = ((C1581080r8Z) it.next()).LIZLLL;
            if (map != null && (str4 = map.get("emoji_id")) != null) {
                str = str4;
            }
            arrayList.add(str);
        }
        sendEvent.put("emoji_id", TextUtils.join("|", arrayList));
        sendEvent.put("entrance_type", TextUtils.join("|", (List) aLambdaS0S1310200_32.l3));
        if (aLambdaS0S1310200_32.z4) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        sendEvent.put("is_memory", str2);
        String str5 = aLambdaS0S1310200_32.s0;
        if (str5 != null) {
            str = str5;
        }
        sendEvent.put("detail_message", str);
        sendEvent.put("open_report_duration", String.valueOf(System.currentTimeMillis() - aLambdaS0S1310200_32.j6));
        sendEvent.put(MiPushMessage.KEY_CONTENT, TextUtils.join("|", (List) aLambdaS0S1310200_32.l2));
        long j = aLambdaS0S1310200_32.j5;
        if (j > 0) {
            sendEvent.put("delay_duration", String.valueOf(j));
        }
        Iterator it2 = ((List) aLambdaS0S1310200_32.l1).iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((C1581080r8Z) next).LIZ == 3) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1581080r8Z c1581080r8Z = (C1581080r8Z) next;
        if (c1581080r8Z != null && (str3 = c1581080r8Z.LIZLLL.get("fusion_emoji_list")) != null) {
            try {
                C1576990r1y.LIZ.getClass();
                Pair pairLIZJ = C1576990r1y.LIZJ(str3);
                sendEvent.put("fusion", pairLIZJ.getFirst());
                sendEvent.put("original_emoji_list", pairLIZJ.getSecond());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.inp.wordassociation.ut.WordAssociationAppLogger$sendAssociationEntranceShowEvent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "FusionEmoji,fun sendAssociationEntranceShowEvent occurs error");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0000: IPUT (r12 I:int), (r2 I:kotlin.jvm.internal.ALambdaS0S1310200_32) (LINE:134414336) kotlin.jvm.internal.ALambdaS0S1310200_32.$t int, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x000d: IPUT (r9 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S1310200_32) (LINE:134414349) kotlin.jvm.internal.ALambdaS0S1310200_32.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S1310200_32(List list, List<? extends C1581080r8Z> list2, List<String> list3, boolean z, String str, long j, List<String> list4, long j2) {
        int i;
        Object obj;
        super(1);
        this.$t = i;
        this.l1 = list;
        this.l3 = list2;
        this.z4 = list3;
        this.s0 = z;
        this.j6 = str;
        this.l2 = obj;
        this.j5 = list4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x000f: IPUT (r11 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S1310200_32) (LINE:134479887) kotlin.jvm.internal.ALambdaS0S1310200_32.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S1310200_32) (LINE:134479883) kotlin.jvm.internal.ALambdaS0S1310200_32.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S1310200_32(List list, List<String> list2, boolean z, String str, long j, List<String> list3, long j2, List<? extends C1581080r8Z> list4) {
        Object obj;
        Object obj2;
        super(1);
        this.$t = list4;
        this.l3 = list;
        this.z4 = list2;
        this.s0 = z;
        this.j5 = str;
        this.l2 = obj;
        this.j6 = list3;
        this.l1 = obj2;
    }
}
