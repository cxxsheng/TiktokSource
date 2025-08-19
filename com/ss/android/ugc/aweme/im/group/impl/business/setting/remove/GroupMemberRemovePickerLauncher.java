package com.ss.android.ugc.aweme.im.group.impl.business.setting.remove;

import X.C0FE6;
import X.C0FEA;
import X.C0FEP;
import X.C0FEQ;
import X.C0LU9;
import X.C0LUG;
import X.C0LUI;
import X.C0LUN;
import X.C0LUP;
import X.C0MQE;
import X.C0MQH;
import X.C0MQR;
import X.C0MQV;
import X.C0MR6;
import X.C0MR9;
import X.C1101600efD;
import X.C1123620fEj;
import X.C1723450uqC;
import X.C1749600vWN;
import X.C1749610vWO;
import X.C1841170xu4;
import X.C1841250xuC;
import X.C1841710xuw;
import X.C1841790xv4;
import X.C1842130xvc;
import X.C1842140xvd;
import X.C1843580xxx;
import X.C1843620xy1;
import X.C1866710yZG;
import X.C375610EhI;
import X.C555560Ljr;
import X.C568800MCl;
import X.C572400MQh;
import X.C572480MQp;
import X.C817760Vvn;
import X.InterfaceC1841320xuJ;
import X.InterfaceC572490MQq;
import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.ImGroupRemoveNotFollowOwnerSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.GroupMemberRemovePickerLauncher;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.render.GroupMemberRemoveCellRender;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonRoleConverter;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonSearchEmptyViewFactoryKt;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonSorter;
import com.ss.android.ugc.aweme.im.picker.ChangeType;
import com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter;
import com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter;
import com.ss.android.ugc.aweme.im.picker.data.processor.provider.FilterScope;
import com.ss.android.ugc.aweme.im.picker.params.SearchType;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS351S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes31.dex */
public final class GroupMemberRemovePickerLauncher extends C1841170xu4 {
    public final String d;
    public final C0FEP e;
    public final Map<String, String> f;
    public final MutableStateFlow<C0MQH> g;
    public final Conversation h;
    public final GroupMemberCommonDataSource i;

    @Override // X.C1841170xu4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1841170xu4
    public final InterfaceC1841320xuJ LJIIJ() {
        return new InterfaceC1841320xuJ() { // from class: X.0xu6
            @Override // X.InterfaceC1841320xuJ
            public final InterfaceC1841800xv5 LIZJ() {
                return null;
            }

            @Override // X.InterfaceC1841320xuJ
            public final C0MQ5 LJ() {
                return null;
            }

            @Override // X.InterfaceC1841320xuJ
            public final InterfaceC1101400eet LIZIZ() {
                final GroupMemberRemovePickerLauncher groupMemberRemovePickerLauncher = this.LIZ;
                return new InterfaceC1101400eet() { // from class: X.0xux
                    @Override // X.InterfaceC1101400eet
                    public final void LIZIZ(C572400MQh tabPage) {
                        Intrinsics.checkNotNullParameter(tabPage, "tabPage");
                        groupMemberRemovePickerLauncher.LJJ(tabPage, "group_member_filter_show");
                    }

                    @Override // X.InterfaceC1101400eet
                    public final void LIZ(C572400MQh tabPage, boolean z) {
                        Intrinsics.checkNotNullParameter(tabPage, "tabPage");
                        if (z) {
                            groupMemberRemovePickerLauncher.LJJ(tabPage, "group_member_filter_click");
                        }
                    }
                };
            }

            @Override // X.InterfaceC1841320xuJ
            public final void LJII(InterfaceC1838040xp1 pickerContext) {
                Intrinsics.checkNotNullParameter(pickerContext, "pickerContext");
            }

            @Override // X.InterfaceC1841320xuJ
            public final void LJFF(List<C1842120xvb> selectedDataList) {
                C0MQH c0mqh;
                Intrinsics.checkNotNullParameter(selectedDataList, "selectedDataList");
                GroupMemberRemovePickerLauncher groupMemberRemovePickerLauncher = this.LIZ;
                MutableStateFlow<C0MQH> mutableStateFlow = groupMemberRemovePickerLauncher.g;
                CoroutineScope coroutineScope = groupMemberRemovePickerLauncher.c;
                if (selectedDataList.isEmpty()) {
                    c0mqh = new C0MQH(C0FEA.LIZ(R.string.__res_0x7f1141d8), false);
                } else {
                    c0mqh = new C0MQH(C0FEA.LIZIZ(R.string.__res_0x7f1141d9, Integer.valueOf(selectedDataList.size())), true);
                }
                CommonExtKt.LIZIZ(mutableStateFlow, coroutineScope, c0mqh);
            }
        };
    }

