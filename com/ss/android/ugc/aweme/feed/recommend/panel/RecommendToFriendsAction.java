package com.ss.android.ugc.aweme.feed.recommend.panel;

import X.C1621630sBy;
import X.C922300a01;
import X.InterfaceC1092890eRA;
import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.dislike.RecommendStatusResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS94S0110000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RecommendToFriendsAction extends OptionAction {
    public final ActionsManager h;
    public boolean i;
    public final DmtToast j;
    public final DmtToast k;
    public final DmtToast l;

    /* renamed from: m, reason: collision with root package name */
    public final long f10071m;
    public final long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendToFriendsAction(ActionsManager actionsManager) {
        long id;
        IRoom liveRoom;
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
        Context context = actionsManager.f;
        DmtToast dmtToastMakeNeutralToast = DmtToast.makeNeutralToast(context, R.string.__res_0x7f111c64);
        Intrinsics.checkNotNullExpressionValue(dmtToastMakeNeutralToast, "makeNeutralToast(...)");
        this.j = dmtToastMakeNeutralToast;
        DmtToast dmtToastMakeNeutralToast2 = DmtToast.makeNeutralToast(context, R.string.__res_0x7f111c63);
        Intrinsics.checkNotNullExpressionValue(dmtToastMakeNeutralToast2, "makeNeutralToast(...)");
        this.k = dmtToastMakeNeutralToast2;
        DmtToast dmtToastMakeNeutralToast3 = DmtToast.makeNeutralToast(context, R.string.__res_0x7f111c62);
        Intrinsics.checkNotNullExpressionValue(dmtToastMakeNeutralToast3, "makeNeutralToast(...)");
        this.l = dmtToastMakeNeutralToast3;
        Aweme aweme = actionsManager.b;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            id = liveRoom.getId();
        } else {
            id = 0;
        }
        this.f10071m = id;
        this.n = 1L;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZJ(final Function1<? super Map<String, ? extends Object>, Unit> function1) {
        Map mapMapOf;
        String ownerUserIdString;
        String string;
        Aweme aweme;
        User author;
        String str;
        User author2;
        IRoom liveRoom;
        IRoom liveRoom2;
        Disposable disposableLIZIZ = RecommendToFriendsHelper.LIZIZ(this.f10071m, 1L, new InterfaceC1092890eRA() { // from class: com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsAction$onShow$1
            @Override // X.InterfaceC1092890eRA
            public final void onFailed() {
                Function1<Map<String, ? extends Object>, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(new HashMap());
                }
            }

            @Override // X.InterfaceC1092890eRA
            public final void LIZ(BaseResponse response) {
                boolean z;
                int i;
                Intrinsics.checkNotNullParameter(response, "response");
                Long status = ((RecommendStatusResponse) response).getStatus();
                if (status != null) {
                    if (status.longValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Pair[] pairArr = new Pair[2];
                    if (z) {
                        i = R.string.__res_0x7f1173d6;
                    } else {
                        i = R.string.__res_0x7f1173d7;
                    }
                    pairArr[0] = TuplesKt.to(MiPushMessage.KEY_TITLE, C1621630sBy.LJJIII(i));
                    pairArr[1] = TuplesKt.to("option_action", new ALambdaS94S0110000_24(this, z, 12));
                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                    Function1<Map<String, ? extends Object>, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(mapHashMapOf);
                    }
                }
            }
        });
        if (disposableLIZIZ != null) {
            ((CompositeDisposable) this.g.getValue()).add(disposableLIZIZ);
        }
        boolean zAreEqual = Intrinsics.areEqual(this.c, "homepage_follow");
        String str2 = ProfileManager.VERSION;
        String requestId = null;
        if (zAreEqual && Intrinsics.areEqual(this.e, "follow_new_feed")) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_follow_outer", ProfileManager.VERSION));
        } else {
            mapMapOf = null;
        }
        String str3 = this.c;
        Aweme aweme2 = this.b;
        if (aweme2 != null && (liveRoom2 = aweme2.getLiveRoom()) != null) {
            ownerUserIdString = liveRoom2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        Aweme aweme3 = this.b;
        if (aweme3 != null && (liveRoom = aweme3.getLiveRoom()) != null) {
            string = Long.valueOf(liveRoom.getId()).toString();
        } else {
            string = null;
        }
        Aweme aweme4 = this.b;
        if (aweme4 != null) {
            requestId = aweme4.getRequestId();
        }
        Aweme aweme5 = this.b;
        if ((aweme5 == null || (author2 = aweme5.getAuthor()) == null || author2.getFollowStatus() != 1) && ((aweme = this.b) == null || (author = aweme.getAuthor()) == null || author.getFollowStatus() != 2)) {
            str2 = "0";
        }
        if (this.i) {
            str = "shared";
        } else {
            str = "not_shared";
        }
        RecommendToFriendsHelper.LJFF(str3, ownerUserIdString, string, requestId, str2, str, mapMapOf);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Map mapMapOf;
        String ownerUserIdString;
        String string;
        Aweme aweme;
        User author;
        User author2;
        IRoom liveRoom;
        Map mapMapOf2;
        String ownerUserIdString2;
        String string2;
        Aweme aweme2;
        User author3;
        User author4;
        IRoom liveRoom2;
        Intrinsics.checkNotNullParameter(v, "v");
        ILiveLongPressPanelService iLiveLongPressPanelService = (ILiveLongPressPanelService) ServiceManager.get().getService(ILiveLongPressPanelService.class);
        if (iLiveLongPressPanelService != null && iLiveLongPressPanelService.isNewLiveLongPressPanelEnable()) {
            this.i = RecommendToFriendsHelper.LIZLLL(this.f10071m, this.n);
        }
        boolean z = this.i;
        String str = ProfileManager.VERSION;
        String requestId = null;
        if (!z) {
            if (RecommendToFriendsHelper.LIZJ(this.n)) {
                EventBusWrapper.post(new C922300a01(this.f10071m));
                RecommendToFriendsHelper.LJII(this.n);
                return;
            }
            if (Intrinsics.areEqual(this.h.c, "homepage_follow") && Intrinsics.areEqual(this.h.h, "follow_new_feed")) {
                mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_follow_outer", ProfileManager.VERSION));
            } else {
                mapMapOf2 = null;
            }
            String str2 = this.c;
            Room room = this.a.o;
            if (room != null) {
                ownerUserIdString2 = room.getOwnerUserIdString();
            } else {
                ownerUserIdString2 = null;
            }
            Aweme aweme3 = this.b;
            if (aweme3 != null && (liveRoom2 = aweme3.getLiveRoom()) != null) {
                string2 = Long.valueOf(liveRoom2.getId()).toString();
            } else {
                string2 = null;
            }
            Aweme aweme4 = this.b;
            if (aweme4 != null) {
                requestId = aweme4.getRequestId();
            }
            Aweme aweme5 = this.b;
            if ((aweme5 == null || (author4 = aweme5.getAuthor()) == null || author4.getFollowStatus() != 1) && ((aweme2 = this.b) == null || (author3 = aweme2.getAuthor()) == null || author3.getFollowStatus() != 2)) {
                str = "0";
            }
            RecommendToFriendsHelper.LJ(str2, ownerUserIdString2, string2, requestId, str, "share", mapMapOf2);
            RecommendToFriendsHelper.LJI(this.f10071m, this.n, true, new InterfaceC1092890eRA() { // from class: X.0eR2
                @Override // X.InterfaceC1092890eRA
                public final void onFailed() {
                    this.LIZ.k.cancel();
                    this.LIZ.k.show();
                }

                @Override // X.InterfaceC1092890eRA
                public final void LIZ(BaseResponse response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.LIZ.j.cancel();
                    this.LIZ.j.show();
                    RecommendToFriendsAction recommendToFriendsAction = this.LIZ;
                    long j = recommendToFriendsAction.f10071m;
                    long j2 = recommendToFriendsAction.n;
                    if (j2 == 0) {
                        C08CD.LIZJ(j, "key_recommend_to_friends_video_id");
                    } else if (j2 == 1) {
                        C08CD.LIZJ(j, "key_recommend_to_friends_room_id");
                    }
                    RecommendToFriendsAction recommendToFriendsAction2 = this.LIZ;
                    EventBusWrapper.post(new C922240Zzv(recommendToFriendsAction2.n, recommendToFriendsAction2.f10071m, true));
                }
            });
            return;
        }
        if (Intrinsics.areEqual(this.h.c, "homepage_follow") && Intrinsics.areEqual(this.h.h, "follow_new_feed")) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_follow_outer", ProfileManager.VERSION));
        } else {
            mapMapOf = null;
        }
        String str3 = this.c;
        Room room2 = this.a.o;
        if (room2 != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        Aweme aweme6 = this.b;
        if (aweme6 != null && (liveRoom = aweme6.getLiveRoom()) != null) {
            string = Long.valueOf(liveRoom.getId()).toString();
        } else {
            string = null;
        }
        Aweme aweme7 = this.b;
        if (aweme7 != null) {
            requestId = aweme7.getRequestId();
        }
        Aweme aweme8 = this.b;
        if ((aweme8 == null || (author2 = aweme8.getAuthor()) == null || author2.getFollowStatus() != 1) && ((aweme = this.b) == null || (author = aweme.getAuthor()) == null || author.getFollowStatus() != 2)) {
            str = "0";
        }
        RecommendToFriendsHelper.LJ(str3, ownerUserIdString, string, requestId, str, "cancel", mapMapOf);
        RecommendToFriendsHelper.LIZ(this.f10071m, this.n, true, new InterfaceC1092890eRA() { // from class: X.0eR3
            @Override // X.InterfaceC1092890eRA
            public final void onFailed() {
                this.LIZ.k.cancel();
                this.LIZ.k.show();
            }

            @Override // X.InterfaceC1092890eRA
            public final void LIZ(BaseResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.LIZ.l.cancel();
                this.LIZ.l.show();
                RecommendToFriendsAction recommendToFriendsAction = this.LIZ;
                long j = recommendToFriendsAction.f10071m;
                long j2 = recommendToFriendsAction.n;
                if (j2 == 0) {
                    C08CD.LIZLLL(j, "key_recommend_to_friends_video_id");
                } else if (j2 == 1) {
                    C08CD.LIZLLL(j, "key_recommend_to_friends_room_id");
                }
                RecommendToFriendsAction recommendToFriendsAction2 = this.LIZ;
                EventBusWrapper.post(new C922240Zzv(recommendToFriendsAction2.n, recommendToFriendsAction2.f10071m, false));
            }
        });
    }
}
