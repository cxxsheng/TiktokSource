package com.minigame.merge.miniapp.business.aweme;

import X.C0IZ9;
import X.C0J1S;
import X.C472780IZd;
import X.C473260IaP;
import X.C482310Ip0;
import X.C494450JKm;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.byted.mgl.merge.service.api.aweme.AwemeHomePageCaptionListener;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.byted.mgl.merge.service.api.aweme.FollowDesignateAwemeUserCallback;
import com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback;
import com.byted.mgl.merge.service.api.aweme.OpenAwemeUserProfileCallback;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeIncentiveCardCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnEncourageCardStateApiInvokeParamBuilder;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.jsbridge.JsBridge;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AwemeServiceImpl extends AwemeService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService
    public void tryShowEntranceCaption(String componentText, AwemeHomePageCaptionListener callback) {
        Intrinsics.checkNotNullParameter(componentText, "componentText");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService
    public boolean hasAwemeDepend() {
        if (BdpManager.getInst().getService(BdpAwemeService.class) != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService
    public boolean hasLogin() {
        return ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService
    public void getFollowAwemeModel(final AwemeCallback awemeCallback) {
        SuffixMetaServiceInterface suffixMetaServiceInterface = (SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class);
        if (suffixMetaServiceInterface != null) {
            SuffixMetaEntity orNull = suffixMetaServiceInterface.getOrNull(true);
            if (orNull != null) {
                String str = orNull.f;
                Intrinsics.checkNotNullExpressionValue(str, "suffixMetaEntity.awemeUserId");
                String str2 = orNull.g;
                Intrinsics.checkNotNullExpressionValue(str2, "suffixMetaEntity.awemeSecUserId");
                FollowAwemeModel followAwemeModel = new FollowAwemeModel(str, str2, orNull.h);
                if (awemeCallback != null) {
                    awemeCallback.onSuccess(followAwemeModel);
                    return;
                }
                return;
            }
            suffixMetaServiceInterface.getRemoteImmediately(new C0J1S() { // from class: X.0JKl
                @Override // X.C0J1S
                public final void onError(String str3) {
                    AwemeCallback awemeCallback2 = awemeCallback;
                    if (awemeCallback2 != null) {
                        if (str3 == null) {
                            str3 = "unknown";
                        }
                        awemeCallback2.onFailure(str3);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0022 A[PHI: r1
                  0x0022: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:8:0x000c, B:12:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.C0J1S
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity r5) {
                    /*
                        r4 = this;
                        com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel r3 = new com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel
                        r2 = 0
                        if (r5 == 0) goto L7
                        java.lang.String r2 = r5.f
                    L7:
                        java.lang.String r1 = ""
                        if (r2 != 0) goto Lc
                        r2 = r1
                    Lc:
                        if (r5 == 0) goto L22
                        java.lang.String r0 = r5.g
                        if (r0 == 0) goto L13
                        r1 = r0
                    L13:
                        if (r5 == 0) goto L22
                        boolean r0 = r5.h
                    L17:
                        r3.<init>(r2, r1, r0)
                        com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback r0 = r1
                        if (r0 == 0) goto L21
                        r0.onSuccess(r3)
                    L21:
                        return
                    L22:
                        r0 = 0
                        goto L17
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C494440JKl.onSuccess(com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity):void");
                }
            });
            return;
        }
        if (awemeCallback == null) {
            return;
        }
        awemeCallback.onFailure("SuffixMetaServiceInterface is null");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService
    public void showIncentiveCard(FragmentActivity activity, AwemeIncentiveCardCallback listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpAppContext appContext = getAppContext();
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_follow_card_api", appContext, null, null);
        c473260IaP.LIZ.kv("request_type", "cp_request");
        c473260IaP.LIZ();
        BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
        if (bdpMiniAppService == null) {
            listener.onFailure(-6, "service is null");
            return;
        }
        if (!((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJFF) {
            listener.onFailure(-7, "user not login");
            return;
        }
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("bdp_incentive_card");
        if (jSONObjectLIZIZ == null) {
            listener.onFailure(-5, "close");
            return;
        }
        int iOptInt = jSONObjectLIZIZ.optInt("card", -1);
        if (iOptInt == -1) {
            listener.onFailure(-5, "not show card");
            return;
        }
        C0IZ9.LIZ("mp_follow_card_show", getAppContext(), null, null).LIZ();
        bdpMiniAppService.showIncentiveCard(getAppContext(), activity, iOptInt, new BdpMiniAppService.BdpIncentiveCardResultListener() { // from class: X.0JIK
            @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.BdpIncentiveCardResultListener
            public final void onResult(int i2, int i3) {
                String str;
                JsBridge jsBridge;
                IApiRuntimeBase jSCoreApiRuntime;
                if (i2 != 0 && i2 != 1) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                C482310Ip0.LJIJJLI(i3, str, this.LIZ.getAppContext());
                JsRuntime orNull = ((JsRuntimeService) this.LIZ.getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
                if (orNull != null && (jsBridge = orNull.jsBridge) != null) {
                    IApiRuntimeBase jSCoreApiRuntime2 = jsBridge.getJSCoreApiRuntime();
                    OnEncourageCardStateApiInvokeParamBuilder onEncourageCardStateApiInvokeParamBuilderCreate = OnEncourageCardStateApiInvokeParamBuilder.create();
                    onEncourageCardStateApiInvokeParamBuilderCreate.followCount(Integer.valueOf(i3));
                    onEncourageCardStateApiInvokeParamBuilderCreate.followState(Integer.valueOf(i2));
                    BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onEncourageCardStateApiInvokeParamBuilderCreate.build();
                    Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().followCount(fol…followState(code).build()");
                    if (jSCoreApiRuntime2 != null && (jSCoreApiRuntime = jsBridge.getJSCoreApiRuntime()) != null) {
                        jSCoreApiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(jSCoreApiRuntime2, "onEncourageCardState", bdpCpApiInvokeParamBuild).build());
                    }
                }
            }
        });
        listener.onSuccess();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService
    public void checkFollowAwemeState(String uid, String secUid, FollowAwemeCallback followAwemeCallback) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        C494450JKm.LIZ(1, uid, secUid, followAwemeCallback);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService
    public void followDesignateAwemeUser(Activity activity, String secUid, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).followDesignateAwemeUser(activity, secUid, followDesignateAwemeUserCallback);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService
    public void openCardProfilePanel(Activity activity, String secUid, String launchFrom, OnProfileCardOpenCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).openCardProfilePanel(activity, secUid, launchFrom, callback);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService
    public void openAwemeUserProfile(Activity activity, final String uid, final String secUid, final boolean z, final FollowAwemeCallback followAwemeCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService != null) {
            bdpAwemeService.openAwemeUserProfile(activity, uid, secUid, getAppContext().getAppInfo().isGame(), z, new OpenAwemeUserProfileCallback() { // from class: X.0JKq
                @Override // com.byted.mgl.merge.service.api.aweme.OpenAwemeUserProfileCallback
                public final void onSuccess() {
                    if (z) {
                        C494450JKm.LIZ(2, uid, secUid, followAwemeCallback);
                        return;
                    }
                    FollowAwemeCallback followAwemeCallback2 = followAwemeCallback;
                    if (followAwemeCallback2 == null) {
                        return;
                    }
                    followAwemeCallback2.onFollowAwemeResult(null);
                }

                @Override // com.byted.mgl.merge.service.api.aweme.OpenAwemeUserProfileCallback
                public final void onFailure(int i, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    FollowAwemeCallback followAwemeCallback2 = followAwemeCallback;
                    if (followAwemeCallback2 != null) {
                        followAwemeCallback2.onFailure(i, msg);
                    }
                }
            });
        }
    }
}
