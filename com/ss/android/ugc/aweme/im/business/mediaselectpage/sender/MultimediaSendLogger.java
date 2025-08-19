package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender;

import X.AbstractC1744530vOC;
import X.C1733220v5x;
import X.C1736770vBg;
import X.C1737400vCh;
import X.C1737420vCj;
import X.C1738990vFG;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1866710yZG;
import android.os.Handler;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.MultimediaSendLogger;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingsMultimediaTrackOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.media.photo.LivePhotoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes29.dex */
public final class MultimediaSendLogger {
    public static final MultimediaSendLogger LIZ = new MultimediaSendLogger();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(432));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(431));

    public static Map LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = (Map) GsonUtil.LJFF(C1754050vdY.LJ().LIZIZ.getString("key_media_task_mob_info", ""), new TypeToken<Map<String, ? extends C1738990vFG>>() { // from class: X.088e
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.sender.MultimediaSendLogger", "loadTaskMonInfo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            C1754050vdY.LJ().LIZIZ.storeString("key_media_task_mob_info", "");
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Map mapEmptyMap = (Map) objCreateFailure;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.toMutableMap(mapEmptyMap);
    }

    public static void LIZLLL(final C1738990vFG task) {
        Handler handler;
        Intrinsics.checkNotNullParameter(task, "task");
        if (SettingsMultimediaTrackOpt.LIZ() && (handler = (Handler) LIZJ.getValue()) != null) {
            handler.post(new Runnable() { // from class: X.0vFD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeSendTask : ");
                    sb.append(task);
                    IMLog.i("MultimediaSendLogger", StringBuilderCache.release(sb));
                    MultimediaSendLogger multimediaSendLogger = MultimediaSendLogger.LIZ;
                    C1738990vFG c1738990vFG = task;
                    multimediaSendLogger.getClass();
                    Map mapLIZ = MultimediaSendLogger.LIZ();
                    TypeIntrinsics.asMutableMap(mapLIZ).remove(c1738990vFG.LJ());
                    MultimediaSendLogger.LJ(mapLIZ);
                }
            });
        }
    }

    public static void LJ(Map map) {
        Object objCreateFailure;
        try {
            C1754050vdY.LJ().LIZIZ.storeString("key_media_task_mob_info", GsonUtil.LJIIJJI(map));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.sender.MultimediaSendLogger", "storeTaskMobInfo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            C1754050vdY.LJ().LIZIZ.storeString("key_media_task_mob_info", "");
        }
    }

    public static void LIZJ(AbstractC1744530vOC stage) {
        String string;
        C1737400vCh c1737400vCh;
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(stage, "stage");
        if ((((Number) SettingsMultimediaTrackOpt.LIZ.getValue()).intValue() & 2) == 2) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("stage", stage.LIZ);
            C1737420vCj c1737420vCj = stage.LIZIZ.LIZIZ;
            if (!(c1737420vCj instanceof C1737400vCh) || (c1737400vCh = (C1737400vCh) c1737420vCj) == null || (baseContent = c1737400vCh.LJFF) == null || (string = Integer.valueOf(C1736770vBg.LJIIIIZZ(baseContent)).toString()) == null) {
                string = "";
            }
            pairArr[1] = TuplesKt.to("real_message_type", string);
            C1866710yZG.LJFF("im_multimedia_send_stage", MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    public static C1738990vFG LIZIZ(String fileType, String scene, C1733220v5x content, ChangeMediaParam changeMediaParam) {
        String str;
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(content, "content");
        if (!SettingsMultimediaTrackOpt.LIZ()) {
            return null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", fileType);
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
        c1849320y7D.LJIL(C1736770vBg.LJIIIIZZ(content), "real_message_type");
        if (changeMediaParam instanceof PhotoParam) {
            if (changeMediaParam instanceof LivePhotoParam) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c1849320y7D.LJJIFFI("is_live_photo", str);
        }
        C1866710yZG.LJFF("im_send_attachment", c1849320y7D.builder());
        if (!SettingsMultimediaTrackOpt.LIZ()) {
            return null;
        }
        final C1738990vFG c1738990vFG = new C1738990vFG(Integer.valueOf(Process.myPid()), UUID.randomUUID().toString(), fileType, Integer.valueOf(C1736770vBg.LJIIIIZZ(content)), Boolean.valueOf(changeMediaParam instanceof LivePhotoParam), scene);
        LIZ.getClass();
        Handler handler = (Handler) LIZJ.getValue();
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.0vFE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("putSendTask : ");
                    sb.append(c1738990vFG);
                    IMLog.i("MultimediaSendLogger", StringBuilderCache.release(sb));
                    MultimediaSendLogger multimediaSendLogger = MultimediaSendLogger.LIZ;
                    C1738990vFG c1738990vFG2 = c1738990vFG;
                    multimediaSendLogger.getClass();
                    Map mapLIZ = MultimediaSendLogger.LIZ();
                    String strLJ = c1738990vFG2.LJ();
                    if (strLJ != null) {
                        mapLIZ.put(strLJ, c1738990vFG2);
                    }
                    MultimediaSendLogger.LJ(mapLIZ);
                }
            });
        }
        return c1738990vFG;
    }
}
