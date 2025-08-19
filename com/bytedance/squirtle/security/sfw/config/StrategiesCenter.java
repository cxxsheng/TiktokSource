package com.bytedance.squirtle.security.sfw.config;

import X.C1233800i6R;
import X.C1235090i8W;
import X.C1235130i8a;
import X.C1235190i8g;
import X.C1235200i8h;
import X.C1235250i8m;
import X.C1235350i8w;
import X.C282410AvM;
import X.C5748025v;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.sfw.monitor.PerformanceMetrics;
import com.ss.android.ugc.aweme.lancet.ApplogFilterAllowLancet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class StrategiesCenter {
    public C1235090i8W LIZ;
    public C1235350i8w LIZIZ;
    public boolean LIZJ;
    public final C1235130i8a LIZLLL = new C1235130i8a(0);

    public final List LIZIZ() {
        Map<String, Map<String, C5748025v>> mapLIZ;
        ArrayList arrayList = new ArrayList();
        C1235090i8W c1235090i8W = this.LIZ;
        if (c1235090i8W != null && (mapLIZ = c1235090i8W.LIZ()) != null) {
            for (Map.Entry<String, Map<String, C5748025v>> entry : mapLIZ.entrySet()) {
                String key = entry.getKey();
                for (String str : entry.getValue().keySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(key);
                    sb.append('#');
                    sb.append(str);
                    arrayList.add(StringBuilderCache.release(sb));
                }
            }
        }
        C1235350i8w c1235350i8w = this.LIZIZ;
        if (c1235350i8w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadConfig");
        }
        for (Map.Entry<String, List<String>> entry2 : c1235350i8w.LIZLLL().entrySet()) {
            String key2 = entry2.getKey();
            for (String str2 : entry2.getValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(key2);
                sb2.append('#');
                sb2.append(str2);
                arrayList.add(StringBuilderCache.release(sb2));
            }
        }
        if (C282410AvM.LIZIZ) {
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strFindRealEventName = ApplogFilterAllowLancet.findRealEventName((String) it.next());
                if (strFindRealEventName != null) {
                    hashSet.add(strFindRealEventName);
                }
            }
            C282410AvM.LIZ(hashSet);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final synchronized void LIZ(Context context, C1233800i6R c1233800i6R) {
        if (this.LIZJ) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r5 = 0;
        Integer numValueOf = null;
        r5 = 0;
        if (c1233800i6R != null && c1233800i6R.LIZ != null) {
            C1235190i8g c1235190i8g = PerformanceMetrics.LIZ;
            C1235200i8h c1235200i8hLJ = PerformanceMetrics.LJ(new ALambdaS858S0100000_27(c1233800i6R, 76));
            C1235130i8a c1235130i8a = this.LIZLLL;
            c1235130i8a.LIZLLL += c1235200i8hLJ.LIZ;
            c1235130i8a.LIZ = Long.valueOf(c1233800i6R.LIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Use Gecko File: ");
            String str = (String) c1235200i8hLJ.LIZIZ;
            if (str != null) {
                numValueOf = Integer.valueOf(str.length());
            }
            sb.append(numValueOf);
            sb.append(", Version: ");
            sb.append(this.LIZLLL.LIZ);
            C1235250i8m.LIZIZ("SFWStrategies", StringBuilderCache.release(sb));
            r5 = (String) c1235200i8hLJ.LIZIZ;
        }
        objectRef.element = r5;
        if (TextUtils.isEmpty(r5)) {
            C1235190i8g c1235190i8g2 = PerformanceMetrics.LIZ;
            C1235200i8h c1235200i8hLJ2 = PerformanceMetrics.LJ(new ALambdaS535S0200000_10(objectRef, context, 9));
            C1235130i8a c1235130i8a2 = this.LIZLLL;
            c1235130i8a2.LIZLLL += c1235200i8hLJ2.LIZ;
            c1235130i8a2.LIZIZ = true;
            c1235130i8a2.LIZ = -1L;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Use Local File: ");
            sb2.append((String) objectRef.element);
            C1235250i8m.LIZIZ("SFWStrategies", StringBuilderCache.release(sb2));
        } else {
            this.LIZLLL.LIZIZ = false;
        }
        String str2 = (String) objectRef.element;
        if (str2 != null) {
            C1235190i8g c1235190i8g3 = PerformanceMetrics.LIZ;
            this.LIZLLL.LJ = PerformanceMetrics.LJ(new ALambdaS203S1100000_27(str2, this, 5)).LIZ;
        }
        String str3 = (String) objectRef.element;
        if (str3 != null && str3.length() != 0) {
            if (this.LIZ == null) {
                this.LIZLLL.LIZJ = "resolve_failed";
            }
        } else {
            this.LIZLLL.LIZJ = "no_pkg";
        }
        this.LIZIZ = SfwUploadSettings.LIZ();
        this.LIZJ = true;
    }
}
