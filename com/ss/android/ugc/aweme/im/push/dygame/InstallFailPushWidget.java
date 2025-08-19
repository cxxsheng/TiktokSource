package com.ss.android.ugc.aweme.im.push.dygame;

import X.C0XNL;
import X.C19872012iJ;
import X.C1EWD;
import android.view.MotionEvent;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class InstallFailPushWidget extends BaseBannerViewNormative {
    public static final C19872012iJ Companion = new Object() { // from class: X.12iJ
    };
    public final Function0<Unit> mRootViewClickListener;
    public InstallFailPushContent pushContent;

    public boolean com_ss_android_ugc_aweme_im_push_dygame_InstallFailPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_push_dygame_InstallFailPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.mRootViewClickListener;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        C1EWD.LIZJ(3, "InstallFailPushWidget", "InstallFailPushWidget onWindowShow");
        super.onWindowShow();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public NormativeBannerMobParams providerMobParams() {
        InnerPushMessage innerPushMessage;
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        InstallFailPushContent installFailPushContent = this.pushContent;
        if (installFailPushContent != null) {
            innerPushMessage = installFailPushContent.getInnerPushMessage();
        } else {
            innerPushMessage = null;
        }
        normativeBannerMobParams.setInnerPushMessage(innerPushMessage);
        normativeBannerMobParams.getGeneralParams().putAll(MapsKt__MapsKt.toMutableMap(getTrackExtra()));
        return normativeBannerMobParams;
    }

    private final Map<String, String> getTrackExtra() {
        String gameId;
        String gameName;
        String copyWriting;
        int pushType;
        IGameCPTrackService iGameCPTrackServiceLLLILZ;
        String claim_status;
        Pair[] pairArr = new Pair[5];
        InstallFailPushContent installFailPushContent = this.pushContent;
        String str = "";
        if (installFailPushContent == null || (gameId = installFailPushContent.getGameId()) == null) {
            gameId = "";
        }
        pairArr[0] = TuplesKt.to("game_id", gameId);
        InstallFailPushContent installFailPushContent2 = this.pushContent;
        if (installFailPushContent2 == null || (gameName = installFailPushContent2.getGameName()) == null) {
            gameName = "";
        }
        pairArr[1] = TuplesKt.to("game_name", gameName);
        InstallFailPushContent installFailPushContent3 = this.pushContent;
        if (installFailPushContent3 == null || (copyWriting = installFailPushContent3.getCopyWriting()) == null) {
            copyWriting = "";
        }
        pairArr[2] = TuplesKt.to("copy_writing", copyWriting);
        InstallFailPushContent installFailPushContent4 = this.pushContent;
        if (installFailPushContent4 != null && (claim_status = installFailPushContent4.getClaim_status()) != null) {
            str = claim_status;
        }
        pairArr[3] = TuplesKt.to("claim_status", str);
        InstallFailPushContent installFailPushContent5 = this.pushContent;
        if (installFailPushContent5 != null) {
            pushType = installFailPushContent5.getPushType();
        } else {
            pushType = 0;
        }
        pairArr[4] = TuplesKt.to("push_type", String.valueOf(pushType));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Lazy lazy = ServiceCache.LIZ;
        IHostGameCP iHostGameCP = (IHostGameCP) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IHostGameCP.class);
        if (iHostGameCP != null && (iGameCPTrackServiceLLLILZ = iHostGameCP.LLLILZ()) != null) {
            iGameCPTrackServiceLLLILZ.LJIJJLI(mapMutableMapOf);
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstallFailPushWidget(IInnerPushHandler innerPuhHandler) {
        super(innerPuhHandler);
        Intrinsics.checkNotNullParameter(innerPuhHandler, "innerPuhHandler");
        this.mRootViewClickListener = new ALambdaS870S0100000_39(this, 505);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstallFailPushWidget onWindowDismiss isByUser = ");
        sb.append(z);
        C1EWD.LIZJ(3, "InstallFailPushWidget", StringBuilderCache.release(sb));
        super.onWindowDismiss(z);
    }

    public final String getEnterFromForEvent(InstallFailPushContent installFailPushContent) {
        Integer numValueOf;
        if (installFailPushContent != null && (numValueOf = Integer.valueOf(installFailPushContent.getPushType())) != null) {
            if (numValueOf.intValue() == 1) {
                return "vivo_inner_push";
            }
            if (numValueOf.intValue() == 2) {
                return "cloud_inner_push";
            }
            return "inner_push";
        }
        return "inner_push";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public void bindBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof InstallFailPushContent)) {
            return;
        }
        InstallFailPushContent installFailPushContent = (InstallFailPushContent) content;
        this.pushContent = installFailPushContent;
        BaseBannerViewNormative.setAvatarLeftImgRes$default(this, installFailPushContent.getGameIcon(), (AvatarResType) null, (String) null, 6, (Object) null);
        String title = installFailPushContent.getTitle();
        if (title == null) {
            title = "";
        }
        BaseBannerViewNormative.setTitleMain$default(this, title, 0, 2, null);
        BaseBannerViewNormative.setDescriptionMain$default(this, installFailPushContent.getDesc(), false, 0, 6, null);
        String btnStr = installFailPushContent.getBtnStr();
        if (btnStr != null) {
            BaseBannerViewNormative.setTailText$default(this, btnStr, false, false, 6, null);
        } else {
            setTailArrow(true);
        }
    }

    public static boolean com_ss_android_ugc_aweme_im_push_dygame_InstallFailPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(InstallFailPushWidget installFailPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(installFailPushWidget.com_ss_android_ugc_aweme_im_push_dygame_InstallFailPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, installFailPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pus.dyg3.InstallFailPushWidget", "com_ss_android_ugc_aweme_im_push_dygame_InstallFailPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
