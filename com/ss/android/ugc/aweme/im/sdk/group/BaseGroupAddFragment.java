package com.ss.android.ugc.aweme.im.sdk.group;

import X.C0FF8;
import X.C0FQE;
import X.C1745020vOz;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1854550yFe;
import X.InterfaceC1836980xnJ;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class BaseGroupAddFragment extends BaseSelectFragment<RelationMemberListViewModel> {
    public String s;

    @Override // X.AbstractC1866010yY8
    public String CV() {
        return "BaseGroupAddFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/BaseGroupAddFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseGroupAddFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public String getTitle() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onSearchViewClickGetFocus() {
        C1848800y6N.LJJIJIL();
    }

    public void jW(boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(220);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public final List<String> lW(List<? extends IMContact> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (IMContact iMContact : list) {
                if (iMContact instanceof IMUser) {
                    String uid = ((IMUser) iMContact).getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    arrayList.add(uid);
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    /* renamed from: hW, reason: merged with bridge method [inline-methods] */
    public RelationMemberListViewModel IV(LifecycleOwner lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(213);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aFLambdaS360S0000000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of((FragmentActivity) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aFLambdaS360S0000000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (RelationMemberListViewModel) viewModel;
    }

    public final void oW(List<? extends Member> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Member member : list) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(member.getUid());
                c0ff8.LIZ.LIZIZ = member.getSecUid();
                c0ff8.LIZ.LJ = "GroupMemberAdd-updateSelectedState";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
                if (iMUserLJJIFFI != null) {
                    List<? extends IMContact> list2 = UV().K;
                    Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type java.util.ArrayList<com.ss.android.ugc.aweme.im.service.model.IMContact>");
                    ((ArrayList) list2).add(iMUserLJJIFFI);
                    arrayList.add(iMUserLJJIFFI);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        UV().Gl1(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair kW(com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo r3, java.util.List r4) {
        /*
            if (r3 == 0) goto L2a
            java.lang.Integer r0 = r3.getStatusCode()
            if (r0 == 0) goto L1a
            int r1 = r0.intValue()
            r0 = 7508(0x1d54, float:1.0521E-41)
            if (r1 != r0) goto L1a
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.String r0 = "member_agree"
            r2.<init>(r1, r0)
            return r2
        L1a:
            java.lang.Integer r0 = r3.getStatusCode()
            if (r0 == 0) goto L2a
            int r1 = r0.intValue()
            r0 = 7534(0x1d6e, float:1.0557E-41)
            if (r1 != r0) goto L2a
            r0 = 1
            goto L2b
        L2a:
            r0 = 0
        L2b:
            java.lang.String r2 = "member_threshold"
            if (r0 == 0) goto L37
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r2)
            return r1
        L37:
            if (r3 == 0) goto L54
            java.lang.Integer r0 = r3.getStatusCode()
            if (r0 == 0) goto L4f
            int r1 = r0.intValue()
            r0 = 7602(0x1db2, float:1.0653E-41)
            if (r1 != r0) goto L4f
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r2)
            return r1
        L4f:
            java.util.List r0 = r3.getInvalidMembers()
            goto L55
        L54:
            r0 = 0
        L55:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.size()
            int r0 = r4.size()
            java.lang.String r2 = "group_agree"
            if (r1 != r0) goto L6c
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r2)
            return r1
        L6c:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.<init>(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment.kW(com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo, java.util.List):kotlin.Pair");
    }

    public final void nW(String str, List<Long> blockList, List<? extends IMContact> userAddList) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(blockList, "blockList");
        Intrinsics.checkNotNullParameter(userAddList, "userAddList");
        Iterator<T> it = blockList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(jLongValue);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "GroupMemberAdd-updateBlockedState";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS892S0100000_8(this, ReportExperiment.MASK_REPORT));
        }
        List<IMContact> value = UV().f1555m.getValue();
        boolean z = true;
        if (value != null) {
            arrayList = new ArrayList();
            for (Object obj : value) {
                if (!UV().xl1().contains(obj)) {
                    arrayList.add(obj);
                }
            }
            UV().f1555m.postValue(arrayList);
        } else {
            arrayList = null;
        }
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        if (str == null) {
            str = "";
        }
        if (arrayList == null || !arrayList.isEmpty()) {
            z = false;
        }
        C1848800y6N.LJJJJJ(strLIZ, str, blockList, z);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void latestSelectContactCallback(IMContact iMContact, int i, boolean z, boolean z2) {
        String str;
        if (z) {
            if (z2) {
                str = "select";
            } else {
                str = "cancel";
            }
            C1848800y6N.LJJIJL(i, str);
        }
    }

    public final void mW(String message, final List<? extends IMContact> contactList, final boolean z, final String type, final Function2<? super Integer, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(type, "type");
        final Context context = getContext();
        if (context == null) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(message);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11433b, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment$showInvitationDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                FragmentActivity activity;
                num.intValue();
                Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
                List<String> listLW = this.this$0.lW(contactList);
                String str = this.this$0.s;
                if (str != null && str.length() != 0 && listLW != null && !((ArrayList) listLW).isEmpty()) {
                    InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                    String str2 = this.this$0.s;
                    Intrinsics.checkNotNull(str2);
                    interfaceC1836980xnJJoin.LJIIIZ(str2, listLW, false, 0, null, null);
                    String str3 = type;
                    List<IMContact> list = contactList;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (IMContact iMContact : list) {
                        Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                        arrayList.add(iMContact);
                    }
                    this.this$0.getClass();
                    C1854550yFe.LJJLIIIJLJLI("add", str3, "confirm", null, arrayList);
                    Function2<Integer, Boolean, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(1, Boolean.valueOf(z));
                    } else {
                        C1745020vOz.LJII(context, R.string.__res_0x7f11412e, 0, 12);
                        if (z && (activity = this.this$0.getActivity()) != null) {
                            activity.setResult(220);
                        }
                        FragmentActivity activity2 = this.this$0.getActivity();
                        if (activity2 != null) {
                            activity2.finish();
                        }
                    }
                } else {
                    Function2<Integer, Boolean, Unit> function23 = function2;
                    if (function23 != null) {
                        function23.invoke(-1, Boolean.valueOf(z));
                    }
                }
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f113bee, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.BaseGroupAddFragment$showInvitationDialog$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
                Function2<Integer, Boolean, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(0, Boolean.FALSE);
                }
                String str = type;
                List<IMContact> list = contactList;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (IMContact iMContact : list) {
                    Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                    arrayList.add(iMContact);
                }
                this.getClass();
                C1854550yFe.LJJLIIIJLJLI("add", str, "cancel", null, arrayList);
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.show();
    }
}
