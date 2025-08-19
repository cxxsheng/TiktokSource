package kotlin.jvm.internal;

import X.AbstractC1019250cWO;
import X.AbstractC984520bcN;
import X.C0G80;
import X.C1001630c3y;
import X.C1003050c6G;
import X.C1003070c6I;
import X.C1008530cF6;
import X.C1014680cP1;
import X.C1017530cTc;
import X.C1018370cUy;
import X.C1018650cVQ;
import X.C1020750cYo;
import X.C1910330zhc;
import X.C1AZ2;
import X.C1B52;
import X.C2203901B7h;
import X.C968050bBo;
import X.C973900bLF;
import X.C984510bcM;
import X.C985550be2;
import X.C992230boo;
import X.C994330bsC;
import X.C995950buo;
import X.InterfaceC1002600c5X;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import X.InterfaceC1916910zsE;
import X.InterfaceC994440bsN;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.download.DownloadView;
import com.bytedance.android.livesdk.interactivity.api.input.viewpager.InputSectionBoard;
import com.bytedance.android.livesdk.interactivity.asr.widget.AnchorAsrHintWidget;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.kmp.live.bean.follow.FollowInfo;
import com.bytedance.kmp.live.room.media.MediaTopAreaViewModel;
import com.bytedance.kmp.live.room.message.KmpMessageListenerDelegate;
import com.bytedance.kmp.live.room.message.KmpMessageListenerDelegate$kmpMessageListener$1$1;
import com.bytedance.kmp.live.service.model.KmpFollowPair;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.preload.PreloadAbility;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.NearbyTabPopupMenu;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuAdapter;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupCloseType;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuStyle;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.netdetector.base.AbsRequestDetectInterceptor;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCoverConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectAdapter;
import com.ss.android.ugc.network.observer.NetworkState;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.CharsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class ALambdaS960S0100000_23 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(C985550be2 c985550be2, int i) {
        super(2);
        this.$t = i;
        this.l0 = c985550be2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS960S0100000_23(InterfaceC1020340cY9 interfaceC1020340cY9, InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY92) {
        super(2);
        this.$t = interfaceC1020340cY92;
        this.l0 = interfaceC1020340cY9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(InterfaceC1916910zsE interfaceC1916910zsE, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1916910zsE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(C1B52 c1b52, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1b52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(DownloadView downloadView, int i) {
        super(2);
        this.$t = i;
        this.l0 = downloadView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(AnchorAsrHintWidget anchorAsrHintWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorAsrHintWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(KmpMessageListenerDelegate kmpMessageListenerDelegate, int i) {
        super(2);
        this.$t = i;
        this.l0 = kmpMessageListenerDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(PreloadAbility preloadAbility, int i) {
        super(2);
        this.$t = i;
        this.l0 = preloadAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(TempoComponentView tempoComponentView, int i) {
        super(2);
        this.$t = i;
        this.l0 = tempoComponentView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(SharkContainerView sharkContainerView, int i) {
        super(2);
        this.$t = i;
        this.l0 = sharkContainerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(NearbyTabPopupMenu nearbyTabPopupMenu, int i) {
        super(2);
        this.$t = i;
        this.l0 = nearbyTabPopupMenu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(RecordConfig.Builder builder, int i) {
        super(2);
        this.$t = i;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(ReadTextEffectAdapter readTextEffectAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = readTextEffectAdapter;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS960S0100000_23(HashMap map, HashMap<String, String> map2) {
        super(2);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(LynxComponentView lynxComponentView, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxComponentView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(C984510bcM c984510bcM, int i) {
        super(2);
        this.$t = i;
        this.l0 = c984510bcM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(InputSectionBoard inputSectionBoard, int i) {
        super(2);
        this.$t = i;
        this.l0 = inputSectionBoard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(AbsRequestDetectInterceptor absRequestDetectInterceptor, int i) {
        super(2);
        this.$t = i;
        this.l0 = absRequestDetectInterceptor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(NearbyTabPopupMenuAdapter nearbyTabPopupMenuAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = nearbyTabPopupMenuAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS960S0100000_23(MediaTopAreaViewModel mediaTopAreaViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = mediaTopAreaViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS960S0100000_23(AbstractC984520bcN abstractC984520bcN, AbstractC984520bcN<C2Model, Object> abstractC984520bcN2) {
        super(2);
        this.$t = abstractC984520bcN2;
        this.l0 = abstractC984520bcN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        long jCurrentTimeMillis;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).floatValue();
        DownloadView downloadView = (DownloadView) aLambdaS960S0100000_23.l0;
        if (zBooleanValue) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        downloadView.E = jCurrentTimeMillis;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        AbstractC1019250cWO selection = (AbstractC1019250cWO) obj2;
        Intrinsics.checkNotNullParameter(selection, "selection");
        ((InputSectionBoard) aLambdaS960S0100000_23.l0).b.b.setCurrentItem(iIntValue, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        AbsElement element = (AbsElement) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(view, "view");
        if (element.LIZJ == null) {
            ((SharkContainerView) aLambdaS960S0100000_23.l0).LIZ(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        C1003050c6G data = (C1003050c6G) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        Function2<? super C1003050c6G, ? super Integer, Unit> function2 = ((NearbyTabPopupMenuAdapter) aLambdaS960S0100000_23.l0).b;
        if (function2 != null) {
            function2.invoke(data, Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        String shootWay = (String) obj;
        String enterFrom = (String) obj2;
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS960S0100000_23.l0;
        builder.shootWay(shootWay);
        builder.enterFrom(enterFrom);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        C2203901B7h mCardManager = (C2203901B7h) obj2;
        Intrinsics.checkNotNullParameter((C2FeedConfig) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(mCardManager, "mCardManager");
        return new C1018370cUy(mCardManager, ((C1B52) aLambdaS960S0100000_23.l0).bl1());
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        C968050bBo key = (C968050bBo) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((PreloadAbility) aLambdaS960S0100000_23.l0).LJI(key, (C973900bLF) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        String eventName = (String) obj;
        JSONObject msg = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C995950buo eventChainMonitorEvent$nearby_release = ((LynxComponentView) aLambdaS960S0100000_23.l0).getEventChainMonitorEvent$nearby_release();
        if (eventChainMonitorEvent$nearby_release != null) {
            eventChainMonitorEvent$nearby_release.LIZLLL(eventName, msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        String eventName = (String) obj;
        JSONObject msg = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C995950buo eventChainMonitorEvent$nearby_release = ((LynxComponentView) aLambdaS960S0100000_23.l0).getEventChainMonitorEvent$nearby_release();
        if (eventChainMonitorEvent$nearby_release != null) {
            eventChainMonitorEvent$nearby_release.LIZLLL(eventName, msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        String eventName = (String) obj;
        JSONObject msg = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C995950buo eventChainMonitorEvent$nearby_release = ((TempoComponentView) aLambdaS960S0100000_23.l0).getEventChainMonitorEvent$nearby_release();
        if (eventChainMonitorEvent$nearby_release != null) {
            eventChainMonitorEvent$nearby_release.LIZLLL(eventName, msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1018650cVQ(context, (InterfaceC1916910zsE) aLambdaS960S0100000_23.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        C2FeedConfig mConfig = (C2FeedConfig) obj;
        C2203901B7h mCardManager = (C2203901B7h) obj2;
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        Intrinsics.checkNotNullParameter(mCardManager, "mCardManager");
        C992230boo c992230boo = new C992230boo(mCardManager);
        NearbyPageType pageType = ((AbstractC984520bcN) aLambdaS960S0100000_23.l0).g.getPageType();
        Intrinsics.checkNotNullParameter(pageType, "<set-?>");
        c992230boo.e = pageType;
        return c992230boo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        C2FeedConfig mConfig = (C2FeedConfig) obj;
        C2203901B7h mCardManager = (C2203901B7h) obj2;
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        Intrinsics.checkNotNullParameter(mCardManager, "mCardManager");
        C992230boo c992230boo = new C992230boo(mCardManager);
        NearbyPageType pageType = ((C984510bcM) aLambdaS960S0100000_23.l0).uV().getPageType();
        Intrinsics.checkNotNullParameter(pageType, "<set-?>");
        c992230boo.e = pageType;
        return c992230boo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        C2203901B7h mCardManager = (C2203901B7h) obj2;
        Intrinsics.checkNotNullParameter((C2FeedConfig) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(mCardManager, "mCardManager");
        C992230boo c992230boo = new C992230boo(mCardManager);
        NearbyPageType nearbyPageType = ((C985550be2) aLambdaS960S0100000_23.l0).LIZLLL;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<set-?>");
        c992230boo.e = nearbyPageType;
        return c992230boo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Aweme aweme = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) ((C0G80) ((InterfaceC1020340cY9) aLambdaS960S0100000_23.l0).LIZIZ()).getData();
        if (familiarFeedList != null) {
            int i = FamiliarDataCustomInsertersKt.LIZ;
            FamiliarFeed familiarFeed = new FamiliarFeed();
            familiarFeed.setAweme(aweme);
            familiarFeedList.LJJLIIIJLJLI(iIntValue, familiarFeed);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        String recordUrl = IMRedPacketCoverConfig.LIZ().getRecordUrl();
        if (!IMExtensionsKt.isNonNullOrEmpty(recordUrl) || recordUrl == null) {
            recordUrl = "https://tp-pay.snssdk.com/usercenter/redpacket?app_id=800029703567&merchant_id=1200002970";
        }
        Activity activity = (Activity) aLambdaS960S0100000_23.l0;
        C1AZ2.LIZIZ(activity, recordUrl, activity.getResources().getString(R.string.__res_0x7f1147fb));
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        CharsKt.checkRadix(16);
        String string = Integer.toString(iIntValue, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        sb.append("FFFFFF");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
        TextView textView = ((AnchorAsrHintWidget) aLambdaS960S0100000_23.l0).c;
        if (textView != null) {
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        int i = 1;
        if (str != null) {
            ((ReadTextEffectAdapter) aLambdaS960S0100000_23.l0).getClass();
            if (Intrinsics.areEqual(str, (Object) null)) {
                i = 4;
            } else {
                Function2<? super String, ? super String, Boolean> function2 = ((ReadTextEffectAdapter) aLambdaS960S0100000_23.l0).g;
                if (function2 == null || !function2.invoke(str, str2).booleanValue()) {
                    i = 0;
                }
            }
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        String method = (String) obj;
        byte[] rawData = (byte[]) obj2;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        KmpMessageListenerDelegate kmpMessageListenerDelegate = (KmpMessageListenerDelegate) aLambdaS960S0100000_23.l0;
        BuildersKt__Builders_commonKt.launch$default(kmpMessageListenerDelegate.LIZJ, null, null, new KmpMessageListenerDelegate$kmpMessageListener$1$1(kmpMessageListenerDelegate, rawData, method, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        NetworkState networkState = (NetworkState) obj;
        HashMap<String, HashMap<String, Object>> detailMap = (HashMap) obj2;
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        Intrinsics.checkNotNullParameter(detailMap, "detailMap");
        AbsRequestDetectInterceptor absRequestDetectInterceptor = (AbsRequestDetectInterceptor) aLambdaS960S0100000_23.l0;
        if (!absRequestDetectInterceptor.LJ) {
            absRequestDetectInterceptor.LJ = true;
            absRequestDetectInterceptor.LIZJ = Long.valueOf(System.currentTimeMillis());
            ((AbsRequestDetectInterceptor) aLambdaS960S0100000_23.l0).LIZLLL = new C1017530cTc(networkState, detailMap);
            AbsRequestDetectInterceptor absRequestDetectInterceptor2 = (AbsRequestDetectInterceptor) aLambdaS960S0100000_23.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detectResultCallback -> networkState:");
            sb.append(networkState);
            sb.append(", detailMap:");
            sb.append(detailMap);
            sb.append('}');
            StringBuilderCache.release(sb);
            absRequestDetectInterceptor2.getClass();
            ((AbsRequestDetectInterceptor) aLambdaS960S0100000_23.l0).LIZIZ(networkState, detailMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        JSONObject jSONObject;
        String key = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "life_extra_info")) {
            String str2 = (String) ((HashMap) aLambdaS960S0100000_23.l0).get(key);
            if (StringUtilKt.isNotNullOrEmpty(str2)) {
                HashMap map = (HashMap) aLambdaS960S0100000_23.l0;
                JSONObject jSONObjectLIZ = C1014680cP1.LIZ(str);
                if (jSONObjectLIZ != null) {
                    jSONObject = new JSONObject(str2);
                    ExtKt.merge(jSONObject, jSONObjectLIZ, false);
                } else {
                    jSONObject = null;
                }
                map.put(key, String.valueOf(jSONObject));
            } else {
                HashMap map2 = (HashMap) aLambdaS960S0100000_23.l0;
                if (str == null) {
                    str = "";
                }
                map2.put(key, str);
            }
        } else {
            HashMap map3 = (HashMap) aLambdaS960S0100000_23.l0;
            if (str == null) {
                str = "";
            }
            map3.put(key, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        JSONObject jSONObject;
        String key = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "life_extra_info")) {
            String str2 = (String) ((HashMap) aLambdaS960S0100000_23.l0).get(key);
            if (StringUtilKt.isNotNullOrEmpty(str2)) {
                HashMap map = (HashMap) aLambdaS960S0100000_23.l0;
                JSONObject jSONObjectLIZ = C1014680cP1.LIZ(str);
                if (jSONObjectLIZ != null) {
                    jSONObject = new JSONObject(str2);
                    ExtKt.merge(jSONObject, jSONObjectLIZ, false);
                } else {
                    jSONObject = null;
                }
                map.put(key, String.valueOf(jSONObject));
            } else {
                HashMap map2 = (HashMap) aLambdaS960S0100000_23.l0;
                if (str == null) {
                    str = "";
                }
                map2.put(key, str);
            }
        } else {
            HashMap map3 = (HashMap) aLambdaS960S0100000_23.l0;
            if (str == null) {
                str = "";
            }
            map3.put(key, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        JSONObject jSONObject;
        String key = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "life_extra_info")) {
            String str2 = (String) ((HashMap) aLambdaS960S0100000_23.l0).get(key);
            if (StringExtKt.isNotNullOrEmpty(str2)) {
                HashMap map = (HashMap) aLambdaS960S0100000_23.l0;
                JSONObject jSONObjectLIZ = C1014680cP1.LIZ(str);
                if (jSONObjectLIZ != null) {
                    jSONObject = new JSONObject(str2);
                    ExtKt.merge(jSONObject, jSONObjectLIZ, false);
                } else {
                    jSONObject = null;
                }
                map.put(key, String.valueOf(jSONObject));
            } else {
                HashMap map2 = (HashMap) aLambdaS960S0100000_23.l0;
                if (str == null) {
                    str = "";
                }
                map2.put(key, str);
            }
        } else {
            HashMap map3 = (HashMap) aLambdaS960S0100000_23.l0;
            if (str == null) {
                str = "";
            }
            map3.put(key, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        String uid = (String) obj;
        FollowInfo followInfo = (FollowInfo) obj2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(followInfo, "followInfo");
        KmpFollowPair kmpFollowPair = new KmpFollowPair();
        kmpFollowPair.LIZIZ = (int) followInfo.LIZ;
        kmpFollowPair.LIZ = uid;
        int i = kmpFollowPair.LIZIZ;
        if (i != 1 && i != 2) {
            ((MediaTopAreaViewModel) aLambdaS960S0100000_23.l0).Zk1();
        } else {
            ((MediaTopAreaViewModel) aLambdaS960S0100000_23.l0).f7890m.setValue(Boolean.TRUE);
            ((MediaTopAreaViewModel) aLambdaS960S0100000_23.l0).o.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS960S0100000_23 aLambdaS960S0100000_23, Object obj, Object obj2) {
        NearbyFeedStyle nearbyFeedStyleLJFF;
        String str;
        NearbyTabPopupMenuStyle nearbyTabPopupMenuStyle;
        InterfaceC994440bsN interfaceC994440bsNLIZJ;
        C1003050c6G data = (C1003050c6G) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        final NearbyTabPopupMenu nearbyTabPopupMenu = (NearbyTabPopupMenu) aLambdaS960S0100000_23.l0;
        NearbyPageType nearbyPageType = nearbyTabPopupMenu.d;
        if (nearbyPageType == NearbyPageType.TAB_NEARBY && NearbyTabPopupMenu.LIZJ(nearbyPageType) && nearbyTabPopupMenu.LJIIJJI()) {
            int i = C1003070c6I.LIZ[data.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i == 4) {
                        C1001630c3y c1001630c3y = nearbyTabPopupMenu.g;
                        if (c1001630c3y != null) {
                            c1001630c3y.LIZJ(data);
                        }
                        NearbyPageType nearbyPageType2 = nearbyTabPopupMenu.d;
                        if (nearbyPageType2 != null) {
                            C1008530cF6.LIZ(nearbyTabPopupMenu.getContext(), nearbyPageType2, null, null);
                        }
                        TimonTransmit.android_view_View_postDelayed(nearbyTabPopupMenu, new Runnable() { // from class: X.0c6E
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                nearbyTabPopupMenu.LIZ(NearbyTabPopupCloseType.PANEL_INNER, false);
                            }
                        }, 500L);
                    }
                } else {
                    nearbyTabPopupMenu.LIZLLL(data, nearbyPageType);
                }
            } else {
                NearbyFeedStyle nearbyFeedStyle = data.LIZJ;
                InterfaceC1002600c5X interfaceC1002600c5X = nearbyTabPopupMenu.f;
                if (interfaceC1002600c5X != null && (interfaceC994440bsNLIZJ = interfaceC1002600c5X.LIZJ()) != null) {
                    nearbyFeedStyleLJFF = interfaceC994440bsNLIZJ.LJFF();
                } else {
                    nearbyFeedStyleLJFF = null;
                }
                if (nearbyFeedStyle != nearbyFeedStyleLJFF) {
                    NearbyContainerViewModel nearbyContainerViewModel = nearbyTabPopupMenu.e;
                    if (nearbyContainerViewModel != null) {
                        nearbyContainerViewModel.switchFeedStyle(new SwitchFeedStyleEvent(SwitchFeedStyleEvent.ClickArea.SWITCH), null);
                    }
                    NearbyFeedStyle nearbyFeedStyle2 = data.LIZJ;
                    if (nearbyFeedStyle2 != null) {
                        NearbyTabPopupMenuAdapter nearbyTabPopupMenuAdapter = nearbyTabPopupMenu.c;
                        if (nearbyTabPopupMenuAdapter != null) {
                            if (nearbyFeedStyle2 == NearbyFeedStyle.FULL) {
                                nearbyTabPopupMenuStyle = NearbyTabPopupMenuStyle.DARK;
                            } else {
                                nearbyTabPopupMenuStyle = NearbyTabPopupMenuStyle.LIGHT;
                            }
                            ArrayList arrayList = new ArrayList();
                            for (C1003050c6G c1003050c6G : nearbyTabPopupMenuAdapter.a) {
                                c1003050c6G.getClass();
                                C1003050c6G c1003050c6G2 = new C1003050c6G(0);
                                c1003050c6G2.LIZ = c1003050c6G.LIZ;
                                c1003050c6G2.LIZIZ = c1003050c6G.LIZIZ;
                                c1003050c6G2.LIZJ = c1003050c6G.LIZJ;
                                c1003050c6G2.LIZLLL = c1003050c6G.LIZLLL;
                                c1003050c6G2.LJ = c1003050c6G.LJ;
                                Intrinsics.checkNotNullParameter(nearbyTabPopupMenuStyle, "<set-?>");
                                c1003050c6G2.LJ = nearbyTabPopupMenuStyle;
                                c1003050c6G2.LJFF = true;
                                arrayList.add(c1003050c6G2);
                            }
                            nearbyTabPopupMenuAdapter.updateData(arrayList);
                        }
                        if (nearbyFeedStyle2.isFull()) {
                            nearbyTabPopupMenu.LIZIZ(NearbyTabPopupMenuStyle.DARK, true);
                        } else {
                            nearbyTabPopupMenu.LIZIZ(NearbyTabPopupMenuStyle.LIGHT, true);
                        }
                    }
                    C1001630c3y c1001630c3y2 = nearbyTabPopupMenu.g;
                    if (c1001630c3y2 != null) {
                        c1001630c3y2.LIZJ(data);
                    }
                    HashMap map = new HashMap();
                    NearbyFeedStyle nearbyFeedStyle3 = data.LIZJ;
                    if (nearbyFeedStyle3 != null) {
                        if (nearbyFeedStyle3.isDual()) {
                            str = "life_dual";
                        } else {
                            str = "full";
                        }
                        map.put("life_homepage_fresh_type", str);
                    }
                    NearbyPageType nearbyPageType3 = nearbyTabPopupMenu.d;
                    if (nearbyPageType3 == null) {
                        nearbyPageType3 = NearbyPageType.TAB_NEARBY;
                    }
                    C994330bsC.LJIIJ(nearbyPageType3, "click_top_icon_fresh_type", map);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
