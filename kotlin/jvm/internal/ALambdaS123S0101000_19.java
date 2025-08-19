package kotlin.jvm.internal;

import X.C0V6R;
import X.C0W0G;
import X.C0W0I;
import X.C0W0Z;
import X.C0W18;
import X.C0W1N;
import X.C0W2N;
import X.C0W2O;
import X.C21062086v;
import X.C819960VzL;
import X.C820400W0d;
import X.C820410W0e;
import X.C820460W0j;
import X.C821320W3r;
import X.InterfaceC786330UmC;
import X.InterfaceC820910W2c;
import X.ViewOnClickListenerC820700W1h;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.content.Context;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsLoginInputPhoneFragmentV2;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView$notifyTick$1;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.contact.ContactServiceImpl;
import com.ss.android.ugc.aweme.contact.api.IContactService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.PrivacyChangeType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser;
import com.ss.android.ugc.aweme.setting.model.IContactAuthManagerView;
import com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment;
import com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity;
import com.ss.android.ugc.aweme.setting.ui.action.MentionToMeControlItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.PhoneProtectItemAction;
import com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS123S0101000_19 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(int i, C819960VzL c819960VzL, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c819960VzL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(int i, C0W18 c0w18, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c0w18;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(int i, BaseAccountFlowFragment baseAccountFlowFragment, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = baseAccountFlowFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(int i, SettingChatProtocolActivity settingChatProtocolActivity, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = settingChatProtocolActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(int i, PhoneProtectItemAction phoneProtectItemAction, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = phoneProtectItemAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(C820400W0d c820400W0d, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c820400W0d;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(AccountCountDownView accountCountDownView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = accountCountDownView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(PandaHeaderAvatarUser pandaHeaderAvatarUser, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = pandaHeaderAvatarUser;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(MentionToMeControlItemAction mentionToMeControlItemAction, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = mentionToMeControlItemAction;
        this.i1 = i;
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
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS123S0101000_19 r2, java.lang.Object r3) {
        /*
            X.0V7r r3 = (X.C796880V7r) r3
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment) r0
            com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView r1 = r0.U
            if (r1 == 0) goto L32
            X.0VJk r0 = X.C799930VJk.LIZ
            r0.getClass()
            kotlin.Pair r0 = X.C799930VJk.LJ(r1)
            if (r0 == 0) goto L32
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            float r1 = (float) r0
            int r0 = r2.i1
            float r0 = (float) r0
            float r1 = r1 + r0
        L29:
            r3.getClass()
            X.0V7r r0 = new X.0V7r
            r0.<init>(r1)
            return r0
        L32:
            r1 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS123S0101000_19.invoke$1(kotlin.jvm.internal.ALambdaS123S0101000_19, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0W1N.LIZIZ.LIZJ(aLambdaS123S0101000_19.i1, "key_appear_in_others_list");
            PrivacySettingViewModel privacySettingViewModel = ((C0W18) aLambdaS123S0101000_19.l0).b;
            Integer numValueOf = Integer.valueOf(aLambdaS123S0101000_19.i1);
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.I.getValue().setValue(numValueOf);
        } else {
            DmtToast.makeNeutralToast(((C0W18) aLambdaS123S0101000_19.l0).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PrivacySettingViewModel privacySettingViewModel = ((C820400W0d) aLambdaS123S0101000_19.l0).b;
            int i = aLambdaS123S0101000_19.i1;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.jl1(i);
            if (aLambdaS123S0101000_19.i1 == 1) {
                EventBusWrapper.post(new C820460W0j(PrivacyChangeType.FollowAndFans));
            }
        } else {
            DmtToast.makeNeutralToast(((C820400W0d) aLambdaS123S0101000_19.l0).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PrivacySettingViewModel privacySettingViewModel = ((C820410W0e) aLambdaS123S0101000_19.l0).b;
            int i = aLambdaS123S0101000_19.i1;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.jl1(i);
            if (aLambdaS123S0101000_19.i1 == 1) {
                EventBusWrapper.post(new C820460W0j(PrivacyChangeType.FollowAndFans));
            }
        } else {
            DmtToast.makeNeutralToast(((C820410W0e) aLambdaS123S0101000_19.l0).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS123S0101000_19 r2, java.lang.Object r3) {
        /*
            X.0V7r r3 = (X.C796880V7r) r3
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsLoginInputPhoneFragmentV2 r0 = (com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsLoginInputPhoneFragmentV2) r0
            com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView r1 = r0.H0
            if (r1 == 0) goto L32
            X.0VJk r0 = X.C799930VJk.LIZ
            r0.getClass()
            kotlin.Pair r0 = X.C799930VJk.LJ(r1)
            if (r0 == 0) goto L32
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            float r1 = (float) r0
            int r0 = r2.i1
            float r0 = (float) r0
            float r1 = r1 + r0
        L29:
            r3.getClass()
            X.0V7r r0 = new X.0V7r
            r0.<init>(r1)
            return r0
        L32:
            r1 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS123S0101000_19.invoke$2(kotlin.jvm.internal.ALambdaS123S0101000_19, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.network.NetworkException");
        NetworkException networkException = (NetworkException) th;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send code error, errorCode: ");
        sb.append(networkException.getErrorCode());
        sb.append(", errorMsg: ");
        sb.append(networkException.getMessage());
        AccountLog.LIZJ("NetworkHelper login", StringBuilderCache.release(sb));
        C21062086v.LIZ(1, aLambdaS123S0101000_19.i1, networkException.getErrorCode(), networkException.getMessage());
        if (networkException.getErrorCode() == 2064) {
            C0V6R.LJ((BaseAccountFlowFragment) aLambdaS123S0101000_19.l0, networkException);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0W1N.LIZIZ.LIZJ(aLambdaS123S0101000_19.i1, "key_phone_number_protect");
            PrivacySettingViewModel privacySettingViewModel = ((PhoneProtectItemAction) aLambdaS123S0101000_19.l0).b;
            int i = aLambdaS123S0101000_19.i1;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.L.getValue().setValue(Integer.valueOf(i));
            PhoneProtectItemAction phoneProtectItemAction = (PhoneProtectItemAction) aLambdaS123S0101000_19.l0;
            int i2 = aLambdaS123S0101000_19.i1;
            phoneProtectItemAction.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("on", i2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_order_protect_phone_number_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.PhoneProtectItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PhoneProtectItemAction", "mobSwitchStatus", "(I)V", "0");
        } else {
            DmtToast.makeNeutralToast(((PhoneProtectItemAction) aLambdaS123S0101000_19.l0).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PrivacySettingViewModel privacySettingViewModel = ((C0W0Z) aLambdaS123S0101000_19.l0).b;
            int i = aLambdaS123S0101000_19.i1;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.r.getValue().setValue(Integer.valueOf(i));
            if (aLambdaS123S0101000_19.i1 == 1) {
                EventBusWrapper.post(new C820460W0j(PrivacyChangeType.Fans));
            }
        } else {
            DmtToast.makeNeutralToast(((C0W0Z) aLambdaS123S0101000_19.l0).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        String str;
        IExternalContactService contactService;
        boolean z;
        if (((Boolean) obj).booleanValue()) {
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (contactService = iIMService.getContactService()) != null) {
                if (aLambdaS123S0101000_19.i1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                contactService.LJJLI(z);
            }
            PrivacySettingViewModel privacySettingViewModel = ((C819960VzL) aLambdaS123S0101000_19.l0).b;
            int i = aLambdaS123S0101000_19.i1;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.kl1(i);
            C819960VzL c819960VzL = (C819960VzL) aLambdaS123S0101000_19.l0;
            int i2 = aLambdaS123S0101000_19.i1;
            c819960VzL.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (i2 == 0) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderNewBuilder.appendParam("status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_push_typing_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyImTypingStatusItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyImTypingStatusItemAction", "mobClickEvent", "(I)V", "0");
        } else {
            DmtToast.makeNeutralToast(((C819960VzL) aLambdaS123S0101000_19.l0).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        ApiServerException apiServerException;
        Exception exc;
        String errorMsg;
        Throwable th = (Throwable) obj;
        Function2<? super Boolean, ? super Integer, Unit> function2 = ((PrivacyUserPermissionDialogFragment) aLambdaS123S0101000_19.l0).callback;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, Integer.valueOf(aLambdaS123S0101000_19.i1));
        }
        Exception exc2 = null;
        if (th instanceof ApiServerException) {
            apiServerException = (ApiServerException) th;
        } else {
            apiServerException = null;
        }
        Context context = ((PrivacyUserPermissionDialogFragment) aLambdaS123S0101000_19.l0).getContext();
        if (context != null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            if (apiServerException == null || (errorMsg = apiServerException.getErrorMsg()) == null) {
                errorMsg = "网络错误，请稍后重试";
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, errorMsg, null, null, 0, false, null, false, 252, null);
        }
        PrivacyUserPermissionDialogFragment privacyUserPermissionDialogFragment = (PrivacyUserPermissionDialogFragment) aLambdaS123S0101000_19.l0;
        if (privacyUserPermissionDialogFragment.restrictSwitchOperation) {
            privacyUserPermissionDialogFragment.dismissLoading();
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_user_block_result", 0, String.valueOf(aLambdaS123S0101000_19.i1));
        boolean z = th instanceof Exception;
        if (z) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        c821320W3r.LJ = privacyPermissionService.LJJIIZI(exc);
        if (z) {
            exc2 = (Exception) th;
        }
        c821320W3r.LJFF = privacyPermissionService.LJJIJ(exc2);
        privacyPermissionService.LJJIFFI(c821320W3r.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        Long l = (Long) obj;
        ((TextView) ((AccountCountDownView) aLambdaS123S0101000_19.l0).LIZ(R.id.e9m)).setText(l.toString());
        ((AccountCountDownView) aLambdaS123S0101000_19.l0).k = (int) l.longValue();
        AccountCountDownView accountCountDownView = (AccountCountDownView) aLambdaS123S0101000_19.l0;
        accountCountDownView.f.LIZ(new AccountCountDownView$notifyTick$1(accountCountDownView, accountCountDownView.k));
        AccountCountDownView accountCountDownView2 = (AccountCountDownView) aLambdaS123S0101000_19.l0;
        if (accountCountDownView2.k <= accountCountDownView2.c - aLambdaS123S0101000_19.i1) {
            accountCountDownView2.g.LIZ(new ALambdaS850S0100000_19(accountCountDownView2, 361));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        IContactService iContactServiceLIZJ;
        IContactAuthManagerView iContactAuthManagerView;
        if (((Boolean) obj).booleanValue()) {
            ((ContactAuthManagerFragment) aLambdaS123S0101000_19.l0).h.LJ();
            ContactAuthManagerFragment contactAuthManagerFragment = (ContactAuthManagerFragment) aLambdaS123S0101000_19.l0;
            int i = aLambdaS123S0101000_19.i1;
            contactAuthManagerFragment.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ContactAuthManagerFragment, upload frequency, onItemValueChanged -> ");
            sb.append(i);
            RelationLog.i("relation_contact", StringBuilderCache.release(sb));
            if (i == 0) {
                i = 3;
            }
            contactAuthManagerFragment.wV(i);
            contactAuthManagerFragment.l = i;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IContactService.class, false);
            if (serviceFromMap != null) {
                iContactServiceLIZJ = (IContactService) serviceFromMap;
            } else {
                iContactServiceLIZJ = ContactServiceImpl.LIZJ();
            }
            iContactServiceLIZJ.LJIILIIL(i);
            KeyEventDispatcher.Component activity = contactAuthManagerFragment.getActivity();
            if ((activity instanceof IContactAuthManagerView) && (iContactAuthManagerView = (IContactAuthManagerView) activity) != null) {
                iContactAuthManagerView.PI0();
            }
        } else {
            ((ContactAuthManagerFragment) aLambdaS123S0101000_19.l0).h.LIZ();
            DmtToast.makeNeutralToast(((ContactAuthManagerFragment) aLambdaS123S0101000_19.l0).getContext(), R.string.__res_0x7f117085).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ViewOnClickListenerC820700W1h viewOnClickListenerC820700W1h = (ViewOnClickListenerC820700W1h) aLambdaS123S0101000_19.l0;
        viewOnClickListenerC820700W1h.g = false;
        if (zBooleanValue) {
            if (viewOnClickListenerC820700W1h.h != null) {
                PrivacySettingViewModel.l.getValue().setValue(Integer.valueOf(aLambdaS123S0101000_19.i1));
            }
            IMProxy.get().getB2CService().LJFF(aLambdaS123S0101000_19.i1);
        } else {
            DmtToast.makeNeutralToast(viewOnClickListenerC820700W1h.getActivity(), R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ViewOnClickListenerC820700W1h viewOnClickListenerC820700W1h = (ViewOnClickListenerC820700W1h) aLambdaS123S0101000_19.l0;
        viewOnClickListenerC820700W1h.f = false;
        if (zBooleanValue) {
            if (viewOnClickListenerC820700W1h.h != null) {
                PrivacySettingViewModel.k.getValue().setValue(Integer.valueOf(aLambdaS123S0101000_19.i1));
            }
            IMProxy.get().getB2CService().LJI(aLambdaS123S0101000_19.i1);
        } else {
            FragmentActivity activity = viewOnClickListenerC820700W1h.getActivity();
            if (activity != null) {
                DmtToast.makeNeutralToast(activity, R.string.__res_0x7f117d7e).show();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        String str;
        BaseResponse rsp = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        CrashlyticsWrapper.log("feed_recommend_share", rsp.toString());
        IMProxy.get().getShareService().LLF(aLambdaS123S0101000_19.i1);
        SettingChatProtocolActivity settingChatProtocolActivity = (SettingChatProtocolActivity) aLambdaS123S0101000_19.l0;
        int i = aLambdaS123S0101000_19.i1;
        settingChatProtocolActivity.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "message_setting");
        if (i == 1) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_to_friend_section_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity", "logShareToFriend", "(Ljava/lang/String;I)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        String str;
        if (((Boolean) obj).booleanValue()) {
            Integer num = ((MentionToMeControlItemAction) aLambdaS123S0101000_19.l0).d;
            int i = aLambdaS123S0101000_19.i1;
            if (num == null || num.intValue() != i) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("to_status", "on");
                MentionToMeControlItemAction mentionToMeControlItemAction = (MentionToMeControlItemAction) aLambdaS123S0101000_19.l0;
                int i2 = aLambdaS123S0101000_19.i1;
                mentionToMeControlItemAction.getClass();
                int i3 = C0W2N.LIZ[C0W2O.LIZ(Integer.valueOf(i2)).ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                if (i3 == 5) {
                                    str = "";
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                str = "friend";
                            }
                        } else {
                            str = "mutual";
                        }
                    } else {
                        str = "follow";
                    }
                } else {
                    str = "all";
                }
                eventMapBuilderNewBuilder.appendParam("mention_type", str);
                eventMapBuilderNewBuilder.appendParam("enter_from", ((MentionToMeControlItemAction) aLambdaS123S0101000_19.l0).b.d);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("set_mention_privacy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.MentionToMeControlItemAction", "com.ss.android.ugc.aweme.setting.ui.action.MentionToMeControlItemAction$changeStatus$1", "invoke", "(Z)V", "0");
            }
            PrivacySettingViewModel privacySettingViewModel = ((MentionToMeControlItemAction) aLambdaS123S0101000_19.l0).b;
            Integer numValueOf = Integer.valueOf(aLambdaS123S0101000_19.i1);
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.Q.getValue().setValue(numValueOf);
        } else {
            DmtToast.makeNeutralToast(((MentionToMeControlItemAction) aLambdaS123S0101000_19.l0).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) {
        InterfaceC820910W2c interfaceC820910W2c;
        InterfaceC820910W2c interfaceC820910W2c2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C0W0I c0w0i = (C0W0I) aLambdaS123S0101000_19.l0;
        boolean z = false;
        c0w0i.e = false;
        if (zBooleanValue) {
            if (c0w0i.f != null) {
                PrivacySettingViewModel.S.getValue().setValue(Integer.valueOf(aLambdaS123S0101000_19.i1));
            }
            C0W1N.LIZIZ.LIZJ(aLambdaS123S0101000_19.i1, "entertainment_tab");
            PrivacySettingViewModel privacySettingViewModel = ((C0W0I) aLambdaS123S0101000_19.l0).f;
            if (privacySettingViewModel != null && (interfaceC820910W2c2 = privacySettingViewModel.c) != null) {
                interfaceC820910W2c2.LJ();
            }
            EventBusWrapper.post(new C0W0G());
            Event event = new Event("entertainment_tab_privacy_status_change", System.currentTimeMillis(), null);
            if (aLambdaS123S0101000_19.i1 == 1) {
                z = true;
            }
            event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_public", Boolean.valueOf(z))));
            EventCenter.enqueueEvent(event);
        } else {
            FragmentActivity activity = c0w0i.getActivity();
            if (activity != null) {
                DmtToast.makeNeutralToast(activity, R.string.__res_0x7f117d7e).show();
            }
            PrivacySettingViewModel privacySettingViewModel2 = ((C0W0I) aLambdaS123S0101000_19.l0).f;
            if (privacySettingViewModel2 != null && (interfaceC820910W2c = privacySettingViewModel2.c) != null) {
                interfaceC820910W2c.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS123S0101000_19 aLambdaS123S0101000_19, Object obj) throws JSONException {
        Map map;
        Long lValueOf;
        long j;
        String uid;
        Map map2 = (Map) obj;
        if (((PandaHeaderAvatarUser) aLambdaS123S0101000_19.l0).v != null && map2 != null && (map = (Map) map2.get(Integer.valueOf(aLambdaS123S0101000_19.i1))) != null) {
            User user = ((PandaHeaderAvatarUser) aLambdaS123S0101000_19.l0).v;
            if (user != null && (uid = user.getUid()) != null) {
                lValueOf = Long.valueOf(Long.parseLong(uid));
            } else {
                lValueOf = null;
            }
            UserLiveStatus userLiveStatus = (UserLiveStatus) map.get(lValueOf);
            if (userLiveStatus == null) {
                userLiveStatus = new UserLiveStatus();
                userLiveStatus.setRoomId(0L);
                userLiveStatus.setLiveStatus(0);
            }
            long jLIZJ = userLiveStatus.LIZJ();
            User user2 = ((PandaHeaderAvatarUser) aLambdaS123S0101000_19.l0).v;
            if (user2 != null) {
                j = user2.liveStatus;
                user2.roomId = jLIZJ;
                user2.liveStatus = userLiveStatus.getLiveStatus();
            } else {
                j = 0;
            }
            PandaHeaderAvatarUser pandaHeaderAvatarUser = (PandaHeaderAvatarUser) aLambdaS123S0101000_19.l0;
            long liveStatus = userLiveStatus.getLiveStatus();
            pandaHeaderAvatarUser.getClass();
            if (j != liveStatus && liveStatus != 0) {
                final PandaHeaderAvatarUser pandaHeaderAvatarUser2 = (PandaHeaderAvatarUser) aLambdaS123S0101000_19.l0;
                User user3 = pandaHeaderAvatarUser2.v;
                InterfaceC786330UmC interfaceC786330UmC = new InterfaceC786330UmC() { // from class: X.0UmF
                    @Override // X.InterfaceC786330UmC
                    public final void LIZ() {
                        boolean zIsLive;
                        PandaHeaderAvatarUser pandaHeaderAvatarUser3 = pandaHeaderAvatarUser2;
                        User user4 = pandaHeaderAvatarUser3.v;
                        if (user4 != null) {
                            zIsLive = user4.isLive();
                        } else {
                            zIsLive = false;
                        }
                        pandaHeaderAvatarUser3.LJL(zIsLive, false, PandaHeaderAvatar.DisplayLiveSource.DEFAULT);
                        User user5 = pandaHeaderAvatarUser2.v;
                        if (user5 != null && !user5.isLive()) {
                            pandaHeaderAvatarUser2.LJLLJ();
                        }
                    }
                };
                String strValueOf = String.valueOf(userLiveStatus.LIZJ());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(strValueOf, userLiveStatus.LIZ());
                String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser$refreshRoomByFetchInfo$requestTag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                }).second;
                LiveStateApi liveStateApiLJI = LiveOuterService.LLLLLLIL().LLLIILIL().LJI();
                String strValueOf2 = String.valueOf(userLiveStatus.getLiveStatus());
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNull(str);
                liveStateApiLJI.getMultipleRoomByScene(strValueOf, "feed_new_struct", strValueOf2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str).map(new AFunctionS452S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(440), 25)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(userLiveStatus, user3, interfaceC786330UmC, 22), 196), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(pandaHeaderAvatarUser2, 563), 196));
            } else {
                User user4 = ((PandaHeaderAvatarUser) aLambdaS123S0101000_19.l0).v;
                if (user4 != null && !user4.isLive()) {
                    ((PandaHeaderAvatarUser) aLambdaS123S0101000_19.l0).LJLLJ();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(ViewOnClickListenerC820700W1h viewOnClickListenerC820700W1h, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = viewOnClickListenerC820700W1h;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(PrivacyUserPermissionDialogFragment privacyUserPermissionDialogFragment, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = privacyUserPermissionDialogFragment;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(C0W0I c0w0i, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0w0i;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(AccountOverseasEmailInputEmailContainerFragment accountOverseasEmailInputEmailContainerFragment, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = accountOverseasEmailInputEmailContainerFragment;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(C0W0Z c0w0z, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0w0z;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(ContactAuthManagerFragment contactAuthManagerFragment, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = contactAuthManagerFragment;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(C820410W0e c820410W0e, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c820410W0e;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0101000_19(PhoneSmsLoginInputPhoneFragmentV2 phoneSmsLoginInputPhoneFragmentV2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = phoneSmsLoginInputPhoneFragmentV2;
        this.i1 = i;
    }
}
