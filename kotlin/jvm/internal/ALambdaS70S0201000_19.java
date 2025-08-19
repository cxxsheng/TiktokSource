package kotlin.jvm.internal;

import X.C0V00;
import X.C0VII;
import X.C0W15;
import X.C0W17;
import X.C0W18;
import X.C0W19;
import X.C0W1G;
import X.C0W1H;
import X.C0W1J;
import X.C0W1N;
import X.C0W1Y;
import X.C0X1W;
import X.C19424210sH;
import X.C20998084j;
import X.C20999084k;
import X.C21062086v;
import X.C783220UhB;
import X.C798510VDy;
import X.C800360VLb;
import X.C820460W0j;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.PrivacyChangeType;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.aweme.setting.ui.action.FindMyWayCanBeSearchedByShareItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.PrivacyEnterpriseStatusItemAction;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.user.service.AccountUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ALambdaS70S0201000_19 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0201000_19(int i, C0V00 c0v00, BaseAccountFlowFragment baseAccountFlowFragment, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = c0v00;
        this.l0 = baseAccountFlowFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0201000_19(int i, C0W19 c0w19, C0W1G c0w1g, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = c0w19;
        this.l0 = c0w1g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS70S0201000_19(int i, int i2, AccountUserService accountUserService, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = accountUserService;
    }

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        C21062086v.LIZ(0, aLambdaS70S0201000_19.i2, 0, "");
        if (!((C0V00) aLambdaS70S0201000_19.l1).LJ) {
            FragmentActivity activity = ((BaseAccountFlowFragment) aLambdaS70S0201000_19.l0).getActivity();
            if (activity != null) {
                activity.isFinishing();
            }
            FragmentActivity activity2 = ((BaseAccountFlowFragment) aLambdaS70S0201000_19.l0).getActivity();
            Intrinsics.checkNotNull(activity2);
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity2);
            duxAlertDialogBuilder.verticalButton();
            duxAlertDialogBuilder.title(R.string.__res_0x7f1166eb);
            duxAlertDialogBuilder.message(R.string.__res_0x7f1166ec);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f113a6c, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.cancelable(false);
            C0X1W.LIZJ(duxAlertDialogBuilder.build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        boolean z;
        if (((Boolean) obj).booleanValue()) {
            C0W1N.LIZIZ.LIZJ(aLambdaS70S0201000_19.i2, "key_appear_in_others_list");
            C0W1G c0w1g = (C0W1G) aLambdaS70S0201000_19.l0;
            boolean z2 = true;
            if (aLambdaS70S0201000_19.i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setSwitchOn(z);
            C0W1G c0w1g2 = (C0W1G) aLambdaS70S0201000_19.l0;
            if (aLambdaS70S0201000_19.i2 == 0) {
                z2 = false;
            }
            c0w1g2.setIndicatorOn(z2);
            PrivacySettingViewModel privacySettingViewModel = ((C0W18) aLambdaS70S0201000_19.l1).b;
            Integer numValueOf = Integer.valueOf(aLambdaS70S0201000_19.i2);
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.I.getValue().setValue(numValueOf);
        } else {
            DmtToast.makeNeutralToast(((C0W18) aLambdaS70S0201000_19.l1).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        int iLIZIZ;
        boolean z;
        C20999084k c20999084kLIZ;
        C20998084j c20998084j = (C20998084j) obj;
        if (c20998084j != null && (c20999084kLIZ = c20998084j.LIZ()) != null) {
            iLIZIZ = c20999084kLIZ.LIZIZ();
        } else {
            iLIZIZ = -1;
        }
        boolean z2 = false;
        if (iLIZIZ == aLambdaS70S0201000_19.i2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String curSecUserId = ((AccountUserService) aLambdaS70S0201000_19.l1).getCurSecUserId();
            if (curSecUserId != null) {
                if (iLIZIZ == 1) {
                    z2 = true;
                }
                C800360VLb.LIZJ(curSecUserId, z2);
                ((C0VII) C783220UhB.LIZ(AppContextManager.INSTANCE.getApplicationContext(), C0VII.class)).LIZJ(z2);
                if (!z2) {
                    C798510VDy.LIZ.LJII(curSecUserId);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upd login history success, resultState = ");
            sb.append(iLIZIZ);
            AccountLog.LIZJ("UserService user", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("upd login history failed, resultState = ");
            sb2.append(iLIZIZ);
            AccountLog.LIZJ("UserService user", StringBuilderCache.release(sb2));
        }
        Function1 function1 = (Function1) aLambdaS70S0201000_19.l0;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(iLIZIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        boolean z;
        String str;
        if (((Boolean) obj).booleanValue()) {
            C0W1N.LIZIZ.LIZJ(aLambdaS70S0201000_19.i2, "key_can_be_searched_by_share");
            C0W1G c0w1g = (C0W1G) aLambdaS70S0201000_19.l0;
            boolean z2 = true;
            if (aLambdaS70S0201000_19.i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setSwitchOn(z);
            C0W1G c0w1g2 = (C0W1G) aLambdaS70S0201000_19.l0;
            if (aLambdaS70S0201000_19.i2 == 0) {
                z2 = false;
            }
            c0w1g2.setIndicatorOn(z2);
            PrivacySettingViewModel privacySettingViewModel = ((FindMyWayCanBeSearchedByShareItemAction) aLambdaS70S0201000_19.l1).b;
            Integer numValueOf = Integer.valueOf(aLambdaS70S0201000_19.i2);
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.N.getValue().setValue(numValueOf);
            FindMyWayCanBeSearchedByShareItemAction findMyWayCanBeSearchedByShareItemAction = (FindMyWayCanBeSearchedByShareItemAction) aLambdaS70S0201000_19.l1;
            if (aLambdaS70S0201000_19.i2 == 0) {
                str = "open";
            } else {
                str = "close";
            }
            findMyWayCanBeSearchedByShareItemAction.LIZIZ(str);
        } else {
            DmtToast.makeNeutralToast(((FindMyWayCanBeSearchedByShareItemAction) aLambdaS70S0201000_19.l1).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        boolean z;
        if (((Boolean) obj).booleanValue()) {
            C0W1N.LIZIZ.LIZJ(aLambdaS70S0201000_19.i2, "key_can_be_searched_by_stranger");
            C0W1G c0w1g = (C0W1G) aLambdaS70S0201000_19.l0;
            boolean z2 = true;
            if (aLambdaS70S0201000_19.i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setSwitchOn(z);
            C0W1G c0w1g2 = (C0W1G) aLambdaS70S0201000_19.l0;
            if (aLambdaS70S0201000_19.i2 == 0) {
                z2 = false;
            }
            c0w1g2.setIndicatorOn(z2);
            PrivacySettingViewModel privacySettingViewModel = ((C0W17) aLambdaS70S0201000_19.l1).b;
            int i = aLambdaS70S0201000_19.i2;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.K.getValue().setValue(Integer.valueOf(i));
        } else {
            DmtToast.makeNeutralToast(((C0W17) aLambdaS70S0201000_19.l1).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PrivacySettingViewModel privacySettingViewModel = ((PrivacyEnterpriseStatusItemAction) aLambdaS70S0201000_19.l1).b;
            int i = aLambdaS70S0201000_19.i2;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.k.getValue().setValue(Integer.valueOf(i));
            C0W1G c0w1g = (C0W1G) aLambdaS70S0201000_19.l0;
            boolean z = true;
            if (aLambdaS70S0201000_19.i2 != 1) {
                z = false;
            }
            c0w1g.setSwitchOn(z);
            IMProxy.get().getB2CService().LJI(aLambdaS70S0201000_19.i2);
        } else {
            DmtToast.makeNeutralToast(((PrivacyEnterpriseStatusItemAction) aLambdaS70S0201000_19.l1).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        boolean z;
        if (((Boolean) obj).booleanValue()) {
            C19424210sH.LIZIZ.LIZ(aLambdaS70S0201000_19.i2);
            C0W1G c0w1g = (C0W1G) aLambdaS70S0201000_19.l0;
            boolean z2 = true;
            if (aLambdaS70S0201000_19.i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setSwitchOn(z);
            C0W1G c0w1g2 = (C0W1G) aLambdaS70S0201000_19.l0;
            if (aLambdaS70S0201000_19.i2 == 0) {
                z2 = false;
            }
            c0w1g2.setIndicatorOn(z2);
            PrivacySettingViewModel privacySettingViewModel = ((C0W15) aLambdaS70S0201000_19.l1).b;
            int i = aLambdaS70S0201000_19.i2;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.nl1(i);
        } else {
            DmtToast.makeNeutralToast(((C0W15) aLambdaS70S0201000_19.l1).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        boolean z;
        String str;
        if (((Boolean) obj).booleanValue()) {
            PrivacySettingManager.INSTANCE.setFollowDisableIronFansStatus(aLambdaS70S0201000_19.i2);
            PrivacySettingViewModel privacySettingViewModel = ((C0W19) aLambdaS70S0201000_19.l1).b;
            int i = aLambdaS70S0201000_19.i2;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.s.getValue().setValue(Integer.valueOf(i));
            C0W1G c0w1g = (C0W1G) aLambdaS70S0201000_19.l0;
            boolean z2 = false;
            if (aLambdaS70S0201000_19.i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setSwitchOn(z);
            C0W1G c0w1g2 = (C0W1G) aLambdaS70S0201000_19.l0;
            if (aLambdaS70S0201000_19.i2 != 1) {
                z2 = true;
            }
            c0w1g2.setIndicatorOn(z2);
            C0W19 c0w19 = (C0W19) aLambdaS70S0201000_19.l1;
            c0w19.d = !c0w19.d;
            if (aLambdaS70S0201000_19.i2 == 0) {
                str = "on";
            } else {
                str = "off";
            }
            c0w19.LIZIZ(str);
        } else {
            DmtToast.makeNeutralToast(((C0W19) aLambdaS70S0201000_19.l1).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        boolean z;
        if (((Boolean) obj).booleanValue()) {
            C0W1N.LIZIZ.LIZJ(aLambdaS70S0201000_19.i2, "mobile_search");
            C0W1G c0w1g = (C0W1G) aLambdaS70S0201000_19.l0;
            boolean z2 = false;
            if (aLambdaS70S0201000_19.i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setSwitchOn(z);
            C0W1G c0w1g2 = (C0W1G) aLambdaS70S0201000_19.l0;
            if (aLambdaS70S0201000_19.i2 != 1) {
                z2 = true;
            }
            c0w1g2.setIndicatorOn(z2);
            PrivacySettingViewModel privacySettingViewModel = ((C0W1J) aLambdaS70S0201000_19.l1).b;
            Integer numValueOf = Integer.valueOf(aLambdaS70S0201000_19.i2);
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.M.getValue().setValue(numValueOf);
            C0W1J c0w1j = (C0W1J) aLambdaS70S0201000_19.l1;
            int i = aLambdaS70S0201000_19.i2;
            c0w1j.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("to_status", i);
            eventMapBuilderNewBuilder.appendParam("enter_from", c0w1j.b.d);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("find_by_num", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.FindMyWayCanBeSearchedByPhoneNumberItemAction", "com.ss.android.ugc.aweme.setting.ui.action.FindMyWayCanBeSearchedByPhoneNumberItemAction", "mobSwitchStatus", "(I)V", "0");
        } else {
            DuxToast.showText(((C0W1J) aLambdaS70S0201000_19.l1).a, R.string.__res_0x7f117d7e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        int i;
        boolean z;
        if (((Boolean) obj).booleanValue()) {
            C0W1Y c0w1y = (C0W1Y) aLambdaS70S0201000_19.l1;
            int i2 = aLambdaS70S0201000_19.i2;
            c0w1y.getClass();
            HashMap map = new HashMap();
            map.put("user_type", "user");
            map.put("promote_scene", "official");
            map.put("product_type", "comment_recomd_switch");
            StringBuilder sb = new StringBuilder("{\"status\":");
            boolean z2 = true;
            if (i2 == 0) {
                i = 1;
            } else {
                i = 0;
            }
            sb.append(i);
            sb.append('}');
            map.put("attr", sb.toString());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_result_show", map, "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGameCommentsCanInEvaluateItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGameCommentsCanInEvaluateItemAction", "reportCommentsCanInEvaluateDialogUserSelectEvent", "(I)V", "0");
            if (((C0W1Y) aLambdaS70S0201000_19.l1).b != null) {
                PrivacySettingViewModel.o.getValue().setValue(Integer.valueOf(aLambdaS70S0201000_19.i2));
            }
            C0W1G c0w1g = (C0W1G) aLambdaS70S0201000_19.l0;
            if (aLambdaS70S0201000_19.i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setSwitchOn(z);
            C0W1G c0w1g2 = (C0W1G) aLambdaS70S0201000_19.l0;
            if (aLambdaS70S0201000_19.i2 == 0) {
                z2 = false;
            }
            c0w1g2.setIndicatorOn(z2);
        } else {
            DmtToast.makeNeutralToast(((C0W1Y) aLambdaS70S0201000_19.l1).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS70S0201000_19 aLambdaS70S0201000_19, Object obj) {
        boolean z;
        String str;
        if (((Boolean) obj).booleanValue()) {
            PrivacySettingViewModel privacySettingViewModel = ((C0W1H) aLambdaS70S0201000_19.l1).b;
            int i = aLambdaS70S0201000_19.i2;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.i.getValue().setValue(Integer.valueOf(i));
            C0W1G c0w1g = (C0W1G) aLambdaS70S0201000_19.l0;
            boolean z2 = false;
            if (aLambdaS70S0201000_19.i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setSwitchOn(z);
            C0W1G c0w1g2 = (C0W1G) aLambdaS70S0201000_19.l0;
            if (aLambdaS70S0201000_19.i2 != 1) {
                z2 = true;
            }
            c0w1g2.setIndicatorOn(z2);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (aLambdaS70S0201000_19.i2 == 1) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderNewBuilder.appendParam("final_status", str);
            eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_nearby_privacy_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyNearbyDisplayItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyNearbyDisplayItemAction$changeNearbyDispatchActiveStatus$1", "invoke", "(Z)V", "0");
            if (aLambdaS70S0201000_19.i2 == 0) {
                EventBusWrapper.post(new C820460W0j(PrivacyChangeType.NearBy));
            }
        } else {
            DmtToast.makeNeutralToast(((C0W1H) aLambdaS70S0201000_19.l1).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0201000_19(C0W1H c0w1h, int i, C0W1G c0w1g, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c0w1h;
        this.i2 = i;
        this.l0 = c0w1g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0201000_19(C0W1Y c0w1y, int i, C0W1G c0w1g, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c0w1y;
        this.i2 = i;
        this.l0 = c0w1g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0201000_19(PrivacyEnterpriseStatusItemAction privacyEnterpriseStatusItemAction, int i, C0W1G c0w1g, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = privacyEnterpriseStatusItemAction;
        this.i2 = i;
        this.l0 = c0w1g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0201000_19(int i, C0W1G c0w1g, C0W18 c0w18, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = c0w1g;
        this.l1 = c0w18;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0201000_19(int i, C0W1G c0w1g, C0W15 c0w15, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = c0w1g;
        this.l1 = c0w15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0201000_19(int i, C0W1G c0w1g, C0W1J c0w1j, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = c0w1g;
        this.l1 = c0w1j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0201000_19(int i, C0W1G c0w1g, C0W17 c0w17, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = c0w1g;
        this.l1 = c0w17;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0201000_19(int i, C0W1G c0w1g, FindMyWayCanBeSearchedByShareItemAction findMyWayCanBeSearchedByShareItemAction, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = c0w1g;
        this.l1 = findMyWayCanBeSearchedByShareItemAction;
    }
}
