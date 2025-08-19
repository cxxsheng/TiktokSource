package kotlin.jvm.internal;

import X.AbstractC380560EpH;
import X.C378650EmC;
import X.C379460EnV;
import X.C396430FZm;
import X.C396530FZw;
import X.InterfaceC379550Ene;
import X.InterfaceC379770Eo0;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS76S0210000_8 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S0210000_8 aLambdaS76S0210000_8) {
        if (aLambdaS76S0210000_8.z2) {
            ((CallingInviteFiendBottomSheetFragmentV2) aLambdaS76S0210000_8.l1).uW((ArrayList) aLambdaS76S0210000_8.l0);
        }
        CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV2 = (CallingInviteFiendBottomSheetFragmentV2) aLambdaS76S0210000_8.l1;
        callingInviteFiendBottomSheetFragmentV2.vW(new ALambdaS839S0100000_8(callingInviteFiendBottomSheetFragmentV2, 248));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS76S0210000_8 aLambdaS76S0210000_8) {
        ((GroupMemberFansViewModel) aLambdaS76S0210000_8.l1).i.setValue((List) aLambdaS76S0210000_8.l0);
        ((GroupMemberFansViewModel) aLambdaS76S0210000_8.l1).jl1((List) aLambdaS76S0210000_8.l0, aLambdaS76S0210000_8.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS76S0210000_8 aLambdaS76S0210000_8) {
        return UCDataGetter.LIZ(UCTable.FRIEND, (C379460EnV) aLambdaS76S0210000_8.l1, new ALambdaS79S0110000_8(aLambdaS76S0210000_8.z2, (boolean) aLambdaS76S0210000_8.l0, (List<String>) 9));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS76S0210000_8 aLambdaS76S0210000_8) {
        List<IMContact> arrayList;
        List<IMContact> value = ((GroupMemberFansViewModel) aLambdaS76S0210000_8.l1).i.getValue();
        if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        Collection<? extends IMContact> arrayList2 = (List) aLambdaS76S0210000_8.l0;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList<>();
        }
        arrayList.addAll(arrayList2);
        ((GroupMemberFansViewModel) aLambdaS76S0210000_8.l1).i.setValue(arrayList);
        ((GroupMemberFansViewModel) aLambdaS76S0210000_8.l1).gl1(arrayList, aLambdaS76S0210000_8.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS76S0210000_8 aLambdaS76S0210000_8) {
        if (((Fragment) aLambdaS76S0210000_8.l0) != null) {
            Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
            return C396430FZm.LIZ().LIZLLL(((C396530FZw) aLambdaS76S0210000_8.l1).l, UserActiveFetchScene.SELECT_FRIEND_PULL, (Fragment) aLambdaS76S0210000_8.l0, aLambdaS76S0210000_8.z2);
        }
        Lazy<ImUserActiveServiceImpl> lazy2 = ImUserActiveServiceImpl.LIZ;
        ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
        C396530FZw c396530FZw = (C396530FZw) aLambdaS76S0210000_8.l1;
        return imUserActiveServiceImplLIZ.LJII(c396530FZw.l, UserActiveFetchScene.SHARE_PULL, c396530FZw.itemView.getContext(), aLambdaS76S0210000_8.z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS76S0210000_8 aLambdaS76S0210000_8) {
        LocalizeDataNetScene localizeDataNetScene;
        if (aLambdaS76S0210000_8.z2) {
            localizeDataNetScene = LocalizeDataNetScene.FullSync;
        } else {
            localizeDataNetScene = LocalizeDataNetScene.IncreaseSync;
        }
        C378650EmC c378650EmC = new C378650EmC("", localizeDataNetScene, null);
        InterfaceC379770Eo0 interfaceC379770Eo0LIZLLL = ((InterfaceC379550Ene) aLambdaS76S0210000_8.l1).LIZLLL("");
        List listEmptyList = (List) aLambdaS76S0210000_8.l0;
        if (!(listEmptyList instanceof List) || listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        interfaceC379770Eo0LIZLLL.LIZJ(listEmptyList, c378650EmC);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS76S0210000_8 r4) {
        /*
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel r1 = (com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel) r1
            boolean r0 = r4.z2
            r1.w = r0
            java.lang.Object r1 = r4.l0
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L3e
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L1d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.profile.model.User r1 = (com.ss.android.ugc.aweme.profile.model.User) r1
            com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r0 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
            com.ss.android.ugc.aweme.im.service.model.IMUser r1 = r0.fromUser(r1)
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r3.add(r1)
            goto L1d
        L38:
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r3)
            if (r2 != 0) goto L43
        L3e:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L43:
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel r0 = (com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel) r0
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>> r0 = r0.g
            r0.setValue(r2)
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel r1 = (com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel) r1
            boolean r0 = r4.z2
            r1.gl1(r2, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS76S0210000_8.invoke$1(kotlin.jvm.internal.ALambdaS76S0210000_8):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS76S0210000_8 aLambdaS76S0210000_8) {
        List<IMContact> mutableList;
        ((GroupMemberFansViewModel) aLambdaS76S0210000_8.l1).w = aLambdaS76S0210000_8.z2;
        List list = (List) aLambdaS76S0210000_8.l0;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMUser iMUserFromUser = IMUser.Companion.fromUser((User) it.next());
                Intrinsics.checkNotNull(iMUserFromUser, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact");
                arrayList.add(iMUserFromUser);
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            mutableList = null;
        }
        ((GroupMemberFansViewModel) aLambdaS76S0210000_8.l1).g.setValue(mutableList);
        ((GroupMemberFansViewModel) aLambdaS76S0210000_8.l1).jl1(mutableList, aLambdaS76S0210000_8.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS76S0210000_8 aLambdaS76S0210000_8) {
        Map mapLJI = ((IBaseDao) aLambdaS76S0210000_8.l0).LJI((List) aLambdaS76S0210000_8.l1);
        if (!aLambdaS76S0210000_8.z2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapLJI.entrySet()) {
                if (!((AbstractC380560EpH) entry.getValue()).LIZJ) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
        return mapLJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS76S0210000_8(IBaseDao iBaseDao, IBaseDao<AbstractC380560EpH> iBaseDao2, List<String> list, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = iBaseDao;
        this.l1 = iBaseDao2;
        this.z2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS76S0210000_8(GroupMemberFansViewModel groupMemberFansViewModel, GroupMemberFansViewModel groupMemberFansViewModel2, boolean z, List<User> list) {
        super(0);
        this.$t = list;
        this.l1 = groupMemberFansViewModel;
        this.z2 = groupMemberFansViewModel2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS76S0210000_8(GroupMemberFansViewModel groupMemberFansViewModel, GroupMemberFansViewModel groupMemberFansViewModel2, List<IMContact> list, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = groupMemberFansViewModel;
        this.l0 = groupMemberFansViewModel2;
        this.z2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0210000_8(Fragment fragment, C396530FZw c396530FZw, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = c396530FZw;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS76S0210000_8(C379460EnV c379460EnV, C379460EnV c379460EnV2, boolean z, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = c379460EnV;
        this.z2 = c379460EnV2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS76S0210000_8(boolean z, boolean z2, CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV2, ArrayList<String> arrayList) {
        super(0);
        this.$t = arrayList;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = callingInviteFiendBottomSheetFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS76S0210000_8(boolean z, boolean z2, InterfaceC379550Ene<?, ?> interfaceC379550Ene, List<? extends AbstractC380560EpH> list) {
        super(0);
        this.$t = list;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = interfaceC379550Ene;
    }
}
