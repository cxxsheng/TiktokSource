package com.bytedance.live.livelink.kmp.impl.core.sei;

import X.C0P27;
import X.C0P2L;
import X.C0P2M;
import X.C0P2N;
import X.C0P30;
import X.C0P35;
import X.C0P3X;
import X.C0P9S;
import X.C642590P2g;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.live.livelink.kmp.api.base.sei.SeiDataType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public /* synthetic */ class CommonSeiManager$init$1 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
    public CommonSeiManager$init$1(Object obj) {
        super(1, obj, CommonSeiManager.class, "rtcEngineSeiEventCB", "rtcEngineSeiEventCB(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
        invoke2(c0p2l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0P2L p0) {
        Object obj;
        RemoteStreamKey remoteStreamKey;
        Object obj2;
        ByteBuffer byteBuffer;
        ByteBuffer byteBufferAllocateDirect;
        boolean z;
        C0P2N c0p2n;
        C0P2M c0p2m;
        Intrinsics.checkNotNullParameter(p0, "p0");
        CommonSeiManager commonSeiManager = (CommonSeiManager) this.receiver;
        commonSeiManager.getClass();
        if (p0.LIZ == EventCategory.RTC_ENGINE_EVENT && Intrinsics.areEqual(p0.LIZIZ.LIZ, "onSEIMessageReceived")) {
            HashMap<String, Object> map = p0.LIZJ;
            String str = null;
            if (map != null) {
                obj = map.get("remoteStreamKey");
            } else {
                obj = null;
            }
            if (obj instanceof RemoteStreamKey) {
                remoteStreamKey = (RemoteStreamKey) obj;
            } else {
                remoteStreamKey = null;
            }
            HashMap<String, Object> map2 = p0.LIZJ;
            if (map2 != null) {
                obj2 = map2.get("message");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof ByteBuffer) {
                byteBuffer = (ByteBuffer) obj2;
            } else {
                byteBuffer = null;
            }
            if (remoteStreamKey != null && byteBuffer != null) {
                if (!byteBuffer.isDirect()) {
                    byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.capacity());
                    byteBufferAllocateDirect.position(0);
                    byteBufferAllocateDirect.put(byteBuffer);
                    byteBuffer.rewind();
                    byteBufferAllocateDirect.position(0);
                } else {
                    byteBufferAllocateDirect = byteBuffer;
                }
                C0P35 c0p35LIZJ = commonSeiManager.LIZ.LIZJ();
                if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null) {
                    str = c0p2m.LJ;
                }
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C0P9S.LIZLLL("CommonSeiManager", "prepareRtcSeiForPush but selfInteractId is NullOrEmpty");
                    return;
                }
                C0P30 c0p30LIZLLL = commonSeiManager.LIZ.LIZLLL();
                if (c0p30LIZLLL != null) {
                    InterceptModule interceptModule = InterceptModule.SEI_MANAGER;
                    C0P3X c0p3x = new C0P3X("process_recv_rtc_sei_msg_before_to_biz");
                    HashMap map3 = new HashMap();
                    map3.put("rtcByteBuffer", byteBuffer);
                    map3.put("remoteUID", remoteStreamKey.getUserId());
                    C0P27 c0p27LIZIZ = c0p30LIZLLL.LIZIZ(new C642590P2g(interceptModule, c0p3x, map3));
                    if (c0p27LIZIZ != null && c0p27LIZIZ.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PROCESS_SEI_TO_BIZ intc reason=");
                        sb.append(c0p27LIZIZ.LIZIZ);
                        C0P9S.LIZJ("CommonSeiManager", StringBuilderCache.release(sb));
                        return;
                    }
                }
                commonSeiManager.LJ(str, byteBufferAllocateDirect, SeiDataType.SEI_TYPE_NORMAL);
            }
        }
    }
}
