package com.bytedance.ies.xelement.live;

import X.C0ZP4;
import X.InterfaceC943840aYl;
import androidx.lifecycle.Observer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public interface ILynxLiveLight {

    public static final class DefaultImpls {
        public static void addSceneObserve(ILynxLiveLight iLynxLiveLight, InterfaceC943840aYl player, Observer<C0ZP4> observer) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(observer, "observer");
        }

        public static void removeSceneObserve(ILynxLiveLight iLynxLiveLight, InterfaceC943840aYl player, Observer<C0ZP4> observer) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(observer, "observer");
        }

        public static void resumePlay(ILynxLiveLight iLynxLiveLight, InterfaceC943840aYl player) {
            Intrinsics.checkNotNullParameter(player, "player");
        }
    }

    void addSceneObserve(InterfaceC943840aYl interfaceC943840aYl, Observer<C0ZP4> observer);

    ILynxLiveLightPlayer customPlayer();

    boolean isShared(InterfaceC943840aYl interfaceC943840aYl);

    void removeSceneObserve(InterfaceC943840aYl interfaceC943840aYl, Observer<C0ZP4> observer);

    void resumePlay(InterfaceC943840aYl interfaceC943840aYl);

    void xLiveEnterRoom(HashMap<String, Object> map, Object obj, ILynxLiveLightExitRoomListener iLynxLiveLightExitRoomListener);
}
