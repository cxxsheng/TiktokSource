package com.bytedance.live.livelink.kmp.impl.core.sei;

import X.C0P1Y;
import X.C0P3F;
import X.C0P3N;
import X.C0P9S;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.sei.SeiDataType;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.utils.ZlibCompressUtils;
import com.ss.bytertc.engine.data.SEICountPerFrame;
import com.ss.bytertc.engine.data.StreamIndex;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ALambdaS85S1300000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AndroidSeiManager extends CommonSeiManager {
    @Override // com.bytedance.live.livelink.kmp.impl.core.sei.CommonSeiManager
    public final void LJII() {
        super.LJII();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidSeiManager(LiveLinkService linkService) {
        super(linkService);
        Intrinsics.checkNotNullParameter(linkService, "linkService");
    }

    @Override // com.bytedance.live.livelink.kmp.impl.core.sei.CommonSeiManager, X.InterfaceC642740P2v
    public final void LIZJ(Object obj, String str) throws JSONException {
        String str2;
        C0P3N c0p3nLIZIZ;
        ByteBuffer byteBufferLIZIZ;
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        if (str != null && obj != null) {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(str, obj);
                    AndroidPublishSeiCache androidPublishSeiCache = this.LJFF;
                    str2 = jSONObject;
                    if (androidPublishSeiCache != null) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonSeiData.toString()");
                        androidPublishSeiCache.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        str2 = jSONObject;
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.sei.AndroidSeiManager", "cacheSeiForPublish", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Saving sei failed ");
                    sb.append(e.getMessage());
                    C0P9S.LIZIZ("CommonSeiManager", StringBuilderCache.release(sb));
                    return;
                }
            } else {
                if ((obj instanceof ByteBuffer) && ZlibCompressUtils.isContourInfo((ByteBuffer) obj)) {
                    AndroidPublishSeiCache androidPublishSeiCache2 = this.LJFF;
                    if (androidPublishSeiCache2 != null) {
                        androidPublishSeiCache2.LIZ(obj);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Ignore sei ");
                    sb2.append(obj);
                    sb2.append(" key=");
                    sb2.append(str);
                    sb2.append(" value-type=");
                    sb2.append(obj.getClass().getName());
                    C0P9S.LIZJ("CommonSeiManager", StringBuilderCache.release(sb2));
                }
                str2 = obj;
            }
            C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
            if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null && c0p3nLIZIZ.LIZJ()) {
                boolean z = str2 instanceof ByteBuffer;
                String string = str2;
                if (!z) {
                    string = str2.toString();
                }
                AndroidPublishSeiCache androidPublishSeiCache3 = this.LJFF;
                if (androidPublishSeiCache3 != null && (byteBufferLIZIZ = androidPublishSeiCache3.LIZIZ(string)) != null && byteBufferLIZIZ.hasRemaining()) {
                    byte[] bArr = new byte[byteBufferLIZIZ.remaining()];
                    byteBufferLIZIZ.get(bArr);
                    if (bArr.length != 0) {
                        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
                        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
                            interfaceC642410P1oLIZ.LJJII(StreamIndex.STREAM_INDEX_MAIN, bArr, SEICountPerFrame.SEI_COUNT_PER_FRAME_SINGLE);
                        }
                        if (obj instanceof ByteBuffer) {
                            ((ByteBuffer) obj).position(0);
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.live.livelink.kmp.impl.core.sei.CommonSeiManager, X.InterfaceC642740P2v
    public final void LJ(String interactId, Object seiData, SeiDataType seiDataType) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(seiData, "seiData");
        Intrinsics.checkNotNullParameter(seiDataType, "seiDataType");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidSeiManager processSeiToBiz", new ALambdaS85S1300000_15(this, seiData, seiDataType, interactId, 3));
        }
    }
}
