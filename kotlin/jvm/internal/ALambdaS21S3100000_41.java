package kotlin.jvm.internal;

import X.C547820LTt;
import android.os.Handler;
import android.view.View;
import com.bytedance.android.annie.monitor.common.performance.Perf;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS21S3100000_41 extends Lambda implements Function2 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S3100000_41 aLambdaS21S3100000_41, Object obj, Object obj2) throws JSONException {
        double dDoubleValue = ((Number) obj).doubleValue();
        Perf perf = Perf.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("received initial fps ");
        sb.append(dDoubleValue);
        Perf.LJIIIIZZ(StringBuilderCache.release(sb));
        String str = aLambdaS21S3100000_41.s2;
        String str2 = aLambdaS21S3100000_41.s1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("initial_fps", dDoubleValue);
        String str3 = aLambdaS21S3100000_41.s0;
        String str4 = "host";
        if (str3 == null) {
            str3 = "host";
        }
        Perf.LJIIJ(Perf.LJII().LJFF(), str, str2, "event_annie_perf_initial_fps", str3, jSONObject);
        WeakReference weakReference = new WeakReference((View) aLambdaS21S3100000_41.l3);
        String str5 = aLambdaS21S3100000_41.s2;
        String str6 = aLambdaS21S3100000_41.s1;
        String str7 = aLambdaS21S3100000_41.s0;
        ((ConcurrentHashMap) Perf.LIZIZ).put(str5, new C547820LTt(str5, weakReference));
        if (str7 != null) {
            str4 = str7;
        }
        Perf.LJIIIZ(str5, str6, str4, weakReference);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S3100000_41 aLambdaS21S3100000_41, Object obj, Object obj2) throws JSONException {
        View view;
        String str;
        double dDoubleValue = ((Number) obj).doubleValue();
        Perf perf = Perf.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("received fps ");
        sb.append(dDoubleValue);
        Perf.LJIIIIZZ(StringBuilderCache.release(sb));
        Perf.LJFF = false;
        String str2 = aLambdaS21S3100000_41.s2;
        String str3 = aLambdaS21S3100000_41.s1;
        String str4 = aLambdaS21S3100000_41.s0;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) Perf.LIZIZ;
        int size = concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((C547820LTt) entry.getValue()).LIZJ.get() < Perf.LJII().LIZJ() && (view = ((C547820LTt) entry.getValue()).LIZIZ.get()) != null && view.isShown() && view.getGlobalVisibleRect(Perf.LIZJ)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fps", dDoubleValue);
                if (str4 == null) {
                    str = "88888";
                } else {
                    str = str4;
                }
                Perf.LJIIJ(Perf.LJII().LJFF(), str2, str3, "event_annie_perf_cyclic_fps", str, jSONObject);
                ((C547820LTt) entry.getValue()).LIZJ.incrementAndGet();
                if (((C547820LTt) entry.getValue()).LIZJ.get() >= Perf.LJII().LIZJ()) {
                    arrayList.add(entry.getKey());
                    it.remove();
                }
            } else {
                arrayList.add(entry.getKey());
                it.remove();
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("traverse pages(origin size=");
        sb2.append(size);
        sb2.append("), evicted page = ");
        sb2.append(arrayList);
        Perf.LJIIIIZZ(StringBuilderCache.release(sb2));
        if (!((ConcurrentHashMap) Perf.LIZIZ).isEmpty()) {
            Perf perf2 = Perf.LIZ;
            Handler handler = (Handler) Perf.LJ.getValue();
            final String str5 = aLambdaS21S3100000_41.s2;
            final String str6 = aLambdaS21S3100000_41.s1;
            final WeakReference weakReference = (WeakReference) aLambdaS21S3100000_41.l3;
            final String str7 = aLambdaS21S3100000_41.s0;
            handler.postDelayed(new Runnable() { // from class: X.14TE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Perf perf3 = Perf.LIZ;
                    Perf.LJIIIZ(str5, str6, str7, weakReference);
                }
            }, Math.max(ImSdkSlowDbOpCostLimitSettings.DEFAULT, Perf.LJII().LIZ()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S3100000_41(String str, String str2, String str3, String str4, WeakReference<View> weakReference) {
        super(2);
        this.$t = weakReference;
        this.s2 = str;
        this.s1 = str2;
        this.s0 = str3;
        this.l3 = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S3100000_41(String str, String str2, String str3, View view, int i) {
        super(2);
        this.$t = i;
        this.s2 = str;
        this.s1 = str2;
        this.s0 = str3;
        this.l3 = view;
    }
}
