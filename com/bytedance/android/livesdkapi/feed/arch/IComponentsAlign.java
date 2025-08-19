package com.bytedance.android.livesdkapi.feed.arch;

import X.C1617280s4x;
import X.C1627510sLS;
import X.InterfaceC15989067s;
import X.InterfaceC1939807c1;
import X.InterfaceC19703311wC;
import X.InterfaceC2344361Gj1;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface IComponentsAlign {
    C1617280s4x LIZ(DataCenter dataCenter, VHPreviewContext vHPreviewContext);

    void addPlaceHolderWidget(C1627510sLS c1627510sLS, DataCenter dataCenter, InterfaceC15989067s interfaceC15989067s, InterfaceC1939807c1 interfaceC1939807c1);

    <T> void callController(PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle, T t2, long j, Integer num);

    C1627510sLS createInteractionContext(DataCenter dataCenter, Fragment fragment);

    InterfaceC19703311wC createLiveRoomMessageHandler(IMessageManager iMessageManager);

    boolean createRoomContext(DataCenter dataCenter, long j, Integer num, IMessageManager iMessageManager);

    IRoomState createRoomStats(Room room, DataCenter dataCenter);

    InterfaceC2344361Gj1 createRoomViewHandler(C1627510sLS c1627510sLS, Fragment fragment, DataCenter dataCenter);

    void disRoomContext();

    CommonRoomContext getCommonRoomContext(DataCenter dataCenter, long j);

    boolean initCommonRoomContext(DataCenter dataCenter, CommonRoomContext commonRoomContext);

    void injectPreviewBusinessContext(Context context, DataCenter dataCenter, long j, Room room);

    void injectPreviewBusinessDataCenter(DataCenter dataCenter, Room room);

    void injectPreviewRoomControllerProvider(DataCenter dataCenter, Room room);

    void registerInjectContext(IInjectBusinessContext iInjectBusinessContext);

    void updateRoomControllerHandler(C1627510sLS c1627510sLS, DataCenter dataCenter, Fragment fragment, InterfaceC2344361Gj1 interfaceC2344361Gj1);

    public static final class BindStartExtra {
        public final Context LIZ;
        public final IRoomEventHub LIZIZ;
        public final InterfaceC2344361Gj1 LIZJ;
        public final IRoomState LIZLLL;
        public final InterfaceC19703311wC LJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BindStartExtra)) {
                return false;
            }
            BindStartExtra bindStartExtra = (BindStartExtra) obj;
            return Intrinsics.areEqual(this.LIZ, bindStartExtra.LIZ) && Intrinsics.areEqual(this.LIZIZ, bindStartExtra.LIZIZ) && Intrinsics.areEqual(this.LIZJ, bindStartExtra.LIZJ) && Intrinsics.areEqual(this.LIZLLL, bindStartExtra.LIZLLL) && Intrinsics.areEqual(this.LJ, bindStartExtra.LJ);
        }

        public final int hashCode() {
            int iHashCode = this.LIZ.hashCode() * 31;
            IRoomEventHub iRoomEventHub = this.LIZIZ;
            int iHashCode2 = (iHashCode + (iRoomEventHub == null ? 0 : iRoomEventHub.hashCode())) * 31;
            InterfaceC2344361Gj1 interfaceC2344361Gj1 = this.LIZJ;
            int iHashCode3 = (iHashCode2 + (interfaceC2344361Gj1 == null ? 0 : interfaceC2344361Gj1.hashCode())) * 31;
            IRoomState iRoomState = this.LIZLLL;
            int iHashCode4 = (iHashCode3 + (iRoomState == null ? 0 : iRoomState.hashCode())) * 31;
            InterfaceC19703311wC interfaceC19703311wC = this.LJ;
            return iHashCode4 + (interfaceC19703311wC != null ? interfaceC19703311wC.hashCode() : 0);
        }

        public final Context getContext() {
            return this.LIZ;
        }

        public final IRoomEventHub getEvent() {
            return this.LIZIZ;
        }

        public final InterfaceC2344361Gj1 getHandler() {
            return this.LIZJ;
        }

        public final InterfaceC19703311wC getMessageHandler() {
            return this.LJ;
        }

        public final IRoomState getRoomState() {
            return this.LIZLLL;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("context=");
            sb.append(this.LIZ);
            sb.append(", event = ");
            sb.append(this.LIZIZ);
            return StringBuilderCache.release(sb);
        }

        public BindStartExtra(Context context, IRoomEventHub iRoomEventHub, InterfaceC2344361Gj1 interfaceC2344361Gj1, IRoomState iRoomState, InterfaceC19703311wC interfaceC19703311wC) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = context;
            this.LIZIZ = iRoomEventHub;
            this.LIZJ = interfaceC2344361Gj1;
            this.LIZLLL = iRoomState;
            this.LJ = interfaceC19703311wC;
        }
    }

    public static final class ToolbarBehavior {
        public final String LIZ;
        public final boolean LIZIZ;
        public final boolean LIZJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ToolbarBehavior)) {
                return false;
            }
            ToolbarBehavior toolbarBehavior = (ToolbarBehavior) obj;
            return Intrinsics.areEqual(this.LIZ, toolbarBehavior.LIZ) && this.LIZIZ == toolbarBehavior.LIZIZ && this.LIZJ == toolbarBehavior.LIZJ;
        }

        public final int hashCode() {
            return (((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
        }

        public final String getBehaviorClassName() {
            return this.LIZ;
        }

        public final boolean isFold() {
            return this.LIZIZ;
        }

        public final boolean isFromMsg() {
            return this.LIZJ;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("behaviorClassName=");
            sb.append(this.LIZ);
            sb.append(", isFold = ");
            sb.append(this.LIZIZ);
            sb.append(", isFromMsg = ");
            sb.append(this.LIZJ);
            sb.append(',');
            return StringBuilderCache.release(sb);
        }

        public ToolbarBehavior(String behaviorClassName, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
            this.LIZ = behaviorClassName;
            this.LIZIZ = z;
            this.LIZJ = z2;
        }
    }
}
