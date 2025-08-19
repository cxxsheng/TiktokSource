package kotlin.jvm.internal;

import X.AbstractC21065217Ot;
import X.C09B5;
import X.C1414460mnp;
import X.C1430760nE7;
import X.C1461200o1D;
import X.C1484700od7;
import X.C1485820oev;
import X.C17G3;
import X.C17UV;
import X.C17UX;
import X.C182W;
import X.C1838850xqK;
import X.C189C;
import X.C189F;
import X.C189H;
import X.C21065017Or;
import X.C21065117Os;
import X.C21065317Ou;
import X.C21071617Rf;
import X.C21072517Ro;
import X.C21078917Ua;
import X.C21198317qk;
import X.C21209117sU;
import X.C21223317um;
import X.C212785188u;
import X.C902540ZMb;
import X.InterfaceC1616790s4A;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.model.AnnouncePage;
import com.bytedance.android.live.broadcast.utils.ActionHandler;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.live.broadcast.viewmodel.GroupChooseVM;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.livepet.container.LivePetContainerWidget;
import com.bytedance.android.live.profit.livepet.instance.LivePetInstance;
import com.bytedance.android.live.profit.lottery.Lottery;
import com.bytedance.android.live.profit.lottery.LotteryRepository;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.LotteryTraceMonitor;
import com.bytedance.android.livesdk.announce.AnnouncementAnchorGetResponseV2;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentDataStore;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.dynamicresource.client.DynamicLayoutClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class ALambdaS119S0400000_43 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS119S0400000_43 aLambdaS119S0400000_43, Object obj) {
        C1430760nE7 it = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS65S0500000_43(it, (C1430760nE7<C1484700od7, Extra>) aLambdaS119S0400000_43.l3, (GroupChooseVM) aLambdaS119S0400000_43.l2, (ArrayList<C1838850xqK>) aLambdaS119S0400000_43.l1, (StringBuilder) aLambdaS119S0400000_43.l0, (HashSet<String>) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS119S0400000_43 aLambdaS119S0400000_43, Object obj) {
        ((C21078917Ua) aLambdaS119S0400000_43.l1).LIZ("draw_result_failed");
        ((LotteryRepository) aLambdaS119S0400000_43.l3).LJIIIIZZ((C1485820oev) aLambdaS119S0400000_43.l0, (Lottery) aLambdaS119S0400000_43.l2, 10, null, (C21078917Ua) aLambdaS119S0400000_43.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS119S0400000_43 aLambdaS119S0400000_43, Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!((Disposable) aLambdaS119S0400000_43.l0).isDisposed()) {
            DynamicLayoutClient dynamicLayoutClient = (DynamicLayoutClient) aLambdaS119S0400000_43.l3;
            List<C17G3<EntranceModel, LayoutConfig, RouterKey>> list = dynamicLayoutClient.LIZ.LJIIIIZZ;
            Object obj = aLambdaS119S0400000_43.l2;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C17G3) it.next()).LIZIZ(obj, dynamicLayoutClient.LIZ, item);
            }
            ((Function1) aLambdaS119S0400000_43.l1).invoke(item);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS119S0400000_43 aLambdaS119S0400000_43, Object obj) {
        AbstractC21065217Ot abstractC21065217Ot = (AbstractC21065217Ot) obj;
        if (abstractC21065217Ot instanceof C21065117Os) {
            ((Function1) aLambdaS119S0400000_43.l1).invoke(((C21065117Os) abstractC21065217Ot).LIZ);
            if (((LivePetContainerWidget) aLambdaS119S0400000_43.l3).d == ((LivePetInstance) aLambdaS119S0400000_43.l0)) {
                C21223317um.LJ("LivePet/ContainerWidget", "pet instance will be unloaded", null);
                ((LivePetContainerWidget) aLambdaS119S0400000_43.l3).Kg();
            }
        } else if (abstractC21065217Ot instanceof C21065317Ou) {
            ((Function0) aLambdaS119S0400000_43.l2).invoke();
        } else if (abstractC21065217Ot instanceof C21065017Or) {
            ((Function1) aLambdaS119S0400000_43.l1).invoke(((C21065017Or) abstractC21065217Ot).LIZ);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS119S0400000_43 aLambdaS119S0400000_43, Object obj) {
        Throwable throwable = (Throwable) obj;
        LotteryTraceMonitor.LIZ(LotteryTraceMonitor.EventName.lottery_draw_compensate_request_fail, String.valueOf(throwable));
        LotteryState lotteryState = (LotteryState) aLambdaS119S0400000_43.l2;
        if (lotteryState != null && C21071617Rf.LIZ(lotteryState) != null) {
            C21072517Ro c21072517RoLIZ = C21071617Rf.LIZ((LotteryState) aLambdaS119S0400000_43.l2);
            Intrinsics.checkNotNull(c21072517RoLIZ);
            int i = c21072517RoLIZ.LIZLLL;
            if (i != 1) {
                if (i == 2 || i == 4) {
                    C21198317qk.LIZ(R.string.__res_0x7f11a574, 1);
                }
            } else {
                C21198317qk.LIZ(R.string.__res_0x7f11a573, 1);
            }
        }
        ((Lottery) aLambdaS119S0400000_43.l1).LIZIZ(C17UV.LIZ);
        C21078917Ua c21078917Ua = (C21078917Ua) aLambdaS119S0400000_43.l0;
        Intrinsics.checkNotNull(throwable);
        c21078917Ua.LIZJ(throwable);
        LotteryRepository lotteryRepository = (LotteryRepository) aLambdaS119S0400000_43.l3;
        Intrinsics.checkNotNullParameter(lotteryRepository, "<this>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        C17UX.LIZ(lotteryRepository, jSONObject);
        C17UX.LIZJ("ttlive_lottery_participate_status_new", jSONObject, throwable);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS119S0400000_43 aLambdaS119S0400000_43, Object obj) {
        List<AnnouncementInfo> listLIZJ;
        Object next;
        AnnouncementInfo announcementInfoCopy;
        AnnouncementInfo announcementInfoCopy2;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        AnnouncementDataSource announcementDataSource = (AnnouncementDataSource) aLambdaS119S0400000_43.l3;
        AnnouncementAnchorGetResponseV2 announcementAnchorGetResponseV2 = (AnnouncementAnchorGetResponseV2) c1430760nE7.data;
        announcementDataSource.g = announcementAnchorGetResponseV2;
        AnnouncePage announcePage = (AnnouncePage) aLambdaS119S0400000_43.l2;
        AnnouncementInfo announcementInfo = null;
        if (announcePage == AnnouncePage.CREATE) {
            AnnouncementInfo announcementInfo2 = new AnnouncementInfo();
            announcementInfo2.autoPublishSwitch = 1;
            announcementInfo2.allFanGroupList = ((AnnouncementAnchorGetResponseV2) c1430760nE7.data).LIZIZ();
            AnnouncementDataSource announcementDataSource2 = (AnnouncementDataSource) aLambdaS119S0400000_43.l3;
            if (C1414460mnp.LIZIZ()) {
                announcementInfoCopy2 = announcementInfo2.copyOpt();
                if (announcementInfoCopy2 != null) {
                    announcementInfoCopy2.initDateInfo();
                    announcementInfo = announcementInfoCopy2;
                }
                announcementDataSource2.c = announcementInfo;
                C09B5<AnnouncementInfo> c09b5 = ((AnnouncementDataSource) aLambdaS119S0400000_43.l3).b;
                announcementInfo2.initDateInfo();
                c09b5.setValue(announcementInfo2);
            } else {
                announcementInfoCopy2 = announcementInfo2.copy();
                if (announcementInfoCopy2 != null) {
                    announcementInfoCopy2.initDateInfo();
                    announcementInfo = announcementInfoCopy2;
                }
                announcementDataSource2.c = announcementInfo;
                C09B5<AnnouncementInfo> c09b52 = ((AnnouncementDataSource) aLambdaS119S0400000_43.l3).b;
                announcementInfo2.initDateInfo();
                c09b52.setValue(announcementInfo2);
            }
        } else if (announcePage == AnnouncePage.UPDATE && (listLIZJ = announcementAnchorGetResponseV2.LIZJ()) != null) {
            Long l = (Long) aLambdaS119S0400000_43.l0;
            Iterator<T> it = listLIZJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((AnnouncementInfo) next).announcementId, l)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnnouncementInfo announcementInfo3 = (AnnouncementInfo) next;
            if (announcementInfo3 != null) {
                AnnouncementDataSource announcementDataSource3 = (AnnouncementDataSource) aLambdaS119S0400000_43.l3;
                if (C1414460mnp.LIZIZ()) {
                    announcementInfoCopy = announcementInfo3.copyOpt();
                    if (announcementInfoCopy != null) {
                        announcementInfoCopy.initDateInfo();
                        announcementInfo = announcementInfoCopy;
                    }
                    announcementDataSource3.c = announcementInfo;
                    C09B5<AnnouncementInfo> c09b53 = announcementDataSource3.b;
                    announcementInfo3.initDateInfo();
                    c09b53.setValue(announcementInfo3);
                } else {
                    announcementInfoCopy = announcementInfo3.copy();
                    if (announcementInfoCopy != null) {
                        announcementInfoCopy.initDateInfo();
                        announcementInfo = announcementInfoCopy;
                    }
                    announcementDataSource3.c = announcementInfo;
                    C09B5<AnnouncementInfo> c09b532 = announcementDataSource3.b;
                    announcementInfo3.initDateInfo();
                    c09b532.setValue(announcementInfo3);
                }
            }
        }
        Function1 function1 = (Function1) aLambdaS119S0400000_43.l1;
        Intrinsics.checkNotNull(c1430760nE7);
        function1.invoke(c1430760nE7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS119S0400000_43 aLambdaS119S0400000_43, Object obj) {
        String strRelease;
        String str;
        C182W c182w;
        String str2;
        String str3;
        Object obj2;
        Integer numValueOf;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        ActionHandler actionHandler = (ActionHandler) aLambdaS119S0400000_43.l3;
        AnnouncementInfo announcementInfo = (AnnouncementInfo) aLambdaS119S0400000_43.l0;
        List list = (List) aLambdaS119S0400000_43.l2;
        AnnounceSettingViewModel announceSettingViewModel = actionHandler.LIZIZ;
        if (announceSettingViewModel.h != null) {
            if (!list.isEmpty()) {
                str2 = "multiple";
            } else if (announcementInfo.scheduledDate > 0) {
                str2 = "single";
            } else {
                str2 = "none";
            }
            if (new SSettingKey<Boolean>() { // from class: X.0Ono
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() && (!list.isEmpty())) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(new Date(System.currentTimeMillis()));
                Integer value = C902540ZMb.LIZ.getValue();
                Intrinsics.checkNotNull(value);
                calendar.add(2, value.intValue());
                str3 = new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime());
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            } else {
                str3 = "";
            }
            HashMap map = new HashMap();
            boolean z = !list.isEmpty();
            String str4 = ProfileManager.VERSION;
            if (!z) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("is_cycle", obj2);
            map.put("live_announce_time", announcementInfo.scheduledTimeText);
            map.put("submit_type", actionHandler.LIZ());
            map.put("cycle_announcement_end_date", str3);
            map.put("enter_from_merge", C189H.LIZ(Integer.valueOf(announceSettingViewModel.i)));
            if (!announcementInfo.groupSwitch) {
                str4 = "0";
            }
            map.put("is_fans_group_remind", str4);
            map.put("is_auto_in_live", announcementInfo.autoPublishSwitch.toString());
            map.put("content_source", str2);
            List<Long> list2 = announcementInfo.selectedVideoItemIds;
            if (list2 != null) {
                numValueOf = Integer.valueOf(list2.size());
            } else {
                numValueOf = null;
            }
            map.put("choose_video_cnt", String.valueOf(numValueOf));
            map.put("envelope_order_no", announcementInfo.getRedPacketOrderNo());
            C189F.LIZIZ(map, announceSettingViewModel.C);
            C189F.LJI("livesdk_live_announce_editor_submit", map);
        }
        ActionHandler actionHandler2 = (ActionHandler) aLambdaS119S0400000_43.l3;
        T data = c1430760nE7.data;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        AnnouncementApi.AppointmentActionResponse appointmentActionResponse = (AnnouncementApi.AppointmentActionResponse) data;
        AnnounceSettingViewModel announceSettingViewModel2 = actionHandler2.LIZIZ;
        if (announceSettingViewModel2.h != null) {
            if (appointmentActionResponse.getCode() == 0) {
                actionHandler2.LIZIZ(appointmentActionResponse);
            } else {
                C189C c189c = announceSettingViewModel2.k.LJIJI;
                if (c189c != null) {
                    c189c.LIZ(C1461200o1D.LIZ);
                }
                InterfaceC1616790s4A<String> interfaceC1616790s4AZk1 = announceSettingViewModel2.Zk1();
                String message = appointmentActionResponse.getMessage();
                if (message == null) {
                    message = "网络错误";
                }
                interfaceC1616790s4AZk1.LIZ(message);
                if (appointmentActionResponse.getCode() != actionHandler2.LJFF && appointmentActionResponse.getCode() != actionHandler2.LIZLLL) {
                    if (appointmentActionResponse.getCode() == actionHandler2.LJ) {
                        strRelease = "limit";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("error-");
                        sb.append(appointmentActionResponse.getCode());
                        strRelease = StringBuilderCache.release(sb);
                    }
                } else {
                    strRelease = "duplicate";
                }
                int i = actionHandler2.LIZ;
                AnnounceSettingViewModel announceSettingViewModel3 = actionHandler2.LIZIZ;
                if (i == announceSettingViewModel3.H) {
                    str = "create";
                } else if (i == announceSettingViewModel3.I) {
                    str = "edit";
                } else {
                    str = "delete";
                }
                announceSettingViewModel2.kl1().LIZ(IAnnouncementService.CloseAction.ONLY_DISMISS);
                AnnouncementInfo value2 = announceSettingViewModel2.h.b.getValue();
                if (value2 != null && (c182w = value2.dateInfo) != null) {
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("button_type", str), TuplesKt.to("verify_result", "fail"), TuplesKt.to("fail_reason", strRelease));
                    C189F.LIZLLL(announceSettingViewModel2.i, mapMutableMapOf);
                    C189F.LJ(mapMutableMapOf, c182w);
                    C189F.LIZIZ(mapMutableMapOf, announceSettingViewModel2.C);
                    C189F.LIZJ(announceSettingViewModel2.i, mapMutableMapOf);
                    C189F.LJI("livesdk_live_announce_setting_submit_click", mapMutableMapOf);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS119S0400000_43 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS119S0400000_43.invoke$6(kotlin.jvm.internal.ALambdaS119S0400000_43, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S0400000_43(GroupChooseVM groupChooseVM, GroupChooseVM groupChooseVM2, ArrayList<C1838850xqK> arrayList, StringBuilder sb, HashSet<String> hashSet) {
        super(1);
        this.$t = hashSet;
        this.l3 = groupChooseVM;
        this.l2 = groupChooseVM2;
        this.l1 = arrayList;
        this.l0 = sb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0400000_43(C21078917Ua c21078917Ua, LotteryRepository lotteryRepository, C1485820oev c1485820oev, Lottery lottery, int i) {
        super(1);
        this.$t = i;
        this.l1 = c21078917Ua;
        this.l3 = lotteryRepository;
        this.l0 = c1485820oev;
        this.l2 = lottery;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S0400000_43(ActionHandler actionHandler, ActionHandler actionHandler2, AnnouncementInfo announcementInfo, List<Integer> list, C212785188u c212785188u) {
        super(1);
        this.$t = c212785188u;
        this.l3 = actionHandler;
        this.l0 = actionHandler2;
        this.l2 = announcementInfo;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0400000_43(LotteryState lotteryState, Lottery lottery, C21078917Ua c21078917Ua, LotteryRepository lotteryRepository, int i) {
        super(1);
        this.$t = i;
        this.l2 = lotteryState;
        this.l1 = lottery;
        this.l0 = c21078917Ua;
        this.l3 = lotteryRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S0400000_43(AnnouncementDataSource announcementDataSource, AnnouncementDataSource announcementDataSource2, AnnouncePage announcePage, Function1<? super C1430760nE7<AnnouncementAnchorGetResponseV2, Extra>, Unit> function1, Long l) {
        super(1);
        this.$t = l;
        this.l3 = announcementDataSource;
        this.l2 = announcementDataSource2;
        this.l1 = announcePage;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S0400000_43(Function1 function1, Function1<? super String, Unit> function12, LivePetContainerWidget livePetContainerWidget, LivePetInstance livePetInstance, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = function1;
        this.l3 = function12;
        this.l0 = livePetContainerWidget;
        this.l2 = livePetInstance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S0400000_43(C21209117sU c21209117sU, C21209117sU c21209117sU2, C21209117sU c21209117sU3, GroupComponentDataStore groupComponentDataStore, List<C21209117sU> list) {
        super(1);
        this.$t = list;
        this.l1 = c21209117sU;
        this.l2 = c21209117sU2;
        this.l3 = c21209117sU3;
        this.l0 = groupComponentDataStore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S0400000_43(Disposable disposable, Disposable disposable2, DynamicLayoutClient<Object, Object, Object> dynamicLayoutClient, Function1<Object, Unit> function1, Object obj) {
        super(1);
        this.$t = obj;
        this.l0 = disposable;
        this.l3 = disposable2;
        this.l1 = dynamicLayoutClient;
        this.l2 = function1;
    }
}
