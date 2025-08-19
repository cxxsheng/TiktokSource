package com.ss.android.ugc.aweme.utils;

import X.C425790Gg2;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditorMobHelper {
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static String LJ = "";
    public static long LJFF;
    public static long LJI;
    public static long LJII;

    @JvmStatic
    public static final void LIZIZ() {
        LIZIZ = "";
        LIZJ = "";
        LJ = "";
        LJFF = 0L;
        LJII = 0L;
        LJI = 0L;
    }

    public static Map LIZ() {
        HashMap map = new HashMap();
        map.put("editor_creation_id", LIZ);
        map.put("editor_shoot_way", LIZIZ);
        map.put("editor_enter_from", LIZJ);
        map.put("editor_content_type", LIZLLL);
        return map;
    }

    @JvmStatic
    public static final void LJIIIIZZ(VideoPublishEditModel model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJI = jCurrentTimeMillis;
        long j = LJFF;
        if (j > 0) {
            long j2 = jCurrentTimeMillis - j;
            LJFF = 0L;
            Map mapLIZ = LIZ();
            HashMap map = (HashMap) mapLIZ;
            map.put("enter_show_duration", String.valueOf(j2));
            if (model.isImageEditMode()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("editor_is_images_album", str);
            LJII("editor_enter_show_event", mapLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showEditor: shootWay=");
            sb.append(LIZIZ);
            sb.append(", contentType=");
            sb.append(LIZLLL);
            sb.append(", enterFrom=");
            sb.append(LIZJ);
            sb.append(", uiFirstFrameTime=");
            sb.append(j2);
            StringBuilderCache.release(sb);
        }
    }

    public static void LJII(String str, final Map map) {
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.utils.EditorMobHelper$sendMobEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(map);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJI(String scene, String extra) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LJII("editor_choose_photo_fail", MapsKt__MapsKt.mutableMapOf(C425790Gg2.LIZ(scene, Scene.SCENE_SERVICE), C425790Gg2.LIZ(extra, MiPushMessage.KEY_EXTRA)));
    }

    @JvmStatic
    public static final void LJFF(int i, int i2, Throwable th) {
        Map mapLIZ = LIZ();
        HashMap map = (HashMap) mapLIZ;
        map.put("editor_impl_type", LJ);
        map.put("editor_ve_aweme_type", String.valueOf(i));
        map.put("editor_ve_init_return_code", String.valueOf(i2));
        map.put("editor_ve_init_unknown_err", Log.getStackTraceString(th));
        LJII("editor_ve_init_event", mapLIZ);
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2, String str3, String str4) {
        if (str == null) {
            str = "";
        }
        LIZ = str;
        if (str2 == null) {
            str2 = "";
        }
        LIZIZ = str2;
        LIZJ = str4;
        if (str3 == null) {
            str3 = "";
        }
        LIZLLL = str3;
        LJFF = System.currentTimeMillis();
        LJII("editor_enter_event", LIZ());
    }

    @JvmStatic
    public static final void LJ(VideoPublishEditModel model, String exitType, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = LJI;
        long jCurrentTimeMillis2 = 0;
        if (j > 0) {
            LJII += jCurrentTimeMillis - j;
        }
        Map mapLIZ = LIZ();
        HashMap map = (HashMap) mapLIZ;
        map.put("editor_impl_type", LJ);
        map.put("editor_stay_duration", String.valueOf(LJII));
        map.put("editor_ve_aweme_type", String.valueOf(model.getDraftType()));
        map.put("editor_exit_type", exitType);
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("editor_has_modified", obj);
        if (!model.isImageEditMode()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("editor_is_images_album", obj2);
        if (!z2) {
            str = "0";
        }
        map.put("editor_is_real_exit", str);
        LJII("editor_exit_event", mapLIZ);
        if (!z2) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        }
        LJI = jCurrentTimeMillis2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(java.lang.String r6, int r7, int r8, java.util.List<? extends com.ss.android.ugc.aweme.mediachoose.helper.MediaModel> r9, X.C0QLQ r10) {
        /*
            java.lang.String r0 = "selectMediaModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "mediaProcessImpl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            if (r6 != 0) goto Le
            java.lang.String r6 = ""
        Le:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZ = r6
            java.lang.String r6 = "smart_video_upload"
            java.lang.String r5 = "ai_upload"
            r4 = 5
            java.lang.String r3 = "upload"
            if (r7 == 0) goto L72
            r0 = 2
            if (r7 == r0) goto L67
            if (r7 == r4) goto L5c
            r0 = 14
            if (r7 == r0) goto L55
            r0 = 16
            if (r7 == r0) goto L4a
            r0 = 19
            if (r7 == r0) goto L72
            r0 = 21
            if (r7 == r0) goto L55
            r0 = 29
            if (r7 == r0) goto L72
            r0 = 24
            if (r7 == r0) goto L72
            r0 = 25
            if (r7 == r0) goto L72
        L3a:
            long r0 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LJFF = r0
            java.util.Map r1 = LIZ()
            java.lang.String r0 = "editor_enter_event"
            LJII(r0, r1)
            return
        L4a:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZIZ = r3
            java.lang.String r0 = "duet_video"
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZLLL = r0
            java.lang.String r0 = "duet_shoot"
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZJ = r0
            goto L3a
        L55:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZIZ = r3
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZLLL = r5
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZJ = r6
            goto L3a
        L5c:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZIZ = r3
            java.lang.String r0 = "jianying_mv"
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZLLL = r0
            java.lang.String r0 = "cut_same"
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZJ = r0
            goto L3a
        L67:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZIZ = r3
            java.lang.String r0 = "mv"
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZLLL = r0
            java.lang.String r0 = "mv_upload"
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZJ = r0
            goto L3a
        L72:
            java.lang.String r2 = "video"
            r1 = 1
            if (r8 == r1) goto Lb8
            r0 = 4
            if (r8 == r0) goto L9b
            if (r8 == r4) goto L92
            r0 = 6
            if (r8 == r0) goto L89
            r0 = 7
            if (r8 != r0) goto L3a
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZIZ = r3
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZLLL = r5
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZJ = r6
            goto L3a
        L89:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZIZ = r3
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZLLL = r2
            java.lang.String r0 = "video_upload_opt"
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZJ = r0
            goto L3a
        L92:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZIZ = r3
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZLLL = r2
            java.lang.String r0 = "single_video_upload"
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZJ = r0
            goto L3a
        L9b:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZIZ = r3
            int r0 = r9.size()
            if (r0 != r1) goto Lb5
            java.lang.String r0 = "photo_mv_single_upload"
        La5:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZJ = r0
            int r0 = r9.size()
            if (r0 != r1) goto Lb2
            java.lang.String r0 = "photo_canvas"
        Laf:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZLLL = r0
            goto L3a
        Lb2:
            java.lang.String r0 = "photo_mv"
            goto Laf
        Lb5:
            java.lang.String r0 = "photo_mv_multi_upload"
            goto La5
        Lb8:
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZIZ = r3
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZLLL = r2
            java.lang.String r0 = "video_upload"
            com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZJ = r0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.EditorMobHelper.LIZLLL(java.lang.String, int, int, java.util.List, X.0QLQ):void");
    }
}
