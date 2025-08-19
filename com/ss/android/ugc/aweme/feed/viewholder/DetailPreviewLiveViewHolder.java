package com.ss.android.ugc.aweme.feed.viewholder;

import X.C06OY;
import X.C0ZUT;
import X.C0ZVG;
import X.C1627510sLS;
import X.C1EWD;
import X.C917680ZsZ;
import X.C920120ZwV;
import X.C922340a05;
import X.C927380a8D;
import X.C927400a8F;
import X.C927410a8G;
import X.InterfaceC927440a8J;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.PreviewViewHolderType;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCoverWidget;
import com.ss.android.ugc.aweme.feed.widget.detailpreview.DetailWithPluginWidgetGroup;
import com.ss.android.ugc.aweme.feed.widget.detailpreview.LiveInnerRoomWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DetailPreviewLiveViewHolder extends BaseCommonLiveViewHolder {
    public static boolean u;

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final boolean LJIIL() {
        int iHashCode;
        long id;
        InterfaceC927440a8J interfaceC927440a8J;
        Room room;
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null) {
            iHashCode = c920120ZwV.hashCode();
        } else {
            iHashCode = 0;
        }
        C920120ZwV c920120ZwV2 = this.j;
        if (c920120ZwV2 != null && (room = c920120ZwV2.G) != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        String strLIZLLL = C922340a05.LIZLLL(iHashCode, id);
        C920120ZwV c920120ZwV3 = this.j;
        if (c920120ZwV3 == null || (interfaceC927440a8J = c920120ZwV3.C2) == null || !interfaceC927440a8J.LJJJJLI(strLIZLLL)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final void LJIILLIIL(Function1<? super Class<? extends C1627510sLS>, Unit> registerFun) {
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
        registerFun.invoke(C06OY.class);
        registerFun.invoke(C0ZVG.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void setEnterMethodValue(String enterMethodValue) {
        Intrinsics.checkNotNullParameter(enterMethodValue, "enterMethodValue");
        super.setEnterMethodValue(enterMethodValue);
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null) {
            c920120ZwV.v1 = enterMethodValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailPreviewLiveViewHolder(VideoViewHolderProducerParams params) {
        super(params.LIZ, params.LJ, params.LIZJ);
        Intrinsics.checkNotNullParameter(params, "params");
        FeedParam paramP = params.LIZLLL.getParamP();
        if (paramP != null) {
            paramP.isDetailPreviewLiveViewHolder = Boolean.TRUE;
        }
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null) {
            c920120ZwV.z = this.b;
            String str = params.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c920120ZwV.j = str;
            c920120ZwV.L1 = this.c;
            c920120ZwV.V1 = this.o;
            c920120ZwV.T1 = this.n;
            c920120ZwV.b2 = this.a;
            c920120ZwV.u2 = params;
            PreviewViewHolderType previewViewHolderType = PreviewViewHolderType.DetailPreviewLiveViewHolder;
            Intrinsics.checkNotNullParameter(previewViewHolderType, "<set-?>");
            c920120ZwV.x1 = previewViewHolderType;
        }
        LJIIJJI();
        C1EWD.LIZJ(4, "DetailPreviewLive_", "init_DetailPreviewLiveViewHolder");
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final void LJIJI(Function1<? super Class<? extends VHWidget>, Unit> registerFun) {
        boolean zLIZLLL;
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
        C927400a8F c927400a8F = C927410a8G.LIZ;
        if (c927400a8F != null) {
            zLIZLLL = c927400a8F.LIZLLL();
        } else {
            zLIZLLL = false;
        }
        if (!C917680ZsZ.LIZ()) {
            C1EWD.LIZJ(4, "DetailPreviewLive_", "registerWidgets  isPluginReady false");
            u = false;
            registerFun.invoke(DetailWithPluginWidgetGroup.class);
            if (!zLIZLLL) {
                registerFun.invoke(LivePreviewCoverWidget.class);
            }
        } else {
            C1EWD.LIZJ(4, "DetailPreviewLive_", "registerWidgets  isPluginReady true");
            u = true;
        }
        if (!C927380a8D.LIZIZ()) {
            registerFun.invoke(C0ZUT.class);
            if (zLIZLLL) {
                registerFun.invoke(LivePreviewCoverWidget.class);
            }
        }
        registerFun.invoke(LiveInnerRoomWidget.class);
    }
}
