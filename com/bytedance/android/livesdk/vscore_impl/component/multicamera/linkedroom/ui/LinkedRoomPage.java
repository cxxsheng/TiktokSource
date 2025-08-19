package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui;

import X.AnonymousClass0701;
import X.C1637570sbg;
import X.C1883907Ji;
import X.C1897307Om;
import X.C1898007Ot;
import X.C1898307Ow;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS91S0100000_3;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.OverScrollRecyclerView;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.util.VSLinkedRoomApi;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LinkedRoomPage implements ITabView {
    public final ViewGroup LIZ;
    public final DataCenter LIZIZ;
    public final ITabView.Scene LIZJ;
    public final Function0<Unit> LIZLLL;
    public final OverScrollRecyclerView LJ;
    public final Lazy LJFF;
    public final CompositeDisposable LJI;
    public boolean LJII;

    @Override // com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView
    public final OverScrollRecyclerView view() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView
    public final void onDestroy() {
        this.LJI.clear();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView
    public final void LIZIZ() {
        int iLJIIJ;
        OverScrollRecyclerView overScrollRecyclerView = this.LJ;
        int i = 1;
        if (C1897307Om.LIZ[this.LIZJ.ordinal()] == 1) {
            i = 0;
        }
        overScrollRecyclerView.setLayoutManager(new SSLinearLayoutManager(this.LIZ.getContext(), i));
        this.LJ.setAdapter((RecyclerView.Adapter) this.LJFF.getValue());
        OverScrollRecyclerView overScrollRecyclerView2 = this.LJ;
        final ITabView.Scene scene = this.LIZJ;
        overScrollRecyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.07Op
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int i2 = C1897507Oo.LIZ[scene.ordinal()];
                if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        });
        this.LJ.setUpOverScroll();
        if (this.LIZJ == ITabView.Scene.SCENE_LANDSCAPE) {
            if (RoomKt.LIZ(C1883907Ji.LJ(this.LIZIZ))) {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(12);
            } else {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(6);
            }
            this.LJ.setPadding(0, iLJIIJ, 0, 0);
        }
        if (this.LIZJ == ITabView.Scene.SCENE_PORTRAIT_HORIZONTAL) {
            this.LJ.setPadding(UtilityKotlinExtentionsKt.LJIIJ(12), 0, 0, 0);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView
    public final void onVisible() {
        VSLinkedRoomInfo vSLinkedRoomInfo;
        List<VSLinkedRoomNode> rooms;
        if (this.LJII) {
            return;
        }
        this.LJII = true;
        EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(C1883907Ji.LJ(this.LIZIZ));
        if (episodeExtraInfoLIZ != null && (vSLinkedRoomInfo = episodeExtraInfoLIZ.vsLinkedRoomInfo) != null && (rooms = vSLinkedRoomInfo.getRooms()) != null) {
            ((C1898307Ow) this.LJFF.getValue()).LLLLJI(rooms);
        }
        Observable<C941030aUE<C1898007Ot>> linkedRoom = ((VSLinkedRoomApi) AnonymousClass0701.LJIILIIL().getService(VSLinkedRoomApi.class)).getLinkedRoom("/webcast/show/linked_rooms/", C1883907Ji.LJ(this.LIZIZ).getRoomId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(linkedRoom.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 883), 574), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(521), 574)), this.LJI);
    }

    public LinkedRoomPage(ViewGroup container, DataCenter dataCenter, ITabView.Scene scene, Function0<Unit> dismissAction) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        this.LIZ = container;
        this.LIZIZ = dataCenter;
        this.LIZJ = scene;
        this.LIZLLL = dismissAction;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d3ee0, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.OverScrollRecyclerView");
        this.LJ = (OverScrollRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS834S0100000_3(this, 389));
        this.LJI = new CompositeDisposable();
    }
}
