package kotlin.jvm.internal;

import X.C0W21;
import X.C2253641D2p;
import X.C2397761Imx;
import X.InterfaceC787010UnI;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.wgamex.gameinvite.AudienceInviteDialogFragment;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLiveStatusHelper;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS39S0301000_19 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S0301000_19 aLambdaS39S0301000_19, Object obj) {
        ((TextView) aLambdaS39S0301000_19.l1).setText(((AudienceInviteDialogFragment) aLambdaS39S0301000_19.l2).getString(aLambdaS39S0301000_19.i3, Integer.valueOf(((Ref.IntRef) aLambdaS39S0301000_19.l0).element)));
        ((Ref.IntRef) aLambdaS39S0301000_19.l0).element--;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S0301000_19 aLambdaS39S0301000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ISettingControlItemDialog) aLambdaS39S0301000_19.l1).setChecked((View) aLambdaS39S0301000_19.l0);
            C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
            PushSettings pushSettingsCache = c2397761Imx.getPushSettingsCache();
            if (pushSettingsCache != null) {
                pushSettingsCache.u(aLambdaS39S0301000_19.i3);
                c2397761Imx.updatePushSettingsCache(pushSettingsCache);
            }
            ((C0W21) aLambdaS39S0301000_19.l2).b.getClass();
            PrivacySettingViewModel.gl1().postValue(Integer.valueOf(aLambdaS39S0301000_19.i3));
            if (aLambdaS39S0301000_19.i3 == 1) {
                C2253641D2p.LIZIZ.LJJI();
            }
        } else {
            DmtToast.makeNeutralToast(((C0W21) aLambdaS39S0301000_19.l2).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS39S0301000_19 aLambdaS39S0301000_19, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            PrivacySettingViewModel privacySettingViewModel = (PrivacySettingViewModel) aLambdaS39S0301000_19.l2;
            int i = aLambdaS39S0301000_19.i3;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.v.getValue().setValue(Integer.valueOf(i));
            if (aLambdaS39S0301000_19.i3 == 1) {
                C2253641D2p.LIZIZ.LJJI();
            }
        } else {
            DmtToast.makeNeutralToast((FragmentActivity) aLambdaS39S0301000_19.l0, R.string.__res_0x7f116c57).show();
        }
        Function1 function1 = (Function1) aLambdaS39S0301000_19.l1;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S0301000_19 aLambdaS39S0301000_19, Object obj) throws JSONException {
        HashMap map = (HashMap) obj;
        Intrinsics.checkNotNull(map);
        Integer numValueOf = Integer.valueOf(aLambdaS39S0301000_19.i3);
        Object map2 = map.get(numValueOf);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(numValueOf, map2);
        }
        Long lValueOf = Long.valueOf(((Ref.LongRef) aLambdaS39S0301000_19.l1).element);
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS39S0301000_19.l1;
        Object obj2 = ((Map) map2).get(lValueOf);
        Object obj3 = obj2;
        if (obj2 == null) {
            UserLiveStatus userLiveStatus = new UserLiveStatus();
            userLiveStatus.LJFF(longRef.element);
            userLiveStatus.setRoomId(0L);
            userLiveStatus.setLiveStatus(0);
            obj3 = userLiveStatus;
        }
        UserLiveStatus userLiveStatus2 = (UserLiveStatus) obj3;
        if (((Ref.LongRef) aLambdaS39S0301000_19.l1).element != userLiveStatus2.LIZLLL()) {
            FeedCacheLiveStatusHelper.LIZIZ.onError(new Exception("User is not same"));
        } else if (((User) aLambdaS39S0301000_19.l2).roomId == userLiveStatus2.LIZJ() && ((User) aLambdaS39S0301000_19.l2).liveStatus == userLiveStatus2.getLiveStatus()) {
            FeedCacheLiveStatusHelper.LIZIZ.onError(new Exception("No need to update"));
        } else if (userLiveStatus2.getLiveStatus() != 0) {
            FeedCacheLiveStatusHelper feedCacheLiveStatusHelper = FeedCacheLiveStatusHelper.LIZ;
            InterfaceC787010UnI interfaceC787010UnI = (InterfaceC787010UnI) aLambdaS39S0301000_19.l0;
            feedCacheLiveStatusHelper.getClass();
            if (interfaceC787010UnI != null) {
                String strValueOf = String.valueOf(userLiveStatus2.LIZJ());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(strValueOf, userLiveStatus2.LIZ());
                String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheLiveStatusHelper$refreshRoomByFetchInfo$1$requestTag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                }).second;
                LiveStateApi liveStateApiLJI = interfaceC787010UnI.LJI();
                String strValueOf2 = String.valueOf(userLiveStatus2.getLiveStatus());
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNull(str);
                liveStateApiLJI.getMultipleRoomByScene(strValueOf, "feed_new_struct", strValueOf2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str).map(new AFunctionS452S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(326), 15)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(userLiveStatus2, 452), 126), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(327), 126));
            }
        } else {
            FeedCacheLiveStatusHelper.LIZIZ.onNext(new Pair<>(userLiveStatus2, ""));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0301000_19(PrivacySettingViewModel privacySettingViewModel, PrivacySettingViewModel privacySettingViewModel2, int i, FragmentActivity fragmentActivity, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = privacySettingViewModel;
        this.i3 = privacySettingViewModel2;
        this.l0 = i;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0301000_19(TextView textView, AudienceInviteDialogFragment audienceInviteDialogFragment, int i, Ref.IntRef intRef, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = textView;
        this.l2 = audienceInviteDialogFragment;
        this.i3 = i;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0301000_19(ISettingControlItemDialog iSettingControlItemDialog, View view, C0W21 c0w21, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = iSettingControlItemDialog;
        this.l0 = view;
        this.l2 = c0w21;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0301000_19(int i, Ref.LongRef longRef, User user, InterfaceC787010UnI interfaceC787010UnI, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.l1 = longRef;
        this.l2 = user;
        this.l0 = interfaceC787010UnI;
    }
}
