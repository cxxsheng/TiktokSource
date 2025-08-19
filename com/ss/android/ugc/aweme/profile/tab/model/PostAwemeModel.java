package com.ss.android.ugc.aweme.profile.tab.model;

import X.AnonymousClass1164;
import X.C0G0D;
import X.C1008460cEz;
import X.C10J3;
import X.C10K4;
import X.C112O;
import X.C1233740i6L;
import X.C1659540tB7;
import X.C19Q8;
import X.C21629519e6;
import X.C220800mR;
import X.C2262431DaA;
import X.C2262461DaD;
import X.C2262471DaE;
import X.C2262581DaP;
import X.C2262601DaR;
import X.C2262921Dax;
import X.C2263111DbG;
import X.C815490Vs8;
import X.InterfaceC1023470cdC;
import X.InterfaceC1023640cdT;
import X.InterfaceC2263301DbZ;
import X.InterfaceC410620Fwf;
import Y.ACallableS131S0200000_38;
import Y.AConsumerS128S0100000_41;
import Y.AOSubscribeS55S1200000_48;
import Y.AOSubscribeS783S0100000_48;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.ProfileUnLoginPostGuide;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.experiment.PreloadPostLocateExp;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.api.PostAwemeRepo;
import com.ss.android.ugc.aweme.profile.tab.api.data.WeakPostAwemeList;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes44.dex */
public final class PostAwemeModel extends AbsPostAwemeModel {
    public C2262581DaP C;
    public int E;
    public Job H;
    public final boolean d;
    public final String e;
    public final String f;
    public final int g;
    public String i;
    public FeedItemList k;
    public FeedItemList l;

