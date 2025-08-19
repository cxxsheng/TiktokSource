package kotlin.jvm.internal;

import X.C1009660cGv;
import X.C1021060cZJ;
import X.C1021920cah;
import X.C1021970cam;
import X.C1907370zcq;
import X.C21629419e5;
import X.C605302Ho;
import X.C810580VkD;
import X.C819590Vyk;
import X.C996080bv1;
import X.InterfaceC1021410cZs;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.vh.NearbyDualFeedViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeInfoArea;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUiData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUserArea;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUserDiggInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeDiggViewModel;
import com.bytedance.locallife.cube.api.config.LoadType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class ALambdaS42S0301000_23 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S0301000_23 aLambdaS42S0301000_23, Object obj) {
        int i;
        Throwable th = (Throwable) obj;
        ((NearbyDualFeedViewModel) aLambdaS42S0301000_23.l2).e.setValue(((Aweme) aLambdaS42S0301000_23.l0).getAid());
        if (aLambdaS42S0301000_23.i3 == 1) {
            i = R.string.__res_0x7f112497;
        } else {
            i = R.string.__res_0x7f11b4dc;
        }
        C819590Vyk.LJFF((Context) aLambdaS42S0301000_23.l1, th, i);
        ((NearbyDualFeedViewModel) aLambdaS42S0301000_23.l2).Zk1(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS42S0301000_23 aLambdaS42S0301000_23, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            ((C1907370zcq) aLambdaS42S0301000_23.l0).LIZ("lynx_precreate_failed", Log.getStackTraceString(th), MapsKt__MapsKt.mapOf(TuplesKt.to("message", th.getMessage()), TuplesKt.to("loadType", String.valueOf(((LoadType) aLambdaS42S0301000_23.l2).ordinal())), TuplesKt.to("count", String.valueOf(aLambdaS42S0301000_23.i3)), TuplesKt.to("activity", ((Activity) aLambdaS42S0301000_23.l1).getClass().getName())));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS42S0301000_23 aLambdaS42S0301000_23, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            ((C605302Ho) aLambdaS42S0301000_23.l0).LIZ("lynx_precreate_failed", Log.getStackTraceString(th), MapsKt__MapsKt.mapOf(TuplesKt.to("message", th.getMessage()), TuplesKt.to("loadType", String.valueOf(((com.bytedance.ies.ugc.aweme.cube.api.config.LoadType) aLambdaS42S0301000_23.l2).ordinal())), TuplesKt.to("count", String.valueOf(aLambdaS42S0301000_23.i3)), TuplesKt.to("activity", ((Activity) aLambdaS42S0301000_23.l1).getClass().getName())));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S0301000_23 aLambdaS42S0301000_23, Object obj) {
        GuessLikeInfoArea infoArea;
        GuessLikeUserArea user;
        GuessLikeUserDiggInfo digg;
        GuessLikeInfoArea infoArea2;
        GuessLikeUserArea user2;
        GuessLikeUserDiggInfo digg2;
        GuessLikeInfoArea infoArea3;
        GuessLikeUserArea user3;
        GuessLikeUserDiggInfo digg3;
        GuessLikeInfoArea infoArea4;
        GuessLikeUserArea user4;
        GuessLikeUserDiggInfo digg4;
        GuessLikeInfoArea infoArea5;
        GuessLikeUserArea user5;
        GuessLikeUserDiggInfo digg5;
        C810580VkD c810580VkD = (C810580VkD) obj;
        AwemeService.LJIJI().LIZJ(c810580VkD.LIZIZ, c810580VkD.LIZ);
        GuessLikeUiData uiData = ((GuessLikeCardData) aLambdaS42S0301000_23.l0).getUiData();
        if (uiData != null && (infoArea5 = uiData.getInfoArea()) != null && (user5 = infoArea5.getUser()) != null && (digg5 = user5.getDigg()) != null) {
            digg5.setUserDigged(aLambdaS42S0301000_23.i3);
        }
        long diggCount = 0;
        if (aLambdaS42S0301000_23.i3 == 0) {
            GuessLikeUiData uiData2 = ((GuessLikeCardData) aLambdaS42S0301000_23.l0).getUiData();
            if (uiData2 != null && (infoArea3 = uiData2.getInfoArea()) != null && (user3 = infoArea3.getUser()) != null && (digg3 = user3.getDigg()) != null) {
                GuessLikeUiData uiData3 = ((GuessLikeCardData) aLambdaS42S0301000_23.l0).getUiData();
                if (uiData3 != null && (infoArea4 = uiData3.getInfoArea()) != null && (user4 = infoArea4.getUser()) != null && (digg4 = user4.getDigg()) != null) {
                    diggCount = digg4.getDiggCount();
                }
                digg3.setDiggCount(diggCount - 1);
            }
        } else {
            GuessLikeUiData uiData4 = ((GuessLikeCardData) aLambdaS42S0301000_23.l0).getUiData();
            if (uiData4 != null && (infoArea = uiData4.getInfoArea()) != null && (user = infoArea.getUser()) != null && (digg = user.getDigg()) != null) {
                GuessLikeUiData uiData5 = ((GuessLikeCardData) aLambdaS42S0301000_23.l0).getUiData();
                if (uiData5 != null && (infoArea2 = uiData5.getInfoArea()) != null && (user2 = infoArea2.getUser()) != null && (digg2 = user2.getDigg()) != null) {
                    diggCount = digg2.getDiggCount();
                }
                digg.setDiggCount(diggCount + 1);
            }
        }
        C1009660cGv.LIZ(new C21629419e5(13, c810580VkD.LIZ));
        GuessLikeDiggViewModel guessLikeDiggViewModel = (GuessLikeDiggViewModel) aLambdaS42S0301000_23.l2;
        C996080bv1 c996080bv1 = (C996080bv1) aLambdaS42S0301000_23.l1;
        guessLikeDiggViewModel.getClass();
        GuessLikeDiggViewModel.Zk1(true, c996080bv1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS42S0301000_23 aLambdaS42S0301000_23, Object obj) {
        C1021060cZJ it = (C1021060cZJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<InterfaceC1021410cZs> listLJI = ((MsgReachHandler) aLambdaS42S0301000_23.l2).LJI();
        boolean zLJIILJJIL = false;
        if (listLJI != null) {
            C1021970cam c1021970cam = (C1021970cam) aLambdaS42S0301000_23.l1;
            C1021060cZJ c1021060cZJ = (C1021060cZJ) aLambdaS42S0301000_23.l0;
            for (InterfaceC1021410cZs interfaceC1021410cZs : listLJI) {
                C1021060cZJ c1021060cZJLIZ = c1021970cam.LIZ();
                if (c1021060cZJLIZ == null) {
                    c1021060cZJLIZ = c1021060cZJ;
                }
                zLJIILJJIL |= interfaceC1021410cZs.LJIILJJIL(c1021060cZJLIZ);
            }
        }
        if (!zLJIILJJIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(aLambdaS42S0301000_23.i3);
            sb.append("]client not handled clicked, jump to ");
            sb.append(((MsgReachHandler) aLambdaS42S0301000_23.l2).LIZ);
            ALog.i("MsgReachHandler", StringBuilderCache.release(sb));
            MsgReachHandler msgReachHandler = (MsgReachHandler) aLambdaS42S0301000_23.l2;
            C1021920cah c1021920cah = msgReachHandler.LIZIZ;
            String tabId = msgReachHandler.LIZ;
            Bundle bundle = new Bundle();
            bundle.putBoolean("checkShowing", true);
            bundle.putString("route_cid", "MsgReachHandler_showBubble_click");
            c1021920cah.getClass();
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            IHomeTabAbilityCommon iHomeTabAbilityCommonLIZ = c1021920cah.LIZ();
            if (iHomeTabAbilityCommonLIZ != null) {
                iHomeTabAbilityCommonLIZ.switchToTab(tabId, bundle);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(aLambdaS42S0301000_23.i3);
            sb2.append("]client handled clicked");
            ALog.i("MsgReachHandler", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0301000_23(GuessLikeCardData guessLikeCardData, int i, GuessLikeDiggViewModel guessLikeDiggViewModel, C996080bv1 c996080bv1, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = guessLikeCardData;
        this.i3 = i;
        this.l2 = guessLikeDiggViewModel;
        this.l1 = c996080bv1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0301000_23(C1907370zcq c1907370zcq, LoadType loadType, int i, Activity activity, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1907370zcq;
        this.l2 = loadType;
        this.i3 = i;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0301000_23(C605302Ho c605302Ho, com.bytedance.ies.ugc.aweme.cube.api.config.LoadType loadType, int i, Activity activity, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c605302Ho;
        this.l2 = loadType;
        this.i3 = i;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0301000_23(MsgReachHandler msgReachHandler, int i, C1021970cam c1021970cam, C1021060cZJ c1021060cZJ, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = msgReachHandler;
        this.i3 = i;
        this.l1 = c1021970cam;
        this.l0 = c1021060cZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0301000_23(NearbyDualFeedViewModel nearbyDualFeedViewModel, Aweme aweme, int i, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = nearbyDualFeedViewModel;
        this.l0 = aweme;
        this.i3 = i;
        this.l1 = context;
    }
}
