package com.ss.android.ugc.aweme.template;

import O.O;
import X.C0L4K;
import X.C425170Gf2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TemplateMob {
    public static final Map<String, List<C425170Gf2>> LIZ = new LinkedHashMap();
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static CKGenericTemplateModel LIZLLL;
    public static boolean LJ;
    public static long LJFF;
    public static long LJI;

    public static void LJIIZILJ() {
        CreativeMonitorExperiment.LJII("tarot_flow_task_performance", AFLambdaS365S0000000_12.get$arr$(863));
        ((LinkedHashMap) LIZ).clear();
    }

    public static void LJFF() {
        Object next;
        C0L4K c0l4k;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("render")) != null) {
                    c0l4k.LJ = 0;
                    c0l4k.LIZLLL = System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "endRender", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJIIZILJ();
    }

    public static void LJIILJJIL() {
        Object next;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null) {
                    C0L4K c0l4k = new C0L4K(null, null, 2047);
                    c0l4k.LIZ = "aigc";
                    c0l4k.LJ = -1;
                    c0l4k.LIZ(LIZIZ);
                    c0l4k.LIZJ = System.currentTimeMillis();
                    c425170Gf2.LJI.put("aigc", c0l4k);
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobStartAIGCRequest", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIJI() {
        Object next;
        if (LJ) {
            return;
        }
        LIZ("prepare_resource");
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "prepare_resource")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null) {
                    C0L4K c0l4k = new C0L4K(null, null, 2047);
                    c0l4k.LIZ = "download_template";
                    c0l4k.LJ = -1;
                    c0l4k.LIZ(LIZIZ);
                    c0l4k.LIZJ = System.currentTimeMillis();
                    c425170Gf2.LJI.put("download_template", c0l4k);
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "startDownloadNode", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIJJ() {
        Object next;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null) {
                    C0L4K c0l4k = new C0L4K(null, null, 2047);
                    c0l4k.LIZ = "render";
                    c0l4k.LJ = -1;
                    c0l4k.LIZ(LIZIZ);
                    c0l4k.LIZJ = System.currentTimeMillis();
                    c425170Gf2.LJI.put("render", c0l4k);
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "startRender", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(String str) {
        C425170Gf2 c425170Gf2 = new C425170Gf2(0);
        c425170Gf2.LIZIZ = System.currentTimeMillis();
        c425170Gf2.LIZLLL = -1;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c425170Gf2.LIZ = str;
        String str2 = LIZIZ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c425170Gf2.LJFF = str2;
        Map<String, List<C425170Gf2>> map = LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(LIZIZ) == null) {
            map.put(LIZIZ, new ArrayList());
        }
        List list = (List) linkedHashMap.get(LIZIZ);
        if (list != null) {
            list.add(c425170Gf2);
        }
    }

    public static void LJIILL(String str) {
        Object next;
        if (!LJ && str != null && str.length() != 0) {
            try {
                List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
                Unit unit = null;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "prepare_material")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                    if (c425170Gf2 != null) {
                        C0L4K c0l4k = new C0L4K(null, null, 2047);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("extract_frame");
                        sb.append(str);
                        String strRelease = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        c0l4k.LIZ = strRelease;
                        c0l4k.LJ = -1;
                        c0l4k.LIZ(LIZIZ);
                        c0l4k.LIZJ = System.currentTimeMillis();
                        Map<String, C0L4K> map = c425170Gf2.LJI;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("extract_frame");
                        sb2.append(str);
                        map.put(StringBuilderCache.release(sb2), c0l4k);
                        unit = Unit.INSTANCE;
                    }
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobStartExtractFrame", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LJIILLIIL(String str) {
        Object next;
        if (!LJ && str != null && str.length() != 0) {
            try {
                List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
                Unit unit = null;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "prepare_material")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                    if (c425170Gf2 != null) {
                        C0L4K c0l4k = new C0L4K(null, null, 2047);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("scan_feature");
                        sb.append(str);
                        String strRelease = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        c0l4k.LIZ = strRelease;
                        c0l4k.LJ = -1;
                        c0l4k.LIZ(LIZIZ);
                        c0l4k.LIZJ = System.currentTimeMillis();
                        Map<String, C0L4K> map = c425170Gf2.LJI;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("scan_feature");
                        sb2.append(str);
                        map.put(StringBuilderCache.release(sb2), c0l4k);
                        unit = Unit.INSTANCE;
                    }
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobStartScanFeature", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LIZIZ(int i, String str) {
        Object next;
        C0L4K c0l4k;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("apply")) != null) {
                    c0l4k.LJ = i;
                    c0l4k.LJFF = str;
                    c0l4k.LIZLLL = System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "endApply", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 1) {
            LJIIZILJ();
        }
    }

    public static void LJ(int i, String str) {
        Object next;
        C0L4K c0l4k;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("info_sticker")) != null) {
                    c0l4k.LJ = i;
                    c0l4k.LJFF = str;
                    c0l4k.LIZLLL = System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "endInfoStickerRequest", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJI(int i, String str) {
        Object next;
        C0L4K c0l4k;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("tts")) != null) {
                    c0l4k.LJ = i;
                    c0l4k.LJFF = str;
                    c0l4k.LIZLLL = System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "endTTSRequest", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJII(int i, String str) {
        Object next;
        C0L4K c0l4k;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("aigc")) != null) {
                    c0l4k.LJ = i;
                    c0l4k.LJFF = str;
                    c0l4k.LIZLLL = System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobEndAIGCRequest", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIIIZZ(int i, String str) {
        Object next;
        C0L4K c0l4k;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("aigc_process")) != null) {
                    c0l4k.LJ = i;
                    c0l4k.LJFF = str;
                    c0l4k.LIZLLL = System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobEndAiProcess", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIJ(int i, String str) {
        Object next;
        C0L4K c0l4k;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("aigc_download")) != null) {
                    c0l4k.LJ = i;
                    c0l4k.LJFF = str;
                    c0l4k.LIZLLL = System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobEndDownloadAIResult", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIL(int i, String str) {
        Object next;
        if (!LJ && str != null && str.length() != 0) {
            try {
                List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
                Unit unit = null;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "prepare_material")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                    if (c425170Gf2 != null) {
                        Map<String, C0L4K> map = c425170Gf2.LJI;
                        new StringBuilder();
                        C0L4K c0l4k = map.get(O.C("scan_feature", str));
                        if (c0l4k != null) {
                            c0l4k.LJ = i;
                            c0l4k.LJFF = null;
                            c0l4k.LIZLLL = System.currentTimeMillis();
                            unit = Unit.INSTANCE;
                        }
                    }
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobEndScanFeature", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LJIILIIL(int i, String str) {
        Object next;
        C0L4K c0l4k;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "generate_video")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("aigc_upload_tos")) != null) {
                    c0l4k.LJ = i;
                    c0l4k.LJFF = str;
                    c0l4k.LIZLLL = System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobEndUploadTos", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[EDGE_INSN: B:39:0x003d->B:15:0x003d BREAK  A[LOOP:0: B:10:0x0024->B:41:?]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ(com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r6, java.lang.String r7) {
        /*
            java.lang.String r4 = "apply"
            boolean r0 = com.ss.android.ugc.aweme.template.TemplateMob.LJ
            if (r0 == 0) goto L7
            return
        L7:
            java.lang.String r1 = com.ss.android.ugc.aweme.template.TemplateMob.LIZJ
            java.lang.String r0 = "AlbumAutoFilm"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 0
            if (r0 == 0) goto L3d
            java.util.Map<java.lang.String, java.util.List<X.0Gf2>> r1 = com.ss.android.ugc.aweme.template.TemplateMob.LIZ
            java.lang.String r0 = com.ss.android.ugc.aweme.template.TemplateMob.LIZIZ
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L3d
            java.util.Iterator r3 = r0.iterator()
        L24:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0Gf2 r0 = (X.C425170Gf2) r0
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = "prepare_material"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L24
            if (r2 != 0) goto L4e
        L3d:
            java.lang.String r1 = com.ss.android.ugc.aweme.template.TemplateMob.LIZJ
            java.lang.String r0 = "TemplateFollow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4e
            java.util.Map<java.lang.String, java.util.List<X.0Gf2>> r0 = com.ss.android.ugc.aweme.template.TemplateMob.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
        L4e:
            if (r7 == 0) goto L54
            com.ss.android.ugc.aweme.template.TemplateMob.LIZIZ = r7
            com.ss.android.ugc.aweme.template.TemplateMob.LIZJ = r7
        L54:
            java.lang.String r2 = "generate_video"
            LIZ(r2)
            com.ss.android.ugc.aweme.template.TemplateMob.LIZLLL = r6
            java.util.Map<java.lang.String, java.util.List<X.0Gf2>> r1 = com.ss.android.ugc.aweme.template.TemplateMob.LIZ     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = com.ss.android.ugc.aweme.template.TemplateMob.LIZIZ     // Catch: java.lang.Throwable -> La6
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> La6
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> La6
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L9f
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> La6
        L6d:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto La3
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> La6
            r0 = r3
            X.0Gf2 r0 = (X.C425170Gf2) r0     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = r0.LIZ     // Catch: java.lang.Throwable -> La6
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L6d
        L82:
            X.0Gf2 r3 = (X.C425170Gf2) r3     // Catch: java.lang.Throwable -> La6
            if (r3 == 0) goto L9f
            X.0L4K r2 = new X.0L4K     // Catch: java.lang.Throwable -> La6
            r0 = 2047(0x7ff, float:2.868E-42)
            r2.<init>(r5, r5, r0)     // Catch: java.lang.Throwable -> La6
            r2.LIZ = r4     // Catch: java.lang.Throwable -> La6
            r0 = -1
            r2.LJ = r0     // Catch: java.lang.Throwable -> La6
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> La6
            r2.LIZJ = r0     // Catch: java.lang.Throwable -> La6
            java.util.Map<java.lang.String, X.0L4K> r0 = r3.LJI     // Catch: java.lang.Throwable -> La6
            r0.put(r4, r2)     // Catch: java.lang.Throwable -> La6
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La6
        L9f:
            kotlin.Result.m1866constructorimpl(r5)     // Catch: java.lang.Throwable -> La6
            goto La5
        La3:
            r3 = r5
            goto L82
        La5:
            return
        La6:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.tem.TemplateMob"
            java.lang.String r2 = "startApply"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.TemplateMob.LJIJ(com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel, java.lang.String):void");
    }

    public static void LIZJ(int i, int i2, String str) {
        Object next;
        C0L4K c0l4k;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "prepare_resource")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("download_template")) != null) {
                    c0l4k.LJ = i;
                    c0l4k.LJIIIZ = i2;
                    c0l4k.LJFF = str;
                    c0l4k.LIZLLL = System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "endDownloadNode", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 1) {
            LJIIZILJ();
        }
    }

    public static void LIZLLL(int i, int i2, String str) {
        Object next;
        C0L4K c0l4k;
        if (LJ) {
            return;
        }
        try {
            List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
            Unit unit = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "prepare_resource")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                if (c425170Gf2 != null && (c0l4k = c425170Gf2.LJI.get("fetch_list")) != null) {
                    c0l4k.LJ = i;
                    c0l4k.LJFF = str;
                    c0l4k.LJI = i2;
                    c0l4k.LIZLLL = System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "endFetchListNode", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 1) {
            LJIIZILJ();
        }
    }

    public static void LJIIIZ(int i, String str, String str2) {
        Object next;
        if (!LJ && str != null && str.length() != 0) {
            try {
                List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
                Unit unit = null;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "prepare_material")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                    if (c425170Gf2 != null) {
                        Map<String, C0L4K> map = c425170Gf2.LJI;
                        new StringBuilder();
                        C0L4K c0l4k = map.get(O.C("copy_draft", str));
                        if (c0l4k != null) {
                            c0l4k.LJ = i;
                            c0l4k.LJFF = str2;
                            c0l4k.LIZLLL = System.currentTimeMillis();
                            unit = Unit.INSTANCE;
                        }
                    }
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobEndCopy", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LJIIJJI(int i, String str, String str2) {
        Object next;
        if (!LJ && str != null && str.length() != 0) {
            try {
                List list = (List) ((LinkedHashMap) LIZ).get(LIZIZ);
                Unit unit = null;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C425170Gf2) next).LIZ, "prepare_material")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C425170Gf2 c425170Gf2 = (C425170Gf2) next;
                    if (c425170Gf2 != null) {
                        Map<String, C0L4K> map = c425170Gf2.LJI;
                        new StringBuilder();
                        C0L4K c0l4k = map.get(O.C("extract_frame", str));
                        if (c0l4k != null) {
                            c0l4k.LJ = i;
                            c0l4k.LJFF = str2;
                            c0l4k.LIZLLL = System.currentTimeMillis();
                            unit = Unit.INSTANCE;
                        }
                    }
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.TemplateMob", "mobEndExtractFrame", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
