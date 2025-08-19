package com.ss.android.ugc.aweme.watchlater.vm.dataflow;

import X.AbstractC564900Lyv;
import X.AbstractC564910Lyw;
import X.C034B;
import X.C564810Lym;
import X.C564830Lyo;
import X.C564890Lyu;
import X.C565030Lz8;
import X.C565040Lz9;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.DiversionInfo;
import com.ss.android.ugc.aweme.watchlater.network.model.request.FilterType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WatchLaterDataFlow extends AbstractC564910Lyw<C034B> {
    public static final /* synthetic */ int B = 0;
    public int A;
    public int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public String f13704t;
    public String u;
    public long v;
    public long w;
    public final Lazy x;
    public int y;
    public DiversionInfo z;

    static {
        new C565040Lz9();
    }

    public WatchLaterDataFlow() {
        this(0);
    }

    @Override // X.AbstractC564900Lyv
    public final C034B cl1() {
        return new C034B(null);
    }

    public final Set<String> kl1() {
        return (Set) this.x.getValue();
    }

    public /* synthetic */ WatchLaterDataFlow(int i) {
        this(null, new C564890Lyu(0), FilterType.ITEM_DURATION.getValue(), 0);
    }

    public final C565030Lz8 jl1(HashMap<String, Object> map) {
        int iIntValue;
        Integer num;
        Object objValueOf = null;
        if (map != null && (objValueOf = map.get("filter_type")) == null) {
            objValueOf = Integer.valueOf(this.r);
        }
        if ((objValueOf instanceof Integer) && (num = (Integer) objValueOf) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.r;
        }
        this.r = iIntValue;
        return new C565030Lz8(iIntValue, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013f  */
    @Override // X.AbstractC564900Lyv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Yk1(java.util.HashMap<java.lang.String, java.lang.Object> r18, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow.Yk1(java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0151  */
    @Override // X.AbstractC564900Lyv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Zk1(java.util.HashMap<java.lang.String, java.lang.Object> r16, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow.Zk1(java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0122  */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, kotlin.Unit] */
    @Override // X.AbstractC564900Lyv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object al1(java.util.HashMap<java.lang.String, java.lang.Object> r18, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow.al1(java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterDataFlow(List<? extends Aweme> list, final C564890Lyu config, int i, int i2) {
        new AbstractC564900Lyv<Aweme, K>(config) { // from class: X.0Lyw
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(config);
                Intrinsics.checkNotNullParameter(config, "config");
            }
        };
        Intrinsics.checkNotNullParameter(config, "config");
        this.r = i;
        this.s = i2;
        this.f13704t = "";
        this.u = "";
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(808));
        if (list != null && !list.isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            this.n = true;
            this.o = true;
            arrayList.isEmpty();
            C564810Lym c564810Lym = (C564810Lym) this.b.getValue();
            if (c564810Lym != null) {
                c564810Lym.LIZ(new C564830Lyo<T>(arrayList) { // from class: X.0Lyr
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(arrayList);
                        Intrinsics.checkNotNullParameter(arrayList, "list");
                    }
                }, "flow_init");
            }
            fl1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c A[Catch: Exception -> 0x0139, TryCatch #1 {Exception -> 0x0139, blocks: (B:19:0x0061, B:20:0x0064, B:22:0x006c, B:24:0x0072, B:29:0x007d, B:30:0x0084, B:32:0x008a, B:78:0x0111, B:79:0x0115, B:40:0x00a2, B:42:0x00a8, B:44:0x00b0, B:46:0x00b4, B:54:0x00ca, B:56:0x00d0, B:65:0x00e9, B:66:0x00ed, B:68:0x00f3, B:75:0x0109, B:77:0x010f, B:81:0x0118), top: B:95:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2 A[Catch: Exception -> 0x0139, TryCatch #1 {Exception -> 0x0139, blocks: (B:19:0x0061, B:20:0x0064, B:22:0x006c, B:24:0x0072, B:29:0x007d, B:30:0x0084, B:32:0x008a, B:78:0x0111, B:79:0x0115, B:40:0x00a2, B:42:0x00a8, B:44:0x00b0, B:46:0x00b4, B:54:0x00ca, B:56:0x00d0, B:65:0x00e9, B:66:0x00ed, B:68:0x00f3, B:75:0x0109, B:77:0x010f, B:81:0x0118), top: B:95:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0118 A[Catch: Exception -> 0x0139, TryCatch #1 {Exception -> 0x0139, blocks: (B:19:0x0061, B:20:0x0064, B:22:0x006c, B:24:0x0072, B:29:0x007d, B:30:0x0084, B:32:0x008a, B:78:0x0111, B:79:0x0115, B:40:0x00a2, B:42:0x00a8, B:44:0x00b0, B:46:0x00b4, B:54:0x00ca, B:56:0x00d0, B:65:0x00e9, B:66:0x00ed, B:68:0x00f3, B:75:0x0109, B:77:0x010f, B:81:0x0118), top: B:95:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ll1(long r18, int r20, X.C565030Lz8 r21, kotlin.coroutines.Continuation r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow.ll1(long, int, X.0Lz8, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
