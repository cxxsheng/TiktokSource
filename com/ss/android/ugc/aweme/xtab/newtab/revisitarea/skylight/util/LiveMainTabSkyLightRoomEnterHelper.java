package com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util;

import X.AbstractC922680a0d;
import X.C1281390jLC;
import X.C2329561G0p;
import X.C620150ODy;
import X.C921650Zyy;
import X.C923160a1P;
import X.C923870a2Y;
import X.C928820aAX;
import X.C932210aG0;
import X.C932530aGW;
import X.C933440aHz;
import X.C937470aOU;
import X.InterfaceC2270331Dmu;
import X.InterfaceC931920aFX;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util.LiveMainTabSkyLightRoomEnterHelper;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS48S0210000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveMainTabSkyLightRoomEnterHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(InterfaceC931920aFX interfaceC931920aFX, FeedItem feedItem) {
        FragmentActivity fragmentActivity;
        C933440aHz c933440aHzLIZJ;
        if (feedItem == null || feedItem.getRoom() == null) {
            return;
        }
        boolean zLIZ = LIZ(interfaceC931920aFX, feedItem);
        Context context = null;
        if (interfaceC931920aFX != null) {
            context = interfaceC931920aFX.getContext();
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (c933440aHzLIZJ = interfaceC931920aFX.LIZJ()) != null) {
            c933440aHzLIZJ.withState(new ALambdaS48S0210000_22(fragmentActivity, feedItem, zLIZ, 11));
        }
    }

    public static boolean LIZ(InterfaceC931920aFX interfaceC931920aFX, FeedItem feedItem) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        Long lValueOf;
        Long value;
        Long value2;
        MutableLiveData<Integer> mutableLiveData;
        Integer value3;
        MutableLiveData<Integer> mutableLiveData2;
        Room room;
        boolean z = false;
        if (LiveTabPerformanceOptSetting.LIZ(4)) {
            if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null) {
                Long value4 = null;
                if (feedItem != null && (room = feedItem.getRoom()) != null) {
                    lValueOf = Long.valueOf(room.getRoomId());
                } else {
                    lValueOf = null;
                }
                MutableLiveData<Long> mutableLiveData3 = liveTabFeedCommonViewModelLIZ.q;
                if (mutableLiveData3 != null) {
                    value = mutableLiveData3.getValue();
                } else {
                    value = null;
                }
                if (Intrinsics.areEqual(lValueOf, value)) {
                    MutableLiveData<Long> mutableLiveData4 = liveTabFeedCommonViewModelLIZ.q;
                    if (mutableLiveData4 != null) {
                        value2 = mutableLiveData4.getValue();
                    } else {
                        value2 = null;
                    }
                    MutableLiveData<Long> mutableLiveData5 = liveTabFeedCommonViewModelLIZ.z;
                    if (mutableLiveData5 != null) {
                        value4 = mutableLiveData5.getValue();
                    }
                    if (Intrinsics.areEqual(value2, value4) && (mutableLiveData = liveTabFeedCommonViewModelLIZ.p) != null && (value3 = mutableLiveData.getValue()) != null && value3.intValue() == 0 && (mutableLiveData2 = liveTabFeedCommonViewModelLIZ.l) != null) {
                        Integer value5 = mutableLiveData2.getValue();
                        int i = C932210aG0.LJIIIZ.LIZ;
                        if (value5 != null && value5.intValue() == i) {
                            z = true;
                        }
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterSamePreviewRoom ");
            sb.append(z);
            C932530aGW.LJ("LiveMainTabSkyLightRoomEnterHelper", StringBuilderCache.release(sb));
        }
        return z;
    }

    public static void LIZLLL(InterfaceC931920aFX interfaceC931920aFX, FeedItem feedItem, long[] jArr, C923870a2Y c923870a2Y, C928820aAX enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        if (feedItem == null || feedItem.getRoom() == null) {
            return;
        }
        Context context = null;
        if (interfaceC931920aFX != null) {
            context = interfaceC931920aFX.getContext();
        }
        if ((context instanceof FragmentActivity) && context != null) {
            boolean zLIZ = LIZ(interfaceC931920aFX, feedItem);
            Bundle bundle = new Bundle();
            bundle.putString("live.intent.extra.REQUEST_ID", feedItem.requestId());
            bundle.putString("live.intent.extra.ENTER_TYPE", "click");
            bundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", jArr);
            if (c923870a2Y != null) {
                bundle.putString("live.intent.extra.PULL_STREAM_DATA", c923870a2Y.LIZ);
                bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", c923870a2Y.LIZIZ);
                bundle.putBoolean("key_extra_pull_stream_mute", c923870a2Y.LIZJ);
            }
            if (zLIZ) {
                bundle.putBoolean("enter_preview_smooth", true);
            }
            bundle.putString("anchor_id", feedItem.getRoom().getOwnerUserIdString());
            Map<String, String> map = enterParams.LJII;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    bundle.putString(entry.getKey(), entry.getValue());
                }
            }
            LiveOuterService.LLLLLLIL().LJJLIL();
            C937470aOU c937470aOU = C620150ODy.LIZ;
            C923160a1P c923160a1P = new C923160a1P(context, feedItem.getRoom().getId());
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJ = "homepage_tablive";
            abstractC922680a0d.LJFF = "live_cover";
            c923160a1P.LIZ(EntranceTag.TAG_LIVE_CHANNEL_SKYLIGHT);
            c923160a1P.LIZIZ.LJII = bundle;
            c937470aOU.LIZJ(c923160a1P);
        }
    }

    public static void LIZJ(final InterfaceC931920aFX interfaceC931920aFX, final FeedItem feedItem, final C1281390jLC snapShot, final long[] jArr, final C923870a2Y c923870a2Y, final C928820aAX enterParams) {
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, snapShot);
        Intrinsics.checkNotNullParameter(snapShot, "snapShot");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        Room room = feedItem.getRoom();
        if (room != null) {
            final LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room);
            liveLogParamFromRoom.LIZ = "homepage_tablive";
            liveLogParamFromRoom.LIZIZ = "live_cover";
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_show", liveLogParamFromRoom);
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                iLiveOuterServiceLLLLLLIL.LLIILZL();
                C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0a1p
                    @Override // X.InterfaceC2270331Dmu
                    public final void onSuccess() {
                        LiveOuterService.LLLLLLIL().LLIIIJ();
                        C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_success", liveLogParamFromRoom);
                        LiveMainTabSkyLightRoomEnterHelper.LIZLLL(interfaceC931920aFX, feedItem, jArr, c923870a2Y, enterParams);
                    }

                    @Override // X.InterfaceC2270331Dmu
                    public final void onFail(int i) {
                        liveLogParamFromRoom.LIZ(Integer.valueOf(i), "error_code");
                        LiveOuterService.LLLLLLIL().LLIIIJ();
                        C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_fail", liveLogParamFromRoom);
                        LiveOuterService.LLLLLLIL().LLIILZL();
                        C2329561G0p.LIZ.LIZLLL(snapShot);
                    }
                }, snapShot);
            }
        }
    }
}
