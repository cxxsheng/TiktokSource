package com.ss.android.ugc.aweme.forward.entrance;

import X.AbstractC1082920eB5;
import X.AbstractC1088120eJT;
import X.C1081400e8d;
import X.C1084410eDU;
import X.C1093580eSH;
import X.C1171004bJ;
import X.InterfaceC1081140e8D;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ImageCommentStruct;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DailyPresenter extends AbstractC1088120eJT {
    public final ChannelKey d = ChannelKey.share_to_daily;

    static {
        ChannelKey channelKey = ChannelKey.f66default;
    }

    @Override // X.AbstractC1066610dkm
    public final InterfaceC1081140e8D Y() {
        return this.d;
    }

    public final void m0() {
        super.X();
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public final boolean U() {
        MutableLiveData<Boolean> mutableLiveData;
        C1093580eSH.LIZIZ.getCommonService().LJI();
        C1084410eDU c1084410eDU = C1084410eDU.LIZ;
        Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
        Integer numValueOf = Integer.valueOf(AbstractC1088120eJT.f0(Z()).LJI());
        Boolean value = null;
        SocialIMViewModel socialIMViewModel = (SocialIMViewModel) AbstractC1088120eJT.f0(Z()).LIZJ(SocialIMViewModel.class, null);
        if (socialIMViewModel != null && (mutableLiveData = socialIMViewModel.a) != null) {
            value = mutableLiveData.getValue();
        }
        return c1084410eDU.LIZ(awemeLIZIZ, numValueOf, value).LIZ;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public final boolean X() {
        String str;
        ImageCommentStruct imageComemntStruct = C1081400e8d.LIZIZ(Z()).getImageComemntStruct();
        if (imageComemntStruct != null) {
            str = imageComemntStruct.commentId;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            DmtToast.makeNeutralToast(getQContext().activity(), R.string.__res_0x7f111686).show();
            return false;
        }
        String string = AbstractC1088120eJT.i0(Z()).getExtras().getString("enter_from", "");
        ALog.i("DailyPresenter", "doForward2StoryWithLoginCheck call");
        if (AccountProxyService.userService().isLogin()) {
            return super.X();
        }
        ALog.i("DailyPresenter", "doForward2StoryWithLoginCheck unLogin");
        AccountProxyService.showLogin(getQContext().activity(), string, "click_forward_to_story", null, new AccountProxyService.OnLoginCallback() { // from class: X.0eDM
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                C1093580eSH.LIZIZ.getCommonService().LJI();
                boolean zLIZIZ = C1084410eDU.LIZ.LIZIZ(C1081400e8d.LIZIZ(this.a.Z()), Integer.valueOf(AbstractC1088120eJT.f0(this.a.Z()).LJI()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doForward2StoryWithLoginCheck afterLogin shouldShow = ");
                sb.append(zLIZIZ);
                ALog.i("DailyPresenter", StringBuilderCache.release(sb));
                if (zLIZIZ) {
                    this.a.m0();
                    return;
                }
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                FragmentActivity fragmentActivityActivity = this.a.getQContext().activity();
                String string2 = this.a.getQContext().context().getString(R.string.__res_0x7f111c61);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                duxToastV2.LJFF(fragmentActivityActivity, new DuxToastContent.DuxToastTextContent(string2), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
            }
        });
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<Boolean> mutableLiveData;
        super.onBind(qModel);
        AbstractC1082920eB5 abstractC1082920eB5F0 = AbstractC1088120eJT.f0(Z());
        SocialIMViewModel socialIMViewModel = (SocialIMViewModel) abstractC1082920eB5F0.LIZJ(SocialIMViewModel.class, null);
        if (socialIMViewModel != null && (mutableLiveData = socialIMViewModel.a) != null) {
            DialogFragment dialogFragment = abstractC1082920eB5F0.LIZLLL;
            Intrinsics.checkNotNull(dialogFragment);
            mutableLiveData.observe(dialogFragment, new C1171004bJ(new ALambdaS886S0100000_2(this, 224)));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
