package com.ss.android.ugc.aweme.im.compatible;

import X.C0FQE;
import X.C1717480ugZ;
import X.C1723450uqC;
import X.C1754050vdY;
import X.C1831510xeU;
import X.InterfaceC1753080vbz;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.GroupMemberTagPageModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.ImFansGroupActiveApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.manager.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLiveSubscriptionModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.TagType;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS0S1321000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class GroupMemberTagComponent2 extends BaseImComponent implements InterfaceC1753080vbz {
    public static final /* synthetic */ int s = 0;
    public final String g;
    public Conversation h;
    public final Set<String> i;
    public final Set<String> j;
    public final List<IMMember> k;
    public final Set<String> l;

    /* renamed from: m, reason: collision with root package name */
    public long f10560m;
    public long n;
    public long o;
    public long p;
    public final HashMap<String, Map<Integer, BaseMemberTagModel>> q;
    public boolean r;

    @Override // X.InterfaceC1753080vbz
    public final void LJFF(String conversationId, String str, List list) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
    }

    @Override // X.InterfaceC1753080vbz
    public final boolean LJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        this.i.clear();
        ((ArrayList) this.k).clear();
        this.l.clear();
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJJIIZI(this.g, this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        super.onCreate();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g);
        this.h = conversationLJII;
        if (ConversationExtKt.LJ(conversationLJII)) {
            this.f10560m = System.currentTimeMillis();
            this.r = C1717480ugZ.LIZ(this.g);
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            String str = this.g;
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_member_active_tag_last_update_time_2_");
            sb.append(str);
            this.n = keva.getLong(StringBuilderCache.release(sb), 0L);
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            String str2 = this.g;
            Keva keva2 = c1754050vdYLJ2.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_member_club_tag_last_update_time_");
            sb2.append(str2);
            this.o = keva2.getLong(StringBuilderCache.release(sb2), 0L);
            C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
            String str3 = this.g;
            Keva keva3 = c1754050vdYLJ3.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("key_member_fans_value_tag_last_update_time_");
            sb3.append(str3);
            this.p = keva3.getLong(StringBuilderCache.release(sb3), 0L);
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJJI(this.g, this);
        }
    }

    public GroupMemberTagComponent2(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.g = conversationId;
        this.i = new LinkedHashSet();
        this.j = new LinkedHashSet();
        this.k = new ArrayList();
        this.l = new LinkedHashSet();
        this.q = new HashMap<>();
    }

    public final List<BaseMemberTagModel> LJIJJLI(List<? extends BaseMemberTagModel> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (BaseMemberTagModel baseMemberTagModel : list) {
            String secUid = baseMemberTagModel.getSecUid();
            if (secUid != null) {
                Map<Integer, BaseMemberTagModel> linkedHashMap = this.q.get(secUid);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                    this.q.put(secUid, linkedHashMap);
                }
                if (baseMemberTagModel instanceof GroupMemberActiveTagModel) {
                    if (z && !((GroupMemberActiveTagModel) baseMemberTagModel).equals(linkedHashMap.get(Integer.valueOf(TagType.Active.getValue())))) {
                        arrayList.add(baseMemberTagModel);
                    }
                    linkedHashMap.put(Integer.valueOf(TagType.Active.getValue()), baseMemberTagModel);
                } else if (baseMemberTagModel instanceof GroupMemberClubTagModel) {
                    if (z && !((GroupMemberClubTagModel) baseMemberTagModel).equals(linkedHashMap.get(Integer.valueOf(TagType.Club.getValue())))) {
                        arrayList.add(baseMemberTagModel);
                    }
                    linkedHashMap.put(Integer.valueOf(TagType.Club.getValue()), baseMemberTagModel);
                } else if (baseMemberTagModel instanceof GroupMemberLiveSubscriptionModel) {
                    linkedHashMap.put(Integer.valueOf(TagType.Subscription.getValue()), baseMemberTagModel);
                } else if (baseMemberTagModel instanceof GroupMemberFansValueTagModel) {
                    if (z && !((GroupMemberFansValueTagModel) baseMemberTagModel).equals(linkedHashMap.get(Integer.valueOf(TagType.FansValue.getValue())))) {
                        arrayList.add(baseMemberTagModel);
                    }
                    linkedHashMap.put(Integer.valueOf(TagType.FansValue.getValue()), baseMemberTagModel);
                }
            }
        }
        return arrayList;
    }

    public final void LJJ(String groupId, boolean z, int i, final Function2<? super List<? extends IMMember>, ? super String, Unit> callback) {
        boolean z2;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Function3<List<? extends IMMember>, String, Boolean, Unit> function3 = new Function3<List<? extends IMMember>, String, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2$updateMemberTagInfoOfGroup$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list, String str, Boolean bool) {
                bool.booleanValue();
                return callback.invoke(list, str);
            }
        };
        IMLog.i("updateMemberTagInfoNew ");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (this.f10560m - this.n > 86400000) {
            z2 = true;
        } else {
            z2 = false;
        }
        final ALambdaS0S1321000_34 aLambdaS0S1321000_34 = new ALambdaS0S1321000_34(booleanRef, (Ref.BooleanRef) groupId, (String) this, (GroupMemberTagComponent2) z2, (boolean) i, true, (boolean) function3, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 1);
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJIILIIL(groupId, new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2$getGroupMembersFromGroupManagerNew$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                List<? extends IMMember> listEmptyList = list;
                Function1<List<? extends IMMember>, Unit> function1 = aLambdaS0S1321000_34;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                function1.invoke(listEmptyList);
                return Unit.INSTANCE;
            }
        }, z);
    }

    public final void LJIJ(boolean z, boolean z2, boolean z3, List<? extends IMMember> list, String str, Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3) {
        GroupMemberLiveSubscriptionModel groupMemberLiveSubscriptionModel;
        GroupMemberActiveTagModel groupMemberActiveTagModel;
        GroupMemberFansValueTagModel groupMemberFansValueTagModel;
        GroupMemberClubTagModel groupMemberClubTagModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCallBackNew, additionFinish: ");
        sb.append(z);
        sb.append(", fullFinish: ");
        sb.append(z2);
        IMLog.i(StringBuilderCache.release(sb));
        if (z && z2) {
            if (z3) {
                IMLog.i("updateGroupMembersNew");
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (IMMember iMMember : list) {
                    String secUid = C0FQE.LIZIZ().getSecUid();
                    if (iMMember.getSecUid() != null) {
                        HashMap<String, Map<Integer, BaseMemberTagModel>> map = this.q;
                        String secUid2 = iMMember.getSecUid();
                        Intrinsics.checkNotNull(secUid2);
                        Map<Integer, BaseMemberTagModel> linkedHashMap = map.get(secUid2);
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap<>();
                            HashMap<String, Map<Integer, BaseMemberTagModel>> map2 = this.q;
                            String secUid3 = iMMember.getSecUid();
                            Intrinsics.checkNotNull(secUid3);
                            map2.put(secUid3, linkedHashMap);
                        }
                        BaseMemberTagModel baseMemberTagModel = linkedHashMap.get(Integer.valueOf(TagType.Subscription.getValue()));
                        if (baseMemberTagModel instanceof GroupMemberLiveSubscriptionModel) {
                            groupMemberLiveSubscriptionModel = (GroupMemberLiveSubscriptionModel) baseMemberTagModel;
                        } else {
                            groupMemberLiveSubscriptionModel = null;
                        }
                        iMMember.setLiveSubscriptionInfo(groupMemberLiveSubscriptionModel);
                        BaseMemberTagModel baseMemberTagModel2 = linkedHashMap.get(Integer.valueOf(TagType.Active.getValue()));
                        if ((baseMemberTagModel2 instanceof GroupMemberActiveTagModel) && (groupMemberActiveTagModel = (GroupMemberActiveTagModel) baseMemberTagModel2) != null) {
                            iMMember.setActiveInfo(groupMemberActiveTagModel);
                            if (this.r) {
                                if (!iMMember.clubInfoValid() || TextUtils.equals(iMMember.getSecUid(), secUid)) {
                                    BaseMemberTagModel baseMemberTagModel3 = linkedHashMap.get(Integer.valueOf(TagType.Club.getValue()));
                                    if ((baseMemberTagModel3 instanceof GroupMemberClubTagModel) && (groupMemberClubTagModel = (GroupMemberClubTagModel) baseMemberTagModel3) != null) {
                                        iMMember.setClubInfo(groupMemberClubTagModel);
                                    } else {
                                        iMMember.setClubInfo(new GroupMemberClubTagModel());
                                        GroupMemberClubTagModel clubInfo = iMMember.getClubInfo();
                                        if (clubInfo != null) {
                                            clubInfo.setUpdateTime(Long.valueOf(this.o));
                                        }
                                    }
                                }
                            } else {
                                iMMember.setClubInfo(new GroupMemberClubTagModel());
                                GroupMemberClubTagModel clubInfo2 = iMMember.getClubInfo();
                                if (clubInfo2 != null) {
                                    clubInfo2.setUpdateTime(Long.valueOf(jCurrentTimeMillis));
                                }
                            }
                            if (!iMMember.fansValueInfoValid() || TextUtils.equals(iMMember.getSecUid(), secUid)) {
                                BaseMemberTagModel baseMemberTagModel4 = linkedHashMap.get(Integer.valueOf(TagType.FansValue.getValue()));
                                if ((baseMemberTagModel4 instanceof GroupMemberFansValueTagModel) && (groupMemberFansValueTagModel = (GroupMemberFansValueTagModel) baseMemberTagModel4) != null) {
                                    iMMember.setFansValueInfo(groupMemberFansValueTagModel);
                                } else {
                                    iMMember.setFansValueInfo(new GroupMemberFansValueTagModel());
                                    GroupMemberFansValueTagModel fansValueInfo = iMMember.getFansValueInfo();
                                    if (fansValueInfo != null) {
                                        fansValueInfo.setUpdateTime(Long.valueOf(this.p));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            function3.invoke(list, str, Boolean.TRUE);
        }
    }

    public final void LJIJI(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, List list, Function1 function1) {
        IMLog iMLog = IMLog.LIZ;
        LJIJJ(str, str2, 0L, z, z2, z3, z4, true, true, list, new ArrayList(), function1);
    }

    public final void LJIJJ(final String str, final String str2, final long j, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final List<BaseMemberTagModel> list, final List<BaseMemberTagModel> list2, final Function1<? super List<? extends BaseMemberTagModel>, Unit> function1) {
        int i;
        FragmentActivity activity;
        ImFansGroupActiveApi.LIZ.getClass();
        ImFansGroupActiveApi imFansGroupActiveApiLIZ = ImFansGroupActiveApi.Companion.LIZ();
        Long lValueOf = Long.valueOf(j);
        Integer numValueOf = Integer.valueOf(z ? 1 : 0);
        Integer numValueOf2 = Integer.valueOf(z2 ? 1 : 0);
        int i2 = 0;
        if (j == 0 && z5) {
            i = 1;
        } else {
            i = 0;
        }
        Integer numValueOf3 = Integer.valueOf(i);
        if (j == 0 && z6) {
            i2 = 1;
        }
        Observable<GroupMemberTagPageModel> fansGroupActiveInfoPage = imFansGroupActiveApiLIZ.getFansGroupActiveInfoPage(str, lValueOf, numValueOf, numValueOf2, 0, numValueOf3, Integer.valueOf(i2), Boolean.valueOf(z3), Boolean.valueOf(z4), null, null, null);
        if (this.d != null) {
            activity = getActivity();
        } else {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity instanceof FragmentActivity) {
                activity = (FragmentActivity) topActivity;
            } else {
                activity = null;
            }
        }
        final FragmentActivity fragmentActivity = activity;
        C1831510xeU.LIZJ(fansGroupActiveInfoPage, new ApiObserver<GroupMemberTagPageModel>(fragmentActivity) { // from class: X.0v1J
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError ");
                sb.append(e);
                IMLog.i(StringBuilderCache.release(sb));
                super.onError(e);
                function1.invoke(null);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(GroupMemberTagPageModel groupMemberTagPageModel) {
                Integer numValueOf4;
                Integer numValueOf5;
                GroupMemberTagPageModel groupMemberTagPageModel2 = groupMemberTagPageModel;
                if (groupMemberTagPageModel2 != null && (numValueOf5 = Integer.valueOf(groupMemberTagPageModel2.status_code)) != null && numValueOf5.intValue() == 0) {
                    ArrayList arrayList = new ArrayList();
                    List<GroupMemberActiveTagModel> listLJJLIIIJLJLI = groupMemberTagPageModel2.LJJLIIIJLJLI();
                    if (listLJJLIIIJLJLI != null) {
                        arrayList.addAll(listLJJLIIIJLJLI);
                    }
                    List<GroupMemberClubTagModel> listLJJZZI = groupMemberTagPageModel2.LJJZZI();
                    if (listLJJZZI != null) {
                        arrayList.addAll(listLJJZZI);
                    }
                    List<GroupMemberLiveSubscriptionModel> listLJJZZIII = groupMemberTagPageModel2.LJJZZIII();
                    if (listLJJZZIII != null) {
                        arrayList.addAll(listLJJZZIII);
                    }
                    List<GroupMemberFansValueTagModel> listLJJLJLI = groupMemberTagPageModel2.LJJLJLI();
                    if (listLJJLJLI != null) {
                        arrayList.addAll(listLJJLJLI);
                    }
                    list2.addAll(arrayList);
                    if (j == 0) {
                        this.getClass();
                        if (groupMemberTagPageModel2.LJJLIIIJLLLLLLLZ() != null) {
                            C375730EhU c375730EhU = new C375730EhU();
                            c375730EhU.LIZJ(groupMemberTagPageModel2.LJJLIIIJLLLLLLLZ());
                            c375730EhU.LIZLLL(groupMemberTagPageModel2.LJJLL());
                            C1730320v1H.LIZJ(c375730EhU);
                        }
                        if (groupMemberTagPageModel2.LJJZ() != null) {
                            C1730350v1K c1730350v1K = new C1730350v1K();
                            c1730350v1K.LIZLLL(groupMemberTagPageModel2.LJJZ());
                            c1730350v1K.LIZJ(groupMemberTagPageModel2.LJJLIIJ());
                            C1730320v1H.LIZIZ = c1730350v1K;
                            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                            c1754050vdYLJ.getClass();
                            c1754050vdYLJ.LIZIZ.storeString("group_club_setting_json", GsonUtil.LJIIJJI(c1730350v1K));
                        }
                        if (groupMemberTagPageModel2.LJJLJ() != null) {
                            C1730360v1L c1730360v1L = new C1730360v1L();
                            c1730360v1L.LIZIZ(groupMemberTagPageModel2.LJJLJ());
                            C1730320v1H.LIZJ = c1730360v1L;
                            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                            c1754050vdYLJ2.getClass();
                            c1754050vdYLJ2.LIZIZ.storeString("group_fans_value_setting_json", GsonUtil.LJIIJJI(c1730360v1L));
                        }
                        if (groupMemberTagPageModel2.LJLI() != null) {
                            C1730380v1N c1730380v1N = new C1730380v1N();
                            c1730380v1N.LIZIZ(groupMemberTagPageModel2.LJLI());
                            C1730320v1H.LIZLLL = c1730380v1N;
                            C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
                            c1754050vdYLJ3.getClass();
                            c1754050vdYLJ3.LIZIZ.storeString("purchase_res_setting_json", GsonUtil.LJIIJJI(c1730380v1N));
                        }
                    }
                    Integer hasMore = groupMemberTagPageModel2.getHasMore();
                    if (hasMore != null && hasMore.intValue() == 1) {
                        Long nextCursor = groupMemberTagPageModel2.getNextCursor();
                        if (nextCursor == null) {
                            function1.invoke(null);
                            return;
                        } else {
                            this.LJIJJ(str, str2, nextCursor.longValue(), z, z2, z3, z4, z5, z6, list, list2, function1);
                            return;
                        }
                    }
                    IMLog iMLog = IMLog.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        ((BaseMemberTagModel) it.next()).setUpdateTime(Long.valueOf(jCurrentTimeMillis2));
                    }
                    List<BaseMemberTagModel> listLJIJJLI = this.LJIJJLI(list2, true);
                    GroupMemberTagManager groupMemberTagManager = GroupMemberTagManager.LIZ;
                    String str3 = str;
                    String str4 = str2;
                    boolean z7 = z;
                    List<BaseMemberTagModel> list3 = list;
                    List<BaseMemberTagModel> list4 = list2;
                    groupMemberTagManager.getClass();
                    GroupMemberTagManager.LIZIZ(str3, str4, listLJIJJLI, list3, list4, z7);
                    if (z) {
                        GroupMemberTagComponent2 groupMemberTagComponent2 = this;
                        String str5 = groupMemberTagComponent2.g;
                        groupMemberTagComponent2.n = jCurrentTimeMillis2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setLastActiveTagUpdateTime(");
                        sb.append(str5);
                        sb.append("): ");
                        sb.append(jCurrentTimeMillis2);
                        IMLog.i(StringBuilderCache.release(sb));
                        Keva keva = C1754050vdY.LJ().LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("key_member_active_tag_last_update_time_2_");
                        sb2.append(str5);
                        keva.storeLong(StringBuilderCache.release(sb2), jCurrentTimeMillis2);
                    }
                    if (z2) {
                        GroupMemberTagComponent2 groupMemberTagComponent22 = this;
                        String str6 = groupMemberTagComponent22.g;
                        groupMemberTagComponent22.o = jCurrentTimeMillis2;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("setLastClubTagUpdateTime(");
                        sb3.append(str6);
                        sb3.append("): ");
                        sb3.append(jCurrentTimeMillis2);
                        IMLog.i(StringBuilderCache.release(sb3));
                        Keva keva2 = C1754050vdY.LJ().LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("key_member_club_tag_last_update_time_");
                        sb4.append(str6);
                        keva2.storeLong(StringBuilderCache.release(sb4), jCurrentTimeMillis2);
                    }
                    if (z4) {
                        GroupMemberTagComponent2 groupMemberTagComponent23 = this;
                        String str7 = groupMemberTagComponent23.g;
                        groupMemberTagComponent23.p = jCurrentTimeMillis2;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("updateFansValueTagTime(");
                        sb5.append(str7);
                        sb5.append("): ");
                        sb5.append(jCurrentTimeMillis2);
                        IMLog.i(StringBuilderCache.release(sb5));
                        Keva keva3 = C1754050vdY.LJ().LIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("key_member_fans_value_tag_last_update_time_");
                        sb6.append(str7);
                        keva3.storeLong(StringBuilderCache.release(sb6), jCurrentTimeMillis2);
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("costTime: ");
                    sb7.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
                    IMLog.LIZ(StringBuilderCache.release(sb7));
                    function1.invoke(list2);
                    return;
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("process ");
                if (groupMemberTagPageModel2 != null) {
                    numValueOf4 = Integer.valueOf(groupMemberTagPageModel2.status_code);
                } else {
                    numValueOf4 = null;
                }
                sb8.append(numValueOf4);
                IMLog.i(StringBuilderCache.release(sb8));
                function1.invoke(null);
            }
        }, null);
    }
}
