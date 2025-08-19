package com.ss.android.ugc.aweme.im.sdk.detail.operators;

import X.C0G0D;
import X.C0LMX;
import X.C0LRC;
import X.C0M32;
import X.C0Z31;
import X.C1731730v3Y;
import X.C18EK;
import X.C193900i6;
import X.C21629519e6;
import X.C2264421DdN;
import X.C2264431DdO;
import X.C2264441DdP;
import X.InterfaceC1351250l9s;
import X.InterfaceC1351280l9v;
import X.InterfaceC1351320l9z;
import X.InterfaceC1731670v3S;
import X.InterfaceC2264641Ddj;
import Y.ACallableS416S0100000_29;
import Y.AContinuationS313S0200000_29;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView;
import com.ss.android.ugc.aweme.detail.presenter.IMBatchDetailModel;
import com.ss.android.ugc.aweme.experiment.DetailChatDataProtectSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.experiment.ImDiggShareBugFixSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ImFeedReplaceSetting;
import com.ss.android.ugc.aweme.im.service.service.ExtDetailChatOperator;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ExtDetailChatOperatorImpl implements InterfaceC1351250l9s, InterfaceC1351280l9v, InterfaceC1351320l9z, IBatchDetailView, InterfaceC1731670v3S, C0LMX, ExtDetailChatOperator {
    public static final C2264431DdO Companion = new Object() { // from class: X.1DdO
    };
    public final Lazy batchModel$delegate;
    public final Lazy batchPresenter$delegate;
    public InterfaceC2264641Ddj callback;
    public final Aweme currentAweme;
    public int currentPosition;
    public final Lazy data$delegate;
    public volatile boolean isEmptyRequestLoading;
    public boolean isFirstTimeRequest;
    public final boolean isFromChatRoomPlaying;
    public volatile boolean isParsingBatchDetailResult;
    public boolean isPreLoad;
    public volatile boolean isProviderLoading;
    public boolean isReversed;
    public long lastDeleteTime;
    public int lastQueryType;
    public boolean mHasMore;
    public C2264421DdN onCallIMResponse;
    public final IIMAwemeIdProvider provider;

    @Override // X.InterfaceC1351280l9v
    public void bindPreLoadView(C0Z31 c0z31) {
    }

    @Override // X.InterfaceC1351250l9s
    public /* bridge */ /* synthetic */ boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public /* bridge */ /* synthetic */ boolean cannotLoadMore() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void deleteItem(Object obj) {
        IBatchDetailView.CC.$default$deleteItem(this, obj);
    }

    @Override // X.InterfaceC1351250l9s
    public /* bridge */ /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void deleteItemWithSearchPosition(Object obj) {
        IBatchDetailView.CC.$default$deleteItemWithSearchPosition(this, obj);
    }

    @Override // X.InterfaceC1351250l9s
    public int getPageType(int i) {
        return 7000;
    }

    @Override // X.InterfaceC1351250l9s
    public /* bridge */ /* synthetic */ boolean inOriginState() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public /* bridge */ /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public /* bridge */ /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public /* bridge */ /* synthetic */ void onBatchDetailLoading() {
        IBatchDetailView.CC.$default$onBatchDetailLoading(this);
    }

    @Override // X.InterfaceC1351320l9z
    public /* bridge */ /* synthetic */ boolean shouldSetRefreshListener() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ExtDetailChatOperator
    public boolean hasMore() {
        return this.mHasMore;
    }

    private final String getOriginType() {
        this.provider.LJIIIIZZ();
        return "chat";
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ExtDetailChatOperator
    public Long getCurrentShowIndex() {
        return this.provider.getCurrentShowIndex();
    }

    @Override // X.InterfaceC1351250l9s
    public Object getViewModel() {
        return getBatchModel();
    }

    private final IMBatchDetailModel getBatchModel() {
        return (IMBatchDetailModel) this.batchModel$delegate.getValue();
    }

    private final C2264441DdP getBatchPresenter() {
        return (C2264441DdP) this.batchPresenter$delegate.getValue();
    }

    private final Aweme getStoryPicAweme() {
        Aweme aweme = new Aweme();
        aweme.setAwemeType(6000);
        aweme.setFakeResponse(true);
        return aweme;
    }

    public final List<Aweme> getData() {
        return (List) this.data$delegate.getValue();
    }

    @Override // X.InterfaceC1351250l9s
    public boolean isDataEmpty() {
        return getData().isEmpty();
    }

    @Override // X.C0LMX
    public List<Aweme> getAwemeList() {
        if (!getData().isEmpty()) {
            return getData();
        }
        return null;
    }

    private final Aweme getFakeAweme() {
        Aweme aweme = new Aweme();
        AwemeStatus awemeStatus = new AwemeStatus();
        aweme.setCanPlay(false);
        awemeStatus.setDelete(true);
        aweme.setStatus(awemeStatus);
        User user = new User();
        user.setAdFake(false);
        aweme.setAuthor(user);
        aweme.setFakeResponse(true);
        return aweme;
    }

    @Override // X.InterfaceC1351250l9s
    public boolean isLoading() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLoading: ");
        if (!this.isProviderLoading && !getBatchPresenter().isLoading() && !this.isParsingBatchDetailResult) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (!this.isProviderLoading && !getBatchPresenter().isLoading() && !this.isParsingBatchDetailResult && !this.isEmptyRequestLoading) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public void unInit() {
        this.callback = null;
        getData().clear();
        getBatchPresenter().unBindView();
        getBatchPresenter().unBindModel();
        this.provider.unregister();
        IIMAwemeIdProvider iMAwemeIdProvider = this.provider;
        Intrinsics.checkNotNullParameter(iMAwemeIdProvider, "iMAwemeIdProvider");
        if (Intrinsics.areEqual(C0M32.LIZ, iMAwemeIdProvider)) {
            C0M32.LIZ = null;
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC1351280l9v
    public void setPreLoad(boolean z) {
        this.isPreLoad = z;
    }

    private final boolean isCloseMomentWrappedAweme(Aweme aweme) {
        CFGroupStruct cFGroupStruct;
        if (aweme != null && (cFGroupStruct = aweme.cfGroup) != null && cFGroupStruct.cfList != null) {
            return true;
        }
        return false;
    }

    private final String getMsgIndex(int i) {
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(getData(), i);
        if (aweme != null) {
            if (C21629519e6.LJJLIIIJLJLI(aweme)) {
                return aweme.getRepostGroupId();
            }
            return aweme.getAid();
        }
        return null;
    }

    @Override // X.InterfaceC1351250l9s
    public void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        this.callback = detailFragmentPanel;
        getBatchPresenter().LJJ(this);
        getBatchPresenter().bindModel(getBatchModel());
        this.provider.LJ(this);
    }

    @Override // X.InterfaceC1351250l9s
    public boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.isFromChatRoomPlaying && this.currentAweme != null) {
            this.isFirstTimeRequest = true;
        }
        EventBusWrapper.register(this);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ExtDetailChatOperator
    public void setCurrentAwemePosition(int i) {
        long jLongValue;
        this.currentPosition = i;
        String msgIndex = getMsgIndex(i);
        if (msgIndex == null) {
            return;
        }
        IIMAwemeIdProvider iIMAwemeIdProvider = this.provider;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(msgIndex);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        iIMAwemeIdProvider.LIZIZ(jLongValue);
    }

    private final void dumpAwemelistForDebug(List<? extends Aweme> list) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = (Aweme) obj;
            if (!aweme.isFakeResponse() && aweme.getAid() != null) {
                aweme.getDesc();
            }
            i = i2;
        }
    }

    private final String getSelectedCoId(List<C1731730v3Y> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (C1731730v3Y c1731730v3Y : list) {
            String str = c1731730v3Y.LJFF;
            if (str != null && str.length() > 0) {
                jSONObject.put(c1731730v3Y.LIZ, new JSONArray().put(str));
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.InterfaceC1731670v3S
    public void onIMRefreshResult(C2264421DdN response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIMRefreshResult response: ");
        sb.append(response);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        parseBasicIMResult(response);
        if (response.LIZ.isEmpty()) {
            getData().clear();
            InterfaceC2264641Ddj interfaceC2264641Ddj = this.callback;
            if (interfaceC2264641Ddj != null) {
                interfaceC2264641Ddj.onRefreshResult(getData(), response.LIZLLL);
                return;
            }
            return;
        }
        requestAweme(response.LIZ);
    }

    private final long getIMQueryCursor(boolean z) {
        Object objLast;
        Long lValueOf;
        long jLJII = -1;
        if (getData().isEmpty()) {
            return -1L;
        }
        if (z) {
            objLast = CollectionsKt___CollectionsKt.first((List<? extends Object>) getData());
        } else {
            objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) getData());
        }
        try {
            String aid = ((Aweme) objLast).getAid();
            if (aid != null) {
                lValueOf = Long.valueOf(Long.parseLong(aid));
            } else {
                lValueOf = null;
            }
            jLJII = C0G0D.LJII(lValueOf);
            return jLJII;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.ope6.ext17", "gimqcur", "java/lang/Exception", ProfileManager.VERSION);
            return jLJII;
        }
    }

    private final List<Aweme> mergeWithCachedAwemes(List<Aweme> list) {
        List<Aweme> list2;
        List<Aweme> list3;
        List<Aweme> list4;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        C2264421DdN c2264421DdN = this.onCallIMResponse;
        if (c2264421DdN != null) {
            list2 = c2264421DdN.LIZIZ;
        } else {
            list2 = null;
        }
        Intrinsics.checkNotNull(list2);
        if (size != list2.size()) {
            return arrayList;
        }
        int i = 0;
        while (true) {
            C2264421DdN c2264421DdN2 = this.onCallIMResponse;
            if (c2264421DdN2 != null) {
                list3 = c2264421DdN2.LIZIZ;
            } else {
                list3 = null;
            }
            Intrinsics.checkNotNull(list3);
            if (i >= list3.size() || i >= list.size()) {
                break;
            }
            if (!list.get(i).isFakeResponse()) {
                arrayList.add(list.get(i));
            } else {
                C2264421DdN c2264421DdN3 = this.onCallIMResponse;
                if (c2264421DdN3 != null) {
                    list4 = c2264421DdN3.LIZIZ;
                } else {
                    list4 = null;
                }
                Intrinsics.checkNotNull(list4);
                Aweme aweme = list4.get(i);
                if (!aweme.isFakeResponse()) {
                    arrayList.add(aweme);
                } else {
                    Aweme fakeAweme = getFakeAweme();
                    fakeAweme.setAid(aweme.getAid());
                    arrayList.add(fakeAweme);
                }
            }
            i++;
        }
        return arrayList;
    }

    private final void parseBasicIMResult(C2264421DdN c2264421DdN) {
        if (this.isReversed) {
            List<C1731730v3Y> listReversed = CollectionsKt___CollectionsKt.reversed(c2264421DdN.LIZ);
            Intrinsics.checkNotNullParameter(listReversed, "<set-?>");
            c2264421DdN.LIZ = listReversed;
            List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.reversed(c2264421DdN.LIZIZ));
            Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
            c2264421DdN.LIZIZ = mutableList;
            List<C1731730v3Y> listReversed2 = CollectionsKt___CollectionsKt.reversed(c2264421DdN.LIZJ);
            Intrinsics.checkNotNullParameter(listReversed2, "<set-?>");
            c2264421DdN.LIZJ = listReversed2;
            Set<Integer> set = c2264421DdN.LJ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((c2264421DdN.LIZ.size() - 1) - ((Number) it.next()).intValue()));
            }
            Set<Integer> set2 = CollectionsKt___CollectionsKt.toSet(arrayList);
            Intrinsics.checkNotNullParameter(set2, "<set-?>");
            c2264421DdN.LJ = set2;
        }
        this.onCallIMResponse = c2264421DdN;
        this.isProviderLoading = false;
    }

    @Override // X.InterfaceC1351250l9s
    public boolean deleteItem(String aid) {
        Aweme forwardItem;
        String aid2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.provider.deleteItem(aid);
        int size = getData().size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (C21629519e6.LJJLIIIJLJLI(getData().get(i))) {
                forwardItem = getData().get(i);
            } else {
                forwardItem = getData().get(i).getForwardItem();
            }
            if (forwardItem != null) {
                aid2 = forwardItem.getAid();
            } else {
                aid2 = null;
            }
            if (TextUtils.equals(aid2, aid)) {
                if (i >= 0) {
                    getData().remove(i);
                    this.lastDeleteTime = System.currentTimeMillis();
                    InterfaceC2264641Ddj interfaceC2264641Ddj = this.callback;
                    if (interfaceC2264641Ddj != null) {
                        interfaceC2264641Ddj.onItemDeleted(i);
                        return true;
                    }
                    return true;
                }
            } else {
                i++;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0031, code lost:
    
        if (r1 == 2054) goto L8;
     */
    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBatchDetailFailed(java.lang.Exception r6) {
        /*
            r5 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onBatchDetailFailed: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
            r4 = 1
            r5.isParsingBatchDetailResult = r4
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.base.api.exceptions.ApiException
            r3 = 0
            if (r0 == 0) goto L37
            r2 = r6
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r2 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r2
            int r1 = r2.getErrorCode()
            r0 = 2053(0x805, float:2.877E-42)
            if (r1 == r0) goto L33
            int r1 = r2.getErrorCode()
            X.0LMi r0 = com.ss.android.ugc.aweme.im.service.service.ExtDetailChatOperator.Companion
            r0.getClass()
            r0 = 2054(0x806, float:2.878E-42)
            if (r1 != r0) goto L37
        L33:
            r5.onBatchDetailSuccess(r3, r3)
            return
        L37:
            boolean r1 = r5.isPreLoad
            r5.onCallIMResponse = r3
            X.1Ddj r0 = r5.callback
            if (r0 == 0) goto L42
            r0.Sn(r1)
        L42:
            r2 = 0
            r5.isPreLoad = r2
            if (r1 != 0) goto L58
            int r1 = r5.lastQueryType
            if (r1 == r4) goto L63
            r0 = 2
            if (r1 == r0) goto L5b
            r0 = 4
            if (r1 != r0) goto L58
            X.1Ddj r0 = r5.callback
            if (r0 == 0) goto L58
            r0.showLoadMoreError(r6)
        L58:
            r5.isParsingBatchDetailResult = r2
            return
        L5b:
            X.1Ddj r0 = r5.callback
            if (r0 == 0) goto L58
            r0.showLoadLatestError(r6)
            goto L58
        L63:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = "视频不见了"
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            X.1Ddj r0 = r5.callback
            if (r0 == 0) goto L58
            r0.showLoadError(r6)
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.detail.operators.ExtDetailChatOperatorImpl.onBatchDetailFailed(java.lang.Exception):void");
    }

    @Override // X.InterfaceC1731670v3S
    public void onIMLoadNewerResult(C2264421DdN response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIMLoadNewerResult response: ");
        sb.append(response);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        parseBasicIMResult(response);
        if (response.LIZ.isEmpty()) {
            CrashlyticsWrapper.log("onIMLoadNewerResult cached nothing");
            InterfaceC2264641Ddj interfaceC2264641Ddj = this.callback;
            if (interfaceC2264641Ddj != null) {
                interfaceC2264641Ddj.Sn(this.isPreLoad);
            }
            this.isPreLoad = false;
            if (this.isReversed) {
                InterfaceC2264641Ddj interfaceC2264641Ddj2 = this.callback;
                if (interfaceC2264641Ddj2 != null) {
                    interfaceC2264641Ddj2.onLoadLatestResult(getData(), response.LIZLLL);
                    return;
                }
                return;
            }
            InterfaceC2264641Ddj interfaceC2264641Ddj3 = this.callback;
            if (interfaceC2264641Ddj3 == null) {
                return;
            }
            interfaceC2264641Ddj3.onLoadMoreResult(getData(), response.LIZLLL);
            return;
        }
        IIMAwemeIdProvider.IMAwemeFrom iMAwemeFrom = response.LJFF;
        if (iMAwemeFrom == IIMAwemeIdProvider.IMAwemeFrom.MESSAGE) {
            CrashlyticsWrapper.log("onIMLoadNewerResult cached nothing");
            requestAweme(response.LIZJ);
        } else {
            if (iMAwemeFrom != IIMAwemeIdProvider.IMAwemeFrom.FEED) {
                return;
            }
            CrashlyticsWrapper.log("onIMLoadNewerResult from feed  cached all");
            notifyLoadFeedResult(response.LIZIZ, response.LIZLLL);
            this.onCallIMResponse = null;
        }
    }

    @Override // X.InterfaceC1731670v3S
    public void onIMLoadOlderResult(C2264421DdN response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIMLoadOlderResult response: ");
        sb.append(response);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        parseBasicIMResult(response);
        if (response.LIZ.isEmpty()) {
            CrashlyticsWrapper.log("onIMLoadOlderResult: nothing");
            InterfaceC2264641Ddj interfaceC2264641Ddj = this.callback;
            if (interfaceC2264641Ddj != null) {
                interfaceC2264641Ddj.Sn(this.isPreLoad);
            }
            this.isPreLoad = false;
            if (this.isReversed) {
                InterfaceC2264641Ddj interfaceC2264641Ddj2 = this.callback;
                if (interfaceC2264641Ddj2 != null) {
                    interfaceC2264641Ddj2.onLoadMoreResult(getData(), response.LIZLLL);
                    return;
                }
                return;
            }
            InterfaceC2264641Ddj interfaceC2264641Ddj3 = this.callback;
            if (interfaceC2264641Ddj3 == null) {
                return;
            }
            interfaceC2264641Ddj3.onLoadLatestResult(getData(), response.LIZLLL);
            return;
        }
        IIMAwemeIdProvider.IMAwemeFrom iMAwemeFrom = response.LJFF;
        if (iMAwemeFrom == IIMAwemeIdProvider.IMAwemeFrom.MESSAGE) {
            CrashlyticsWrapper.log("onIMLoadOlderResult: cached partial");
            requestAweme(response.LIZJ);
        } else {
            if (iMAwemeFrom != IIMAwemeIdProvider.IMAwemeFrom.FEED) {
                return;
            }
            CrashlyticsWrapper.log("onIMLoadOlderResult from feed cached all");
            notifyLoadFeedResult(response.LIZIZ, response.LIZLLL);
            this.onCallIMResponse = null;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onIMMessageRecalled(C0LRC event) {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        String strValueOf = String.valueOf(event.LIZIZ);
        Long currentShowIndex = this.provider.getCurrentShowIndex();
        if (currentShowIndex != null) {
            string = currentShowIndex.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, strValueOf)) {
            return;
        }
        this.provider.deleteItem(strValueOf);
        Iterator<Aweme> it = getData().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().getAid(), strValueOf)) {
                if (i >= 0) {
                    getData().remove(i);
                    this.lastDeleteTime = System.currentTimeMillis();
                    InterfaceC2264641Ddj interfaceC2264641Ddj = this.callback;
                    if (interfaceC2264641Ddj != null) {
                        interfaceC2264641Ddj.onItemDeleted(i);
                        return;
                    }
                    return;
                }
                return;
            }
            i++;
        }
    }

    private final C18EK buildRequestParam(List<C1731730v3Y> list) {
        String str;
        if (list.isEmpty()) {
            return new C18EK(0);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1731730v3Y c1731730v3Y = (C1731730v3Y) obj;
            if (!c1731730v3Y.LIZJ && !linkedHashSet.contains(c1731730v3Y.LIZ)) {
                linkedHashSet.add(c1731730v3Y.LIZ);
                if (c1731730v3Y.LJIIIIZZ) {
                    arrayList3.add(c1731730v3Y.LIZ);
                } else {
                    arrayList.add(c1731730v3Y.LIZ);
                }
                String str2 = c1731730v3Y.LJ;
                if (str2 != null && str2.length() != 0) {
                    str = c1731730v3Y.LJ;
                    if (str == null) {
                        str = "";
                    }
                } else {
                    str = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                arrayList2.add(str);
            }
            i = i2;
        }
        if (linkedHashSet.isEmpty()) {
            return new C18EK(0);
        }
        return new C18EK(arrayList, arrayList2, arrayList3);
    }

    private final void requestAweme(List<C1731730v3Y> list) throws JSONException {
        C18EK c18ekBuildRequestParam = buildRequestParam(list);
        if (!(!c18ekBuildRequestParam.LIZ.isEmpty()) && !(!c18ekBuildRequestParam.LIZJ.isEmpty())) {
            this.isEmptyRequestLoading = true;
            Task.call(new ACallableS416S0100000_29(this, 2), Task.UI_THREAD_EXECUTOR);
            return;
        }
        String selectedCoId = getSelectedCoId(list);
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(c18ekBuildRequestParam.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(c18ekBuildRequestParam.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
        String strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(c18ekBuildRequestParam.LIZJ, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
        C2264441DdP batchPresenter = getBatchPresenter();
        Boolean bool = Boolean.FALSE;
        batchPresenter.sendRequest(strJoinToString$default, "", getOriginType(), bool, bool, strJoinToString$default2, selectedCoId, strJoinToString$default3);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5 A[PHI: r0
      0x00a5: PHI (r0v24 java.lang.Integer) = (r0v19 java.lang.Integer), (r0v28 java.lang.Integer) binds: [B:39:0x00a3, B:26:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateAwemeInMem(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r9) {
        /*
            r8 = this;
            if (r9 == 0) goto Lea
            java.util.Iterator r7 = r9.iterator()
        L6:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lea
            java.lang.Object r3 = r7.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            boolean r0 = r3.isFakeResponse()
            if (r0 == 0) goto Ld9
            X.0IRD r0 = X.C0IRJ.LIZ
            boolean r0 = X.C0IRJ.LIZIZ
            if (r0 == 0) goto Lae
            boolean r0 = r3.isForwardAweme()
            if (r0 == 0) goto Ld6
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r3.getForwardItem()
            if (r5 == 0) goto Lae
        L2a:
            com.ss.android.ugc.aweme.detail.presenter.IMBatchDetailModel r0 = r8.getBatchModel()
            java.lang.Object r0 = r0.getData()
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r0 = (com.ss.android.ugc.aweme.detail.model.BatchDetailList) r0
            r6 = 0
            if (r0 == 0) goto L66
            java.util.List r0 = r0.getFilterList()
            if (r0 == 0) goto L66
            java.util.Iterator r4 = r0.iterator()
        L41:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Ld4
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.ss.android.ugc.aweme.detail.model.FilterList r0 = (com.ss.android.ugc.aweme.detail.model.FilterList) r0
            java.lang.String r1 = r0.getAwemeId()
            java.lang.String r0 = r5.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L41
        L5c:
            com.ss.android.ugc.aweme.detail.model.FilterList r2 = (com.ss.android.ugc.aweme.detail.model.FilterList) r2
            if (r2 == 0) goto L66
            java.lang.Integer r0 = r2.getReason()
            if (r0 != 0) goto La5
        L66:
            com.ss.android.ugc.aweme.detail.presenter.IMBatchDetailModel r0 = r8.getBatchModel()
            java.lang.Object r0 = r0.getData()
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r0 = (com.ss.android.ugc.aweme.detail.model.BatchDetailList) r0
            if (r0 == 0) goto Lae
            java.util.List r0 = r0.getVerificationFilterList()
            if (r0 == 0) goto Lae
            java.util.Iterator r4 = r0.iterator()
        L7c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Ld2
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.ss.android.ugc.aweme.detail.model.VerificationFilter r0 = (com.ss.android.ugc.aweme.detail.model.VerificationFilter) r0
            java.lang.String r1 = r0.LIZ()
            java.lang.String r0 = r5.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7c
        L97:
            com.ss.android.ugc.aweme.detail.model.VerificationFilter r2 = (com.ss.android.ugc.aweme.detail.model.VerificationFilter) r2
            if (r2 == 0) goto Lae
            int r0 = r2.LIZIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto Lae
        La5:
            int r1 = r0.intValue()
            com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider r0 = r8.provider
            r0.LJIILL(r1, r5)
        Lae:
            com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider r2 = r8.provider
            boolean r0 = r3.isForwardAweme()
            java.lang.String r1 = ""
            if (r0 == 0) goto Lc9
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getForwardItem()
            if (r0 == 0) goto Lc4
            java.lang.String r0 = r0.getAid()
            if (r0 != 0) goto Ld0
        Lc4:
            r2.LIZJ(r1)
            goto L6
        Lc9:
            java.lang.String r0 = r3.getAid()
            if (r0 != 0) goto Ld0
            goto Lc4
        Ld0:
            r1 = r0
            goto Lc4
        Ld2:
            r2 = r6
            goto L97
        Ld4:
            r2 = r6
            goto L5c
        Ld6:
            r5 = r3
            goto L2a
        Ld9:
            com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider r1 = r8.provider
            boolean r0 = r3.isForwardAweme()
            if (r0 == 0) goto Le5
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r3.getForwardItem()
        Le5:
            r1.LLIIIZ(r3)
            goto L6
        Lea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.detail.operators.ExtDetailChatOperatorImpl.updateAwemeInMem(java.util.List):void");
    }

    @Override // X.InterfaceC1731670v3S
    public void onIMRegisterResult(C2264421DdN response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIMRegisterResult response: ");
        sb.append(response);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        parseBasicIMResult(response);
        this.mHasMore = response.LIZLLL;
        if (response.LIZ.isEmpty()) {
            getData().clear();
            InterfaceC2264641Ddj interfaceC2264641Ddj = this.callback;
            if (interfaceC2264641Ddj != null) {
                interfaceC2264641Ddj.onRefreshResult(getData(), response.LIZLLL);
                return;
            }
            return;
        }
        if (response.LIZJ.isEmpty()) {
            CrashlyticsWrapper.log("onIMRegisterResult cached all");
            mapIMCursorToAweme(response.LIZIZ, null);
            getData().addAll(response.LIZIZ);
            requestAweme(response.LIZ);
            return;
        }
        if (!response.LIZIZ.isEmpty()) {
            CrashlyticsWrapper.log("onIMRegisterResult cached partial");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(response.LIZIZ);
            insertFakeAweme(arrayList, null);
            mapIMCursorToAweme(arrayList, null);
            List<Aweme> data = getData();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Aweme aweme = (Aweme) next;
                if (C21629519e6.LJJIZ(aweme) || !aweme.isFakeResponse()) {
                    arrayList2.add(next);
                }
            }
            data.addAll(arrayList2);
        } else {
            CrashlyticsWrapper.log("onIMRegisterResult cached nothing");
        }
        requestAweme(response.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ExtDetailChatOperator
    public void setTitle(int i, TextView textView) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(textView, "textView");
        String msgIndex = getMsgIndex(i);
        if (msgIndex != null) {
            IIMAwemeIdProvider iIMAwemeIdProvider = this.provider;
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(msgIndex);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            iIMAwemeIdProvider.LIZLLL(textView, jLongValue);
        }
    }

    private final boolean checkIfAidMatchIncludingStory(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(str, str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("story_");
            sb.append(str);
            if (!Intrinsics.areEqual(StringBuilderCache.release(sb), str2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("story_");
                sb2.append(str2);
                if (!Intrinsics.areEqual(str, StringBuilderCache.release(sb2))) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void notifyLoadFeedResult(List<Aweme> list, boolean z) {
        int i = this.lastQueryType;
        if (i == 2) {
            mapIMCursorToAweme(list, IIMAwemeIdProvider.IMAwemeFrom.FEED);
            getData().addAll(0, list);
            CrashlyticsWrapper.log("loadolder add all");
            InterfaceC2264641Ddj interfaceC2264641Ddj = this.callback;
            if (interfaceC2264641Ddj != null) {
                interfaceC2264641Ddj.onLoadLatestResult(getData(), z);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        mapIMCursorToAweme(list, IIMAwemeIdProvider.IMAwemeFrom.FEED);
        getData().addAll(list);
        CrashlyticsWrapper.log("loadMore add all");
        InterfaceC2264641Ddj interfaceC2264641Ddj2 = this.callback;
        if (interfaceC2264641Ddj2 == null) {
            return;
        }
        interfaceC2264641Ddj2.onLoadMoreResult(getData(), z);
    }

    private final void putShareIdToAweme(C1731730v3Y c1731730v3Y, Aweme aweme) {
        List<IMShareRecordStruct> list;
        List<IMShareRecordStruct> list2;
        IMShareRecordStruct iMShareRecordStruct;
        String str = c1731730v3Y.LJIIIZ;
        if (str != null && str.length() != 0) {
            if (aweme.imShare == null) {
                aweme.imShare = new IMShareStruct();
            }
            IMShareStruct iMShareStruct = aweme.imShare;
            if (iMShareStruct != null && (list = iMShareStruct.shareRecords) != null && !list.isEmpty()) {
                IMShareStruct iMShareStruct2 = aweme.imShare;
                if (iMShareStruct2 != null && (list2 = iMShareStruct2.shareRecords) != null && list2.size() > 0 && (iMShareRecordStruct = list2.get(0)) != null) {
                    String str2 = iMShareRecordStruct.shareId;
                    if (str2 == null || str2.length() == 0) {
                        iMShareRecordStruct.shareId = c1731730v3Y.LJIIIZ;
                        return;
                    }
                    return;
                }
                return;
            }
            IMShareStruct iMShareStruct3 = aweme.imShare;
            if (iMShareStruct3 == null) {
                return;
            }
            IMShareRecordStruct iMShareRecordStruct2 = new IMShareRecordStruct();
            iMShareRecordStruct2.shareId = c1731730v3Y.LJIIIZ;
            ArrayList arrayList = new ArrayList();
            arrayList.add(iMShareRecordStruct2);
            iMShareStruct3.shareRecords = arrayList;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e0  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void insertFakeAweme(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r24, java.util.List<com.ss.android.ugc.aweme.detail.model.VerificationFilter> r25) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.detail.operators.ExtDetailChatOperatorImpl.insertFakeAweme(java.util.List, java.util.List):void");
    }

    private final void mapIMCursorToAweme(List<Aweme> list, IIMAwemeIdProvider.IMAwemeFrom iMAwemeFrom) {
        C2264421DdN c2264421DdN;
        List<C1731730v3Y> list2;
        if (list != null && !list.isEmpty() && (c2264421DdN = this.onCallIMResponse) != null && (list2 = c2264421DdN.LIZ) != null && list.size() == list2.size()) {
            C2264421DdN c2264421DdN2 = this.onCallIMResponse;
            Intrinsics.checkNotNull(c2264421DdN2);
            List<C1731730v3Y> list3 = c2264421DdN2.LIZ;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            list.clear();
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme forwardItem = (Aweme) next;
                Aweme aweme = new Aweme();
                C1731730v3Y c1731730v3Y = list3.get(i);
                Intrinsics.areEqual(forwardItem.getAid(), c1731730v3Y.LIZ);
                if (C21629519e6.LJJLIIIJLJLI(forwardItem)) {
                    forwardItem = forwardItem.m838clone();
                    Intrinsics.checkNotNullExpressionValue(forwardItem, "clone(...)");
                    forwardItem.setRepostGroupId(String.valueOf(c1731730v3Y.LIZIZ));
                    forwardItem.setAid(String.valueOf(c1731730v3Y.LIZIZ));
                    if (ImDiggShareBugFixSetting.LIZ() && iMAwemeFrom != IIMAwemeIdProvider.IMAwemeFrom.FEED) {
                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().appendDiggInfo(forwardItem, c1731730v3Y);
                    }
                } else if (forwardItem.getAwemeType() == 6000) {
                    forwardItem.setAid(String.valueOf(c1731730v3Y.LIZIZ));
                    forwardItem.setGroupId(c1731730v3Y.LIZ);
                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().appendMsgInfoForAweme(forwardItem);
                } else {
                    aweme.setAid(String.valueOf(c1731730v3Y.LIZIZ));
                    aweme.setAwemeType(13);
                    aweme.setFakeResponse(forwardItem.isFakeResponse());
                    if (((Boolean) DetailChatDataProtectSetting.LIZ.getValue()).booleanValue() && !TextUtils.isEmpty(c1731730v3Y.LJFF)) {
                        aweme.setProfileUid(c1731730v3Y.LJFF);
                        aweme.setProfileSecUid(c1731730v3Y.LJI);
                        Aweme aweme2 = new Aweme();
                        aweme2.update(forwardItem);
                        aweme2.setProfileUid(c1731730v3Y.LJFF);
                        aweme2.setProfileSecUid(c1731730v3Y.LJI);
                        aweme.setForwardItem(aweme2);
                    } else {
                        aweme.setForwardItem(forwardItem);
                    }
                    if (iMAwemeFrom != IIMAwemeIdProvider.IMAwemeFrom.FEED) {
                        IExternalMiscService miscService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService();
                        if (ImDiggShareBugFixSetting.LIZ()) {
                            forwardItem = aweme.getForwardItem();
                            Intrinsics.checkNotNull(forwardItem);
                        }
                        miscService.appendDiggInfo(forwardItem, c1731730v3Y);
                    }
                    forwardItem = aweme;
                }
                list.add(forwardItem);
                i = i2;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public void onBatchDetailSuccess(List<Aweme> list, List<VerificationFilter> list2) {
        Integer numValueOf;
        boolean z;
        boolean z2;
        boolean z3;
        List<Aweme> list3;
        Set<Integer> set;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBatchDetailSuccess: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        C2264421DdN c2264421DdN = this.onCallIMResponse;
        if (c2264421DdN != null) {
            z = c2264421DdN.LIZLLL;
        } else {
            z = false;
        }
        InterfaceC2264641Ddj interfaceC2264641Ddj = this.callback;
        if (interfaceC2264641Ddj != null) {
            interfaceC2264641Ddj.Sn(this.isPreLoad);
        }
        this.isPreLoad = false;
        this.isParsingBatchDetailResult = true;
        if (C193900i6.LIZ) {
            if (list == null) {
                list = new ArrayList<>();
            }
            list = new ArrayList(list);
        } else if (list == null) {
            list = new ArrayList<>();
        }
        insertFakeAweme(list, list2);
        int i = this.lastQueryType;
        if (i != -1) {
            if (i != 4) {
                if (i != 1) {
                    if (i == 2) {
                        mapIMCursorToAweme(list, null);
                        updateAwemeInMem(list);
                        getData().addAll(0, list);
                        CrashlyticsWrapper.log("loadolder add all");
                        InterfaceC2264641Ddj interfaceC2264641Ddj2 = this.callback;
                        if (interfaceC2264641Ddj2 != null) {
                            interfaceC2264641Ddj2.onLoadLatestResult(getData(), !list.isEmpty());
                        }
                    }
                } else {
                    mapIMCursorToAweme(list, null);
                    updateAwemeInMem(list);
                    getData().clear();
                    getData().addAll(list);
                    CrashlyticsWrapper.log("refresh add all");
                    InterfaceC2264641Ddj interfaceC2264641Ddj3 = this.callback;
                    if (interfaceC2264641Ddj3 != null) {
                        interfaceC2264641Ddj3.onRefreshResult(getData(), z);
                    }
                }
            } else {
                mapIMCursorToAweme(list, null);
                updateAwemeInMem(list);
                getData().addAll(list);
                CrashlyticsWrapper.log("loadMore add all");
                InterfaceC2264641Ddj interfaceC2264641Ddj4 = this.callback;
                if (interfaceC2264641Ddj4 != null) {
                    interfaceC2264641Ddj4.onLoadMoreResult(getData(), z);
                }
            }
        } else {
            C2264421DdN c2264421DdN2 = this.onCallIMResponse;
            if (c2264421DdN2 != null && (list3 = c2264421DdN2.LIZIZ) != null && (!list3.isEmpty())) {
                mapIMCursorToAweme(list, null);
                z2 = false;
                z3 = false;
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme = (Aweme) obj;
                    C2264421DdN c2264421DdN3 = this.onCallIMResponse;
                    if (c2264421DdN3 != null && (set = c2264421DdN3.LJ) != null && set.contains(Integer.valueOf(i2))) {
                        getData().add(i2, aweme);
                        z3 = true;
                    } else if (((Boolean) ImFeedReplaceSetting.LIZ.getValue()).booleanValue() && aweme.getAwemeType() != 6000 && aweme.isFakeResponse() && checkIfAidMatchIncludingStory(aweme.getAid(), getData().get(i2).getAid())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("replace aid:");
                        sb2.append(aweme.getAid());
                        IMLog.i(StringBuilderCache.release(sb2));
                        getData().set(i2, aweme);
                    }
                    if (C21629519e6.LJJLIIIJLJLI(aweme) && i2 >= 0 && i2 < getData().size() && checkIfAidMatchIncludingStory(aweme.getAid(), getData().get(i2).getAid())) {
                        z2 = true;
                    }
                    i2 = i3;
                }
                CrashlyticsWrapper.log("init merge");
            } else {
                mapIMCursorToAweme(list, null);
                getData().addAll(list);
                CrashlyticsWrapper.log("init add all");
                z2 = false;
                z3 = false;
            }
            updateAwemeInMem(list);
            if (z2 && z3) {
                Task.delay(50L).continueWith(new AContinuationS313S0200000_29(this, list, 0), Task.UI_THREAD_EXECUTOR);
            } else {
                InterfaceC2264641Ddj interfaceC2264641Ddj5 = this.callback;
                if (interfaceC2264641Ddj5 != null) {
                    interfaceC2264641Ddj5.onRefreshResult(getData(), !list.isEmpty());
                }
            }
        }
        boolean z4 = false;
        for (Aweme aweme2 : getData()) {
            if (aweme2.getForwardItem() == null && aweme2.getAwemeType() != 6000) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("im_video_play ext operator error: ");
                sb3.append(aweme2.getAid());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb3));
                z4 = true;
            }
        }
        this.onCallIMResponse = null;
        this.isParsingBatchDetailResult = false;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("im_video_play ext operator isError: ");
        sb4.append(z4);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb4));
    }

    public ExtDetailChatOperatorImpl(IIMAwemeIdProvider provider, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.provider = provider;
        this.currentAweme = aweme;
        this.isFromChatRoomPlaying = z;
        this.batchModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 221));
        this.batchPresenter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(275));
        this.data$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(592));
        this.lastQueryType = -1;
        this.isFirstTimeRequest = true;
        this.isReversed = provider.LJIIJJI();
    }

    @Override // X.InterfaceC1351250l9s
    public void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (isLoading() || System.currentTimeMillis() - this.lastDeleteTime < 500) {
            return;
        }
        InterfaceC2264641Ddj interfaceC2264641Ddj = this.callback;
        if (interfaceC2264641Ddj != null) {
            interfaceC2264641Ddj.Sn(this.isPreLoad);
        }
        this.lastQueryType = i;
        this.isProviderLoading = true;
        if (this.isFromChatRoomPlaying && this.isFirstTimeRequest && this.currentAweme != null) {
            this.isFirstTimeRequest = false;
            parseBasicIMResult(this.provider.LJIIIZ());
            ArrayList arrayList = new ArrayList();
            Aweme aweme = this.currentAweme;
            Intrinsics.checkNotNull(aweme);
            arrayList.add(aweme);
            onBatchDetailSuccess(arrayList, null);
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    if (this.isReversed) {
                        this.provider.LJII(getIMQueryCursor(false));
                        return;
                    } else {
                        this.provider.LIZ(getIMQueryCursor(false));
                        return;
                    }
                }
                return;
            }
            if (this.isReversed) {
                this.provider.LIZ(getIMQueryCursor(true));
                return;
            } else {
                this.provider.LJII(getIMQueryCursor(true));
                return;
            }
        }
        this.provider.refresh();
    }
}
