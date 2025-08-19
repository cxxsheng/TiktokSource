package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.C1724890usW;
import X.C1854230yF8;
import X.HandlerC1854430yFS;
import X.InterfaceC1854380yFN;
import android.os.Message;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusSceneSwitchSettings;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ActiveFetchHeartbeatChannel {
    public static final Map<Integer, WeakReference<ActiveFetchHeartbeatChannel>> LJII = new LinkedHashMap();
    public final UserActiveFetchScene LIZ;
    public final C1854230yF8 LIZIZ;
    public final InterfaceC1854380yFN LIZJ;
    public final boolean LIZLLL;
    public long LJ;
    public final CopyOnWriteArraySet<C1724890usW> LJFF;
    public final Lazy LJI;

    public final void LIZLLL() {
        LJFF("start", false);
    }

    public final HandlerC1854430yFS LIZIZ() {
        return (HandlerC1854430yFS) this.LJI.getValue();
    }

    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserActiveHeartbeat{");
        sb.append(this.LIZ.getValue());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        long jLJFF = this.LIZIZ.LIZJ.LJFF() * 1000;
        if (this.LIZ == UserActiveFetchScene.USER_HEADER_HEARTBEAT) {
            jLJFF = ((Number) UserActiveStatusSceneSwitchSettings.LIZIZ.getValue()).longValue() * 1000;
        }
        if (jLJFF < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        return jLJFF;
    }

    public final void LJI(boolean z) {
        String strLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" stopHeartbeat unRegisterConversation=");
        sb.append(z);
        IMLog.LIZIZ(strLIZJ, StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(LIZIZ(), 101);
        if (z) {
            this.LJFF.clear();
            LJII.remove(Integer.valueOf(hashCode()));
        }
    }

    public final void LJ(Set<C1724890usW> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        String strLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUserList: ");
        sb.append(list.size());
        sb.append(" forceFetchNow=");
        sb.append(z);
        IMLog.i(strLIZJ, StringBuilderCache.release(sb));
        if (list.size() == this.LJFF.size() && !z) {
            this.LJFF.clear();
            this.LJFF.addAll(list);
            LJFF("start2", false);
        } else {
            this.LJFF.clear();
            this.LJFF.addAll(list);
            LJFF("start1", true);
        }
        Map<Integer, WeakReference<ActiveFetchHeartbeatChannel>> map = LJII;
        if (!map.containsKey(Integer.valueOf(hashCode()))) {
            map.put(Integer.valueOf(hashCode()), new WeakReference<>(this));
        }
    }

    public final void LJFF(String str, boolean z) {
        String strLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" startInner now=");
        sb.append(z);
        sb.append(" from=");
        sb.append(str);
        IMLog.i(strLIZJ, StringBuilderCache.release(sb));
        if (z) {
            QmiHandler.removeMessages2(LIZIZ(), 101);
            LIZIZ().sendMessage(Message.obtain(LIZIZ(), 101));
        } else {
            if (QmiHandler.hasMessages2(LIZIZ(), 101)) {
                IMLog.i(LIZJ(), " startInner hasMessages=true");
                return;
            }
            Message messageObtain = Message.obtain(LIZIZ(), 101);
            long jLIZ = LIZ();
            String strLIZJ2 = LIZJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" startInner sendMessageDelayed fetchDuration=");
            sb2.append(jLIZ);
            IMLog.LIZIZ(strLIZJ2, StringBuilderCache.release(sb2));
            LIZIZ().sendMessageDelayed(messageObtain, jLIZ);
        }
    }

    public ActiveFetchHeartbeatChannel(UserActiveFetchScene fetchScene, C1854230yF8 config, InterfaceC1854380yFN callback, boolean z) {
        Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = fetchScene;
        this.LIZIZ = config;
        this.LIZJ = callback;
        this.LIZLLL = z;
        this.LJFF = new CopyOnWriteArraySet<>();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 706));
    }
}
