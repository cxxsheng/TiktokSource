package com.ss.android.ugc.aweme.lancet;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes14.dex */
public class ExcludeSoLoadLancet {
    public static AtomicBoolean sInit = new AtomicBoolean(false);
    public static final ExcludeSoLoadParam sParam = ExcludeSoLoadExperiment.param;

    /* loaded from: classes13.dex */
    public static class ExcludeSoLoadParam {

        @SerializedName("names")
        public final List<String> names = new ArrayList();

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ExcludeSoLoadParam{names=");
            sb.append(this.names);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    @ABKey(ExcludeSoLoadExperiment.KEY)
    /* loaded from: classes13.dex */
    public interface ExcludeSoLoadExperiment {
        public static final String KEY = "exclude_so_load";

        @Group(isDefault = true, value = "default do nothing")
        public static final ExcludeSoLoadParam param = new ExcludeSoLoadParam();

        /* renamed from: com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet$ExcludeSoLoadExperiment$-CC, reason: invalid class name */
        /* loaded from: classes14.dex */
        public final /* synthetic */ class CC {
            public static boolean isEnable() {
                String channel = AppContextManager.INSTANCE.getChannel();
                if (!channel.equals("local_test") && !channel.startsWith("gray_") && !channel.startsWith("independent_gray_")) {
                    return false;
                }
                return true;
            }

            public static void update() {
                ExcludeSoLoadParam excludeSoLoadParam = (ExcludeSoLoadParam) ABManager.getInstance().getValueSafely(true, ExcludeSoLoadExperiment.KEY, 31744, ExcludeSoLoadParam.class, ExcludeSoLoadExperiment.param);
                if (excludeSoLoadParam != null) {
                    List<String> list = excludeSoLoadParam.names;
                    System.err.println("ExcludeSoLoadLancet update " + list);
                    if (list != null) {
                        ExcludeSoLoadSP.store(new HashSet(list));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void loadLibrary(java.lang.String r6) {
        /*
            com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet$ExcludeSoLoadParam r0 = com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet.sParam
            java.util.List<java.lang.String> r5 = r0.names
            java.util.concurrent.atomic.AtomicBoolean r1 = com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet.sInit
            r0 = 1
            boolean r0 = r1.getAndSet(r0)
            if (r0 != 0) goto La2
            boolean r0 = com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet.ExcludeSoLoadExperiment.CC.isEnable()
            if (r0 == 0) goto La2
            java.util.Set r2 = com.ss.android.ugc.aweme.lancet.ExcludeSoLoadSP.load()
            java.io.PrintStream r1 = java.lang.System.err
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r4 = "ExcludeSoLoadLancet loadLibrary "
            r0.append(r4)
            r0.append(r6)
            java.lang.String r3 = ", "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.println(r0)
            if (r2 == 0) goto La2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto La2
            if (r5 == 0) goto La5
            r5.clear()
            r5.addAll(r2)
            java.io.PrintStream r2 = java.lang.System.err
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r1.append(r6)
            r1.append(r3)
            r1.append(r5)
            r1.append(r3)
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.println(r0)
        L6c:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto La5
            boolean r0 = r5.contains(r6)
            if (r0 == 0) goto L9e
            java.io.PrintStream r2 = java.lang.System.err
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ExcludeSoLoadLancet not loadLibrary "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", \n"
            r1.append(r0)
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.println(r0)
        L9e:
            me.ele.lancet.base.Origin.callVoid()
            return
        La2:
            if (r5 == 0) goto La5
            goto L6c
        La5:
            me.ele.lancet.base.Origin.callVoid()
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet.loadLibrary(java.lang.String):void");
    }
}
