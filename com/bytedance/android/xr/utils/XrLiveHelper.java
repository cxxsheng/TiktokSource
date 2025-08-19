package com.bytedance.android.xr.utils;

import X.C1820190xME;
import X.C1822620xQ9;
import X.InterfaceC1819490xL6;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.VoipRoomInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrLiveHelper;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS0S1401100_36;
import kotlin.jvm.internal.ALambdaS6S1301000_36;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrLiveHelper {
    public static WeakReference<Dialog> LIZJ;
    public static final XrLiveHelper LIZ = new XrLiveHelper();
    public static ExitWatchLiveStats LIZIZ = ExitWatchLiveStats.IDLE;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(185));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(188));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(186));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(187));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExitLiveScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExitLiveScene[] $VALUES;
        public static final ExitLiveScene ACCEPT_CALLING_PUSH;
        public static final ExitLiveScene CLICK_BACKGROUND_NOTIFICATION;
        public static final ExitLiveScene CLICK_OFFSITE_PUSH;
        public static final ExitLiveScene CLICK_OPEN_CALL;
        public static final ExitLiveScene MISS_CALL_GREEN_BTN;
        public static final ExitLiveScene MISS_CALL_WHITE_CONTENT;

        public static EnumEntries<ExitLiveScene> getEntries() {
            return $ENTRIES;
        }

        public static ExitLiveScene[] values() {
            return (ExitLiveScene[]) $VALUES.clone();
        }

        static {
            ExitLiveScene exitLiveScene = new ExitLiveScene("ACCEPT_CALLING_PUSH", 0);
            ACCEPT_CALLING_PUSH = exitLiveScene;
            ExitLiveScene exitLiveScene2 = new ExitLiveScene("CLICK_BACKGROUND_NOTIFICATION", 1);
            CLICK_BACKGROUND_NOTIFICATION = exitLiveScene2;
            ExitLiveScene exitLiveScene3 = new ExitLiveScene("CLICK_OFFSITE_PUSH", 2);
            CLICK_OFFSITE_PUSH = exitLiveScene3;
            ExitLiveScene exitLiveScene4 = new ExitLiveScene("MISS_CALL_GREEN_BTN", 3);
            MISS_CALL_GREEN_BTN = exitLiveScene4;
            ExitLiveScene exitLiveScene5 = new ExitLiveScene("MISS_CALL_WHITE_CONTENT", 4);
            MISS_CALL_WHITE_CONTENT = exitLiveScene5;
            ExitLiveScene exitLiveScene6 = new ExitLiveScene("CLICK_OPEN_CALL", 5);
            CLICK_OPEN_CALL = exitLiveScene6;
            ExitLiveScene[] exitLiveSceneArr = {exitLiveScene, exitLiveScene2, exitLiveScene3, exitLiveScene4, exitLiveScene5, exitLiveScene6};
            $VALUES = exitLiveSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(exitLiveSceneArr);
        }

        public static ExitLiveScene valueOf(String str) {
            return (ExitLiveScene) Enum.valueOf(ExitLiveScene.class, str);
        }

        public ExitLiveScene(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ExitWatchLiveStats {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExitWatchLiveStats[] $VALUES;
        public static final ExitWatchLiveStats IDLE;
        public static final ExitWatchLiveStats TRYING;

        public static EnumEntries<ExitWatchLiveStats> getEntries() {
            return $ENTRIES;
        }

        public static ExitWatchLiveStats[] values() {
            return (ExitWatchLiveStats[]) $VALUES.clone();
        }

        static {
            ExitWatchLiveStats exitWatchLiveStats = new ExitWatchLiveStats("IDLE", 0);
            IDLE = exitWatchLiveStats;
            ExitWatchLiveStats exitWatchLiveStats2 = new ExitWatchLiveStats("TRYING", 1);
            TRYING = exitWatchLiveStats2;
            ExitWatchLiveStats[] exitWatchLiveStatsArr = {exitWatchLiveStats, exitWatchLiveStats2};
            $VALUES = exitWatchLiveStatsArr;
            $ENTRIES = EnumEntriesKt.enumEntries(exitWatchLiveStatsArr);
        }

        public static ExitWatchLiveStats valueOf(String str) {
            return (ExitWatchLiveStats) Enum.valueOf(ExitWatchLiveStats.class, str);
        }

        public ExitWatchLiveStats(String str, int i) {
        }
    }

    public static boolean LIZJ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public final void LJ(Function0<Unit> startVoip) {
        Intrinsics.checkNotNullParameter(startVoip, "startVoip");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        xrRtcLogger.LJI("XrLiveHelper", "startVoipRunnableCheck.");
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        if (XrHostUtils.LIZLLL().isAudienceLinkEngineOn()) {
            xrRtcLogger.LJI("XrLiveHelper", "startVoipRunnableCheck..");
            ExitLiveScene exitLiveScene = ExitLiveScene.CLICK_OPEN_CALL;
            ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(startVoip, (Function0<Unit>) 69);
            getClass();
            LIZ(exitLiveScene, false, aLambdaS920S0100000_36, null);
            return;
        }
        startVoip.invoke();
    }

    public static void LIZLLL(int i, long j, String exitScene, boolean z) throws JSONException {
        String roomId;
        Integer callType;
        boolean z2;
        Object obj;
        Lazy lazy = RoomInfoUtils.LIZ;
        XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
        String source = null;
        if ((xrRoomInfoLIZ instanceof VoipRoomInfo) && xrRoomInfoLIZ != null) {
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            ServerRoom serverRoom = xrRoomInfoLIZ.LIZJ;
            if (serverRoom != null) {
                roomId = serverRoom.getRoomId();
            } else {
                roomId = null;
            }
            int i2 = (int) j;
            ServerRoom serverRoom2 = xrRoomInfoLIZ.LIZJ;
            if (serverRoom2 != null) {
                callType = serverRoom2.getCallType();
            } else {
                callType = null;
            }
            String strLJI = XrRtcMonitorHelper.LJI(callType);
            XrEvnModel xrEvnModel = xrRoomInfoLIZ.LJI;
            if (xrEvnModel != null) {
                source = xrEvnModel.getSource();
            }
            if (xrRoomInfoLIZ.LIZ == RoomRole.CALLER) {
                z2 = true;
            } else {
                z2 = false;
            }
            String strLJIIIIZZ = XrRtcMonitorHelper.LJIIIIZZ(z2);
            String strLJII = XrRtcMonitorHelper.LJII(xrRoomInfoLIZ.LIZJ);
            String str = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            if (!XQContextImpl.LJIIIIZZ().isAppForeground()) {
                str = ProfileManager.VERSION;
            }
            String strLIZJ = XrRtcMonitorHelper.LIZJ();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            Intrinsics.checkNotNullParameter(exitScene, "exitScene");
            if (roomId != null) {
                try {
                    jSONObject.put("room_id", roomId);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1exiliv", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            jSONObject.put("duration", i2);
            jSONObject.put("chat_type", strLJI);
            jSONObject.put("rtc_user_role", strLJIIIIZZ);
            if (strLJII != null) {
                jSONObject.put("rtc_media_type", strLJII);
                jSONObject2.put("rtc_media_type", strLJII);
            }
            if (source != null) {
                jSONObject.put("source", source);
            }
            if (strLIZJ != null) {
                jSONObject.put("event_page", strLIZJ);
            }
            jSONObject.put("is_success", obj);
            jSONObject.put("is_background", str);
            jSONObject.put("exit_scene", exitScene);
            jSONObject.put("exit_method", i);
            xrRtcMonitorHelper.getClass();
            XrRtcMonitorHelper.LJJJI("video_call_dev_exit_live", jSONObject, jSONObject2, null);
        }
    }

    public static void LIZ(ExitLiveScene scene, boolean z, final Function1 onSuccess, Function0 function0) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Lazy lazy = RoomInfoUtils.LIZ;
        boolean zLJ = RoomInfoUtils.LJ();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exitWatchLiveForVoip, scene=");
        sb.append(scene);
        sb.append(", exitStatus=");
        sb.append(LIZIZ);
        sb.append(", isRoughExit=");
        sb.append(LIZJ());
        sb.append(", useSyncExit=");
        sb.append(z);
        sb.append(", stack=");
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        sb.append(ArraysKt___ArraysKt.toList(activityStack));
        sb.append(", isWatchLiveScene=");
        sb.append(zLJ);
        sb.append(",waitExitWatchLiveTimeout=");
        Lazy lazy2 = LJ;
        sb.append(((Number) lazy2.getValue()).longValue());
        xrRtcLogger.LJI("XrLiveHelper", StringBuilderCache.release(sb));
        if (!zLJ) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getFormat().inFormatLiveRoom()) {
                platformAbility.getFormat().exitFormatLiveRoom(new ALambdaS842S0100000_11(onSuccess, (Function1<? super Bundle, Unit>) 6));
                return;
            } else if (platformAbility.getFormat().LIZJ()) {
                platformAbility.getFormat().LIZIZ(new ALambdaS842S0100000_11(onSuccess, (Function1<? super Bundle, Unit>) 7));
                return;
            } else {
                onSuccess.invoke(null);
                return;
            }
        }
        ExitWatchLiveStats exitWatchLiveStats = LIZIZ;
        ExitWatchLiveStats exitWatchLiveStats2 = ExitWatchLiveStats.TRYING;
        if (exitWatchLiveStats == exitWatchLiveStats2) {
            return;
        }
        final Bundle bundle = new Bundle();
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        bundle.putString("event_page", XrRtcMonitorHelper.LIZJ());
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        switch (C1820190xME.LIZ[scene.ordinal()]) {
            case 1:
                str = "accept_call";
                break;
            case 2:
                str = "background_notification";
                break;
            case 3:
                str = "off_site_push";
                break;
            case 4:
                str = "click_miss_call";
                break;
            case 5:
                str = "miss_call_to_im";
                break;
            case 6:
                str = "open_voip";
                break;
            default:
                str = "";
                break;
        }
        if (LIZJ()) {
            i = 1;
        } else {
            i = 2;
        }
        LIZIZ = exitWatchLiveStats2;
        if (z) {
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            final String str2 = str;
            final int i2 = i;
            XrHostUtils.LIZ(LIZJ(), new Function0<Unit>() { // from class: com.bytedance.android.xr.utils.XrLiveHelper$exitWatchLiveForVoip$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    XrLiveHelper xrLiveHelper = XrLiveHelper.LIZ;
                    XrLiveHelper.LIZIZ = XrLiveHelper.ExitWatchLiveStats.IDLE;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("exitWatchLiveForVoip, sync exit, onSuccess, consume=");
                    sb2.append(jElapsedRealtime2);
                    xrRtcLogger2.LJI("XrLiveHelper", StringBuilderCache.release(sb2));
                    XrLiveHelper xrLiveHelper2 = XrLiveHelper.LIZ;
                    XrLiveHelper.LIZLLL(i2, jElapsedRealtime2, str2, true);
                    onSuccess.invoke(bundle);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS6S1301000_36(scene, (ExitLiveScene) booleanRef, (Ref.BooleanRef) str, (String) i, (int) function0, (Function0<Unit>) 2));
        Lazy lazy4 = LJFF;
        ((Handler) lazy4.getValue()).post((Runnable) LJI.getValue());
        ((Handler) lazy4.getValue()).postDelayed((Runnable) lazy3.getValue(), ((Number) lazy2.getValue()).longValue());
        C1822620xQ9.LIZJ(new ALambdaS0S1401100_36(jElapsedRealtime, booleanRef, str, i, onSuccess, bundle, lazy3, 2));
    }
}
