package com.ss.android.ugc.aweme.feed.widget.entertip;

import X.C410370FwG;
import X.C912250Zjo;
import X.C920440Zx1;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class LiveAutoEnterUtils {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_xlive", "homepage_tablive"});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(878));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(876));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(877));

    public static C912250Zjo LIZIZ() {
        return (C912250Zjo) LIZLLL.getValue();
    }

    public static boolean LIZJ(String str) {
        if (LIZIZ().LJI() == 0) {
            return false;
        }
        List<Integer> listLJ = LIZIZ().LJ();
        if (listLJ != null && listLJ.size() >= 2) {
            Calendar calendar = Calendar.getInstance();
            int i = (calendar.get(11) * 60) + calendar.get(12);
            if (i >= listLJ.get(0).intValue() && i <= listLJ.get(1).intValue()) {
                return false;
            }
        }
        if (LIZIZ().LJI() == 2) {
            return true;
        }
        List<String> listLIZIZ = LIZIZ().LIZIZ();
        if (listLIZIZ == null || !(!listLIZIZ.isEmpty()) || !CollectionsKt___CollectionsKt.contains(listLIZIZ, str)) {
            return false;
        }
        return true;
    }

    public static C920440Zx1 LIZ(VHPreviewContext vHPreviewContext, Aweme aweme) {
        boolean z;
        String str;
        String str2;
        Lazy lazy = LIZJ;
        if (C410370FwG.LIZ((List) lazy.getValue())) {
            return (C920440Zx1) LIZIZ.getValue();
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHardAd()) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "";
        if (z) {
            if (vHPreviewContext != null && (str2 = vHPreviewContext.j) != null) {
                str3 = str2;
            }
            for (C920440Zx1 c920440Zx1 : (List) lazy.getValue()) {
                List<String> listLIZJ = c920440Zx1.LIZJ();
                if (listLIZJ != null) {
                    for (String str4 : listLIZJ) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) str3, false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) "_ad", false, 2, (Object) null)) {
                            return c920440Zx1;
                        }
                    }
                }
            }
            return new C920440Zx1();
        }
        if (vHPreviewContext != null && (str = vHPreviewContext.j) != null) {
            str3 = str;
        }
        for (C920440Zx1 c920440Zx12 : (List) lazy.getValue()) {
            List<String> listLIZJ2 = c920440Zx12.LIZJ();
            if (listLIZJ2 != null && listLIZJ2.contains(str3)) {
                return c920440Zx12;
            }
        }
        return new C920440Zx1();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r6, com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r5 = 0
            if (r6 == 0) goto L49
            java.lang.String r0 = r6.j
        L5:
            boolean r0 = X.C912950Zkw.LIZIZ(r0)
            java.lang.String r3 = ""
            r2 = 1
            r4 = 0
            if (r0 != 0) goto L1d
            if (r6 == 0) goto L4d
            java.lang.String r1 = r6.j
            if (r1 == 0) goto L4d
            java.lang.String r0 = "homepage_video_hotsoon"
            boolean r0 = r1.equals(r0)
            if (r0 != r2) goto L4d
        L1d:
            X.0Zx1 r0 = LIZ(r6, r7)
            boolean r0 = r0.LIZIZ()
            if (r0 != 0) goto L31
            if (r6 == 0) goto L2b
            java.lang.String r5 = r6.j
        L2b:
            boolean r0 = LIZJ(r5)
            if (r0 == 0) goto L4b
        L31:
            X.0Zx1 r0 = LIZ(r6, r7)
            java.util.List r1 = r0.LIZJ()
            if (r1 == 0) goto L4b
            if (r6 == 0) goto L42
            java.lang.String r0 = r6.j
            if (r0 == 0) goto L42
            r3 = r0
        L42:
            boolean r0 = r1.contains(r3)
            if (r0 != r2) goto L4b
            return r2
        L49:
            r0 = r5
            goto L5
        L4b:
            r2 = 0
            return r2
        L4d:
            X.0Zx1 r0 = LIZ(r6, r7)
            boolean r0 = r0.LIZIZ()
            if (r0 != 0) goto L61
            if (r6 == 0) goto L5b
            java.lang.String r5 = r6.j
        L5b:
            boolean r0 = LIZJ(r5)
            if (r0 == 0) goto L6f
        L61:
            if (r7 == 0) goto L7d
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r7)
            if (r0 == 0) goto L70
            boolean r0 = r0.isMergeVSRoom()
            if (r0 != r2) goto L70
        L6f:
            return r4
        L70:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r7)
            if (r0 == 0) goto L7d
            boolean r0 = r0.isMediaRoom()
            if (r0 != r2) goto L7d
            return r4
        L7d:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto L93
            boolean r0 = r0.isHardAd()
            if (r0 != r2) goto L93
            X.0Zx1 r0 = LIZ(r6, r7)
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L6f
        L93:
            if (r7 == 0) goto Laf
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r7)
            if (r0 == 0) goto La2
            boolean r0 = r0.isPaidRoom()
            if (r0 != r2) goto La2
            return r4
        La2:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r7)
            if (r0 == 0) goto Laf
            boolean r0 = r0.isPaidSubscribeRoom()
            if (r0 != r2) goto Laf
            return r4
        Laf:
            X.0Zx1 r0 = LIZ(r6, r7)
            java.util.List r1 = r0.LIZJ()
            if (r1 == 0) goto Lc7
            if (r6 == 0) goto Lc0
            java.lang.String r0 = r6.j
            if (r0 == 0) goto Lc0
            r3 = r0
        Lc0:
            boolean r0 = r1.contains(r3)
            if (r0 != r2) goto Lc7
            return r2
        Lc7:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto Lde
            boolean r0 = r0.isHardAd()
            if (r0 != r2) goto Lde
            X.0Zx1 r0 = LIZ(r6, r7)
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Lde
            return r2
        Lde:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.entertip.LiveAutoEnterUtils.LIZLLL(com.bytedance.livesdk.preview.viewmodel.VHPreviewContext, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
