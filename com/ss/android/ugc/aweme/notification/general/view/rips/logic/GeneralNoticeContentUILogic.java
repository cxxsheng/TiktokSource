package com.ss.android.ugc.aweme.notification.general.view.rips.logic;

import X.AnonymousClass1562;
import X.C03GT;
import X.C0IR7;
import X.C0URK;
import X.C1449705fA;
import X.C1471205id;
import X.C1482305kQ;
import X.C158S;
import X.C158U;
import X.C15A3;
import X.C15A7;
import X.C15AD;
import X.C15AF;
import X.C15AN;
import X.C1866710yZG;
import X.C1867490yaW;
import X.C1867580yaf;
import X.C20460614v3;
import X.C2047507tO;
import X.C205075156g;
import X.C205137158q;
import X.C205154159h;
import X.C2132508Gy;
import X.C389880FAh;
import X.C389890FAi;
import X.C504840JkF;
import X.C960890b0G;
import X.C961030b0U;
import X.InterfaceC389900FAj;
import X.InterfaceC525700Kcn;
import Y.AConsumerS128S0100000_41;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.NoticePreferenceSwitch;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeListDisturbShowSetting;
import com.ss.android.ugc.aweme.notification.general.utils.StorageUtils;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTopBusinessApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTopBusinessLogicApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListLogicApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.state.LoadingState;
import com.ss.android.ugc.aweme.notification.general.viewmodel.GeneralNotificationViewModel;
import com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeConfigStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFoldStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubscribeStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS140S0101000_41;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes37.dex */
public final class GeneralNoticeContentUILogic extends NestedRipsLogic<C15AF> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final int COUNT;
    public final int UNREAD_BUBBLE_MAX_COUNT;
    public boolean canShowTopFoldList;
    public List<NoticeConfigStruct> configList;
    public Disposable fetchTask;
    public List<NoticeFoldStruct> foldList;
    public boolean folded;
    public C15AD generalNoticeParams;
    public final ReadOnlyProperty iGeneralNoticeTopBusinessApi$delegate;
    public final ReadOnlyProperty iGeneralNoticeTopBusinessLogicApi$delegate;
    public final ReadOnlyProperty iGeneralNoticeTypeListLogicApi$delegate;
    public UrlModel imageUrl;
    public NoticeResponse mData;
    public final ReadOnlyProperty mGeneralNoticeTypeListApi$delegate;
    public boolean mIsLoading;
    public boolean mIsNewDataEmpty;
    public int mListQueryType;
    public long mMaxTime;
    public long mMinTime;
    public int mNoticeGroup;
    public boolean needCache;
    public InterfaceC389900FAj onSubscribeChangeObserver;
    public boolean pinned;
    public Runnable stayDurationTask;
    public final SparseArray<NoticeSubscribeStruct> subscribeArray;
    public C2047507tO updateNoticeId;

    public final boolean canShowTopFoldList() {
        return this.canShowTopFoldList;
    }

    public final boolean getFolded() {
        return this.folded;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final boolean getMIsNewDataEmpty() {
        return this.mIsNewDataEmpty;
    }

    public final int getMListQueryType() {
        return this.mListQueryType;
    }

    public final SparseArray<NoticeSubscribeStruct> getSubscribeArray() {
        return this.subscribeArray;
    }

    public final int getUNREAD_BUBBLE_MAX_COUNT() {
        return this.UNREAD_BUBBLE_MAX_COUNT;
    }

    private final IGeneralNoticeTopBusinessApi getIGeneralNoticeTopBusinessApi() {
        return (IGeneralNoticeTopBusinessApi) this.iGeneralNoticeTopBusinessApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final IGeneralNoticeTopBusinessLogicApi getIGeneralNoticeTopBusinessLogicApi() {
        return (IGeneralNoticeTopBusinessLogicApi) this.iGeneralNoticeTopBusinessLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final IGeneralNoticeTypeListLogicApi getIGeneralNoticeTypeListLogicApi() {
        return (IGeneralNoticeTypeListLogicApi) this.iGeneralNoticeTypeListLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final List<BaseNotice> getItems() {
        NoticeResponse noticeResponse = this.mData;
        if (noticeResponse == null) {
            return null;
        }
        return noticeResponse.getItems();
    }

    public final IGeneralNoticeTypeListApi getMGeneralNoticeTypeListApi() {
        return (IGeneralNoticeTypeListApi) this.mGeneralNoticeTypeListApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final List<NoticeFoldStruct> getTopFoldList() {
        List<NoticeFoldStruct> list = this.foldList;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final boolean isHasMore() {
        NoticeResponse noticeResponse = this.mData;
        if (noticeResponse != null) {
            return noticeResponse.isHasMore();
        }
        return false;
    }

    public final boolean isLoadingMore() {
        if (this.mIsLoading && this.mListQueryType == 4) {
            return true;
        }
        return false;
    }

    public final boolean canShowTopFold() {
        List<NoticeFoldStruct> list;
        if (this.canShowTopFoldList && (list = this.foldList) != null) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void cancelPreTask() {
        this.mIsLoading = false;
        Disposable disposable = this.fetchTask;
        if (disposable != null) {
            Intrinsics.checkNotNull(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.fetchTask;
                Intrinsics.checkNotNull(disposable2);
                disposable2.dispose();
                this.fetchTask = null;
            }
        }
    }

    private final void initLiveData() {
        GeneralNotificationViewModel generalNotificationViewModelLIZ;
        LiveData liveData;
        Object obj = null;
        Object obj2 = getInjectionAware().get(Context.class, null);
        if (obj2 instanceof FragmentActivity) {
            obj = obj2;
        }
        Context context = (Context) obj;
        if (context != null && (generalNotificationViewModelLIZ = C1471205id.LIZ((FragmentActivity) context)) != null && (liveData = (LiveData) generalNotificationViewModelLIZ.a.getValue()) != null) {
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
            Intrinsics.checkNotNull(lifecycleOwner);
            liveData.observe(lifecycleOwner, new C03GT(new ALambdaS925S0100000_41(this, 84)));
        }
    }

    private final void saveLogPb() {
        List<BaseNotice> arrayList;
        LogPbBean logPbBean;
        NoticeResponse noticeResponse = this.mData;
        if (noticeResponse != null && noticeResponse.items != null) {
            if (noticeResponse == null || (arrayList = noticeResponse.items) == null) {
                arrayList = new ArrayList();
            }
            for (BaseNotice baseNotice : arrayList) {
                NoticeResponse noticeResponse2 = this.mData;
                if (noticeResponse2 != null) {
                    logPbBean = noticeResponse2.logPbBean;
                } else {
                    logPbBean = null;
                }
                baseNotice.logPbBean = logPbBean;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0FAj, X.15AE] */
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        initLiveData();
        EventBusWrapper.register(this);
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(457), 47));
        }
        if (C205154159h.LIZIZ(this.generalNoticeParams.LIZIZ)) {
            ?? r1 = new InterfaceC389900FAj() { // from class: X.15AE
                @Override // X.InterfaceC389900FAj
                public final void LIZ(C389880FAh info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    this.LIZ.flushData(info);
                }
            };
            this.onSubscribeChangeObserver = r1;
            PlatformAbility.LIZIZ.getAwemeMain().S0(r1);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GeneralNoticeContentUILogic.class, "iGeneralNoticeTypeListLogicApi", "getIGeneralNoticeTypeListLogicApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeTypeListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GeneralNoticeContentUILogic.class, "iGeneralNoticeTopBusinessLogicApi", "getIGeneralNoticeTopBusinessLogicApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeTopBusinessLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GeneralNoticeContentUILogic.class, "iGeneralNoticeTopBusinessApi", "getIGeneralNoticeTopBusinessApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeTopBusinessApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GeneralNoticeContentUILogic.class, "mGeneralNoticeTypeListApi", "getMGeneralNoticeTypeListApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeTypeListApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        LoadingState loadingState;
        boolean z;
        super.onDestroy();
        InterfaceC389900FAj interfaceC389900FAj = this.onSubscribeChangeObserver;
        if (interfaceC389900FAj != null) {
            PlatformAbility.LIZIZ.getAwemeMain().H0(interfaceC389900FAj);
        }
        EventBusWrapper.unregister(this);
        C15AF c15af = (C15AF) getState();
        List<BaseNotice> list = null;
        if (c15af != null) {
            loadingState = c15af.a;
        } else {
            loadingState = null;
        }
        if (loadingState != LoadingState.ShowLoadError && getIGeneralNoticeTopBusinessApi().getCurrentAdapterPosition() == 0) {
            z = true;
        } else {
            z = false;
        }
        NoticeSessionProcessor noticeSessionProcessor = C20460614v3.a;
        NoticeResponse noticeResponse = this.mData;
        if (noticeResponse != null) {
            list = noticeResponse.items;
        }
        C15AD c15ad = this.generalNoticeParams;
        C20460614v3.LIZLLL(list, c15ad.LIZ, z, c15ad.LJIIL);
        cancelPreTask();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        Object storageItem;
        Observable<C2132508Gy> observableError;
        super.onResume();
        C2047507tO c2047507tO = this.updateNoticeId;
        if (c2047507tO != null) {
            try {
                observableError = C158S.b.updateNotice(GsonUtil.toJson(Arrays.asList(c2047507tO)), this.generalNoticeParams.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.api.not4", "updateNotice", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                observableError = Observable.error(e);
            }
            observableError.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS888S0100000_4(this, 610), 47), new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(458), 47));
        }
        this.updateNoticeId = null;
        Lazy lazy = StorageUtils.LIZ;
        if (StorageUtils.LIZ() instanceof InterfaceC525700Kcn) {
            INativeStorage iNativeStorageLIZ = StorageUtils.LIZ();
            Intrinsics.checkNotNull(iNativeStorageLIZ, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.storage.utils.IBizNativeStorage");
            storageItem = ((InterfaceC525700Kcn) iNativeStorageLIZ).LIZ("aweme_notice", "should_refresh_on_resume", "x.getStorageItem", null);
        } else {
            storageItem = StorageUtils.LIZ().getStorageItem("should_refresh_on_resume", "x.getStorageItem", null);
        }
        if (!(storageItem instanceof Boolean)) {
            storageItem = null;
        }
        if (Intrinsics.areEqual(storageItem, Boolean.TRUE)) {
            StorageUtils.LIZIZ(Boolean.FALSE);
            onRefresh(-1);
        }
        Runnable runnable = this.stayDurationTask;
        if (runnable != null) {
            runnable.run();
        }
        this.stayDurationTask = null;
    }

    public final void setMIsNewDataEmpty(boolean z) {
        this.mIsNewDataEmpty = z;
    }

    public final void setMListQueryType(int i) {
        this.mListQueryType = i;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPinnedStatusChanged(C0IR7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = true;
        if (event.LIZIZ != 1) {
            z = false;
        }
        this.pinned = z;
    }

    public final void jump(final Map<String, String> eventParams) {
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Runnable runnable = this.stayDurationTask;
        if (runnable != null) {
            runnable.run();
            this.stayDurationTask = null;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.stayDurationTask = new Runnable() { // from class: X.01yZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Map<String, String> map = eventParams;
                map.put("duration", String.valueOf(jCurrentTimeMillis2));
                C1866710yZG.LJFF("official_business_message_stay_time", map);
            }
        };
    }

    public final void deleteItemByNid(String str) {
        List<BaseNotice> items;
        NoticeResponse noticeResponse;
        List<BaseNotice> items2;
        NoticeResponse noticeResponse2 = this.mData;
        if (noticeResponse2 != null && (items = noticeResponse2.getItems()) != null) {
            int size = items.size();
            for (int i = 0; i < size; i++) {
                BaseNotice baseNotice = items.get(i);
                if (baseNotice.getNid() != null && Intrinsics.areEqual(baseNotice.getNid(), str)) {
                    if (i != -1 && (noticeResponse = this.mData) != null && (items2 = noticeResponse.getItems()) != null) {
                        items2.remove(i);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConfigChanged(C1449705fA event) {
        Object obj;
        Intrinsics.checkNotNullParameter(event, "event");
        List<NoticeConfigStruct> list = this.configList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt__StringsJVMKt.equals$default(((NoticeConfigStruct) next).getKey(), event.LIZ, false, 2, null)) {
                    obj = next;
                    break;
                }
            }
            NoticeConfigStruct noticeConfigStruct = (NoticeConfigStruct) obj;
            if (noticeConfigStruct != null) {
                noticeConfigStruct.LIZLLL(event.LIZIZ);
            }
        }
    }

    @Subscribe
    public final void onEvent(C1482305kQ event) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ && (fragmentActivity = this.generalNoticeParams.LJIILJJIL) != null && !fragmentActivity.isFinishing()) {
            onRefresh(-1);
            AnonymousClass1562.LIZ.LJFF();
            this.foldList = event.LIZIZ;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGroupDisturbChanged(C960890b0G event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateGroupDisturbForItem(event);
        setState(AFLambdaS399S0000000_41.get$arr$(66));
        C15AD c15ad = this.generalNoticeParams;
        if (c15ad.LIZ == event.LIZ) {
            c15ad.LJIIIZ = event.LIZIZ;
            setState(new ALambdaS925S0100000_41(this, 85));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralNoticeContentUILogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.generalNoticeParams = (C15AD) getInjectionAware().get(C15AD.class, null);
        this.COUNT = 20;
        this.UNREAD_BUBBLE_MAX_COUNT = 99;
        this.mListQueryType = -1;
        this.subscribeArray = new SparseArray<>();
        this.needCache = true;
        this.iGeneralNoticeTypeListLogicApi$delegate = getInjectionAware().LJI(this, IGeneralNoticeTypeListLogicApi.class, null);
        this.iGeneralNoticeTopBusinessLogicApi$delegate = getInjectionAware().LJI(this, IGeneralNoticeTopBusinessLogicApi.class, null);
        this.iGeneralNoticeTopBusinessApi$delegate = getInjectionAware().LJIIIZ(this, IGeneralNoticeTopBusinessApi.class, null);
        this.mGeneralNoticeTypeListApi$delegate = getInjectionAware().LJIIIZ(this, IGeneralNoticeTypeListApi.class, null);
    }

    private final void updateGroupDisturbForItem(C960890b0G c960890b0G) {
        NoticeResponse noticeResponse;
        List<BaseNotice> items;
        String strLIZ;
        C205137158q generalNoticeStruct;
        C961030b0U c961030b0ULJFF;
        C961030b0U c961030b0ULJFF2;
        IMModuleTag iMModuleTag = IMModuleTag.GENERAL_NOTICE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeContentUILogic updateGroupDisturbForItem group=");
        sb.append(c960890b0G.LIZ);
        sb.append(", doNotDisturb=");
        sb.append(c960890b0G.LIZIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (((Boolean) GeneralNoticeListDisturbShowSetting.LIZ.getValue()).booleanValue() && (noticeResponse = this.mData) != null && (items = noticeResponse.getItems()) != null) {
            for (BaseNotice baseNotice : items) {
                String strValueOf = String.valueOf(c960890b0G.LIZ);
                C205137158q generalNoticeStruct2 = baseNotice.getGeneralNoticeStruct();
                if (generalNoticeStruct2 != null && (c961030b0ULJFF2 = generalNoticeStruct2.LJFF()) != null) {
                    strLIZ = c961030b0ULJFF2.LIZ();
                } else {
                    strLIZ = null;
                }
                if (Intrinsics.areEqual(strValueOf, strLIZ) && (generalNoticeStruct = baseNotice.getGeneralNoticeStruct()) != null && (c961030b0ULJFF = generalNoticeStruct.LJFF()) != null) {
                    c961030b0ULJFF.LIZJ(c960890b0G.LIZIZ ? 1 : 0);
                }
            }
        }
    }

    public final void mobSeedingFeedback(BaseNotice notice) {
        String strLJIILIIL;
        Intrinsics.checkNotNullParameter(notice, "notice");
        C205137158q generalNoticeStruct = notice.getGeneralNoticeStruct();
        if (generalNoticeStruct != null && (strLJIILIIL = generalNoticeStruct.LJIILIIL()) != null) {
            try {
                Uri uri = Uri.parse(strLJIILIIL);
                if (uri != null && uri.getQueryParameter("recommend_collect_feedback") != null) {
                    C1866710yZG.LJFF("show_poi_collection_notice", MapsKt__MapsKt.mapOf(TuplesKt.to("author_id", notice.getUserId()), TuplesKt.to("group_id", uri.getLastPathSegment())));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.v.ri.log1.gen19", "msee1fee", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    public final void flushData(C389880FAh c389880FAh) {
        List<BaseNotice> items;
        C15A7 c15a7LJIIJ;
        C15A3 c15a3LIZIZ;
        String strLIZ;
        C205137158q generalNoticeStruct;
        C15A7 c15a7LJIIJ2;
        C15A3 c15a3LIZJ;
        C15A7 c15a7LJIIJ3;
        C15A3 c15a3LIZJ2;
        setState(AFLambdaS399S0000000_41.get$arr$(62));
        NoticeResponse noticeResponse = this.mData;
        if (noticeResponse != null && (items = noticeResponse.getItems()) != null) {
            for (BaseNotice baseNotice : items) {
                C205137158q generalNoticeStruct2 = baseNotice.getGeneralNoticeStruct();
                if (generalNoticeStruct2 != null && (c15a7LJIIJ = generalNoticeStruct2.LJIIJ()) != null && (c15a3LIZIZ = c15a7LJIIJ.LIZIZ()) != null && Intrinsics.areEqual(c15a3LIZIZ.LIZ(), c389880FAh.LIZ)) {
                    Boolean bool = c389880FAh.LIZJ;
                    if (bool != null) {
                        c15a3LIZIZ.LJFF(bool.booleanValue());
                    }
                    Boolean bool2 = c389880FAh.LIZIZ;
                    if (bool2 != null) {
                        boolean zBooleanValue = bool2.booleanValue();
                        c15a3LIZIZ.LJI(!zBooleanValue);
                        NoticeSubscribeStruct noticeSubscribeStruct = this.subscribeArray.get(baseNotice.getType());
                        if (noticeSubscribeStruct != null) {
                            noticeSubscribeStruct.LIZJ(!zBooleanValue ? 1 : 0);
                        }
                    }
                    C205137158q generalNoticeStruct3 = baseNotice.getGeneralNoticeStruct();
                    if (generalNoticeStruct3 != null && (c15a7LJIIJ3 = generalNoticeStruct3.LJIIJ()) != null && (c15a3LIZJ2 = c15a7LJIIJ3.LIZJ()) != null) {
                        strLIZ = c15a3LIZJ2.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    List<C389890FAi> list = c389880FAh.LIZLLL;
                    if (list != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (Intrinsics.areEqual(((C389890FAi) obj).LIZJ, PlatformAbility.LIZIZ.getAwemeMain().N0())) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((C389890FAi) it.next()).LIZ, strLIZ) && (generalNoticeStruct = baseNotice.getGeneralNoticeStruct()) != null && (c15a7LJIIJ2 = generalNoticeStruct.LJIIJ()) != null && (c15a3LIZJ = c15a7LJIIJ2.LIZJ()) != null) {
                                c15a3LIZJ.LJI(!r2.LIZLLL);
                            }
                        }
                    }
                }
            }
        }
        setState(new ALambdaS925S0100000_41(this, 81));
    }

    public final void onRefresh(int i) {
        boolean z;
        Integer businessTabId;
        List<BaseNotice> items;
        setState(AFLambdaS399S0000000_41.get$arr$(67));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getNetwork().LJIIJJI(this.generalNoticeParams.LJIILJJIL)) {
            C1867490yaW c1867490yaW = C1867580yaf.LIZIZ;
            if (c1867490yaW.LIZ > 0 && c1867490yaW.LIZJ == 0) {
                c1867490yaW.LIZJ = System.currentTimeMillis();
            }
            NoticeResponse noticeResponse = this.mData;
            int iIntValue = 0;
            if (noticeResponse != null && (items = noticeResponse.getItems()) != null && items.isEmpty()) {
                setState(AFLambdaS399S0000000_41.get$arr$(68));
            }
            if (this.mIsLoading) {
                cancelPreTask();
            }
            Object[] objArr = new Object[8];
            objArr[0] = 1;
            objArr[1] = Integer.valueOf(this.generalNoticeParams.LIZ);
            objArr[2] = 0;
            if (this.generalNoticeParams.LIZJ > 1000) {
                z = true;
            } else {
                z = false;
            }
            objArr[3] = Boolean.valueOf(z);
            objArr[4] = Integer.valueOf(i);
            objArr[5] = this.generalNoticeParams.LJIIJJI;
            IGeneralNoticeTopBusinessLogicApi iGeneralNoticeTopBusinessLogicApi = getIGeneralNoticeTopBusinessLogicApi();
            if (iGeneralNoticeTopBusinessLogicApi != null && (businessTabId = iGeneralNoticeTopBusinessLogicApi.getBusinessTabId()) != null) {
                iIntValue = businessTabId.intValue();
            }
            objArr[6] = Integer.valueOf(iIntValue);
            String str = this.generalNoticeParams.LJIIL;
            if (str == null) {
                str = "";
            }
            objArr[7] = str;
            refreshList(objArr);
            platformAbility.getSocialNotice().LJJLJ(this.generalNoticeParams.LIZ, 1);
            return;
        }
        setState(AFLambdaS399S0000000_41.get$arr$(69));
    }

    public final void refreshList(Object... params) {
        String str;
        int iIntValue;
        String str2;
        RenamedLruCache<Integer, C0URK> renamedLruCache;
        C0URK c0urk;
        Intrinsics.checkNotNullParameter(params, "params");
        this.mListQueryType = 1;
        Object obj = params[3];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = params[4];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) obj2).intValue();
        if (zBooleanValue) {
            ConcurrentHashMap<Integer, Long> concurrentHashMap = C205075156g.LIZ;
            if (NoticePreferenceSwitch.LIZ() && (c0urk = (renamedLruCache = C205075156g.LIZJ).get(Integer.valueOf(iIntValue2))) != null) {
                c0urk.LIZIZ = SystemClock.elapsedRealtime();
                renamedLruCache.put(Integer.valueOf(iIntValue2), c0urk);
            }
        }
        this.mMaxTime = 0L;
        this.mMinTime = 0L;
        if (params.length > 5) {
            try {
                Object obj3 = params[5];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                str = (String) obj3;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.v.ri.log1.gen19", "refli", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            str = null;
        }
        if (params.length > 6) {
            try {
                Object obj4 = params[6];
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                iIntValue = ((Integer) obj4).intValue();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.no.gen.v.ri.log1.gen19", "refli", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            iIntValue = 0;
        }
        if (params.length > 6 && (params[6] instanceof String)) {
            Object obj5 = params[7];
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
            str2 = (String) obj5;
        } else {
            str2 = "";
        }
        long j = this.mMaxTime;
        long j2 = this.mMinTime;
        Object obj6 = params[1];
        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue3 = ((Integer) obj6).intValue();
        Object obj7 = params[2];
        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Int");
        fetchNotice(j, j2, iIntValue3, ((Integer) obj7).intValue(), zBooleanValue, iIntValue2, str, 1, iIntValue, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse r11) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeContentUILogic.handleData(com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscriptionChanged(C504840JkF event) {
        List<BaseNotice> items;
        String strLIZ;
        C15A3 c15a3LIZJ;
        boolean z;
        C15A3 c15a3LIZJ2;
        String strLIZ2;
        boolean z2;
        C15A3 c15a3LIZIZ;
        C15A7 c15a7LJIIJ;
        Intrinsics.checkNotNullParameter(event, "event");
        IMModuleTag iMModuleTag = IMModuleTag.GENERAL_NOTICE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeContentUILogic onSubscriptionChanged type=");
        sb.append(event.LIZ);
        sb.append(", subType=");
        sb.append(event.LIZIZ);
        sb.append(", unsubscribe=");
        sb.append(event.LIZJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        setState(AFLambdaS399S0000000_41.get$arr$(70));
        NoticeResponse noticeResponse = this.mData;
        if (noticeResponse != null && (items = noticeResponse.getItems()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                C205137158q generalNoticeStruct = ((BaseNotice) it.next()).getGeneralNoticeStruct();
                if (generalNoticeStruct != null) {
                    c15a7LJIIJ = generalNoticeStruct.LJIIJ();
                } else {
                    c15a7LJIIJ = null;
                }
                arrayList.add(c15a7LJIIJ);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C15A7 c15a7 = (C15A7) it2.next();
                if (StringExtKt.isNotNullOrEmpty(event.LIZIZ)) {
                    if (c15a7 != null && (c15a3LIZJ2 = c15a7.LIZJ()) != null) {
                        strLIZ = c15a3LIZJ2.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    if (Intrinsics.areEqual(strLIZ, event.LIZIZ) && c15a7 != null && (c15a3LIZJ = c15a7.LIZJ()) != null) {
                        if (event.LIZJ == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c15a3LIZJ.LJI(z);
                    }
                } else {
                    if (c15a7 != null && (c15a3LIZIZ = c15a7.LIZIZ()) != null) {
                        strLIZ2 = c15a3LIZIZ.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("notice_");
                    sb2.append(event.LIZ);
                    if (Intrinsics.areEqual(strLIZ2, StringBuilderCache.release(sb2))) {
                        C15A3 c15a3LIZIZ2 = c15a7.LIZIZ();
                        if (event.LIZJ == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c15a3LIZIZ2.LJI(z2);
                    }
                }
            }
        }
        String str = event.LIZIZ;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            NoticeSubscribeStruct noticeSubscribeStruct = this.subscribeArray.get(event.LIZ);
            if (noticeSubscribeStruct == null && !C158U.LIZ) {
                CrashlyticsWrapper.log(5, "notice", "onSubscriptionChanged null");
            }
            noticeSubscribeStruct.LIZJ(event.LIZJ);
        }
        setState(AFLambdaS399S0000000_41.get$arr$(71));
    }

    private final void updateVcdInfo(final int i, final String str) {
        setState(new Function1<C15AF, C15AF>() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeContentUILogic.updateVcdInfo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C15AF invoke(C15AF c15af) {
                C15AF setState = c15af;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return C15AF.LIZ(setState, null, null, null, null, null, false, null, new C15AN(Integer.valueOf(i), str), NitaOptAB.OPEN_ALL);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void hookResponse(com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse r7, int r8) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeContentUILogic.hookResponse(com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse, int):void");
    }

    public final void loadMoreList(int i, int i2, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        setState(AFLambdaS399S0000000_41.get$arr$(65));
        this.mListQueryType = 4;
        fetchNotice(this.mMaxTime, this.mMinTime, i, i2, scene);
    }

    private final void fetchNotice(long j, long j2, int i, int i2, String str) {
        fetchNotice(j, j2, i, 0, false, -1, "", 4, i2, str);
    }

    private final void fetchNotice(final long j, final long j2, final int i, final int i2, final boolean z, final int i3, final String str, final int i4, final int i5, final String str2) {
        Disposable disposable = this.fetchTask;
        if (disposable != null) {
            Intrinsics.checkNotNull(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.fetchTask;
                Intrinsics.checkNotNull(disposable2);
                disposable2.dispose();
            }
        }
        this.mNoticeGroup = i;
        final boolean z2 = this.needCache;
        this.needCache = false;
        this.fetchTask = Observable.create(new ObservableOnSubscribe() { // from class: X.159d
            /* JADX WARN: Removed duplicated region for block: B:46:0x014a  */
            @Override // io.reactivex.ObservableOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.ObservableEmitter<com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse> r55) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
                /*
                    Method dump skipped, instructions count: 438
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C205150159d.subscribe(io.reactivex.ObservableEmitter):void");
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 80), 47), new AConsumerS128S0100000_41((Function1) new ALambdaS140S0101000_41(this, i, 0), 47));
    }
}
