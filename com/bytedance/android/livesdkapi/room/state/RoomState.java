package com.bytedance.android.livesdkapi.room.state;

import android.os.Bundle;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RoomState implements IRoomState {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Function0<Boolean> LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;
    public final int LJIIJ;
    public final Map<String, String> LJIIJJI;
    public final Bundle LJIIL;
    public final int LJIILIIL;
    public final Map<String, String> LJIILJJIL;
    public final Function0<Boolean> LJIILL;
    public final Function0<Boolean> LJIILLIIL;
    public final Function0<Integer> LJIIZILJ;
    public final ImageModel LJIJ;
    public final ImageModel LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final ImageModel LJJI;
    public final StreamUrl LJJIFFI;
    public final String LJJII;
    public final String LJJIII;
    public final ImageModel LJJIIJ;
    public final String LJJIIJZLJL;
    public final boolean LJJIIZ;
    public final Map<String, String> LJJIIZI;
    public boolean LJJIJ;
    public int LJJIJIIJI;
    public String LJJIJIIJIL;

    public void setInPreview(boolean z) {
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final String LIZ() {
        return this.LJJIIJZLJL;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final String LIZJ() {
        return this.LJJIJIIJIL;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final int LIZLLL() {
        return this.LJJIJIIJI;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final boolean LJ() {
        return this.LJJIIZ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final String LJFF() {
        return this.LJJIII;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final String LJI() {
        return this.LJJII;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final Map<String, String> getAdLiveParams() {
        return this.LJJIIZI;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final String getAnchorName() {
        return this.LJIL;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public ImageModel getCartIcon() {
        return this.LJIJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final ImageModel getContentLabel() {
        return this.LJJIIJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final ImageModel getCover() {
        return this.LJJI;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public Map<String, String> getEnterRoomParams() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final Bundle getExtra() {
        return this.LJIIL;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final int getItemType() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public ImageModel getLandscapeCartIcon() {
        return this.LJIJI;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public int getLiveSdkVersion() {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final String getLogPb() {
        return this.LJIJJLI;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public Function0<Integer> getPanelHeight() {
        return this.LJIIZILJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public Map<String, String> getReportParams() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final String getRequestId() {
        return this.LJIJJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public String getRoomAnchorId() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public String getRoomAnchorSecId() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public String getRoomId() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public int getStreamType() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final StreamUrl getStreamUrl() {
        return this.LJJIFFI;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final String getTitle() {
        return this.LJJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final boolean isAnchor() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public boolean isFollowed() {
        return this.LJI;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final boolean isGameRoom() {
        return this.LJJIJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public Function0<Boolean> isInInteractionGameFun() {
        return this.LJIILLIIL;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public Function0<Boolean> isKtvFun() {
        return this.LJIILL;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public Function0<Boolean> isLoginFunc() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public boolean isPortrait() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public boolean isReplayOpen() {
        return this.LJII;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final boolean LIZIZ() {
        return this.LJIIIZ.invoke().booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IRoomState
    public final boolean isLogin() {
        return isLoginFunc().invoke().booleanValue();
    }

    public RoomState(int i, boolean z, boolean z2, String roomId, String roomAnchorId, String roomAnchorSecId, boolean z3, boolean z4, Function0<Boolean> isLoginFunc, Function0<Boolean> hasViewRightFunc, int i2, Map<String, String> reportParams, Bundle extra, int i3, Map<String, String> enterRoomParams, Function0<Boolean> isKtvFun, Function0<Boolean> isInInteractionGameFun, Function0<Integer> panelHeight, ImageModel imageModel, ImageModel imageModel2, String str, String str2, String anchorName, String str3, ImageModel imageModel3, StreamUrl streamUrl, String str4, String str5, ImageModel imageModel4, String str6, boolean z5, Map<String, String> adLiveParams) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomAnchorId, "roomAnchorId");
        Intrinsics.checkNotNullParameter(roomAnchorSecId, "roomAnchorSecId");
        Intrinsics.checkNotNullParameter(isLoginFunc, "isLoginFunc");
        Intrinsics.checkNotNullParameter(hasViewRightFunc, "hasViewRightFunc");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
        Intrinsics.checkNotNullParameter(isKtvFun, "isKtvFun");
        Intrinsics.checkNotNullParameter(isInInteractionGameFun, "isInInteractionGameFun");
        Intrinsics.checkNotNullParameter(panelHeight, "panelHeight");
        Intrinsics.checkNotNullParameter(anchorName, "anchorName");
        Intrinsics.checkNotNullParameter(adLiveParams, "adLiveParams");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = roomId;
        this.LJ = roomAnchorId;
        this.LJFF = roomAnchorSecId;
        this.LJI = z3;
        this.LJII = z4;
        this.LJIIIIZZ = isLoginFunc;
        this.LJIIIZ = hasViewRightFunc;
        this.LJIIJ = i2;
        this.LJIIJJI = reportParams;
        this.LJIIL = extra;
        this.LJIILIIL = i3;
        this.LJIILJJIL = enterRoomParams;
        this.LJIILL = isKtvFun;
        this.LJIILLIIL = isInInteractionGameFun;
        this.LJIIZILJ = panelHeight;
        this.LJIJ = imageModel;
        this.LJIJI = imageModel2;
        this.LJIJJ = str;
        this.LJIJJLI = str2;
        this.LJIL = anchorName;
        this.LJJ = str3;
        this.LJJI = imageModel3;
        this.LJJIFFI = streamUrl;
        this.LJJII = str4;
        this.LJJIII = str5;
        this.LJJIIJ = imageModel4;
        this.LJJIIJZLJL = str6;
        this.LJJIIZ = z5;
        this.LJJIIZI = adLiveParams;
        isInInteractionGameFun().invoke().booleanValue();
    }
}
