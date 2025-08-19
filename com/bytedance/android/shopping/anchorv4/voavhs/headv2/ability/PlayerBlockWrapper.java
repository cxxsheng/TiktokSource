package com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability;

import X.C329630CpK;
import X.InterfaceC329510Cp8;
import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.PlayerBlockWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlayerBlockWrapper {
    public final PlayerBlock LIZ;
    public final C329630CpK LIZIZ;
    public final HeaderContentModel LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public long LJFF;

    public PlayerBlockWrapper(PlayerBlock player, C329630CpK videoInfo, HeaderContentModel headerContentModel) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        this.LIZ = player;
        this.LIZIZ = videoInfo;
        this.LIZJ = headerContentModel;
        this.LJ = "auto";
        this.LJFF = -1L;
        player.LJ(new InterfaceC329510Cp8() { // from class: X.0CqS
            @Override // X.InterfaceC329510Cp8
            public final void LIZIZ(boolean z) {
            }

            @Override // X.InterfaceC329510Cp8
            public final void LJII() {
            }

            @Override // X.InterfaceC329510Cp8
            public final void onRenderFirstFrame() {
                LIZJ();
            }

            @Override // X.InterfaceC329510Cp8
            public final void LIZJ() {
                this.a.LJFF = SystemClock.elapsedRealtime();
            }

            @Override // X.InterfaceC329510Cp8
            public final void LIZ() {
                if (!this.a.LIZLLL) {
                    Lazy lazy = UIUtils.LIZ;
                    Handler handlerLIZIZ = UIUtils.LIZIZ();
                    final PlayerBlockWrapper playerBlockWrapper = this.a;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0CqW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PlayerBlockWrapper playerBlockWrapper2 = playerBlockWrapper;
                            playerBlockWrapper2.LIZ(playerBlockWrapper2.LIZIZ.LJI(), "pause", false);
                        }
                    });
                }
            }

            @Override // X.InterfaceC329510Cp8
            public final void onPlayCompleted() {
                PlayerBlockWrapper playerBlockWrapper = this.a;
                playerBlockWrapper.LIZ(playerBlockWrapper.LIZIZ.LJI(), "pause", true);
                if (this.a.LIZ.LJIJ()) {
                    this.a.LJFF = SystemClock.elapsedRealtime();
                }
            }
        });
        player.setPlayBlockClickListener(new ALambdaS891S0100000_7(this, 243));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.Integer r14, java.lang.String r15, boolean r16) {
        /*
            r13 = this;
            long r3 = r13.LJFF
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L9
            return
        L9:
            long r5 = android.os.SystemClock.elapsedRealtime()
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel r0 = r13.LIZJ
            if (r0 == 0) goto L40
            boolean r0 = r0.isCommentTest()
            r1 = 1
            if (r0 != r1) goto L40
        L18:
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock r0 = r13.LIZ
            X.0Cp4 r2 = r0.getLogAction()
            if (r2 == 0) goto L38
            java.lang.String r3 = r13.LJ
            if (r1 == 0) goto L3d
            java.lang.String r4 = "inflow"
        L26:
            long r0 = r13.LJFF
            long r5 = r5 - r0
            r9 = 0
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock r0 = r13.LIZ
            java.lang.String r12 = r0.getFromEntrance()
            r11 = r16
            r7 = r15
            r8 = r14
            r10 = r9
            r2.LJI(r3, r4, r5, r7, r8, r9, r10, r11, r12)
        L38:
            r0 = -1
            r13.LJFF = r0
            return
        L3d:
            java.lang.String r4 = "product"
            goto L26
        L40:
            r1 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.PlayerBlockWrapper.LIZ(java.lang.Integer, java.lang.String, boolean):void");
    }
}
