package com.bytedance.im.core.report;

import X.InterfaceC788040Uox;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.queue.Urls;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.UpdateDataState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImSdkExceptionMonitor extends MultiInstanceBaseObject {
    public final InterfaceC788040Uox g3() {
        return getHostUtils().getExceptionMonitor();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImSdkExceptionMonitor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void i3(ResponseBody responseBody) {
        NewMessageNotify newMessageNotify;
        InterfaceC788040Uox interfaceC788040UoxG3 = g3();
        if (interfaceC788040UoxG3 != null && interfaceC788040UoxG3.LJFF() && responseBody != null && (newMessageNotify = responseBody.has_new_message_notify) != null && newMessageNotify.message != null) {
            Runnable runnable = new Runnable() { // from class: com.bytedance.im.core.report.ImSdkExceptionMonitor$newMsgMonitor$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LruCache<Long, Long> lruCacheLIZLLL;
                    long jLongValue;
                    InterfaceC788040Uox interfaceC788040UoxG32 = this.a.g3();
                    if (interfaceC788040UoxG32 != null && (lruCacheLIZLLL = interfaceC788040UoxG32.LIZLLL()) != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        Long l = lruCacheLIZLLL.get(Long.valueOf(jCurrentTimeMillis));
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        lruCacheLIZLLL.put(Long.valueOf(jCurrentTimeMillis), Long.valueOf(jLongValue + 1));
                        InterfaceC788040Uox interfaceC788040UoxG33 = this.a.g3();
                        if (interfaceC788040UoxG33 != null) {
                            UpdateDataState.NEW_MESSAGE.getType();
                            interfaceC788040UoxG33.LIZJ();
                        }
                    }
                }
            };
            InterfaceC788040Uox interfaceC788040UoxG32 = g3();
            if (interfaceC788040UoxG32 != null) {
                interfaceC788040UoxG32.LJII(runnable);
            }
        }
    }

    public final void h3(int i) {
        final String strLIZJ;
        final String strLJ;
        InterfaceC788040Uox interfaceC788040UoxG3 = g3();
        if (interfaceC788040UoxG3 != null && interfaceC788040UoxG3.LJI()) {
            try {
                strLIZJ = Urls.LIZJ(this.imSdkContext, i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.ImSdkExceptionMonitor", "netMonitor", "java/lang/Exception", ProfileManager.VERSION);
                strLIZJ = "";
            }
            InterfaceC788040Uox interfaceC788040UoxG32 = g3();
            List<String> listLJIIIIZZ = null;
            if (interfaceC788040UoxG32 != null) {
                strLJ = interfaceC788040UoxG32.LJ(strLIZJ);
            } else {
                strLJ = null;
            }
            InterfaceC788040Uox interfaceC788040UoxG33 = g3();
            if (interfaceC788040UoxG33 != null) {
                listLJIIIIZZ = interfaceC788040UoxG33.LJIIIIZZ();
            }
            if (strLJ != null && strLJ.length() != 0 && listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty() && listLJIIIIZZ.contains(strLJ)) {
                Runnable runnable = new Runnable() { // from class: com.bytedance.im.core.report.ImSdkExceptionMonitor$netMonitor$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LruCache<Long, Long> lruCacheLIZ;
                        long jLongValue;
                        this.a.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        InterfaceC788040Uox interfaceC788040UoxG34 = this.a.g3();
                        if (interfaceC788040UoxG34 != null && (lruCacheLIZ = interfaceC788040UoxG34.LIZ()) != null) {
                            Long l = lruCacheLIZ.get(Long.valueOf(jCurrentTimeMillis));
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            lruCacheLIZ.put(Long.valueOf(jCurrentTimeMillis), Long.valueOf(jLongValue + 1));
                            ImSdkExceptionMonitor imSdkExceptionMonitor = this.a;
                            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IM_EXCEPTION_MONITOR;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("netMonitor time:");
                            sb.append(jCurrentTimeMillis);
                            sb.append(", count:");
                            sb.append(lruCacheLIZ.get(Long.valueOf(jCurrentTimeMillis)));
                            sb.append(", path:");
                            sb.append(strLIZJ);
                            sb.append(", realPath:");
                            sb.append(strLJ);
                            imSdkExceptionMonitor.logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
                            InterfaceC788040Uox interfaceC788040UoxG35 = this.a.g3();
                            if (interfaceC788040UoxG35 != null) {
                                UpdateDataState.NET.getType();
                                interfaceC788040UoxG35.LIZJ();
                            }
                        }
                    }
                };
                InterfaceC788040Uox interfaceC788040UoxG34 = g3();
                if (interfaceC788040UoxG34 != null) {
                    interfaceC788040UoxG34.LJII(runnable);
                }
            }
        }
    }
}