    /* renamed from: m, reason: collision with root package name */
    public FeedItemList f11850m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11851t;
    public boolean u;
    public boolean v;
    public boolean w;
    public Pair<String, ? extends FeedItemList> x;
    public boolean y;
    public int z;
    public String h = "";
    public String j = "";
    public final CoroutineScope A = CoroutineScopeKt.MainScope();
    public final PostAwemeRepo B = new PostAwemeRepo();
    public boolean D = true;
    public final Lazy F = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 454));
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 453));
    public final List<InterfaceC410620Fwf> I = new ArrayList();

    @Override // X.C0G80
    public final boolean checkParams(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final int generateListQueryType(Object[] objArr) {
        return 0;
    }

    @Override // X.AbstractC1023460cdB
    public final int getCurrentIndex() {
        return 0;
    }

    @Override // X.AbstractC1023460cdB
    public final int getListCount() {
        return 0;
    }

    @Override // X.C0G80
    public final void handleException(Throwable th) {
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    @Override // X.C0G80
    public final boolean needInterceptHandleData() {
        return false;
    }

    @Override // X.C0G80
    public final void onUnbind() {
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // X.C0G80
    public final void resetLoadingStatus(Message message) {
    }

    @Override // X.AbstractC1023460cdB
    public final void setCount(int i) {
    }

    @Override // X.AbstractC1023460cdB
    public final void setListAdapter(InterfaceC1023470cdC interfaceC1023470cdC) {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final int LJJ() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final int LJJI() {
        return this.s;
    }

    @Override // X.C0G80
    public final Object getData() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJJJ() {
        this.k = this.l;
        this.l = null;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final ProfileUnLoginPostGuide LJJII() {
        FeedItemList feedItemList = this.k;
        if (feedItemList != null) {
            return feedItemList.getUnLoginGuide();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final String LJJIIJ() {
        String hotSoonText;
        FeedItemList feedItemList = this.k;
        if (feedItemList == null || (hotSoonText = feedItemList.getHotSoonText()) == null) {
            return "";
        }
        return hotSoonText;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJJIJIIJIL() {
        FeedItemList feedItemList = this.k;
        if (feedItemList == null || feedItemList.getForwardHasMore() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJJIJIL() {
        FeedItemList feedItemList = this.k;
        if (feedItemList != null) {
            return feedItemList.isLocateItemAvailable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJJIJL() {
        FeedItemList feedItemList = this.k;
        if (feedItemList == null || feedItemList.getHotsoonHasMore() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean LJJJLZIJ() {
        C2262581DaP c2262581DaP = this.C;
        if (c2262581DaP == null || c2262581DaP.LJIIIZ <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        FeedItemList feedItemList = this.k;
        if (feedItemList != null) {
            return feedItemList.getItems();
        }
        return null;
    }

    @Override // X.AbstractC1023460cdB
    public final int getListQueryType() {
        C2262581DaP c2262581DaP = this.C;
        if (c2262581DaP != null) {
            return c2262581DaP.LIZ;
        }
        return 1;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        List<Aweme> items = getItems();
        if (items != null) {
            return items.isEmpty();
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FeedItemList feedItemList = this.k;
        if (feedItemList != null) {
            return feedItemList.isHasMore();
        }
        return false;
    }

    @Override // X.C0G80, X.InterfaceC1351250l9s
    public final boolean isLoading() {
        if (!this.f11851t && !this.u) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIILIIL() {
        int i;
        FeedItemList feedItemList = this.k;
        if (this.d) {
            i = 1000;
        } else {
            i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        C2262431DaA.LJJJJLL(feedItemList, i);
        super.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJJIIZ() {
        this.C = new C2262581DaP(1, "", 0L, 0, 0, null, this.j, false, false, 0, null, null, 4028);
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isNewDataEmpty() {
        boolean zIsForwardHasMore;
        C2262581DaP c2262581DaP = this.C;
        if (c2262581DaP == null || c2262581DaP.LIZ != 2) {
            return false;
        }
        FeedItemList feedItemList = this.f11850m;
        if (feedItemList != null) {
            zIsForwardHasMore = feedItemList.isForwardHasMore();
        } else {
            zIsForwardHasMore = true;
        }
        return !zIsForwardHasMore;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2262601DaR LJJLI() {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel.LJJLI():X.1DaR");
    }

    @Override // X.C0G80
    public final /* bridge */ /* synthetic */ void handleResponse(Object obj) {
    }

    @Override // X.AbstractC1023460cdB
    /* renamed from: LJJJJIZL, reason: merged with bridge method [inline-methods] */
    public final boolean deleteItem(Aweme aweme) {
        return C21629519e6.LIZIZ(getItems(), aweme, this.I);
    }

    @Override // X.C0G80
    public final void addNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        if (interfaceC410620Fwf != null) {
            ((ArrayList) this.I).add(interfaceC410620Fwf);
        }
    }

    @Override // X.C0G80
    public final void clearNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        if (interfaceC410620Fwf != null) {
            ((ArrayList) this.I).remove(interfaceC410620Fwf);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJJIZ(FeedItemList feedItemList) {
        Intrinsics.checkNotNullParameter(feedItemList, "feedItemList");
        Message messageObtainMessage = this.mHandler.obtainMessage(0);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = feedItemList;
        handleMsg(messageObtainMessage);
    }

    public final void LJJLIIIJ(Object obj) {
        Message messageObtainMessage;
        WeakHandler weakHandler = this.mHandler;
        if (weakHandler != null && (messageObtainMessage = weakHandler.obtainMessage(0)) != null) {
            messageObtainMessage.obj = obj;
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItem(Aweme aweme) {
        int size;
        Aweme aweme2 = aweme;
        List<Aweme> items = getItems();
        if (items != null) {
            size = items.size();
        } else {
            size = 0;
        }
        return insertItem(size, aweme2);
    }

    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        FeedItemList feedItemList = this.k;
        if (feedItemList == null) {
            FeedItemList feedItemList2 = new FeedItemList();
            feedItemList2.setItems(list);
            this.k = feedItemList2;
            return;
        }
        feedItemList.setItems(list);
    }

    public final Observable<WeakPostAwemeList> LJJJJLI(String weakItemList) {
        Intrinsics.checkNotNullParameter(weakItemList, "weakItemList");
        PostAwemeRepo postAwemeRepo = this.B;
        Map<String, String> queryMap = new C2262471DaE(LJJLI(), weakItemList, null).LIZ();
        postAwemeRepo.getClass();
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Observable<WeakPostAwemeList> observableSubscribeOn = postAwemeRepo.LIZ.fetchWeakPostList(queryMap).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final Observable<FeedItemList> LJIL(final String str) {
        ((C10J3) C19Q8.LIZ(AppContextManager.INSTANCE.getApplicationContext(), C10J3.class)).LIZ();
        this.C = new C2262581DaP(1, "", 0L, 0, 0, null, this.j, false, false, 0, null, null, 4028);
        return Observable.create(new ObservableOnSubscribe() { // from class: X.1Dak
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<FeedItemList> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                FeedItemList feedItemListLIZIZ = C2262461DaD.LIZ.LIZIZ(str);
                if (feedItemListLIZIZ == null) {
                    feedItemListLIZIZ = new FeedItemList();
                }
                feedItemListLIZIZ.setHasMore(0);
                emitter.onNext(feedItemListLIZIZ);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }

    public final void LJJJJI(FeedItemList feedItemList) {
        String str;
        List<StoryStruct> storyList;
        Aweme story;
        if (this.d) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        List<Aweme> items = feedItemList.getItems();
        if (items != null && !FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ(str)) {
            ArrayList arrayList = new ArrayList();
            int size = items.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                Aweme aweme = items.get(i);
                if (C21629519e6.LJJLIIIJLJLI(aweme)) {
                    StoryGroupStruct storyGroup = aweme.getStoryGroup();
                    if (storyGroup != null && (storyList = storyGroup.getStoryList()) != null) {
                        int size2 = storyList.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            StoryStruct storyStruct = storyList.get(i2);
                            if (storyStruct != null && (story = storyStruct.getStory()) != null) {
                                arrayList.add(story);
                                z = true;
                            }
                        }
                    }
                } else {
                    Intrinsics.checkNotNull(aweme);
                    arrayList.add(aweme);
                }
            }
            if (z) {
                feedItemList.setItems(arrayList);
            }
        }
    }

    public final void LJJJJJL(C2262601DaR c2262601DaR) {
        boolean z = false;
        if (c2262601DaR.LJIILL.booleanValue()) {
            Job job = this.H;
            if (job != null && job.isActive()) {
                z = true;
            }
            if (z) {
                PandaLog.LIZLLL("PostAwemeModel", "last request is active, cancel it");
                Job job2 = this.H;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
            }
            this.H = BuildersKt__Builders_commonKt.launch$default(this.A, null, null, new PostAwemeModel$requestDataUseFlow$1(this, c2262601DaR, null), 3, null);
            return;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS131S0200000_38(c2262601DaR, this, 4), 0);
    }

    public final void LJJJJLL(FeedItemList feedItemList) {
        String imprId;
        if (feedItemList != null && !CollectionUtils.isEmpty(feedItemList.getItems())) {
            Iterator it = C0G0D.LIZIZ(feedItemList.getItems()).iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                Intrinsics.checkNotNull(aweme);
                privacyPermissionService.LJIL(aweme, feedItemList.getExtra());
                if (privacyPermissionService.LIZ(aweme) && !C112O.LIZJ.getDisableProfileFeedCheck()) {
                    it.remove();
                    AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aid:");
                    sb.append(aweme.getAid());
                    sb.append(" logID:");
                    LogPbBean logPb = feedItemList.getLogPb();
                    if (logPb != null) {
                        imprId = logPb.getImprId();
                    } else {
                        imprId = null;
                    }
                    sb.append(imprId);
                    anonymousClass1164.LIZ(StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    @Deprecated(message = "只为兼容老接口，请使用下面重载的方法")
    public final boolean sendRequest(Object... params) {
        Integer num;
        C2262581DaP c2262581DaP;
        Intrinsics.checkNotNullParameter(params, "params");
        int length = params.length;
        if (length != 1) {
            if (length == 2) {
                Object obj = params[0];
                if ((obj instanceof Integer) && (params[1] instanceof String)) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) obj).intValue();
                    Object obj2 = params[1];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    c2262581DaP = new C2262581DaP(iIntValue, (String) obj2, 0L, 0, 0, null, null, false, false, 0, null, null, 4092);
                    LJJLIIIIJ(this, c2262581DaP);
                    return true;
                }
            }
            return false;
        }
        Object obj3 = params[0];
        if ((obj3 instanceof Integer) && (num = (Integer) obj3) != null) {
            c2262581DaP = new C2262581DaP(num.intValue(), null, 0L, 0, 0, null, null, false, false, 0, null, null, 4092);
            LJJLIIIIJ(this, c2262581DaP);
            return true;
        }
        return false;
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.f11851t = false;
        if (this.v) {
            this.v = false;
            return;
        }
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            Iterator it = ((ArrayList) this.I).iterator();
            while (it.hasNext()) {
                InterfaceC410620Fwf interfaceC410620Fwf = (InterfaceC410620Fwf) it.next();
                Object obj2 = msg.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.Exception");
                interfaceC410620Fwf.onFailed((Exception) obj2);
            }
            return;
        }
        if (obj instanceof FeedItemList) {
            if (this.d) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.FeedItemList");
                handleData((FeedItemList) obj);
            } else {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.FeedItemList");
                LJJJJZI((FeedItemList) obj);
            }
            Iterator it2 = ((ArrayList) this.I).iterator();
            while (it2.hasNext()) {
                ((InterfaceC410620Fwf) it2.next()).onSuccess();
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMsg(), 类型不匹配，发生异常，但是API重构使用的kotlin协程，导致异常被catch住，显示网络异常页面，error: ");
        sb.append(msg.obj);
        PandaLog.LIZIZ("PostAwemeModel", StringBuilderCache.release(sb));
        Iterator it3 = ((ArrayList) this.I).iterator();
        while (it3.hasNext()) {
            ((InterfaceC410620Fwf) it3.next()).onFailed(new Exception("未知异常 PostAwemeModel 请求作品列表"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e3  */
    @Override // X.C0G80
    /* renamed from: LJJJJZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(com.ss.android.ugc.aweme.feed.model.FeedItemList r18) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel.handleData(com.ss.android.ugc.aweme.feed.model.FeedItemList):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI(com.ss.android.ugc.aweme.feed.model.FeedItemList r20) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel.LJJJJZI(com.ss.android.ugc.aweme.feed.model.FeedItemList):void");
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIIJJI(Aweme aweme, String str) {
        Observable.create(new AOSubscribeS55S1200000_48(aweme, str, this, 0)).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIILL(Aweme aweme, String str) {
        Observable.create(new AOSubscribeS55S1200000_48(aweme, str, this, 1)).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIIZILJ(String str, Collection collection) {
        if (!((ArrayList) collection).isEmpty()) {
            Observable.create(new AOSubscribeS55S1200000_48(collection, str, this, 5)).subscribeOn(Schedulers.io()).subscribe();
        }
    }

    public final void LJJJJJ(int i, Aweme aweme) {
        String str;
        if (aweme != null) {
            if (this.d) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            PostAwemeRepo postAwemeRepo = this.B;
            C2263111DbG c2263111DbG = new C2263111DbG(new C2262921Dax(str, aweme, i));
            postAwemeRepo.getClass();
            Observable observableObserveOn = Observable.create(new AOSubscribeS783S0100000_48(c2263111DbG, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            observableObserveOn.subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS172S1100000_48(str, aweme, 19), 53), new AConsumerS128S0100000_41((Function1) AFLambdaS383S0000000_25.get$arr$(493), 53));
        }
    }

    @Override // X.AbstractC1023460cdB
    /* renamed from: LJJJLL, reason: merged with bridge method [inline-methods] */
    public final boolean insertItem(int i, Aweme aweme) {
        int size;
        if (aweme == null) {
            return false;
        }
        List items = getItems();
        if (CollectionUtils.isEmpty(items)) {
            items = new ArrayList();
        }
        if (i < 0) {
            return false;
        }
        if (items != null) {
            size = items.size();
        } else {
            size = 0;
        }
        if (i > size) {
            return false;
        }
        if (items != null) {
            items.add(i, aweme);
            if (items != null && items.size() == 1) {
                setItems(items);
            }
        }
        Iterator it = ((ArrayList) this.I).iterator();
        while (it.hasNext()) {
            InterfaceC410620Fwf interfaceC410620Fwf = (InterfaceC410620Fwf) it.next();
            if (interfaceC410620Fwf instanceof InterfaceC2263301DbZ) {
                ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemInserted(items, i);
            }
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItemList(List<Aweme> list, int i) {
        int size;
        if (list == null) {
            return false;
        }
        List items = getItems();
        if (CollectionUtils.isEmpty(items)) {
            items = new ArrayList();
        }
        if (i < 0) {
            return false;
        }
        if (items != null) {
            size = items.size();
        } else {
            size = 0;
        }
        if (i > size) {
            return false;
        }
        if (items != null) {
            items.addAll(i, list);
            if (items != null && items.size() == 1) {
                setItems(items);
            }
        }
        Iterator it = ((ArrayList) this.I).iterator();
        while (it.hasNext()) {
            InterfaceC410620Fwf interfaceC410620Fwf = (InterfaceC410620Fwf) it.next();
            if (interfaceC410620Fwf instanceof InterfaceC2263301DbZ) {
                ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemInserted(items, i);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIZI(com.ss.android.ugc.aweme.feed.model.Aweme r13, boolean r14) {
        /*
            r12 = this;
            java.lang.String r0 = r13.getAid()
            r4 = 0
            if (r0 != 0) goto L8
            return r4
        L8:
            java.util.List r3 = r12.getItems()
            if (r3 != 0) goto L16
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r12.setItems(r3)
        L16:
            int r7 = r3.size()
            r11 = -1
            r6 = 0
        L1c:
            r5 = 1
            if (r6 >= r7) goto L7d
            java.lang.Object r8 = r3.get(r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = (com.ss.android.ugc.aweme.feed.model.Aweme) r8
            boolean r0 = r8.isTop()
            if (r0 != 0) goto L5b
            long r9 = r13.getCreateTime()
            long r1 = r8.getCreateTime()
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 < 0) goto L5b
            boolean r0 = X.C21629519e6.LJIILLIIL(r8)
            if (r0 != 0) goto L5b
            java.lang.String r10 = r8.getAid()
            com.ss.ugc.aweme.CFGroupStruct r0 = r8.cfGroup
            if (r0 == 0) goto L7b
            int r9 = r0.total
        L47:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto L5d
            if (r10 == 0) goto L5d
            java.lang.String r2 = "story_"
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r10, r2, r4, r1, r0)
            if (r0 != r5) goto L5d
            if (r9 <= 0) goto L5d
        L5b:
            int r11 = r6 + 1
        L5d:
            java.lang.String r1 = r13.getAid()
            java.lang.String r0 = r8.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L77
            boolean r0 = r13.isStory()
            if (r0 == 0) goto L78
            boolean r0 = X.C1659540tB7.LIZJ(r8, r13)
            if (r0 == 0) goto L78
        L77:
            return r4
        L78:
            int r6 = r6 + 1
            goto L1c
        L7b:
            r9 = 0
            goto L47
        L7d:
            if (r11 < 0) goto L80
            r4 = r11
        L80:
            r3.add(r4, r13)
            java.util.List<X.0Fwf> r0 = r12.I
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L8b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r1 = r2.next()
            X.0Fwf r1 = (X.InterfaceC410620Fwf) r1
            boolean r0 = r1 instanceof X.InterfaceC2263301DbZ
            if (r0 == 0) goto L8b
            X.0cdT r1 = (X.InterfaceC1023640cdT) r1
            r1.onItemInserted(r3, r4)
            goto L8b
        La1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel.LJJIIZI(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):boolean");
    }

    public final void LJJJJ(FeedItemList feedItemList, String str) {
        synchronized (this) {
            File fileLIZ = C2262461DaD.LIZ(str);
            if (fileLIZ == null) {
                return;
            }
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileLIZ));
                try {
                    outputStreamWriter.write(GsonProvider.CC.get().getGson().toJson(feedItemList));
                    PandaLog.LIZLLL("PostAwemeModel", "cachePostList() old way success");
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.mo.pos15", "capoli", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cachePostList() old way oom error, e: ");
                    sb.append(e.getMessage());
                    PandaLog.LIZIZ("PostAwemeModel", StringBuilderCache.release(sb));
                    FileWriter fileWriter = new FileWriter(fileLIZ);
                    GsonProvider.CC.get().getGson().toJson(feedItemList, fileWriter);
                    fileWriter.flush();
                    fileWriter.close();
                    PandaLog.LIZLLL("PostAwemeModel", "cachePostList() old oom write success");
                }
                outputStreamWriter.close();
                PandaLog.LIZLLL("PostAwemeModel", "cachePostList() old way write success, save cache key");
                C2262461DaD.LJII(feedItemList);
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab.mo.pos15", "capoli", "java/io/IOException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cachePostList() old way, io exception: ");
                sb2.append(e2.getMessage());
                PandaLog.LIZIZ("PostAwemeModel", StringBuilderCache.release(sb2));
            }
        }
    }

    public static void LJJLIIIIJ(PostAwemeModel postAwemeModel, C2262581DaP params) {
        Integer numValueOf;
        Integer numValueOf2;
        String first;
        Pair<String, ? extends FeedItemList> pair;
        FeedItemList second;
        long maxCursor;
        String first2;
        postAwemeModel.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        postAwemeModel.C = params;
        if (postAwemeModel.f11851t && params.LIZ == Integer.MAX_VALUE) {
            postAwemeModel.v = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post awememodel sendrequest queryType:");
        C2262581DaP c2262581DaP = postAwemeModel.C;
        if (c2262581DaP != null) {
            numValueOf = Integer.valueOf(c2262581DaP.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.d("Net_Diag", StringBuilderCache.release(sb));
        C2262581DaP c2262581DaP2 = postAwemeModel.C;
        if (c2262581DaP2 != null && (numValueOf2 = Integer.valueOf(c2262581DaP2.LIZ)) != null) {
            if (numValueOf2.intValue() == 1) {
                postAwemeModel.f11851t = true;
                FeedItemList feedItemList = postAwemeModel.k;
                if (feedItemList != null) {
                    feedItemList.setInvalidItemCount(0);
                }
                postAwemeModel.z = 0;
                postAwemeModel.n = 0;
                postAwemeModel.LJJJJJL(postAwemeModel.LJJLI());
                return;
            }
            if (numValueOf2.intValue() == 4) {
                postAwemeModel.f11851t = true;
                postAwemeModel.n++;
                postAwemeModel.LJJJJJL(postAwemeModel.LJJLI());
                return;
            }
            if (numValueOf2.intValue() == 2) {
                postAwemeModel.f11851t = true;
                postAwemeModel.LJJJJJL(postAwemeModel.LJJLI());
                return;
            }
            if (numValueOf2.intValue() != Integer.MAX_VALUE) {
                return;
            }
            if (postAwemeModel.x == null) {
                PreloadPostLocateExp.LIZIZ("没有缓存数据");
            } else if (params.LJIIIIZZ) {
                PreloadPostLocateExp.LIZIZ("是预加载，直接走网路请求");
            } else {
                String str = params.LIZIZ;
                if (StringExtKt.isNotNullOrEmpty(str) && (pair = postAwemeModel.x) != null && Intrinsics.areEqual(str, pair.getFirst())) {
                    postAwemeModel.w = true;
                    Pair<String, ? extends FeedItemList> pair2 = postAwemeModel.x;
                    if (pair2 != null && (second = pair2.getSecond()) != null) {
                        FeedItemList feedItemList2 = postAwemeModel.k;
                        if (feedItemList2 != null) {
                            maxCursor = feedItemList2.getMaxCursor();
                        } else {
                            maxCursor = -1;
                        }
                        if (maxCursor <= second.getMinCursor()) {
                            PreloadPostLocateExp.LIZIZ("缓存好的数据可以和现有的数据进行拼接");
                            second.setLocateFrom(0);
                        }
                        postAwemeModel.LJJJJZI(second);
                        Iterator it = ((ArrayList) postAwemeModel.I).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC410620Fwf) it.next()).onSuccess();
                        }
                    }
                    PreloadPostLocateExp.LIZIZ("使用预加载缓存好的数据，直接跳转");
                    return;
                }
                Lazy lazy = PreloadPostLocateExp.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("不能使用缓存 目标aid=");
                sb2.append(str);
                sb2.append(" 缓存的aid=");
                Pair<String, ? extends FeedItemList> pair3 = postAwemeModel.x;
                if (pair3 != null) {
                    first = pair3.getFirst();
                } else {
                    first = null;
                }
                sb2.append(first);
                PreloadPostLocateExp.LIZIZ(StringBuilderCache.release(sb2));
            }
            if (params.LJIIIIZZ && StringExtKt.isNotNullOrEmpty(params.LIZIZ)) {
                String str2 = params.LIZIZ;
                Pair<String, ? extends FeedItemList> pair4 = postAwemeModel.x;
                if (pair4 != null) {
                    first2 = pair4.getFirst();
                } else {
                    first2 = null;
                }
                if (Intrinsics.areEqual(str2, first2)) {
                    PreloadPostLocateExp.LIZIZ("已经有过预加载了，不用再预加载了");
                    return;
                }
            }
            postAwemeModel.y = !params.LJIIIIZZ;
            postAwemeModel.u = true;
            BuildersKt__Builders_commonKt.launch$default(postAwemeModel.A, null, null, new PostAwemeModel$sendLocateRequest$1(postAwemeModel, params, null), 3, null);
        }
    }

    public final Observable LJJJJL(JsonObject collectionItemListId, String itemListId) {
        String strRelease;
        int i;
        Intrinsics.checkNotNullParameter(itemListId, "itemListId");
        Intrinsics.checkNotNullParameter(collectionItemListId, "collectionItemListId");
        PostAwemeRepo postAwemeRepo = this.B;
        C2262601DaR requestParam = LJJLI();
        postAwemeRepo.getClass();
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        HashMap map = new HashMap();
        map.put("cursor", String.valueOf(requestParam.LIZLLL));
        if (!C220800mR.LIZ) {
            map.put("sec_user_id", requestParam.LIZJ);
        }
        if (TextUtils.isEmpty(requestParam.LIZJ)) {
            map.put("user_id", requestParam.LIZIZ);
        } else {
            map.put("sec_user_id", requestParam.LIZJ);
        }
        map.put("count", String.valueOf(requestParam.LJ));
        map.put("publish_video_strategy_type", String.valueOf(C815490Vs8.LIZ()));
        map.put("source", "0");
        int[] iArrLIZ = C10K4.LIZ(101);
        int[] iArrLIZ2 = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
        String strRelease2 = "";
        if (iArrLIZ == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iArrLIZ[0]);
            sb.append('_');
            sb.append(iArrLIZ[1]);
            strRelease = StringBuilderCache.release(sb);
        }
        map.put("user_avatar_shrink", strRelease);
        if (iArrLIZ2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iArrLIZ2[0]);
            sb2.append('_');
            sb2.append(iArrLIZ2[1]);
            strRelease2 = StringBuilderCache.release(sb2);
        }
        map.put("video_cover_shrink", strRelease2);
        int i2 = requestParam.LJIILJJIL;
        if (i2 != 0) {
            map.put("filter_type", String.valueOf(i2));
        }
        map.put("show_live_replay_strategy", String.valueOf(C1233740i6L.LIZ()));
        map.put("is_order_flow", String.valueOf(FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL()));
        if (Intrinsics.areEqual("general_search", requestParam.LJIIIZ)) {
            i = 3;
        } else if (Intrinsics.areEqual("following", requestParam.LJIIIZ)) {
            i = 6;
        } else {
            i = 2;
        }
        map.put("page_from", String.valueOf(i));
        map.put("location_permission", String.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
        map.put("familiar_collects", String.valueOf(0));
        String str = requestParam.LJI;
        if (str != null) {
            map.put("locate_item_id", str);
            if (requestParam.LJIIIIZZ) {
                map.put("locate_query", "true");
            }
        }
        long j = requestParam.LJIIJ;
        if (j >= 0) {
            map.put("forward_anchor_cursor", String.valueOf(j));
        }
        long j2 = requestParam.LJIIJJI;
        if (j2 >= 0) {
            map.put("forward_end_cursor", String.valueOf(j2));
        }
        long j3 = requestParam.LJII;
        if (j3 >= 0) {
            map.put("locate_item_cursor", String.valueOf(j3));
        }
        map.put("post_serial_strategy", "0");
        map.put("item_list_id", itemListId);
        map.put("collection_item_list_id", FormatExtensionKtKt.toJSONString(collectionItemListId));
        if (requestParam.LJIILJJIL == 0) {
            map.put("need_unread_notice_info", ProfileManager.VERSION);
        }
        Observable<WeakPostAwemeList> observableSubscribeOn = postAwemeRepo.LIZ.fetchWeakPostList(map).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJIJJ(Aweme aweme, Aweme aweme2, String str) {
        List<Aweme> items = getItems();
        int total = 0;
        if (items == null || items.isEmpty() || aweme == null) {
            return false;
        }
        List<Aweme> items2 = getItems();
        Intrinsics.checkNotNull(items2);
        int size = items2.size();
        for (int i = 0; i < size; i++) {
            List<Aweme> items3 = getItems();
            Intrinsics.checkNotNull(items3);
            Aweme aweme3 = items3.get(i);
            if (TextUtils.equals(aweme3.getAid(), aweme.getAid())) {
                break;
            }
            if (TextUtils.equals(aweme3.getAid(), str) || C1659540tB7.LIZJ(aweme3, aweme)) {
                String aid = aweme3.getAid();
                List<Aweme> items4 = getItems();
                Integer numValueOf = null;
                if (items4 == null) {
                    return false;
                }
                int size2 = items4.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Aweme aweme4 = items4.get(i2);
                    if (TextUtils.equals(aweme4.getAid(), aid) || C1659540tB7.LIZJ(aweme4, aweme)) {
                        StoryGroupStruct storyGroup = aweme4.getStoryGroup();
                        if (storyGroup != null) {
                            total = storyGroup.getTotal();
                        }
                        if (total < 2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" wrappedAwemeId ");
                            sb.append(aweme4.getAid());
                            sb.append(" deleteItem: ");
                            sb.append(aweme.getAid());
                            StringBuilderCache.release(sb);
                            deleteItem(aweme4);
                            return true;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" wrappedAwemeId: ");
                        sb2.append(aweme4.getAid());
                        sb2.append(" total: ");
                        StoryGroupStruct storyGroup2 = aweme4.getStoryGroup();
                        if (storyGroup2 != null) {
                            numValueOf = Integer.valueOf(storyGroup2.getTotal());
                        }
                        sb2.append(numValueOf);
                        sb2.append(" deleteItem: ");
                        sb2.append(aweme.getAid());
                        StringBuilderCache.release(sb2);
                        C1659540tB7.LIZIZ(aweme4, aweme, aweme2);
                        Iterator it = ((ArrayList) this.I).iterator();
                        while (it.hasNext()) {
                            InterfaceC410620Fwf interfaceC410620Fwf = (InterfaceC410620Fwf) it.next();
                            if (interfaceC410620Fwf instanceof InterfaceC2263301DbZ) {
                                ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemChanged(i2);
                            }
                        }
                        return true;
                    }
                }
                return false;
            }
        }
        return deleteItem(aweme);
    }

    public PostAwemeModel(boolean z, String str, String str2, int i) {
        this.d = z;
        this.e = str;
        this.f = str2;
        this.g = i;
    }
}
