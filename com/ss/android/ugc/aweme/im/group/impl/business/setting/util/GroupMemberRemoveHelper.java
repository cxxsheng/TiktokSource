package com.ss.android.ugc.aweme.im.group.impl.business.setting.util;

import X.C0FDP;
import X.C0FEJ;
import X.C0FEK;
import X.C0FEP;
import X.C0FEQ;
import X.C0FYY;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1833720xi3;
import X.C1839270xr0;
import X.C1866710yZG;
import X.C375230Egg;
import X.C375930Eho;
import X.C375960Ehr;
import X.C375970Ehs;
import X.C383870Euc;
import X.C390640FDf;
import X.C390720FDn;
import X.C817760Vvn;
import X.InterfaceC1359105Dm;
import X.InterfaceC2166408Tz;
import X.InterfaceC375460Eh3;
import X.InterfaceC375920Ehn;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository;
import com.ss.android.ugc.aweme.im.contactpicker.repository.InactiveMembersRepository;
import com.ss.android.ugc.aweme.im.contactpicker.repository.NotFollowGroupOwnerRepository;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPrivateChatFromGroupMobOpt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImPickerGroupAbExp;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.ImGroupRemoveNotFollowOwnerSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.GroupMemberRemovePickerLauncher;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.render.GroupMemberRemoveCellTagRender;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupMemberRemoveHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public final class GroupMemberRemoveHelper implements ByteXGenericLifecycleObserver {
    public final String a;
    public final Lazy b;
    public final Map<String, String> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final GroupMemberRemoveViewModel LIZ() {
        return (GroupMemberRemoveViewModel) this.b.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default(LIZ(), null, 1, null);
    }

    public GroupMemberRemoveHelper(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.a = conversationId;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 227));
        this.c = new LinkedHashMap();
    }

    public static void LIZLLL(int i, Context context) {
        C1745020vOz.LJIIIIZZ(context, context.getString(R.string.__res_0x7f11443a, Integer.valueOf(i)), 0, 12);
    }

    public final void LIZIZ(String str, C383870Euc c383870Euc) {
        String strRelease;
        Pair[] pairArr = new Pair[1];
        InterfaceC375460Eh3 interfaceC375460Eh3 = c383870Euc.LIZJ;
        if (interfaceC375460Eh3 instanceof AllRemovableMembersRepository) {
            strRelease = "all";
        } else if (interfaceC375460Eh3 instanceof InactiveMembersRepository) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unvisited_for_");
            sb.append(((InactiveMembersRepository) interfaceC375460Eh3).d);
            sb.append("days");
            strRelease = StringBuilderCache.release(sb);
        } else if (interfaceC375460Eh3 instanceof NotFollowGroupOwnerRepository) {
            strRelease = "unfollowed";
        } else {
            strRelease = "";
        }
        pairArr[0] = TuplesKt.to("filter_type", strRelease);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(this.c);
        C1866710yZG.LJFF(str, mapMutableMapOf);
    }

    /* JADX WARN: Type inference failed for: r0v59, types: [X.0FEO] */
    /* JADX WARN: Type inference failed for: r6v3, types: [X.0FEL] */
    public final void LIZJ(FragmentActivity activity, Map<String, String> map) throws NumberFormatException {
        Integer numValueOf;
        int i;
        Member member;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        if (!ConversationExtKt.LLIIII(conversationLJII)) {
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "GroupMemberRemovePageHelper conversation invalid");
            return;
        }
        Integer[] numArr = {Integer.valueOf(GroupRole.OWNER.getValue()), Integer.valueOf(GroupRole.MANAGER.getValue())};
        String str = null;
        if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        if (!ArraysKt___ArraysKt.contains(numArr, numValueOf)) {
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "GroupMemberRemovePageHelper cur user is not owner or manager");
            return;
        }
        if (!ConversationExtKt.LLILZ(conversationLJII)) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "GroupMemberRemovePageHelper not public group, open old page", null);
            C1839270xr0 c1839270xr0 = C1839270xr0.LIZIZ;
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(15, null);
            String str2 = this.a;
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.A = str2;
            enterRelationParams.D = 230;
            c1839270xr0.LIZLLL(activity, enterRelationParams);
            return;
        }
        String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
        if (strLJJLIIIJLLLLLLLZ == null) {
            strLJJLIIIJLLLLLLLZ = "";
        }
        Map ext = C1833720xi3.LIZLLL(strLJJLIIIJLLLLLLLZ, "39");
        if (ext == null) {
            ext = MapsKt__MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(ext, "ext");
        C0FEP c0fep = new C0FEP();
        String str3 = (String) ext.get("batch_remove_participant_max_length");
        if (str3 != null) {
            i = Integer.parseInt(str3);
        } else {
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        c0fep.LIZ = i;
        List<C0FEQ> listLJIILIIL = GsonUtil.LJIILIIL((String) ext.get("not_enter_group_button_config"), C0FEQ[].class);
        c0fep.LIZIZ = listLJIILIIL;
        if (listLJIILIIL != null && !listLJIILIIL.isEmpty()) {
            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.a);
            Map<String, String> map2 = this.c;
            map2.put("chat_type", "group");
            map2.put("conversation_id", this.a);
            map2.put("group_category", ConversationExtKt.LJJJI(conversationLJII2));
            map2.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII2));
            map2.put("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII2));
            if (map != null) {
                str = map.get("enter_from");
            }
            map2.put("enter_from", str);
            if (((Boolean) ImPickerGroupAbExp.LIZ.getValue()).booleanValue()) {
                new GroupMemberRemovePickerLauncher(this.a, c0fep, this.c).LJIIIIZZ(activity);
                return;
            }
            Conversation conversationLJII3 = C1723450uqC.LIZ().LJII(this.a);
            AllRemovableMembersRepository allRemovableMembersRepository = new AllRemovableMembersRepository(c0fep.LIZ, this.a, LIZ().c);
            GroupMemberCommonCellAvatarRender groupMemberCommonCellAvatarRender = new GroupMemberCommonCellAvatarRender(new InterfaceC2166408Tz() { // from class: X.0FEY
                @Override // X.InterfaceC2166408Tz
                public final void LIZ(Context context, IMContact contact) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(contact, "contact");
                    if (IMPrivateChatFromGroupMobOpt.LIZ()) {
                        C1748700vUv.LIZ.LJII(contact.getUidS(), this.LIZ.a, contact.getSecUid(), false, null, null, "chat_group_member");
                    } else {
                        C1748700vUv.LIZ.LIZIZ(null, contact.getUidS(), contact.getSecUid());
                    }
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, this.LIZ.a);
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI("enter_from", "delete_group_member");
                    c1849320y7D.LJJIFFI("enter_method", "click_head");
                    C561100Lsn.LIZ(c1849320y7D, "enter_personal_detail");
                }
            });
            GroupMemberRemoveCellTagRender groupMemberRemoveCellTagRender = new GroupMemberRemoveCellTagRender(this.a);
            C375970Ehs c375970Ehs = new C375970Ehs(new C390720FDn(false), new C375230Egg(allRemovableMembersRepository, LIZ().e, new GroupMemberRemoveHelper$openOldPicker$allListConfig$1(LIZ()), new GroupMemberRemoveHelper$openOldPicker$allListConfig$2(this), groupMemberCommonCellAvatarRender, groupMemberRemoveCellTagRender), LIZ().f, null, 20);
            C0FEK c0fek = new C0FEK();
            c0fek.LJ = this;
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11469b);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f113d8b);
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C383870Euc(strLJFF, c375970Ehs, allRemovableMembersRepository, strLJFF2));
            List<C0FEQ> list = c0fep.LIZIZ;
            if (list != null) {
                for (C0FEQ c0feq : list) {
                    InactiveMembersRepository inactiveMembersRepository = new InactiveMembersRepository(this.a, c0feq.LIZ(), LIZ().c, c0fep.LIZ, allRemovableMembersRepository, allRemovableMembersRepository);
                    String strLIZIZ = c0feq.LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    C375970Ehs c375970Ehs2 = new C375970Ehs(new C390720FDn(true), new C375230Egg(inactiveMembersRepository, LIZ().e, new GroupMemberRemoveHelper$openOldPicker$contactPickerParams$1$1$1(LIZ()), new GroupMemberRemoveHelper$openOldPicker$contactPickerParams$1$1$2(this), groupMemberCommonCellAvatarRender, groupMemberRemoveCellTagRender), LIZ().f, null, 20);
                    String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f113d8b);
                    Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
                    listMutableListOf.add(new C383870Euc(strLIZIZ, c375970Ehs2, inactiveMembersRepository, strLJFF3));
                }
            }
            if (((Boolean) ImGroupRemoveNotFollowOwnerSetting.LIZ.getValue()).booleanValue() && ConversationExtKt.LLILL(conversationLJII3)) {
                NotFollowGroupOwnerRepository notFollowGroupOwnerRepository = new NotFollowGroupOwnerRepository(this.a, LIZ().c, c0fep.LIZ, allRemovableMembersRepository);
                String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f113d8c);
                Intrinsics.checkNotNullExpressionValue(strLJFF4, "getString(...)");
                C375970Ehs c375970Ehs3 = new C375970Ehs(new C390720FDn(true), new C375230Egg(notFollowGroupOwnerRepository, LIZ().e, new GroupMemberRemoveHelper$openOldPicker$contactPickerParams$1$2(LIZ()), new GroupMemberRemoveHelper$openOldPicker$contactPickerParams$1$3(this), groupMemberCommonCellAvatarRender, groupMemberRemoveCellTagRender), LIZ().f, null, 20);
                String strLJFF5 = C817760Vvn.LJFF(R.string.__res_0x7f113d8b);
                Intrinsics.checkNotNullExpressionValue(strLJFF5, "getString(...)");
                listMutableListOf.add(new C383870Euc(strLJFF4, c375970Ehs3, notFollowGroupOwnerRepository, strLJFF5));
            }
            c0fek.LIZ(CollectionsKt__CollectionsJVMKt.listOf(new C0FDP("", listMutableListOf)));
            String strLJFF6 = C817760Vvn.LJFF(R.string.__res_0x7f114bd6);
            Intrinsics.checkNotNullExpressionValue(strLJFF6, "getString(...)");
            c0fek.LIZIZ = new C390640FDf(strLJFF6, new InterfaceC1359105Dm() { // from class: X.0FEL
                public final MutableStateFlow LIZ;

                @Override // X.InterfaceC1359105Dm
                public final MutableStateFlow getStyle() {
                    return this.LIZ;
                }

                {
                    this.LIZ = this.LIZIZ.LIZ().d;
                }

                @Override // X.InterfaceC1359105Dm
                public final void LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    GroupMemberRemoveHelper groupMemberRemoveHelper = this.LIZIZ;
                    groupMemberRemoveHelper.getClass();
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                    duxAlertDialogBuilder.title(R.string.__res_0x7f114364);
                    DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f113bee, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                    duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f113d5f, new ALambdaS584S0200000_8(groupMemberRemoveHelper, context, 25));
                    duxAlertDialogBuilder.show();
                }
            }, null, 4);
            String strLJFF7 = C817760Vvn.LJFF(R.string.__res_0x7f11469e);
            Intrinsics.checkNotNullExpressionValue(strLJFF7, "getString(...)");
            c0fek.LIZJ = new C375960Ehr(strLJFF7, c375970Ehs, true, LIZ().g, new GroupMemberRemoveHelper$openOldPicker$contactPickerParams$3(LIZ()));
            c0fek.LIZLLL = new C375930Eho(new InterfaceC375920Ehn() { // from class: X.0FEO
                @Override // X.InterfaceC375920Ehn
                public final void LIZIZ(C383870Euc singlePage) {
                    Intrinsics.checkNotNullParameter(singlePage, "singlePage");
                    this.LIZ.LIZIZ("group_member_filter_show", singlePage);
                }

                @Override // X.InterfaceC375920Ehn
                public final void LIZ(C383870Euc singlePage, boolean z) {
                    Intrinsics.checkNotNullParameter(singlePage, "singlePage");
                    if (z) {
                        this.LIZ.LIZIZ("group_member_filter_click", singlePage);
                    }
                }
            }, 1);
            MutableStateFlow<Boolean> loadingAnim = LIZ().h;
            Intrinsics.checkNotNullParameter(loadingAnim, "loadingAnim");
            c0fek.LJFF = loadingAnim;
            C0FYY.LIZ(activity, new C0FEJ(c0fek), false);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "GroupMemberRemovePageHelper filter list is null or empty, open old page", null);
        C1839270xr0 c1839270xr02 = C1839270xr0.LIZIZ;
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ2 = EnterRelationParams.Companion.LIZ(15, null);
        String str4 = this.a;
        EnterRelationParams enterRelationParams2 = builderLIZ2.LIZ;
        enterRelationParams2.A = str4;
        enterRelationParams2.D = 230;
        c1839270xr02.LIZLLL(activity, enterRelationParams2);
    }
}
