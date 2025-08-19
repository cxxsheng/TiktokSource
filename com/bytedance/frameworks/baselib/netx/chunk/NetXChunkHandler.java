package com.bytedance.frameworks.baselib.netx.chunk;

import X.C1291460jbR;
import X.C1291480jbT;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import X.InterfaceC1291470jbS;
import X.InterfaceC1291490jbU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class NetXChunkHandler implements InterfaceC1291470jbS, InterfaceC1115790f26, InterfaceC1291490jbU {
    public static final NetXChunkHandler LIZ = new NetXChunkHandler();

    public static final class IllegalNetXChunkVersionException extends IllegalAccessException {
        public IllegalNetXChunkVersionException() {
            super("IllegalArgument NETX_CHUNK_VERSION_HEADER");
        }
    }

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (Intrinsics.areEqual(request.LIZJ.LIZJ("x-nx-chunk"), "enable")) {
            request.LIZJ.LJFF("x-nx-chunk", "1.0");
            chain.LIZIZ(this, ProfileManager.VERSION);
        } else {
            request.LIZJ.LJ("x-nx-chunk");
        }
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) throws IllegalNetXChunkVersionException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Object obj = response.LJI;
        if (!(obj instanceof INetXChunkSource)) {
            obj = null;
        }
        INetXChunkSource iNetXChunkSource = (INetXChunkSource) obj;
        if (iNetXChunkSource != null) {
            Map<String, Object> extra = iNetXChunkSource.getExtra();
            String strLIZJ = response.LIZLLL.LIZJ("content-type");
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            extra.put("content-type", strLIZJ);
            Map<String, Object> extra2 = iNetXChunkSource.getExtra();
            String strLIZJ2 = response.LIZLLL.LIZJ("x-tt-logid");
            if (strLIZJ2 == null) {
                strLIZJ2 = "null";
            }
            extra2.put("x-tt-logid", strLIZJ2);
            if (Intrinsics.areEqual(iNetXChunkSource.getExtra().get("x-nx-chunk"), "disable")) {
                iNetXChunkSource.downgrade("business downgrade");
                return;
            }
            Object objLIZ = C1291460jbR.LIZ(this, chain);
            if ((objLIZ instanceof String) && objLIZ != null) {
                String strLIZJ3 = response.LIZLLL.LIZJ("x-nx-chunk");
                if (strLIZJ3 == null) {
                    iNetXChunkSource.downgrade("server not support");
                    return;
                }
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZJ3, '.', 0, false, 6, (Object) null);
                if (iIndexOf$default > 0) {
                    Intrinsics.checkNotNullExpressionValue(strLIZJ3.substring(0, iIndexOf$default), "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    if (!Intrinsics.areEqual(objLIZ, r1)) {
                        iNetXChunkSource.downgrade("version conflict");
                        return;
                    } else {
                        iNetXChunkSource.enable();
                        return;
                    }
                }
                throw new IllegalNetXChunkVersionException();
            }
            iNetXChunkSource.downgrade("request with downgrade");
        }
    }

    @Override // X.InterfaceC1291490jbU
    public final boolean LJ(MutableRequest request, NetworkChain chain, Throwable throwable, int i, boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof IllegalNetXChunkVersionException) {
            request.LIZJ.LJ("x-nx-chunk");
            return true;
        }
        return false;
    }
}
