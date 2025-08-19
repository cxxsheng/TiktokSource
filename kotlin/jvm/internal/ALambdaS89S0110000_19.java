package kotlin.jvm.internal;

import X.C0W1G;
import X.C0W2J;
import X.C1301290jrI;
import X.C1573790qwo;
import X.C19391710n2;
import X.C19424210sH;
import X.C779810Ubg;
import X.C802390VSw;
import X.C818910Vxe;
import X.C820750W1m;
import X.InterfaceC802400VSx;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.creator.btn.FeedBottomCreatorTrainingBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.presenter.ProfileFavoriteSwitchViewModel;
import com.ss.android.ugc.aweme.setting.privacy.closerecommend.CloseRecommendActivity;
import com.ss.android.ugc.aweme.setting.repository.SecretAccountRepo;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLiveSettingFragment;
import com.ss.android.ugc.aweme.setting.ui.action.PrivacyNotFriendShowStoryItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.PrivacyPrivateAccountItemAction;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS89S0110000_19 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0110000_19(boolean z, ProfileFavoriteSwitchViewModel profileFavoriteSwitchViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = profileFavoriteSwitchViewModel;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS89S0110000_19 aLambdaS89S0110000_19, Object obj) {
        C1573790qwo c1573790qwo;
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == BtnShowResult.SUCCESS && aLambdaS89S0110000_19.z1 && (c1573790qwo = ((FeedBottomCreatorTrainingBtnPresenter) aLambdaS89S0110000_19.l0).r) != null) {
            c1573790qwo.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS89S0110000_19 aLambdaS89S0110000_19, Object obj) {
        boolean z;
        BaseLoginMethod it = (BaseLoginMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getUid(), ((BaseLoginMethod) aLambdaS89S0110000_19.l0).getUid()) && (!aLambdaS89S0110000_19.z1 || !(it instanceof PhoneLoginMethod))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS89S0110000_19 aLambdaS89S0110000_19, Object obj) {
        CloseRecommendActivity closeRecommendActivity = (CloseRecommendActivity) aLambdaS89S0110000_19.l0;
        int i = !aLambdaS89S0110000_19.z1 ? 1 : 0;
        closeRecommendActivity.getClass();
        DuxToast.showText(closeRecommendActivity, R.string.__res_0x7f117d7e);
        int i2 = i ^ 1;
        if (closeRecommendActivity.c != null) {
            PrivacySettingViewModel.nl1(i2);
        }
        ((CloseRecommendActivity) aLambdaS89S0110000_19.l0).e = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS89S0110000_19 aLambdaS89S0110000_19, Object obj) {
        Throwable th = (Throwable) obj;
        C820750W1m.LIZ = false;
        CrashlyticsWrapper.logException(th);
        ALog.e("PrivacyNotFriendsSwitchDialogShower", "open fail", th);
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, topActivity, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
        PrivacySettingViewModel privacySettingViewModel = (PrivacySettingViewModel) aLambdaS89S0110000_19.l0;
        boolean z = !aLambdaS89S0110000_19.z1;
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        privacySettingViewModel.getClass();
        PrivacySettingViewModel.ll1(z, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS89S0110000_19 aLambdaS89S0110000_19, Object obj) {
        Context context;
        Throwable th = (Throwable) obj;
        CrashlyticsWrapper.logException(th);
        ALog.e("PrivacyNotFriendShowStoryItemAction", "open fail", th);
        CommonItemView commonItemView = ((PrivacyNotFriendShowStoryItemAction) aLambdaS89S0110000_19.l0).c;
        if (commonItemView != null && (context = commonItemView.getContext()) != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
            PrivacySettingViewModel privacySettingViewModel = ((PrivacyNotFriendShowStoryItemAction) aLambdaS89S0110000_19.l0).b;
            boolean z = !aLambdaS89S0110000_19.z1;
            Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.ll1(z, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS89S0110000_19 aLambdaS89S0110000_19, Object obj) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = (JSONObject) obj;
        String strOptString = null;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            strOptString = jSONObject.optString("message");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (Intrinsics.areEqual(strOptString, "success") && jSONObjectOptJSONObject != null) {
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("switch_status");
            C802390VSw.LIZIZ(0, zOptBoolean);
            InterfaceC802400VSx interfaceC802400VSx = (InterfaceC802400VSx) aLambdaS89S0110000_19.l0;
            if (interfaceC802400VSx != null) {
                interfaceC802400VSx.LIZ(zOptBoolean);
            }
        } else {
            int iOptInt = -1;
            if (jSONObjectOptJSONObject != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("error_code", -1);
            }
            C802390VSw.LIZIZ(iOptInt, aLambdaS89S0110000_19.z1);
            InterfaceC802400VSx interfaceC802400VSx2 = (InterfaceC802400VSx) aLambdaS89S0110000_19.l0;
            if (interfaceC802400VSx2 != null) {
                interfaceC802400VSx2.onFailure(jSONObjectOptJSONObject);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS89S0110000_19 aLambdaS89S0110000_19, Object obj) {
        int i;
        if (((BaseResponse) obj).status_code == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("profile onChangeSuccess: ");
            sb.append(!aLambdaS89S0110000_19.z1 ? 1 : 0);
            CrashlyticsWrapper.log("who_can_see_my_like_list_value", StringBuilderCache.release(sb));
            SharePrefCacheItem<Integer> sharePrefCacheItemLJIILLIIL = C818910Vxe.LIZ.LJIILLIIL();
            if (aLambdaS89S0110000_19.z1) {
                i = 0;
            } else {
                i = 1;
            }
            sharePrefCacheItemLJIILLIIL.LIZLLL(i, false);
            EventBusWrapper.post(new C0W2J());
        }
        ((ProfileFavoriteSwitchViewModel) aLambdaS89S0110000_19.l0).b = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS89S0110000_19 aLambdaS89S0110000_19, Object obj) {
        if (((BaseResponse) obj).status_code == 0) {
            CloseRecommendActivity closeRecommendActivity = (CloseRecommendActivity) aLambdaS89S0110000_19.l0;
            boolean z = aLambdaS89S0110000_19.z1;
            closeRecommendActivity.getClass();
            C19424210sH.LIZIZ.LIZ(!z ? 1 : 0);
            ((CloseRecommendActivity) aLambdaS89S0110000_19.l0).e = false;
        } else {
            CloseRecommendActivity closeRecommendActivity2 = (CloseRecommendActivity) aLambdaS89S0110000_19.l0;
            int i = !aLambdaS89S0110000_19.z1 ? 1 : 0;
            closeRecommendActivity2.getClass();
            DuxToast.showText(closeRecommendActivity2, R.string.__res_0x7f117d7e);
            int i2 = i ^ 1;
            if (closeRecommendActivity2.c != null) {
                PrivacySettingViewModel.nl1(i2);
            }
            ((CloseRecommendActivity) aLambdaS89S0110000_19.l0).e = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS89S0110000_19 aLambdaS89S0110000_19, Object obj) {
        boolean z;
        C779810Ubg.LIZ("enablePrivateAccount, finish");
        ((PrivacyPrivateAccountItemAction) aLambdaS89S0110000_19.l0).b.c.LJ();
        PrivacySettingViewModel privacySettingViewModel = ((PrivacyPrivateAccountItemAction) aLambdaS89S0110000_19.l0).b;
        boolean z2 = aLambdaS89S0110000_19.z1;
        privacySettingViewModel.getClass();
        PrivacySettingViewModel.F.getValue().setValue(Boolean.valueOf(z2));
        C19391710n2.LIZIZ.LJII();
        PrivacySettingViewModel privacySettingViewModel2 = ((PrivacyPrivateAccountItemAction) aLambdaS89S0110000_19.l0).b;
        Integer notMateCanSee = ((SecretAccountRepo.SecretAccountRepoBaseResponse) obj).getNotMateCanSee();
        if (notMateCanSee != null && notMateCanSee.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        privacySettingViewModel2.getClass();
        PrivacySettingViewModel.ll1(z, false);
        PublishSubject<Boolean> publishSubject = C1301290jrI.LIZ;
        C1301290jrI.LIZ.onNext(Boolean.valueOf(aLambdaS89S0110000_19.z1));
        ((PrivacyPrivateAccountItemAction) aLambdaS89S0110000_19.l0).f = false;
        if (aLambdaS89S0110000_19.z1 && !SettingsManager.getInstance().getBooleanValue("private_sync_split_enable", true)) {
            ((PrivacyPrivateAccountItemAction) aLambdaS89S0110000_19.l0).getClass();
            PrivacyPrivateAccountItemAction.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS89S0110000_19 aLambdaS89S0110000_19, Object obj) {
        int i;
        String queryParameter;
        String str;
        String str2;
        String string;
        Intent intent;
        Bundle extras;
        C0W1G dialog = (C0W1G) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        PrivacyManagerLiveSettingFragment privacyManagerLiveSettingFragment = (PrivacyManagerLiveSettingFragment) aLambdaS89S0110000_19.l0;
        boolean z = aLambdaS89S0110000_19.z1;
        privacyManagerLiveSettingFragment.o = dialog;
        if (!privacyManagerLiveSettingFragment.f.isLoading()) {
            privacyManagerLiveSettingFragment.e.LIZLLL(0L);
            if (privacyManagerLiveSettingFragment.f12298m == 0) {
                i = 1;
            } else {
                i = 0;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (z) {
                FragmentActivity activity = privacyManagerLiveSettingFragment.getActivity();
                queryParameter = null;
                if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                    string = extras.getString("uri_string", "");
                } else {
                    string = null;
                }
                Uri uri = Uri.parse(string);
                if (uri != null) {
                    queryParameter = uri.getQueryParameter("enter_from");
                }
            } else {
                queryParameter = "privacy_setting";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", queryParameter);
            if (z) {
                str = "homepage_hot.settings_page";
            } else {
                str = "settings_page";
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", str);
            if (i == 0) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            eventMapBuilderNewBuilder.appendParam("status", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("change_friends_ecom_tag_privacy_settings", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLiveSettingFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLiveSettingFragment", "changeRecommendGoodsToFriendStatusSettings", "(Lcom/ss/android/ugc/aweme/privacy/setting/IPrivacySettingCommonDialogFragment;Z)Z", "0");
            privacyManagerLiveSettingFragment.g = new Pair<>("goods_rec_to_friend", Integer.valueOf(i));
            privacyManagerLiveSettingFragment.f.sendRequest("goods_rec_to_friend", Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0110000_19(BaseLoginMethod baseLoginMethod, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseLoginMethod;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0110000_19(PrivacySettingViewModel privacySettingViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = privacySettingViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0110000_19(CloseRecommendActivity closeRecommendActivity, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = closeRecommendActivity;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0110000_19(PrivacyNotFriendShowStoryItemAction privacyNotFriendShowStoryItemAction, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = privacyNotFriendShowStoryItemAction;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0110000_19(InterfaceC802400VSx interfaceC802400VSx, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC802400VSx;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0110000_19(PrivacyManagerLiveSettingFragment privacyManagerLiveSettingFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = privacyManagerLiveSettingFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0110000_19(PrivacyPrivateAccountItemAction privacyPrivateAccountItemAction, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = privacyPrivateAccountItemAction;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0110000_19(boolean z, FeedBottomCreatorTrainingBtnPresenter feedBottomCreatorTrainingBtnPresenter, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = feedBottomCreatorTrainingBtnPresenter;
    }
}
