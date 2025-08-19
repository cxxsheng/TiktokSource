package com.bytedance.android.xr.fusion.business;

import X.C774810UKu;
import X.C810710VkQ;
import X.C810730VkS;
import X.InterfaceC810720VkR;
import android.os.SystemClock;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.XrGameInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrGamePrepareData;
import com.bytedance.android.xr.xrsdk_api.model.XrGamingData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class XrGameSceneModel {
    public static final C810730VkS Companion = new Object() { // from class: X.0VkS
    };
    public final CopyOnWriteArrayList<InterfaceC810720VkR> callbacks = new CopyOnWriteArrayList<>();
    public volatile boolean hasRelease;
    public boolean isOwner;
    public XrGameInfo xrGameInfo;

    public final void release() {
        this.hasRelease = true;
    }

    public final CopyOnWriteArrayList<InterfaceC810720VkR> getCallbacks() {
        return this.callbacks;
    }

    public final XrGameInfo getGameInfo() {
        return this.xrGameInfo;
    }

    public final boolean getHasRelease() {
        return this.hasRelease;
    }

    public final boolean isOwner() {
        return this.isOwner;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MockType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MockType[] $VALUES;
        public static final MockType APPLY;
        public static final MockType CANCEL_APPLY;

        public static EnumEntries<MockType> getEntries() {
            return $ENTRIES;
        }

        public static MockType[] values() {
            return (MockType[]) $VALUES.clone();
        }

        static {
            MockType mockType = new MockType("APPLY", 0);
            APPLY = mockType;
            MockType mockType2 = new MockType("CANCEL_APPLY", 1);
            CANCEL_APPLY = mockType2;
            MockType[] mockTypeArr = {mockType, mockType2};
            $VALUES = mockTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mockTypeArr);
        }

        public static MockType valueOf(String str) {
            return (MockType) Enum.valueOf(MockType.class, str);
        }

        public MockType(String str, int i) {
        }
    }

    public final Long getGameId() {
        XrGameInfo xrGameInfo = this.xrGameInfo;
        if (xrGameInfo != null) {
            return xrGameInfo.getGameId();
        }
        return null;
    }

    public final void setHasRelease(boolean z) {
        this.hasRelease = z;
    }

    public final void setOwner(boolean z) {
        this.isOwner = z;
    }

    public final void removeXrGameInfoCallback(InterfaceC810720VkR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.callbacks.contains(callback)) {
            this.callbacks.remove(callback);
        }
    }

    public final void addXrGameInfoCallback(InterfaceC810720VkR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.callbacks.contains(callback)) {
            this.callbacks.add(callback);
            XrGameInfo xrGameInfo = this.xrGameInfo;
            if (xrGameInfo != null) {
                callback.LIZIZ(xrGameInfo.getStage(), xrGameInfo.getGame_data());
            }
        }
    }

    public final void updateGameInfo(XrGameInfo gameInfo) {
        XrGamingData game_data;
        XrGamingData game_data2;
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGameInfo, old = ");
        sb.append(this.xrGameInfo);
        sb.append(", new = ");
        sb.append(gameInfo);
        xrRtcLogger.LJI("XrGameSceneModel_xrgame", StringBuilderCache.release(sb));
        XrGameInfo xrGameInfo = this.xrGameInfo;
        if (xrGameInfo == null) {
            diffGameInfo(xrGameInfo, gameInfo);
            this.xrGameInfo = gameInfo;
            return;
        }
        long version = gameInfo.getVersion();
        XrGameInfo xrGameInfo2 = this.xrGameInfo;
        Intrinsics.checkNotNull(xrGameInfo2);
        if (version > xrGameInfo2.getVersion()) {
            diffGameInfo(this.xrGameInfo, gameInfo);
            XrGameInfo xrGameInfo3 = this.xrGameInfo;
            if (xrGameInfo3 == null) {
                return;
            }
            xrGameInfo3.updateInfo(gameInfo);
            return;
        }
        XrGameInfo xrGameInfo4 = this.xrGameInfo;
        if (xrGameInfo4 == null || (game_data = xrGameInfo4.getGame_data()) == null || !game_data.isMock() || (game_data2 = gameInfo.getGame_data()) == null || game_data2.isMock()) {
            return;
        }
        diffGameInfo(this.xrGameInfo, gameInfo);
        XrGameInfo xrGameInfo5 = this.xrGameInfo;
        if (xrGameInfo5 == null) {
            return;
        }
        xrGameInfo5.updateInfo(gameInfo);
    }

    public final void mockOperation(MockType type, Effect effect) {
        XrGamingData game_data;
        XrGamePrepareData page_data;
        Intrinsics.checkNotNullParameter(type, "type");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mockOperation, type = ");
        sb.append(type);
        sb.append(", effect = ");
        sb.append(effect);
        xrRtcLogger.LJI("XrGameSceneModel_xrgame", StringBuilderCache.release(sb));
        int i = C774810UKu.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                XrGameInfo xrGameInfo = this.xrGameInfo;
                if (xrGameInfo != null && xrGameInfo.getStage() == XrGameInfo.XrGameStage.GAMING.getValue()) {
                    XrGameInfo xrGameInfo2 = this.xrGameInfo;
                    if (xrGameInfo2 != null) {
                        xrGameInfo2.setStage(XrGameInfo.XrGameStage.PREPARE.getValue());
                    }
                    Iterator<InterfaceC810720VkR> it = this.callbacks.iterator();
                    while (it.hasNext()) {
                        InterfaceC810720VkR next = it.next();
                        long value = XrGameInfo.XrGameStage.GAMING.getValue();
                        long value2 = XrGameInfo.XrGameStage.PREPARE.getValue();
                        XrGameInfo xrGameInfo3 = this.xrGameInfo;
                        if (xrGameInfo3 != null) {
                            page_data = xrGameInfo3.getPage_data();
                        } else {
                            page_data = null;
                        }
                        next.LIZ(value, value2, page_data);
                    }
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        XrGameInfo xrGameInfo4 = this.xrGameInfo;
        if (xrGameInfo4 != null && xrGameInfo4.getStage() == XrGameInfo.XrGameStage.PREPARE.getValue() && effect != null) {
            XrGameInfo xrGameInfo5 = this.xrGameInfo;
            if (xrGameInfo5 != null) {
                xrGameInfo5.setStage(XrGameInfo.XrGameStage.GAMING.getValue());
            }
            XrGameInfo xrGameInfo6 = this.xrGameInfo;
            if (xrGameInfo6 != null) {
                xrGameInfo6.setGame_data(new XrGamingData(-1L, C810710VkQ.LIZ(effect.getEffectId()), XrUserManager.LIZJ(), SystemClock.elapsedRealtime()));
            }
            Iterator<InterfaceC810720VkR> it2 = this.callbacks.iterator();
            while (it2.hasNext()) {
                InterfaceC810720VkR next2 = it2.next();
                long value3 = XrGameInfo.XrGameStage.PREPARE.getValue();
                long value4 = XrGameInfo.XrGameStage.GAMING.getValue();
                XrGameInfo xrGameInfo7 = this.xrGameInfo;
                if (xrGameInfo7 != null) {
                    game_data = xrGameInfo7.getGame_data();
                } else {
                    game_data = null;
                }
                next2.LIZ(value3, value4, game_data);
            }
        }
    }

    private final void diffGameInfo(XrGameInfo xrGameInfo, XrGameInfo xrGameInfo2) {
        Object terminateData;
        XrGamingData game_data;
        XrGamingData game_data2;
        Long game_room_id;
        XrGamingData game_data3;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("diffGameInfo, old = ");
        sb.append(xrGameInfo);
        sb.append(", newInfo = ");
        sb.append(xrGameInfo2);
        xrRtcLogger.LJI("XrGameSceneModel_xrgame", StringBuilderCache.release(sb));
        long stage = xrGameInfo2.getStage();
        Long game_room_id2 = null;
        if (stage == XrGameInfo.XrGameStage.PREPARE.getValue()) {
            terminateData = xrGameInfo2.getPage_data();
        } else if (stage == XrGameInfo.XrGameStage.GAMING.getValue()) {
            terminateData = xrGameInfo2.getGame_data();
        } else if (stage == XrGameInfo.XrGameStage.QUIT.getValue()) {
            terminateData = xrGameInfo2.getTerminateData();
        } else {
            terminateData = null;
        }
        if (xrGameInfo == null) {
            Iterator<InterfaceC810720VkR> it = this.callbacks.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(xrGameInfo2.getStage(), terminateData);
            }
            return;
        }
        if (xrGameInfo.getStage() != xrGameInfo2.getStage()) {
            Iterator<InterfaceC810720VkR> it2 = this.callbacks.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ(xrGameInfo.getStage(), xrGameInfo2.getStage(), terminateData);
            }
        }
        if ((xrGameInfo.getGame_data() == null || ((game_data3 = xrGameInfo.getGame_data()) != null && game_data3.isMock())) && (game_data = xrGameInfo2.getGame_data()) != null && !game_data.isMock()) {
            Iterator<InterfaceC810720VkR> it3 = this.callbacks.iterator();
            while (it3.hasNext()) {
                InterfaceC810720VkR next = it3.next();
                XrGamingData game_data4 = xrGameInfo2.getGame_data();
                if (game_data4 != null) {
                    next.LIZJ(game_data4);
                }
            }
        }
        if (xrGameInfo.getGame_data() != null && (game_data2 = xrGameInfo.getGame_data()) != null && !game_data2.isMock()) {
            XrGamingData game_data5 = xrGameInfo.getGame_data();
            if (game_data5 != null) {
                game_room_id = game_data5.getGame_room_id();
            } else {
                game_room_id = null;
            }
            XrGamingData game_data6 = xrGameInfo2.getGame_data();
            if (game_data6 != null) {
                game_room_id2 = game_data6.getGame_room_id();
            }
            if (!Intrinsics.areEqual(game_room_id, game_room_id2)) {
                Iterator<InterfaceC810720VkR> it4 = this.callbacks.iterator();
                while (it4.hasNext()) {
                    InterfaceC810720VkR next2 = it4.next();
                    XrGamingData game_data7 = xrGameInfo.getGame_data();
                    Intrinsics.checkNotNull(game_data7);
                    next2.LIZLLL(game_data7, xrGameInfo2.getGame_data());
                }
            }
        }
    }
}
