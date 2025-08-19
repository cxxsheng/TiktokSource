package com.ss.android.ugc.aweme.shortvideo.performance.ipm;

import X.C1097050eXs;
import X.C1349390l6s;
import X.C1DSY;
import X.C1IL0;
import X.C1IL1;
import X.C1IL4;
import X.C2385751IKs;
import X.C2385791IKw;
import X.C2385801IKx;
import X.C2385811IKy;
import X.C2385821IKz;
import X.C500150Jcg;
import X.C705910Rfm;
import X.InterfaceC705870Rfi;
import X.InterfaceC705880Rfj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.monitor.fps.AVFpsMonitor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS132S1200000_52;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS577S0200000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes49.dex */
public final class RealMonitor {
    public static final /* synthetic */ int LJ = 0;
    public final Map<String, C2385751IKs> LIZ = new LinkedHashMap();
    public final Map<String, C500150Jcg> LIZIZ = new LinkedHashMap();
    public final Map<String, C2385801IKx> LIZJ;
    public final Lazy LIZLLL;

    public final class Builder implements InterfaceC705870Rfi {
        public final String LIZ;
        public final long LIZIZ;
        public final Lazy LIZJ;
        public final Lazy LIZLLL;
        public Boolean LJ;
        public final /* synthetic */ RealMonitor LJFF;

        @Override // X.InterfaceC705870Rfi
        public final long getCurrentTimeMs() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC705870Rfi
        public final C2385751IKs getInfo() {
            return LJFF();
        }

        public final C2385751IKs LJFF() {
            return (C2385751IKs) this.LIZJ.getValue();
        }

        @Override // X.InterfaceC705870Rfi
        public final void cancel() {
            this.LJFF.LIZ(this.LIZIZ, this.LIZ, "apply_next_prop");
        }

        @Override // X.InterfaceC705870Rfi
        public final void finish() {
            if (LJFF() == null || this.LIZLLL.getValue() == null) {
                return;
            }
            RealMonitor realMonitor = this.LJFF;
            C2385751IKs c2385751IKsLJFF = LJFF();
            Intrinsics.checkNotNull(c2385751IKsLJFF);
            C2385801IKx c2385801IKx = (C2385801IKx) this.LIZLLL.getValue();
            Intrinsics.checkNotNull(c2385801IKx);
            RealMonitor.LJ(realMonitor, c2385751IKsLJFF, c2385801IKx, "success", null, 24);
        }