    @Override // X.C1841170xu4
    public final C0MR9 LJIIJJI() {
        return new GroupMemberRemoveCellRender(this.d, this.e.LIZ);
    }

    @Override // X.C1841170xu4
    public final C0MR6 LJIILJJIL() {
        C0MR6 c0mr6 = new C0MR6();
        c0mr6.LIZ = false;
        return c0mr6;
    }

    @Override // X.C1841170xu4
    public final C0MQR LJIILL() {
        final int i = this.e.LIZ;
        return new C0MQV(i) { // from class: X.0MQU
            public final int LJFF;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                C0MQW c0mqw = new C0MQX().LIZ;
                c0mqw.LIZ = true;
                super(c0mqw);
                this.LJFF = i;
            }

            @Override // X.C0MQV, com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender, X.C0MQR
            public final Map<String, C0MQN> LJ(List<C1842120xvb> modelList) {
                Intrinsics.checkNotNullParameter(modelList, "modelList");
                Map<String, C0MQN> mapLJ = super.LJ(modelList);
                mapLJ.put("select_all", new C0MQN("select_all", C1740710vI2.LIZJ().getString(R.string.__res_0x7f114931), new C0MQP(true), 4));
                return mapLJ;
            }

            @Override // com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender, X.C0MQR
            public final void LIZJ(Context context, C0MQN headInfo) {
                int size;
                List<C1842120xvb> listLIZJ;
                InterfaceC555920LkR interfaceC555920LkRLIZ;
                InterfaceC1838040xp1 interfaceC1838040xp1;
                Context context2;
                InterfaceC555920LkR interfaceC555920LkRLIZ2;
                List<C1842120xvb> listLIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(headInfo, "headInfo");
                InterfaceC1838040xp1 interfaceC1838040xp12 = this.LIZ;
                if (interfaceC1838040xp12 == null) {
                    return;
                }
                if (!headInfo.LIZJ && this.LJFF >= 0) {
                    InterfaceC555920LkR interfaceC555920LkRLIZ3 = interfaceC1838040xp12.LIZ();
                    if (interfaceC555920LkRLIZ3 != null && (listLIZ = interfaceC555920LkRLIZ3.LIZ()) != null) {
                        size = listLIZ.size();
                    } else {
                        size = 0;
                    }
                    InterfaceC1838040xp1 interfaceC1838040xp13 = this.LIZ;
                    if (interfaceC1838040xp13 != null && (interfaceC555920LkRLIZ2 = interfaceC1838040xp13.LIZ()) != null) {
                        listLIZJ = interfaceC555920LkRLIZ2.LIZJ(headInfo.LIZ);
                    } else {
                        listLIZJ = null;
                    }
                    Intrinsics.checkNotNull(listLIZJ, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.im.picker.PickerListUIModel>");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLIZJ) {
                        if (true ^ ((C1842120xvb) obj).LJ) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.size() + size >= this.LJFF && (interfaceC1838040xp1 = this.LIZ) != null && (context2 = interfaceC1838040xp1.context()) != null) {
                        C1745020vOz.LJIIIIZZ(context2, context2.getString(R.string.__res_0x7f11443a, Integer.valueOf(this.LJFF)), 0, 12);
                    }
                    if (size >= this.LJFF) {
                        return;
                    }
                    int size2 = arrayList.size() + size;
                    int i2 = this.LJFF;
                    if (size2 <= i2) {
                        super.LIZJ(context, headInfo);
                        return;
                    }
                    List<C1842120xvb> listSubList = arrayList.subList(0, i2 - size);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                    for (C1842120xvb c1842120xvb : listSubList) {
                        c1842120xvb.LJ = true;
                        arrayList2.add(new C0MQ6(c1842120xvb, "GroupMemberRemoveSectionHeaderRender", ChangeType.CHECK_STATE));
                    }
                    InterfaceC1838040xp1 interfaceC1838040xp14 = this.LIZ;
                    if (interfaceC1838040xp14 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp14.LIZ()) != null) {
                        interfaceC555920LkRLIZ.LIZIZ(arrayList2);
                        return;
                    }
                    return;
                }
                super.LIZJ(context, headInfo);
            }
        };
    }

    @Override // X.C1841170xu4
    public final C1841250xuC LJIJI() {
        C1841250xuC c1841250xuC = new C1841250xuC(null, null, null, null, 1023);
        c1841250xuC.LIZLLL = null;
        return c1841250xuC;
    }

    @Override // X.C1841170xu4
    public final Map<String, String> LJIILLIIL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("page", "GroupMemberRemovePickerLauncher");
        linkedHashMap.putAll(this.f);
        return linkedHashMap;
    }

    @Override // X.C1841170xu4
    public final C1843620xy1 LJIJJ() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114bd6);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return new C1843620xy1(strLJFF, new InterfaceC572490MQq() { // from class: X.0xor
            public final MutableStateFlow LIZ;

            @Override // X.InterfaceC572490MQq
            public final MutableStateFlow getStyle() {
                return this.LIZ;
            }

            {
                this.LIZ = this.LIZIZ.g;
            }

            @Override // X.InterfaceC572490MQq
            public final void LIZ(InterfaceC1838040xp1 interfaceC1838040xp1, List<C1842120xvb> selectedList) {
                Context contextLIZJ;
                Intrinsics.checkNotNullParameter(selectedList, "selectedList");
                GroupMemberRemovePickerLauncher groupMemberRemovePickerLauncher = this.LIZIZ;
                groupMemberRemovePickerLauncher.getClass();
                if (interfaceC1838040xp1 == null || (contextLIZJ = interfaceC1838040xp1.context()) == null) {
                    contextLIZJ = C1740710vI2.LIZJ();
                }
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextLIZJ);
                duxAlertDialogBuilder.title(R.string.__res_0x7f114364);
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f113bee, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f113d5f, new ALambdaS351S0300000_36(groupMemberRemovePickerLauncher, (GroupMemberRemovePickerLauncher) interfaceC1838040xp1, (InterfaceC1838040xp1) selectedList, (List<C1842120xvb>) 3));
                duxAlertDialogBuilder.show();
            }
        }, null, null, 508);
    }

    @Override // X.C1841170xu4
    public final C1841790xv4 LJIILIIL() {
        C1841790xv4 c1841790xv4 = new C1841790xv4();
        C572480MQp c572480MQp = new C572480MQp();
        c572480MQp.LIZIZ = AFLambdaS426S0000000_13.get$arr$(34);
        c1841790xv4.LIZ = c572480MQp;
        C572480MQp c572480MQp2 = new C572480MQp();
        c572480MQp2.LIZ = GroupMemberCommonSearchEmptyViewFactoryKt.LIZ;
        c1841790xv4.LIZIZ = c572480MQp2;
        return c1841790xv4;
    }

    @Override // X.C1841170xu4
    public final C1843580xxx LJIJ() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11469e);
        SearchType searchType = SearchType.WIDEN;
        C1841710xuw c1841710xuw = new C1841710xuw(true, 1);
        final GroupMemberCommonDataSource groupMemberCommonDataSource = this.i;
        return new C1843580xxx(searchType, null, strLJFF, true, c1841710xuw, null, CollectionsKt__CollectionsJVMKt.listOf(new C0LUN(new C0LUP<IMMember>(groupMemberCommonDataSource) { // from class: X.0MRS
            public final GroupMemberCommonDataSource LIZ;

            @Override // X.C0LUP
            public final void onInit() {
            }

            @Override // X.C0LUP
            public final void onRelease() {
            }

            {
                Intrinsics.checkNotNullParameter(groupMemberCommonDataSource, "allMemberDataSource");
                this.LIZ = groupMemberCommonDataSource;
            }

            @Override // X.C0LUP
            public final Object LIZ(int i, String str, long j, Continuation continuation) {
                return this.LIZ.LIZ(i, str, j, continuation);
            }
        }, null, GroupMemberCommonRoleConverter.LIZIZ, 22)), false, 7446);
    }

    @Override // X.C1841170xu4
    public final C0MQE LJIIZILJ() {
        Set of;
        ArrayList arrayList = new ArrayList();
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11469b);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        GroupMemberCommonDataSource groupMemberCommonDataSource = this.i;
        Set of2 = SetsKt__SetsJVMKt.setOf(Long.valueOf(C568800MCl.LIZLLL()));
        if (ConversationExtKt.LLILL(this.h)) {
            of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(GroupRole.MANAGER.getValue()), Integer.valueOf(GroupRole.ORDINARY.getValue())});
        } else {
            of = SetsKt__SetsJVMKt.setOf(Integer.valueOf(GroupRole.ORDINARY.getValue()));
        }
        int i = 2;
        arrayList.add(new C572400MQh(strLJFF, CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(groupMemberCommonDataSource, new C555560Ljr(of2, of), new GroupMemberCommonSorter(GroupMemberCommonSorter.SortType.ROLE), GroupMemberCommonRoleConverter.LIZIZ, 0, 0, 112)), null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_type", 0)), 4));
        C1101600efD c1101600efD = new C1101600efD(this.i);
        CombineConverter combineConverter = new CombineConverter(new C1842140xvd(this.i), new C1842130xvc(AFLambdaS367S0000000_13.get$arr$(148)));
        List<C0FEQ> list = this.e.LIZIZ;
        if (list != null) {
            for (C0FEQ c0feq : list) {
                String strLIZIZ = c0feq.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                C375610EhI c375610EhI = new C375610EhI(this.d, Integer.valueOf(c0feq.LIZ()));
                C0LU9[] c0lu9Arr = new C0LU9[i];
                c0lu9Arr[0] = new C0LUI(FilterScope.PAGE, AFLambdaS394S0000000_36.get$arr$(63));
                c0lu9Arr[1] = c1101600efD;
                arrayList.add(new C572400MQh(strLIZIZ, CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(c375610EhI, new CombineFilter(CollectionsKt__CollectionsKt.listOf((Object[]) c0lu9Arr)), null, combineConverter, 0, 0, 116)), null, MapsKt__MapsKt.mapOf(TuplesKt.to("page_type", 1), TuplesKt.to("inactive_days", Integer.valueOf(c0feq.LIZ()))), 4));
                i = 2;
            }
        }
        if (((Boolean) ImGroupRemoveNotFollowOwnerSetting.LIZ.getValue()).booleanValue() && ConversationExtKt.LLILL(this.h)) {
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f113d8c);
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
            arrayList.add(new C572400MQh(strLJFF2, CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(new C0FE6(this.d), null, null, new C1842130xvc(AFLambdaS367S0000000_13.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), 0, 0, 118)), null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_type", Integer.valueOf(i))), 4));
        }
        return new C0MQE(CollectionsKt__CollectionsKt.mutableListOf(new C1123620fEj("", arrayList)), null, 14);
    }

    public final void LJJ(C572400MQh c572400MQh, String str) {
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<?, ?> map = c572400MQh.LIZIZ;
        String strRelease = null;
        if (map != null && (obj = map.get("page_type")) != null) {
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        strRelease = iIntValue != 2 ? "" : "unfollowed";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unvisited_for_");
                        Map<?, ?> map2 = c572400MQh.LIZIZ;
                        if (map2 != null) {
                            strRelease = map2.get("inactive_days");
                        }
                        sb.append(strRelease);
                        sb.append("days");
                        strRelease = StringBuilderCache.release(sb);
                    }
                } else {
                    strRelease = "all";
                }
            }
        }
        linkedHashMap.put("filter_type", strRelease);
        linkedHashMap.putAll(this.f);
        C1866710yZG.LJFF(str, linkedHashMap);
    }

    public GroupMemberRemovePickerLauncher(String conversationId, C0FEP groupMemberRemoveConfig, Map<String, String> commonMobParams) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(groupMemberRemoveConfig, "groupMemberRemoveConfig");
        Intrinsics.checkNotNullParameter(commonMobParams, "commonMobParams");
        this.d = conversationId;
        this.e = groupMemberRemoveConfig;
        this.f = commonMobParams;
        this.g = StateFlowKt.MutableStateFlow(new C0MQH(C0FEA.LIZ(R.string.__res_0x7f1141d8), false));
        this.h = C1723450uqC.LIZ().LJII(conversationId);
        C1749600vWN c1749600vWN = new C1749610vWO().LIZ;
        c1749600vWN.LIZ = conversationId;
        c1749600vWN.LIZJ = false;
        this.i = new GroupMemberCommonDataSource(c1749600vWN);
    }
}
