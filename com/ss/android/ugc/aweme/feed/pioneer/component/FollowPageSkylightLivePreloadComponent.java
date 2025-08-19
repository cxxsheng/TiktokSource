package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.AbstractC922680a0d;
import X.C01Z8;
import X.C039G;
import X.C0O4K;
import X.C1178804cZ;
import X.C141Y;
import X.C2255108lm;
import X.C630990OiE;
import X.C910640ZhD;
import X.C923160a1P;
import X.C927870a90;
import X.C939740aS9;
import X.InterfaceC927910a94;
import android.os.Bundle;
import android.util.LongSparseArray;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.experiment.LiveSkylightPreloadConfig;
import com.ss.android.ugc.aweme.feed.experiment.LiveSkylightPreloadDelaySetting;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageSkylightLivePreloadComponent;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FollowPageSkylightLivePreloadComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection h;
    public long d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(816));
    public C910640ZhD f;
    public ScheduledFuture<?> g;

    static {
        ArrayList arrayList = new ArrayList(5);
        h = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, FollowPageState.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(104, 0, FollowPageState.ON_HANDLE_RESUME_P, false, "handlePageResume"));
        arrayList.add(new C0O4K(105, 0, FollowPageState.ON_HANDLE_PAGE_STOP, false, "handlePageStop"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowPageSkylightLivePreloadComponent";
    }

    public final C910640ZhD LJIIZILJ() {
        C910640ZhD c910640ZhD;
        if (this.f == null) {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService == null || (c910640ZhD = (C910640ZhD) liveService.getLiveSettingValue("live_ai_skylight_preload_predict_config", new C910640ZhD())) == null) {
                c910640ZhD = new C910640ZhD();
            }
            this.f = c910640ZhD;
        }
        C910640ZhD c910640ZhD2 = this.f;
        Intrinsics.checkNotNull(c910640ZhD2);
        return c910640ZhD2;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        InterfaceC927910a94 interfaceC927910a94;
        MutableLiveData mutableLiveDataRk1;
        if (i == 101) {
            InterfaceC927910a94 interfaceC927910a942 = (InterfaceC927910a94) LJIIJ(InterfaceC927910a94.class);
            if (interfaceC927910a942 != null && (mutableLiveDataRk1 = interfaceC927910a942.rk1()) != null) {
                Fragment fragment = this.b;
                Intrinsics.checkNotNull(fragment);
                mutableLiveDataRk1.observe(fragment, new C1178804cZ(new ALambdaS886S0100000_2(this, 221)));
                return;
            }
            return;
        }
        if (i == 102) {
            if (((LiveSkylightPreloadConfig) LiveSkylightPreloadDelaySetting.LIZIZ.getValue()).getResumePredictEnable() && (interfaceC927910a94 = (InterfaceC927910a94) LJIIJ(InterfaceC927910a94.class)) != null && interfaceC927910a94.isSkylightShowing()) {
                LJIJJLI("onResume", false, true);
                return;
            }
            return;
        }
        if (i == 103) {
            LJIJJLI("onStop", false, false);
            return;
        }
        if (i == 104) {
            InterfaceC927910a94 interfaceC927910a943 = (InterfaceC927910a94) LJIIJ(InterfaceC927910a94.class);
            if (interfaceC927910a943 != null && interfaceC927910a943.isSkylightShowing()) {
                LJIJJLI("handlePageResume", false, true);
                return;
            }
            return;
        }
        if (i == 105) {
            LJIJJLI("handlePageStop", false, false);
        }
    }

    public final void LJIJJLI(final String str, final boolean z, final boolean z2) {
        boolean z3;
        if (z2) {
            Calendar calendar = Calendar.getInstance();
            C630990OiE.LIZ.getClass();
            calendar.setTimeInMillis(C630990OiE.LIZIZ + System.currentTimeMillis());
            Lazy lazy = LiveSkylightPreloadDelaySetting.LIZIZ;
            int limitStartTime = ((LiveSkylightPreloadConfig) lazy.getValue()).getLimitStartTime();
            int limitEndTime = ((LiveSkylightPreloadConfig) lazy.getValue()).getLimitEndTime() + 1;
            int i = (calendar.get(11) * 60) + calendar.get(12);
            if (limitStartTime <= i && i < limitEndTime) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                ScheduledFuture<?> scheduledFuture = this.g;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                this.g = null;
                return;
            }
            if (System.currentTimeMillis() - this.d >= LJIIZILJ().LJIIJJI()) {
                this.d = System.currentTimeMillis();
                ScheduledFuture<?> scheduledFuture2 = this.g;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                }
                this.g = null;
                this.g = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0a93
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.a.LJIJ(str, z, z2);
                    }
                }, ((LiveSkylightPreloadConfig) lazy.getValue()).getDelayTime(), TimeUnit.MILLISECONDS);
                return;
            }
            return;
        }
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0a92
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ScheduledFuture<?> scheduledFuture3 = this.a.g;
                if (scheduledFuture3 != null) {
                    scheduledFuture3.cancel(true);
                }
                FollowPageSkylightLivePreloadComponent followPageSkylightLivePreloadComponent = this.a;
                followPageSkylightLivePreloadComponent.g = null;
                followPageSkylightLivePreloadComponent.LJIJ(str, z, z2);
            }
        });
    }

    public final void LJIJ(String str, boolean z, boolean z2) throws JSONException {
        ILiveService iLiveService;
        Pair pair;
        Room roomLIZJ;
        String ownerUserIdString;
        List<? extends C141Y> list;
        Room roomLIZJ2;
        String idStr;
        Integer numValueOf;
        Long lValueOf;
        Long lValueOf2;
        int i;
        Integer numValueOf2;
        boolean z3;
        Boolean enableEnterLiveRoomStreamOptFromFollowSky;
        String idString;
        Boolean bool;
        FollowInfo followInfo;
        FollowInfo followInfo2;
        FollowInfo followInfo3;
        if (LJIIZILJ().LJIILLIIL() && (iLiveService = (ILiveService) this.e.getValue()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("show_skylight", Boolean.valueOf(z2));
            jSONObject.putOpt("trigger_type", str);
            if (z2) {
                this.d = System.currentTimeMillis();
                jSONObject.putOpt("from_click", Boolean.valueOf(z));
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                FragmentActivity fragmentActivityLJIILIIL = LJIILIIL();
                if (fragmentActivityLJIILIIL != null && (list = C2255108lm.LIZ(fragmentActivityLJIILIIL).o) != null) {
                    for (int i2 = 0; i2 < LJIIZILJ().LJIILIIL() && i2 < list.size(); i2++) {
                        JSONObject jSONObject3 = new JSONObject();
                        C939740aS9 c939740aS9 = list.get(i2).LIZIZ;
                        if (c939740aS9 != null && (roomLIZJ2 = c939740aS9.LIZJ()) != null) {
                            jSONObject3.putOpt("index", Integer.valueOf(i2));
                            jSONObject3.putOpt("room_id", Long.valueOf(roomLIZJ2.getId()));
                            User owner = roomLIZJ2.getOwner();
                            if (owner != null) {
                                idStr = owner.getIdStr();
                            } else {
                                idStr = null;
                            }
                            jSONObject3.putOpt("anchor_id", idStr);
                            jSONObject3.putOpt("user_count", Integer.valueOf(roomLIZJ2.getUserCount()));
                            RoomStats stats = roomLIZJ2.getStats();
                            if (stats != null) {
                                numValueOf = Integer.valueOf(stats.getTotalUser());
                            } else {
                                numValueOf = null;
                            }
                            jSONObject3.putOpt("total_user_count", numValueOf);
                            User owner2 = roomLIZJ2.getOwner();
                            if (owner2 != null && (followInfo3 = owner2.getFollowInfo()) != null) {
                                lValueOf = Long.valueOf(followInfo3.getFollowerCount());
                            } else {
                                lValueOf = null;
                            }
                            jSONObject3.putOpt("anchor_fans_count", lValueOf);
                            User owner3 = roomLIZJ2.getOwner();
                            if (owner3 != null && (followInfo2 = owner3.getFollowInfo()) != null) {
                                lValueOf2 = Long.valueOf(followInfo2.getFollowingCount());
                            } else {
                                lValueOf2 = null;
                            }
                            jSONObject3.putOpt("anchor_follow_count", lValueOf2);
                            User owner4 = roomLIZJ2.getOwner();
                            if (owner4 != null && (followInfo = owner4.getFollowInfo()) != null && followInfo.followStatus == 3) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            jSONObject3.putOpt("is_followed", Integer.valueOf(i));
                            User owner5 = roomLIZJ2.getOwner();
                            if (owner5 != null) {
                                numValueOf2 = Integer.valueOf(owner5.getGender());
                            } else {
                                numValueOf2 = null;
                            }
                            jSONObject3.putOpt("gender", numValueOf2);
                            jSONArray.put(jSONObject3);
                            Bundle bundle = new Bundle();
                            bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
                            ILiveService liveService = TTLiveService.getLiveService();
                            if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("enable_multi_player", Boolean.FALSE)) != null && bool.booleanValue()) {
                                bundle.putSparseParcelableArray("live.intent.extra.MORE_BUNDLE", new SparseArray<>());
                            }
                            bundle.putString("live.intent.extra.REQUEST_ID", c939740aS9.LIZIZ());
                            if (roomLIZJ2.isOfficialChannelRoom) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            bundle.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", z3);
                            if (c939740aS9.LJ() == 2) {
                                User userLIZLLL = c939740aS9.LIZLLL();
                                if (userLIZLLL != null) {
                                    idString = userLIZLLL.getIdString();
                                } else {
                                    idString = null;
                                }
                                bundle.putString("link_user_id", idString);
                            }
                            bundle.putInt("live.intent.extra.VR_ROOM_TYPE", roomLIZJ2.getVRType());
                            try {
                                enableEnterLiveRoomStreamOptFromFollowSky = C01Z8.LIZIZ.LIZ.getEnableEnterLiveRoomStreamOptFromFollowSky();
                            } catch (NullValueException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pio.com3.fol53", "geaipre7p", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            }
                            if (enableEnterLiveRoomStreamOptFromFollowSky == null || enableEnterLiveRoomStreamOptFromFollowSky.booleanValue()) {
                                if (!c939740aS9.LJI()) {
                                    C927870a90.LIZ(bundle, roomLIZJ2);
                                }
                            }
                            bundle.putBoolean("key_extra_pull_stream_mute", true);
                            FragmentActivity fragmentActivityLJIILIIL2 = LJIILIIL();
                            Intrinsics.checkNotNull(fragmentActivityLJIILIIL2);
                            C923160a1P c923160a1P = new C923160a1P(fragmentActivityLJIILIIL2, roomLIZJ2);
                            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                            abstractC922680a0d.LJFF = "live_cover";
                            abstractC922680a0d.LJ = "homepage_follow";
                            c923160a1P.LIZ(EntranceTag.TAG_FOLLOW_SKYLIGHT);
                            c923160a1P.LIZIZ.LJII = bundle;
                            jSONObject2.putOpt(String.valueOf(roomLIZJ2.getId()), c923160a1P.LIZIZ());
                        }
                    }
                    pair = TuplesKt.to(jSONArray, jSONObject2);
                } else {
                    pair = TuplesKt.to(jSONArray, jSONObject2);
                }
                jSONObject.putOpt("room_params", pair.getFirst());
                jSONObject.putOpt("room_bundle", pair.getSecond());
                if (LJIIZILJ().LJI()) {
                    LongSparseArray longSparseArray = new LongSparseArray();
                    FragmentActivity fragmentActivityLJIILIIL3 = LJIILIIL();
                    if (fragmentActivityLJIILIIL3 != null) {
                        Iterator<? extends C141Y> it = C2255108lm.LIZ(fragmentActivityLJIILIIL3).o.iterator();
                        while (it.hasNext()) {
                            C939740aS9 c939740aS92 = it.next().LIZIZ;
                            if (c939740aS92 != null && (roomLIZJ = c939740aS92.LIZJ()) != null) {
                                long roomId = roomLIZJ.getRoomId();
                                UserIdCompat.Companion companion = UserIdCompat.Companion;
                                User owner6 = roomLIZJ.getOwner();
                                if (owner6 == null || (ownerUserIdString = owner6.getIdStr()) == null) {
                                    ownerUserIdString = roomLIZJ.getOwnerUserIdString();
                                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                                }
                                longSparseArray.put(roomId, Long.valueOf(companion.toAwemeUserId(ownerUserIdString)));
                            }
                        }
                    }
                    jSONObject.putOpt("room_id_to_anchor_id_map", longSparseArray);
                }
            }
            iLiveService.startAiPredict("aweme_live_skylight_preload", jSONObject, null);
        }
    }
}
