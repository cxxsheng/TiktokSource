package com.ss.android.ugc.aweme.live.base;

import X.InterfaceC938730aQW;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public interface ICheckLiveStateService extends IHostCheckLive {
    void LJIIJ(int i, long j);

    Disposable LJJIIZI(String str, int i, String str2, String str3, String str4, String str5, Function1 function1, Function1 function12);

    void LJJIJIL(UserLiveStatus userLiveStatus, User user);

    void LJJJJZ(int i, String str, String str2, String str3);

    void LJLJJL(String str);

    void LJLZ(String str, String str2);

    void LLIIIJ(String str, InterfaceC938730aQW interfaceC938730aQW);

    void LLIIIL(String str);

    void Z(long j, String str, String str2);

    String getScene();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DistributionStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DistributionStatus[] $VALUES;
        public static final DistributionStatus ECOM_CART;
        public static final DistributionStatus EXTEND_AREA_UPDATE;
        public static final DistributionStatus LINK_MIC;
        public static final DistributionStatus LIVING_OFF;
        public static final DistributionStatus LIVING_ON;
        public static final DistributionStatus MULTI_DEVICE;
        public static final DistributionStatus TOGETHER_LIVE;
        public static final DistributionStatus UNION_LIVE;
        public final int value;

        public static EnumEntries<DistributionStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static DistributionStatus[] values() {
            return (DistributionStatus[]) $VALUES.clone();
        }

        static {
            DistributionStatus distributionStatus = new DistributionStatus("LIVING_OFF", 0, 0);
            LIVING_OFF = distributionStatus;
            DistributionStatus distributionStatus2 = new DistributionStatus("LIVING_ON", 1, 1);
            LIVING_ON = distributionStatus2;
            DistributionStatus distributionStatus3 = new DistributionStatus("LINK_MIC", 2, 2);
            LINK_MIC = distributionStatus3;
            DistributionStatus distributionStatus4 = new DistributionStatus("UNION_LIVE", 3, 5);
            UNION_LIVE = distributionStatus4;
            DistributionStatus distributionStatus5 = new DistributionStatus("MULTI_DEVICE", 4, 6);
            MULTI_DEVICE = distributionStatus5;
            DistributionStatus distributionStatus6 = new DistributionStatus("TOGETHER_LIVE", 5, 7);
            TOGETHER_LIVE = distributionStatus6;
            DistributionStatus distributionStatus7 = new DistributionStatus("ECOM_CART", 6, 1003);
            ECOM_CART = distributionStatus7;
            DistributionStatus distributionStatus8 = new DistributionStatus("EXTEND_AREA_UPDATE", 7, 1004);
            EXTEND_AREA_UPDATE = distributionStatus8;
            DistributionStatus[] distributionStatusArr = {distributionStatus, distributionStatus2, distributionStatus3, distributionStatus4, distributionStatus5, distributionStatus6, distributionStatus7, distributionStatus8};
            $VALUES = distributionStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(distributionStatusArr);
        }

        public static DistributionStatus valueOf(String str) {
            return (DistributionStatus) Enum.valueOf(DistributionStatus.class, str);
        }

        public DistributionStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LiveState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LiveState[] $VALUES;
        public static final LiveState ECOMCART;
        public static final LiveState FEED_EXTEND;
        public static final LiveState FINISH;
        public static final LiveState INVISIBLE;
        public static final LiveState NOTRENDER;
        public static final LiveState SERVICE_PUSH;
        public static final LiveState START;
        public static final LiveState VISIBLE;
        public final long value;

        public static EnumEntries<LiveState> getEntries() {
            return $ENTRIES;
        }

        public final long getValue() {
            return this.value;
        }

        public static LiveState[] values() {
            return (LiveState[]) $VALUES.clone();
        }

        static {
            LiveState liveState = new LiveState("START", 0, 2L);
            START = liveState;
            LiveState liveState2 = new LiveState("FINISH", 1, 5L);
            FINISH = liveState2;
            LiveState liveState3 = new LiveState("NOTRENDER", 2, 6L);
            NOTRENDER = liveState3;
            LiveState liveState4 = new LiveState("INVISIBLE", 3, 1001L);
            INVISIBLE = liveState4;
            LiveState liveState5 = new LiveState("VISIBLE", 4, 1002L);
            VISIBLE = liveState5;
            LiveState liveState6 = new LiveState("ECOMCART", 5, 1003L);
            ECOMCART = liveState6;
            LiveState liveState7 = new LiveState("FEED_EXTEND", 6, 1004L);
            FEED_EXTEND = liveState7;
            LiveState liveState8 = new LiveState("SERVICE_PUSH", 7, 1005L);
            SERVICE_PUSH = liveState8;
            LiveState[] liveStateArr = {liveState, liveState2, liveState3, liveState4, liveState5, liveState6, liveState7, liveState8};
            $VALUES = liveStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(liveStateArr);
        }

        public static LiveState valueOf(String str) {
            return (LiveState) Enum.valueOf(LiveState.class, str);
        }

        public LiveState(String str, int i, long j) {
            this.value = j;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NotifyType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NotifyType[] $VALUES;
        public static final NotifyType FETCH;
        public static final NotifyType INVALID;
        public static final NotifyType PUSH;
        public final int value;

        public static EnumEntries<NotifyType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static NotifyType[] values() {
            return (NotifyType[]) $VALUES.clone();
        }

        static {
            NotifyType notifyType = new NotifyType("INVALID", 0, 0);
            INVALID = notifyType;
            NotifyType notifyType2 = new NotifyType("PUSH", 1, 1);
            PUSH = notifyType2;
            NotifyType notifyType3 = new NotifyType("FETCH", 2, 2);
            FETCH = notifyType3;
            NotifyType[] notifyTypeArr = {notifyType, notifyType2, notifyType3};
            $VALUES = notifyTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(notifyTypeArr);
        }

        public static NotifyType valueOf(String str) {
            return (NotifyType) Enum.valueOf(NotifyType.class, str);
        }

        public NotifyType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
