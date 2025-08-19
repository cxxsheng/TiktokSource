package com.ss.android.ugc.aweme.im.sdk.iescore.client;

import X.AbstractC1750560vXv;
import X.C0FQE;
import X.C0MG7;
import X.C0UVU;
import X.C1354600lFH;
import X.C1384350m1G;
import X.C1703240uJb;
import X.C1723450uqC;
import X.C1726210uue;
import X.C1727590uws;
import X.C1728540uyP;
import X.C1730050v0q;
import X.C1733220v5x;
import X.C1736950vBy;
import X.C1737730vDE;
import X.C1737760vDH;
import X.C1740710vI2;
import X.C1743850vN6;
import X.C1744260vNl;
import X.C1753680vcx;
import X.C1753720vd1;
import X.C1753740vd3;
import X.C1753760vd5;
import X.C1753790vd8;
import X.C1753870vdG;
import X.C1753950vdO;
import X.C1753970vdQ;
import X.C1753980vdR;
import X.C1754030vdW;
import X.C1754040vdX;
import X.C1754050vdY;
import X.C1754110vde;
import X.C1754120vdf;
import X.C1754140vdh;
import X.C1754190vdm;
import X.C1754210vdo;
import X.C1754270vdu;
import X.C1837890xom;
import X.C1846380y2T;
import X.C1849620y7h;
import X.C1852610yCW;
import X.C1854550yFe;
import X.C1855070yGU;
import X.C1857650yKe;
import X.C1859800yO7;
import X.C1859830yOA;
import X.C1860330yOy;
import X.C1861990yRe;
import X.C1862020yRh;
import X.C1863120yTT;
import X.C1866710yZG;
import X.C1866740yZJ;
import X.C20433414qf;
import X.C20433614qh;
import X.C20433714qi;
import X.C20436914rE;
import X.C20553215Nv;
import X.C408190Fsk;
import X.C503630JiI;
import X.C505270Jkw;
import X.C559630LqQ;
import X.C560940LsX;
import X.C560950LsY;
import X.C568800MCl;
import X.C579310Mh4;
import X.C969580bEH;
import X.CallableC1858270yLe;
import X.ConcurrentMapC2213961BeB;
import X.ConcurrentMapC2213971BeC;
import X.InterfaceC1237800iCt;
import X.InterfaceC1703210uJY;
import X.InterfaceC1737580vCz;
import X.InterfaceC1750670vY6;
import X.InterfaceC1753900vdJ;
import X.InterfaceC1753990vdS;
import X.InterfaceC20414614nd;
import X.InterfaceC20437614rL;
import X.InterfaceC2249731Cum;
import X.InterfaceC515840K4t;
import Y.ACallableS421S0100000_34;
import Y.AConsumerS121S0100000_34;
import Y.AObjectS515S0100000_36;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.basic.performance.wrapper.TriggerTypeStub;
import com.aweme.im.platform.host.basic.performance.wrapper.WorkTypeStub;
import com.bd.im.model.share.MobParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.api.client.RefreshStrangerSource;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.ies.im.core.client.StrangerBoxModelImpl;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SilentCommandMessage;
import com.bytedance.im.core.proto.BlockStatus;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.google.gson.JsonElement;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.im.abtest.IMRedundantNoticeOffline;
import com.ss.android.ugc.aweme.im.business.b2c.libra.B2CLibraConfigUtils;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolExperimentV1;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABContentParseOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.DemoteExpiredSessionExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMReadSwitchReqExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImContentParseExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.LocalMsgAddOptConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ReversePullConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.WriteMsgFailOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveAdvancedNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PetFansRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RecommendGroupInviteCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager$subscribe$1;
import com.ss.android.ugc.aweme.im.sdk.core.task2.IMTaskTrigger;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.CreatorFansGroupConfig;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.msgfilter.RedPacketInfo;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.DemoteExpiredSessionHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicPreloader;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.RecentLinkAndWsStatusMonitor;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.VipSearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS21S0310000_12;
import kotlin.jvm.internal.ALambdaS4S0220000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt__JobKt;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class ClientBridgeImpl implements InterfaceC20437614rL {
    public static volatile boolean LIZIZ;
    public static final ClientBridgeImpl LIZ = new ClientBridgeImpl();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(654));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(406));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(652));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((ClientBridgeImpl$appVersionArray$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl$appVersionArray$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) PlatformAbility.LIZIZ.getApplication().getVersionName(), new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next()));
            }
            return arrayList;
        }
    });
    public static final Map<String, InterfaceC1750670vY6> LJI = new LinkedHashMap();
    public static final AtomicBoolean LJII = new AtomicBoolean(false);

    public final void LJIIJJI() {
        C1754190vdm.LIZ.LIZ();
    }

    public final String LJIILJJIL() {
        PlatformAbility.LIZIZ.getHostEnv().getAccess();
        return null;
    }

    public final String LJIIZILJ() {
        PlatformAbility.LIZIZ.getHostEnv().getBizName();
        return null;
    }

    public final C20436914rE LJIJ() {
        return (C20436914rE) LIZLLL.getValue();
    }

    public final boolean LJIL() {
        return IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction();
    }

    public final boolean LJIIIIZZ() {
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Activity activityLIZ = C1728540uyP.LIZ();
        c1736950vByLIZJ.getClass();
        return true ^ C1736950vBy.LJI(activityLIZ, true, false);
    }

    public final String LJIILLIIL() {
        return GsonUtil.LJIIJJI(new C1384350m1G(1, Integer.valueOf(CommonExtKt.LIZ() ? 1 : 0)));
    }

    public final void LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beforeIMClientLogin: ");
        sb.append(C0FQE.LIZ());
        IMLog.i(StringBuilderCache.release(sb));
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C1859800yO7 c1859800yO7 = new C1859800yO7();
        c20433414qfLIZ.getClass();
        C20433614qh.LJ().injectUnreadCountCalculator(c1859800yO7);
    }

    public final long LJIJI() {
        boolean z = DemoteExpiredSessionHelper.LIZIZ;
        if (DemoteExpiredSessionExperiment.LIZ() <= 0) {
            return -1L;
        }
        if (DemoteExpiredSessionHelper.LIZIZ) {
            return ((Number) DemoteExpiredSessionHelper.LIZLLL.getValue()).longValue();
        }
        return ((Number) DemoteExpiredSessionHelper.LJ.getValue()).longValue();
    }

    @Override // X.InterfaceC20437614rL
    public final void onIMClientLogin() {
        LIZIZ = true;
        Lazy lazy = LIZJ;
        if (((Set) lazy.getValue()).size() > 0) {
            Iterator it = ((Set) lazy.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1737580vCz) it.next()).onIMClientLogin();
            }
            ((Set) LIZJ.getValue()).clear();
        }
    }

    @Override // X.InterfaceC20437614rL
    public final void LIZJ() {
        LIZIZ = false;
        IMLog2.LJIIJ(ImsdkModuleTag.SESSION_LIST, "ClientBridgeImpl_onSDKLogout", MapsKt__MapsKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode())), TuplesKt.to("isLogin", Boolean.valueOf(C568800MCl.LJ())), TuplesKt.to("uid", C0FQE.LIZ())));
        C1859830yOA.LJIIIIZZ().LJIIJ();
        C20553215Nv.LIZIZ.LIZ();
        C1855070yGU.LIZIZ.LJII().LIZ();
        if (SecUidOfIMUserManager.LIZ != null) {
            InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
            SecUidOfIMUserManager$subscribe$1 observer = SecUidOfIMUserManager.LIZ;
            Intrinsics.checkNotNull(observer);
            interfaceC1703210uJYLIZ.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            C20433614qh.LJIJ().H0();
            SecUidOfIMUserManager.LIZ = null;
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJIJJ().clear();
        GroupMemberManager.LIZLLL.clear();
        GroupMemberManager.LJIJJLI().clear();
        GroupMemberManager.LJ.clear();
        GroupMemberManager.LJFF.clear();
        ((ConcurrentHashMap) GroupMemberManager.LJII).clear();
        ((ConcurrentHashMap) GroupMemberManager.LJIIIZ).clear();
        GroupMemberManager.LJIIIIZZ = false;
        C1723450uqC.LIZ().LJJI(GroupMemberManager.LJIIJJI);
        C969580bEH i = GroupMemberManager.LJIIJ;
        IMUserRepository iMUserRepository = IMUserRepository.LIZ;
        Intrinsics.checkNotNullParameter(i, "i");
        IMUserRepository.LJIIL.remove(i);
        C0MG7.LIZ = null;
        C0MG7.LIZIZ = false;
        ((ConcurrentHashMap) GroupMemberTagManager.LIZ.getValue()).clear();
        ((ConcurrentHashMap) GroupMemberTagManager.LIZIZ.getValue()).clear();
        ((ConcurrentHashMap) GroupMemberTagManager.LIZJ.getValue()).clear();
        GroupMemberTagManager.LJ().clear();
        PlatformAbility.LIZIZ.getInnerPush().LJIILJJIL();
        IMResourceManager.LIZJ = false;
        Disposable disposable = IMResourceManager.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        IMResourceManager.LIZLLL = null;
        if (C1754140vdh.LJI()) {
            Iterator<Map.Entry<String, C1744260vNl<String>>> it = C1754140vdh.LIZLLL.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().evictAll();
            }
        } else {
            C1754140vdh.LIZJ.evictAll();
        }
        PlatformAbility.LIZIZ.getPfp().clearCache();
        ((ConcurrentHashMap) C1849620y7h.LIZJ).clear();
        BaseSessionListLogic.Companion.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SessionListLogicPreloader.LJ.getClass();
        C1852610yCW<List<C1857650yKe>> c1852610yCW = SessionListLogicPreloader.LJFF;
        c1852610yCW.LIZIZ = null;
        c1852610yCW.LIZJ = false;
        Set<Integer> set = NoticeSessionUtilsKt.LIZ;
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        IMLog2.LJIIJ(iMModuleTag, "_clearWork", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from", "onLogout")));
        if (StringsKt__StringsJVMKt.startsWith$default("onLogout", "MessageFragment3", false, 2, null) && !Intrinsics.areEqual("onLogout", NoticeSessionUtilsKt.LJII)) {
            IMLog2.LJIIJ(iMModuleTag, "_clearWork cancel", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from", "onLogout")));
        } else {
            NoticeSessionUtilsKt.LJI = false;
            IImHandler iImHandler = NoticeSessionUtilsKt.LIZJ;
            iImHandler.removeCallbacksAndMessages(null);
            final Object obj = new Object();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_clearWork wait:");
            sb.append(booleanRef.element);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            iImHandler.post(new Runnable() { // from class: X.0JhT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object obj2 = obj;
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    synchronized (obj2) {
                        booleanRef2.element = false;
                        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "_clearWork notifyAll", null);
                        obj2.notifyAll();
                    }
                }
            });
            synchronized (obj) {
                if (booleanRef.element) {
                    IMLog2.LJIIJ(iMModuleTag, "_clearWork wait", null);
                    obj.wait();
                }
            }
            IMLog2.LJIIJ(iMModuleTag, "_clearWork done", null);
        }
        if (IMFluencyTaskPoolExperimentV1.LIZ()) {
            IMFluencyTaskPoolMgr.LJFF();
        }
        CopyOnWriteArrayList<InterfaceC515840K4t> copyOnWriteArrayList = BaseSessionListLogic.mCallbacks;
        IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_onLogout", MapsKt__MapsKt.mapOf(TuplesKt.to("cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)), TuplesKt.to("mCallbacks.size", Integer.valueOf(copyOnWriteArrayList.size()))));
        BaseSessionListLogic.greetingManager = new C1754030vdW();
        BaseSessionListLogic.parsedSessionMapGlobal.clear();
        BaseSessionListLogic.externalInteractMapGlobal.clear();
        BaseSessionListLogic.businessSessionMapGlobal.clear();
        copyOnWriteArrayList.clear();
        if (IMServiceInitOptAB.LIZ()) {
            NoticeSessionUtilsKt.runOnMain(this, AFLambdaS332S0000000_34.get$arr$(653));
        } else {
            C1754270vdu.LIZIZ().LJLLL();
        }
        if (AbIMPreloadWithRedDot.LIZ()) {
            C1754270vdu.LIZIZ().LJJZZI();
        }
        Disposable disposable2 = ReadSwitchPresenter.LIZ;
        IMLog.i("endMakeUpReq");
        Disposable disposable3 = ReadSwitchPresenter.LIZJ;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        ReadSwitchPresenter.LIZJ = null;
        Disposable disposable4 = ReadSwitchPresenter.LIZ;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        ReadSwitchPresenter.LIZ = null;
        Iterator<Map.Entry<String, CoroutineScope>> it2 = IMGrowthAsyncExtKt.LIZ.entrySet().iterator();
        while (it2.hasNext()) {
            JobKt__JobKt.cancelChildren$default(it2.next().getValue().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        }
        JobKt__JobKt.cancelChildren$default(((CoroutineScope) IMGrowthAsyncExtKt.LIZIZ.getValue()).getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        ImBanInfoManager.LIZ = null;
    }

    public final boolean LJIIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return PlatformAbility.LIZIZ.getNetwork().LJIIIIZZ(path);
    }

    public final BaseContent LJJIJLIJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return C1754270vdu.LIZIZ().LJIJ(msg);
    }

    public final int LJJIL(C1733220v5x content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return C1754270vdu.LIZIZ().LJIILL(content);
    }

    public final void LJII(Function1<? super InterfaceC20437614rL, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Task.call(new ACallableS421S0100000_34(block, 59), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJJIIZ(C1754040vdX c1754040vdX) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logRequest:");
        sb.append(Integer.valueOf(c1754040vdX.LIZ));
        IMLog.i("liuyiming", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC20437614rL
    public final void LIZIZ(int i) {
        C1859830yOA.LJIIIIZZ().a = i;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C1855070yGU.LIZIZ.LJII().LIZJ(true);
                    C1753790vd8.LIZ();
                    return;
                }
                return;
            }
            C1753790vd8.LIZ();
            return;
        }
        C1753790vd8.LIZ = true;
        C1753790vd8.LIZJ.LIZ = System.currentTimeMillis();
    }

    public final boolean LJIILIIL(Message message) {
        int type;
        if (message == null) {
            return false;
        }
        Object contentObj = message.getContentObj();
        BaseContent baseContent = null;
        if (contentObj == null) {
            contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof BaseContent)) {
                contentObj = null;
            }
        }
        if (contentObj instanceof BaseContent) {
            baseContent = (BaseContent) contentObj;
        }
        C0UVU c0uvu = C0UVU.LIZ;
        int msgType = message.getMsgType();
        if (baseContent != null) {
            type = baseContent.getType();
        } else {
            type = -1;
        }
        c0uvu.getClass();
        return C0UVU.LIZ(msgType, type);
    }

    public final void LJJI(Conversation conversation) {
        IMUser iMUserLJIJJLI;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        try {
            if (SettingsManager.getInstance().getBooleanValue("from_user_into_stranger_box", false) && (iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "interceptBuildLocalConversation")) != null && iMUserLJIJJLI.getFollowStatus() != 2) {
                conversation.setInStrangerBox(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.imf14", "gena", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final boolean LJJIJ(Message message) {
        Integer numValueOf;
        if (message != null && message.getMsgType() == 1) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof SystemContent)) {
                contentObj = null;
            }
            BaseContent baseContent = (BaseContent) contentObj;
            if (baseContent != null && (numValueOf = Integer.valueOf(baseContent.getType())) != null && numValueOf.intValue() == 292) {
                return C1727590uws.LIZ.LIZLLL(false);
            }
        }
        return true;
    }

    public final void LJJIJIIJIL(boolean z) {
        if (z) {
            LJII.set(true);
            Iterator it = ((LinkedHashMap) LJI).entrySet().iterator();
            while (it.hasNext()) {
                ((InterfaceC1750670vY6) ((Map.Entry) it.next()).getValue()).LIZ();
            }
            ((LinkedHashMap) LJI).clear();
        }
    }

    public final void LJJIJL(C1354600lFH stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        if (!ImMessageTabShowLoadingExp.LIZ()) {
            return;
        }
        Lazy lazy = RecentLinkAndWsStatusMonitor.LIZ;
        Iterator it = ((List) RecentLinkAndWsStatusMonitor.LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(stateInfo);
        }
        RecentLinkAndWsStatusMonitor.LIZLLL = stateInfo;
    }

    public final boolean LJJJIL(int i) {
        LocalMsgAddOptConfig localMsgAddOptConfig;
        Integer[] optMsgType;
        Lazy lazy = WriteMsgFailOpt.LIZIZ;
        LocalMsgAddOptConfig localMsgAddOptConfig2 = (LocalMsgAddOptConfig) lazy.getValue();
        if (localMsgAddOptConfig2 == null || !localMsgAddOptConfig2.getEnable() || (localMsgAddOptConfig = (LocalMsgAddOptConfig) lazy.getValue()) == null || (optMsgType = localMsgAddOptConfig.getOptMsgType()) == null) {
            return false;
        }
        return ArraysKt___ArraysKt.contains(optMsgType, Integer.valueOf(i));
    }

    public static boolean LJIIJ(MessageBody messageBody) {
        String str;
        String strValueOf;
        try {
            Map<String, String> map = messageBody.ext;
            if (map != null) {
                str = map.get("a:visible_app_ids");
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str) && (strValueOf = String.valueOf(C1740710vI2.LIZ())) != null) {
                IMModuleTag iMModuleTag = IMModuleTag.ClientBridge;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("curAppIdInVisible, visibleAppIdStr: ");
                sb.append(str);
                sb.append(", currentAppId: ");
                sb.append(strValueOf);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (str != null) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) strValueOf, false, 2, (Object) null)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ies.cli.cli3", "curAppIdInvisible", "java/lang/Throwable", ProfileManager.VERSION);
            IMModuleTag iMModuleTag2 = IMModuleTag.ClientBridge;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("curAppIdInVisible, stack：");
            sb2.append(th.getStackTrace());
            sb2.append("，content:");
            sb2.append(messageBody.content);
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
        }
        return false;
    }

    @Override // X.InterfaceC20437614rL
    public final void LIZ(int i) {
        if (i != 5) {
            if (i != 7) {
                String strLJIILJJIL = MessageListPerfMonitor.LJIILJJIL(MessageListPerfMonitor.LIZ);
                Map<String, C1754210vdo> map = MessageListPerfMonitor.LIZIZ;
                C1754210vdo c1754210vdo = map.get(strLJIILJJIL);
                if (c1754210vdo != null && c1754210vdo.LIZIZ == 0) {
                    C1754210vdo c1754210vdo2 = map.get(strLJIILJJIL);
                    if (c1754210vdo2 != null) {
                        c1754210vdo2.LJI = System.currentTimeMillis();
                    }
                    C1754210vdo c1754210vdo3 = map.get(strLJIILJJIL);
                    if (c1754210vdo3 != null) {
                        c1754210vdo3.LJII = i;
                        return;
                    }
                    return;
                }
                return;
            }
            MessageListPerfMonitor.LIZ.LJIILLIIL(i);
            return;
        }
        MessageListPerfMonitor.LIZ.LJIILLIIL(i);
    }

    public final void LJIIIZ(Message message) {
        if (message == null || IMRedundantNoticeOffline.LIZ() || !C1754270vdu.LIZIZ().enableTop(message)) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII == null || conversationLJII.isConsultChat() || conversationLJII.isThreadChat()) {
            return;
        }
        final boolean zLLD = ConversationExtKt.LLD(conversationLJII);
        Member member = conversationLJII.getMember();
        if (member != null) {
            final int role = member.getRole();
            Observable.create(new ObservableOnSubscribe() { // from class: X.0Eui
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Boolean> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    boolean z = true;
                    if (!zLLD ? role != GroupRole.OWNER.getValue() || !C1754050vdY.LJ().LIZLLL(false) : (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue()) || !C1754050vdY.LJ().LIZLLL(true)) {
                        z = false;
                    }
                    it.onNext(Boolean.valueOf(z));
                    it.onComplete();
                }
            }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(conversationLJII, 843), 98), new AConsumerS121S0100000_34(AFLambdaS377S0000000_19.get$arr$(380), 98));
        }
    }

    public final MessageBody LJJIII(MessageBody body) {
        SayHelloContent sayHelloContent;
        Intrinsics.checkNotNullParameter(body, "body");
        boolean zLJJIIZI = LJJIIZI(body);
        if (!zLJJIIZI) {
            CopyOnWriteArrayList<InterfaceC1753990vdS> copyOnWriteArrayList = C1753980vdR.LIZ;
            Iterator<InterfaceC1753990vdS> it = C1753980vdR.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(body);
            }
        }
        Integer num = body.message_type;
        if (num != null && num.intValue() == 1002) {
            try {
                if (!TextUtils.isEmpty(body.content) && (sayHelloContent = (SayHelloContent) GsonUtil.LJ(SayHelloContent.class, body.content)) != null && sayHelloContent.getType() == 100200) {
                    if (zLJJIIZI) {
                        CopyOnWriteArrayList<InterfaceC1753990vdS> copyOnWriteArrayList2 = C1753980vdR.LIZ;
                        Iterator<InterfaceC1753990vdS> it2 = C1753980vdR.LIZ.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZ(body);
                        }
                        return null;
                    }
                    return null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ies.cli.cli3", "intgme", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return body;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJII(Message msg) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getMsgType() == 141) {
            ShootTogetherContent shootTogetherContent = (ShootTogetherContent) GsonUtil.LJII(ShootTogetherContent.class, msg.getContent());
            ShootTogetherContent.Companion companion = ShootTogetherContent.Companion;
            if (shootTogetherContent == null) {
                shootTogetherContent = new ShootTogetherContent();
            }
            companion.parseContentFromMsg(msg, shootTogetherContent);
        }
        if (msg.getMsgType() == 153) {
            ShootTogetherContent newShootTogetherContent = (ShootTogetherContent) GsonUtil.LJII(NewShootTogetherContent.class, msg.getContent());
            ShootTogetherContent.Companion companion2 = ShootTogetherContent.Companion;
            if (newShootTogetherContent == null) {
                newShootTogetherContent = new NewShootTogetherContent();
            }
            companion2.parseContentFromMsg(msg, newShootTogetherContent);
        }
        if (ImContentParseExp.LIZ() && msg.getContentObj() != null) {
            Object contentObj = msg.getContentObj();
            if ((contentObj instanceof BaseContent) && (baseContent = (BaseContent) contentObj) != 0 && ImContentParseExp.LIZ() && (baseContent instanceof Parcelable)) {
                long j = 1000;
                long jNanoTime = System.nanoTime() / j;
                Parcel parcelObtain = Parcel.obtain();
                Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
                try {
                    try {
                        parcelObtain.writeParcelable((Parcelable) baseContent, 0);
                        byte[] bArrMarshall = parcelObtain.marshall();
                        Intrinsics.checkNotNullExpressionValue(bArrMarshall, "marshall(...)");
                        byte parcelVersion = baseContent.getParcelVersion();
                        byte bIntValue = (byte) ((Number) ImContentParseExp.LIZ.getValue()).intValue();
                        byte[] bArr = new byte[bArrMarshall.length + 2];
                        bArr[0] = bIntValue;
                        bArr[1] = parcelVersion;
                        System.arraycopy(bArrMarshall, 0, bArr, 2, bArrMarshall.length);
                        msg.setContentByte(bArr);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.con43", "sacon2bpar3", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LIZLLL(e, true);
                    }
                    parcelObtain.recycle();
                    IMLog.LIZ("parcelContent time=" + ((System.nanoTime() / j) - jNanoTime) + " data:" + baseContent + ", version = " + baseContent.getParcelVersion());
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0123 A[Catch: Exception -> 0x0186, TryCatch #1 {Exception -> 0x0186, blocks: (B:27:0x00cb, B:29:0x00d9, B:31:0x00df, B:32:0x00e7, B:34:0x00ed, B:35:0x00f5, B:37:0x00fb, B:39:0x0101, B:57:0x0138, B:59:0x013e, B:60:0x0146, B:62:0x014c, B:63:0x0154, B:65:0x015a, B:68:0x0166, B:71:0x0176, B:72:0x0179, B:47:0x0123), top: B:103:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015a A[Catch: Exception -> 0x0186, TryCatch #1 {Exception -> 0x0186, blocks: (B:27:0x00cb, B:29:0x00d9, B:31:0x00df, B:32:0x00e7, B:34:0x00ed, B:35:0x00f5, B:37:0x00fb, B:39:0x0101, B:57:0x0138, B:59:0x013e, B:60:0x0146, B:62:0x014c, B:63:0x0154, B:65:0x015a, B:68:0x0166, B:71:0x0176, B:72:0x0179, B:47:0x0123), top: B:103:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(com.bytedance.im.core.model.Message r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl.LJJIIJ(com.bytedance.im.core.model.Message):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e7, code lost:
    
        if (r1.LIZJ("push_remind_dialog") == false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJIIZI(com.bytedance.im.core.proto.MessageBody r19) {
        /*
            Method dump skipped, instructions count: 1115
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl.LJJIIZI(com.bytedance.im.core.proto.MessageBody):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [X.0vdH] */
    @Override // X.InterfaceC20437614rL
    public final void LIZLLL(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMLog2.LJIIJ(ImsdkModuleTag.SESSION_LIST, "ClientBridgeImpl_onSDKLogin", MapsKt__MapsKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(LIZ.hashCode())), TuplesKt.to("isLogin", Boolean.valueOf(C568800MCl.LJ())), TuplesKt.to("uid", C0FQE.LIZ()), TuplesKt.to("from", from)));
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getOuterPushService().LJI() != null) {
            C1737760vDH.LJ = SystemClock.uptimeMillis();
        }
        if (SecUidOfIMUserManager.LIZ == null) {
            SecUidOfIMUserManager.LIZ = SecUidOfIMUserManager$subscribe$1.LIZ;
        }
        InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
        SecUidOfIMUserManager$subscribe$1 observer = SecUidOfIMUserManager.LIZ;
        Intrinsics.checkNotNull(observer);
        interfaceC1703210uJYLIZ.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        C20433614qh.LJIJ().LLZZJLIL(observer);
        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
        if (c1859830yOALJIIIIZZ.f3837m) {
            c1859830yOALJIIIIZZ.LJIIJ();
        }
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        c1859830yOALJIIIIZZ.r = strLIZ;
        C1861990yRe c1861990yReLJFF = C1861990yRe.LJFF();
        c1861990yReLJFF.getClass();
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C1859800yO7 c1859800yO7 = new C1859800yO7();
        c20433414qfLIZ.getClass();
        C20433614qh.LJ().injectUnreadCountCalculator(c1859800yO7);
        C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
        C1862020yRh observer2 = c1861990yReLJFF.LJIIL;
        c20433414qfLIZ2.getClass();
        Intrinsics.checkNotNullParameter(observer2, "observer");
        C20433614qh.LJ().LLZZZZ(observer2);
        C1723450uqC.LIZ().LIZ(c1859830yOALJIIIIZZ.n);
        C1860330yOy.LIZ().getClass();
        ((CopyOnWriteArraySet) StrangerBoxModelImpl.c.getValue()).add(c1859830yOALJIIIIZZ);
        PlatformAbility.LIZIZ.getLego().LJ(new InterfaceC1237800iCt() { // from class: X.0vdE
            @Override // X.InterfaceC1237800iCt
            public final TriggerTypeStub triggerType() {
                return TriggerTypeStub.TASK_BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final WorkTypeStub type() {
                return WorkTypeStub.BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final void run() {
                C1860330yOy.LIZ().LIZ(RefreshStrangerSource.COLD_UP);
            }

            @Override // X.InterfaceC1237800iCt
            public final int targetProcess() {
                PlatformAbility.LIZIZ.getLego().LIZJ();
                return 233832311;
            }
        });
        C1837890xom.LIZ().getClass();
        C20433614qh.LJIIIZ().LLLJL(c1859830yOALJIIIIZZ);
        DefaultMessageTabFlavorService.LJIJI().LJI();
        if (C568800MCl.LJ()) {
            C503630JiI.LIZIZ("SessionListManager_subscribe", new AObjectS515S0100000_36(c1859830yOALJIIIIZZ, 2));
        }
        c1859830yOALJIIIIZZ.f3837m = true;
        C20553215Nv.LIZIZ.LIZIZ();
        C1855070yGU.LIZIZ.LJII().LIZIZ();
        InterfaceC1703210uJY interfaceC1703210uJYLIZ2 = C1730050v0q.LIZ();
        if (C1743850vN6.a == null) {
            synchronized (C1743850vN6.class) {
                if (C1743850vN6.a == null) {
                    C1743850vN6.a = new C1743850vN6();
                }
            }
        }
        C1743850vN6 c1743850vN6 = C1743850vN6.a;
        Intrinsics.checkNotNullExpressionValue(c1743850vN6, "getInstance(...)");
        ((C20433714qi) interfaceC1703210uJYLIZ2).LIZ(c1743850vN6);
        InterfaceC1703210uJY interfaceC1703210uJYLIZ3 = C1730050v0q.LIZ();
        C1863120yTT calculator = C1866740yZJ.LIZLLL;
        interfaceC1703210uJYLIZ3.getClass();
        Intrinsics.checkNotNullParameter(calculator, "calculator");
        SDKManager.o.getIIMSdkDependencyInjectService().setSortOrderCalculator(calculator);
        InterfaceC1703210uJY interfaceC1703210uJYLIZ4 = C1730050v0q.LIZ();
        C1754120vdf hintMessageFilter = C1754110vde.LIZJ;
        interfaceC1703210uJYLIZ4.getClass();
        Intrinsics.checkNotNullParameter(hintMessageFilter, "hintMessageFilter");
        SDKManager.o.getIIMSdkDependencyInjectService().setHintMessageFilter(hintMessageFilter);
        InterfaceC1703210uJY interfaceC1703210uJYLIZ5 = C1730050v0q.LIZ();
        C560940LsX calculator2 = C560950LsY.LIZLLL;
        interfaceC1703210uJYLIZ5.getClass();
        Intrinsics.checkNotNullParameter(calculator2, "calculator");
        SDKManager.o.getIIMSdkDependencyInjectService().setConversationLabelCalculator2(calculator2);
        C20433414qf c20433414qfLIZ3 = C1723450uqC.LIZ();
        List<IMessageFilter> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new IMessageFilter() { // from class: X.0vdK
            @Override // com.bytedance.im.core.model.IMessageFilter
            public final boolean filter(Message message) {
                return CommonExtKt.LJJ(message);
            }
        }, new IMessageFilter() { // from class: X.0vdL
            @Override // com.bytedance.im.core.model.IMessageFilter
            public final boolean filter(Message message) {
                return CommonExtKt.LJJIIJ(message);
            }
        }, new IMessageFilter() { // from class: X.0vdM
            @Override // com.bytedance.im.core.model.IMessageFilter
            public final boolean filter(Message message) {
                return CommonExtKt.LJIILL(message);
            }
        }, new IMessageFilter() { // from class: X.0vdN
            @Override // com.bytedance.im.core.model.IMessageFilter
            public final boolean filter(Message message) {
                return CommonExtKt.LJJIIZ(message);
            }
        });
        c20433414qfLIZ3.getClass();
        C20433614qh.LJ().E2(listMutableListOf);
        List<InterfaceC1753900vdJ> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1753900vdJ() { // from class: X.0vUP
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                return C580600Mj9.LIZ(message);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                Map<String, String> ext;
                String str;
                Map<String, String> ext2;
                String str2;
                String conversationId;
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                if ((GroupConfigsManager.LJLJI(conversation) || (conversation != null && conversation.getCoreInfo() == null)) && (ext = message.getExt()) != null && (str = ext.get("a:hint_type")) != null && (ext2 = message.getExt()) != null && (str2 = ext2.get("a:milestone_wish")) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hint type ");
                    sb.append(str);
                    sb.append(" from ");
                    sb.append(from2);
                    sb.append(" mileStoneInfo ");
                    sb.append(str2);
                    sb.append(" the conversationId ");
                    if (conversation != null) {
                        conversationId = conversation.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    sb.append(conversationId);
                    IMLog.i(StringBuilderCache.release(sb));
                    switch (str.hashCode()) {
                        case 53:
                            if (str.equals("5")) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(message.getUuid());
                                sb2.append(':');
                                sb2.append(str2);
                                return new Pair("a:s_milestone_birthday_wish_msg", StringBuilderCache.release(sb2));
                            }
                            break;
                        case 54:
                            if (str.equals("6")) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(message.getUuid());
                                sb3.append(':');
                                sb3.append(str2);
                                return new Pair("a:s_milestone_fans_count_wish_msg", StringBuilderCache.release(sb3));
                            }
                            break;
                        case 55:
                            if (str.equals("7")) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(message.getUuid());
                                sb4.append(':');
                                sb4.append(str2);
                                return new Pair("a:milestone_live_anniversary_wish", StringBuilderCache.release(sb4));
                            }
                            break;
                        case 56:
                            if (str.equals("8")) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(message.getUuid());
                                sb5.append(':');
                                sb5.append(str2);
                                return new Pair("a:s_milestone_group_owner_identity_single", StringBuilderCache.release(sb5));
                            }
                            break;
                        case 57:
                            if (str.equals(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(message.getUuid());
                                sb6.append(':');
                                sb6.append(str2);
                                return new Pair("a:s_milestone_group_owner_identity_manage", StringBuilderCache.release(sb6));
                            }
                            break;
                    }
                }
                return null;
            }
        }, new InterfaceC1753900vdJ() { // from class: X.0vUV
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                return C580600Mj9.LIZ(message);
            }

            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                if ((GroupConfigsManager.LJZL(conversation) || (conversation != null && conversation.getCoreInfo() == null)) && CommonExtKt.LJI(message)) {
                    Map<String, String> ext = message.getExt();
                    if (ext != null) {
                        str = ext.get("a:webcast_vip_hint_text");
                    } else {
                        str = null;
                    }
                    boolean z = false;
                    if (str != null && str.length() > 0) {
                        z = true;
                    }
                    if (z) {
                        return new Pair("a:s_expired_vip_tip_msg", str);
                    }
                    Map<String, String> ext2 = message.getExt();
                    if (ext2 != null) {
                        str2 = ext2.get("a:vip_expire_day");
                    } else {
                        str2 = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the key is ");
                    sb.append(str2);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (!TextUtils.isEmpty(str2)) {
                        return new Pair("a:s_expired_vip_tip_msg", str2);
                    }
                    IMLog.LIZJ("the vip_expire_day is empty");
                }
                return null;
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0vUT
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                return C580600Mj9.LIZ(message);
            }

            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                if ((GroupConfigsManager.LJIILIIL(conversation) || (conversation != null && conversation.getCoreInfo() == null)) && CommonExtKt.LJIILL(message)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the message is airborne msg ");
                    sb.append(message);
                    sb.append(' ');
                    IMLog.i(StringBuilderCache.release(sb));
                    return new Pair("a:s_un_read_group_owner_msg", message.getUuid());
                }
                return null;
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0vUW
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                return C580600Mj9.LIZ(message);
            }

            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                if ((GroupConfigsManager.LJJZ(conversation) || (conversation != null && conversation.getCoreInfo() == null)) && CommonExtKt.LJJIIJ(message)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the message is group vote message ");
                    sb.append(message);
                    IMLog.i(StringBuilderCache.release(sb));
                    return new Pair("a:s_un_read_vote_msg", ProfileManager.VERSION);
                }
                return null;
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0vUS
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                return C580600Mj9.LIZ(message);
            }

            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                if ((GroupConfigsManager.LJJLIIIJ(conversation) || (conversation != null && conversation.getCoreInfo() == null)) && CommonExtKt.LJJ(message)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the message is coupon message ");
                    sb.append(message);
                    IMLog.i(StringBuilderCache.release(sb));
                    return new Pair("a:s_un_read_coupon_msg", ProfileManager.VERSION);
                }
                return null;
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0MRt
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                return C580600Mj9.LIZ(message);
            }

            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) throws Resources.NotFoundException {
                String str;
                String string;
                Map<String, String> localExt;
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                if ((GroupConfigsManager.LJLIIIL(conversation) || (conversation != null && conversation.getCoreInfo() == null)) && CommonExtKt.LJJIIZ(message)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the message is live advance message ");
                    sb.append(message);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (conversation != null && (localExt = conversation.getLocalExt()) != null) {
                        str = localExt.get("a:s_un_read_live_advance_msg");
                    } else {
                        str = null;
                    }
                    if (TextUtils.isEmpty(str) || Intrinsics.areEqual(str, "0")) {
                        try {
                            LiveAdvancedNoticeContent liveAdvancedNoticeContent = (LiveAdvancedNoticeContent) GsonUtil.LJ(LiveAdvancedNoticeContent.class, message.getContent());
                            if (liveAdvancedNoticeContent == null || (string = liveAdvancedNoticeContent.getMsgHint()) == null) {
                                string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1143bd);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                            return new Pair("a:s_un_read_live_advance_msg", string);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.msg1.liv672", "dofil", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
                return null;
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0vUR
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                return C580600Mj9.LIZ(message);
            }

            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                if (conversation == null) {
                    return null;
                }
                String str = conversation.getLocalExt().get("a:s_oldest_unread_important_msg");
                if (str != null && !Intrinsics.areEqual(str, "0")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("already exist oldest important msg, uuid: ");
                    sb.append(str);
                    IMLog.i(StringBuilderCache.release(sb));
                    return null;
                }
                if (!CommonExtKt.LJJJJL(message) && !message.isGroupOwnerMessage().booleanValue() && !message.isBeenMentionedAnyway()) {
                    return null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("oldest important msg: ");
                sb2.append(message);
                IMLog.i(StringBuilderCache.release(sb2));
                return new Pair("a:s_oldest_unread_important_msg", message.getUuid());
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0vUU
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                return C580600Mj9.LIZ(message);
            }

            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                if ((GroupConfigsManager.LLILII(conversation) || (conversation != null && conversation.getCoreInfo() == null)) && !message.isSelf() && !message.isSelf() && Intrinsics.areEqual("43", message.getExt().get("a:hint_type"))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the message is airborne msg ");
                    sb.append(message);
                    sb.append(' ');
                    IMLog.i(StringBuilderCache.release(sb));
                    return new Pair("a:s_un_read_vip_msg", message.getUuid());
                }
                return null;
            }
        });
        InterfaceC1703210uJY interfaceC1703210uJYLIZ6 = C1730050v0q.LIZ();
        GroupConfigsManager filter = GroupConfigsManager.LIZ;
        interfaceC1703210uJYLIZ6.getClass();
        Intrinsics.checkNotNullParameter(filter, "filter");
        SDKManager.o.getIIMSdkDependencyInjectService().setIUnReadGroupOwnerMsgConFilter(filter);
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0vUQ
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                return C580600Mj9.LIZ(message);
            }

            public static Pair LIZJ(Message message) {
                String orderNo;
                String redPacketOrderNo;
                String roomOwnerId;
                try {
                    if (message.getMsgType() == 139) {
                        PetFansRedPacketContent petFansRedPacketContent = (PetFansRedPacketContent) GsonUtil.LJ(PetFansRedPacketContent.class, message.getContent());
                        if (petFansRedPacketContent != null) {
                            redPacketOrderNo = petFansRedPacketContent.getRedPacketOrderNo();
                        } else {
                            redPacketOrderNo = null;
                        }
                        if (petFansRedPacketContent == null) {
                            roomOwnerId = null;
                        } else {
                            roomOwnerId = petFansRedPacketContent.getRoomOwnerId();
                        }
                        return new Pair(redPacketOrderNo, roomOwnerId);
                    }
                    RedPacketContent redPacketContent = (RedPacketContent) GsonUtil.LJ(RedPacketContent.class, message.getContent());
                    if (redPacketContent != null) {
                        orderNo = redPacketContent.getOrderNo();
                    } else {
                        orderNo = null;
                    }
                    return new Pair(orderNo, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.msg1.red15", "gredpac2ordno", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                    return new Pair(null, null);
                }
            }

            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                String str;
                long jLongValue;
                Long createTime;
                Map<String, String> localExt;
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                if (!message.isDeleted() && !message.isSelf() && CommonExtKt.LJJJJL(message)) {
                    if (conversation != null && (localExt = conversation.getLocalExt()) != null) {
                        str = localExt.get("a:s_un_read_red_packet_msg");
                    } else {
                        str = null;
                    }
                    try {
                        if (TextUtils.isEmpty(str)) {
                            RedPacketInfo redPacketInfo = new RedPacketInfo();
                            redPacketInfo.setCreateTime(Long.valueOf(message.getCreatedAt()));
                            redPacketInfo.setOrderNo((String) LIZJ(message).first);
                            redPacketInfo.setAnchorId((String) LIZJ(message).second);
                            return new Pair("a:s_un_read_red_packet_msg", GsonUtil.LJIIJJI(redPacketInfo));
                        }
                        RedPacketInfo redPacketInfo2 = (RedPacketInfo) GsonUtil.LJ(RedPacketInfo.class, str);
                        if (redPacketInfo2 != null && (createTime = redPacketInfo2.getCreateTime()) != null) {
                            jLongValue = createTime.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (jLongValue < message.getCreatedAt()) {
                            RedPacketInfo redPacketInfo3 = new RedPacketInfo();
                            redPacketInfo3.setCreateTime(Long.valueOf(message.getCreatedAt()));
                            redPacketInfo3.setOrderNo((String) LIZJ(message).first);
                            redPacketInfo3.setAnchorId((String) LIZJ(message).second);
                            return new Pair("a:s_un_read_red_packet_msg", GsonUtil.LJIIJJI(redPacketInfo3));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.msg1.red15", "dofil", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                    }
                }
                return null;
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0MRu
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                if (message == null || message.getSvrStatus() != 0 || message.getDeleted() != 0) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
            @Override // X.InterfaceC1753900vdJ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.util.Pair LIZ(com.bytedance.im.core.model.Conversation r13, com.bytedance.im.core.model.Message r14, java.lang.String r15, java.util.Map r16) {
                /*
                    r12 = this;
                    java.lang.String r7 = "1"
                    java.lang.String r6 = "java/lang/Exception"
                    java.lang.String r5 = "dofil"
                    java.lang.String r4 = "c.s.a.u.aw.i.sd.gr.msg1.tra26"
                    java.lang.String r0 = "message"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r0 = "filterLocalExt"
                    r1 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r0 = "from"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                    boolean r0 = r14.isDeleted()
                    r11 = 0
                    if (r0 != 0) goto La6
                    boolean r0 = r14.isSelf()
                    r2 = 1
                    if (r0 == 0) goto L2d
                    int r0 = r14.getMsgType()
                    if (r0 != r2) goto La6
                L2d:
                    boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJJLI(r14)
                    if (r0 == 0) goto La6
                    boolean r0 = X.C20456814uR.LIZJ(r14)
                    if (r0 == 0) goto La6
                    r3 = 0
                    java.lang.String r1 = r14.getContent()     // Catch: java.lang.Exception -> L53
                    java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent.class
                    java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r0, r1)     // Catch: java.lang.Exception -> L53
                    com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent) r0     // Catch: java.lang.Exception -> L53
                    if (r0 == 0) goto L4f
                    int r0 = r0.getTransferType()     // Catch: java.lang.Exception -> L53
                    if (r0 != 0) goto L4f
                    goto L50
                L4f:
                    r2 = 0
                L50:
                    if (r2 != 0) goto L57
                    return r11
                L53:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                L57:
                    java.lang.String r8 = "a:s_un_read_transfer_msg"
                    if (r13 == 0) goto L68
                    java.util.Map r0 = r13.getLocalExt()
                    if (r0 == 0) goto L68
                    java.lang.Object r1 = r0.get(r8)
                    java.lang.String r1 = (java.lang.String) r1
                    goto L69
                L68:
                    r1 = r11
                L69:
                    boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L9d
                    if (r0 == 0) goto L7d
                    android.util.Pair r2 = new android.util.Pair     // Catch: java.lang.Exception -> L9d
                    long r0 = r14.getCreatedAt()     // Catch: java.lang.Exception -> L9d
                    java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L9d
                    r2.<init>(r8, r0)     // Catch: java.lang.Exception -> L9d
                    return r2
                L7d:
                    if (r1 == 0) goto L80
                    goto L83
                L80:
                    r9 = 0
                    goto L87
                L83:
                    long r9 = X.C522410KUa.LJ(r1)     // Catch: java.lang.Exception -> L9d
                L87:
                    long r1 = r14.getCreatedAt()     // Catch: java.lang.Exception -> L9d
                    int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                    if (r0 >= 0) goto La6
                    android.util.Pair r2 = new android.util.Pair     // Catch: java.lang.Exception -> L9d
                    long r0 = r14.getCreatedAt()     // Catch: java.lang.Exception -> L9d
                    java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L9d
                    r2.<init>(r8, r0)     // Catch: java.lang.Exception -> L9d
                    return r2
                L9d:
                    r1 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r6, r7)
                    r0 = 14
                    X.C559630LqQ.LJI(r1, r3, r3, r0)
                La6:
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C572790MRu.LIZ(com.bytedance.im.core.model.Conversation, com.bytedance.im.core.model.Message, java.lang.String, java.util.Map):android.util.Pair");
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0MRv
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                if (message == null || message.getSvrStatus() != 0 || message.getDeleted() != 0) {
                    return false;
                }
                return true;
            }

            public static boolean LIZJ(Message message) {
                String senderUid;
                try {
                    int msgType = message.getMsgType();
                    if (msgType != 107) {
                        if (msgType == 149) {
                            TransferGroupContent transferGroupContent = (TransferGroupContent) GsonUtil.LJ(TransferGroupContent.class, message.getContent());
                            String receiverUid = null;
                            if (transferGroupContent != null) {
                                senderUid = transferGroupContent.getSenderUid();
                            } else {
                                senderUid = null;
                            }
                            if (C568800MCl.LJII(senderUid)) {
                                return false;
                            }
                            if (transferGroupContent != null) {
                                receiverUid = transferGroupContent.getReceiverUid();
                            }
                            if (C568800MCl.LJII(receiverUid)) {
                                return false;
                            }
                        }
                    } else {
                        BaseContent baseContent = (BaseContent) GsonUtil.LJ(BaseContent.class, message.getContent());
                        if (baseContent != null && baseContent.getType() == 10702) {
                            return false;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.msg1.tra15", "isthipar11", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
            @Override // X.InterfaceC1753900vdJ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.util.Pair LIZ(com.bytedance.im.core.model.Conversation r13, com.bytedance.im.core.model.Message r14, java.lang.String r15, java.util.Map r16) {
                /*
                    r12 = this;
                    java.lang.String r7 = "1"
                    java.lang.String r6 = "java/lang/Exception"
                    java.lang.String r5 = "dofil"
                    java.lang.String r4 = "c.s.a.u.aw.i.sd.gr.msg1.tra15"
                    java.lang.String r0 = "message"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r0 = "filterLocalExt"
                    r1 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r0 = "from"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                    boolean r0 = r14.isDeleted()
                    r11 = 0
                    if (r0 != 0) goto Le3
                    boolean r0 = r14.isSelf()
                    r2 = 1
                    if (r0 == 0) goto L2d
                    int r0 = r14.getMsgType()
                    if (r0 != r2) goto Le3
                L2d:
                    boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJJLI(r14)
                    if (r0 == 0) goto Le3
                    boolean r0 = X.C20456814uR.LIZIZ(r14)
                    if (r0 == 0) goto Le3
                    r3 = 0
                    java.lang.String r1 = r14.getContent()     // Catch: java.lang.Exception -> L53
                    java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent.class
                    java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r0, r1)     // Catch: java.lang.Exception -> L53
                    com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent) r0     // Catch: java.lang.Exception -> L53
                    if (r0 == 0) goto L4f
                    int r0 = r0.getTransferType()     // Catch: java.lang.Exception -> L53
                    if (r0 != 0) goto L4f
                    goto L50
                L4f:
                    r2 = 0
                L50:
                    if (r2 != 0) goto L57
                    return r11
                L53:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                L57:
                    java.lang.String r8 = "a:s_un_read_transfer_group_msg"
                    if (r13 == 0) goto L68
                    java.util.Map r0 = r13.getLocalExt()
                    if (r0 == 0) goto L68
                    java.lang.Object r1 = r0.get(r8)
                    java.lang.String r1 = (java.lang.String) r1
                    goto L69
                L68:
                    r1 = r11
                L69:
                    boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> Lda
                    if (r0 == 0) goto L9c
                    java.lang.String r1 = r14.getContent()     // Catch: java.lang.Exception -> Lda
                    java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent.class
                    java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r0, r1)     // Catch: java.lang.Exception -> Lda
                    com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent) r0     // Catch: java.lang.Exception -> Lda
                    com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo r2 = new com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo     // Catch: java.lang.Exception -> Lda
                    r2.<init>()     // Catch: java.lang.Exception -> Lda
                    long r0 = r14.getCreatedAt()     // Catch: java.lang.Exception -> Lda
                    java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Lda
                    r2.setCreateTime(r0)     // Catch: java.lang.Exception -> Lda
                    boolean r0 = LIZJ(r14)     // Catch: java.lang.Exception -> Lda
                    r2.setThirdParty(r0)     // Catch: java.lang.Exception -> Lda
                    java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJJI(r2)     // Catch: java.lang.Exception -> Lda
                    android.util.Pair r0 = new android.util.Pair     // Catch: java.lang.Exception -> Lda
                    r0.<init>(r8, r1)     // Catch: java.lang.Exception -> Lda
                    return r0
                L9c:
                    java.lang.Class<com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo> r0 = com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo.class
                    java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r0, r1)     // Catch: java.lang.Exception -> Lda
                    com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo r0 = (com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo) r0     // Catch: java.lang.Exception -> Lda
                    if (r0 == 0) goto Ld7
                    java.lang.String r0 = r0.getCreateTime()     // Catch: java.lang.Exception -> Lda
                Laa:
                    long r9 = X.C522410KUa.LJ(r0)     // Catch: java.lang.Exception -> Lda
                    long r1 = r14.getCreatedAt()     // Catch: java.lang.Exception -> Lda
                    int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                    if (r0 >= 0) goto Le3
                    com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo r2 = new com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo     // Catch: java.lang.Exception -> Lda
                    r2.<init>()     // Catch: java.lang.Exception -> Lda
                    long r0 = r14.getCreatedAt()     // Catch: java.lang.Exception -> Lda
                    java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Lda
                    r2.setCreateTime(r0)     // Catch: java.lang.Exception -> Lda
                    boolean r0 = LIZJ(r14)     // Catch: java.lang.Exception -> Lda
                    r2.setThirdParty(r0)     // Catch: java.lang.Exception -> Lda
                    java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJJI(r2)     // Catch: java.lang.Exception -> Lda
                    android.util.Pair r0 = new android.util.Pair     // Catch: java.lang.Exception -> Lda
                    r0.<init>(r8, r1)     // Catch: java.lang.Exception -> Lda
                    goto Ld9
                Ld7:
                    r0 = r11
                    goto Laa
                Ld9:
                    return r0
                Lda:
                    r1 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r6, r7)
                    r0 = 14
                    X.C559630LqQ.LJI(r1, r3, r3, r0)
                Le3:
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C572800MRv.LIZ(com.bytedance.im.core.model.Conversation, com.bytedance.im.core.model.Message, java.lang.String, java.util.Map):android.util.Pair");
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0MRs
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                return C580600Mj9.LIZ(message);
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // X.InterfaceC1753900vdJ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.util.Pair LIZ(com.bytedance.im.core.model.Conversation r10, com.bytedance.im.core.model.Message r11, java.lang.String r12, java.util.Map r13) {
                /*
                    r9 = this;
                    java.lang.String r4 = "1"
                    java.lang.String r0 = "message"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r0 = "filterLocalExt"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r0 = "from"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    boolean r0 = r11.isDeleted()
                    r8 = 0
                    if (r0 != 0) goto Lda
                    boolean r0 = r11.isSelf()
                    if (r0 != 0) goto Lda
                    X.14qf r1 = X.C1723450uqC.LIZ()
                    java.lang.String r0 = r11.getConversationId()
                    com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
                    if (r0 == 0) goto L57
                    long r0 = r0.getReadIndex()
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                L34:
                    r5 = 0
                    r3 = 1
                    if (r0 == 0) goto L55
                    long r6 = r11.getOrderIndex()
                    long r1 = r0.longValue()
                    int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L55
                    int r1 = r11.getMsgType()
                    r0 = 151(0x97, float:2.12E-43)
                    if (r1 != r0) goto L53
                    r0 = 1
                L4d:
                    if (r0 == 0) goto L55
                    r0 = 1
                L50:
                    if (r0 == 0) goto Lda
                    goto L59
                L53:
                    r0 = 0
                    goto L4d
                L55:
                    r0 = 0
                    goto L50
                L57:
                    r0 = r8
                    goto L34
                L59:
                    kotlin.jvm.internal.ALambdaS844S0100000_13 r1 = new kotlin.jvm.internal.ALambdaS844S0100000_13     // Catch: java.lang.Exception -> Lcb
                    r0 = 567(0x237, float:7.95E-43)
                    r1.<init>(r11, r0)     // Catch: java.lang.Exception -> Lcb
                    java.lang.Object r2 = com.im.infra.utils.IMExtKt.LJIL(r1)     // Catch: java.lang.Exception -> Lcb
                    com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent) r2     // Catch: java.lang.Exception -> Lcb
                    java.util.Map r1 = r11.getExt()     // Catch: java.lang.Exception -> Lcb
                    java.lang.String r0 = "a:user_status"
                    java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> Lcb
                    java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> Lcb
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)     // Catch: java.lang.Exception -> Lcb
                    if (r0 != 0) goto Lda
                    if (r2 == 0) goto L81
                    boolean r0 = r2.isPayer()     // Catch: java.lang.Exception -> Lcb
                    if (r0 != r3) goto L81
                    goto L82
                L81:
                    r3 = 0
                L82:
                    if (r3 == 0) goto Lda
                    java.lang.String r3 = "a:s_un_read_group_collection_msg"
                    if (r10 == 0) goto L89
                    goto L8b
                L89:
                    r1 = r8
                    goto L97
                L8b:
                    java.util.Map r0 = r10.getLocalExt()     // Catch: java.lang.Exception -> Lcb
                    if (r0 == 0) goto L89
                    java.lang.Object r1 = r0.get(r3)     // Catch: java.lang.Exception -> Lcb
                    java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lcb
                L97:
                    boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> Lcb
                    if (r0 == 0) goto Lab
                    android.util.Pair r2 = new android.util.Pair     // Catch: java.lang.Exception -> Lcb
                    long r0 = r11.getCreatedAt()     // Catch: java.lang.Exception -> Lcb
                    java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Lcb
                    r2.<init>(r3, r0)     // Catch: java.lang.Exception -> Lcb
                    return r2
                Lab:
                    if (r1 == 0) goto Lae
                    goto Lb1
                Lae:
                    r6 = 0
                    goto Lb5
                Lb1:
                    long r6 = X.C522410KUa.LJ(r1)     // Catch: java.lang.Exception -> Lcb
                Lb5:
                    long r1 = r11.getCreatedAt()     // Catch: java.lang.Exception -> Lcb
                    int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                    if (r0 >= 0) goto Lda
                    android.util.Pair r2 = new android.util.Pair     // Catch: java.lang.Exception -> Lcb
                    long r0 = r11.getCreatedAt()     // Catch: java.lang.Exception -> Lcb
                    java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Lcb
                    r2.<init>(r3, r0)     // Catch: java.lang.Exception -> Lcb
                    return r2
                Lcb:
                    r3 = move-exception
                    java.lang.String r2 = "java/lang/Exception"
                    java.lang.String r1 = "c.s.a.u.aw.i.sd.gr.msg1.gro62"
                    java.lang.String r0 = "dofil"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
                    r0 = 14
                    X.C559630LqQ.LJI(r3, r5, r5, r0)
                Lda:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C572770MRs.LIZ(com.bytedance.im.core.model.Conversation, com.bytedance.im.core.model.Message, java.lang.String, java.util.Map):android.util.Pair");
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0vUX
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                if (message == null || message.getSvrStatus() != 0) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                Map<String, String> localExt;
                String str;
                Map<String, String> localExt2;
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                String strLIZJ = null;
                if (Intrinsics.areEqual("41", message.getExt().get("a:hint_type"))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the message is mention recommend group invite vard msg ");
                    sb.append(message);
                    sb.append(' ');
                    IMLog.i(StringBuilderCache.release(sb));
                    if (message.isDeleted()) {
                        if (conversation != null && (localExt2 = conversation.getLocalExt()) != null) {
                            localExt2.remove("a:s_recommend_group_inivite_card");
                            String conversationId = conversation.getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            C1754620veT.LIZ(conversationId).LJJ(localExt2, null);
                        }
                    } else if (conversation == null || (localExt = conversation.getLocalExt()) == null || (str = localExt.get("a:s_recommend_group_inivite_card")) == null || str.length() == 0) {
                        RecommendGroupInviteCardContent recommendGroupInviteCardContent = (RecommendGroupInviteCardContent) C0K4F.LIZIZ(RecommendGroupInviteCardContent.class, message.getContent());
                        if (recommendGroupInviteCardContent != null) {
                            List<RecommendGroupInviteCardContent.MentionUser> recommendUsers = recommendGroupInviteCardContent.getRecommendUsers();
                            if (recommendUsers != null) {
                                for (RecommendGroupInviteCardContent.MentionUser mentionUser : recommendUsers) {
                                    mentionUser.setAvatarLarge("");
                                    mentionUser.setSecUid("");
                                }
                            }
                            strLIZJ = C0K4F.LIZJ(recommendGroupInviteCardContent);
                        }
                        return new Pair("a:s_recommend_group_inivite_card", strLIZJ);
                    }
                }
                return null;
            }
        });
        listMutableListOf2.add(new InterfaceC1753900vdJ() { // from class: X.0vUY
            @Override // X.InterfaceC1753900vdJ
            public final boolean LIZIZ(Message message) {
                if (message != null && message.getSvrStatus() == 0 && message.getDeleted() == 0) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1753900vdJ
            public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                Intrinsics.checkNotNullParameter(from2, "from");
                if (!message.isDeleted() && !message.isSelf() && Intrinsics.areEqual(message.getExtValue("a:hint_type"), "42")) {
                    return new Pair("a:s_currently_b2c_urged", ProfileManager.VERSION);
                }
                return null;
            }
        });
        ArrayList arrayList = new ArrayList();
        if (B2CLibraConfigUtils.LIZIZ()) {
            arrayList.add(new InterfaceC1753900vdJ() { // from class: X.0vd9
                @Override // X.InterfaceC1753900vdJ
                public final boolean LIZIZ(Message message) {
                    return C580600Mj9.LIZ(message);
                }

                @Override // X.InterfaceC1753900vdJ
                public final Pair LIZ(Conversation conversation, Message message, String from2, Map filterLocalExt) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
                    Intrinsics.checkNotNullParameter(from2, "from");
                    if (C1859760yO3.LIZ(message) && C1859760yO3.LIZIZ(message)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("StrangerReach-Test, add reach msg flag for conversation:");
                        sb.append(message.getConversationId());
                        sb.append(' ');
                        IMLog.LIZ(StringBuilderCache.release(sb));
                        return Pair.create("a:s_un_read_b2c_stranger_reach_msg", ProfileManager.VERSION);
                    }
                    return null;
                }
            });
        }
        List<String> list = C1754140vdh.LIZ;
        Task.call(new Callable() { // from class: X.0vdi
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (C1754140vdh.LJ) {
                    if (System.currentTimeMillis() - C1754050vdY.LJ().LIZ.getLong("key_reverse_pull_time", 0L) > ((C1754170vdk) ReversePullConfigSettings.LIZIZ.getValue()).LIZLLL() * 1000) {
                        CommonNetApiUtil.LIZ.getSenderExpValue(ImApiDyeHelper.LIZ(true), 1, UExKt.LIZLLL(CollectionsKt__CollectionsKt.emptyList()), UExKt.LIZLLL(C1754140vdh.LIZ)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(271), 116), new AConsumerS121S0100000_34(AFLambdaS377S0000000_19.get$arr$(387), 116));
                    } else {
                        C1754140vdh.LJFF();
                    }
                }
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getIOExecutor());
        C1723450uqC.LIZ().getClass();
        C20433614qh.LJ().y0(listMutableListOf2);
        C1723450uqC.LIZ().getClass();
        C20433614qh.LJ().j1(arrayList);
        C20433414qf c20433414qfLIZ4 = C1723450uqC.LIZ();
        ?? r1 = new InterfaceC20414614nd() { // from class: X.0vdH
            @Override // X.InterfaceC20414614nd
            public final String LIZ(String str) {
                if (str == null) {
                    return "";
                }
                switch (str.hashCode()) {
                    case 53:
                        if (!str.equals("5")) {
                            return "";
                        }
                        return "a:s_milestone_hint_4_fans";
                    case 54:
                        if (!str.equals("6")) {
                            return "";
                        }
                        return "a:s_milestone_hint_4_fans";
                    case 55:
                        if (!str.equals("7")) {
                            return "";
                        }
                        return "a:s_milestone_hint_4_fans";
                    case 56:
                        if (!str.equals("8")) {
                            return "";
                        }
                        return "a:s_milestone_hint_4_fans";
                    case 57:
                        if (str.equals(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                            return "a:s_milestone_hint_4_fans";
                        }
                    default:
                        return "";
                }
            }
        };
        c20433414qfLIZ4.getClass();
        C20433614qh.LJ().G2(r1);
        C1754270vdu.LIZIZ().LJLLLL();
        List<InterfaceC2249731Cum> list2 = CollectionsKt__CollectionsKt.mutableListOf(new C1753760vd5(), new C1753760vd5() { // from class: X.0vd6
            @Override // X.C1753760vd5, X.C1753680vcx, X.InterfaceC2249731Cum
            public final void LJIJI() {
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "school_group";
            }

            @Override // X.C1753760vd5, X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJIJIIJIL(Conversation conversation) {
                return super.LJJIJIIJIL(conversation);
            }
        }, new CreatorFansGroupConfig(), new C1753720vd1(), new C1753680vcx() { // from class: X.0vd7
            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJ(Conversation conversation) {
                return conversation != null;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "face_to_face";
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJZ(Conversation conversation) {
                return true;
            }
        }, new C1753720vd1() { // from class: X.0vd0
            @Override // X.C1753720vd1, com.ss.android.ugc.aweme.im.sdk.group.config.CreatorFansGroupConfig, X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "live_vip";
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.group.config.CreatorFansGroupConfig, X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJJI(Conversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final void LJJLIL(FragmentActivity activity, Conversation conversation, MobParams mobParams, String str) {
                boolean z;
                String conversationId;
                String str2;
                ConversationCoreInfo coreInfo;
                Map<String, String> ext;
                Member member;
                Member member2;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (conversation != null && (member2 = conversation.getMember()) != null && member2.getRole() == GroupRole.OWNER.getValue()) {
                    z = true;
                } else {
                    z = false;
                }
                String name = null;
                if (z || (conversation != null && (member = conversation.getMember()) != null && member.getRole() == GroupRole.MANAGER.getValue())) {
                    VipSearchShareFragment vipSearchShareFragment = new VipSearchShareFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("conversation_id", conversation.getConversationId());
                    EnterRelationParams.V2.getClass();
                    EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(-1, null);
                    builderLIZ.LIZ.R = false;
                    builderLIZ.setUseNewDialogStyle(true);
                    builderLIZ.LIZIZ("source_chat_room", "source");
                    bundle.putParcelable("key_enter_relation_select_params", builderLIZ.LIZ);
                    vipSearchShareFragment.setArguments(bundle);
                    FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    vipSearchShareFragment.show(supportFragmentManager, "VipSearchShareFragment");
                    return;
                }
                InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
                if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                    conversationId = "";
                }
                C1838770xqC.LIZ.getClass();
                String strLIZ2 = C1835430xko.LIZ(conversation);
                if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
                    str2 = ext.get("a:s_group_number");
                } else {
                    str2 = null;
                    if (conversation != null) {
                    }
                    GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                    interfaceC1838920xqRLJI.LJII(activity, new C1839120xql(conversationId, strLIZ2, str2, name, str, "setting", null, GroupConfigsManager.LJL(conversation), 800));
                }
                ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
                if (coreInfo2 != null) {
                    name = coreInfo2.getName();
                }
                GroupConfigsManager groupConfigsManager2 = GroupConfigsManager.LIZ;
                interfaceC1838920xqRLJI.LJII(activity, new C1839120xql(conversationId, strLIZ2, str2, name, str, "setting", null, GroupConfigsManager.LJL(conversation), 800));
            }
        }, new C1753680vcx() { // from class: X.0vcz
            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJFF(Conversation conversation) {
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJ(Conversation conversation) {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJLI(Conversation conversation) {
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "nearby_group";
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIJJI(Conversation conversation) {
                if (conversation != null && ConversationExtKt.LLILL(conversation)) {
                    return true;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJIJIIJIL(Conversation conversation) {
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue()) {
                    return true;
                }
                return false;
            }
        }, new C1753680vcx() { // from class: X.0vcy
            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "circle";
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final void LJJLIIJ() {
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJFF(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue() && ConversationExtKt.LJJIIJZLJL(conversation) != 0) {
                    return false;
                }
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJLI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role == GroupRole.OWNER.getValue() || role == GroupRole.MANAGER.getValue() || (conversation != null && ConversationExtKt.LJJIIJZLJL(conversation) == 0)) {
                    return true;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJLIIL(Conversation conversation) {
                if (conversation != null) {
                    Member member = conversation.getMember();
                    if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
                        return true;
                    }
                    Member member2 = conversation.getMember();
                    if (member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIJJI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue()) {
                    return false;
                }
                return true;
            }
        }, new C1753680vcx() { // from class: X.0vUj
            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJ(Conversation conversation) {
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIL() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "class_group";
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJFF(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue() && ConversationExtKt.LJJIIJZLJL(conversation) != 0) {
                    return false;
                }
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJLI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role == GroupRole.OWNER.getValue() || role == GroupRole.MANAGER.getValue() || (conversation != null && ConversationExtKt.LJJIIJZLJL(conversation) == 0)) {
                    return true;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJLIIL(Conversation conversation) {
                if (conversation != null) {
                    Member member = conversation.getMember();
                    if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
                        return true;
                    }
                    Member member2 = conversation.getMember();
                    if (member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIJJI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue()) {
                    return false;
                }
                return true;
            }
        }, new C1753740vd3(), new C1753680vcx() { // from class: X.0vUf
            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJ(Conversation conversation) {
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "live_song_v1";
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLJLI() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIJJI(Conversation conversation) {
                if (conversation != null) {
                    return ConversationExtKt.LJLLILLLL(conversation);
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJLIIL(Conversation conversation) {
                if (conversation != null) {
                    Member member = conversation.getMember();
                    if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
                        return true;
                    }
                    Member member2 = conversation.getMember();
                    if (member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }, new C1753740vd3() { // from class: X.0vd2
            @Override // X.C1753740vd3, X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "mlbb";
            }

            @Override // X.C1753740vd3, X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIJJI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue()) {
                    return false;
                }
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final void LJJJJIZL(Conversation conversation, TextView titleTv) {
                Intrinsics.checkNotNullParameter(titleTv, "titleTv");
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                titleTv.setText(titleTv.getContext().getString(R.string.__res_0x7f114184, conversation.getCoreInfo().getName()));
            }
        }, new C1753680vcx() { // from class: X.0vUi
            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJ(Conversation conversation) {
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIL() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "live_song_v2";
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLJLI() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJFF(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue() && ConversationExtKt.LJJIIJZLJL(conversation) != 0) {
                    return false;
                }
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJLI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role == GroupRole.OWNER.getValue() || role == GroupRole.MANAGER.getValue() || (conversation != null && ConversationExtKt.LJJIIJZLJL(conversation) == 0)) {
                    return true;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJLIIL(Conversation conversation) {
                if (conversation != null) {
                    Member member = conversation.getMember();
                    if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
                        return true;
                    }
                    Member member2 = conversation.getMember();
                    if (member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIJJI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue()) {
                    return false;
                }
                return true;
            }
        }, new C1753680vcx() { // from class: X.0ul8
            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJ(Conversation conversation) {
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIL() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJI() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "interest_group";
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJJ() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLI(Conversation conversation) {
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIJLLLLLLLZ(GroupSessionInfo groupSessionInfo) {
                Intrinsics.checkNotNullParameter(groupSessionInfo, "groupSessionInfo");
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLJLI() {
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LIZLLL(Conversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                return ConversationExtKt.LIZ(conversation);
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIILIIL(Conversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                return C397250Fb6.LIZLLL(conversation);
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJFF(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue() && ConversationExtKt.LJJIIJZLJL(conversation) != 0) {
                    return false;
                }
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJLI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role == GroupRole.OWNER.getValue() || role == GroupRole.MANAGER.getValue() || (conversation != null && ConversationExtKt.LJJIIJZLJL(conversation) == 0)) {
                    return true;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJIJIL(GroupSessionInfo groupSessionInfo) {
                Intrinsics.checkNotNullParameter(groupSessionInfo, "groupSessionInfo");
                if (groupSessionInfo.getGroupRole() != GroupRole.OWNER.getValue() && groupSessionInfo.getGroupRole() != GroupRole.MANAGER.getValue()) {
                    return false;
                }
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJLIIL(Conversation conversation) {
                if (conversation != null) {
                    Member member = conversation.getMember();
                    if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
                        return true;
                    }
                    Member member2 = conversation.getMember();
                    if (member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIJJI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue()) {
                    return false;
                }
                return true;
            }
        }, new C1753740vd3() { // from class: X.0vd4
            @Override // X.C1753740vd3, X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "official_group";
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIIJ() {
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LIZIZ(Conversation conversation) {
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue()) {
                    return true;
                }
                return false;
            }

            @Override // X.C1753740vd3, X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIJJI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue()) {
                    return false;
                }
                return true;
            }
        }, new C1753680vcx() { // from class: X.0vUh
            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIL() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJI() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "cloud_game_group";
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJJ() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLJLI() {
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJFF(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue() && ConversationExtKt.LJJIIJZLJL(conversation) != 0) {
                    return false;
                }
                return true;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJIJJLI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role == GroupRole.OWNER.getValue() || role == GroupRole.MANAGER.getValue() || (conversation != null && ConversationExtKt.LJJIIJZLJL(conversation) == 0)) {
                    return true;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJLIIL(Conversation conversation) {
                if (conversation != null) {
                    Member member = conversation.getMember();
                    if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
                        return true;
                    }
                    Member member2 = conversation.getMember();
                    if (member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJLIIIJJI(Conversation conversation) {
                int role;
                Member member;
                if (conversation != null && (member = conversation.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                if (role != GroupRole.OWNER.getValue() && role != GroupRole.MANAGER.getValue()) {
                    return false;
                }
                return true;
            }
        }, new C1753680vcx() { // from class: X.0vcw
            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "xrtc_group";
            }

            @Override // X.C1753680vcx, X.InterfaceC2249731Cum
            public final boolean LJJJLIIL(Conversation conversation) {
                if (conversation != null) {
                    Member member = conversation.getMember();
                    if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
                        return true;
                    }
                    Member member2 = conversation.getMember();
                    if (member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }, new CreatorFansGroupConfig() { // from class: X.0vUb
            @Override // com.ss.android.ugc.aweme.im.sdk.group.config.CreatorFansGroupConfig, X.C1753680vcx, X.InterfaceC2249731Cum
            public final String LJJJ() {
                return "community_group";
            }
        });
        Intrinsics.checkNotNullParameter(list2, "list");
        for (InterfaceC2249731Cum config : list2) {
            Intrinsics.checkNotNullParameter(config, "config");
            Map<String, InterfaceC2249731Cum> map = GroupConfigsManager.LIZIZ;
            if (((LinkedHashMap) map).get(config.LJJJ()) == null) {
                map.put(config.LJJJ(), config);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("configMap already has current config type ");
                sb.append(config.LJJJ());
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }
        }
        List<IPrivateConfig> list3 = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1750560vXv() { // from class: X.0vXw
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final int LIZIZ() {
                return 4;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LIZJ() {
                return false;
            }
        }, new IPrivateConfig() { // from class: X.0ull
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final int LIZIZ() {
                return 5;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LIZJ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LIZLLL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJFF() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJI() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJII() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIIIZZ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIIZ(SessionInfo sessionInfo) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIJ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIJJI(int i) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIILIIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIILJJIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIILL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIILLIIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final Set<Long> LIZ() {
                return SetsKt__SetsKt.setOf((Object[]) new Long[]{6L, 5L, 12L, 13L, 14L});
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJ(long j) {
                return LIZ().contains(Long.valueOf(j));
            }
        }, new AbstractC1750560vXv() { // from class: X.0vXH
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final int LIZIZ() {
                return 2;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.AbstractC1750560vXv, com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIIZ(SessionInfo sessionInfo) {
                List<Long> singleChatFromRoleIds;
                if (sessionInfo != null) {
                    singleChatFromRoleIds = sessionInfo.getSingleChatFromRoleIds();
                } else {
                    singleChatFromRoleIds = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" isCameraEnable roleIds = ");
                sb2.append(singleChatFromRoleIds);
                IMLog.i(StringBuilderCache.release(sb2));
                C1750140vXF c1750140vXF = C1750140vXF.LIZ;
                int i = C1750210vXM.LIZ;
                if ((!C1748700vUv.LJIJJLI(singleChatFromRoleIds) || ABManager.getInstance().getIntValue(true, "service_container_client", 31744, 0) != 3) && !C1723190upm.LIZ()) {
                    return false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("isCameraEnable roleIds = ");
                sb3.append(singleChatFromRoleIds);
                sb3.append(" current = ");
                sb3.append(C0FQE.LIZIZ().getRoleIds());
                sb3.append(' ');
                IMLog.i(StringBuilderCache.release(sb3));
                return true;
            }
        }, new AbstractC1750560vXv() { // from class: X.0vXy
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final int LIZIZ() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.AbstractC1750560vXv, com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIJJI(int i) {
                return true;
            }
        }, new AbstractC1750560vXv() { // from class: X.0vXx
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final int LIZIZ() {
                return 1;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.AbstractC1750560vXv, com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
            public final boolean LJIIJJI(int i) {
                return i != 1;
            }
        });
        Object objProvidePrivateConfig = C1754270vdu.LJ().providePrivateConfig();
        if (objProvidePrivateConfig != null && (objProvidePrivateConfig instanceof IPrivateConfig)) {
            list3.add(objProvidePrivateConfig);
        }
        Intrinsics.checkNotNullParameter(list3, "list");
        for (IPrivateConfig config2 : list3) {
            Intrinsics.checkNotNullParameter(config2, "config");
            Map<Integer, IPrivateConfig> map2 = PrivateConfigManager.LIZ;
            if (((LinkedHashMap) map2).get(Integer.valueOf(config2.LIZIZ())) == null) {
                map2.put(Integer.valueOf(config2.LIZIZ()), config2);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("configMap already has current config type ");
                sb2.append(config2.LIZIZ());
                IMLog.LIZJ(StringBuilderCache.release(sb2));
            }
        }
        BaseSessionListLogic.Companion.getClass();
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BaseSessionListLogic_onLogin", null);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getLego().LJ(new InterfaceC1237800iCt() { // from class: X.0vdF
            @Override // X.InterfaceC1237800iCt
            public final TriggerTypeStub triggerType() {
                return TriggerTypeStub.TASK_BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final WorkTypeStub type() {
                return WorkTypeStub.BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final int targetProcess() {
                C1748310vUI.LIZ();
                return 233832311;
            }

            @Override // X.InterfaceC1237800iCt
            public final void run() {
                C1860330yOy.LIZ().LIZ(RefreshStrangerSource.COLD_UP);
            }
        });
        platformAbility.getBizSessionLegou().LJ();
        SessionExpiredHelper sessionExpiredHelper = SessionExpiredHelper.a;
        ImTask.callInBackground("SessionExpiredHelper_onLogin", CallableC1858270yLe.a);
        NoticeSessionUtilsKt.LJI("onLogin");
        ImThreadManager.LJFF().submit(new Runnable() { // from class: X.0bFV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ImBanInfoManager.LIZ();
            }
        });
    }

    public final void LJIJJ(long j, long j2) {
        PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJLZIJ(j);
    }

    public final boolean LJJIIJZLJL(Message message, Object obj) {
        C1754270vdu.LIZIZ().isContentClassMatch(message, obj);
        return true;
    }

    public final void LJ(final String str, final SilentCommandMessage silentCommandMessage) {
        C1753970vdQ.LIZ.getClass();
        IMLog.i("conversationInfoF addGroupSilentNotice");
        C1723450uqC.LIZ().LJIIIIZZ(str, new IRequestListener<Conversation>() { // from class: X.0LrV
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMLog.LIZJ(String.valueOf(iMError));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) throws Resources.NotFoundException, NumberFormatException {
                Integer numValueOf;
                BlockStatus blockStatusLIZJ;
                HashMap<Long, Long> mapLIZ;
                Integer numValueOf2;
                boolean z;
                boolean z2;
                long jLongValue;
                int i;
                int i2;
                Conversation conversation2 = conversation;
                SilentCommandMessage silentCommandMessage2 = silentCommandMessage;
                String string = null;
                if (silentCommandMessage2 != null) {
                    numValueOf = Integer.valueOf(silentCommandMessage2.LIZIZ());
                } else {
                    numValueOf = null;
                }
                SilentCommandMessage silentCommandMessage3 = silentCommandMessage;
                if (silentCommandMessage3 == null || (blockStatusLIZJ = silentCommandMessage3.LIZJ()) == null) {
                    blockStatusLIZJ = BlockStatus.UNBLOCK;
                }
                SilentCommandMessage silentCommandMessage4 = silentCommandMessage;
                if (silentCommandMessage4 != null) {
                    mapLIZ = silentCommandMessage4.LIZ();
                } else {
                    mapLIZ = null;
                }
                if (conversation2 != null && numValueOf != null && blockStatusLIZJ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("conversationInfoF conversation: ");
                    sb.append(conversation2.getConversationId());
                    sb.append(", silentType: ");
                    sb.append(numValueOf);
                    sb.append(", silentStatus: ");
                    sb.append(blockStatusLIZJ.getValue());
                    sb.append(", silentUidMap: ");
                    if (mapLIZ != null) {
                        numValueOf2 = Integer.valueOf(mapLIZ.size());
                    } else {
                        numValueOf2 = null;
                    }
                    sb.append(numValueOf2);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (blockStatusLIZJ.getValue() == BlockStatus.BLOCK.getValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (numValueOf.intValue() == 2) {
                        SystemContent systemContent = new SystemContent();
                        if (z) {
                            i = 106;
                        } else {
                            i = 107;
                        }
                        systemContent.setType(i);
                        if (z) {
                            i2 = R.string.__res_0x7f114159;
                        } else {
                            i2 = R.string.__res_0x7f114158;
                        }
                        systemContent.setTips(C0FEA.LIZ(i2));
                        InterfaceC557060LmH.LIZ.getClass();
                        C0MPA.LIZ();
                        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                        builderLIZ.conversation(conversation2);
                        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
                        builderLIZ.msgType(1);
                        Message messageBuild = builderLIZ.build();
                        messageBuild.setMsgStatus(5);
                        CommonExtKt.addMessage(messageBuild, null);
                        return;
                    }
                    if (mapLIZ != null && !mapLIZ.isEmpty()) {
                        if (z && mapLIZ.containsKey(Long.valueOf(C568800MCl.LIZLLL()))) {
                            z2 = true;
                            Set<Long> setKeySet = mapLIZ.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : setKeySet) {
                                Long l = (Long) obj;
                                long jLIZLLL = C568800MCl.LIZLLL();
                                if (l == null || l.longValue() != jLIZLLL) {
                                    arrayList.add(obj);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                string = ((Long) arrayList.get(0)).toString();
                            }
                        } else {
                            z2 = false;
                            string = mapLIZ.keySet().iterator().next().toString();
                        }
                        long j = 0;
                        if (TextUtils.isEmpty(string)) {
                            int size = mapLIZ.size();
                            Long l2 = mapLIZ.get(mapLIZ.keySet().iterator().next());
                            if (l2 != null) {
                                jLongValue = l2.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            C572240MPr.LIZ(null, size, jLongValue, z, z2, conversation2);
                            return;
                        }
                        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                        String str2 = str;
                        Intrinsics.checkNotNull(str2);
                        if (string != null) {
                            j = Long.parseLong(string);
                        }
                        GroupMemberManager.LJIILL(j, new ALambdaS4S0220000_13((HashMap) mapLIZ, (HashMap<Long, Long>) z, z2, (boolean) conversation2, (Conversation) 1), str2, "GroupSilentMsgHelper");
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("invalid params2, ");
                    sb2.append(mapLIZ);
                    IMLog.i(StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("invalid params1, ");
                sb3.append(str);
                sb3.append(", ");
                sb3.append(silentCommandMessage);
                sb3.append(", ");
                sb3.append(conversation2);
                sb3.append(", ");
                sb3.append(numValueOf);
                sb3.append(", ");
                sb3.append(blockStatusLIZJ);
                IMLog.i(StringBuilderCache.release(sb3));
            }
        });
    }

    public final byte[] LJIILL(Conversation conversation, Message message) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(message, "message");
        return C1846380y2T.LIZIZ.LIZIZ().getAiChatContext(conversation, message);
    }

    public final void LJJ(String str, JSONObject jSONObject) {
        if (jSONObject != null && str != null) {
            C1737730vDE c1737730vDE = ImPerfMonitor.LJIJ(str).LIZIZ;
            if (c1737730vDE.LIZJ > 0) {
                if (c1737730vDE.LJIJ == null) {
                    c1737730vDE.LJIJ = jSONObject;
                    c1737730vDE.LJIJI = 1;
                } else {
                    if (c1737730vDE.LJIIZILJ.LJIILIIL != 0) {
                        return;
                    }
                    c1737730vDE.LJIJI++;
                }
            }
        }
    }

    public final void LJJIJIL(int i, String from) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!ImMessageTabShowLoadingExp.LIZ()) {
            return;
        }
        Lazy lazy = RecentLinkAndWsStatusMonitor.LIZ;
        IMModuleTag iMModuleTag = IMModuleTag.NETWORK_LOADING_MSG_TAB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartRecentHandler reason ");
        sb.append(i);
        sb.append(" from ");
        sb.append(from);
        sb.append(" size ");
        List list = (List) RecentLinkAndWsStatusMonitor.LIZ().get(Integer.valueOf(i));
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1753870vdG c1753870vdG = new C1753870vdG(i, 0, from, true, false);
        ((Map) RecentLinkAndWsStatusMonitor.LIZJ.getValue()).put(Integer.valueOf(i), c1753870vdG);
        List list2 = (List) RecentLinkAndWsStatusMonitor.LIZ().get(Integer.valueOf(i));
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(c1753870vdG);
            }
        }
    }

    public final BaseContent LJFF(Message msg, boolean z) {
        Long lLIZIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getRisksNeedToBeenDealtWith().size() == 0 && msg.getExt() != null && msg.getExt().containsKey("a:s_risk_warning")) {
            String str = msg.getExt().get("a:s_risk_warning");
            if (!TextUtils.isEmpty(str)) {
                C1753950vdO c1753950vdO = (C1753950vdO) GsonUtil.LJ(C1753950vdO.class, str);
                Intrinsics.checkNotNull(c1753950vdO);
                if (c1753950vdO.LIZ() != null) {
                    List<C1703240uJb> listLIZ = c1753950vdO.LIZ();
                    Intrinsics.checkNotNull(listLIZ);
                    if (listLIZ.size() != 0) {
                        List<C1703240uJb> listLIZ2 = c1753950vdO.LIZ();
                        Intrinsics.checkNotNull(listLIZ2);
                        for (C1703240uJb c1703240uJb : listLIZ2) {
                            if (!TextUtils.isEmpty(c1703240uJb.LJFF())) {
                                boolean zIsSelf = msg.isSelf();
                                C1723450uqC.LIZ().LJI(Long.valueOf(msg.getConversationShortId()));
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (c1703240uJb.LIZ() != -1 && (lLIZIZ = c1703240uJb.LIZIZ()) != null) {
                                    long jLongValue = lLIZIZ.longValue();
                                    if (jCurrentTimeMillis < jLongValue || jCurrentTimeMillis >= jLongValue + c1703240uJb.LIZ()) {
                                    }
                                }
                                List<Long> listLIZJ = c1703240uJb.LIZJ();
                                if (listLIZJ != null && !listLIZJ.isEmpty()) {
                                    List<Long> listLIZJ2 = c1703240uJb.LIZJ();
                                    if (listLIZJ2 != null) {
                                        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
                                        try {
                                            if (listLIZJ2.contains(Long.valueOf(Long.parseLong(curUserId)))) {
                                                Map<String, Object> risksNeedToBeenDealtWith = msg.getRisksNeedToBeenDealtWith();
                                                Intrinsics.checkNotNullExpressionValue(risksNeedToBeenDealtWith, "getRisksNeedToBeenDealtWith(...)");
                                                risksNeedToBeenDealtWith.put(c1703240uJb.LJFF(), c1703240uJb);
                                            }
                                        } catch (NumberFormatException e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.ris1.imr18", "neetdeaw", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("check risk visible uid, crash with curUidString to long, ");
                                            sb.append(curUserId);
                                            IMLog.LIZJ(StringBuilderCache.release(sb));
                                        }
                                    }
                                } else {
                                    String strLJ = c1703240uJb.LJ();
                                    if (strLJ != null) {
                                        if (zIsSelf) {
                                            if (Intrinsics.areEqual(strLJ, "from") || Intrinsics.areEqual(strLJ, "all")) {
                                                Map<String, Object> risksNeedToBeenDealtWith2 = msg.getRisksNeedToBeenDealtWith();
                                                Intrinsics.checkNotNullExpressionValue(risksNeedToBeenDealtWith2, "getRisksNeedToBeenDealtWith(...)");
                                                risksNeedToBeenDealtWith2.put(c1703240uJb.LJFF(), c1703240uJb);
                                            }
                                        } else if (Intrinsics.areEqual(strLJ, "to") || Intrinsics.areEqual(strLJ, "all")) {
                                            Map<String, Object> risksNeedToBeenDealtWith22 = msg.getRisksNeedToBeenDealtWith();
                                            Intrinsics.checkNotNullExpressionValue(risksNeedToBeenDealtWith22, "getRisksNeedToBeenDealtWith(...)");
                                            risksNeedToBeenDealtWith22.put(c1703240uJb.LJFF(), c1703240uJb);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (ABContentParseOptExperiment.LIZ()) {
            return null;
        }
        return C1754270vdu.LIZIZ().LJLIL(msg, z);
    }

    public final void LJJJ(Map<Message, ? extends kotlin.Pair<? extends List<Long>, ? extends List<Long>>> readerListMap, Function2<? super Map<Long, ? extends List<Long>>, ? super List<Long>, Unit> callBack) {
        Object objCreateFailure;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        boolean z;
        String str;
        String conversationId;
        Intrinsics.checkNotNullParameter(readerListMap, "readerListMap");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        try {
            IMLog.i("start transform ");
            linkedHashMap = new LinkedHashMap();
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap3 = new LinkedHashMap();
            ReadSwitchPresenter.LIZJ(true);
            int i = 0;
            for (Map.Entry<Message, ? extends kotlin.Pair<? extends List<Long>, ? extends List<Long>>> entry : readerListMap.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue().getFirst());
                linkedHashMap2.put(Long.valueOf(entry.getKey().getMsgId()), entry.getValue().getFirst());
                linkedHashMap3.put(Long.valueOf(entry.getKey().getMsgId()), entry.getValue().getSecond());
                if (i < 50) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("conv&msg id ");
                    sb.append(entry.getKey().getConversationId());
                    sb.append(' ');
                    sb.append(entry.getKey().getMsgId());
                    sb.append(" unsafereader&alluser size = ");
                    sb.append(entry.getValue().getFirst().size());
                    sb.append(' ');
                    sb.append(entry.getValue().getSecond().size());
                    IMLog.i(StringBuilderCache.release(sb));
                }
                i++;
            }
            Iterator it = ((HashMap) C1854550yFe.LIZ).values().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((C1726210uue) it.next()).LIZJ != null) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ies.cli.cli3", "tra2safrea9", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!IMReadSwitchReqExp.LIZ()) {
            if (z) {
                Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull(readerListMap.keySet());
                if (message != null) {
                    conversationId = message.getConversationId();
                } else {
                    conversationId = null;
                }
                LJJIZ(conversationId, linkedHashMap2, linkedHashMap);
            }
            List listLIZIZ = ReadSwitchPresenter.LIZIZ(linkedHashMap3, linkedHashMap2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exp not open finish msg ");
            sb2.append(listLIZIZ);
            IMLog.i(StringBuilderCache.release(sb2));
            callBack.invoke(linkedHashMap2, listLIZIZ);
            return;
        }
        List<Message> listLJJJI = LJJJI(linkedHashMap, linkedHashMap3, callBack, z);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("need Req msg size = ");
        sb3.append(listLJJJI.size());
        sb3.append(' ');
        IMLog.i(StringBuilderCache.release(sb3));
        if (!z) {
            str = "msg_tab";
        } else {
            str = "in_conv";
        }
        if ((!listLJJJI.isEmpty()) && IMSetReadStateSettings.LIZJ() != -1) {
            Disposable disposable = ReadSwitchPresenter.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJJI, 10));
            for (Message message2 : listLJJJI) {
                Intrinsics.checkNotNullParameter(message2, "<this>");
                long msgId = message2.getMsgId();
                String conversationId2 = message2.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                arrayList.add(new C408190Fsk(msgId, conversationId2, message2.getConversationShortId(), message2.getCreatedAt(), message2.getConversationType()));
            }
            ReadSwitchPresenter.LIZ(str, arrayList, new ALambdaS21S0310000_12((Map) linkedHashMap, (Map<Message, List<Long>>) linkedHashMap3, (Map<Long, List<Long>>) callBack, (Function2<? super Map<Long, ? extends List<Long>>, ? super List<Long>, Unit>) z, true));
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ConcurrentMap<Long, List<Long>> concurrentMap = C505270Jkw.LIZ;
            String message3 = thM1869exceptionOrNullimpl.getMessage();
            kotlin.Pair[] pairArr = new kotlin.Pair[2];
            if (message3 == null) {
                message3 = "unknow";
            }
            pairArr[0] = TuplesKt.to("error", message3);
            pairArr[1] = TuplesKt.to("valid", "false");
            C1866710yZG.LJFF("im_read_state_privacy_report", MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    public final void LJJIFFI(Conversation conversation, Message msg, C1733220v5x content) {
        BaseContent baseContent;
        Map<String, String> mapLJJJJLI;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(content, "content");
        if (content instanceof BaseContent) {
            baseContent = (BaseContent) content;
        } else {
            baseContent = null;
        }
        if (msg.getMsgType() == 5 && (baseContent instanceof EmojiContent)) {
            EmojiContent emojiContent = (EmojiContent) baseContent;
            if (emojiContent.getType() == 504 && !emojiContent.isUpdateConversationTime()) {
                msg.addLocalExt("awe:create_time", String.valueOf(System.currentTimeMillis()));
                msg.setCreatedAt(conversation.getUpdatedTime() + 1);
            }
        }
        if (C1754270vdu.LIZIZ().LJLIIIL(msg) && (mapLJJJJLI = C1754270vdu.LIZIZ().LJJJJLI()) != null) {
            msg.getExt().putAll(mapLJJJJLI);
        }
    }

    public static void LJJIZ(String str, Map map, Map map2) {
        Conversation conversationLJII;
        Message lastMessage;
        Collection collectionMinus;
        int size;
        if (str != null && (conversationLJII = C1723450uqC.LIZ().LJII(str)) != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
            long msgId = lastMessage.getMsgId();
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Set setKeySet = linkedHashMap.keySet();
            boolean z = true;
            if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
                return;
            }
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).longValue() == msgId) {
                    long msgId2 = lastMessage.getMsgId();
                    List list = (List) map2.get(lastMessage);
                    if (list == null) {
                        return;
                    }
                    List list2 = (List) ConcurrentMapC2213971BeC.b.get(Long.valueOf(msgId2));
                    if (list2 != null) {
                        collectionMinus = CollectionsKt___CollectionsKt.intersect(list, list2);
                    } else {
                        List list3 = (List) ConcurrentMapC2213961BeB.b.get(Long.valueOf(msgId2));
                        if (list3 == null) {
                            return;
                        } else {
                            collectionMinus = CollectionsKt___CollectionsKt.minus((Iterable) list, (Iterable) list3);
                        }
                    }
                    int size2 = list.size();
                    int size3 = collectionMinus.size();
                    List list4 = (List) linkedHashMap.get(Long.valueOf(msgId2));
                    if (list4 != null) {
                        size = list4.size();
                    } else {
                        size = 0;
                    }
                    if (size3 != size2 - size) {
                        z = false;
                    }
                    IMLog.LIZ("offSize = " + size3 + " unSafeSize = " + size2 + " check " + z);
                    if (!z) {
                        ConcurrentMap<Long, List<Long>> concurrentMap = C505270Jkw.LIZ;
                        C505270Jkw.LIZ(size2, size, size3, str, String.valueOf(msgId), "dataSourceCal");
                    }
                    ConcurrentMap<Long, List<Long>> concurrentMap2 = C505270Jkw.LIZ;
                    Long lValueOf = Long.valueOf(msgId);
                    Object obj = linkedHashMap.get(Long.valueOf(msgId));
                    if (lValueOf == null) {
                        return;
                    }
                    lValueOf.longValue();
                    if (obj == null) {
                        return;
                    }
                    Map map3 = C505270Jkw.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map3, "map");
                    map3.put(lValueOf, obj);
                    return;
                }
            }
        }
    }

    public static List LJJJI(Map readerListMap, Map map, Function2 function2, boolean z) {
        Object objCreateFailure;
        Integer numValueOf;
        Integer numValueOf2;
        Long lValueOf;
        boolean z2;
        Message lastMessage;
        Disposable disposable = ReadSwitchPresenter.LIZ;
        ALambdaS21S0310000_12 aLambdaS21S0310000_12 = new ALambdaS21S0310000_12(readerListMap, (Map<Message, List<Long>>) map, (Map<Long, List<Long>>) z, (boolean) function2, (Function2<? super Map<Long, ? extends List<Long>>, ? super List<Long>, Unit>) 3);
        Intrinsics.checkNotNullParameter(readerListMap, "readerListMap");
        if (ReadSwitchPresenter.LIZLLL) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Map<Long, List<Long>> mapLJJJ = C1754050vdY.LJ().LJJJ();
                if (mapLJJJ != null) {
                    ConcurrentMapC2213961BeB.b.putAll(mapLJJJ);
                }
                Map<Long, List<Long>> mapLJJIZ = C1754050vdY.LJ().LJJIZ();
                if (mapLJJIZ != null) {
                    ConcurrentMapC2213971BeC.b.putAll(mapLJJIZ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("read disk ");
                if (mapLJJJ == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(mapLJJJ.size());
                }
                sb.append(numValueOf);
                sb.append(' ');
                if (mapLJJIZ == null) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = Integer.valueOf(mapLJJIZ.size());
                }
                sb.append(numValueOf2);
                sb.append(' ');
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                IMLog.i(StringBuilderCache.release(sb));
                ReadSwitchPresenter.LIZLLL = false;
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ies.cli.rea31", "battrgfor4ca", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C559630LqQ.LJI(thM1869exceptionOrNullimpl, false, false, 14);
                IMLog.LIZJ(String.valueOf(thM1869exceptionOrNullimpl.getMessage()));
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = readerListMap.entrySet().iterator();
        while (it.hasNext()) {
            Object key = ((Map.Entry) it.next()).getKey();
            if (key != null) {
                arrayList.add(key);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Message message = (Message) it2.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cal needReq msgid = ");
            sb2.append(message.getMsgId());
            IMLog.LIZ(StringBuilderCache.release(sb2));
            boolean zContainsKey = ConcurrentMapC2213961BeB.b.containsKey(Long.valueOf(message.getMsgId()));
            boolean zContainsKey2 = ConcurrentMapC2213971BeC.b.containsKey(Long.valueOf(message.getMsgId()));
            if (zContainsKey) {
                arrayList2.add(message);
            }
            if (zContainsKey2) {
                arrayList3.add(message);
            }
            if (!zContainsKey2 && !zContainsKey) {
                arrayList4.add(message);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Message message2 = (Message) it3.next();
            List listEmptyList = (List) ConcurrentMapC2213961BeB.b.get(Long.valueOf(message2.getMsgId()));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Long lValueOf2 = Long.valueOf(message2.getMsgId());
            List listEmptyList2 = (List) readerListMap.get(message2);
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            linkedHashMap.put(lValueOf2, CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.intersect(listEmptyList2, CollectionsKt___CollectionsKt.toSet(listEmptyList))));
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Message message3 = (Message) it4.next();
            List listEmptyList3 = (List) ConcurrentMapC2213971BeC.b.get(Long.valueOf(message3.getMsgId()));
            if (listEmptyList3 == null) {
                listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
            }
            Long lValueOf3 = Long.valueOf(message3.getMsgId());
            List listEmptyList4 = (List) readerListMap.get(message3);
            if (listEmptyList4 == null) {
                listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
            }
            linkedHashMap.put(lValueOf3, CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.subtract(listEmptyList4, CollectionsKt___CollectionsKt.toSet(listEmptyList3))));
            arrayList5.add(Unit.INSTANCE);
        }
        aLambdaS21S0310000_12.invoke(linkedHashMap);
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            Message message4 = (Message) next;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(message4.getConversationId());
            StringBuilder sb3 = StringBuilderCache.get();
            if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
                lValueOf = Long.valueOf(lastMessage.getMsgId());
            } else {
                lValueOf = null;
            }
            sb3.append(lValueOf);
            sb3.append(' ');
            sb3.append(message4.getMsgId());
            IMLog.i(StringBuilderCache.release(sb3));
            if (message4.getMsgId() != 0 && message4.getMsgStatus() != 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                arrayList6.add(next);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList6);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("need req msg size = ");
        sb4.append(mutableList.size());
        IMLog.i(StringBuilderCache.release(sb4));
        return mutableList;
    }

    public final void LJJIJIIJI(int i, int i2, int i3, String from, boolean z) {
        Integer numValueOf;
        C1753870vdG c1753870vdG;
        Intrinsics.checkNotNullParameter(from, "from");
        int i4 = IMTaskTrigger.LIZ;
        if (IMServiceInitOptAB.LJFF() || IMServiceInitOptAB.LJI()) {
            int i5 = IMTaskTrigger.LIZ + i3;
            IMTaskTrigger.LIZ = i5;
            if (!z && i5 > 0) {
                IMTaskTrigger.LIZ(128);
            }
        }
        if (!ImMessageTabShowLoadingExp.LIZ()) {
            return;
        }
        Lazy lazy = RecentLinkAndWsStatusMonitor.LIZ;
        IMModuleTag iMModuleTag = IMModuleTag.NETWORK_LOADING_MSG_TAB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEndRecentHandler reason ");
        sb.append(i);
        sb.append(" from ");
        sb.append(from);
        sb.append(" size ");
        List list = (List) RecentLinkAndWsStatusMonitor.LIZ().get(Integer.valueOf(i));
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" conversationCnt ");
        sb.append(i2);
        sb.append(" hasMore ");
        sb.append(z);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Lazy lazy2 = RecentLinkAndWsStatusMonitor.LIZJ;
        Object obj = ((Map) lazy2.getValue()).get(Integer.valueOf(i));
        if (obj == null) {
            c1753870vdG = new C1753870vdG(i, i2, from, false, z);
        } else {
            C1753870vdG c1753870vdG2 = (C1753870vdG) obj;
            int i6 = c1753870vdG2.LIZIZ;
            String from2 = c1753870vdG2.LIZJ;
            Intrinsics.checkNotNullParameter(from2, "from");
            c1753870vdG = new C1753870vdG(i6, i2, from2, false, z);
        }
        ((Map) lazy2.getValue()).remove(Integer.valueOf(i));
        List list2 = (List) RecentLinkAndWsStatusMonitor.LIZ().get(Integer.valueOf(i));
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(c1753870vdG);
            }
        }
    }

    public final void LJIJJLI(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement traceInfo, JsonElement callInfo, JsonElement individual) {
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        Intrinsics.checkNotNullParameter(callInfo, "callInfo");
        Intrinsics.checkNotNullParameter(individual, "individual");
        PlatformAbility.LIZIZ.getXrtcAwemeService().handleVoipCmd(j, j2, j3, j4, i, z, j5, traceInfo, callInfo, individual);
    }
}
