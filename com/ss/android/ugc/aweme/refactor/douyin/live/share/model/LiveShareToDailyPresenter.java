package com.ss.android.ugc.aweme.refactor.douyin.live.share.model;

import X.AbstractC1069060doj;
import X.AbstractC1069140dor;
import X.AbstractC1088120eJT;
import X.C0LDV;
import X.C1069070dok;
import X.C1084170eD6;
import X.C14NO;
import X.C20671915o2;
import X.InterfaceC1081140e8D;
import X.InterfaceC1428105bg;
import X.InterfaceC20672115o4;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.model.LiveShareToDailyPresenter;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveShareToDailyPresenter extends AbstractC1088120eJT {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 512));
    public final C20671915o2 e = new VideoShareToDailyListener() { // from class: X.15o2
        @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
        public final void onProgress(int i) {
        }

        @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
        public final void onStart() {
        }

        @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
        public final boolean onAllReady() {
            ((InterfaceC20672115o4) this.LIZ.d.getValue()).dismissProgressDialog();
            FragmentActivity activity = this.LIZ.getQContext().activity();
            Intrinsics.checkNotNullParameter(activity, "activity");
            C1297800jlf c1297800jlfLIZ = C1297810jlg.LIZ(activity);
            if (c1297800jlfLIZ != null) {
                c1297800jlfLIZ.d.setValue(Boolean.TRUE);
            }
            Dialog dialog = this.LIZ.a0().e;
            if (dialog != null) {
                dialog.dismiss();
                return true;
            }
            return true;
        }

        @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
        public final void onAnyFail() {
            Parcelable parcelableLIZIZ;
            C14NO c14no;
            ((InterfaceC20672115o4) this.LIZ.d.getValue()).dismissProgressDialog();
            ShareParams shareParamsLIZIZ = null;
            DuxToast.showToast(this.LIZ.getQContext().activity(), "转发失败", (Drawable) null);
            AbstractC1069060doj abstractC1069060doj = this.LIZ.a0().l;
            if (abstractC1069060doj != null) {
                parcelableLIZIZ = abstractC1069060doj.LIZIZ();
            } else {
                parcelableLIZIZ = null;
            }
            if (parcelableLIZIZ instanceof C14NO) {
                c14no = (C14NO) parcelableLIZIZ;
            } else {
                c14no = null;
            }
            LiveShareToDailyPresenter liveShareToDailyPresenter = this.LIZ;
            if (c14no != null) {
                shareParamsLIZIZ = c14no.LIZIZ();
            }
            liveShareToDailyPresenter.n0(shareParamsLIZIZ, "onAnyFail");
        }

        @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
        public final void onBeforeCompose(Object obj) {
            VideoShareToDailyListener.DefaultImpls.onBeforeCompose(this, obj);
        }
    };
    public final ChannelKey f = ChannelKey.share_to_daily;

    @Override // X.AbstractC1066610dkm
    public final InterfaceC1081140e8D Y() {
        return this.f;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public final boolean X() {
        Parcelable parcelableLIZIZ;
        C14NO c14no;
        ShareChannelModel shareChannelModel;
        C1084170eD6 c1084170eD6LJIL;
        AbstractC1069060doj abstractC1069060doj = a0().l;
        if (abstractC1069060doj != null) {
            parcelableLIZIZ = abstractC1069060doj.LIZIZ();
        } else {
            parcelableLIZIZ = null;
        }
        if ((parcelableLIZIZ instanceof C14NO) && (c14no = (C14NO) parcelableLIZIZ) != null) {
            final ShareParams shareParamsLIZIZ = c14no.LIZIZ();
            AbstractC1069140dor abstractC1069140dorZ = Z();
            if (abstractC1069140dorZ instanceof ShareChannelModel) {
                shareChannelModel = (ShareChannelModel) abstractC1069140dorZ;
            } else {
                shareChannelModel = null;
            }
            if (shareChannelModel != null && (c1084170eD6LJIL = shareChannelModel.LJIL()) != null) {
                c1084170eD6LJIL.LIZ(Z().LJIIJ(), true);
            }
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(getQContext().activity(), shareParamsLIZIZ.getEnterFrom(), "click_shareim_button", null, new AccountProxyService.OnLoginCallback() { // from class: X.15o3
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.m0(shareParamsLIZIZ);
                    }
                });
                return true;
            }
            m0(shareParamsLIZIZ);
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        String.valueOf(System.currentTimeMillis());
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
        QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
        d0((C1069070dok) qModel);
        if (!(qModel2 instanceof ShareChannelModel)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: X.15o5
            @Override // X.InterfaceC1428105bg
            public final void LIZ() {
                this.LIZ.X();
            }
        });
    }

    public final void m0(ShareParams shareParams) {
        Function0<Unit> function0;
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishable()) {
            try {
                ((InterfaceC20672115o4) this.d.getValue()).LJJIJ();
                C0LDV sharePublishParam = shareParams.getSharePublishParam();
                if (sharePublishParam != null && (function0 = sharePublishParam.LJIIIIZZ) != null) {
                    function0.invoke();
                }
                ((InterfaceC20672115o4) this.d.getValue()).LIZ(shareParams, this.e);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.l.sha.mo.liv520", "dopub", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                DuxToast.showToast(getQContext().activity(), "转发失败", (Drawable) null);
                n0(shareParams, e.getMessage());
                return;
            }
        }
        ToastUtils.showToast(getQContext().activity(), "请等待当前发布任务完成后再试");
    }

    public final void n0(ShareParams shareParams, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (shareParams != null) {
            HashMap<String, String> logExtraParams = shareParams.getLogExtraParams();
            Intrinsics.checkNotNullExpressionValue(logExtraParams, "getLogExtraParams(...)");
            linkedHashMap.putAll(logExtraParams);
        }
        linkedHashMap.put("error_code", String.valueOf(0));
        linkedHashMap.put("error_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("launch_publish_fail", linkedHashMap, "com.ss.android.ugc.aweme.refactor.douyin.live.share.model.LiveShareToDailyPresenter", "com.ss.android.ugc.aweme.refactor.douyin.live.share.model.LiveShareToDailyPresenter", "logLaunchPublishFail", "(Lcom/bytedance/android/livehostapi/business/depend/share/ShareParams;ILjava/lang/String;)V", "0");
    }
}
