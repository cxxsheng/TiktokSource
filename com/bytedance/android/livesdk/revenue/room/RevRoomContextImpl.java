package com.bytedance.android.livesdk.revenue.room;

import X.C04W4;
import X.C0CCE;
import X.C1617110s4g;
import X.C1617130s4i;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1630090sPc;
import X.C17G4;
import X.C17NH;
import X.C657060PjB;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1630080sPb;
import X.InterfaceC1643940slx;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC20946216rB;
import X.InterfaceC312270C5u;
import X.InterfaceC639450Ovs;
import X.InterfaceC671010QDo;
import X.InterfaceC671020QDp;
import Y.AActionS592S0100000_32;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.utils.DataContextExtensionsKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VideoPlayDataContext;
import com.bytedance.android.livesdk.revenue.pushstream.RevLiveStreamImpl;
import com.bytedance.android.livesdk.revenue.util.ConstantNullableTransformer;
import com.bytedance.android.livesdk.revenue.util.DataContextUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.DesireInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ActivityRoomSkinInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RevRoomContextImpl extends C1627510sLS implements C17G4 {
    public final RoomContext b;
    public final ConstantNullableTransformer c;
    public Pair<Integer, ? extends Map<String, String>> d;

    @Override // X.C17G4
    public final Pair<Integer, Map<String, String>> V80() {
        return this.d;
    }

    @Override // X.C17G4
    public final InterfaceC1702406ep<InterfaceC20946216rB> getLiveStream() {
        return this.c;
    }

    @Override // X.C17G4
    public final InterfaceC1162204Zt<Long> G2() {
        return this.b.G2();
    }

    @Override // X.C17G4
    public final InterfaceC1162204Zt<? extends Boolean> LJI() {
        return this.b.LJI();
    }

    @Override // X.C17G4
    public final InterfaceC1162204Zt<Boolean> LJJJJZI() {
        return this.b.LJJJJZI();
    }

    @Override // X.C17G4
    public final boolean LLFZ() {
        return this.b.LLFZ();
    }

    @Override // X.C17G4
    public final boolean LLJJIJIIJIL() {
        return this.b.LLJJIJIIJIL();
    }

    @Override // X.C17G4
    public final float LLLFF() {
        return this.b.P;
    }

    @Override // X.C17G4
    public final InterfaceC1162204Zt<Long> getCameraId() {
        return this.b.getCameraId();
    }

    @Override // X.C17G4
    public final InterfaceC1162204Zt<Integer> getCleanMode() {
        return this.b.getCleanMode();
    }

    @Override // X.C17G4
    public final InterfaceC1702306eo<Boolean> isAnchor() {
        return this.b.isAnchor();
    }

    @Override // X.C17G4
    public final InterfaceC1162204Zt<Boolean> isCasting() {
        return this.b.isCasting();
    }

    @Override // X.C17G4
    public final boolean isMediaRoom() {
        return this.b.isMediaRoom();
    }

    @Override // X.C17G4
    public final InterfaceC1162704Zy<BackendGeneratedData> j50() {
        return this.b.j50();
    }

    @Override // X.C17G4
    public final boolean vh1() {
        return this.b.isMediaRoom();
    }

    @Override // X.C17G4
    public final boolean x0() {
        return this.b.x0();
    }

    @Override // X.C17G4
    public final boolean x2() {
        return this.b.x2();
    }

    @Override // X.C17G4
    public final InterfaceC20946216rB NI() {
        return (InterfaceC20946216rB) this.c.getValue();
    }

    @Override // X.C17G4
    public final boolean Qv() {
        return isAnchor().getValue().booleanValue();
    }

    @Override // X.C17G4
    public final IBaseUserBase SS() {
        return (IBaseUserBase) ((C1630090sPc) getUser()).getValue();
    }

    @Override // X.C17G4
    public final boolean Xe1() {
        return this.b.getRoom().getValue().hasCommerceGoods;
    }

    @Override // X.C17G4
    public final void bZ0() {
        this.b.Gm1().setValue(Boolean.TRUE);
    }

    @Override // X.C17G4
    public final String eZ() {
        return this.b.tm1().getValue();
    }

    @Override // X.C17G4
    public final InterfaceC1162704Zy<IRoom> getInteractionDataPrepared() {
        return DataContextUtilsKt.LIZJ(this.b.getInteractionDataPrepared(), new C1617130s4i());
    }

    @Override // X.C17G4
    public final C17NH getLiveMode() {
        return this.b.Yl1().getValue();
    }

    @Override // X.C17G4
    public final InterfaceC1162204Zt<IRoom> getRoom() {
        return DataContextUtilsKt.LIZIZ(this.b.getRoom(), new C1617130s4i());
    }

    @Override // X.C17G4
    public final InterfaceC1162204Zt<IBaseUser> getUser() {
        return DataContextUtilsKt.LIZIZ(this.b.getUser(), new C1617130s4i());
    }

    @Override // X.C17G4
    public final IRoomBase sF0() {
        return (IRoomBase) ((C1630090sPc) getRoom()).getValue();
    }

    @Override // X.C17G4
    public final InterfaceC1162204Zt<Boolean> Fa() {
        RoomContext roomContext = this.b;
        return (InterfaceC1162204Zt) roomContext.n5.LIZ(roomContext, MiddlewareRoomContext.z8[137]);
    }

    @Override // X.C17G4
    public final long LJJIJ() {
        return this.b.Hl1().getValue().longValue();
    }

    @Override // X.C17G4
    public final InterfaceC671010QDo LLIIZ() {
        final C0CCE value = this.b.hn1().getValue();
        if (value != null) {
            return new InterfaceC671010QDo(value) { // from class: X.0QDn
                public final C0CCE LIZ;

                @Override // X.InterfaceC671010QDo
                public final C670990QDm LJJIII() {
                    return new C670990QDm(this.LIZ.LJJIII());
                }

                {
                    Intrinsics.checkNotNullParameter(value, "origin");
                    this.LIZ = value;
                }
            };
        }
        return null;
    }

    @Override // X.C17G4
    public final boolean N5() {
        RoomContext roomContext = this.b;
        return ((Boolean) ((InterfaceC1162304Zu) roomContext.H7.LIZ(roomContext, MiddlewareRoomContext.z8[258])).getValue()).booleanValue();
    }

    @Override // X.C17G4
    public final boolean NA() {
        VideoPlayDataContext.f.getClass();
        VideoPlayDataContext videoPlayDataContextLIZJ = C657060PjB.LIZJ();
        if (videoPlayDataContextLIZJ != null && videoPlayDataContextLIZJ.al1().getValue().intValue() != 2) {
            return true;
        }
        return false;
    }

    @Override // X.C17G4
    public final long Si() {
        return this.b.getRoom().getValue().getUserFrom();
    }

    @Override // X.C17G4
    public final Observable<RevPadOrientation> U9() {
        return DataContextExtensionsKt.getOnValuePresent(DataContextUtilsKt.LIZJ(this.b.mm1(), new C1617110s4g()));
    }

    @Override // X.C17G4
    public final long ae() {
        DesireInfo desireInfo = this.b.getRoom().getValue().desireInfo;
        if (desireInfo != null) {
            return desireInfo.desireId;
        }
        return 0L;
    }

    @Override // X.C17G4
    public final Pair<C1627510sLS, Disposable> cO() {
        RoomContext roomContext = this.b;
        return (Pair) ((InterfaceC1702506eq) roomContext.V6.LIZ(roomContext, MiddlewareRoomContext.z8[223])).getValue();
    }

    @Override // X.C17G4
    public final InterfaceC1643940slx getActivityRoomSkinInfo() {
        final ActivityRoomSkinInfo activityRoomSkinInfo = this.b.getRoom().getValue().activityRoomSkinInfo;
        if (activityRoomSkinInfo != null) {
            return new InterfaceC1643940slx(activityRoomSkinInfo) { // from class: X.0s4a
                public final ActivityRoomSkinInfo LIZ;

                @Override // X.InterfaceC1643940slx
                public final Map<Integer, IImageModel> LIZ() {
                    return this.LIZ.horizontalImages;
                }

                @Override // X.InterfaceC1643940slx
                public final Map<Integer, IImageModel> LIZIZ() {
                    return this.LIZ.verticalImages;
                }

                {
                    Intrinsics.checkNotNullParameter(activityRoomSkinInfo, "origin");
                    this.LIZ = activityRoomSkinInfo;
                }
            };
        }
        return null;
    }

    @Override // X.C17G4
    public final long getForbiddenBeforeEnd() {
        OfficialChannelInfo officialChannelInfo = this.b.getRoom().getValue().officialChannelInfo;
        if (officialChannelInfo != null) {
            return officialChannelInfo.forbiddenBeforeEnd;
        }
        return 300L;
    }

    @Override // X.C17G4
    public final String getLogPb() {
        String log_pb = this.b.getRoom().getValue().getLog_pb();
        if (log_pb == null) {
            return "";
        }
        return log_pb;
    }

    @Override // X.C17G4
    public final boolean isLiveTypeSandbox() {
        return this.b.getRoom().getValue().isLiveTypeSandbox();
    }

    @Override // X.C17G4
    public final RevPadOrientation k5() {
        return (RevPadOrientation) DataContextUtilsKt.LIZJ(this.b.mm1(), new C1617110s4g()).getValue();
    }

    @Override // X.C17G4
    public final long la() {
        RoomContext roomContext = this.b;
        return ((Number) ((InterfaceC1162304Zu) roomContext.o6.LIZ(roomContext, MiddlewareRoomContext.z8[191])).getValue()).longValue();
    }

    @Override // X.C17G4
    public final InterfaceC1162204Zt<Boolean> og1() {
        RoomContext roomContext = this.b;
        return (InterfaceC1162204Zt) roomContext.h7.LIZ(roomContext, MiddlewareRoomContext.z8[236]);
    }

    @Override // X.C17G4
    public final Pair<Long, Long> q9() {
        C04W4 value = this.b.Km1().getValue();
        return TuplesKt.to(Long.valueOf(value.LIZ), Long.valueOf(value.LIZIZ));
    }

    @Override // X.C17G4
    public final String uD0() {
        RoomContext roomContext = this.b;
        return (String) ((InterfaceC1162304Zu) roomContext.L.LIZ(roomContext, MiddlewareRoomContext.z8[29])).getValue();
    }

    @Override // X.C17G4
    public final boolean w50() {
        return this.b.getRoom().getValue().isGameCPRoom();
    }

    @Override // X.C17G4
    public final void fk1() {
        VideoPlayDataContext.f.getClass();
        VideoPlayDataContext videoPlayDataContextLIZJ = C657060PjB.LIZJ();
        if (videoPlayDataContextLIZJ != null && videoPlayDataContextLIZJ.al1().getValue().intValue() != 2) {
            videoPlayDataContextLIZJ.al1().setValue(2);
        }
    }

    @Override // X.C17G4
    public final List<ToolbarComponentData> getToolbarDataList() {
        List<IToolbarComponentData> toolbarDataList;
        LiveToolbarData liveToolbarData = this.b.getRoom().getValue().toolbarData;
        if (liveToolbarData != null && (toolbarDataList = liveToolbarData.getToolbarDataList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(toolbarDataList, 10));
            for (IToolbarComponentData iToolbarComponentData : toolbarDataList) {
                Intrinsics.checkNotNull(iToolbarComponentData, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData");
                arrayList.add(iToolbarComponentData);
            }
            return arrayList;
        }
        return null;
    }

    @Override // X.C17G4
    /* renamed from: if */
    public final Observable<InterfaceC671020QDp> mo24if() {
        BehaviorSubject behaviorSubjectLJJIIJ;
        InterfaceC312270C5u value = this.b.in1().getValue();
        if (value != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null) {
            return behaviorSubjectLJJIIJ.map(new AFunctionS464S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(266), 48));
        }
        return null;
    }

    @Override // X.C17G4
    public final Pair<Integer, Integer> jt() {
        int iLJJI;
        int iLJIL;
        WeakReference<AbsLivePlayerView> weakReference;
        AbsLivePlayerView absLivePlayerView;
        WeakReference<AbsLivePlayerView> weakReference2;
        AbsLivePlayerView absLivePlayerView2;
        RoomContext roomContext = this.b;
        if (roomContext != null && (weakReference2 = roomContext.f6251m) != null && (absLivePlayerView2 = weakReference2.get()) != null) {
            iLJJI = absLivePlayerView2.getWidth();
        } else {
            iLJJI = C1621630sBy.LJJI();
        }
        Integer numValueOf = Integer.valueOf(iLJJI);
        RoomContext roomContext2 = this.b;
        if (roomContext2 != null && (weakReference = roomContext2.f6251m) != null && (absLivePlayerView = weakReference.get()) != null) {
            iLJIL = absLivePlayerView.getHeight();
        } else {
            iLJIL = C1621630sBy.LJIL();
        }
        return new Pair<>(numValueOf, Integer.valueOf(iLJIL));
    }

    @Override // X.C17G4
    public final void yh1(Pair<Integer, ? extends Map<String, String>> pair) {
        this.d = pair;
    }

    @Override // X.C17G4
    public final void xq0(Pair<? extends C1627510sLS, ? extends Disposable> pair) {
        RoomContext roomContext = this.b;
        ((InterfaceC1702506eq) roomContext.V6.LIZ(roomContext, MiddlewareRoomContext.z8[223])).LIZLLL(pair);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ohP] */
    public RevRoomContextImpl(RoomContext roomContext) throws Throwable {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = roomContext;
        roomContext.Yk1().subscribe(new AActionS592S0100000_32(this, 39));
        this.c = DataContextUtilsKt.LIZ(roomContext.getLiveStream(), new InterfaceC1630080sPb<InterfaceC639450Ovs, InterfaceC20946216rB>() { // from class: X.0ohP
            @Override // X.InterfaceC1630080sPb
            public final InterfaceC20946216rB LIZ(InterfaceC639450Ovs interfaceC639450Ovs) {
                InterfaceC639450Ovs x = interfaceC639450Ovs;
                Intrinsics.checkNotNullParameter(x, "x");
                return new RevLiveStreamImpl(x);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [T, X.0Ovs] */
            @Override // X.InterfaceC1630080sPb
            public final InterfaceC639450Ovs LIZIZ(InterfaceC20946216rB interfaceC20946216rB) {
                InterfaceC20946216rB y = interfaceC20946216rB;
                Intrinsics.checkNotNullParameter(y, "y");
                return ((AbstractC1487160oh5) y).a;
            }
        });
    }
}
