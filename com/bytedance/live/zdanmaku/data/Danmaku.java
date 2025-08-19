package com.bytedance.live.zdanmaku.data;

import X.C1601840rg3;
import X.C1602040rgN;
import X.C1606840ro7;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.artist.render.RenderEntity$prepareAsync$1;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class Danmaku {
    public volatile State LIZ = State.CREATED;
    public boolean LIZIZ;
    public RenderEntity LIZJ;

    public enum State {
        CREATED,
        PREPARE,
        VISIBLE,
        HIDDEN
    }

    public final float LIZ() {
        RenderEntity renderEntity = this.LIZJ;
        if (renderEntity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderEntity");
        }
        return renderEntity.LIZLLL.a;
    }

    public final RenderEntity LIZIZ() {
        RenderEntity renderEntity = this.LIZJ;
        if (renderEntity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderEntity");
        }
        return renderEntity;
    }

    public final float LIZJ() {
        float fLIZ = LIZ();
        RenderEntity renderEntity = this.LIZJ;
        if (renderEntity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderEntity");
        }
        return fLIZ + renderEntity.LIZJ.a;
    }

    public final void LJFF(State state) {
        State state2 = this.LIZ;
        this.LIZ = state;
        if (state2 != state) {
            if (state2.compareTo(state) < 0) {
                int i = C1602040rgN.LIZ[state.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        RenderEntity renderEntity = this.LIZJ;
                        if (renderEntity == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("renderEntity");
                        }
                        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 380);
                        C1606840ro7 c1606840ro7 = renderEntity.LJIIIZ;
                        c1606840ro7.LIZIZ.LIZIZ(new RenderEntity$prepareAsync$1(renderEntity, false, aLambdaS863S0100000_32));
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("Shouldn't set state to CREATED.");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Wrong state! Prev: ");
            sb.append(state2);
            sb.append(", Target: ");
            sb.append(state);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
    }

    public final void LJ(float f, float f2) {
        RenderEntity renderEntity = this.LIZJ;
        if (renderEntity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderEntity");
        }
        C1601840rg3 c1601840rg3 = renderEntity.LIZLLL;
        c1601840rg3.a = f;
        c1601840rg3.b = f2;
    }

    public final void LIZLLL(float f, float f2) {
        RenderEntity renderEntity = this.LIZJ;
        if (renderEntity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderEntity");
        }
        RenderEntity renderEntity2 = this.LIZJ;
        if (renderEntity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderEntity");
        }
        float f3 = renderEntity2.LIZLLL.a + f;
        RenderEntity renderEntity3 = this.LIZJ;
        if (renderEntity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderEntity");
        }
        float f4 = renderEntity3.LIZLLL.b + f2;
        C1601840rg3 c1601840rg3 = renderEntity.LIZLLL;
        c1601840rg3.a = f3;
        c1601840rg3.b = f4;
    }
}
