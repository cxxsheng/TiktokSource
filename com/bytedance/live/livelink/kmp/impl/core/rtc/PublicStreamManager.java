package com.bytedance.live.livelink.kmp.impl.core.rtc;

import X.C0P2T;
import X.C0P36;
import X.C0P9S;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.core.rtc.PublicStreamType;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.IWTNStream;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PublicStreamManager implements C0P36 {
    public final InterfaceC642470P1u LIZ;
    public final Set<String> LIZIZ;

    public final void LIZLLL() {
        String strLIZ;
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null && (strLIZ = interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_WTN_STREAM_EVENT, null, new ALambdaS899S0100000_15(this, 766))) != null) {
            this.LIZIZ.add(strLIZ);
        }
    }

    public final void LJ() {
        for (String str : this.LIZIZ) {
            InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
            if (interfaceC642540P2bLJIILL != null) {
                interfaceC642540P2bLJIILL.LIZIZ(str);
            }
        }
        this.LIZIZ.clear();
    }

    public PublicStreamManager(LiveLinkService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LIZIZ = new LinkedHashSet();
    }

    @Override // X.C0P36
    public final int LIZ(String publicStreamId, PublicStreamType streamType) {
        IWTNStream iWTNStreamLJIIJ;
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            iWTNStreamLJIIJ = interfaceC642410P1oLIZ.LJIIJ();
        } else {
            iWTNStreamLJIIJ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopPlayPublicStream stream ");
        sb.append(iWTNStreamLJIIJ);
        sb.append(" streamId ");
        sb.append(publicStreamId);
        sb.append(" steamType ");
        sb.append(streamType);
        sb.append(' ');
        C0P9S.LIZJ("PublicStreamManager", StringBuilderCache.release(sb));
        int i = C0P2T.LIZ[streamType.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (iWTNStreamLJIIJ != null) {
            return iWTNStreamLJIIJ.stopPlayWTN(publicStreamId);
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    @Override // X.C0P36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(java.lang.String r7, com.bytedance.live.livelink.kmp.api.core.rtc.PublicStreamType r8) {
        /*
            r6 = this;
            java.lang.String r0 = "publicStreamId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "streamType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0P1u r0 = r6.LIZ
            X.0P0i r0 = r0.LJIIZILJ()
            if (r0 == 0) goto L74
            X.0P1o r0 = r0.LIZ()
            if (r0 == 0) goto L74
            com.ss.bytertc.engine.IWTNStream r5 = r0.LJIIJ()
        L1c:
            int[] r1 = X.C0P2T.LIZ
            int r0 = r8.ordinal()
            r4 = r1[r0]
            java.lang.String r3 = ""
            r2 = 1
            r1 = 0
            if (r4 == r2) goto L6b
            r0 = 2
            if (r4 == r0) goto L64
            r0 = 3
            if (r4 != r0) goto L76
            if (r5 == 0) goto L72
            int r2 = r5.startPlayWTN(r7, r3, r1, r1)
        L36:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startPlayPublicStream stream="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " streamId="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " steamType="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = " result="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PublicStreamManager"
            X.C0P9S.LIZJ(r0, r1)
            return r2
        L64:
            if (r5 == 0) goto L72
            int r2 = r5.startPlayWTN(r7, r3, r2, r1)
            goto L36
        L6b:
            if (r5 == 0) goto L72
            int r2 = r5.startPlayWTN(r7, r3, r1, r2)
            goto L36
        L72:
            r2 = -1
            goto L36
        L74:
            r5 = 0
            goto L1c
        L76:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.livelink.kmp.impl.core.rtc.PublicStreamManager.LIZIZ(java.lang.String, com.bytedance.live.livelink.kmp.api.core.rtc.PublicStreamType):int");
    }

    @Override // X.C0P36
    public final int LLILII(String publicStreamId, VideoCanvas videoCanvas) {
        IWTNStream iWTNStreamLJIIJ;
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        Intrinsics.checkNotNullParameter(videoCanvas, "videoCanvas");
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            iWTNStreamLJIIJ = interfaceC642410P1oLIZ.LJIIJ();
        } else {
            iWTNStreamLJIIJ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPublicStreamVideoCanvas stream ");
        sb.append(iWTNStreamLJIIJ);
        sb.append(" streamId ");
        sb.append(publicStreamId);
        sb.append(" videoCanvas");
        sb.append(videoCanvas);
        C0P9S.LIZJ("PublicStreamManager", StringBuilderCache.release(sb));
        if (iWTNStreamLJIIJ != null) {
            return iWTNStreamLJIIJ.setWTNRemoteVideoCanvas(publicStreamId, videoCanvas);
        }
        return -1;
    }

    @Override // X.C0P36
    public final int LIZJ(String publicStreamId, IVideoSink videoSink, RemoteVideoSinkConfig sinkConfig) {
        IWTNStream iWTNStreamLJIIJ;
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        Intrinsics.checkNotNullParameter(videoSink, "videoSink");
        Intrinsics.checkNotNullParameter(sinkConfig, "sinkConfig");
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            iWTNStreamLJIIJ = interfaceC642410P1oLIZ.LJIIJ();
        } else {
            iWTNStreamLJIIJ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPublicStreamVideoSink stream ");
        sb.append(iWTNStreamLJIIJ);
        sb.append(" streamId ");
        sb.append(publicStreamId);
        C0P9S.LIZJ("PublicStreamManager", StringBuilderCache.release(sb));
        if (iWTNStreamLJIIJ != null) {
            return iWTNStreamLJIIJ.setWTNRemoteVideoSink(publicStreamId, videoSink, sinkConfig);
        }
        return -1;
    }
}
