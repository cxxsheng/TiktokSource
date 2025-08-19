package com.ss.android.ugc.aweme.net.partner;

import X.C1291480jbT;
import X.C1291840jc3;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes21.dex */
public final class QssCampaignHandler implements InterfaceC1115790f26 {
    public static final QssCampaignHandler LIZ = new QssCampaignHandler();
    public static final long LIZIZ = System.currentTimeMillis();
    public static final HashMap<String, C1291840jc3> LIZJ = new HashMap<>();
    public static Boolean LIZLLL;
    public static boolean LJ;
    public static final List<Integer> LJFF;
    public static final String[] LJI;

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    static {
        IntRange intRange = new IntRange(400, 499);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            int iIntValue = next.intValue();
            if (iIntValue != 408 && iIntValue != 429) {
                arrayList.add(next);
            }
        }
        LJFF = arrayList;
        LJI = new String[]{"image/", "text/html", "text/css", "application/javascript", "video/", "audio/"};
    }

    public static String LJIIJ(C1291480jbT c1291480jbT) {
        String strLIZJ = c1291480jbT.LIZLLL.LIZJ("X-Tt-Logid");
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        if (strLIZJ.length() == 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("X-Tt-Logid: ");
        sb.append(strLIZJ);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }

    public static String LJIIL(Request request) {
        List<Header> headers;
        String strRelease = "";
        if (request != null && (headers = request.getHeaders()) != null) {
            for (Header header : headers) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(header.getName());
                sb.append(": ");
                sb.append(header.getValue());
                sb.append('\n');
                strRelease = StringBuilderCache.release(sb);
            }
        }
        return strRelease;
    }

    public static String LJIIJJI(NetworkChain networkChain) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Call<?> call = networkChain.LIZ;
        if (call == null) {
            return "";
        }
        try {
            Field declaredField = call.getClass().getDeclaredField("qssStackInfo");
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            boolean z = true;
            declaredField.setAccessible(true);
            Object obj = declaredField.get(call);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            if (str.length() != 0) {
                z = false;
            }
            if (z) {
                return "";
            }
            return str;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.par7.QssCampaignHandler", "getStackInfo", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            return "";
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ne.par7.QssCampaignHandler", "getStackInfo", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d7, code lost:
    
        if (r9.booleanValue() != false) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b A[Catch: all -> 0x00ac, TryCatch #0 {all -> 0x00ac, blocks: (B:24:0x008f, B:26:0x009b, B:27:0x009f, B:32:0x00a7), top: B:107:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0121  */
    @Override // X.InterfaceC1115790f26
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1291480jbT<?> r27, com.bytedance.frameworks.baselib.netx.partner.NetworkChain r28) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.net.partner.QssCampaignHandler.LIZJ(X.0jbT, com.bytedance.frameworks.baselib.netx.partner.NetworkChain):void");
    }
}
