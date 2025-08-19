package com.bytedance.kmp.gamecp.live.api;

import X.C04N0;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1935207bH;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.core.scope.LiveRoomScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface GameCpInstanceScopeExt extends LiveRoomScope {
    C04N0 getGameCpInstanceExt();

    public static final class __ScopeImpl implements GameCpInstanceScopeExt, InterfaceC21081417Uz<LiveRoomScope> {
        public Object gameCpInstanceExt;
        public final LiveRoomScope parentScope;
        public Object roomInstance;

        public __ScopeImpl(LiveRoomScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.gameCpInstanceExt = C21101717bA.LIZ;
            this.roomInstance = parentScope.getRoomInstance();
            this.parentScope = parentScope;
        }

        public final GameCpInstanceScopeExt __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.gameCpInstanceExt == obj) {
                str = "gameCpInstanceExt";
            } else {
                if (this.roomInstance != obj) {
                    return this;
                }
                str = "roomInstance";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.kmp.gamecp.live.api.GameCpInstanceScopeExt
        public final C04N0 getGameCpInstanceExt() {
            return (C04N0) this.gameCpInstanceExt;
        }

        @Override // X.InterfaceC21081417Uz
        public final LiveRoomScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.core.scope.LiveRoomScope
        public final InterfaceC1935207bH getRoomInstance() {
            return (InterfaceC1935207bH) this.roomInstance;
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
