package kotlin.jvm.internal;

import X.C0FDP;
import X.C0FEJ;
import X.C0FEK;
import X.C0FG1;
import X.C0FYY;
import X.C1050920dLT;
import X.C375930Eho;
import X.C375960Ehr;
import X.C375970Ehs;
import X.C376750Ej8;
import X.C376790EjC;
import X.C379350EnK;
import X.C379670Enq;
import X.C380420Ep3;
import X.C383870Euc;
import X.C384410EvU;
import X.C384470Eva;
import X.C384840EwB;
import X.C384910EwI;
import X.C390640FDf;
import X.C390700FDl;
import X.C817760Vvn;
import X.InterfaceC379770Eo0;
import X.InterfaceC384440EvX;
import X.InterfaceC390660FDh;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.sqlite.db.SimpleSQLiteQuery;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetFetch$cache$2$1$1;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm.SkyLightAppointmentViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.google.gson.Gson;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository;
import com.ss.android.ugc.aweme.im.contactpicker.repository.FollowEachOtherRepository;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteMemberCellRender;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAnnouncementActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupManagerSettingActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupSettingsFragmentContainerActivity;
import com.ss.android.ugc.aweme.localize.data.database.wcdb.WCDBDatabase;
import com.ss.android.ugc.aweme.payment.repurchase.lynx.EntBillAnnieXDialogFragment;
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService;
import com.tencent.wcdb.core.HandleORMOperation;
import com.tencent.wcdb.core.HandleOperation;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS184S1100000_8 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(GroupAnnouncementActivity groupAnnouncementActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupAnnouncementActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(EntBillAnnieXDialogFragment entBillAnnieXDialogFragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = entBillAnnieXDialogFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(String str, C376750Ej8 c376750Ej8, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c376750Ej8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(String str, C384410EvU c384410EvU, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c384410EvU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(String str, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(String str, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = th;
    }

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
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        ((SkyLightAppointmentViewModel) aLambdaS184S1100000_8.l1).LJII(aLambdaS184S1100000_8.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        return Integer.valueOf(((IBaseDao) aLambdaS184S1100000_8.l1).LJIIIIZZ(aLambdaS184S1100000_8.s0, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        return Integer.valueOf(((IBaseDao) aLambdaS184S1100000_8.l1).LJIIIIZZ(aLambdaS184S1100000_8.s0, false));
    }

    public static final Object invoke$4(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS184S1100000_8.s0);
    }

    public static final Object invoke$5(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS184S1100000_8.s0);
    }

    public static final Object invoke$6(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS184S1100000_8.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        HandleOperation handleOperation = (HandleOperation) ((WCDBDatabase) aLambdaS184S1100000_8.l1).LIZJ.getValue();
        if (handleOperation != null) {
            return handleOperation.getAllRowsFromSQL(aLambdaS184S1100000_8.s0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        Context context = ((EntBillAnnieXDialogFragment) aLambdaS184S1100000_8.l1).getContext();
        if (context != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, aLambdaS184S1100000_8.s0, null, null, 0, true, null, false, 220, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        IBaseDao iBaseDao = (IBaseDao) aLambdaS184S1100000_8.l1;
        String sql = aLambdaS184S1100000_8.s0;
        iBaseDao.getClass();
        Intrinsics.checkNotNullParameter(sql, "sql");
        iBaseDao.LIZIZ(new SimpleSQLiteQuery(sql));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        String str = aLambdaS184S1100000_8.s0;
        String str2 = ((C376750Ej8) aLambdaS184S1100000_8.l1).LJ;
        if (str2 == null) {
            str2 = "";
        }
        C376790EjC.LJII(str, str2, SyncSampleEntry.TYPE);
        C376790EjC.LJIIJ(aLambdaS184S1100000_8.s0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        HandleORMOperation handleORMOperation = (HandleORMOperation) ((WCDBDatabase) aLambdaS184S1100000_8.l1).LIZJ.getValue();
        if (handleORMOperation != null) {
            handleORMOperation.dropTable(aLambdaS184S1100000_8.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        LiveTabSkylightEnvironment liveTabSkylightEnvironment;
        InterfaceC384440EvX interfaceC384440EvX;
        C384840EwB.LIZIZ.LJIJJ(aLambdaS184S1100000_8.s0, false);
        C384470Eva c384470Eva = ((C384410EvU) aLambdaS184S1100000_8.l1).LIZJ;
        if (c384470Eva != null && (liveTabSkylightEnvironment = c384470Eva.LIZIZ) != null && (interfaceC384440EvX = liveTabSkylightEnvironment.LIZJ) != null) {
            interfaceC384440EvX.LIZJ(2);
        }
        KMPLiveTabMobHelper.LJI("my_history_live_top");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        String message;
        C384910EwI c384910EwI = C384910EwI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS184S1100000_8.s0);
        sb.append(' ');
        Throwable th = (Throwable) aLambdaS184S1100000_8.l1;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        c384910EwI.LJI("OperationPageALogger", StringBuilderCache.release(sb), false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        Object objCreateFailure;
        T t2;
        C0FG1 c0fg1 = (C0FG1) aLambdaS184S1100000_8.l1;
        if (!WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            Object objLIZIZ = ((C0FG1) aLambdaS184S1100000_8.l1).LIZIZ();
            String str = aLambdaS184S1100000_8.s0;
            Lazy lazy = HangoutWidgetUtils.LIZ;
            HangoutWidgetUtils.LIZ(new BaseHangoutWidgetFetch$cache$2$1$1(str, objLIZIZ, null));
            t2 = objLIZIZ;
        } else {
            HangoutWidgetProcessHelper hangoutWidgetProcessHelper = HangoutWidgetProcessHelper.LIZ;
            Class type = ((C0FG1) aLambdaS184S1100000_8.l1).LIZLLL();
            String key = aLambdaS184S1100000_8.s0;
            Object objLIZ = ((C0FG1) aLambdaS184S1100000_8.l1).LIZ();
            hangoutWidgetProcessHelper.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(key, "key");
            try {
                objCreateFailure = ((Gson) HangoutWidgetProcessHelper.LIZIZ.getValue()).fromJson(WidgetProcessSPHelper.LIZJ().LJ(key, null), type);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.des.ut.han2", "gob", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            t2 = objLIZ;
            t2 = objLIZ;
            if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                t2 = objCreateFailure;
            }
        }
        c0fg1.LIZIZ = t2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        int iIntValue;
        if (!((UCTable) aLambdaS184S1100000_8.l1).hasSync()) {
            C379670Enq c379670Enq = UserCenterResponse.Companion;
            RuntimeException runtimeException = new RuntimeException("not sync");
            c379670Enq.getClass();
            return C379670Enq.LIZ(runtimeException);
        }
        Object objLJ = TableStorageIns.LIZ.LJII((UCTable) aLambdaS184S1100000_8.l1).LJI().LJ(aLambdaS184S1100000_8.s0);
        if (Result.m1873isSuccessimpl(objLJ)) {
            C379670Enq c379670Enq2 = UserCenterResponse.Companion;
            if (Result.m1872isFailureimpl(objLJ)) {
                objLJ = null;
            }
            Integer num = (Integer) objLJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            c379670Enq2.getClass();
            return C379670Enq.LIZIZ(numValueOf);
        }
        C379670Enq c379670Enq3 = UserCenterResponse.Companion;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJ);
        if (thM1869exceptionOrNullimpl == null) {
            thM1869exceptionOrNullimpl = new RuntimeException("read failed");
        }
        c379670Enq3.getClass();
        return C379670Enq.LIZ(thM1869exceptionOrNullimpl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local update, onBlockChangedModel, ");
        sb.append(((C1050920dLT) aLambdaS184S1100000_8.l1).LIZ);
        C379350EnK.LIZIZ(StringBuilderCache.release(sb));
        TableStorageIns tableStorageIns = TableStorageIns.LIZ;
        tableStorageIns.LJI().LIZJ("block").LJI(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS184S1100000_8.s0), null);
        tableStorageIns.LJFF().LIZJ("block").LJI(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS184S1100000_8.s0), null);
        tableStorageIns.LIZ().LIZJ("block").LJI(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS184S1100000_8.s0), null);
        tableStorageIns.LIZIZ().LIZJ("block").LJI(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS184S1100000_8.s0), null);
        tableStorageIns.LIZLLL().LIZJ("block").LJI(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS184S1100000_8.s0), null);
        if (((C1050920dLT) aLambdaS184S1100000_8.l1).LIZJ == 1) {
            InterfaceC379770Eo0<E> interfaceC379770Eo0LIZJ = tableStorageIns.LIZJ().LIZJ("block");
            C380420Ep3 c380420Ep3 = new C380420Ep3();
            String str = aLambdaS184S1100000_8.s0;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c380420Ep3.LIZLLL = str;
            interfaceC379770Eo0LIZJ.LIZ(CollectionsKt__CollectionsJVMKt.listOf(c380420Ep3));
        } else {
            tableStorageIns.LIZJ().LIZJ("block").LJI(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS184S1100000_8.s0), null);
        }
        UCUserRelationStatusLocalUpdateService.LJII(aLambdaS184S1100000_8.s0, "block");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS184S1100000_8 aLambdaS184S1100000_8) {
        PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender = new PublicGroupInviteMemberCellRender(aLambdaS184S1100000_8.s0);
        C390700FDl c390700FDl = C390700FDl.LIZ;
        C375970Ehs c375970Ehs = new C375970Ehs(c390700FDl, publicGroupInviteMemberCellRender, null, publicGroupInviteMemberCellRender, 12);
        C0FEK c0fek = new C0FEK();
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114699);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        FollowEachOtherRepository followEachOtherRepository = new FollowEachOtherRepository();
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f113d8a);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f11469a);
        Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
        String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f11469b);
        Intrinsics.checkNotNullExpressionValue(strLJFF4, "getString(...)");
        FansRepository fansRepository = new FansRepository(5);
        String strLJFF5 = C817760Vvn.LJFF(R.string.__res_0x7f113d8a);
        Intrinsics.checkNotNullExpressionValue(strLJFF5, "getString(...)");
        String strLJFF6 = C817760Vvn.LJFF(R.string.__res_0x7f11469d);
        Intrinsics.checkNotNullExpressionValue(strLJFF6, "getString(...)");
        FansRepository fansRepository2 = new FansRepository(7);
        String strLJFF7 = C817760Vvn.LJFF(R.string.__res_0x7f113d89);
        Intrinsics.checkNotNullExpressionValue(strLJFF7, "getString(...)");
        String strLJFF8 = C817760Vvn.LJFF(R.string.__res_0x7f11469c);
        Intrinsics.checkNotNullExpressionValue(strLJFF8, "getString(...)");
        FansRepository fansRepository3 = new FansRepository(6);
        String strLJFF9 = C817760Vvn.LJFF(R.string.__res_0x7f113d88);
        Intrinsics.checkNotNullExpressionValue(strLJFF9, "getString(...)");
        c0fek.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC390660FDh[]{new C383870Euc(strLJFF, c375970Ehs, followEachOtherRepository, strLJFF2), new C0FDP(strLJFF3, CollectionsKt__CollectionsKt.listOf((Object[]) new C383870Euc[]{new C383870Euc(strLJFF4, c375970Ehs, fansRepository, strLJFF5), new C383870Euc(strLJFF6, c375970Ehs, fansRepository2, strLJFF7), new C383870Euc(strLJFF8, c375970Ehs, fansRepository3, strLJFF9)}))}));
        String strLJFF10 = C817760Vvn.LJFF(R.string.__res_0x7f11469f);
        Intrinsics.checkNotNullExpressionValue(strLJFF10, "getString(...)");
        c0fek.LIZIZ = new C390640FDf(strLJFF10, null, null, 6);
        String strLJFF11 = C817760Vvn.LJFF(R.string.__res_0x7f11469e);
        Intrinsics.checkNotNullExpressionValue(strLJFF11, "getString(...)");
        c0fek.LIZJ = new C375960Ehr(strLJFF11, new C375970Ehs(c390700FDl, publicGroupInviteMemberCellRender, null, null, 24), false, 28);
        c0fek.LIZLLL = new C375930Eho(null, 3);
        C0FEJ c0fej = new C0FEJ(c0fek);
        FragmentActivity activity = (FragmentActivity) aLambdaS184S1100000_8.l1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0FYY.LIZ(activity, c0fej, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS184S1100000_8(IBaseDao iBaseDao, IBaseDao<E> iBaseDao2, String str) {
        super(0);
        this.$t = str;
        this.l1 = iBaseDao;
        this.s0 = iBaseDao2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS184S1100000_8(C0FG1 c0fg1, C0FG1<Object> c0fg12, String str) {
        super(0);
        this.$t = str;
        this.l1 = c0fg1;
        this.s0 = c0fg12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(GroupSettingsFragmentContainerActivity groupSettingsFragmentContainerActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupSettingsFragmentContainerActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(C1050920dLT c1050920dLT, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1050920dLT;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(GroupManagerSettingActivity groupManagerSettingActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupManagerSettingActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(SkyLightAppointmentViewModel skyLightAppointmentViewModel, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = skyLightAppointmentViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(WCDBDatabase wCDBDatabase, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = wCDBDatabase;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S1100000_8(UCTable uCTable, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = uCTable;
        this.s0 = str;
    }
}
