package com.bytedance.android.livesdk.performance;

import X.C026G;
import X.C06KR;
import X.C1616040s2x;
import X.C1616060s2z;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IDegradeTask;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveFloatWindowDegradeManager implements IFloatWindowDegradeManager {
    public static final C1616060s2z Companion = new Object() { // from class: X.0s2z
    };
    public int level;
    public final ConcurrentHashMap<Integer, IDegradeTask> mDegradeTaskMap = new ConcurrentHashMap<>();
    public final Lazy mDegradeTriggerPage1$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(13));
    public final Lazy mDegradeTriggerPage2$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(14));
    public final Lazy mDegradeTriggerPage3$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(15));
    public Disposable timeDisposable;

    private final boolean hasFlag(int i, int i2) {
        return (i & i2) == i2;
    }

    private final void resetFlag() {
        this.level = 0;
    }

    public final CopyOnWriteArraySet<String> getMDegradeTriggerPage1() {
        return (CopyOnWriteArraySet) this.mDegradeTriggerPage1$delegate.getValue();
    }

    public final CopyOnWriteArraySet<String> getMDegradeTriggerPage2() {
        return (CopyOnWriteArraySet) this.mDegradeTriggerPage2$delegate.getValue();
    }

    public final CopyOnWriteArraySet<String> getMDegradeTriggerPage3() {
        return (CopyOnWriteArraySet) this.mDegradeTriggerPage3$delegate.getValue();
    }

    private final Room room() {
        InterfaceC1162204Zt<Room> room;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        if (!(c1627510sLSLJFF instanceof RoomContext)) {
            c1627510sLSLJFF = null;
        }
        CommonRoomContext commonRoomContext = (CommonRoomContext) c1627510sLSLJFF;
        if (commonRoomContext == null || (room = commonRoomContext.getRoom()) == null) {
            return null;
        }
        return room.getValue();
    }

    private final boolean isAnchor() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        if (!(c1627510sLSLJFF instanceof RoomContext)) {
            c1627510sLSLJFF = null;
        }
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) c1627510sLSLJFF;
        if (middlewareRoomContext != null && (interfaceC1702306eoIsAnchor = middlewareRoomContext.isAnchor()) != null) {
            return interfaceC1702306eoIsAnchor.getValue().booleanValue();
        }
        return false;
    }

    private final void startTimer() {
        Disposable disposable = this.timeDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        long jLIZIZ = C1616040s2x.LIZ.getValue().LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTimer:level=");
        sb.append(this.level);
        sb.append(" timeOut=");
        sb.append(jLIZIZ);
        ALogger.i("WindowDegradeManager", StringBuilderCache.release(sb));
        if (jLIZIZ <= 0) {
            return;
        }
        this.timeDisposable = Observable.timer(jLIZIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 940), 421));
    }

    private final boolean isEnable() {
        LiveMode streamType;
        LiveMode streamType2;
        LiveMode streamType3;
        C026G value = C1616040s2x.LIZ.getValue();
        if (!value.LIZ()) {
            return false;
        }
        Room room = room();
        boolean zIsAnchor = isAnchor();
        if (room == null || !room.isLiveTypeAudio()) {
            LiveMode streamType4 = null;
            if (room != null) {
                streamType = room.getStreamType();
            } else {
                streamType = null;
            }
            if (streamType != LiveMode.AUDIO) {
                if (room != null) {
                    if (room.isVsLive()) {
                        return value.LJI(64, zIsAnchor);
                    }
                    if (room.isVrRoom()) {
                        return value.LJI(4, zIsAnchor);
                    }
                    if (room.isMediaRoom()) {
                        return value.LJI(16, zIsAnchor);
                    }
                    streamType2 = room.getStreamType();
                } else {
                    streamType2 = null;
                }
                if (streamType2 != LiveMode.SCREEN_RECORD) {
                    if (room != null) {
                        streamType3 = room.getStreamType();
                    } else {
                        streamType3 = null;
                    }
                    if (streamType3 != LiveMode.THIRD_PARTY) {
                        if (room != null) {
                            streamType4 = room.getStreamType();
                        }
                        if (streamType4 != LiveMode.VIDEO) {
                            return false;
                        }
                        return value.LJI(2, zIsAnchor);
                    }
                }
                return value.LJI(8, zIsAnchor);
            }
        }
        return value.LJI(1, zIsAnchor);
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager
    public void clear() {
        if (!isEnable()) {
            return;
        }
        C026G value = C1616040s2x.LIZ.getValue();
        ALogger.i("WindowDegradeManager", "clear");
        if (value.LIZJ()) {
            exit(3);
            exit(2);
            exit(1);
            getMDegradeTriggerPage3().clear();
            getMDegradeTriggerPage2().clear();
            getMDegradeTriggerPage1().clear();
        } else {
            if (!getMDegradeTriggerPage3().isEmpty()) {
                exit(3);
                getMDegradeTriggerPage3().clear();
            }
            if (!getMDegradeTriggerPage2().isEmpty()) {
                exit(2);
                getMDegradeTriggerPage2().clear();
            }
            if (!getMDegradeTriggerPage1().isEmpty()) {
                exit(1);
                getMDegradeTriggerPage1().clear();
            }
        }
        Disposable disposable = this.timeDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void addLevel(int i) {
        this.level = i | this.level;
    }

    private final void removeFlag(int i) {
        this.level = (~i) & this.level;
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager
    public void unregisterDegradeTask(int i) {
        this.mDegradeTaskMap.remove(Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager
    public void checkDegradeForHybrid(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (!isEnable()) {
            return;
        }
        C026G value = C1616040s2x.LIZ.getValue();
        boolean zIsAnchor = isAnchor();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkDegradeForHybrid:page=");
        sb.append(page);
        sb.append("-level=");
        sb.append(this.level);
        sb.append("-isAnchor=");
        sb.append(zIsAnchor);
        ALogger.i("WindowDegradeManager", StringBuilderCache.release(sb));
        if (value.LIZLLL(3, page, zIsAnchor)) {
            if (!hasFlag(this.level, 4)) {
                getMDegradeTriggerPage3().add(page);
                enter(3);
            } else {
                getMDegradeTriggerPage3().add(page);
            }
            startTimer();
            return;
        }
        if (value.LIZLLL(2, page, zIsAnchor)) {
            if (!hasFlag(this.level, 2)) {
                getMDegradeTriggerPage2().add(page);
                enter(2);
            } else {
                getMDegradeTriggerPage2().add(page);
            }
            startTimer();
            return;
        }
        if (!value.LIZLLL(1, page, zIsAnchor)) {
            return;
        }
        if (!hasFlag(this.level, 1)) {
            getMDegradeTriggerPage1().add(page);
            enter(1);
        } else {
            getMDegradeTriggerPage1().add(page);
        }
        startTimer();
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager, com.bytedance.android.livesdkapi.service.IMiddleWareWindowDegradeManager
    public void checkDegradeForNative(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (!isEnable()) {
            return;
        }
        C026G value = C1616040s2x.LIZ.getValue();
        boolean zIsAnchor = isAnchor();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkDegradeForNative:page=");
        sb.append(page);
        sb.append("-level=");
        sb.append(this.level);
        sb.append("-isAnchor=");
        sb.append(zIsAnchor);
        ALogger.i("WindowDegradeManager", StringBuilderCache.release(sb));
        if (value.LJ(3, page, zIsAnchor)) {
            if (!hasFlag(this.level, 4)) {
                getMDegradeTriggerPage3().add(page);
                enter(3);
            } else {
                getMDegradeTriggerPage3().add(page);
            }
            startTimer();
            return;
        }
        if (value.LJ(2, page, zIsAnchor)) {
            if (!hasFlag(this.level, 2)) {
                getMDegradeTriggerPage2().add(page);
                enter(2);
            } else {
                getMDegradeTriggerPage2().add(page);
            }
            startTimer();
            return;
        }
        if (!value.LJ(1, page, zIsAnchor)) {
            return;
        }
        if (!hasFlag(this.level, 1)) {
            getMDegradeTriggerPage1().add(page);
            enter(1);
        } else {
            getMDegradeTriggerPage1().add(page);
        }
        startTimer();
    }

    private final void enter(int i) {
        int i2 = this.level;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    addLevel(4);
                    if (hasFlag(i2, 2)) {
                        RxBus.LIZJ().LIZ(new C06KR(true, 8));
                    } else if (hasFlag(i2, 1)) {
                        RxBus.LIZJ().LIZ(new C06KR(true, 8));
                        RxBus.LIZJ().LIZ(new C06KR(true, 64));
                    } else {
                        RxBus.LIZJ().LIZ(new C06KR(true, 8));
                        RxBus.LIZJ().LIZ(new C06KR(true, 4));
                    }
                }
            } else {
                addLevel(2);
                if (!hasFlag(i2, 4)) {
                    if (hasFlag(i2, 1)) {
                        RxBus.LIZJ().LIZ(new C06KR(true, 64));
                    } else {
                        RxBus.LIZJ().LIZ(new C06KR(true, 4));
                    }
                }
            }
        } else {
            addLevel(1);
            if (!hasFlag(i2, 2) && !hasFlag(i2, 4)) {
                RxBus.LIZJ().LIZ(new C06KR(true, 32));
            }
        }
        int i3 = this.level;
        ConcurrentHashMap<Integer, IDegradeTask> concurrentHashMap = this.mDegradeTaskMap;
        if (concurrentHashMap != null) {
            for (Map.Entry<Integer, IDegradeTask> entry : concurrentHashMap.entrySet()) {
                try {
                    IDegradeTask value = entry.getValue();
                    if (value != null) {
                        value.onDegrade(i3);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv268", "en", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("trigger degrade error：type = ");
                    sb.append(entry.getKey().intValue());
                    sb.append("; message = ");
                    sb.append(e.getMessage());
                    ALogger.e("WindowDegradeManager", StringBuilderCache.release(sb));
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enter_after:type=type=");
        sb2.append(i);
        sb2.append("-level=");
        sb2.append(i3);
        sb2.append("-lastlevel=");
        sb2.append(i2);
        ALogger.i("WindowDegradeManager", StringBuilderCache.release(sb2));
    }

    private final void exit(int i) {
        int i2 = this.level;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    removeFlag(4);
                    if (hasFlag(i2, 2)) {
                        RxBus.LIZJ().LIZ(new C06KR(false, 8));
                    } else if (hasFlag(i2, 1)) {
                        RxBus.LIZJ().LIZ(new C06KR(false, 8));
                        RxBus.LIZJ().LIZ(new C06KR(false, 64));
                    } else {
                        resetFlag();
                        RxBus.LIZJ().LIZ(new C06KR(false, 8));
                        RxBus.LIZJ().LIZ(new C06KR(false, 4));
                    }
                }
            } else {
                removeFlag(2);
                if (!hasFlag(i2, 1) && !hasFlag(i2, 4)) {
                    resetFlag();
                    RxBus.LIZJ().LIZ(new C06KR(false, 4));
                } else if (hasFlag(i2, 1)) {
                    RxBus.LIZJ().LIZ(new C06KR(false, 64));
                }
            }
        } else {
            removeFlag(1);
            if (!hasFlag(i2, 2) && !hasFlag(i2, 4)) {
                resetFlag();
                RxBus.LIZJ().LIZ(new C06KR(false, 32));
            }
        }
        int i3 = this.level;
        ConcurrentHashMap<Integer, IDegradeTask> concurrentHashMap = this.mDegradeTaskMap;
        if (concurrentHashMap != null) {
            for (Map.Entry<Integer, IDegradeTask> entry : concurrentHashMap.entrySet()) {
                try {
                    IDegradeTask value = entry.getValue();
                    if (value != null) {
                        value.onRecover(i3);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv268", "exi", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("trigger recover error：type = ");
                    sb.append(entry.getKey().intValue());
                    sb.append("; message = ");
                    sb.append(e.getMessage());
                    ALogger.e("WindowDegradeManager", StringBuilderCache.release(sb));
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("exit_after:type=type=");
        sb2.append(i);
        sb2.append("-level=");
        sb2.append(i3);
        sb2.append("-lastlevel=");
        sb2.append(i2);
        ALogger.i("WindowDegradeManager", StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager
    public void registerDegradeTask(int i, IDegradeTask degradeTask) {
        Intrinsics.checkNotNullParameter(degradeTask, "degradeTask");
        this.mDegradeTaskMap.put(Integer.valueOf(i), degradeTask);
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager, com.bytedance.android.livesdkapi.service.IMiddleWareWindowDegradeManager
    public void checkRecoverForHybrid(String page, String source) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!isEnable()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRecoverForHybrid:page=");
        sb.append(page);
        sb.append("-level=");
        sb.append(this.level);
        sb.append("-source=");
        sb.append(source);
        ALogger.i("WindowDegradeManager", StringBuilderCache.release(sb));
        if (getMDegradeTriggerPage3().remove(page) && getMDegradeTriggerPage3().isEmpty()) {
            exit(3);
            startTimer();
        } else if (getMDegradeTriggerPage2().remove(page) && getMDegradeTriggerPage2().isEmpty()) {
            exit(2);
            startTimer();
        } else {
            if (!getMDegradeTriggerPage1().remove(page) || !getMDegradeTriggerPage1().isEmpty()) {
                return;
            }
            exit(1);
            startTimer();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager, com.bytedance.android.livesdkapi.service.IMiddleWareWindowDegradeManager
    public void checkRecoverForNative(String page, String source) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!isEnable()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRecoverForNative:page=");
        sb.append(page);
        sb.append("-level=");
        sb.append(this.level);
        sb.append("-source=");
        sb.append(source);
        ALogger.i("WindowDegradeManager", StringBuilderCache.release(sb));
        if (getMDegradeTriggerPage3().remove(page) && getMDegradeTriggerPage3().isEmpty()) {
            exit(3);
            return;
        }
        if (getMDegradeTriggerPage2().remove(page) && getMDegradeTriggerPage2().isEmpty()) {
            exit(2);
        } else {
            if (!getMDegradeTriggerPage1().remove(page) || !getMDegradeTriggerPage1().isEmpty()) {
                return;
            }
            exit(1);
        }
    }
}
