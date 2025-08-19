package com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel;

import X.AbstractC1842920xwt;
import X.C0FF8;
import X.C1723450uqC;
import X.C1748520vUd;
import X.C1748690vUu;
import X.C1748700vUv;
import X.C1754140vdh;
import X.C1843040xx5;
import X.C1843210xxM;
import X.C1843270xxS;
import X.InterfaceC1710080uUd;
import X.InterfaceC1843410xxg;
import X.InterfaceC1845330y0m;
import X.InterfaceC1845390y0s;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SupportSearchRelationModel;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public class SearchShareListViewModel extends AbstractC1842920xwt<Object> implements InterfaceC1845330y0m<IMContact>, InterfaceC1845390y0s {
    public static final SortWeightRelationModel N;
    public final int A;
    public boolean B;
    public String C;
    public String D;
    public boolean E;
    public String F;
    public boolean G;
    public Set<String> H;
    public IImShareCallback I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10856J;
    public String K;
    public boolean L;
    public final Lazy M;
    public EnterRelationParams r;
    public final List<IMContact> s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1843410xxg f10857t;
    public Runnable u;
    public final SearchShareListViewModel$conversationListObserver$1 v;
    public SharePackage w;
    public List<? extends SharePackage> x;
    public BaseContent y;
    public int z;

    public List<IMContact> vl1(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return list;
    }

    public final SupportSearchRelationModel rl1() {
        return (SupportSearchRelationModel) this.M.getValue();
    }

    public final SharePackage sl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sharePackage get from SearchShareListViewModel:");
        sb.append(this.w);
        IMLog.i(StringBuilderCache.release(sb));
        return this.w;
    }

    public boolean tl1() {
        boolean zHasMore = rl1().hasMore();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasMore: ");
        sb.append(zHasMore);
        IMLog.i(StringBuilderCache.release(sb));
        return zHasMore;
    }

    static {
        RelationFilterParams relationFilterParams = new RelationFilterParams(2, false);
        relationFilterParams.LJI = true;
        relationFilterParams.LJIIIZ = false;
        relationFilterParams.LJIILL = 24;
        relationFilterParams.LJIIIIZZ = true;
        relationFilterParams.LJIIZILJ = true;
        relationFilterParams.LJIJ = false;
        SortWeightRelationModel sortWeightRelationModel = new SortWeightRelationModel("SearchShareListViewModel-global", relationFilterParams);
        sortWeightRelationModel.i = 10;
        N = sortWeightRelationModel;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        rl1().c = null;
        SupportSearchRelationModel supportSearchRelationModelRl1 = rl1();
        supportSearchRelationModelRl1.k = null;
        ((CompositeDisposable) supportSearchRelationModelRl1.l.getValue()).clear();
        C1723450uqC.LIZ().LJJI(this.v);
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel$conversationListObserver$1] */
    public SearchShareListViewModel() {
        EventBusWrapper.register(this);
        SortWeightRelationModel sortWeightRelationModel = N;
        if (!sortWeightRelationModel.LIZ().isEmpty()) {
            this.g.setValue(sortWeightRelationModel.LIZ());
        }
        this.v = new InterfaceC1710080uUd() { // from class: com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel$conversationListObserver$1
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onCreateConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str, List list) {
                IConversationObserver.CC.$default$onLoadMember2(this, str, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onRemoveMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversation(Conversation conversation, int i) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final /* synthetic */ void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
                IConversationListObserver.CC.$default$onUpdateConversation2(this, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final void onQueryConversationPage(List<Conversation> list, boolean z, long j, String str, TraceLog traceLog) {
                Integer numValueOf;
                SharePackage sharePackageSl1;
                SharePackage sharePackageSl12;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onQueryConversation conversationList=");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                SharePackage sharePackageSl13 = this.a.sl1();
                if ((sharePackageSl13 != null && CommonExtKt.LJJJIL(sharePackageSl13)) || (((sharePackageSl1 = this.a.sl1()) != null && CommonExtKt.LJJIII(sharePackageSl1)) || ((sharePackageSl12 = this.a.sl1()) != null && sharePackageSl12.getExtras().getBoolean("is_from_system_share_v1")))) {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS867S0100000_36(this.a, 741));
                }
            }
        };
        this.z = UserPublishActiveness.INVALID_VALUE;
        this.A = UserPublishActiveness.INVALID_VALUE;
        this.C = "";
        this.D = "";
        this.F = "";
        new LinkedHashSet();
        this.K = "";
        new MutableLiveData();
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 742));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1842920xwt
    public void refresh() {
        ContactSelectPanelMonitor.LIZLLL();
        if (C1843040xx5.LIZ <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreateTime=");
            sb.append(C1843040xx5.LIZ);
            IMLog.i(StringBuilderCache.release(sb));
        } else {
            C1843040xx5.LIZIZ = System.currentTimeMillis();
        }
        List<IMContact> listLIZ = rl1().LIZ();
        if (!listLIZ.isEmpty()) {
            List<IMContact> value = this.i.getValue();
            if (value != null) {
                for (Object obj : value) {
                    if (!listLIZ.contains(obj)) {
                        listLIZ.add(0, obj);
                    }
                }
            }
            CO(listLIZ, rl1().hasMore());
            return;
        }
        if (!rl1().isLoading()) {
            C1843210xxM.LIZIZ.LIZLLL = System.currentTimeMillis();
            IMLog.LIZIZ("SearchShare", "initRelationList real load");
        }
        rl1().LJII();
    }

    @Override // X.InterfaceC1845390y0s
    public final void D2(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.g.postValue(new ArrayList());
        CrashlyticsWrapper.logException(t2);
    }

    @Override // X.InterfaceC1845330y0m
    public final void d6(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        C1843040xx5.LIZIZ();
        MutableLiveData<List<IMContact>> mutableLiveData = this.g;
        mutableLiveData.postValue(mutableLiveData.getValue());
        IMLog.e(t2);
    }

    @Override // X.AbstractC1842920xwt
    public void search(String str) {
        if (str != null) {
            this.k.postValue(str);
            rl1().search(str);
        } else {
            this.k.postValue("");
            this.h.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1843270xxS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.g.setValue(N.LIZ());
        List<IMContact> value = this.g.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.im.service.model.IMContact>");
        CO(TypeIntrinsics.asMutableList(value), false);
    }

    public void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadError: ");
        sb.append(t2.getMessage());
        IMLog.i(StringBuilderCache.release(sb));
        C1843040xx5.LIZ();
        this.g.postValue(new ArrayList());
    }

    public final void wl1(SharePackage sharePackage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sharePackage set for SearchShareListViewModel:");
        sb.append(sharePackage);
        IMLog.i(StringBuilderCache.release(sb));
        this.w = sharePackage;
        if (sharePackage != null) {
            if (CommonExtKt.LJJJIL(sharePackage) || CommonExtKt.LJJIII(sharePackage) || sharePackage.getExtras().getBoolean("is_from_system_share_v1")) {
                C1723450uqC.LIZ().LIZ(this.v);
            }
        }
    }

    public final List<IMContact> pl1(List<IMContact> list) {
        Bundle extras;
        String string;
        SharePackage sharePackageSl1 = sl1();
        if (sharePackageSl1 != null && (extras = sharePackageSl1.getExtras()) != null && (string = extras.getString("filter_scene")) != null && string.hashCode() == 53350746 && string.equals("exchange_answer")) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                IMContact iMContact = (IMContact) obj;
                if (!(iMContact instanceof IMUser) || !Intrinsics.areEqual(C1754140vdh.LIZ("exchange_answer_reverse_receiver", iMContact.getSecUid()), Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v45, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [T, java.util.List] */
    public List<IMContact> ql1(List<IMContact> list) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        List<IMContact> value;
        IMContact iMContactLIZIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            return new ArrayList();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = list;
        if (C1748690vUu.LIZIZ(this.H)) {
            Iterable iterable = (Iterable) objectRef.element;
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                IMContact iMContact = (IMContact) obj;
                Set<String> set = this.H;
                if (set == null || !set.contains(iMContact.getSecUid())) {
                    arrayList.add(obj);
                }
            }
            objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        if (this.L && (value = this.i.getValue()) != null) {
            ?? r7 = (List) objectRef.element;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.F);
            if (conversationLJII != null) {
                iMContactLIZIZ = C1748520vUd.LIZIZ(conversationLJII, "SearchShareListViewModel");
            } else {
                iMContactLIZIZ = null;
            }
            Iterator it = r7.iterator();
            while (it.hasNext()) {
                IMContact iMContact2 = (IMContact) it.next();
                Iterator<T> it2 = value.iterator();
                while (it2.hasNext()) {
                    if (ul1((IMContact) it2.next(), iMContact2)) {
                        it.remove();
                    }
                }
            }
            if (iMContactLIZIZ != null) {
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value);
                Iterator it3 = mutableList.iterator();
                boolean z = false;
                while (it3.hasNext()) {
                    if (ul1(iMContactLIZIZ, (IMContact) it3.next())) {
                        it3.remove();
                        z = true;
                    }
                }
                r7.addAll(0, mutableList);
                if (z) {
                    r7.add(0, iMContactLIZIZ);
                }
            } else {
                r7.addAll(0, value);
            }
            objectRef.element = r7;
        }
        SharePackage sharePackageSl1 = sl1();
        if (sharePackageSl1 != null) {
            if (sharePackageSl1.getExtras().getBoolean("isShieldSelf")) {
                objectRef.element = C1748700vUv.LJIIJJI((List) objectRef.element);
            }
            String string = sharePackageSl1.getExtras().getString("disableBlockedRelation", "0");
            if (string != null && Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                List list2 = (List) objectRef.element;
                Intrinsics.checkNotNullParameter(list2, "list");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    IMContact iMContact3 = (IMContact) obj2;
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                    c0ff8.LIZ.LJ = "UserUtil-filterBlocked";
                    c0ff8.LIZ.LIZ = iMContact3.getUidS();
                    String secUid = iMContact3.getSecUid();
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LIZIZ = secUid;
                    IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                    if (iMUserLJJ == null || (!iMUserLJJ.isBlock() && !iMUserLJJ.isBlocked())) {
                        arrayList2.add(obj2);
                    }
                }
                objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            }
            objectRef.element = pl1((List) objectRef.element);
            String string2 = sharePackageSl1.getExtras().getString("exclude_group_type");
            if (!TextUtils.isEmpty(string2)) {
                Intrinsics.checkNotNull(string2);
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                if (!listSplit$default.isEmpty()) {
                    Iterable iterable2 = (Iterable) objectRef.element;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : iterable2) {
                        IMContact iMContact4 = (IMContact) obj3;
                        if (iMContact4 instanceof IMConversation) {
                            IMConversation iMConversation = (IMConversation) iMContact4;
                            if (iMConversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                                if (conversationLJII2 != null && (coreInfo = conversationLJII2.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
                                    str = ext.get("a:s_group_create_type");
                                } else {
                                    str = null;
                                }
                                if (!CollectionsKt___CollectionsKt.contains(listSplit$default, str)) {
                                }
                            }
                        }
                        arrayList3.add(obj3);
                    }
                    objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                }
            }
        }
        return (List) objectRef.element;
    }

    public static boolean ul1(IMContact iMContact, IMContact iMContact2) {
        if ((iMContact instanceof IMUser) && (iMContact2 instanceof IMUser)) {
            return Intrinsics.areEqual(((IMUser) iMContact).getUid(), ((IMUser) iMContact2).getUid());
        }
        if ((iMContact instanceof IMConversation) && (iMContact2 instanceof IMConversation)) {
            return Intrinsics.areEqual(((IMConversation) iMContact).getConversationId(), ((IMConversation) iMContact2).getConversationId());
        }
        return false;
    }

    public void CO(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadSuccess: ");
        sb.append(list.size());
        sb.append(", ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        C1843040xx5.LIZ();
        ((ArrayList) this.s).clear();
        this.g.postValue(vl1(ql1(list)));
    }

    @Override // X.InterfaceC1845330y0m
    public final void Dh(List<IMContact> list, boolean z) {
        Integer numValueOf;
        List<IMContact> arrayList;
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreSuccess: ");
        sb.append(list.size());
        sb.append(", ");
        sb.append(z);
        sb.append(", ");
        List<IMContact> value = this.g.getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        C1843040xx5.LIZIZ();
        if (!list.isEmpty()) {
            list.get(0).setType(24);
        }
        List<IMContact> value2 = this.g.getValue();
        if (value2 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value2)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.addAll(ql1(list));
        this.g.postValue(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1845390y0s
    public final void LLI(String keyword, List list) {
        String string;
        Bundle extras;
        Bundle extras2;
        List listLJIIJJI;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (C1748690vUu.LIZIZ(this.H)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                IMContact iMContact = (IMContact) obj;
                Set<String> set = this.H;
                if (set == null || !set.contains(iMContact.getSecUid())) {
                    arrayList.add(obj);
                }
            }
            list = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        SharePackage sharePackageSl1 = sl1();
        if (sharePackageSl1 != null && (extras2 = sharePackageSl1.getExtras()) != null) {
            if (extras2.getBoolean("isShieldSelf")) {
                listLJIIJJI = C1748700vUv.LJIIJJI(list);
            } else {
                listLJIIJJI = list;
            }
            if (listLJIIJJI != null) {
                list = listLJIIJJI;
            }
        }
        List<IMContact> listPl1 = pl1(list);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listPl1) {
            IMContact iMContact2 = (IMContact) obj2;
            if (!(iMContact2 instanceof IMUser) || !((IMUser) iMContact2).isBlock()) {
                arrayList2.add(obj2);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        SharePackage sharePackageSl12 = sl1();
        if (sharePackageSl12 != null && (extras = sharePackageSl12.getExtras()) != null) {
            string = extras.getString("aweType");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "2610")) {
            mutableList = C1748700vUv.LJIIIZ(mutableList);
        }
        this.e = !mutableList.isEmpty();
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            ((IMContact) it.next()).setType(-1);
        }
        List<IMContact> listQl1 = ql1(mutableList);
        if (ml1()) {
            this.h.postValue(listQl1);
        }
    }
}
