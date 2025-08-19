package kotlin.jvm.internal;

import X.C1000600c2J;
import X.C1002310c54;
import X.C1006140cBF;
import X.C1010520cIJ;
import X.C1011150cJK;
import X.C1011350cJe;
import X.C1011470cJq;
import X.C1011510cJu;
import X.C1011530cJw;
import X.C1011730cKG;
import X.C1011780cKL;
import X.C1020490cYO;
import X.C1020630cYc;
import X.C1022800cc7;
import X.C1754620veT;
import X.C1835430xko;
import X.C1838770xqC;
import X.C20553215Nv;
import X.C407310FrK;
import X.C978470bSc;
import X.C980180bVN;
import X.C995570buC;
import X.C997300bwz;
import X.InterfaceC1017880cUB;
import X.InterfaceC2287261EXx;
import X.InterfaceC995530bu8;
import X.RunnableC974870bMo;
import Y.AConsumerS110S0100000_23;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.anniex.NearbyC2DiamondAnnieXCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateData;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager$doPreloadInPage$1;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.cache.recall.LoadingReviseStrategy;
import com.ss.android.ugc.aweme.feed.cache.recall.SideReviseStrategy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.NetworkApi;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.dcard.DCardFeedComponent;
import com.ss.android.ugc.aweme.poi.service.DCardAsyncInsertIntent;
import com.ss.android.ugc.aweme.poi.service.DCardInsertState;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.BurningManInfo;
import com.ss.ugc.aweme.GroupInfo;
import com.ss.ugc.aweme.ImSocialBaseData;
import com.ss.ugc.aweme.ImSocialEffectModel;
import com.ss.ugc.aweme.ImSocialRequestType;
import com.ss.ugc.aweme.RandomGroupMemberInfo;
import com.ss.ugc.aweme.RelationshipInfo;
import com.ss.ugc.aweme.SparkInfo;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes17.dex */
public class ALambdaS142S0400000_23 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0400000_23(C1020630cYc c1020630cYc, InterfaceC1017880cUB interfaceC1017880cUB, LoadingReviseStrategy loadingReviseStrategy, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1020630cYc;
        this.l2 = interfaceC1017880cUB;
        this.l3 = loadingReviseStrategy;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0400000_23(Fragment fragment, RunnableC974870bMo runnableC974870bMo, Context context, NearbyPageType nearbyPageType, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragment;
        this.l0 = runnableC974870bMo;
        this.l2 = context;
        this.l3 = nearbyPageType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS142S0400000_23(ImSocialEffectModel imSocialEffectModel, ImSocialEffectModel imSocialEffectModel2, List<ImSocialRequestType> list, CountDownLatch countDownLatch, Map<ImSocialRequestType, ImSocialBaseData> map) {
        super(0);
        this.$t = map;
        this.l2 = imSocialEffectModel;
        this.l0 = imSocialEffectModel2;
        this.l1 = list;
        this.l3 = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        ((NearbyC2BulletCard) aLambdaS142S0400000_23.l3).LJIIIZ((C995570buC) aLambdaS142S0400000_23.l2, (Integer) aLambdaS142S0400000_23.l0, (NearbyC2FmpManager) aLambdaS142S0400000_23.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        NearbyC2DiamondAnnieXCard nearbyC2DiamondAnnieXCard = (NearbyC2DiamondAnnieXCard) aLambdaS142S0400000_23.l3;
        InterfaceC995530bu8<T> interfaceC995530bu8 = nearbyC2DiamondAnnieXCard.a;
        if (interfaceC995530bu8 != 0) {
            interfaceC995530bu8.LJFF(((C980180bVN) aLambdaS142S0400000_23.l0).LIZJ, (Uri) aLambdaS142S0400000_23.l2, nearbyC2DiamondAnnieXCard.d, null, (TemplateData) aLambdaS142S0400000_23.l1);
        }
        ((NearbyC2DiamondAnnieXCard) aLambdaS142S0400000_23.l3).LIZLLL((C980180bVN) aLambdaS142S0400000_23.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        Fragment fragment = (Fragment) aLambdaS142S0400000_23.l0;
        if (fragment instanceof NearbyC2BaseFragment) {
            LifecycleRegistry lifecycleRegistry = ((NearbyC2BaseFragment) fragment).GV().c;
            final NearbyC2LynxCardPreloadManager$doPreloadInPage$1 nearbyC2LynxCardPreloadManager$doPreloadInPage$1 = (NearbyC2LynxCardPreloadManager$doPreloadInPage$1) aLambdaS142S0400000_23.l3;
            final Context context = (Context) aLambdaS142S0400000_23.l1;
            final NearbyPageType nearbyPageType = (NearbyPageType) aLambdaS142S0400000_23.l2;
            lifecycleRegistry.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0bMq
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                    RunnableC974870bMo runnableC974870bMo = nearbyC2LynxCardPreloadManager$doPreloadInPage$1.a;
                    if (runnableC974870bMo != null) {
                        runnableC974870bMo.LIZ();
                    }
                    RunnableC974840bMl runnableC974840bMl = nearbyC2LynxCardPreloadManager$doPreloadInPage$1.b;
                    if (runnableC974840bMl != null) {
                        runnableC974840bMl.j = true;
                        synchronized (runnableC974840bMl.c) {
                            runnableC974840bMl.c.clear();
                        }
                    }
                    RunnableC974870bMo runnableC974870bMo2 = nearbyC2LynxCardPreloadManager$doPreloadInPage$1.c;
                    if (runnableC974870bMo2 != null) {
                        runnableC974870bMo2.LIZ();
                    }
                    NearbyC2LynxCardPreloadManager.LJIJJLI(context, nearbyPageType);
                    NearbyC2LynxCardPreloadManager.LJIJJ(context, nearbyPageType);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        Fragment fragment = (Fragment) aLambdaS142S0400000_23.l1;
        if (fragment instanceof NearbyC2BaseFragment) {
            LifecycleRegistry lifecycleRegistry = ((NearbyC2BaseFragment) fragment).GV().c;
            final RunnableC974870bMo runnableC974870bMo = (RunnableC974870bMo) aLambdaS142S0400000_23.l0;
            final Context context = (Context) aLambdaS142S0400000_23.l2;
            final NearbyPageType nearbyPageType = (NearbyPageType) aLambdaS142S0400000_23.l3;
            lifecycleRegistry.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0bMw
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                    RunnableC974870bMo runnableC974870bMo2 = runnableC974870bMo;
                    if (runnableC974870bMo2 != null) {
                        runnableC974870bMo2.LIZ();
                    }
                    NearbyC2LynxCardPreloadManager.LJIJJ(context, nearbyPageType);
                    NearbyC2LynxCardPreloadManager.LJIJJLI(context, nearbyPageType);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        InterfaceC1017880cUB interfaceC1017880cUB;
        if (C1020490cYO.LIZ((C1020630cYc) aLambdaS142S0400000_23.l1) && (interfaceC1017880cUB = (InterfaceC1017880cUB) aLambdaS142S0400000_23.l2) != null && !interfaceC1017880cUB.isRefreshing()) {
            ((InterfaceC1017880cUB) aLambdaS142S0400000_23.l2).setRefreshing(true);
        }
        ((LoadingReviseStrategy) aLambdaS142S0400000_23.l3).LIZ.LIZ((C1020630cYc) aLambdaS142S0400000_23.l1, (Aweme) aLambdaS142S0400000_23.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        ImSocialEffectModel imSocialEffectModel = (ImSocialEffectModel) aLambdaS142S0400000_23.l1;
        C20553215Nv.LIZIZ.LJIJ(imSocialEffectModel.getConversationId(), new ALambdaS496S0200000_23((Function1) new ALambdaS246S0300000_23((Map) aLambdaS142S0400000_23.l2, (Map<ImSocialRequestType, ImSocialBaseData>) aLambdaS142S0400000_23.l3, (ImSocialRequestType) aLambdaS142S0400000_23.l0, (CountDownLatch) 33), (Function1<? super BurningManInfo, Unit>) imSocialEffectModel, (ImSocialEffectModel) 54));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        String name;
        C1000600c2J c1000600c2J = (C1000600c2J) aLambdaS142S0400000_23.l2;
        if (c1000600c2J.LIZIZ) {
            c1000600c2J.LIZ = false;
            ((C978470bSc) aLambdaS142S0400000_23.l1).LIZIZ("click_method", "0", NearbyMonitorParameterType.METRIC);
            ((C978470bSc) aLambdaS142S0400000_23.l1).LJ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CityChangeHandler cityChangeHandler = (CityChangeHandler) aLambdaS142S0400000_23.l3;
            NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aLambdaS142S0400000_23.l0;
            linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(cityChangeHandler.LIZJ));
            NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
            String str = "";
            if (cityBeanLIZ == null || (name = cityBeanLIZ.getName()) == null) {
                name = "";
            }
            linkedHashMap.put("from_city_name", name);
            String name2 = cityBean.getName();
            if (name2 != null) {
                str = name2;
            }
            linkedHashMap.put("to_city_name", str);
            linkedHashMap.put("click_type", "none");
            C1002310c54.LIZJ("life_window_city_change_click", linkedHashMap);
        }
        ((C1000600c2J) aLambdaS142S0400000_23.l2).LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        ImSocialEffectModel imSocialEffectModel = (ImSocialEffectModel) aLambdaS142S0400000_23.l1;
        ALambdaS246S0300000_23 aLambdaS246S0300000_23 = new ALambdaS246S0300000_23((Map) aLambdaS142S0400000_23.l2, (Map<ImSocialRequestType, ImSocialBaseData>) aLambdaS142S0400000_23.l3, (ImSocialRequestType) aLambdaS142S0400000_23.l0, (CountDownLatch) 34);
        String conversationId = imSocialEffectModel.getConversationId();
        if (conversationId != null && conversationId.length() != 0) {
            C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
            String conversationId2 = imSocialEffectModel.getConversationId();
            if (conversationId2 == null) {
                conversationId2 = "";
            }
            c20553215Nv.LJIILL(conversationId2, new ALambdaS907S0100000_23(aLambdaS246S0300000_23, (Function1<Object, ? extends Object>) 419));
        } else {
            SparkInfo sparkInfo = new SparkInfo(0, 0, 0, 0, 0);
            sparkInfo.setStatus(0);
            sparkInfo.setSuc(false);
            sparkInfo.setErrorMsg("conversationId is null");
            aLambdaS246S0300000_23.invoke(sparkInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        ImSocialEffectModel imSocialEffectModel = (ImSocialEffectModel) aLambdaS142S0400000_23.l1;
        ALambdaS246S0300000_23 aLambdaS246S0300000_23 = new ALambdaS246S0300000_23((Map) aLambdaS142S0400000_23.l2, (Map<ImSocialRequestType, ImSocialBaseData>) aLambdaS142S0400000_23.l3, (ImSocialRequestType) aLambdaS142S0400000_23.l0, (CountDownLatch) 31);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        IMLog2.LJIIJ(iMModuleTag, "getRandomGroupMemberSecUidList ", null);
        String conversationId = imSocialEffectModel.getConversationId();
        if (conversationId != null && conversationId.length() != 0 && imSocialEffectModel.getRandomGroupMemberCount() > 0) {
            Conversation conversationLIZIZ = C1754620veT.LIZ(conversationId).LIZIZ();
            if (conversationLIZIZ != null && conversationLIZIZ.isGroupChat()) {
                IMLog2.LJIIJ(iMModuleTag, "getRandomGroupMemberSecUidList start", null);
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                ALambdaS496S0200000_23 aLambdaS496S0200000_23 = new ALambdaS496S0200000_23((Function1) aLambdaS246S0300000_23, (Function1<? super BurningManInfo, Unit>) imSocialEffectModel, (ImSocialEffectModel) 55);
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                GroupMemberManager.LJIILIIL(conversationId, aLambdaS496S0200000_23, false);
            } else {
                RandomGroupMemberInfo randomGroupMemberInfo = new RandomGroupMemberInfo(0, null);
                randomGroupMemberInfo.setErrorMsg("not group chat");
                randomGroupMemberInfo.setSuc(false);
                aLambdaS246S0300000_23.invoke(randomGroupMemberInfo);
            }
        } else {
            RandomGroupMemberInfo randomGroupMemberInfo2 = new RandomGroupMemberInfo(0, null);
            randomGroupMemberInfo2.setErrorMsg("invalid conversationId or randomGroupMemberCount");
            randomGroupMemberInfo2.setSuc(false);
            aLambdaS246S0300000_23.invoke(randomGroupMemberInfo2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        String str = ((DCardFeedComponent) aLambdaS142S0400000_23.l3).j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("accept insert dcard. scene: ");
        sb.append(((C1011150cJK) aLambdaS142S0400000_23.l0).LIZ.LIZ);
        sb.append(", pos: ");
        sb.append(((C1010520cIJ) aLambdaS142S0400000_23.l1).LIZJ);
        String msg = StringBuilderCache.release(sb);
        ((DCardFeedComponent) aLambdaS142S0400000_23.l3).getContext();
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i(str, msg);
        HashMap<String, C1011510cJu> map = ((DCardFeedComponent) aLambdaS142S0400000_23.l3).f11687m;
        String aid = ((DCardAsyncInsertIntent) aLambdaS142S0400000_23.l2).LIZIZ.getAid();
        if (aid == null) {
            aid = "";
        }
        C1011510cJu c1011510cJu = map.get(aid);
        if (c1011510cJu != null) {
            Aweme aweme = ((DCardAsyncInsertIntent) aLambdaS142S0400000_23.l2).LIZIZ;
            C1010520cIJ c1010520cIJ = (C1010520cIJ) aLambdaS142S0400000_23.l1;
            Intrinsics.checkNotNullParameter(aweme, "<set-?>");
            c1011510cJu.LIZ = aweme;
            C1011530cJw c1011530cJw = c1011510cJu.LIZIZ;
            DCardInsertState dCardInsertState = DCardInsertState.INSERTED;
            c1011530cJw.getClass();
            Intrinsics.checkNotNullParameter(dCardInsertState, "<set-?>");
            c1011530cJw.LIZ = dCardInsertState;
            C1011530cJw c1011530cJw2 = c1011510cJu.LIZIZ;
            c1011530cJw2.LIZIZ = false;
            c1011530cJw2.LIZLLL = Integer.valueOf(c1010520cIJ.LIZJ);
        }
        LifeServiceCardStatus lifeServiceCardStatus = LifeServiceCardStatus.INSERT_CARD;
        C1011470cJq c1011470cJq = ((C1011150cJK) aLambdaS142S0400000_23.l0).LIZ;
        C1011780cKL.LIZ(lifeServiceCardStatus, c1011470cJq.LIZIZ, c1011470cJq.LIZLLL, c1011470cJq.LIZJ, null);
        EventBusWrapper.post(new C1011730cKG(140, "插卡成功", null));
        Function1<? super C1011350cJe, Unit> function1 = ((DCardAsyncInsertIntent) aLambdaS142S0400000_23.l2).LJFF;
        if (function1 == null) {
            return null;
        }
        function1.invoke(new C1011350cJe(true, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        String str = ((DCardFeedComponent) aLambdaS142S0400000_23.l3).j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reject insert dcard, reason: ");
        sb.append(((C1010520cIJ) aLambdaS142S0400000_23.l1).LJ);
        String msg = StringBuilderCache.release(sb);
        ((DCardFeedComponent) aLambdaS142S0400000_23.l3).getContext();
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.w(str, msg);
        HashMap<String, C1011510cJu> map = ((DCardFeedComponent) aLambdaS142S0400000_23.l3).f11687m;
        String aid = ((DCardAsyncInsertIntent) aLambdaS142S0400000_23.l2).LIZIZ.getAid();
        if (aid == null) {
            aid = "";
        }
        C1011510cJu c1011510cJu = map.get(aid);
        if (c1011510cJu != null) {
            Aweme aweme = ((DCardAsyncInsertIntent) aLambdaS142S0400000_23.l2).LIZIZ;
            if (!c1011510cJu.LIZIZ.LIZIZ) {
                Intrinsics.checkNotNullParameter(aweme, "<set-?>");
                c1011510cJu.LIZ = aweme;
                C1011530cJw c1011530cJw = c1011510cJu.LIZIZ;
                DCardInsertState dCardInsertState = DCardInsertState.REJECT;
                c1011530cJw.getClass();
                Intrinsics.checkNotNullParameter(dCardInsertState, "<set-?>");
                c1011530cJw.LIZ = dCardInsertState;
                c1011510cJu.LIZIZ.LIZIZ = false;
            }
        }
        LifeServiceCardStatus lifeServiceCardStatus = LifeServiceCardStatus.LOAD_FAIL;
        C1011470cJq c1011470cJq = ((C1011150cJK) aLambdaS142S0400000_23.l0).LIZ;
        C1011780cKL.LIZ(lifeServiceCardStatus, c1011470cJq.LIZIZ, c1011470cJq.LIZLLL, c1011470cJq.LIZJ, ((C1010520cIJ) aLambdaS142S0400000_23.l1).LJ);
        EventBusWrapper.post(new C1011730cKG(140, "插卡失败", ((C1010520cIJ) aLambdaS142S0400000_23.l1).LJ));
        Function1<? super C1011350cJe, Unit> function1 = ((DCardAsyncInsertIntent) aLambdaS142S0400000_23.l2).LJFF;
        if (function1 != null) {
            function1.invoke(new C1011350cJe(false, ((C1010520cIJ) aLambdaS142S0400000_23.l1).LJ));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        final int i;
        if (!((SideReviseStrategy) aLambdaS142S0400000_23.l3).LIZIZ || (C1022800cc7.LIZ == 0 && C1020490cYO.LIZ((C1020630cYc) aLambdaS142S0400000_23.l2))) {
            BaseListFragmentPanel baseListFragmentPanel = (BaseListFragmentPanel) aLambdaS142S0400000_23.l1;
            baseListFragmentPanel.getFeedContext();
            int iLJIIIIZZ = baseListFragmentPanel.feedViewPagerContext().LJIIIIZZ();
            BaseListFragmentPanel baseListFragmentPanel2 = (BaseListFragmentPanel) aLambdaS142S0400000_23.l1;
            baseListFragmentPanel2.getFeedContext();
            Aweme currentItem = baseListFragmentPanel2.feedDataContext().getCurrentItem();
            String aid = null;
            if (currentItem != null) {
                aid = currentItem.getAid();
            }
            if (Intrinsics.areEqual(aid, ((Aweme) aLambdaS142S0400000_23.l0).getAid()) && ((BaseListFragmentPanel) aLambdaS142S0400000_23.l1).getAdapter().getItems().size() > (i = iLJIIIIZZ + 1)) {
                BaseListFragmentPanel baseListFragmentPanel3 = (BaseListFragmentPanel) aLambdaS142S0400000_23.l1;
                baseListFragmentPanel3.getFeedContext();
                baseListFragmentPanel3.feedViewPagerContext().moveViewPagerToNext(((SideReviseStrategy) aLambdaS142S0400000_23.l3).LIZ);
                BaseListFragmentPanel baseListFragmentPanel4 = (BaseListFragmentPanel) aLambdaS142S0400000_23.l1;
                baseListFragmentPanel4.getFeedContext();
                VerticalViewPager verticalViewPagerLJFF = baseListFragmentPanel4.feedViewPagerContext().LJFF();
                if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                    final int i2 = ((SideReviseStrategy) aLambdaS142S0400000_23.l3).LIZJ;
                    verticalViewPagerLJFF.LJIIIZ(new InterfaceC2287261EXx(i, i2) { // from class: X.0ccJ
                        public final int a;
                        public final int b;
                        public final long c;
                        public boolean d;

                        @Override // X.InterfaceC2287261EXx
                        public final /* synthetic */ void RR() {
                        }

                        @Override // X.InterfaceC2287261EXx
                        public final /* synthetic */ void onCurrentPageDataChanged() {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i3) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrolled(int i3, float f, int i4) {
                        }

                        @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageSelected(int i3) throws JSONException {
                            int i4;
                            if (!this.d && i3 != (i4 = this.a)) {
                                this.d = true;
                                if (i3 == i4 - 1) {
                                    C1022820cc9.LJ(this.b, 1);
                                } else {
                                    if (i3 != i4 + 1 || System.currentTimeMillis() - this.c > PageSessionHandleDelay.DEFAULT) {
                                        return;
                                    }
                                    C1022820cc9.LJ(this.b, 2);
                                }
                            }
                        }

                        {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            this.a = i;
                            this.b = i2;
                            this.c = jCurrentTimeMillis;
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        String name;
        ImSocialEffectModel imSocialEffectModel = (ImSocialEffectModel) aLambdaS142S0400000_23.l1;
        ALambdaS246S0300000_23 aLambdaS246S0300000_23 = new ALambdaS246S0300000_23((Map) aLambdaS142S0400000_23.l2, (Map<ImSocialRequestType, ImSocialBaseData>) aLambdaS142S0400000_23.l3, (ImSocialRequestType) aLambdaS142S0400000_23.l0, (CountDownLatch) 32);
        String conversationId = imSocialEffectModel.getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        Conversation conversationLIZIZ = C1754620veT.LIZ(conversationId).LIZIZ();
        if (conversationLIZIZ != null && !conversationLIZIZ.isSingleChat()) {
            ConversationCoreInfo coreInfo = conversationLIZIZ.getCoreInfo();
            if (coreInfo != null) {
                name = coreInfo.getName();
            } else {
                name = null;
            }
            C1838770xqC.LIZ.getClass();
            String strLIZ = C1835430xko.LIZ(conversationLIZIZ);
            if (strLIZ == null || strLIZ.length() == 0) {
                strLIZ = conversationLIZIZ.getCoreInfo().getIcon();
            }
            GroupInfo groupInfo = new GroupInfo(conversationLIZIZ.getConversationId(), strLIZ, name, conversationLIZIZ.getMemberCount());
            groupInfo.setSuc(true);
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGroupInfo groupInfo ");
            sb.append(groupInfo);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            aLambdaS246S0300000_23.invoke(groupInfo);
        } else {
            GroupInfo groupInfo2 = new GroupInfo(null, null, null, 0);
            groupInfo2.setSuc(false);
            groupInfo2.setErrorMsg("not group chat or no conversation");
            aLambdaS246S0300000_23.invoke(groupInfo2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS142S0400000_23 aLambdaS142S0400000_23) {
        long jLongValue;
        ImSocialEffectModel imSocialEffectModel = (ImSocialEffectModel) aLambdaS142S0400000_23.l2;
        List list = (List) aLambdaS142S0400000_23.l0;
        ALambdaS246S0300000_23 aLambdaS246S0300000_23 = new ALambdaS246S0300000_23(list, (List<ImSocialRequestType>) aLambdaS142S0400000_23.l1, (CountDownLatch) aLambdaS142S0400000_23.l3, (Map<ImSocialRequestType, ImSocialBaseData>) 35);
        String conversationId = imSocialEffectModel.getConversationId();
        String str = "";
        if (conversationId == null) {
            conversationId = "";
        }
        Conversation conversationLIZIZ = C1754620veT.LIZ(conversationId).LIZIZ();
        if (conversationLIZIZ == null) {
            ArrayList arrayList = new ArrayList();
            RelationshipInfo relationshipInfo = new RelationshipInfo(false, Boolean.FALSE, null, 0L, 0L);
            relationshipInfo.setErrorMsg("conversation is null");
            relationshipInfo.setSuc(false);
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "getAggregationInfos error conversation is null", null);
            arrayList.add(relationshipInfo);
            aLambdaS246S0300000_23.invoke(arrayList);
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == ImSocialRequestType.RelationshipInfo) {
                    if (conversationLIZIZ.isGroupChat()) {
                        arrayList2.add(2);
                    } else {
                        arrayList2.add(1);
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            String senderSecUid = imSocialEffectModel.getSenderSecUid();
            if (senderSecUid != null) {
                str = senderSecUid;
            }
            arrayList3.add(str);
            Long conversationShortId = imSocialEffectModel.getConversationShortId();
            if (conversationShortId != null) {
                jLongValue = conversationShortId.longValue();
            } else {
                jLongValue = 0;
            }
            C407310FrK c407310FrK = new C407310FrK(arrayList3, arrayList2, Long.valueOf(jLongValue), imSocialEffectModel.getConversationType());
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryAggregationInfo start  types ");
            sb.append(arrayList2);
            sb.append(' ');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            NetworkApi.LIZ.getClass();
            NetworkApi.Companion.LIZ().queryAggregationInfo(c407310FrK).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(aLambdaS246S0300000_23, (Function1<Object, ? extends Object>) 416), 62), new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(aLambdaS246S0300000_23, (Function1<Object, ? extends Object>) 417), 62));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0400000_23(DCardFeedComponent dCardFeedComponent, C1010520cIJ c1010520cIJ, DCardAsyncInsertIntent dCardAsyncInsertIntent, C1011150cJK c1011150cJK, int i) {
        super(0);
        this.$t = i;
        this.l3 = dCardFeedComponent;
        this.l1 = c1010520cIJ;
        this.l2 = dCardAsyncInsertIntent;
        this.l0 = c1011150cJK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0400000_23(CityChangeHandler cityChangeHandler, C1000600c2J c1000600c2J, C978470bSc c978470bSc, NearbyCities.CityBean cityBean, int i) {
        super(0);
        this.$t = i;
        this.l3 = cityChangeHandler;
        this.l2 = c1000600c2J;
        this.l1 = c978470bSc;
        this.l0 = cityBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0400000_23(DCardFeedComponent dCardFeedComponent, C1011150cJK c1011150cJK, C1010520cIJ c1010520cIJ, DCardAsyncInsertIntent dCardAsyncInsertIntent, int i) {
        super(0);
        this.$t = i;
        this.l3 = dCardFeedComponent;
        this.l0 = c1011150cJK;
        this.l1 = c1010520cIJ;
        this.l2 = dCardAsyncInsertIntent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0400000_23(NearbyC2BulletCard nearbyC2BulletCard, C995570buC c995570buC, Integer num, NearbyC2FmpManager nearbyC2FmpManager, int i) {
        super(0);
        this.$t = i;
        this.l3 = nearbyC2BulletCard;
        this.l2 = c995570buC;
        this.l0 = num;
        this.l1 = nearbyC2FmpManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0400000_23(NearbyC2DiamondAnnieXCard nearbyC2DiamondAnnieXCard, C980180bVN c980180bVN, Uri uri, TemplateData templateData, int i) {
        super(0);
        this.$t = i;
        this.l3 = nearbyC2DiamondAnnieXCard;
        this.l0 = c980180bVN;
        this.l2 = uri;
        this.l1 = templateData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0400000_23(SideReviseStrategy sideReviseStrategy, C1020630cYc c1020630cYc, BaseListFragmentPanel baseListFragmentPanel, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l3 = sideReviseStrategy;
        this.l2 = c1020630cYc;
        this.l1 = baseListFragmentPanel;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0400000_23(Fragment fragment, NearbyC2LynxCardPreloadManager$doPreloadInPage$1 nearbyC2LynxCardPreloadManager$doPreloadInPage$1, Context context, NearbyPageType nearbyPageType, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l3 = nearbyC2LynxCardPreloadManager$doPreloadInPage$1;
        this.l1 = context;
        this.l2 = nearbyPageType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS142S0400000_23(ImSocialEffectModel imSocialEffectModel, ImSocialEffectModel imSocialEffectModel2, Map<ImSocialRequestType, ImSocialBaseData> map, ImSocialRequestType imSocialRequestType, CountDownLatch countDownLatch) {
        super(0);
        this.$t = countDownLatch;
        this.l1 = imSocialEffectModel;
        this.l2 = imSocialEffectModel2;
        this.l3 = map;
        this.l0 = imSocialRequestType;
    }
}