        @Override // X.InterfaceC705870Rfi
        public final void LIZJ() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopMonitorFps interactionName:");
            sb.append(this.LIZ);
            C1DSY.LIZ(StringBuilderCache.release(sb));
            C2385751IKs c2385751IKsLJFF = LJFF();
            if (c2385751IKsLJFF != null) {
                RealMonitor realMonitor = this.LJFF;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ);
                sb2.append("ipm_default");
                String strRelease = StringBuilderCache.release(sb2);
                AVFpsMonitor aVFpsMonitor = c2385751IKsLJFF.LJII;
                if (aVFpsMonitor == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("stop a not start monitor fps, scene:");
                    sb3.append(strRelease);
                    C1DSY.LIZIZ(StringBuilderCache.release(sb3));
                    return;
                }
                if (!aVFpsMonitor.LIZIZ) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("repeat stop monitor fps, scene:");
                    sb4.append(strRelease);
                    C1DSY.LIZIZ(StringBuilderCache.release(sb4));
                    return;
                }
                String str = this.LIZ;
                realMonitor.getClass();
                aVFpsMonitor.LIZIZ(new RealMonitor$stopFpsMonitor$1(str));
            }
        }

        @Override // X.InterfaceC705870Rfi
        public final void LJ() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startMonitorFps interactionName:");
            sb.append(this.LIZ);
            C1DSY.LIZ(StringBuilderCache.release(sb));
            C2385751IKs c2385751IKsLJFF = LJFF();
            if (c2385751IKsLJFF != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ);
                sb2.append("ipm_default");
                String strRelease = StringBuilderCache.release(sb2);
                if (c2385751IKsLJFF.LJII != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("repeat start monitor fps, scene:");
                    sb3.append(strRelease);
                    C1DSY.LIZIZ(StringBuilderCache.release(sb3));
                    return;
                }
                AVFpsMonitor aVFpsMonitor = new AVFpsMonitor(new C1349390l6s(strRelease, (String) null, (Function1) null, 14));
                c2385751IKsLJFF.LJII = aVFpsMonitor;
                aVFpsMonitor.LIZ();
            }
        }

        @Override // X.InterfaceC705870Rfi
        public final void LIZLLL(boolean z) {
            List<C1097050eXs> list;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finishFlag Path:");
            sb.append(this.LIZ);
            sb.append(" flagName:");
            sb.append("ipm_fps_monitor_finish_ipm_default");
            C1DSY.LIZ(StringBuilderCache.release(sb));
            C2385751IKs c2385751IKsLJFF = LJFF();
            if (c2385751IKsLJFF != null && (list = c2385751IKsLJFF.LIZ) != null) {
                list.add(new C1097050eXs("ipm_fps_monitor_finish_ipm_default", this.LIZIZ));
            }
            if (z) {
                finish();
            }
        }

        @Override // X.InterfaceC705870Rfi
        public final void LIZIZ(String errorMsg, String str) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            this.LJFF.LIZIZ(-1L, this.LIZIZ, this.LIZ, errorMsg, str);
        }

        @Override // X.InterfaceC705870Rfi
        public final void param(String key, boolean z) {
            List<C705910Rfm> list;
            String str;
            Intrinsics.checkNotNullParameter(key, "key");
            C2385751IKs c2385751IKsLJFF = LJFF();
            if (c2385751IKsLJFF != null && (list = c2385751IKsLJFF.LIZIZ) != null) {
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                list.add(new C705910Rfm(key, str));
            }
        }

        @Override // X.InterfaceC705870Rfi
        public final void param(String key, long j) {
            List<C705910Rfm> list;
            Intrinsics.checkNotNullParameter(key, "key");
            C2385751IKs c2385751IKsLJFF = LJFF();
            if (c2385751IKsLJFF != null && (list = c2385751IKsLJFF.LIZIZ) != null) {
                list.add(new C705910Rfm(key, String.valueOf(j)));
            }
        }

        @Override // X.InterfaceC705870Rfi
        public final void param(String key, int i) {
            List<C705910Rfm> list;
            Intrinsics.checkNotNullParameter(key, "key");
            C2385751IKs c2385751IKsLJFF = LJFF();
            if (c2385751IKsLJFF != null && (list = c2385751IKsLJFF.LIZIZ) != null) {
                list.add(new C705910Rfm(key, String.valueOf(i)));
            }
        }

        @Override // X.InterfaceC705870Rfi
        public final void param(String key, String value) {
            List<C705910Rfm> list;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            C2385751IKs c2385751IKsLJFF = LJFF();
            if (c2385751IKsLJFF != null && (list = c2385751IKsLJFF.LIZIZ) != null) {
                list.add(new C705910Rfm(key, value));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x00f6  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0102  */
        @Override // X.InterfaceC705870Rfi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(java.lang.Object r19, java.lang.String r20) {
            /*
                Method dump skipped, instructions count: 284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.performance.ipm.RealMonitor.Builder.LIZ(java.lang.Object, java.lang.String):void");
        }

        /* JADX WARN: Type inference failed for: r10v0 */
        /* JADX WARN: Type inference failed for: r10v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r10v2 */
        /* JADX WARN: Type inference failed for: r10v3 */
        @Override // X.InterfaceC705870Rfi
        public final void step(String stepPointName, Long l) {
            long jLongValue;
            Object next;
            String str;
            Intrinsics.checkNotNullParameter(stepPointName, "stepPointName");
            if (LJFF() != null && this.LIZLLL.getValue() != null) {
                RealMonitor realMonitor = this.LJFF;
                C2385751IKs interactionInfo = LJFF();
                Intrinsics.checkNotNull(interactionInfo);
                C2385801IKx c2385801IKx = (C2385801IKx) this.LIZLLL.getValue();
                Intrinsics.checkNotNull(c2385801IKx);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = this.LIZIZ;
                }
                realMonitor.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addStep interaction:");
                sb.append(c2385801IKx.LIZ);
                sb.append(" stepPointName:");
                sb.append(stepPointName);
                C1DSY.LIZ(StringBuilderCache.release(sb));
                SuccessProbeMob successProbeMob = (SuccessProbeMob) realMonitor.LIZLLL.getValue();
                successProbeMob.getClass();
                Intrinsics.checkNotNullParameter(interactionInfo, "interactionInfo");
                String str2 = c2385801IKx.LIZ;
                ?? r10 = 1;
                if (interactionInfo.LJFF) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NewStepAfterReportFinish interactionName:");
                    sb2.append(str2);
                    sb2.append(" stepPointName:");
                    sb2.append(stepPointName);
                    C1DSY.LIZIZ(StringBuilderCache.release(sb2));
                } else {
                    for (C2385811IKy c2385811IKy : c2385801IKx.LIZIZ) {
                        if (c2385811IKy.LJIIJ) {
                            Iterator<T> it = c2385811IKy.LIZIZ.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((C1IL4) next).LIZ, stepPointName)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C1IL4 c1il4 = (C1IL4) next;
                            if (c1il4 != null) {
                                int i = 0;
                                if (c2385811IKy.LJFF || (c2385811IKy.LJ && (Intrinsics.areEqual(((C1IL4) CollectionsKt___CollectionsKt.first((List) c2385811IKy.LIZIZ)).LIZ, stepPointName) || Intrinsics.areEqual(((C1IL4) CollectionsKt___CollectionsKt.last((List) c2385811IKy.LIZIZ)).LIZ, stepPointName)))) {
                                    C2385791IKw c2385791IKw = interactionInfo.LJI.get(c2385811IKy.LIZ);
                                    if (c2385791IKw == null) {
                                        c2385791IKw = new C2385791IKw(null);
                                        interactionInfo.LJI.put(c2385811IKy.LIZ, c2385791IKw);
                                    }
                                    if (!c2385791IKw.LIZ && !c2385791IKw.LIZIZ.contains(stepPointName) && !c2385791IKw.LIZJ.contains(stepPointName)) {
                                        Iterator<C1IL4> it2 = c2385811IKy.LIZIZ.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                break;
                                            }
                                            if (Intrinsics.areEqual(it2.next().LIZ, stepPointName)) {
                                                if (i >= r10 && (str = c2385811IKy.LIZIZ.get(i - 1).LIZ) != null && !c2385791IKw.LIZIZ.contains(str)) {
                                                    if (c1il4.LIZIZ) {
                                                        c2385791IKw.LIZJ.add(stepPointName);
                                                    } else {
                                                        c2385791IKw.LIZ = r10;
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append("lost_probe ");
                                                        sb3.append(str2);
                                                        sb3.append(" skip_error step_point_name:");
                                                        sb3.append(stepPointName);
                                                        StringBuilderCache.release(sb3);
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("current_step_");
                                                        sb4.append(stepPointName);
                                                        CreativeMonitorExperiment.LJII(c2385801IKx.LJI, new RealMonitor$SuccessProbeMob$mobStepInterrupt$1(c2385811IKy, c2385791IKw, interactionInfo, "error_skip", jLongValue, StringBuilderCache.release(sb4), c2385801IKx));
                                                    }
                                                }
                                            } else {
                                                i++;
                                            }
                                        }
                                        successProbeMob.LIZ(c2385801IKx, c2385791IKw, interactionInfo, stepPointName, c2385811IKy, jLongValue);
                                        c2385801IKx = c2385801IKx;
                                        r10 = 1;
                                    }
                                } else {
                                    C2385791IKw c2385791IKw2 = interactionInfo.LJI.get(c2385811IKy.LIZ);
                                    if (c2385791IKw2 == null) {
                                        c2385791IKw2 = new C2385791IKw(null);
                                        interactionInfo.LJI.put(c2385811IKy.LIZ, c2385791IKw2);
                                    }
                                    c2385791IKw2.LIZIZ.add(stepPointName);
                                    if (Intrinsics.areEqual(((C1IL4) CollectionsKt___CollectionsKt.first((List) c2385811IKy.LIZIZ)).LIZ, stepPointName)) {
                                        successProbeMob.LIZIZ.invoke(c2385801IKx.LIZ, interactionInfo, c2385811IKy);
                                    }
                                }
                            }
                        }
                    }
                }
                if (!interactionInfo.LJ) {
                    interactionInfo.LJ = true;
                    CreativeMonitorExperiment.LJII(c2385801IKx.LIZ, new ALambdaS132S1200000_52(interactionInfo, stepPointName, c2385801IKx, 2));
                }
                interactionInfo.LIZ.add(new C1097050eXs(stepPointName, jLongValue));
                return;
            }
            if (!Intrinsics.areEqual(this.LJ, Boolean.FALSE)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("OnStepNotInPath interactionName:");
                sb5.append(this.LIZ);
                sb5.append(" stepPointName:");
                sb5.append(stepPointName);
                C1DSY.LIZIZ(StringBuilderCache.release(sb5));
            }
        }

        public Builder(RealMonitor realMonitor, String interactionName, long j) {
            Intrinsics.checkNotNullParameter(interactionName, "interactionName");
            this.LJFF = realMonitor;
            this.LIZ = interactionName;
            this.LIZIZ = j;
            this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS577S0200000_52(realMonitor, this, 14));
            this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS577S0200000_52(realMonitor, this, 13));
        }
    }

    public RealMonitor() {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C2385801IKx[]{new C2385801IKx("tool_perf_shoot", CollectionsKt__CollectionsKt.listOf((Object[]) new C2385811IKy[]{C1IL1.LIZ(C1IL1.LIZ(C1IL1.LIZ(C1IL1.LIZ(C1IL1.LIZ(C1IL1.LIZ(C1IL1.LIZ(C1IL0.LIZ(new C1IL0("camera_first_frame", 0.1f, 250), "click_next").LIZJ("prepare"), "start_activity", false, null, 6).LIZJ("feed_pause"), "activity_on_create", false, null, 6).LIZJ("activity_create"), "activity_on_start", false, null, 6).LIZJ("activity_start"), "activity_on_resume", false, null, 6).LIZJ("activity_resume"), "activity_resume_end", false, null, 6).LIZJ("first_do_frame"), "first_do_frame_end", false, null, 6).LIZJ("do_frame_to_camera_first_frame"), "camera_first_frame_end", true, null, 4).LIZ(), C1IL1.LIZ(C1IL1.LIZ(C1IL0.LIZ(new C1IL0("camera_detail", 0.0f, 254), "activity_on_create").LIZJ("create_to_open_camera"), "open_camera", false, PointType.EARLY, 2).LIZJ("open_camera_to_first_frame"), "camera_first_frame_end", false, null, 6).LIZ()}), true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"first_do_frame_end", "camera_first_frame_end"}), 114), new C2385801IKx("tool_perf_record_open_prop_slide_panel", CollectionsKt__CollectionsKt.listOf((Object[]) new C2385811IKy[]{C1IL1.LIZ(C1IL1.LIZ(C1IL1.LIZ(C1IL0.LIZ(new C1IL0("main_path", 0.1f, 250), "click_entrance").LIZJ("request_prop_list"), "request_prop_list_finish", false, null, 6).LIZJ("render_first_screen_icon"), "render_first_screen_icon_finish", false, null, 6).LIZJ("wait_apply_prop"), "apply_prop_finish", true, null, 4).LIZ(), C1IL1.LIZ(C1IL1.LIZ(C1IL0.LIZ(new C1IL0("apply_prop_path", 0.1f, 250), "request_prop_list_finish").LIZJ("download_prop"), "download_prop_finish", false, null, 6).LIZJ("apply_prop"), "apply_prop_finish", false, null, 6).LIZ(), C1IL1.LIZ(C1IL1.LIZ(C1IL0.LIZ(new C1IL0("panel_render_path", 0.1f, 250), "click_entrance").LIZJ("request_prop_list"), "request_prop_list_finish", false, null, 6).LIZJ("render_first_screen_icon"), "render_first_screen_icon_finish", false, null, 6).LIZ()}), false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"apply_prop_finish", "render_first_screen_icon_finish"}), 122), new C2385801IKx("tool_perf_start_record", CollectionsKt__CollectionsJVMKt.listOf(C1IL1.LIZ(C1IL1.LIZ(C1IL0.LIZ(new C1IL0("main_path", 0.1f, 250), "click_record").LIZJ("click_to_call_ve"), "call_ve", false, null, 6).LIZJ("ve_callback"), "ve_callback", false, null, 6).LIZ()), false, null, 250), new C2385801IKx("tool_perf_open_friends_daily_panel", CollectionsKt__CollectionsJVMKt.listOf(C1IL1.LIZ(C1IL1.LIZ(C1IL0.LIZ(new C1IL0("friends_daily_panel_first_frame", 0.1f, 250), "click_friends_daily_panel").LIZJ("load_friends_data"), "friends_data_load_finish", false, null, 6).LIZJ("sort_friends_data"), "friends_data_sort_finish", false, null, 6).LIZ()), false, null, 250), new C2385801IKx("tool_perf_friends_daily_panel_search", CollectionsKt__CollectionsJVMKt.listOf(C1IL1.LIZ(C1IL0.LIZ(new C1IL0("friends_daily_panel_search", 0.1f, 250), "friends_daily_search_start").LIZJ("load_search_result"), "friends_daily_search_finish", false, null, 6).LIZ()), false, null, 250), new C2385801IKx("tool_perf_record_open_album", CollectionsKt__CollectionsJVMKt.listOf(C2385821IKz.LIZIZ(C1IL1.LIZ(C1IL1.LIZ(C1IL1.LIZ(C1IL1.LIZ(C2385821IKz.LIZIZ(C1IL0.LIZ(new C1IL0("main_path", 0.1f, 250), "click_cover"), "record_component_pause").LIZJ("record_component_pause"), "album_scene_create", false, null, 6).LIZJ("album_scene_create"), "album_scene_resume_end", false, null, 6).LIZJ("album_panel_do_frame_and_wait_data"), "load_data_end", false, null, 6).LIZJ("render_first_image"), "render_first_image", false, null, 6), "render_all_image").LIZ()), false, null, 250), new C2385801IKx("tool_perf_record_apply_slide_panel_prop", CollectionsKt__CollectionsJVMKt.listOf(C2385821IKz.LIZIZ(C2385821IKz.LIZIZ(C2385821IKz.LIZIZ(C1IL0.LIZ(new C1IL0("main_path", 0.1f, 250), "start_client_apply"), "start_download"), "start_effect_apply"), "apply_finish").LIZ()), false, null, 250)});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(((C2385801IKx) obj).LIZ, obj);
        }
        this.LIZJ = linkedHashMap;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 183));
    }

    public final boolean LIZJ(String interactionName) {
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        C2385801IKx c2385801IKx = (C2385801IKx) ((LinkedHashMap) this.LIZJ).get(interactionName);
        if (c2385801IKx == null || !c2385801IKx.LJII) {
            return false;
        }
        return true;
    }

    /* loaded from: classes9.dex */
    public final class MultiBuilder implements InterfaceC705880Rfj {
        public final long LIZ;

        public MultiBuilder(long j) {
            this.LIZ = j;
        }

        @Override // X.InterfaceC705880Rfj
        public final void LIZ(String interactionName, String cancelReason) {
            Intrinsics.checkNotNullParameter(interactionName, "interactionName");
            Intrinsics.checkNotNullParameter(cancelReason, "cancelReason");
            if (!RealMonitor.this.LIZJ(interactionName)) {
                return;
            }
            RealMonitor.this.LIZ(this.LIZ, interactionName, cancelReason);
        }

        @Override // X.InterfaceC705880Rfj
        public final void LIZIZ(String interactionName, Function1<? super InterfaceC705870Rfi, Unit> builder) {
            Intrinsics.checkNotNullParameter(interactionName, "interactionName");
            Intrinsics.checkNotNullParameter(builder, "builder");
            if (!RealMonitor.this.LIZJ(interactionName)) {
                return;
            }
            RealMonitor.this.LIZLLL(this.LIZ, interactionName, builder);
        }

        @Override // X.InterfaceC705880Rfj
        public final void step(String interactionName, String stepPointName, Long l) {
            Intrinsics.checkNotNullParameter(interactionName, "interactionName");
            Intrinsics.checkNotNullParameter(stepPointName, "stepPointName");
            if (!RealMonitor.this.LIZJ(interactionName)) {
                return;
            }
            RealMonitor.this.LIZLLL(this.LIZ, interactionName, new ALambdaS141S1100000_16(stepPointName, l, 31));
        }
    }

    public static final class SuccessProbeMob {
        public final Map<String, C2385801IKx> LIZ;
        public final Function3<String, C2385751IKs, C2385811IKy, Unit> LIZIZ;

        /* JADX WARN: Multi-variable type inference failed */
        public SuccessProbeMob(Map<String, C2385801IKx> allInteractionConfig, Function3<? super String, ? super C2385751IKs, ? super C2385811IKy, Unit> onPathStepStart) {
            Intrinsics.checkNotNullParameter(allInteractionConfig, "allInteractionConfig");
            Intrinsics.checkNotNullParameter(onPathStepStart, "onPathStepStart");
            this.LIZ = allInteractionConfig;
            this.LIZIZ = onPathStepStart;
        }

        public final void LIZIZ(String interactionName, C2385751IKs interactionInfo, long j, String pointType) {
            Intrinsics.checkNotNullParameter(interactionName, "interactionName");
            Intrinsics.checkNotNullParameter(interactionInfo, "interactionInfo");
            Intrinsics.checkNotNullParameter(pointType, "pointType");
            if (interactionInfo.LJFF) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FinishAfterReportFinish interactionName:");
                sb.append(interactionName);
                sb.append(" pointType:");
                sb.append(pointType);
                C1DSY.LIZIZ(StringBuilderCache.release(sb));
                return;
            }
            boolean z = true;
            interactionInfo.LJFF = true;
            C2385801IKx c2385801IKx = this.LIZ.get(interactionName);
            Intrinsics.checkNotNull(c2385801IKx);
            C2385801IKx c2385801IKx2 = c2385801IKx;
            Iterator<T> it = interactionInfo.LJI.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!((C2385791IKw) entry.getValue()).LIZ) {
                    ((C2385791IKw) entry.getValue()).LIZ = z;
                    for (C2385811IKy c2385811IKy : c2385801IKx2.LIZIZ) {
                        if (Intrinsics.areEqual(c2385811IKy.LIZ, entry.getKey())) {
                            if (c2385811IKy.LJIIJ && (c2385811IKy.LJFF || c2385811IKy.LJ)) {
                                CreativeMonitorExperiment.LJII(c2385801IKx2.LJI, new RealMonitor$SuccessProbeMob$mobStepInterrupt$1(c2385811IKy, (C2385791IKw) entry.getValue(), interactionInfo, pointType, j, null, c2385801IKx2));
                                z = true;
                            }
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
        }

        public final void LIZ(final C2385801IKx c2385801IKx, final C2385791IKw c2385791IKw, final C2385751IKs c2385751IKs, final String currentPointName, final C2385811IKy c2385811IKy, final long j) {
            C1IL4 c1il4;
            String str;
            CreativeMonitorExperiment.LJII(c2385801IKx.LJI, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.performance.ipm.RealMonitor$SuccessProbeMob$mobNormalStep$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String str2;
                    String strRelease;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("ipm_path_name", c2385811IKy.LIZ);
                    creativeMobEvent.appendParam("ipm_step_point_name", currentPointName);
                    if (Intrinsics.areEqual(((C1IL4) CollectionsKt___CollectionsKt.first((List) c2385811IKy.LIZIZ)).LIZ, currentPointName)) {
                        this.LIZIZ.invoke(c2385801IKx.LIZ, c2385751IKs, c2385811IKy);
                        str2 = "normal_start";
                    } else if (Intrinsics.areEqual(((C1IL4) CollectionsKt___CollectionsKt.last((List) c2385811IKy.LIZIZ)).LIZ, currentPointName)) {
                        c2385791IKw.LIZ = true;
                        str2 = "normal_end";
                    } else {
                        str2 = "normal_mid";
                    }
                    creativeMobEvent.appendParam("ipm_step_event_type", str2);
                    C2385811IKy c2385811IKy2 = c2385811IKy;
                    if (c2385811IKy2.LJFF) {
                        strRelease = "step_success_probe";
                    } else {
                        strRelease = null;
                    }
                    if (c2385811IKy2.LJ && (Intrinsics.areEqual(str2, "normal_start") || Intrinsics.areEqual(str2, "normal_end"))) {
                        if (strRelease == null) {
                            strRelease = "path_success_probe";
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append(",path_success_probe");
                            strRelease = StringBuilderCache.release(sb);
                        }
                    }
                    creativeMobEvent.appendParam("ipm_mob_type", strRelease);
                    creativeMobEvent.appendParam("ipm_dur_to_last_step", j - c2385791IKw.LIZ(c2385751IKs).LIZIZ);
                    creativeMobEvent.appendParam("ipm_dur_to_start_step", j - c2385791IKw.LIZIZ(c2385751IKs).LIZIZ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c2385801IKx.LIZ);
                    sb2.append(' ');
                    sb2.append(c2385811IKy.LIZ);
                    sb2.append(" normal step_point_name:");
                    sb2.append(currentPointName);
                    StringBuilderCache.release(sb2);
                    List<C705910Rfm> list = c2385751IKs.LIZIZ;
                    C2385801IKx c2385801IKx2 = c2385801IKx;
                    C2385811IKy c2385811IKy3 = c2385811IKy;
                    for (C705910Rfm c705910Rfm : list) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(c2385801IKx2.LIZ);
                        sb3.append(' ');
                        sb3.append(c2385811IKy3.LIZ);
                        sb3.append(" params key:");
                        sb3.append(c705910Rfm.LIZ);
                        sb3.append(" value:");
                        sb3.append(c705910Rfm.LIZIZ);
                        StringBuilderCache.release(sb3);
                        creativeMobEvent.appendParam(c705910Rfm.LIZ, c705910Rfm.LIZIZ);
                    }
                    List<C705910Rfm> list2 = c2385751IKs.LIZLLL;
                    C2385801IKx c2385801IKx3 = c2385801IKx;
                    C2385811IKy c2385811IKy4 = c2385811IKy;
                    for (C705910Rfm c705910Rfm2 : list2) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(c2385801IKx3.LIZ);
                        sb4.append(' ');
                        sb4.append(c2385811IKy4.LIZ);
                        sb4.append(" errorInfo type:");
                        sb4.append(c705910Rfm2.LIZ);
                        sb4.append(" msg:");
                        sb4.append(c705910Rfm2.LIZIZ);
                        StringBuilderCache.release(sb4);
                        creativeMobEvent.appendParam(c705910Rfm2.LIZ, c705910Rfm2.LIZIZ);
                    }
                    return Unit.INSTANCE;
                }
            });
            c2385791IKw.LIZIZ.add(currentPointName);
            if (c2385811IKy.LJFF && (!c2385791IKw.LIZJ.isEmpty())) {
                Intrinsics.checkNotNullParameter(currentPointName, "currentPointName");
                Iterator<C1IL4> it = c2385811IKy.LIZIZ.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LIZ, currentPointName)) {
                        if (i >= 0 && (c1il4 = (C1IL4) CollectionsKt___CollectionsKt.getOrNull(c2385811IKy.LIZIZ, i + 1)) != null && (str = c1il4.LIZ) != null && c2385791IKw.LIZJ.contains(str)) {
                            c2385791IKw.LIZJ.remove(str);
                            LIZ(c2385801IKx, c2385791IKw, c2385751IKs, str, c2385811IKy, j);
                            return;
                        }
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public final void LIZLLL(long j, String interactionName, Function1 builder) {
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.invoke(new Builder(this, interactionName, j));
    }

    public final void LIZ(long j, String interactionName, String cancelReason) {
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(cancelReason, "cancelReason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel interaction:");
        sb.append(interactionName);
        sb.append(" cancelReason:");
        sb.append(cancelReason);
        C1DSY.LIZ(StringBuilderCache.release(sb));
        C2385751IKs c2385751IKs = (C2385751IKs) ((LinkedHashMap) this.LIZ).get(interactionName);
        if (c2385751IKs == null) {
            return;
        }
        List<C705910Rfm> list = c2385751IKs.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cancel_reason_");
        sb2.append(cancelReason);
        list.add(new C705910Rfm("ipm_error_msg", StringBuilderCache.release(sb2)));
        ((SuccessProbeMob) this.LIZLLL.getValue()).LIZIZ(interactionName, c2385751IKs, j, "cancel");
        Object obj = ((LinkedHashMap) this.LIZJ).get(interactionName);
        Intrinsics.checkNotNull(obj);
        LJ(this, c2385751IKs, (C2385801IKx) obj, "cancel", Long.valueOf(j), 16);
    }

    public final void LIZIZ(long j, long j2, String interactionName, String errorMsg, String str) {
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed interaction:");
        sb.append(interactionName);
        sb.append(" errorMsg:");
        sb.append(errorMsg);
        C1DSY.LIZ(StringBuilderCache.release(sb));
        C2385751IKs c2385751IKs = (C2385751IKs) ((LinkedHashMap) this.LIZ).get(interactionName);
        if (c2385751IKs == null) {
            return;
        }
        c2385751IKs.LIZLLL.add(new C705910Rfm("ipm_error_msg", errorMsg));
        c2385751IKs.LIZLLL.add(new C705910Rfm("ipm_error_code", String.valueOf(j)));
        if (str != null) {
            c2385751IKs.LIZLLL.add(new C705910Rfm("ipm_error_task", str));
        }
        ((SuccessProbeMob) this.LIZLLL.getValue()).LIZIZ(interactionName, c2385751IKs, j2, "failed");
        Object obj = ((LinkedHashMap) this.LIZJ).get(interactionName);
        Intrinsics.checkNotNull(obj);
        LJ(this, c2385751IKs, (C2385801IKx) obj, "failed", Long.valueOf(j2), 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0332  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final com.ss.android.ugc.aweme.shortvideo.performance.ipm.RealMonitor r29, final X.C2385751IKs r30, final X.C2385801IKx r31, final java.lang.String r32, java.lang.Long r33, int r34) {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.performance.ipm.RealMonitor.LJ(com.ss.android.ugc.aweme.shortvideo.performance.ipm.RealMonitor, X.1IKs, X.1IKx, java.lang.String, java.lang.Long, int):void");
    }
}
