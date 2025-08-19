package com.bytedance.android.xr.monitor;

import X.AbstractC1817700xID;
import X.C1815240xEF;
import X.C1815740xF3;
import X.C1817570xI0;
import android.os.SystemClock;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrMonitorManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MonitorRoleType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MonitorRoleType[] $VALUES;
        public static final MonitorRoleType FEED_SHARE_GUEST;
        public static final MonitorRoleType FEED_SHARE_HOST;

        public static EnumEntries<MonitorRoleType> getEntries() {
            return $ENTRIES;
        }

        public static MonitorRoleType[] values() {
            return (MonitorRoleType[]) $VALUES.clone();
        }

        static {
            MonitorRoleType monitorRoleType = new MonitorRoleType("FEED_SHARE_HOST", 0);
            FEED_SHARE_HOST = monitorRoleType;
            MonitorRoleType monitorRoleType2 = new MonitorRoleType("FEED_SHARE_GUEST", 1);
            FEED_SHARE_GUEST = monitorRoleType2;
            MonitorRoleType[] monitorRoleTypeArr = {monitorRoleType, monitorRoleType2};
            $VALUES = monitorRoleTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(monitorRoleTypeArr);
        }

        public static MonitorRoleType valueOf(String str) {
            return (MonitorRoleType) Enum.valueOf(MonitorRoleType.class, str);
        }

        public MonitorRoleType(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0xIE] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0xIE] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0xIE] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0xIE] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0xIE] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0xIE] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0xIE] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0xIE] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0xIE] */
    public static C1817570xI0 LIZ(String roomId, MonitorRoleType type) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1815240xEF.LIZ[type.ordinal()];
        final String str = "feed_first_frame";
        final String str2 = "request_aweme_detail";
        final String str3 = "join_rtc";
        if (i != 1) {
            if (i == 2) {
                C1815740xF3 c1815740xF3 = new C1815740xF3();
                c1815740xF3.LIZLLL = "feed_share_guest_service";
                c1815740xF3.LJ = roomId;
                c1815740xF3.LIZ(new AbstractC1817700xID(str3) { // from class: X.0xIE
                    public volatile Long LJIIIIZZ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(str3);
                        Intrinsics.checkNotNullParameter(str3, "key_");
                    }

                    @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
                    public final synchronized void LIZ(int i2, Integer num) {
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ);
                        sb.append(": status = ");
                        sb.append(i2);
                        xrRtcLogger.LJI("XrCommonMonitorNode_xrmonitor", StringBuilderCache.release(sb));
                        if (LIZJ() == i2) {
                            return;
                        }
                        super.LIZ(i2, num);
                        if (this.LJIIIIZZ != null) {
                            return;
                        }
                        this.LIZJ = i2;
                        LJFF();
                        Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
                        while (it.hasNext()) {
                            if (it.next().LIZLLL(i2, this.LIZ)) {
                                this.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
                            }
                        }
                        Iterator<InterfaceC1818470xJS> it2 = this.LIZIZ.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZJ(i2, this.LIZ);
                        }
                    }
                }, NodePriority.IMPORTANT);
                final String str4 = "receive_cmd_play_status";
                ?? r2 = new AbstractC1817700xID(str4) { // from class: X.0xIE
                    public volatile Long LJIIIIZZ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(str4);
                        Intrinsics.checkNotNullParameter(str4, "key_");
                    }

                    @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
                    public final synchronized void LIZ(int i2, Integer num) {
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ);
                        sb.append(": status = ");
                        sb.append(i2);
                        xrRtcLogger.LJI("XrCommonMonitorNode_xrmonitor", StringBuilderCache.release(sb));
                        if (LIZJ() == i2) {
                            return;
                        }
                        super.LIZ(i2, num);
                        if (this.LJIIIIZZ != null) {
                            return;
                        }
                        this.LIZJ = i2;
                        LJFF();
                        Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
                        while (it.hasNext()) {
                            if (it.next().LIZLLL(i2, this.LIZ)) {
                                this.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
                            }
                        }
                        Iterator<InterfaceC1818470xJS> it2 = this.LIZIZ.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZJ(i2, this.LIZ);
                        }
                    }
                };
                NodePriority nodePriority = NodePriority.NECESSARY;
                c1815740xF3.LIZ(r2, nodePriority);
                c1815740xF3.LIZ(new AbstractC1817700xID(str2) { // from class: X.0xIE
                    public volatile Long LJIIIIZZ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(str2);
                        Intrinsics.checkNotNullParameter(str2, "key_");
                    }

                    @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
                    public final synchronized void LIZ(int i2, Integer num) {
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ);
                        sb.append(": status = ");
                        sb.append(i2);
                        xrRtcLogger.LJI("XrCommonMonitorNode_xrmonitor", StringBuilderCache.release(sb));
                        if (LIZJ() == i2) {
                            return;
                        }
                        super.LIZ(i2, num);
                        if (this.LJIIIIZZ != null) {
                            return;
                        }
                        this.LIZJ = i2;
                        LJFF();
                        Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
                        while (it.hasNext()) {
                            if (it.next().LIZLLL(i2, this.LIZ)) {
                                this.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
                            }
                        }
                        Iterator<InterfaceC1818470xJS> it2 = this.LIZIZ.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZJ(i2, this.LIZ);
                        }
                    }
                }, nodePriority);
                c1815740xF3.LIZ(new AbstractC1817700xID(str) { // from class: X.0xIE
                    public volatile Long LJIIIIZZ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(str);
                        Intrinsics.checkNotNullParameter(str, "key_");
                    }

                    @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
                    public final synchronized void LIZ(int i2, Integer num) {
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ);
                        sb.append(": status = ");
                        sb.append(i2);
                        xrRtcLogger.LJI("XrCommonMonitorNode_xrmonitor", StringBuilderCache.release(sb));
                        if (LIZJ() == i2) {
                            return;
                        }
                        super.LIZ(i2, num);
                        if (this.LJIIIIZZ != null) {
                            return;
                        }
                        this.LIZJ = i2;
                        LJFF();
                        Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
                        while (it.hasNext()) {
                            if (it.next().LIZLLL(i2, this.LIZ)) {
                                this.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
                            }
                        }
                        Iterator<InterfaceC1818470xJS> it2 = this.LIZIZ.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZJ(i2, this.LIZ);
                        }
                    }
                }, nodePriority);
                return c1815740xF3.LIZIZ();
            }
            throw new NoWhenBranchMatchedException();
        }
        C1815740xF3 c1815740xF32 = new C1815740xF3();
        c1815740xF32.LIZLLL = "feed_share_host_service";
        c1815740xF32.LJ = roomId;
        ?? r0 = new AbstractC1817700xID(str3) { // from class: X.0xIE
            public volatile Long LJIIIIZZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str3);
                Intrinsics.checkNotNullParameter(str3, "key_");
            }

            @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
            public final synchronized void LIZ(int i2, Integer num) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(": status = ");
                sb.append(i2);
                xrRtcLogger.LJI("XrCommonMonitorNode_xrmonitor", StringBuilderCache.release(sb));
                if (LIZJ() == i2) {
                    return;
                }
                super.LIZ(i2, num);
                if (this.LJIIIIZZ != null) {
                    return;
                }
                this.LIZJ = i2;
                LJFF();
                Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    if (it.next().LIZLLL(i2, this.LIZ)) {
                        this.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
                    }
                }
                Iterator<InterfaceC1818470xJS> it2 = this.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZJ(i2, this.LIZ);
                }
            }
        };
        NodePriority nodePriority2 = NodePriority.IMPORTANT;
        c1815740xF32.LIZ(r0, nodePriority2);
        ?? r02 = new AbstractC1817700xID(str2) { // from class: X.0xIE
            public volatile Long LJIIIIZZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str2);
                Intrinsics.checkNotNullParameter(str2, "key_");
            }

            @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
            public final synchronized void LIZ(int i2, Integer num) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(": status = ");
                sb.append(i2);
                xrRtcLogger.LJI("XrCommonMonitorNode_xrmonitor", StringBuilderCache.release(sb));
                if (LIZJ() == i2) {
                    return;
                }
                super.LIZ(i2, num);
                if (this.LJIIIIZZ != null) {
                    return;
                }
                this.LIZJ = i2;
                LJFF();
                Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    if (it.next().LIZLLL(i2, this.LIZ)) {
                        this.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
                    }
                }
                Iterator<InterfaceC1818470xJS> it2 = this.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZJ(i2, this.LIZ);
                }
            }
        };
        NodePriority nodePriority3 = NodePriority.NECESSARY;
        c1815740xF32.LIZ(r02, nodePriority3);
        c1815740xF32.LIZ(new AbstractC1817700xID(str) { // from class: X.0xIE
            public volatile Long LJIIIIZZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str);
                Intrinsics.checkNotNullParameter(str, "key_");
            }

            @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
            public final synchronized void LIZ(int i2, Integer num) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(": status = ");
                sb.append(i2);
                xrRtcLogger.LJI("XrCommonMonitorNode_xrmonitor", StringBuilderCache.release(sb));
                if (LIZJ() == i2) {
                    return;
                }
                super.LIZ(i2, num);
                if (this.LJIIIIZZ != null) {
                    return;
                }
                this.LIZJ = i2;
                LJFF();
                Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    if (it.next().LIZLLL(i2, this.LIZ)) {
                        this.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
                    }
                }
                Iterator<InterfaceC1818470xJS> it2 = this.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZJ(i2, this.LIZ);
                }
            }
        }, nodePriority3);
        final String str5 = "request_apply";
        c1815740xF32.LIZ(new AbstractC1817700xID(str5) { // from class: X.0xIE
            public volatile Long LJIIIIZZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str5);
                Intrinsics.checkNotNullParameter(str5, "key_");
            }

            @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
            public final synchronized void LIZ(int i2, Integer num) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(": status = ");
                sb.append(i2);
                xrRtcLogger.LJI("XrCommonMonitorNode_xrmonitor", StringBuilderCache.release(sb));
                if (LIZJ() == i2) {
                    return;
                }
                super.LIZ(i2, num);
                if (this.LJIIIIZZ != null) {
                    return;
                }
                this.LIZJ = i2;
                LJFF();
                Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    if (it.next().LIZLLL(i2, this.LIZ)) {
                        this.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
                    }
                }
                Iterator<InterfaceC1818470xJS> it2 = this.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZJ(i2, this.LIZ);
                }
            }
        }, nodePriority2);
        final String str6 = "mix_feed";
        c1815740xF32.LIZ(new AbstractC1817700xID(str6) { // from class: X.0xIE
            public volatile Long LJIIIIZZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str6);
                Intrinsics.checkNotNullParameter(str6, "key_");
            }

            @Override // X.AbstractC1817700xID, X.InterfaceC1819510xL8
            public final synchronized void LIZ(int i2, Integer num) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(": status = ");
                sb.append(i2);
                xrRtcLogger.LJI("XrCommonMonitorNode_xrmonitor", StringBuilderCache.release(sb));
                if (LIZJ() == i2) {
                    return;
                }
                super.LIZ(i2, num);
                if (this.LJIIIIZZ != null) {
                    return;
                }
                this.LIZJ = i2;
                LJFF();
                Iterator<InterfaceC1818470xJS> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    if (it.next().LIZLLL(i2, this.LIZ)) {
                        this.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
                    }
                }
                Iterator<InterfaceC1818470xJS> it2 = this.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZJ(i2, this.LIZ);
                }
            }
        }, nodePriority3);
        return c1815740xF32.LIZIZ();
    }
}
