package kotlin.jvm.internal;

import X.C01G3;
import X.C0FQE;
import X.C1717480ugZ;
import X.C1730320v1H;
import X.C1730350v1K;
import X.C1748690vUu;
import X.C1831510xeU;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent;
import com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFansValueTagInterval;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.GroupMemberTagAdditionalModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.ImFansGroupActiveApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.manager.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ALambdaS2S0321000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0321000_34 aLambdaS2S0321000_34, Object obj) throws NumberFormatException {
        long jLongValue;
        boolean z;
        Long lLIZIZ;
        boolean z2;
        Ref.BooleanRef booleanRef;
        List mutableList;
        boolean z3;
        final LifecycleOwner activity;
        List mutableList2;
        List<? extends BaseMemberTagModel> list = (List) obj;
        if (list != null) {
            ((GroupMemberTagComponent) aLambdaS2S0321000_34.l2).LJJIFFI(list, true, false);
            ((GroupMemberTagComponent) aLambdaS2S0321000_34.l2).u = true;
        }
        final GroupMemberTagComponent groupMemberTagComponent = (GroupMemberTagComponent) aLambdaS2S0321000_34.l2;
        boolean z4 = aLambdaS2S0321000_34.z4;
        int i = aLambdaS2S0321000_34.i5;
        boolean z5 = aLambdaS2S0321000_34.z3;
        List<? extends IMMember> list2 = (List) aLambdaS2S0321000_34.l1;
        Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3 = (Function3) aLambdaS2S0321000_34.l0;
        groupMemberTagComponent.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        if (!C1717480ugZ.LIZ(groupMemberTagComponent.g)) {
            z = false;
        } else {
            long j = groupMemberTagComponent.n - groupMemberTagComponent.p;
            C1730350v1K c1730350v1KLIZIZ = C1730320v1H.LIZIZ();
            if (c1730350v1KLIZIZ != null && (lLIZIZ = c1730350v1KLIZIZ.LIZIZ()) != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 3600000;
            }
            if (j > jLongValue) {
                z = true;
            } else {
                z = false;
            }
        }
        if (groupMemberTagComponent.n - groupMemberTagComponent.q > ((Number) ImFansValueTagInterval.LIZ.getValue()).longValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        final String strLJJJJZI = ConversationExtKt.LJJJJZI(groupMemberTagComponent.i);
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        if (z4) {
            IMLog.i("request All");
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            boolean zLJJIII = GroupConfigsManager.LJJIII(groupMemberTagComponent.i, i);
            String str2 = groupMemberTagComponent.g;
            boolean z6 = groupMemberTagComponent.s;
            if (list != null) {
                mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                mutableList2 = null;
            }
            groupMemberTagComponent.LJJ(str2, strLJJJJZI, true, z6, zLJJIII, true, mutableList2, new ALambdaS1S0610000_12(booleanRef2, booleanRef3, (Ref.BooleanRef) objectRef, (Ref.ObjectRef<String>) groupMemberTagComponent, (GroupMemberTagComponent) z5, (boolean) list2, (List<? extends IMMember>) function3, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 0));
        } else {
            objectRef.element = "db";
            HashSet hashSet = new HashSet();
            if (list != null) {
                for (BaseMemberTagModel baseMemberTagModel : list) {
                    if (baseMemberTagModel.getSecUid() != null) {
                        String secUid = baseMemberTagModel.getSecUid();
                        Intrinsics.checkNotNull(secUid);
                        hashSet.add(secUid);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                IMContact iMContact = (IMContact) obj2;
                if (C1748690vUu.LIZ(iMContact.getSecUid()) && !CollectionsKt___CollectionsKt.contains(hashSet, iMContact.getSecUid())) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String secUid2 = ((IMContact) it.next()).getSecUid();
                if (secUid2 != null) {
                    arrayList2.add(secUid2);
                }
            }
            if (ConversationExtKt.LJLLLL(groupMemberTagComponent.i)) {
                String secUid3 = C0FQE.LIZIZ().getSecUid();
                if (secUid3 != null) {
                    str = secUid3;
                }
                arrayList2.add(str);
            }
            if (!arrayList2.isEmpty()) {
                objectRef.element = "net";
                final String str3 = groupMemberTagComponent.g;
                String strLIZLLL = UExKt.LIZLLL(arrayList2);
                boolean z7 = groupMemberTagComponent.s;
                mutableList = null;
                booleanRef = booleanRef2;
                final ALambdaS1S0610000_12 aLambdaS1S0610000_12 = new ALambdaS1S0610000_12(booleanRef2, (Ref.BooleanRef) groupMemberTagComponent, (GroupMemberTagComponent) booleanRef3, (Ref.BooleanRef) z5, (boolean) list2, (List<? extends IMMember>) objectRef, (Ref.ObjectRef<String>) function3, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 1);
                if (!C01G3.LIZ(8) || (activity = groupMemberTagComponent.getLifeCycleOwner()) == null) {
                    activity = groupMemberTagComponent.getActivity();
                }
                ImFansGroupActiveApi.LIZ.getClass();
                C1831510xeU.LIZJ(ImFansGroupActiveApi.Companion.LIZ().getFansGroupActiveInfo(str3, strLIZLLL, 1, Integer.valueOf(z7 ? 1 : 0), 0, null, Boolean.TRUE), new ApiObserver<GroupMemberTagAdditionalModel>(activity) { // from class: X.0usH
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onError(e);
                        aLambdaS1S0610000_12.invoke(null);
                    }

                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZJ(GroupMemberTagAdditionalModel groupMemberTagAdditionalModel) {
                        GroupMemberTagAdditionalModel groupMemberTagAdditionalModel2 = groupMemberTagAdditionalModel;
                        ArrayList arrayList3 = new ArrayList();
                        if (groupMemberTagAdditionalModel2 != null && groupMemberTagAdditionalModel2.status_code == 0) {
                            if (C1748690vUu.LIZIZ(groupMemberTagAdditionalModel2.LJJLIIIJLJLI())) {
                                List<GroupMemberActiveTagModel> listLJJLIIIJLJLI = groupMemberTagAdditionalModel2.LJJLIIIJLJLI();
                                Intrinsics.checkNotNull(listLJJLIIIJLJLI);
                                arrayList3.addAll(listLJJLIIIJLJLI);
                            }
                            if (C1748690vUu.LIZIZ(groupMemberTagAdditionalModel2.LJJLIIJ())) {
                                List<GroupMemberClubTagModel> listLJJLIIJ = groupMemberTagAdditionalModel2.LJJLIIJ();
                                Intrinsics.checkNotNull(listLJJLIIJ);
                                arrayList3.addAll(listLJJLIIJ);
                            }
                            if (C1748690vUu.LIZIZ(groupMemberTagAdditionalModel2.LJJLIIIJLLLLLLLZ())) {
                                List<GroupMemberFansValueTagModel> listLJJLIIIJLLLLLLLZ = groupMemberTagAdditionalModel2.LJJLIIIJLLLLLLLZ();
                                Intrinsics.checkNotNull(listLJJLIIIJLLLLLLLZ);
                                arrayList3.addAll(listLJJLIIIJLLLLLLLZ);
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                ((BaseMemberTagModel) it2.next()).setUpdateTime(Long.valueOf(jCurrentTimeMillis));
                            }
                            GroupMemberTagManager groupMemberTagManager = GroupMemberTagManager.LIZ;
                            String str4 = str3;
                            String str5 = strLJJJJZI;
                            groupMemberTagManager.getClass();
                            GroupMemberTagManager.LIZIZ(str4, str5, arrayList3, null, null, false);
                            groupMemberTagComponent.LJJIFFI(arrayList3, false, false);
                            aLambdaS1S0610000_12.invoke(arrayList3);
                        }
                    }
                }, null);
            } else {
                booleanRef = booleanRef2;
                mutableList = null;
                booleanRef2.element = true;
                groupMemberTagComponent.LJIJ(true, booleanRef3.element, z5, list2, (String) objectRef.element, function3);
            }
            if (groupMemberTagComponent.s && z) {
                z3 = true;
            } else {
                z3 = false;
            }
            GroupConfigsManager groupConfigsManager2 = GroupConfigsManager.LIZ;
            boolean zLJJIII2 = GroupConfigsManager.LJJIII(groupMemberTagComponent.i, i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needSubscribeTag ");
            sb.append(zLJJIII2);
            sb.append(" needFansValueTag ");
            sb.append(z2);
            IMLog.i(StringBuilderCache.release(sb));
            if (!z3 && !zLJJIII2 && !z2) {
                booleanRef3.element = true;
                groupMemberTagComponent.LJIJ(booleanRef.element, true, z5, list2, (String) objectRef.element, function3);
            } else {
                objectRef.element = "net";
                String str4 = groupMemberTagComponent.g;
                if (list != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                }
                groupMemberTagComponent.LJJ(str4, strLJJJJZI, false, z3, zLJJIII2, z2, mutableList, new ALambdaS1S0610000_12(booleanRef3, (Ref.BooleanRef) groupMemberTagComponent, (GroupMemberTagComponent) booleanRef, (Ref.BooleanRef) z5, (boolean) list2, (List<? extends IMMember>) objectRef, (Ref.ObjectRef<String>) function3, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0321000_34 aLambdaS2S0321000_34, Object obj) {
        long jLongValue;
        boolean z;
        Long lLIZIZ;
        boolean z2;
        Ref.ObjectRef objectRef;
        Ref.BooleanRef booleanRef;
        boolean z3;
        boolean z4;
        List mutableList;
        FragmentActivity activity;
        List mutableList2;
        List<? extends BaseMemberTagModel> list = (List) obj;
        if (list != null) {
            ((GroupMemberTagComponent2) aLambdaS2S0321000_34.l2).LJIJJLI(list, false);
            ((GroupMemberTagComponent2) aLambdaS2S0321000_34.l2).getClass();
        }
        final GroupMemberTagComponent2 groupMemberTagComponent2 = (GroupMemberTagComponent2) aLambdaS2S0321000_34.l2;
        boolean z5 = aLambdaS2S0321000_34.z4;
        int i = aLambdaS2S0321000_34.i5;
        boolean z6 = aLambdaS2S0321000_34.z3;
        List<? extends IMMember> list2 = (List) aLambdaS2S0321000_34.l1;
        Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3 = (Function3) aLambdaS2S0321000_34.l0;
        groupMemberTagComponent2.getClass();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        if (!C1717480ugZ.LIZ(groupMemberTagComponent2.g)) {
            z = false;
        } else {
            long j = groupMemberTagComponent2.f10560m - groupMemberTagComponent2.o;
            C1730350v1K c1730350v1KLIZIZ = C1730320v1H.LIZIZ();
            if (c1730350v1KLIZIZ != null && (lLIZIZ = c1730350v1KLIZIZ.LIZIZ()) != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 3600000;
            }
            if (j > jLongValue) {
                z = true;
            } else {
                z = false;
            }
        }
        if (groupMemberTagComponent2.f10560m - groupMemberTagComponent2.p > ((Number) ImFansValueTagInterval.LIZ.getValue()).longValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        final String strLJJJJZI = ConversationExtKt.LJJJJZI(groupMemberTagComponent2.h);
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        if (z5) {
            IMLog.i("request All");
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            boolean zLJJIII = GroupConfigsManager.LJJIII(groupMemberTagComponent2.h, i);
            String str = groupMemberTagComponent2.g;
            boolean z7 = groupMemberTagComponent2.r;
            if (list != null) {
                mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                mutableList2 = null;
            }
            groupMemberTagComponent2.LJIJI(str, strLJJJJZI, true, z7, zLJJIII, true, mutableList2, new ALambdaS1S0610000_12(booleanRef2, booleanRef3, (Ref.BooleanRef) objectRef2, (Ref.ObjectRef<String>) groupMemberTagComponent2, (GroupMemberTagComponent2) z6, (boolean) list2, (List<? extends IMMember>) function3, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 3));
        } else {
            objectRef2.element = "db";
            HashSet hashSet = new HashSet();
            if (list != null) {
                for (BaseMemberTagModel baseMemberTagModel : list) {
                    if (baseMemberTagModel.getSecUid() != null) {
                        String secUid = baseMemberTagModel.getSecUid();
                        Intrinsics.checkNotNull(secUid);
                        hashSet.add(secUid);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                IMContact iMContact = (IMContact) obj2;
                if (C1748690vUu.LIZ(iMContact.getSecUid()) && !CollectionsKt___CollectionsKt.contains(hashSet, iMContact.getSecUid())) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String secUid2 = ((IMContact) it.next()).getSecUid();
                if (secUid2 != null) {
                    arrayList2.add(secUid2);
                }
            }
            if (!arrayList2.isEmpty()) {
                objectRef2.element = "net";
                final String str2 = groupMemberTagComponent2.g;
                String strLIZLLL = UExKt.LIZLLL(arrayList2);
                boolean z8 = groupMemberTagComponent2.r;
                booleanRef = booleanRef2;
                objectRef = objectRef2;
                final ALambdaS1S0610000_12 aLambdaS1S0610000_12 = new ALambdaS1S0610000_12(booleanRef, (Ref.BooleanRef) groupMemberTagComponent2, (GroupMemberTagComponent2) booleanRef3, (Ref.BooleanRef) z6, (boolean) list2, (List<? extends IMMember>) objectRef, (Ref.ObjectRef<String>) function3, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 4);
                ImFansGroupActiveApi.LIZ.getClass();
                Observable<GroupMemberTagAdditionalModel> fansGroupActiveInfo = ImFansGroupActiveApi.Companion.LIZ().getFansGroupActiveInfo(str2, strLIZLLL, 1, Integer.valueOf(z8 ? 1 : 0), 0, null, Boolean.TRUE);
                if (groupMemberTagComponent2.d != null) {
                    activity = groupMemberTagComponent2.getActivity();
                } else {
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity instanceof FragmentActivity) {
                        activity = (FragmentActivity) topActivity;
                    } else {
                        activity = null;
                    }
                }
                final FragmentActivity fragmentActivity = activity;
                C1831510xeU.LIZJ(fansGroupActiveInfo, new ApiObserver<GroupMemberTagAdditionalModel>(fragmentActivity) { // from class: X.0usI
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onError(e);
                        aLambdaS1S0610000_12.invoke(null);
                    }

                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZJ(GroupMemberTagAdditionalModel groupMemberTagAdditionalModel) {
                        GroupMemberTagAdditionalModel groupMemberTagAdditionalModel2 = groupMemberTagAdditionalModel;
                        ArrayList arrayList3 = new ArrayList();
                        if (groupMemberTagAdditionalModel2 != null && groupMemberTagAdditionalModel2.status_code == 0) {
                            if (C1748690vUu.LIZIZ(groupMemberTagAdditionalModel2.LJJLIIIJLJLI())) {
                                List<GroupMemberActiveTagModel> listLJJLIIIJLJLI = groupMemberTagAdditionalModel2.LJJLIIIJLJLI();
                                Intrinsics.checkNotNull(listLJJLIIIJLJLI);
                                arrayList3.addAll(listLJJLIIIJLJLI);
                            }
                            if (C1748690vUu.LIZIZ(groupMemberTagAdditionalModel2.LJJLIIJ())) {
                                List<GroupMemberClubTagModel> listLJJLIIJ = groupMemberTagAdditionalModel2.LJJLIIJ();
                                Intrinsics.checkNotNull(listLJJLIIJ);
                                arrayList3.addAll(listLJJLIIJ);
                            }
                            if (C1748690vUu.LIZIZ(groupMemberTagAdditionalModel2.LJJLIIIJLLLLLLLZ())) {
                                List<GroupMemberFansValueTagModel> listLJJLIIIJLLLLLLLZ = groupMemberTagAdditionalModel2.LJJLIIIJLLLLLLLZ();
                                Intrinsics.checkNotNull(listLJJLIIIJLLLLLLLZ);
                                arrayList3.addAll(listLJJLIIIJLLLLLLLZ);
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                ((BaseMemberTagModel) it2.next()).setUpdateTime(Long.valueOf(jCurrentTimeMillis));
                            }
                            GroupMemberTagManager groupMemberTagManager = GroupMemberTagManager.LIZ;
                            String str3 = str2;
                            String str4 = strLJJJJZI;
                            groupMemberTagManager.getClass();
                            GroupMemberTagManager.LIZIZ(str3, str4, arrayList3, null, null, false);
                            groupMemberTagComponent2.LJIJJLI(arrayList3, false);
                            aLambdaS1S0610000_12.invoke(arrayList3);
                        }
                    }
                }, null);
                z3 = true;
            } else {
                objectRef = objectRef2;
                booleanRef = booleanRef2;
                booleanRef.element = true;
                z3 = true;
                groupMemberTagComponent2.LJIJ(true, booleanRef3.element, z6, list2, (String) objectRef.element, function3);
            }
            if (groupMemberTagComponent2.r && z) {
                z4 = true;
            } else {
                z4 = false;
            }
            GroupConfigsManager groupConfigsManager2 = GroupConfigsManager.LIZ;
            boolean zLJJIII2 = GroupConfigsManager.LJJIII(groupMemberTagComponent2.h, i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needSubscribeTag ");
            sb.append(zLJJIII2);
            sb.append(" needFansValueTag ");
            sb.append(z2);
            IMLog.i(StringBuilderCache.release(sb));
            if (!z4 && !zLJJIII2 && !z2) {
                booleanRef3.element = z3;
                groupMemberTagComponent2.LJIJ(booleanRef.element, z3, z6, list2, (String) objectRef.element, function3);
            } else {
                objectRef.element = "net";
                String str3 = groupMemberTagComponent2.g;
                if (list != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                } else {
                    mutableList = null;
                }
                groupMemberTagComponent2.LJIJI(str3, strLJJJJZI, false, z4, zLJJIII2, z2, mutableList, new ALambdaS1S0610000_12(booleanRef3, (Ref.BooleanRef) groupMemberTagComponent2, (GroupMemberTagComponent2) booleanRef, (Ref.BooleanRef) z6, (boolean) list2, (List<? extends IMMember>) objectRef, (Ref.ObjectRef<String>) function3, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 5));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0321000_34(GroupMemberTagComponent2 groupMemberTagComponent2, GroupMemberTagComponent2 groupMemberTagComponent22, boolean z, int i, boolean z2, List<? extends IMMember> list, Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = groupMemberTagComponent2;
        this.z4 = groupMemberTagComponent22;
        this.i5 = z ? 1 : 0;
        this.z3 = i;
        this.l1 = z2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0321000_34(GroupMemberTagComponent groupMemberTagComponent, GroupMemberTagComponent groupMemberTagComponent2, boolean z, int i, boolean z2, List<? extends IMMember> list, Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = groupMemberTagComponent;
        this.z4 = groupMemberTagComponent2;
        this.i5 = z ? 1 : 0;
        this.z3 = i;
        this.l1 = z2;
        this.l0 = list;
    }
}
