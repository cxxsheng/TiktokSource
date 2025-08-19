package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import X.AbstractC397190Fb0;
import X.C0FQE;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1842700xwX;
import X.C1854550yFe;
import X.C1855070yGU;
import X.C20433414qf;
import X.C20433614qh;
import Y.ACallableS4S1100000_8;
import Y.AContinuationS660S0100000_8;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.SortType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABIMIncentiveGroupConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.PreloadGroupListManager;
import com.ss.android.ugc.aweme.im.sdk.group.monitor.ImMemberListMonitor;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS60S0100100_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupListViewModel extends AbstractC397190Fb0<IMContact> {
    public static final /* synthetic */ int K = 0;
    public boolean A;
    public boolean B;
    public long C;
    public long D;

    /* renamed from: t, reason: collision with root package name */
    public long f10740t;
    public boolean u;
    public boolean v;
    public SharePackage w;
    public BaseContent x;
    public Long z;
    public int y = 10;
    public final List<IMContact> E = new ArrayList();
    public String F = "full_screen";
    public final List<IMContact> G = new ArrayList();
    public List<? extends IMContact> H = CollectionsKt__CollectionsKt.emptyList();
    public List<IMContact> I = new ArrayList();

    /* renamed from: J, reason: collision with root package name */
    public int f10739J = 2;

    @Override // X.AbstractC397190Fb0, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.f10740t = 0L;
        this.v = false;
        this.u = false;
        this.A = false;
        this.B = false;
        this.C = 0L;
        this.D = 0L;
        ((ArrayList) this.E).clear();
    }

    public final void loadMore() {
        int i = this.f;
        if (i == 21 || (i == 49 && ABIMIncentiveGroupConfig.LIZIZ())) {
            if (this.f10739J == 2) {
                Kl1(true);
                return;
            } else {
                Jl1(true);
                return;
            }
        }
        if (this.f10739J == 2) {
            if (!this.v) {
                return;
            }
            Gl1(this.f10740t, "load_more");
        } else {
            if (!this.v) {
                return;
            }
            Dl1(this.f10740t, true);
        }
    }

    public final boolean Cl1() {
        Integer numValueOf;
        if (this.g.getValue() != null && this.f1555m.getValue() != null) {
            List<IMContact> value = this.g.getValue();
            Integer numValueOf2 = null;
            if (value != null) {
                numValueOf = Integer.valueOf(value.size());
            } else {
                numValueOf = null;
            }
            List<IMContact> value2 = this.f1555m.getValue();
            if (value2 != null) {
                numValueOf2 = Integer.valueOf(value2.size());
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Pair<List<String>, List<Integer>> Bl1() {
        String string;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<IMContact> value = this.g.getValue();
        if (value != null) {
            int size = value.size();
            String str = null;
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                IMContact iMContact = value.get(i2);
                if (iMContact.getType() != 8 && iMContact.getType() != 9) {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114513);
                } else {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114510);
                }
                Intrinsics.checkNotNull(string);
                if (!TextUtils.isEmpty(string)) {
                    if (str != null && !TextUtils.equals(string, str)) {
                        arrayList.add(str);
                        arrayList2.add(Integer.valueOf(i));
                        i = 1;
                    } else {
                        i++;
                    }
                    if (i2 == value.size() - 1) {
                        arrayList.add(string);
                        arrayList2.add(Integer.valueOf(i));
                    }
                    str = string;
                }
            }
        }
        return TuplesKt.to(arrayList, arrayList2);
    }

    @Override // X.AbstractC397190Fb0
    public final void refresh() {
        boolean z;
        if (this.f == 29) {
            this.g.postValue(this.I);
            return;
        }
        List<IMContact> value = this.g.getValue();
        boolean z2 = false;
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.A = true;
            this.B = true;
            IMLog.i("refresh memList is null");
            int i = this.f;
            if (i == 21 || (i == 49 && ABIMIncentiveGroupConfig.LIZIZ())) {
                Kl1(false);
                return;
            } else {
                Gl1(0L, "refresh");
                return;
            }
        }
        IMLog.i("refresh memList has data");
        MutableLiveData<List<IMContact>> mutableLiveData = this.g;
        mutableLiveData.postValue(mutableLiveData.getValue());
        List mutableList = null;
        if (this.f == 21) {
            List<IMContact> value2 = this.g.getValue();
            if (value2 != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value2);
            }
            if (this.A || this.B) {
                z2 = true;
            }
            jl1(mutableList, z2);
            return;
        }
        List<IMContact> value3 = this.g.getValue();
        if (value3 != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value3);
        }
        jl1(mutableList, this.v);
    }

    public static List Al1(List list) {
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList();
        }
        if (list == null) {
            list = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!arrayList.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void Jl1(boolean z) throws NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMyGroupFromLocal ,isLoadMore: ");
        sb.append(z);
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
        if (this.u) {
            return;
        }
        this.u = true;
        if (!z) {
            il1();
        } else if (!this.v && !this.B) {
            return;
        } else {
            fl1();
        }
        ((ArrayList) this.E).clear();
        if (!z) {
            Fl1(0L, false);
        } else if (this.A) {
            Fl1(this.C, true);
        } else {
            if (!this.B) {
                return;
            }
            Il1(this.D, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.common.ListViewModel
    public final void hl1(Throwable th) throws NumberFormatException {
        List<IMContact> value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRefreshError: ");
        sb.append((Object) null);
        sb.append(", dataFrom: ");
        sb.append(this.f10739J);
        sb.append(", mMemberList: ");
        sb.append(this.g.getValue());
        IMLog.i(StringBuilderCache.release(sb));
        if (this.f10739J == 2 && ((value = this.g.getValue()) == null || value.isEmpty())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshDataFromLocal, type: ");
            sb2.append(this.f);
            IMLog.i(StringBuilderCache.release(sb2));
            this.f10739J = 1;
            if (this.f == 21) {
                this.v = true;
                this.B = true;
                Jl1(false);
                return;
            }
            Dl1(0L, false);
            return;
        }
        super.hl1(null);
    }

    public final void Kl1(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMyGroupDataFromNet: isLoadMore: ");
        sb.append(z);
        sb.append(" currentCreateIndex: ");
        sb.append(this.C);
        sb.append(" groupCreateHasMore: ");
        sb.append(this.A);
        sb.append(" currentJoinIndex: ");
        sb.append(this.D);
        sb.append(" groupJoinHasMore: ");
        sb.append(this.B);
        sb.append(", isRequesting: ");
        sb.append(this.u);
        IMLog.i(StringBuilderCache.release(sb));
        this.f10739J = 2;
        if (this.u) {
            return;
        }
        this.u = true;
        if (!z) {
            il1();
        } else if (!this.v && !this.B) {
            return;
        } else {
            fl1();
        }
        ((ArrayList) this.E).clear();
        if (!z) {
            El1(0L, false);
        } else if (this.A) {
            El1(this.C, true);
        } else {
            if (!this.B) {
                return;
            }
            Hl1(this.D, true);
        }
    }

    @Override // X.AbstractC397190Fb0
    public final void search(String str) {
        List<IMContact> value;
        if (this.f == 29) {
            if (str != null) {
                this.n.postValue(str);
                if (this.g.getValue() != null && (!r0.isEmpty())) {
                    List<IMContact> value2 = this.g.getValue();
                    IMContact iMContact = null;
                    if (value2 != null) {
                        iMContact = value2.get(0);
                    }
                    if ((iMContact instanceof IMConversation) && (value = this.g.getValue()) != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                        for (IMContact iMContact2 : value) {
                            Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
                            arrayList.add(iMContact2);
                        }
                        ImTask.callInBackground("GroupListViewModel_search", new ACallableS4S1100000_8(arrayList, str, 2)).continueWith(new AContinuationS660S0100000_8(this, 3));
                        return;
                    }
                    return;
                }
                return;
            }
            this.n.postValue("");
            this.i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    public final void zl1(boolean z) {
        boolean z2;
        List arrayList;
        boolean z3;
        List mutableList = null;
        if (z) {
            List<IMContact> value = this.g.getValue();
            if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
                arrayList = new ArrayList();
            }
            arrayList.addAll(this.E);
            this.g.setValue(Al1(arrayList));
            List<IMContact> value2 = this.g.getValue();
            if (value2 != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value2);
            }
            if (!this.A && !this.B) {
                z3 = false;
            } else {
                z3 = true;
            }
            gl1(mutableList, z3);
        } else {
            this.g.setValue(Al1(this.E));
            List<IMContact> value3 = this.g.getValue();
            if (value3 != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value3);
            }
            if (!this.A && !this.B) {
                z2 = false;
            } else {
                z2 = true;
            }
            jl1(mutableList, z2);
        }
        if (this.f == 49) {
            Map<String, ChatRelation> mapLJIJ = C1855070yGU.LIZIZ.LJI().LJIJ(ActivityType.Group, 2);
            List<IMContact> value4 = this.g.getValue();
            if (value4 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : value4) {
                    IMContact iMContact = (IMContact) obj;
                    if ((iMContact instanceof IMConversation) && mapLJIJ.keySet().contains(((IMConversation) iMContact).getConversationId())) {
                        arrayList2.add(obj);
                    }
                }
                Ol1(arrayList2, false);
            }
        }
        this.j.postValue(Bl1());
    }

    public final void Dl1(final long j, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMyGroupFromLocal: cursor: ");
        sb.append(j);
        sb.append(" ,isLoadMore: ");
        sb.append(z);
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        C1838770xqC.LJ(j, 0L, 0, new Function4<List<Conversation>, Long, Boolean, IMError, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel$loadAllGroupDataFromLocal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(List<Conversation> list, Long l, Boolean bool, IMError iMError) {
                long jLongValue = l.longValue();
                boolean zBooleanValue = bool.booleanValue();
                GroupListViewModel groupListViewModel = this.this$0;
                long j2 = j;
                groupListViewModel.Ml1(1, j2, jLongValue, iMError, list, zBooleanValue, false);
                return Unit.INSTANCE;
            }
        });
    }

    public final void Fl1(final long j, final boolean z) throws NumberFormatException {
        long j2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadCreateGroupFromLocal: cursor: ");
        sb.append(j);
        sb.append(" ,isLoadMore: ");
        sb.append(z);
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        String strLIZ = C0FQE.LIZ();
        if (strLIZ != null) {
            j2 = Long.parseLong(strLIZ);
        } else {
            j2 = 0;
        }
        C1838770xqC.LJ(j, j2, 1, new Function4<List<Conversation>, Long, Boolean, IMError, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel$loadCreateGroupDataFromLocal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(List<Conversation> list, Long l, Boolean bool, IMError iMError) throws NumberFormatException {
                long jLongValue = l.longValue();
                boolean zBooleanValue = bool.booleanValue();
                GroupListViewModel groupListViewModel = this.this$0;
                long j3 = j;
                groupListViewModel.xl1(1, j3, jLongValue, iMError, list, z, zBooleanValue);
                return Unit.INSTANCE;
            }
        });
    }

    public final void Il1(final long j, final boolean z) throws NumberFormatException {
        long j2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadJoinGroupFromLocal: cursor: ");
        sb.append(j);
        sb.append(" ,isLoadMore: ");
        sb.append(z);
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        String strLIZ = C0FQE.LIZ();
        if (strLIZ != null) {
            j2 = Long.parseLong(strLIZ);
        } else {
            j2 = 0;
        }
        C1838770xqC.LJ(j, j2, 2, new Function4<List<Conversation>, Long, Boolean, IMError, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel$loadJoinGroupDataFromLocal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(List<Conversation> list, Long l, Boolean bool, IMError iMError) {
                long jLongValue = l.longValue();
                boolean zBooleanValue = bool.booleanValue();
                GroupListViewModel groupListViewModel = this.this$0;
                long j3 = j;
                groupListViewModel.yl1(1, j3, jLongValue, iMError, list, z, zBooleanValue);
                return Unit.INSTANCE;
            }
        });
    }

    public final void Nl1(final long j, final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealCreateGroupData: cursor: ");
        sb.append(j);
        sb.append(" ,limit: ");
        sb.append(20L);
        sb.append(" ,from: ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        C1838770xqC.LJFF(j, 20L, new Function4<List<Conversation>, Long, Boolean, IMError, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel$realLoadDataFromNet$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(List<Conversation> list, Long l, Boolean bool, IMError iMError) {
                List<Conversation> list2 = list;
                long jLongValue = l.longValue();
                boolean zBooleanValue = bool.booleanValue();
                IMError iMError2 = iMError;
                if (Intrinsics.areEqual(str, "refresh")) {
                    C1854550yFe.LJJJZ(Intrinsics.areEqual(this.F, "full_screen") ? 1 : 0, Long.valueOf(System.currentTimeMillis()));
                }
                this.Ml1(2, j, jLongValue, iMError2, list2, zBooleanValue, false);
                return Unit.INSTANCE;
            }
        });
    }

    public final void Ol1(List<? extends IMContact> contactList, boolean z) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) pl1());
        for (Object obj : contactList) {
            if (mutableList.contains(obj)) {
                if (z) {
                    mutableList.remove(obj);
                }
            } else {
                mutableList.add(obj);
            }
        }
        this.f1555m.postValue(mutableList);
    }

    public final void El1(final long j, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadCreateGroupData: cursor ");
        sb.append(j);
        sb.append(" isLoadMore ");
        sb.append(z);
        sb.append(" currentCreateIndex ");
        sb.append(this.C);
        sb.append(" groupCreateHasMore ");
        sb.append(this.A);
        sb.append(" currentJoinIndex ");
        sb.append(this.D);
        sb.append(" groupJoinHasMore ");
        sb.append(this.B);
        IMLog.i(StringBuilderCache.release(sb));
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        C1838770xqC.LIZIZ(j, -1L, new Function4<List<Conversation>, Long, Boolean, IMError, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel$loadCreateGroupData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(List<Conversation> list, Long l, Boolean bool, IMError iMError) throws NumberFormatException {
                long jLongValue = l.longValue();
                boolean zBooleanValue = bool.booleanValue();
                GroupListViewModel groupListViewModel = this.this$0;
                long j2 = j;
                groupListViewModel.xl1(2, j2, jLongValue, iMError, list, z, zBooleanValue);
                return Unit.INSTANCE;
            }
        });
    }

    public final void Hl1(final long j, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadJoinGroupData: cursor ");
        sb.append(j);
        sb.append(" isLoadMore ");
        sb.append(z);
        sb.append(" currentCreateIndex ");
        sb.append(this.C);
        sb.append(" groupCreateHasMore ");
        sb.append(this.A);
        sb.append(" currentJoinIndex ");
        sb.append(this.D);
        sb.append(" groupJoinHasMore ");
        sb.append(this.B);
        IMLog.i(StringBuilderCache.release(sb));
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        final Function4<List<Conversation>, Long, Boolean, IMError, Unit> function4 = new Function4<List<Conversation>, Long, Boolean, IMError, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel$loadJoinGroupData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(List<Conversation> list, Long l, Boolean bool, IMError iMError) {
                long jLongValue = l.longValue();
                boolean zBooleanValue = bool.booleanValue();
                GroupListViewModel groupListViewModel = this.this$0;
                long j2 = j;
                groupListViewModel.yl1(2, j2, jLongValue, iMError, list, z, zBooleanValue);
                return Unit.INSTANCE;
            }
        };
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SortType sortType = SortType.JOIN_TIME;
        IPageRequestListener<List<Conversation>> iPageRequestListener = new IPageRequestListener<List<Conversation>>() { // from class: X.0xqF
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                function4.invoke(null, -1L, Boolean.TRUE, iMError);
            }

            @Override // com.bytedance.im.core.client.callback.IPageRequestListener
            public final void onResult(List<Conversation> list, long j2, boolean z2) {
                function4.invoke(list, Long.valueOf(j2), Boolean.valueOf(z2), null);
            }
        };
        c20433414qfLIZ.getClass();
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        C20433614qh.LJ().getJoinedGroupList(0, j, -1L, sortType, iPageRequestListener);
    }

    public final void Gl1(long j, String str) {
        this.f10739J = 2;
        if (this.u) {
            return;
        }
        this.u = true;
        if (j <= 0) {
            il1();
        } else if (this.v) {
            fl1();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadDataFromNet: cursor ");
        sb.append(j);
        sb.append(", from: ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(str, "refresh")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GroupListViewModel");
            sb2.append(this.F);
            String from = StringBuilderCache.release(sb2);
            ALambdaS60S0100100_36 aLambdaS60S0100100_36 = new ALambdaS60S0100100_36(this, j, 42);
            Intrinsics.checkNotNullParameter(from, "from");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getFirstPageGroupList, from: ");
            sb3.append(from);
            sb3.append(", firstPageGroupList: ");
            sb3.append(PreloadGroupListManager.LIZIZ);
            IMLog.i(StringBuilderCache.release(sb3));
            aLambdaS60S0100100_36.invoke(PreloadGroupListManager.LIZIZ);
            return;
        }
        if (!Intrinsics.areEqual(str, "load_more") || !this.v) {
            return;
        }
        Nl1(j, "load_more");
    }

    public final void Ll1(long j, IMError iMError, boolean z, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cursor: ");
        sb.append(j);
        sb.append(", error: ");
        sb.append(iMError);
        sb.append(", isPreload: ");
        sb.append(z);
        sb.append(", from: ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        int i2 = 1;
        if (iMError != null) {
            if (j == 0) {
                if (i == 2) {
                    int i3 = this.f;
                    int code = iMError.getCode();
                    C1842700xwX c1842700xwX = ImMemberListMonitor.LIZ.get(Integer.valueOf(i3));
                    if (c1842700xwX != null && c1842700xwX.LIZ > 0) {
                        c1842700xwX.LIZJ = code;
                        return;
                    }
                    return;
                }
                if (i != 1) {
                    return;
                }
                ImMemberListMonitor.LIZ(this.f, System.currentTimeMillis(), "fetch_error");
                return;
            }
            return;
        }
        if (j != 0) {
            return;
        }
        int i4 = this.f;
        if (!z) {
            if (i == 2) {
                i2 = 2;
            } else {
                i2 = 3;
            }
        }
        C1842700xwX c1842700xwX2 = ImMemberListMonitor.LIZ.get(Integer.valueOf(i4));
        if (c1842700xwX2 == null || c1842700xwX2.LIZ <= 0) {
            return;
        }
        c1842700xwX2.LIZLLL = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void yl1(int r19, long r20, long r22, com.bytedance.im.core.model.IMError r24, java.util.List r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel.yl1(int, long, long, com.bytedance.im.core.model.IMError, java.util.List, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0107  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r20v0, types: [X.0Fb0, com.ss.android.ugc.aweme.im.sdk.common.ListViewModel, com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ml1(int r21, long r22, long r24, com.bytedance.im.core.model.IMError r26, java.util.List r27, boolean r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel.Ml1(int, long, long, com.bytedance.im.core.model.IMError, java.util.List, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b4  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xl1(int r21, long r22, long r24, com.bytedance.im.core.model.IMError r26, java.util.List r27, boolean r28, boolean r29) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel.xl1(int, long, long, com.bytedance.im.core.model.IMError, java.util.List, boolean, boolean):void");
    }
}
