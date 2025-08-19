package com.bytedance.android.livesdk.user;

import X.C1781006rV;
import X.C970850bGK;
import Y.AConsumerS89S0100000_1;
import Y.AFunctionS439S0100000_3;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.service.ILiveFollowServiceApi;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS85S1200000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public final class LiveFollowServiceImpl implements ILiveFollowServiceApi {
    public static volatile LiveFollowServiceImpl LIZ;

    public static LiveFollowServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (LiveFollowServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveFollowServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.kmp.live.service.ILiveFollowServiceApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(java.lang.String r8, final java.lang.String r9, final X.C0FBY r10) {
        /*
            r7 = this;
            java.lang.String r0 = "rid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "anchorId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r5 = 0
            long r0 = java.lang.Long.parseLong(r8)     // Catch: java.lang.Throwable -> L1e
            java.lang.Long r6 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L1e
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L21
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L21
            goto L34
        L1e:
            r4 = move-exception
            r6 = r5
            goto L22
        L21:
            r4 = move-exception
        L22:
            java.lang.String r3 = "c.b.a.li.us.LiveFollowServiceImpl"
            java.lang.String r2 = "followUser"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L34:
            if (r6 == 0) goto Ld6
            r6.longValue()
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            long r1 = r6.longValue()
            r0 = 1
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r5, r1, r0)
            if (r0 == 0) goto Ld7
            X.04Zy r0 = r0.yl1()
            if (r0 == 0) goto Ld7
            java.lang.Object r4 = r0.getValue()
            com.bytedance.ies.sdk.widgets.DataCenter r4 = (com.bytedance.ies.sdk.widgets.DataCenter) r4
            if (r4 == 0) goto Ld8
            java.lang.String r0 = "data_room"
            java.lang.Object r3 = r4.get(r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r3
        L5c:
            com.bytedance.android.livesdk.user.FollowWithVerifyParams$BuilderForKt r2 = new com.bytedance.android.livesdk.user.FollowWithVerifyParams$BuilderForKt
            r2.<init>()
            r2.setUserId(r9)
            com.bytedance.android.livesdk.user.FollowParams$AbsBuilder r2 = (com.bytedance.android.livesdk.user.FollowParams.AbsBuilder) r2
            java.lang.String r1 = ""
            if (r3 == 0) goto L70
            java.lang.String r0 = r3.getRequestId()
            if (r0 != 0) goto L71
        L70:
            r0 = r1
        L71:
            r2.setRequestId(r0)
            if (r4 == 0) goto L81
            java.lang.String r0 = "log_enter_live_source"
            java.lang.Object r0 = r4.get(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L81
            r1 = r0
        L81:
            r2.setEnterLiveSource(r1)
            java.lang.String r0 = "live"
            r2.setFromLabel(r0)
            long r0 = r6.longValue()
            r2.setRoomId(r0)
            if (r3 == 0) goto L96
            java.lang.String r5 = r3.getLabels()
        L96:
            r2.setRoomLabels(r5)
            com.bytedance.android.livesdk.user.FollowWithVerifyParams$AbsBuilder r2 = (com.bytedance.android.livesdk.user.FollowWithVerifyParams.AbsBuilder) r2
            java.lang.String r0 = "live_detail"
            r2.setPage(r0)
            com.bytedance.android.livesdk.user.LiveFollowScene r0 = com.bytedance.android.livesdk.user.LiveFollowScene.MEDIA_USER_INFO
            java.util.HashMap r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(r0)
            r2.setExtraParams(r0)
            com.bytedance.android.livesdk.user.FollowWithVerifyParams$AbsBuilder r2 = (com.bytedance.android.livesdk.user.FollowWithVerifyParams.AbsBuilder) r2
            java.lang.String r0 = "follow"
            r2.setScene(r0)
            com.bytedance.android.livesdk.user.FollowWithVerifyParams$AbsBuilder r2 = (com.bytedance.android.livesdk.user.FollowWithVerifyParams.AbsBuilder) r2
            com.bytedance.android.livesdk.user.FollowWithVerifyParams r1 = r2.build()
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            io.reactivex.Observable r1 = r0.followWithRobotVerify(r1)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            X.06rT r0 = new X.06rT
            r0.<init>()
            r1.subscribe(r0)
        Ld6:
            return
        Ld7:
            r4 = r5
        Ld8:
            r3 = r5
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.user.LiveFollowServiceImpl.LJJIII(java.lang.String, java.lang.String, X.0FBY):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Long] */
    @Override // com.bytedance.kmp.live.service.ILiveFollowServiceApi
    public final void LJJJJJ(String rid, String anchorId, C970850bGK callback) {
        Intrinsics.checkNotNullParameter(rid, "rid");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            objectRef.element = Long.valueOf(Long.parseLong(rid));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.us.LiveFollowServiceImpl", "queryFollowStatus", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Long l = (Long) objectRef.element;
        if (l != null) {
            l.longValue();
            Intrinsics.checkNotNullExpressionValue(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithIdExt(anchorId).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(518), 38)).subscribe(new AConsumerS89S0100000_1(new ALambdaS85S1200000_3(objectRef, (Ref.ObjectRef<Long>) callback, (C1781006rV) anchorId, (String) 2), 3), new AConsumerS89S0100000_1(AFLambdaS355S0000000_3.get$arr$(519), 3)), "subscribe(...)");
        }
    }
}
