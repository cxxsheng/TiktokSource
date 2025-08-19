package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.mob;

import X.AbstractC1851800yBD;
import X.C0BII;
import X.C0FQE;
import X.C1736950vBy;
import X.C1849320y7D;
import X.C1850600y9H;
import X.C1850840y9f;
import X.C1851220yAH;
import X.C1851400yAZ;
import X.C1851440yAd;
import X.C1851580yAr;
import X.C1851600yAt;
import X.C1851740yB7;
import X.C1852040yBb;
import X.C1852870yCw;
import X.C1866710yZG;
import X.C236600oz;
import X.C240100pY;
import X.C579310Mh4;
import X.InterfaceC1851820yBF;
import X.InterfaceC1851850yBI;
import X.InterfaceC1851930yBQ;
import X.InterfaceC1852070yBe;
import X.InterfaceC1852980yD7;
import X.InterfaceC559030LpS;
import Y.ACallableS0S1311000_36;
import Y.ACallableS9S2100000_36;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.abtest.ABIMSkyLightBirthdayModifyShow;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.OnlineListPrivacySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.EnableIMLiveShowLogRefactor;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class SkylightBuryComponent extends SkylightVHComponent<C1852040yBb> implements InterfaceC1851820yBF, InterfaceC1852070yBe {
    public static final Map<String, Object> LJIIL = new LinkedHashMap();
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 725));

    @Override // X.AbstractC1852350yC6
    public boolean LJJLL(C0BII c0bii) {
        return true;
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJJLIIL() {
        C1852040yBb c1852040yBb;
        if (C240100pY.LIZ && this.LJIIIIZZ && (c1852040yBb = (C1852040yBb) this.LIZJ) != null) {
            LJLIIL(c1852040yBb);
        }
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLIIJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C1852040yBb c1852040yBb = (C1852040yBb) this.LIZJ;
        if (c1852040yBb != null) {
            LJLIIL(c1852040yBb);
        }
    }

    @Override // X.AbstractC1852350yC6
    /* renamed from: LJLIL, reason: merged with bridge method [inline-methods] */
    public C1852040yBb LJJZ(C0BII c0bii) {
        Intrinsics.checkNotNull(c0bii, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.vh.model.SkylightVHModel");
        return new C1852040yBb(((C1852870yCw) c0bii).LIZJ);
    }

    @Override // X.InterfaceC1852070yBe
    public final void LJJJJ(C1852870yCw model) {
        RecommendFriendsInfo recommendFriendsInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        Object obj = model.LIZJ;
        if ((obj instanceof RecommendFriendsInfo) && (recommendFriendsInfo = (RecommendFriendsInfo) obj) != null) {
            LJJJJI(recommendFriendsInfo);
        }
    }

    @Override // X.InterfaceC1851820yBF
    public final void LJ(OnlineListPrivacySetting onlineListPrivacySetting) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", "setting");
        c1849320y7D.LJJIFFI("awe_type", "setting");
        c1849320y7D.LJJIFFI("click_type", "cell");
        c1849320y7D.LJIL(LJJLIIIJ() + 1, "index");
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = LJJLIIIIJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(onlineListPrivacySetting));
        C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLIL(C0BII c0bii) {
        BaseInfo baseInfo;
        String strLJIIIZ;
        C1852870yCw c1852870yCw;
        Object obj = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        }
        if ((obj instanceof BaseInfo) && (baseInfo = (BaseInfo) obj) != null && (baseInfo instanceof IconInfo)) {
            IconInfo iconInfo = (IconInfo) baseInfo;
            Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
            AbstractC1851800yBD abstractC1851800yBDLIZ = C1851400yAZ.LIZ(iconInfo.LJJI());
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (abstractC1851800yBDLIZ == null || (strLJIIIZ = abstractC1851800yBDLIZ.LJIIIZ()) == null) {
                strLJIIIZ = "";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("type", strLJIIIZ);
            C1866710yZG.LJFF("online_board_cell_long_press", c1849320y7D.builder());
        }
    }

    public void LJJJJI(RecommendFriendsInfo info) {
        Pair<Boolean, String> pairLJJIJLIJ;
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC1851850yBI interfaceC1851850yBI = (InterfaceC1851850yBI) LJJJZ(InterfaceC1851850yBI.class);
        Boolean first = null;
        if (interfaceC1851850yBI != null) {
            pairLJJIJLIJ = interfaceC1851850yBI.LJJIJLIJ(info);
        } else {
            pairLJJIJLIJ = null;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (pairLJJIJLIJ != null) {
            first = pairLJJIJLIJ.getFirst();
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("awe_type", LJJ(info, first));
        c1849320y7D.LJJIFFI("type", "friend");
        c1849320y7D.LJIL(LJJLIIIJ() + 1, "index");
        c1849320y7D.LJI(-1, "online_dot");
        c1849320y7D.LJJIFFI("click_type", "cell");
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(info));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = LJJLIIIIJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
    }

    public final void LJLIIL(C1852040yBb c1852040yBb) {
        String str;
        InterfaceC1852980yD7 interfaceC1852980yD7 = (InterfaceC1852980yD7) LJJJZ(InterfaceC1852980yD7.class);
        if (interfaceC1852980yD7 != null && interfaceC1852980yD7.LJIILIIL()) {
            return;
        }
        Object obj = c1852040yBb.LIZ;
        if (obj instanceof IconInfo) {
            IconInfo iconInfo = (IconInfo) obj;
            if (!Intrinsics.areEqual(iconInfo.a, "fake_data_action")) {
                LJIILLIIL(iconInfo, false);
                return;
            }
            return;
        }
        if (obj instanceof RecommendFriendsInfo) {
            LJLIIIL((RecommendFriendsInfo) obj, 0);
            return;
        }
        if (!(obj instanceof OnlineListPrivacySetting)) {
            return;
        }
        BaseInfo baseInfo = (BaseInfo) obj;
        if (C236600oz.LIZ && !LJL(Boolean.TRUE, "settings")) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", "setting");
        c1849320y7D.LJJIFFI("awe_type", "setting");
        c1849320y7D.LJIL(LJJLIIIJ() + 1, "index");
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(baseInfo));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = LJJLIIIIJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        if (baseInfo != null) {
            str = baseInfo.a;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "fake_data_action")) {
            return;
        }
        C1866710yZG.LJFF("online_board_cell_show", c1849320y7D.builder());
    }

    public static boolean LJL(Object obj, String str) {
        Map<String, Object> map = LJIIL;
        Object obj2 = ((LinkedHashMap) map).get(str);
        map.put(str, obj);
        return !Intrinsics.areEqual(obj2, obj);
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    /* renamed from: LJLI, reason: merged with bridge method [inline-methods] */
    public final void LJJZZIII(C1852040yBb state, UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJZZIII(state, from);
        if (this.LJIIIIZZ && from == UpdateStateFrom.BIND && !C240100pY.LIZ) {
            LJLIIL(state);
        }
    }

    public String LJJ(RecommendFriendsInfo info, Boolean bool) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info instanceof LiveInfo) {
            return "live";
        }
        if (info.LJIJI()) {
            if (ABIMSkyLightBirthdayModifyShow.LIZ()) {
                return "birthday";
            }
            return "wish";
        }
        return "recommend";
    }

    @Override // X.InterfaceC1851820yBF
    public final void LJJJI(RecommendFriendsInfo info, int i) {
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL;
        String strLJIIIZ;
        String str;
        String imprId;
        LogPbBean logPb;
        Intrinsics.checkNotNullParameter(info, "info");
        if ((!EnableIMLiveShowLogRefactor.LIZ() && Intrinsics.areEqual(info.y, Boolean.TRUE)) || (recommendFriendSubIconLJIILJJIL = info.LJIILJJIL()) == null || (strLJIIIZ = recommendFriendSubIconLJIILJJIL.LJIIIZ()) == null || !C1850600y9H.LIZIZ(strLJIIIZ)) {
            return;
        }
        info.y = Boolean.TRUE;
        if (C1850600y9H.LIZ(strLJIIIZ)) {
            str = "livesdk_co_play_show";
        } else {
            str = "livesdk_live_show";
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c40634.d801766_i");
        sb.append(i + 1);
        View view = null;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), null);
        WeakReference<View> weakReference = C1851740yB7.LJIL;
        if (weakReference != null) {
            view = weakReference.get();
        }
        btmItemBuilder.withView(view);
        info.w = btmSDK.obtainEventBtmParams(btmItemBuilder.build());
        TopOnlineLogic.Companion.getClass();
        RecommendUserResponse recommendUserResponse = TopOnlineLogic.recommendUserResponse;
        if (recommendUserResponse == null || (logPb = recommendUserResponse.getLogPb()) == null || (imprId = logPb.getImprId()) == null) {
            imprId = "";
        }
        ImTask.callInBackground("TopListLiveViewHolder_logLiveShow", new ACallableS9S2100000_36(info, str, imprId, 1));
    }

    public final void LJLIIIL(RecommendFriendsInfo info, Integer num) {
        InterfaceC1851850yBI interfaceC1851850yBI;
        Pair<Boolean, String> pairLJJIJLIJ;
        int iLJIJI;
        HashMap<String, Pair<Boolean, String>> map;
        Intrinsics.checkNotNullParameter(info, "info");
        if ((!info.f10812t) && (interfaceC1851850yBI = (InterfaceC1851850yBI) LJJJZ(InterfaceC1851850yBI.class)) != null && (pairLJJIJLIJ = interfaceC1851850yBI.LJJIJLIJ(info)) != null) {
            if (C240100pY.LIZ) {
                if (info.LJIIL() == null || (!LJL(Boolean.TRUE, r1))) {
                    return;
                }
            } else if (C236600oz.LIZ) {
                if (info.LJIIL() == null || (!LJL(pairLJJIJLIJ.getFirst(), r1))) {
                    return;
                }
            } else {
                String strLJIIL = info.LJIIL();
                HashMap<String, Pair<Boolean, String>> map2 = BaseUserViewHolder.E;
                if (map2 != null) {
                    if (strLJIIL == null) {
                        strLJIIL = "";
                    }
                    Pair<Boolean, String> pair = map2.get(strLJIIL);
                    if (pair != null && pairLJJIJLIJ.getFirst().booleanValue() == pair.getFirst().booleanValue() && TextUtils.isEmpty(pair.getSecond()) == TextUtils.isEmpty(pairLJJIJLIJ.getSecond()) && (num == null || num.intValue() != 5)) {
                        return;
                    }
                }
            }
            String strLJIIL2 = info.LJIIL();
            if (strLJIIL2 != null && (map = BaseUserViewHolder.E) != null) {
                map.put(strLJIIL2, pairLJJIJLIJ);
            }
            if (info.LJJIFFI()) {
                iLJIJI = UserActiveStatusManager.LJIJI(info.LJIIL(), null, false);
            } else {
                iLJIJI = UserActiveStatusManager.LJIJI(info.LJII(), null, true);
            }
            boolean z = !TextUtils.isEmpty(pairLJJIJLIJ.getSecond());
            String second = pairLJJIJLIJ.getSecond();
            if (second == null) {
                second = "";
            }
            if (num != null && num.intValue() == 0) {
                ImTask.callInBackground("TopListActiveStatusViewHolder_logCellNew", new ACallableS0S1311000_36(this, info, second, z, iLJIJI, num, 0));
            } else {
                LJJIJIIJI(info, second, info.LJIILLIIL(false), iLJIJI, false);
            }
        }
    }

    @Override // X.InterfaceC1851820yBF
    public final void LJIILLIIL(IconInfo info, boolean z) {
        String strLJIIIZ;
        int i;
        String str;
        InterfaceC1851930yBQ interfaceC1851930yBQLJI;
        InterfaceC1851930yBQ interfaceC1851930yBQLJI2;
        String str2;
        String strLJJ;
        Intrinsics.checkNotNullParameter(info, "info");
        if (!z && C236600oz.LIZ && (((strLJJ = info.LJJ()) != null || (strLJJ = info.LJIL()) != null) && !LJL(Boolean.TRUE, strLJJ))) {
            return;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        AbstractC1851800yBD abstractC1851800yBDLIZ = C1851400yAZ.LIZ(info.LJJI());
        Map<String, String> mapLJIIJ = info.LJIIJ();
        String str3 = null;
        if (mapLJIIJ != null) {
            strLJIIIZ = mapLJIIJ.get("track_type");
        } else {
            strLJIIIZ = null;
        }
        Map<String, String> mapLJIIJ2 = info.LJIIJ();
        if (mapLJIIJ2 != null) {
            str3 = mapLJIIJ2.get("promot_id");
        }
        Map<String, String> mapLJIIJ3 = info.LJIIJ();
        String str4 = ProfileManager.VERSION;
        if (mapLJIIJ3 != null && (str2 = mapLJIIJ3.get("has_updated")) != null && str2.equals(ProfileManager.VERSION)) {
            i = 1;
        } else {
            i = 0;
        }
        if (info.LJJI() == TopWindowType.DEFAULT.getType()) {
            if (strLJIIIZ == null) {
                strLJIIIZ = String.valueOf(info.LJJI());
            }
        } else if (abstractC1851800yBDLIZ == null || (strLJIIIZ = abstractC1851800yBDLIZ.LJIIIZ()) == null) {
            strLJIIIZ = "";
        }
        if (!z && !C240100pY.LIZ) {
            HashSet<String> hashSet = C1851600yAt.s;
            if (hashSet != null && hashSet.contains(strLJIIIZ)) {
                return;
            }
            HashSet<String> hashSet2 = C1851600yAt.s;
            if (hashSet2 != null) {
                hashSet2.add(strLJIIIZ);
            }
        }
        if (C1851440yAd.LIZ(info) || info.LJJI() == TopWindowType.SelfVisibleAvatar.getType()) {
            if (!UserActiveStatusManager.LJIJJ()) {
                str4 = "0";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("online_dot", str4);
            c1849320y7D.LJJIFFI("chat_type", "private");
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("type", "business");
        c1849320y7D2.LJJIFFI("awe_type", strLJIIIZ);
        c1849320y7D2.LJJIFFI("click_type", "cell");
        c1849320y7D2.LJIL(LJJLIIIJ() + 1, "index");
        if (info.LJJI() == TopWindowType.SchoolInfo.getType()) {
            c1849320y7D2.LJJIFFI("to_user_id", PlatformAbility.LIZIZ.getAccount().getCurUserId());
            c1849320y7D2.LJIL(i, "has_update_circle");
        } else if (info.LJJI() == TopWindowType.PromoteInfo.getType()) {
            if (str3 == null) {
                str3 = "";
            }
            c1849320y7D2.LJJIFFI("activity_id", str3);
        } else if (info.LJJI() == TopWindowType.TogetherWatchBigRoom.getType()) {
            c1849320y7D2.LJJIFFI("awe_type", "co_play_watch");
        } else if (info.LJJI() == TopWindowType.CloseFriend.getType()) {
            C1851220yAH c1851220yAH = C1851220yAH.LIZ;
            int iLJJI = info.LJJI();
            String strValueOf = String.valueOf(info.LJJIFFI());
            c1851220yAH.getClass();
            if (C1851220yAH.LIZJ(iLJJI, 1, strValueOf)) {
                c1849320y7D2.LJJIFFI("awe_type", "close_friend_self");
            }
        } else if (info.LJJI() == TopWindowType.NearbyGroup.getType()) {
            c1849320y7D2.LJIL(1, "is_nearby");
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = LJJLIIIIJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D2.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        c1849320y7D2.LJJIFFI("content_type", C1851580yAr.LIZ(info));
        c1849320y7D2.LJJIFFI("to_user_id", C0FQE.LIZ());
        if (z) {
            str = "online_board_cell_click";
        } else {
            str = "online_board_cell_show";
        }
        C1866710yZG.LJFF(str, c1849320y7D2.builder());
        if (z) {
            if (abstractC1851800yBDLIZ != null && (interfaceC1851930yBQLJI2 = abstractC1851800yBDLIZ.LJI()) != null) {
                interfaceC1851930yBQLJI2.LIZ(info);
                return;
            }
            return;
        }
        if (abstractC1851800yBDLIZ == null || (interfaceC1851930yBQLJI = abstractC1851800yBDLIZ.LJI()) == null) {
            return;
        }
        interfaceC1851930yBQLJI.LIZIZ(info);
    }

    @Override // X.InterfaceC1851820yBF
    public final void LJIIIIZZ(RecommendFriendsInfo info, Pair activeStatusPair, Integer num) {
        HashMap<String, Pair<Boolean, String>> map;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(activeStatusPair, "activeStatusPair");
        String strLJIIL = info.LJIIL();
        if (strLJIIL != null && (map = BaseUserViewHolder.E) != null) {
            map.put(strLJIIL, activeStatusPair);
        }
        InterfaceC1852980yD7 interfaceC1852980yD7 = (InterfaceC1852980yD7) LJJJZ(InterfaceC1852980yD7.class);
        if (interfaceC1852980yD7 != null && interfaceC1852980yD7.LJIILIIL()) {
            return;
        }
        boolean z = !TextUtils.isEmpty((CharSequence) activeStatusPair.getSecond());
        String str = (String) activeStatusPair.getSecond();
        if (str == null) {
            str = "";
        }
        boolean zBooleanValue = ((Boolean) activeStatusPair.getFirst()).booleanValue();
        if (num != null && num.intValue() == 0) {
            ImTask.callInBackground("BaseUserViewHolder_logShow", new ACallableS0S1311000_36(this, info, str, z, zBooleanValue ? 1 : 0, num, 1));
        } else {
            LJJIJIIJI(info, str, info.LJIILLIIL(false), zBooleanValue ? 1 : 0, false);
        }
    }

    public void LJJIJIIJI(RecommendFriendsInfo info, String text, String str, int i, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strLJJ = LJJ(info, Boolean.valueOf(z2));
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(i, "online_dot");
        String str2 = info.v;
        if (str2 == null) {
            str2 = "";
        }
        c1849320y7D.LJJIFFI("request_id", str2);
        if (!z) {
            text = "";
        }
        c1849320y7D.LJJIFFI("online_status", text);
        if (str == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("to_user_id", str);
        c1849320y7D.LJJIFFI("type", "friend");
        c1849320y7D.LJJIFFI("awe_type", strLJJ);
        c1849320y7D.LJIL(LJJLIIIJ() + 1, "index");
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(info));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = LJJLIIIIJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        C1866710yZG.LJFF("online_board_cell_show", c1849320y7D.builder());
    }
}
