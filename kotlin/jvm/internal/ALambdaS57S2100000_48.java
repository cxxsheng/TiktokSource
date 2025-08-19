package kotlin.jvm.internal;

import X.AbstractC1344790kzS;
import X.AbstractC2260361DSl;
import X.C1344740kzN;
import X.C1382170lxk;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1847660y4X;
import X.C1DMF;
import X.C1DMO;
import X.C2260371DSm;
import X.InterfaceC2258911DMw;
import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightFriendActivePushAniTimeSetting;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.music.network.bean.AwemeSearchMusicList;
import com.ss.android.ugc.aweme.music.network.bean.SearchMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS57S2100000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS57S2100000_48 aLambdaS57S2100000_48, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS57S2100000_48.s1);
        creativeMobEvent.appendParam("schema", aLambdaS57S2100000_48.s0);
        creativeMobEvent.appendParam("rule_name", ((AbstractC2260361DSl) aLambdaS57S2100000_48.l2).LIZ);
        creativeMobEvent.appendParam("rule_block_reason", ((AbstractC2260361DSl) aLambdaS57S2100000_48.l2).LIZIZ);
        creativeMobEvent.appendParam("is_blocked", ObjectExtKt.toInt(!(((AbstractC2260361DSl) aLambdaS57S2100000_48.l2) instanceof C2260371DSm)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS57S2100000_48 aLambdaS57S2100000_48, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("item_id", String.valueOf(((CoverDiagnosePanelContentView) aLambdaS57S2100000_48.l2).f));
        creativeMobEvent.appendParam("cover_shape", ((CoverDiagnosePanelContentView) aLambdaS57S2100000_48.l2).y);
        creativeMobEvent.appendParam("is_second_detect", ((CoverDiagnosePanelContentView) aLambdaS57S2100000_48.l2).z);
        creativeMobEvent.appendParam("detect_result", ((CoverDiagnosePanelContentView) aLambdaS57S2100000_48.l2).A);
        creativeMobEvent.appendParam("low_quality_num", ((CoverDiagnosePanelContentView) aLambdaS57S2100000_48.l2).B);
        creativeMobEvent.appendParam("low_quality_detail", ((CoverDiagnosePanelContentView) aLambdaS57S2100000_48.l2).C);
        String str = aLambdaS57S2100000_48.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("click_area", aLambdaS57S2100000_48.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S2100000_48 aLambdaS57S2100000_48, Object obj) {
        String imprId;
        AbstractC1344790kzS abstractC1344790kzS;
        AwemeSearchMusicList awemeSearchMusicList = (AwemeSearchMusicList) obj;
        SearchMusicDataModel searchMusicDataModel = (SearchMusicDataModel) aLambdaS57S2100000_48.l2;
        searchMusicDataModel.o.LJ = false;
        searchMusicDataModel.el1().setValue(SearchMusicDataModel.LoadingState.None);
        if (awemeSearchMusicList != null) {
            SearchMusicDataModel searchMusicDataModel2 = (SearchMusicDataModel) aLambdaS57S2100000_48.l2;
            String str = aLambdaS57S2100000_48.s1;
            String str2 = aLambdaS57S2100000_48.s0;
            searchMusicDataModel2.o.LIZIZ = awemeSearchMusicList.getCursor();
            searchMusicDataModel2.o.LJFF = awemeSearchMusicList.isHasMore();
            searchMusicDataModel2.o.LIZJ = awemeSearchMusicList.getLogPb();
            C1DMF c1dmf = searchMusicDataModel2.o;
            LogPbBean logPb = awemeSearchMusicList.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            c1dmf.LIZLLL = imprId;
            searchMusicDataModel2.o.LJII = new ArrayList<>();
            List<SearchMusic> listLJJLIIIJLJLI = awemeSearchMusicList.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null && !listLJJLIIIJLJLI.isEmpty()) {
                ArrayList<Object> arrayList = searchMusicDataModel2.o.LJII;
                if (arrayList != null) {
                    LogPbBean logPb2 = awemeSearchMusicList.getLogPb();
                    if (logPb2 == null) {
                        logPb2 = new LogPbBean();
                        logPb2.setImprId("");
                    }
                    arrayList.addAll(C1344740kzN.LIZ(awemeSearchMusicList, logPb2));
                }
                AwemeSearchMusicList.MusicSearchCorrectInfo musicSearchCorrectInfo = awemeSearchMusicList.f;
                if (musicSearchCorrectInfo != null) {
                    C1DMF c1dmf2 = searchMusicDataModel2.o;
                    Intrinsics.checkNotNull(musicSearchCorrectInfo);
                    c1dmf2.LJIIIIZZ = new C1DMO(musicSearchCorrectInfo, str);
                    AbstractC1344790kzS abstractC1344790kzS2 = searchMusicDataModel2.c;
                    if (abstractC1344790kzS2 != null) {
                        abstractC1344790kzS2.LJJIIZ(true);
                    }
                } else {
                    AbstractC1344790kzS abstractC1344790kzS3 = searchMusicDataModel2.c;
                    if (abstractC1344790kzS3 != null) {
                        abstractC1344790kzS3.LJJIIZ(false);
                    }
                    searchMusicDataModel2.o.LJIIIIZZ = null;
                }
                searchMusicDataModel2.jl1(SearchMusicDataModel.ListDataType.Result);
                if (!searchMusicDataModel2.o.LJFF) {
                    searchMusicDataModel2.dl1().setValue(SearchMusicDataModel.LoadMoreState.Empty);
                }
                AwemeSearchMusicList.GlobalDoodleConfig globalDoodleConfig = awemeSearchMusicList.g;
                if (globalDoodleConfig != null && (abstractC1344790kzS = searchMusicDataModel2.c) != null) {
                    abstractC1344790kzS.LJIIZILJ(globalDoodleConfig.getFeedbackEntranceTitle(), globalDoodleConfig.getFeedbackEntranceSubtitle(), globalDoodleConfig.isShowFeedbackEntrance());
                }
            } else {
                searchMusicDataModel2.el1().setValue(SearchMusicDataModel.LoadingState.Empty);
                AbstractC1344790kzS abstractC1344790kzS4 = searchMusicDataModel2.c;
                if (abstractC1344790kzS4 != null) {
                    abstractC1344790kzS4.LJJIIZ(false);
                }
            }
            AbstractC1344790kzS abstractC1344790kzS5 = searchMusicDataModel2.c;
            if (abstractC1344790kzS5 != null) {
                abstractC1344790kzS5.LJJIJIIJI(awemeSearchMusicList, true);
            }
            InterfaceC2258911DMw interfaceC2258911DMw = searchMusicDataModel2.b;
            if (interfaceC2258911DMw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchHost");
                interfaceC2258911DMw = null;
            }
            interfaceC2258911DMw.fM(str, awemeSearchMusicList.getLogPb(), str2, searchMusicDataModel2.g, searchMusicDataModel2.h, searchMusicDataModel2.i, searchMusicDataModel2.j, searchMusicDataModel2.k);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S2100000_48 aLambdaS57S2100000_48, Object obj) {
        String imprId;
        AbstractC1344790kzS abstractC1344790kzS;
        AwemeSearchMusicList awemeSearchMusicList = (AwemeSearchMusicList) obj;
        SearchMusicDataModel searchMusicDataModel = (SearchMusicDataModel) aLambdaS57S2100000_48.l2;
        searchMusicDataModel.o.LJ = false;
        searchMusicDataModel.el1().setValue(SearchMusicDataModel.LoadingState.None);
        SearchMusicDataModel searchMusicDataModel2 = (SearchMusicDataModel) aLambdaS57S2100000_48.l2;
        String str = aLambdaS57S2100000_48.s1;
        String str2 = aLambdaS57S2100000_48.s0;
        searchMusicDataModel2.o.LIZIZ = awemeSearchMusicList.getCursor();
        searchMusicDataModel2.o.LJFF = awemeSearchMusicList.isHasMore();
        searchMusicDataModel2.o.LIZJ = awemeSearchMusicList.getLogPb();
        C1DMF c1dmf = searchMusicDataModel2.o;
        LogPbBean logPb = awemeSearchMusicList.getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        c1dmf.LIZLLL = imprId;
        searchMusicDataModel2.o.LJII = new ArrayList<>();
        List<SearchMusic> listLJJLIIIJLJLI = awemeSearchMusicList.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null && !listLJJLIIIJLJLI.isEmpty()) {
            ArrayList<Object> arrayList = searchMusicDataModel2.o.LJII;
            if (arrayList != null) {
                Intrinsics.checkNotNull(awemeSearchMusicList);
                LogPbBean logPb2 = awemeSearchMusicList.getLogPb();
                if (logPb2 == null) {
                    logPb2 = new LogPbBean();
                    logPb2.setImprId("");
                }
                arrayList.addAll(C1344740kzN.LIZ(awemeSearchMusicList, logPb2));
            }
            AwemeSearchMusicList.MusicSearchCorrectInfo musicSearchCorrectInfo = awemeSearchMusicList.f;
            if (musicSearchCorrectInfo == null) {
                searchMusicDataModel2.o.getClass();
                AbstractC1344790kzS abstractC1344790kzS2 = searchMusicDataModel2.c;
                if (abstractC1344790kzS2 != null) {
                    abstractC1344790kzS2.LJJIIZ(false);
                }
                searchMusicDataModel2.o.LJIIIIZZ = null;
            } else {
                C1DMF c1dmf2 = searchMusicDataModel2.o;
                Intrinsics.checkNotNull(musicSearchCorrectInfo);
                c1dmf2.LJIIIIZZ = new C1DMO(musicSearchCorrectInfo, str);
                AbstractC1344790kzS abstractC1344790kzS3 = searchMusicDataModel2.c;
                if (abstractC1344790kzS3 != null) {
                    abstractC1344790kzS3.LJJIIZ(true);
                }
            }
            searchMusicDataModel2.jl1(SearchMusicDataModel.ListDataType.Result);
            if (!searchMusicDataModel2.o.LJFF) {
                searchMusicDataModel2.dl1().setValue(SearchMusicDataModel.LoadMoreState.Empty);
            }
            AwemeSearchMusicList.GlobalDoodleConfig globalDoodleConfig = awemeSearchMusicList.g;
            if (globalDoodleConfig != null && (abstractC1344790kzS = searchMusicDataModel2.c) != null) {
                abstractC1344790kzS.LJIIZILJ(globalDoodleConfig.getFeedbackEntranceTitle(), globalDoodleConfig.getFeedbackEntranceSubtitle(), globalDoodleConfig.isShowFeedbackEntrance());
            }
        } else {
            searchMusicDataModel2.o.getClass();
            searchMusicDataModel2.el1().setValue(SearchMusicDataModel.LoadingState.Empty);
            AbstractC1344790kzS abstractC1344790kzS4 = searchMusicDataModel2.c;
            if (abstractC1344790kzS4 != null) {
                abstractC1344790kzS4.LJJIIZ(false);
            }
        }
        AbstractC1344790kzS abstractC1344790kzS5 = searchMusicDataModel2.c;
        if (abstractC1344790kzS5 != null) {
            abstractC1344790kzS5.LJJIJIIJI(awemeSearchMusicList, true);
        }
        InterfaceC2258911DMw interfaceC2258911DMw = searchMusicDataModel2.b;
        if (interfaceC2258911DMw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchHost");
            interfaceC2258911DMw = null;
        }
        interfaceC2258911DMw.fM(str, awemeSearchMusicList.getLogPb(), str2, searchMusicDataModel2.g, searchMusicDataModel2.h, searchMusicDataModel2.i, searchMusicDataModel2.j, searchMusicDataModel2.k);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS57S2100000_48 aLambdaS57S2100000_48, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && iMUser.getUid() != null) {
            if (((FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2).getLeftShowTime() > ImLightFriendActivePushAniTimeSetting.LIZ()) {
                LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                C1735060v8v c1735060v8v = new C1735060v8v();
                c1735060v8v.LJFF(((FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2).entryConf);
                c1735060v8v.LJIILIIL(iMUser.getUid());
                c1735060v8v.LJI(new C1734970v8m("click_inner_push", null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "get_online")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "get_online")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048562));
                FriendActiveNotificationWidget friendActiveNotificationWidget = (FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2;
                c1735060v8v.LIZIZ(new C1737590vD0(friendActiveNotificationWidget.actionTv, friendActiveNotificationWidget.avatarIv));
                c1735060v8v.LJII(new C1382170lxk(true, 2));
                lightInteractionService.LIZJ(c1735060v8v.LIZ());
                FriendActiveNotificationWidget friendActiveNotificationWidget2 = (FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2;
                friendActiveNotificationWidget2.dismissRightNow = false;
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FriendActiveNotificationWidget$sayHello$1_invoke_delayHandler");
                friendActiveNotificationWidget2.delayHandler = transmitHandler;
                FriendActiveNotificationWidget friendActiveNotificationWidget3 = (FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2;
                Handler handler = friendActiveNotificationWidget3.delayHandler;
                if (handler != null) {
                    handler.postDelayed(friendActiveNotificationWidget3.dismissRunnable, ImLightFriendActivePushAniTimeSetting.LIZ());
                }
                Context context = ((FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ((FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2).getRootBannerView();
                C1847660y4X.LIZ(iMUser, context, aLambdaS57S2100000_48.s0, AFLambdaS346S0000000_48.get$arr$(308));
            } else {
                LightInteractionService lightInteractionService2 = LightInteractionService.LIZIZ;
                C1735060v8v c1735060v8v2 = new C1735060v8v();
                c1735060v8v2.LJFF(((FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2).entryConf);
                c1735060v8v2.LJIILIIL(iMUser.getUid());
                c1735060v8v2.LJI(new C1734970v8m("click_inner_push", null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "get_online")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "get_online")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048562));
                lightInteractionService2.LIZJ(c1735060v8v2.LIZ());
                Context context2 = ((FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2).getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ((FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2).getRootBannerView();
                C1847660y4X.LIZ(iMUser, context2, aLambdaS57S2100000_48.s0, new ALambdaS879S0100000_48((FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2, 289));
            }
        } else {
            Context context3 = ((FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2).mRootView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            String str = aLambdaS57S2100000_48.s1;
            FriendActivePushHandler.Companion.getClass();
            FriendActiveActionHelper.Companion.LJ(context3, str, FriendActivePushHandler.tag, aLambdaS57S2100000_48.s0, null, null, "get_online", ((FriendActiveNotificationWidget) aLambdaS57S2100000_48.l2).getRootBannerView());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S2100000_48(SearchMusicDataModel searchMusicDataModel, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchMusicDataModel;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S2100000_48(String str, String str2, AbstractC2260361DSl abstractC2260361DSl, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = abstractC2260361DSl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S2100000_48(FriendActiveNotificationWidget friendActiveNotificationWidget, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = friendActiveNotificationWidget;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S2100000_48(CoverDiagnosePanelContentView coverDiagnosePanelContentView, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = coverDiagnosePanelContentView;
        this.s1 = str;
        this.s0 = str2;
    }
}
