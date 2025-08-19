package kotlin.jvm.internal;

import X.C0MRZ;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C1AYO;
import X.C21575419Oz;
import X.C743850Szs;
import X.InterfaceC1829040xaV;
import Y.AComparatorS802S0100000_19;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketOpenStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketComponentInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOverDueViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketViewModel;
import com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerViewModel;
import com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2;
import com.ss.android.ugc.aweme.playlet.center.api.PlayletCenterSingleColumnResponse;
import com.ss.android.ugc.aweme.playlet.center.vm.PlayletCenterViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS68S0100100_46 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        ((ProfileNaviMultipleRolesViewModel) aLambdaS68S0100100_46.l0).setState(new ALambdaS68S0100100_46(aLambdaS68S0100100_46.j1, (long) obj, (List<? extends User>) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LiveData) ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).p.getValue()).setValue(it);
        RedPacketViewModel.nl1(null, ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).pl1(null), "/aweme/v1/assets/redpacket/promotion/get_components_info", System.currentTimeMillis() - aLambdaS68S0100100_46.j1, -1, it.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        Integer num = (Integer) obj;
        EditPreviewStickerViewModel editPreviewStickerViewModel = null;
        if (num != null && num.intValue() == 0) {
            EditPreviewStickerViewModel editPreviewStickerViewModel2 = ((EditPreviewStickerSceneV2) aLambdaS68S0100100_46.l0).P0;
            if (editPreviewStickerViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                editPreviewStickerViewModel2 = null;
            }
            editPreviewStickerViewModel2.b.setValue(0);
            CustomStickerMobHelper.LJIIIZ(true);
        } else {
            EditPreviewStickerViewModel editPreviewStickerViewModel3 = ((EditPreviewStickerSceneV2) aLambdaS68S0100100_46.l0).P0;
            if (editPreviewStickerViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                editPreviewStickerViewModel3 = null;
            }
            editPreviewStickerViewModel3.b.setValue(1);
            CustomStickerMobHelper.LJIIIZ(false);
        }
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result = ");
        EditPreviewStickerViewModel editPreviewStickerViewModel4 = ((EditPreviewStickerSceneV2) aLambdaS68S0100100_46.l0).P0;
        if (editPreviewStickerViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            editPreviewStickerViewModel = editPreviewStickerViewModel4;
        }
        sb.append(editPreviewStickerViewModel.b.getValue());
        sb.append(", cost=");
        sb.append(System.currentTimeMillis() - aLambdaS68S0100100_46.j1);
        c743850Szs.LJIILIIL("SaliencyCutout", "algCreate complete", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        int size;
        PlayletCenterSingleColumnResponse playletCenterSingleColumnResponse = (PlayletCenterSingleColumnResponse) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS68S0100100_46.j1;
        List<Aweme> list = playletCenterSingleColumnResponse.getList();
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        C21575419Oz.LIZ("/aweme/v1/series/aweme/feed/", "playlet_center_page_stream", true, null, size, "2", jCurrentTimeMillis, "", "");
        ((PlayletCenterViewModel) aLambdaS68S0100100_46.l0).u = playletCenterSingleColumnResponse.getOffset();
        ((PlayletCenterViewModel) aLambdaS68S0100100_46.l0).getClass();
        PlayletCenterViewModel.Il1(playletCenterSingleColumnResponse);
        ((PlayletCenterViewModel) aLambdaS68S0100100_46.l0).yl1(playletCenterSingleColumnResponse.getList(), playletCenterSingleColumnResponse.getHasMore());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        RedPacketInfo redPacketInfoLJJZZI;
        long receivedAmount;
        RedPacketInfo redPacketInfoLJJZZI2;
        RedPacketComponentInfoResponse it = (RedPacketComponentInfoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0MRZ.LIZJ("RedPacketDetailViewModel", "getLynxComponentInfo success");
        ((LiveData) ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).o.getValue()).setValue(it);
        RedPacketDetailResponse value = ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).ql1().getValue();
        RedPacketDetailViewModel redPacketDetailViewModel = (RedPacketDetailViewModel) aLambdaS68S0100100_46.l0;
        if (value != null) {
            redPacketInfoLJJZZI = value.LJJZZI();
        } else {
            redPacketInfoLJJZZI = null;
        }
        C1AYO c1ayoPl1 = redPacketDetailViewModel.pl1(redPacketInfoLJJZZI);
        c1ayoPl1.LJIL = 0;
        if (value != null && (redPacketInfoLJJZZI2 = value.LJJZZI()) != null) {
            receivedAmount = redPacketInfoLJJZZI2.getReceivedAmount();
        } else {
            receivedAmount = 0;
        }
        c1ayoPl1.LJIJJLI = receivedAmount;
        c1ayoPl1.LJIJJ = it.LJJLIIIJLJLI();
        c1ayoPl1.LJIJI = RedPacketOpenStatus.SUCCESS.getValue();
        RedPacketDetailViewModel redPacketDetailViewModel2 = (RedPacketDetailViewModel) aLambdaS68S0100100_46.l0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS68S0100100_46.j1;
        int iLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        String bizMsg = it.getBizMsg();
        redPacketDetailViewModel2.getClass();
        RedPacketViewModel.nl1(it, c1ayoPl1, "/aweme/v1/assets/redpacket/promotion/get_components_info", jCurrentTimeMillis, iLJJLIIIJLJLI, bizMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        String response;
        ApiServerException apiServerException;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreDetailInfo: error=");
        sb.append(it.getMessage());
        sb.append(", response=");
        if ((it instanceof ApiServerException) && (apiServerException = (ApiServerException) it) != null) {
            response = apiServerException.getResponse();
        } else {
            response = null;
        }
        sb.append(response);
        C0MRZ.LIZIZ("RedPacketDetailViewModel", StringBuilderCache.release(sb));
        ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).el1(it);
        RedPacketViewModel.nl1(null, ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).pl1(null), "/aweme/v1/im/redpacket/detail/", System.currentTimeMillis() - aLambdaS68S0100100_46.j1, -1, it.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        RedPacketDetailResponse it = (RedPacketDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreDetailInfo: response=");
        sb.append(it);
        C0MRZ.LIZJ("RedPacketDetailViewModel", StringBuilderCache.release(sb));
        ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).h = it.LJJLJLI();
        ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).i = it.getHasMore();
        List<InterfaceC1829040xaV> listWl1 = ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).wl1(it, true);
        List<InterfaceC1829040xaV> value = ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).Yk1().getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        value.addAll(listWl1);
        RedPacketDetailViewModel redPacketDetailViewModel = (RedPacketDetailViewModel) aLambdaS68S0100100_46.l0;
        redPacketDetailViewModel.gl1(value, redPacketDetailViewModel.i);
        RedPacketViewModel.nl1(it, ((RedPacketDetailViewModel) aLambdaS68S0100100_46.l0).pl1(null), "/aweme/v1/im/redpacket/detail/", System.currentTimeMillis() - aLambdaS68S0100100_46.j1, it.LJJLIIIJLJLI(), it.getBizMsg());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        ApiServerException apiServerException;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketDetail: error=");
        sb.append(it.getMessage());
        sb.append(", response=");
        String response = null;
        if ((it instanceof ApiServerException) && (apiServerException = (ApiServerException) it) != null) {
            response = apiServerException.getResponse();
        }
        sb.append(response);
        C0MRZ.LIZIZ("RedPacketOverDueViewModel", StringBuilderCache.release(sb));
        ((LiveData) ((RedPacketOverDueViewModel) aLambdaS68S0100100_46.l0).k.getValue()).setValue(Boolean.FALSE);
        ((LiveData) ((RedPacketOverDueViewModel) aLambdaS68S0100100_46.l0).j.getValue()).setValue(it);
        RedPacketViewModel.nl1(null, ((RedPacketOverDueViewModel) aLambdaS68S0100100_46.l0).pl1(), "/aweme/v1/im/redpacket/detail/", System.currentTimeMillis() - aLambdaS68S0100100_46.j1, -1, it.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        RedPacketDetailResponse it = (RedPacketDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LiveData) ((RedPacketOverDueViewModel) aLambdaS68S0100100_46.l0).k.getValue()).setValue(Boolean.FALSE);
        ((RedPacketOverDueViewModel) aLambdaS68S0100100_46.l0).ql1().setValue(it);
        RedPacketViewModel.nl1(it, ((RedPacketOverDueViewModel) aLambdaS68S0100100_46.l0).pl1(), "/aweme/v1/im/redpacket/detail/", System.currentTimeMillis() - aLambdaS68S0100100_46.j1, it.LJJLIIIJLJLI(), it.getBizMsg());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        ApiServerException apiServerException;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketDetail: error=");
        sb.append(it.getMessage());
        sb.append(", response=");
        String response = null;
        if ((it instanceof ApiServerException) && (apiServerException = (ApiServerException) it) != null) {
            response = apiServerException.getResponse();
        }
        sb.append(response);
        C0MRZ.LIZIZ("RedPacketOverDueViewModel", StringBuilderCache.release(sb));
        ((LiveData) ((RedPacketOverDueViewModel) aLambdaS68S0100100_46.l0).j.getValue()).setValue(it);
        RedPacketViewModel.nl1(null, ((RedPacketOverDueViewModel) aLambdaS68S0100100_46.l0).pl1(), "/aweme/v1/im/redpacket/detail/", System.currentTimeMillis() - aLambdaS68S0100100_46.j1, -1, it.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        RedPacketDetailResponse it = (RedPacketDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTime:");
        sb.append(aLambdaS68S0100100_46.j1);
        sb.append(", detailResponse:");
        sb.append(it);
        C0MRZ.LIZJ("RedPacketOverDueViewModel", StringBuilderCache.release(sb));
        ((RedPacketOverDueViewModel) aLambdaS68S0100100_46.l0).ql1().setValue(it);
        RedPacketViewModel.nl1(it, ((RedPacketOverDueViewModel) aLambdaS68S0100100_46.l0).pl1(), "/aweme/v1/im/redpacket/detail/", System.currentTimeMillis() - aLambdaS68S0100100_46.j1, it.LJJLIIIJLJLI(), it.getBizMsg());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        int size;
        PlayletCenterSingleColumnResponse playletCenterSingleColumnResponse = (PlayletCenterSingleColumnResponse) obj;
        PlayletCenterViewModel playletCenterViewModel = (PlayletCenterViewModel) aLambdaS68S0100100_46.l0;
        playletCenterViewModel.getClass();
        playletCenterViewModel.F = "";
        ((PlayletCenterViewModel) aLambdaS68S0100100_46.l0).u = playletCenterSingleColumnResponse.getOffset();
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS68S0100100_46.j1;
        List<Aweme> list = playletCenterSingleColumnResponse.getList();
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        C21575419Oz.LIZ("/aweme/v1/series/aweme/feed/", "playlet_center_page_stream", true, null, size, "0", jCurrentTimeMillis, "", "");
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(((PlayletCenterViewModel) aLambdaS68S0100100_46.l0).E);
        c1297660jlRLIZIZ.getClass();
        if (Intrinsics.areEqual(c1297660jlRLIZIZ.LJIJI, "")) {
            c1297660jlRLIZIZ.LJIJI = "net";
        }
        C1297660jlR c1297660jlRLIZIZ2 = C1297240jkl.LIZIZ(((PlayletCenterViewModel) aLambdaS68S0100100_46.l0).E);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (c1297660jlRLIZIZ2.LJIIIIZZ == 0) {
            c1297660jlRLIZIZ2.LJIIIIZZ = jCurrentTimeMillis2;
        }
        ((PlayletCenterViewModel) aLambdaS68S0100100_46.l0).getClass();
        PlayletCenterViewModel.Il1(playletCenterSingleColumnResponse);
        ((PlayletCenterViewModel) aLambdaS68S0100100_46.l0).Dl1(playletCenterSingleColumnResponse.getList(), playletCenterSingleColumnResponse.getHasMore(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S0100100_46 aLambdaS68S0100100_46, Object obj) {
        Set<UserStruct> selectedRoles;
        ProfileNaviMultipleRolesState setState = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        EventHelper.LIZLLL(Long.valueOf(System.currentTimeMillis() - aLambdaS68S0100100_46.j1), null, 2);
        List list = (List) aLambdaS68S0100100_46.l0;
        Intrinsics.checkNotNull(list);
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS802S0100000_19(setState, 0));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(new UserStruct((User) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new UserStruct((User) it2.next()));
        }
        if (setState.getSelectedRoles().isEmpty() && (!listSortedWith.isEmpty())) {
            selectedRoles = SetsKt__SetsJVMKt.setOf(new UserStruct((User) listSortedWith.get(0)));
        } else {
            selectedRoles = setState.getSelectedRoles();
        }
        return setState.copy(setState.enterMultiRoles, setState.allActions, setState.selectedAction, setState.lastAction, arrayList, arrayList2, selectedRoles, setState.backgrounds, setState.selectedBg, setState.resetBg, setState.rolesChangeFinished, setState.enterFrom, setState.enterMethod, setState.enterRoles, setState.changeClothes, setState.backgroundKey, setState.actionPoseKey, setState.landingFriendPageFlag, setState.isEditorFinish, setState.changeFriendsVisible, setState.changeBackgroundVisible, setState.switchDefaultActionToast, setState.exclusiveGroups, setState.mentions, setState.hashtags, setState.fetchExtraUsers);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0100100_46(RedPacketOverDueViewModel redPacketOverDueViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = redPacketOverDueViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0100100_46(PlayletCenterViewModel playletCenterViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = playletCenterViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0100100_46(RedPacketDetailViewModel redPacketDetailViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = redPacketDetailViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0100100_46(EditPreviewStickerSceneV2 editPreviewStickerSceneV2, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = editPreviewStickerSceneV2;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0100100_46(ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = profileNaviMultipleRolesViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0100100_46(long j, RedPacketOverDueViewModel redPacketOverDueViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = redPacketOverDueViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0100100_46(long j, PlayletCenterViewModel playletCenterViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = playletCenterViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS68S0100100_46) (LINE:50921475) kotlin.jvm.internal.ALambdaS68S0100100_46.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS68S0100100_46) (LINE:50921477) kotlin.jvm.internal.ALambdaS68S0100100_46.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS68S0100100_46, kotlin.jvm.internal.Lambda] */
    public ALambdaS68S0100100_46(long j, long j2, List<? extends User> list) {
        long j3;
        Object obj;
        lambda.$t = list;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }
}
