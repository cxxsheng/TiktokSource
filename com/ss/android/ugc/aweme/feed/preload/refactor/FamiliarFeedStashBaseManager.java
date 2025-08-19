package com.ss.android.ugc.aweme.feed.preload.refactor;

import X.C08CP;
import X.C0G0D;
import X.C1023580cdN;
import X.C1024170ceK;
import X.C1024200ceN;
import X.C1024250ceS;
import X.C1024270ceU;
import X.C1025020cfh;
import X.C1025110cfq;
import X.C1232350i46;
import X.C21629519e6;
import X.C2253641D2p;
import X.C410370FwG;
import X.C556160Lkp;
import X.C986103ma;
import X.InterfaceC1024260ceT;
import Y.AConsumerS110S0100000_23;
import Y.AObjectS161S0100000_23;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FamiliarCacheAddSafetyControl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS74S1000000_23;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public abstract class FamiliarFeedStashBaseManager implements InterfaceC1024260ceT, VideoUrlHook, IAccountService.ILoginOrLogoutListener {
    public static final /* synthetic */ KProperty<Object>[] e;
    public FamiliarFeedList a;
    public Aweme b;
    public final C1024200ceN c = new C1024200ceN(LIZLLL(), "familiar_feed_stash", (Function0) AFLambdaS321S0000000_23.get$arr$(555), true);
    public final String[] d;

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean LIZIZ() {
        return VideoUrlHook.CC.$default$isEnableOnRetry(this);
    }

    public int LJIJ() {
        return -1;
    }

    public int LJIJI() {
        return -1;
    }

    public boolean LJJIIJ() {
        return this instanceof FamiliarFeedPreloadManager;
    }

    public boolean LJJIIJZLJL() {
        return this instanceof FamiliarFeedPreloadManager;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "FamiliarFeedStashBaseManager";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    public static boolean LJIL() {
        return StoryExpService.INSTANCE.isNewStoryListEnable();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FamiliarFeedStashBaseManager.class, "newLastStashFeedDataTime", "getNewLastStashFeedDataTime()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        e = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final boolean LJJ() {
        if (!LJI()) {
            return false;
        }
        if (ABManager.getInstance().getBooleanValue(true, "more_familiar_preload_init_opt", 31744, false) && LJIJJLI()) {
            return false;
        }
        return true;
    }

    public FamiliarFeedStashBaseManager() {
        LJIJJ();
        this.d = new String[]{"familiar", "personal"};
    }

    public final void LJIIL() {
        this.a = null;
        this.b = null;
        if (ABManager.getInstance().getBooleanValue(true, "more_familiar_preload_init_update_invalid_time_opt", 31744, false)) {
            this.c.LIZIZ(this, e[0], 0L);
        }
        LJJIIZ("clear stash data and file");
        LJIIIIZZ().LL(AccountProxyService.userService().getCurUserId());
    }

    public final C1025020cfh LJIIZILJ() {
        Fragment fragment;
        Object objLIZIZ = C1025110cfq.LIZIZ();
        if (!(objLIZIZ instanceof FeedFamiliarFragment) || (fragment = (Fragment) objLIZIZ) == null || fragment.getActivity() == null || !C0G0D.LIZLLL(Boolean.valueOf(fragment.isAdded()))) {
            return null;
        }
        return (C1025020cfh) ViewModelProviders.of(fragment).get(C1025020cfh.class);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean isValid() {
        if (!PlayerSettingCenter.getEnableJumpInvalidVideoUrlHook().booleanValue()) {
            return true;
        }
        try {
            String str = C1232350i46.LIZ.LIZJ;
            if (str == null) {
                return true;
            }
            for (String str2 : this.d) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre1.re.fam12", "isval", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public final void LJIIJJI() {
        Integer numValueOf;
        FamiliarFeedList familiarFeedList = this.a;
        if (familiarFeedList != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("after set list size = : ");
            List<FamiliarFeed> items = familiarFeedList.getItems();
            if (items != null) {
                numValueOf = Integer.valueOf(items.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            LJJIIZ(StringBuilderCache.release(sb));
            LJIIIIZZ().LIZLLL(familiarFeedList);
            this.c.LIZIZ(this, e[0], System.currentTimeMillis());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("after set list ids = : ");
            sb2.append(familiarFeedList.LJJLJ());
            LJJIIZ(StringBuilderCache.release(sb2));
        }
    }

    public boolean LJIJJLI() {
        boolean z = false;
        long jLIZ = this.c.LIZ(this, e[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newTime: ");
        sb.append(jLIZ);
        LJJIIZ(StringBuilderCache.release(sb));
        if (jLIZ != 0 && jLIZ != -1 && System.currentTimeMillis() - jLIZ > LJFF()) {
            z = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("data is expired = ");
        sb2.append(z);
        LJJIIZ(StringBuilderCache.release(sb2));
        return z;
    }

    public void LJIJJ() {
        if (LJI()) {
            String strLIZJ = LIZJ();
            if (strLIZJ != null) {
                C1024170ceK.LIZ.getClass();
                C1024250ceS c1024250ceS = C1024170ceK.LIZIZ.get(strLIZJ);
                if (c1024250ceS != null) {
                    c1024250ceS.a = this;
                }
            }
            AccountService.LIZLLL().addLoginOrLogoutListener(this);
        }
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(208), 56));
        }
        if (LJJIIJZLJL()) {
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LJJIII(new AObjectS161S0100000_23(this, 77));
            iUserService.LJFF(C08CP.LIZ(AFLambdaS367S0000000_13.get$arr$(76)), new AObjectS161S0100000_23(this, 78));
            iUserService.LJIJI(C08CP.LIZ(AFLambdaS367S0000000_13.get$arr$(77)), new AObjectS161S0100000_23(this, 79));
            iUserService.LJJIZ(C08CP.LIZ(AFLambdaS367S0000000_13.get$arr$(78)), new AObjectS161S0100000_23(this, 80));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL() {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager.LJIILJJIL():boolean");
    }

    public boolean LJJI(boolean z) {
        FamiliarFeedList familiarFeedList;
        if (!LJI() || (familiarFeedList = this.a) == null || familiarFeedList.isEmpty()) {
            return false;
        }
        LJJIIZ("is valid Feed List");
        return true;
    }

    public final void LJIILIIL(String str) {
        String fromUserId;
        if (str != null && str.length() != 0) {
            FamiliarFeedList familiarFeedList = this.a;
            if (familiarFeedList != null) {
                familiarFeedList.LJLIIL(new ALambdaS74S1000000_23(str, 5));
            }
            Aweme aweme = this.b;
            if (aweme != null) {
                fromUserId = aweme.getFromUserId();
            } else {
                fromUserId = null;
            }
            if (Intrinsics.areEqual(str, fromUserId)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete by uid = ");
                sb.append(str);
                LJJIIZ(StringBuilderCache.release(sb));
                LJJIFFI(this.b);
            }
        }
    }

    public void LJIILL(FamiliarFeedList familiarFeedList) {
        Aweme aweme;
        if (familiarFeedList != null) {
            familiarFeedList.LJLIIL(new ALambdaS907S0100000_23(this, 386));
            List<FamiliarFeed> items = familiarFeedList.getItems();
            if (items != null) {
                for (BaseFlowFeed baseFlowFeed : items) {
                    if (C2253641D2p.LIZIZ.LJJLL(baseFlowFeed.getAweme()) && (aweme = baseFlowFeed.getAweme()) != null) {
                        aweme.setRelationLabel(null);
                    }
                }
            }
        }
    }

    public void LJIILLIIL(FamiliarFeedList familiarFeedList) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set Feed List before filter size = ");
        List<FamiliarFeed> items = familiarFeedList.getItems();
        if (items != null) {
            numValueOf = Integer.valueOf(items.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LJJIIZ(StringBuilderCache.release(sb));
        familiarFeedList.LJLIIL(new ALambdaS907S0100000_23(this, 387));
    }

    public final void LJJIIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getName());
        sb.append(" - ");
        sb.append(LJIIIZ());
        sb.append(" - ");
        sb.append(str);
        C986103ma.LIZ("FamiliarFeedStash", StringBuilderCache.release(sb));
    }

    public final void LJJIJ(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0Jbv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    task.invoke();
                }
            });
        } else {
            task.invoke();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final Output process(VideoUrlHook.Chain chain) {
        String sourceId;
        SimVideoUrlModel urlModel;
        Intrinsics.checkNotNullParameter(chain, "chain");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" * process video play getPreloadType: ");
        sb.append(LJIIIZ());
        sb.append(", aid: ");
        Input input = chain.input();
        if (input != null && (urlModel = input.getUrlModel()) != null) {
            sourceId = urlModel.getSourceId();
        } else {
            sourceId = null;
        }
        sb.append(sourceId);
        LJJIIZ(StringBuilderCache.release(sb));
        return LJJIIZI(chain);
    }

    public final void LJJII(int i) {
        int iLIZ = C1024270ceU.LIZ(LJIIIZ());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "get_data");
        eventMapBuilderNewBuilder.appendParam("cache_type", iLIZ);
        eventMapBuilderNewBuilder.appendParam("get_data_progress", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_preload_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager", "com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager", "mobGetFeedListData$familiar_tab_release", "(I)V", "0");
        LJJIIZ("mobGetFeedListData, type:" + iLIZ + ",data progress " + i);
    }

    public final void LJJIII(int i) {
        int iLIZ = C1024270ceU.LIZ(LJIIIZ());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "set_data");
        eventMapBuilderNewBuilder.appendParam("cache_type", iLIZ);
        eventMapBuilderNewBuilder.appendParam("set_data_progress", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_preload_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager", "com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager", "mobSetFeedListData$familiar_tab_release", "(I)V", "0");
        LJJIIZ("mobSetFeedListData, type:" + iLIZ + ",data progress " + i);
    }

    public final synchronized boolean LJJIJIL(String from) {
        boolean z;
        Aweme aweme;
        FamiliarFeedList familiarFeedList;
        List<FamiliarFeed> items;
        FamiliarFeed familiarFeed;
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.a == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init stash data -- ");
            sb.append(from);
            LJJIIZ(StringBuilderCache.release(sb));
            FamiliarFeedList familiarFeedListLIZ = LJIIIIZZ().LIZ();
            this.a = familiarFeedListLIZ;
            if (familiarFeedListLIZ == null || (items = familiarFeedListLIZ.getItems()) == null || (familiarFeed = (FamiliarFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items)) == null) {
                aweme = null;
            } else {
                aweme = familiarFeed.getAweme();
            }
            this.b = aweme;
            if (LJJIIJ() && (familiarFeedList = this.a) != null) {
                familiarFeedList.LJLIIL(AFLambdaS381S0000000_23.get$arr$(209));
            }
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    @Override // X.InterfaceC1024260ceT
    public FamiliarFeedList LJ(boolean z) {
        boolean z2;
        Aweme aweme;
        List<? extends FamiliarFeed> listSubList;
        int size;
        long jCurrentTimeMillis;
        List<FamiliarFeed> items;
        List<FamiliarFeed> items2;
        BaseFlowFeed baseFlowFeed;
        LJJIIZ(" ***** finally we use this type ***** ");
        FamiliarFeedList familiarFeedList = this.a;
        boolean z3 = true;
        if (familiarFeedList != null && familiarFeedList.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJIILL(this.a);
        FamiliarFeedList familiarFeedList2 = this.a;
        if (familiarFeedList2 == null || !familiarFeedList2.isEmpty()) {
            z3 = false;
        }
        if (z) {
            if (z2) {
                LJJII(3);
            } else if (z3) {
                LJJII(4);
            } else {
                LJJII(0);
            }
        }
        FamiliarFeedList familiarFeedList3 = this.a;
        LogPbBean logPb = null;
        if (familiarFeedList3 != null && (items2 = familiarFeedList3.getItems()) != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items2)) != null) {
            aweme = baseFlowFeed.getAweme();
        } else {
            aweme = null;
        }
        this.b = aweme;
        FamiliarFeedList familiarFeedList4 = new FamiliarFeedList();
        FamiliarFeedList familiarFeedList5 = this.a;
        if (familiarFeedList5 != null) {
            listSubList = familiarFeedList5.getItems();
        } else {
            listSubList = null;
        }
        FamiliarFeedList familiarFeedList6 = this.a;
        if (familiarFeedList6 != null && (items = familiarFeedList6.getItems()) != null) {
            size = items.size();
        } else {
            size = 0;
        }
        int iMin = Math.min(size, LJIJI());
        if (iMin > 0) {
            if (listSubList != null) {
                listSubList = listSubList.subList(0, iMin);
            } else {
                listSubList = null;
            }
        }
        familiarFeedList4.setItems(listSubList);
        FamiliarFeedList familiarFeedList7 = this.a;
        if (familiarFeedList7 != null) {
            jCurrentTimeMillis = familiarFeedList7.LJJZZI();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        familiarFeedList4.LJLILLLLZI(jCurrentTimeMillis);
        FamiliarFeedList familiarFeedList8 = this.a;
        if (familiarFeedList8 != null) {
            logPb = familiarFeedList8.getLogPb();
        }
        familiarFeedList4.setLogPb(logPb);
        LJIIJ(familiarFeedList4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ***** finally return ");
        sb.append(familiarFeedList4.LJJLJ());
        LJJIIZ(StringBuilderCache.release(sb));
        return familiarFeedList4;
    }

    public void LJIIJ(FamiliarFeedList familiarFeedList) {
        VideoControl videoControl;
        Aweme aweme;
        Aweme aweme2;
        StoryGroupStruct storyGroup;
        List<StoryStruct> storyList;
        int iIsFromFamiliarCache;
        int i;
        if (((Boolean) FamiliarCacheAddSafetyControl.LIZ.getValue()).booleanValue()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new FamiliarFeedStashBaseManager$putResponseTimestamp$1(familiarFeedList.getLogPb(), familiarFeedList.getItems(), familiarFeedList.LJJZZI(), null), 2, null);
        }
        List<FamiliarFeed> items = familiarFeedList.getItems();
        if (items != null) {
            for (FamiliarFeed familiarFeed : items) {
                Aweme aweme3 = familiarFeed.getAweme();
                if (aweme3 != null) {
                    int i2 = C1023580cdN.LIZ[LJIIIZ().ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            i = 3;
                            if (i2 != 3) {
                                i = 0;
                            }
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                    aweme3.setFromFamiliarCache(i);
                }
                if (C21629519e6.LJJLIIIJLJLI(familiarFeed.getAweme()) && (aweme = familiarFeed.getAweme()) != null && aweme.isFromFamiliarCache() > 0 && (aweme2 = familiarFeed.getAweme()) != null && (storyGroup = aweme2.getStoryGroup()) != null && (storyList = storyGroup.getStoryList()) != null) {
                    Iterator<T> it = storyList.iterator();
                    while (it.hasNext()) {
                        Aweme story = ((StoryStruct) it.next()).getStory();
                        if (story != null) {
                            Aweme aweme4 = familiarFeed.getAweme();
                            if (aweme4 != null) {
                                iIsFromFamiliarCache = aweme4.isFromFamiliarCache();
                            } else {
                                iIsFromFamiliarCache = 0;
                            }
                            story.setFromFamiliarCache(iIsFromFamiliarCache);
                        }
                    }
                }
                Aweme aweme5 = familiarFeed.getAweme();
                if (aweme5 != null) {
                    aweme5.setPreventDownload(true);
                }
                Aweme aweme6 = familiarFeed.getAweme();
                if (aweme6 != null && (videoControl = aweme6.getVideoControl()) != null) {
                    videoControl.preventDownloadType = 2;
                }
                Aweme aweme7 = familiarFeed.getAweme();
                if (aweme7 != null) {
                    aweme7.setSource(familiarFeed.getSource());
                }
            }
        }
    }

    public final void LJJIFFI(Aweme aweme) {
        int iIntValue;
        String aid;
        String aid2;
        Integer size;
        Integer size2;
        FamiliarFeedList familiarFeedList = this.a;
        int iIntValue2 = 0;
        if (familiarFeedList != null) {
            Integer size3 = familiarFeedList.size();
            if (size3 != null) {
                iIntValue = size3.intValue();
            } else {
                iIntValue = -1;
            }
            FamiliarFeedList familiarFeedList2 = this.a;
            if (familiarFeedList2 != null) {
                familiarFeedList2.LJLIIL(new ALambdaS885S0100000_1(aweme, 165));
                FamiliarFeedList familiarFeedList3 = this.a;
                if (familiarFeedList3 != null && (size2 = familiarFeedList3.size()) != null) {
                    iIntValue2 = size2.intValue();
                }
                String aid3 = null;
                if (iIntValue > iIntValue2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("before size = ");
                    sb.append(iIntValue);
                    sb.append(" , after size = ");
                    FamiliarFeedList familiarFeedList4 = this.a;
                    if (familiarFeedList4 != null) {
                        size = familiarFeedList4.size();
                    } else {
                        size = null;
                    }
                    sb.append(size);
                    LJJIIZ(StringBuilderCache.release(sb));
                    if (familiarFeedList2.isEmpty()) {
                        LJJIIZ("feed list is empty by clear");
                        LJIIL();
                        return;
                    }
                    LJIIIIZZ().LIZLLL(familiarFeedList2);
                }
                Aweme aweme2 = this.b;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (StringExtKt.isNotNullOrEmpty(aid)) {
                    Aweme aweme3 = this.b;
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (aweme != null) {
                        aid3 = aweme.getAid();
                    }
                    if (Intrinsics.areEqual(aid2, aid3)) {
                        LJIILJJIL();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r0) == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.playerkit.videoview.urlselector.Output LJJIIZI(com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook.Chain r7) {
        /*
            r6 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.playerkit.videoview.urlselector.Input r3 = r7.input()
            boolean r0 = r6.LJI()
            if (r0 != 0) goto L19
            java.lang.String r0 = " *** is invalid type ***"
            r6.LJJIIZ(r0)
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r0 = r7.proceed(r3)
            return r0
        L19:
            boolean r1 = X.C175500f8.LIZ
            if (r1 != 0) goto L2d
            boolean r0 = r6.LJIJJLI()
            if (r0 == 0) goto L2d
            java.lang.String r0 = " *** is Data Expired ***"
            r6.LJJIIZ(r0)
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r0 = r7.proceed(r3)
            return r0
        L2d:
            r5 = 0
            if (r1 == 0) goto L83
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L5a
            int r0 = r0.length()
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            if (r0 == 0) goto L81
            java.lang.String r1 = r0.getAid()
        L48:
            if (r3 == 0) goto L7f
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r0 = r3.getUrlModel()
            if (r0 == 0) goto L7f
            java.lang.String r0 = r0.getSourceId()
        L54:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L83
        L5a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " *** item id not match, stashAid:"
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            if (r0 == 0) goto L6b
            java.lang.String r5 = r0.getAid()
        L6b:
            r1.append(r5)
            java.lang.String r0 = "***"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.LJJIIZ(r0)
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r0 = r7.proceed(r3)
            return r0
        L7f:
            r0 = r5
            goto L54
        L81:
            r1 = r5
            goto L48
        L83:
            if (r3 == 0) goto Lfd
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r0 = r3.getUrlModel()
        L89:
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = X.C20055213Sh.LJIILJJIL(r0)
            if (r0 == 0) goto Lff
            java.lang.String r4 = r0.getSourceId()
            if (r4 == 0) goto Lff
            X.0ceX r0 = r6.LJII()
            if (r0 == 0) goto Lfb
            java.lang.String r2 = r0.LIZJ(r4)
        L9f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "localPath: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.LJJIIZ(r0)
            X.0ceX r0 = r6.LJII()
            if (r0 == 0) goto Lc0
            boolean r0 = r0.LIZ(r2)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
        Lc0:
            boolean r0 = X.C0G0D.LIZLLL(r5)
            if (r0 == 0) goto Lff
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " * innerProcess, getPreloadType: "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType r0 = r6.LJIIIZ()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.LJJIIZ(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " ****** hit download preload "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " ******"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.LJJIIZ(r0)
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r0 = new com.ss.android.ugc.playerkit.videoview.urlselector.Output
            r0.<init>(r2, r6, r3)
            return r0
        Lfb:
            r2 = r5
            goto L9f
        Lfd:
            r0 = r5
            goto L89
        Lff:
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r0 = r7.proceed(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager.LJJIIZI(com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook$Chain):com.ss.android.ugc.playerkit.videoview.urlselector.Output");
    }

    public final void LJJIJIIJI(Aweme aweme, String str) {
        if (!LJI() || !LJJIIJ() || TextUtils.equals(str, "homepage_familiar")) {
            return;
        }
        String aid = null;
        if (aweme != null && aweme.getAid() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme read aid = ");
            if (aweme != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            LJJIIZ(StringBuilderCache.release(sb));
            LJJIFFI(aweme);
        }
    }

    public void LJJIJIIJIL(FamiliarFeedList familiarFeedList, int i, int i2) {
        Integer numValueOf;
        Integer numValueOf2;
        long jCurrentTimeMillis;
        if (familiarFeedList == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set feedList size = ");
        List<FamiliarFeed> items = familiarFeedList.getItems();
        List<? extends FamiliarFeed> listTake = null;
        if (items != null) {
            numValueOf = Integer.valueOf(items.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LJJIIZ(StringBuilderCache.release(sb));
        FamiliarFeedList familiarFeedList2 = new FamiliarFeedList();
        familiarFeedList2.setItems(familiarFeedList.getItems());
        boolean zIsEmpty = familiarFeedList2.isEmpty();
        LJIILLIIL(familiarFeedList2);
        boolean zIsEmpty2 = familiarFeedList2.isEmpty();
        if (zIsEmpty) {
            LJJIII(3);
        } else if (zIsEmpty2) {
            LJJIII(4);
        } else {
            LJJIII(0);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("final feedList size = ");
        List<FamiliarFeed> items2 = familiarFeedList2.getItems();
        if (items2 != null) {
            numValueOf2 = Integer.valueOf(items2.size());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        LJJIIZ(StringBuilderCache.release(sb2));
        if ((i2 > 0 || (i2 = LJIJ()) > 0) && !LJIL()) {
            List<FamiliarFeed> items3 = familiarFeedList2.getItems();
            if (items3 != null) {
                listTake = CollectionsKt___CollectionsKt.take(items3, i2);
            }
            familiarFeedList2.setItems(listTake);
        }
        familiarFeedList2.setLogPb(familiarFeedList.getLogPb());
        if (familiarFeedList.LJJLJLI() != 0) {
            jCurrentTimeMillis = familiarFeedList.LJJLJLI();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        familiarFeedList2.LJLILLLLZI(jCurrentTimeMillis);
        if (C410370FwG.LIZ(familiarFeedList2.getItems())) {
            if (i == 1) {
                LJIIL();
                return;
            }
            return;
        }
        this.a = familiarFeedList2;
        boolean zLJIILJJIL = LJIILJJIL();
        LJIIJJI();
        if (zLJIILJJIL) {
            int iLIZ = C1024270ceU.LIZ(LJIIIZ());
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("cache_type", iLIZ);
            eventMapBuilderNewBuilder.appendParam("download_type", "start");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_feed_stash_download", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager", "com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager", "mobDownload", "(Z)V", "0");
            LJJIIZ("stash download start, cache_type = " + iLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (LJI() && z) {
            if (i != 1 && i != 2) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAccountChange type = ");
            sb.append(i);
            LJJIIZ(StringBuilderCache.release(sb));
            LIZ();
        }
    }
}
