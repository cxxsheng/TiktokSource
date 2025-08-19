package com.bytedance.kmp.gamecp.live.api.instantplay;

import X.C04N0;
import X.C17VG;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1935207bH;
import X.InterfaceC21081417Uz;
import com.bytedance.kmp.gamecp.live.api.GameCpInstanceScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface TeamPlayScope extends GameCpInstanceScope {

    public static final class __ScopeImpl implements TeamPlayScope, InterfaceC21081417Uz<GameCpInstanceScope> {
        public Object gameCpInstance;
        public Object gameCpInstanceExt;
        public final GameCpInstanceScope parentScope;
        public Object roomInstance;

        public __ScopeImpl(GameCpInstanceScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.gameCpInstance = parentScope.getGameCpInstance();
            this.gameCpInstanceExt = parentScope.getGameCpInstanceExt();
            this.roomInstance = parentScope.getRoomInstance();
            this.parentScope = parentScope;
        }

        public final TeamPlayScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.gameCpInstance == obj) {
                str = "gameCpInstance";
            } else if (this.gameCpInstanceExt == obj) {
                str = "gameCpInstanceExt";
            } else {
                if (this.roomInstance != obj) {
                    return this;
                }
                str = "roomInstance";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.kmp.gamecp.live.api.GameCpInstanceScope
        public final C17VG getGameCpInstance() {
            return (C17VG) this.gameCpInstance;
        }

        @Override // com.bytedance.kmp.gamecp.live.api.GameCpInstanceScopeExt
        public final C04N0 getGameCpInstanceExt() {
            return (C04N0) this.gameCpInstanceExt;
        }

        @Override // X.InterfaceC21081417Uz
        public final GameCpInstanceScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.core.scope.LiveRoomScope
        public final InterfaceC1935207bH getRoomInstance() {
            return (InterfaceC1935207bH) this.roomInstance;
        }

        public final void setGameCpInstance(C17VG c17vg) {
            Intrinsics.checkNotNullParameter(c17vg, "<set-?>");
            this.gameCpInstance = c17vg;
        }

        public final void setGameCpInstanceExt(C04N0 c04n0) {
            Intrinsics.checkNotNullParameter(c04n0, "<set-?>");
            this.gameCpInstanceExt = c04n0;
        }

        public final void setRoomInstance(InterfaceC1935207bH interfaceC1935207bH) {
            Intrinsics.checkNotNullParameter(interfaceC1935207bH, "<set-?>");
            this.roomInstance = interfaceC1935207bH;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
