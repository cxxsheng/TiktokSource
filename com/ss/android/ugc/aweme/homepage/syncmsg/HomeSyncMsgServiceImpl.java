package com.ss.android.ugc.aweme.homepage.syncmsg;

import X.AbstractC853360XSx;
import X.C1AS5;
import X.InterfaceC852610XQa;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class HomeSyncMsgServiceImpl implements IHomeSyncMsgService {
    public static volatile HomeSyncMsgServiceImpl LIZIZ;
    public final ConcurrentHashMap<String, InterfaceC852610XQa> LIZ;

    public static HomeSyncMsgServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (HomeSyncMsgServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HomeSyncMsgServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.syncmsg.IHomeSyncMsgService
    public final Map<String, InterfaceC852610XQa> LIZJ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.syncmsg.IHomeSyncMsgService
    public final boolean LIZIZ() {
        return ((Boolean) HomeSyncMsgEnable.LIZ.getValue()).booleanValue();
    }

    public static IHomeSyncMsgService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeSyncMsgService.class, false);
        if (serviceFromMap != null) {
            return (IHomeSyncMsgService) serviceFromMap;
        }
        return LJFF();
    }

    public HomeSyncMsgServiceImpl() {
        ConcurrentHashMap<String, InterfaceC852610XQa> concurrentHashMap = new ConcurrentHashMap<>();
        this.LIZ = concurrentHashMap;
        if (!((Boolean) HomeSyncMsgEnable.LIZ.getValue()).booleanValue()) {
            C1AS5.LIZIZ.LIZLLL("HomeSyncMsgService", "init disable");
        } else {
            concurrentHashMap.put("homepage", new AbstractC853360XSx() { // from class: X.0XSq
                public final String LJ = "HomePageSyncMsgManager";
                public final long LJFF = 108;

                @Override // X.InterfaceC852610XQa
                public final long LIZ() {
                    return this.LJFF;
                }

                @Override // X.AbstractC853360XSx
                public final String LJII() {
                    return this.LJ;
                }

                @Override // X.InterfaceC852610XQa
                public final IntRange LIZIZ() {
                    return RangesKt___RangesKt.until(10000, 30000);
                }
            });
            concurrentHashMap.put("feed", new AbstractC853360XSx() { // from class: X.0XSr
                public final String LJ = "FeedSyncMsgManager";
                public final IntRange LJFF = new IntRange(10000, 19999);
                public final long LJI = 114;

                @Override // X.InterfaceC852610XQa
                public final long LIZ() {
                    return this.LJI;
                }

                @Override // X.InterfaceC852610XQa
                public final IntRange LIZIZ() {
                    return this.LJFF;
                }

                @Override // X.AbstractC853360XSx
                public final String LJII() {
                    return this.LJ;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.syncmsg.IHomeSyncMsgService
    public final InterfaceC852610XQa LIZLLL(String biz) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        return this.LIZ.get(biz);
    }

    @Override // com.ss.android.ugc.aweme.homepage.syncmsg.IHomeSyncMsgService
    public final void LIZ(InterfaceC852610XQa manager, String string) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(string, "string");
        if (((Boolean) HomeSyncMsgEnable.LIZ.getValue()).booleanValue()) {
            C1AS5 c1as5 = C1AS5.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceiveSyncMessage from:");
            sb.append("ByteSync");
            sb.append(" data:");
            sb.append(string);
            c1as5.LIZLLL("HomeSyncMsgService", StringBuilderCache.release(sb));
            if (TextUtils.isEmpty(string)) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new HomeSyncMsgServiceImpl$onReceiveSyncMessage$1(string, manager, null), 2, null);
        }
    }
}
