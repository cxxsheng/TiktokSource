package com.bytedance.ies.im.core.opt;

import X.C20433614qh;
import X.C20435114qw;
import X.C20436614rB;
import X.C20437814rN;
import X.C20437914rO;
import android.os.Handler;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.im.core.opt.PreloadMessageTask;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS26S0001000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class PreloadMessageTask {
    public static final PreloadMessageTask LIZ = new PreloadMessageTask();
    public static volatile int LIZIZ = 100000;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(238));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(237));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(ReportExperiment.MASK_REPORT));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(239));

    public static Map LIZ() {
        return (Map) LJ.getValue();
    }

    public static void LIZLLL(int i, ITaskCallback iTaskCallback, long j) {
        final C20436614rB c20436614rB = new C20436614rB(i, iTaskCallback);
        synchronized (LIZ()) {
            Boolean bool = (Boolean) ((Map) LIZJ.getValue()).get(Integer.valueOf(i));
            if (bool != null) {
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO = C20437914rO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("waitFor, callback directly:");
                sb.append(i);
                c20437914rO.LIZJ("PreloadMessageTask", StringBuilderCache.release(sb));
                iTaskCallback.LLIIJI(new C20435114qw(bool.booleanValue(), null, false, null));
                return;
            }
            Set linkedHashSet = (Set) LIZ().get(Integer.valueOf(i));
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                LIZ().put(Integer.valueOf(i), linkedHashSet);
            }
            linkedHashSet.add(c20436614rB);
            ((Handler) LJFF.getValue()).postDelayed(new Runnable() { // from class: X.14qq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zRemove;
                    ITaskCallback<C20435114qw> iTaskCallback2;
                    PreloadMessageTask preloadMessageTask = PreloadMessageTask.LIZ;
                    C20436614rB c20436614rB2 = c20436614rB;
                    synchronized (PreloadMessageTask.LIZ()) {
                        Set set = (Set) PreloadMessageTask.LIZ().get(Integer.valueOf(c20436614rB2.LIZ));
                        if (set != null) {
                            zRemove = set.remove(c20436614rB2);
                            C20437814rN.LIZLLL();
                            C20437914rO c20437914rO2 = C20437914rO.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("timeout:");
                            sb2.append(c20436614rB2.LIZ);
                            sb2.append(", ");
                            sb2.append(zRemove);
                            c20437914rO2.LIZJ("PreloadMessageTask", StringBuilderCache.release(sb2));
                        } else {
                            zRemove = false;
                        }
                    }
                    if (zRemove && (iTaskCallback2 = c20436614rB2.LIZIZ) != null) {
                        iTaskCallback2.LLIIJI(new C20435114qw(false, null, true, null));
                    }
                }
            }, j);
        }
    }

    public static void LIZIZ(int i, List list, boolean z) {
        LinkedHashSet linkedHashSet;
        synchronized (LIZ()) {
            ((Map) LIZJ.getValue()).put(Integer.valueOf(i), Boolean.valueOf(z));
            Set set = (Set) LIZ().remove(Integer.valueOf(i));
            if (set != null) {
                linkedHashSet = new LinkedHashSet(set);
            } else {
                linkedHashSet = null;
            }
        }
        if (!CollectionUtils.isEmpty(linkedHashSet)) {
            JSONObject jSONObject = (JSONObject) ((Map) LIZLLL.getValue()).get(Integer.valueOf(i));
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyWaiting:");
            sb.append(i);
            c20437914rO.LIZJ("PreloadMessageTask", StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(linkedHashSet);
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ITaskCallback<C20435114qw> iTaskCallback = ((C20436614rB) it.next()).LIZIZ;
                if (iTaskCallback != null) {
                    iTaskCallback.LLIIJI(new C20435114qw(z, list, false, jSONObject));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.14qn] */
    public static void LIZJ(final int i, int i2, long j, final String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload:");
        sb.append(conversationId);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        c20437914rO.LIZJ("PreloadMessageTask", StringBuilderCache.release(sb));
        C20433614qh.LJ().B2(conversationId, j, MessageDirection.OLDER, i2, new IRequestListener<List<? extends Message>>() { // from class: X.14qn
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO2 = C20437914rO.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preload error:");
                sb2.append(error);
                c20437914rO2.LIZIZ("PreloadMessageTask", StringBuilderCache.release(sb2));
                PreloadMessageTask preloadMessageTask = PreloadMessageTask.LIZ;
                PreloadMessageTask.LIZIZ(i, null, false);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends Message> list) {
                Integer numValueOf;
                List<? extends Message> list2 = list;
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO2 = C20437914rO.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preload result:");
                if (list2 != null) {
                    numValueOf = Integer.valueOf(list2.size());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                c20437914rO2.LIZJ("PreloadMessageTask", StringBuilderCache.release(sb2));
                C20433614qh.LJIILJJIL().LJ(5, conversationId);
                PreloadMessageTask preloadMessageTask = PreloadMessageTask.LIZ;
                PreloadMessageTask.LIZIZ(i, list2, true);
            }
        }, new ALambdaS26S0001000_11(i, 2));
    }
}
