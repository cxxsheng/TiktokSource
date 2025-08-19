package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social;

import X.C0FEA;
import X.C0XNL;
import X.C116P;
import X.InterfaceC205053155k;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.PromoteFollowInnerPushWidgetNB;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialInteractionFollowPushBtnStyleOptExp;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1026S0100000_42;
import kotlin.jvm.internal.ALambdaS190S0101000_48;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PromoteFollowInnerPushWidgetNB extends BaseBannerViewNormative {
    public SocialNotificationContent a;
    public int b;
    public final Function1<View, Unit> c;
    public final Function3<? super View, ? super View, ? super View, Unit> d;
    public final Function0<Unit> e;
    public DuxTextView f;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        InnerPushMessage message;
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        SocialNotificationContent socialNotificationContent = this.a;
        if (socialNotificationContent != null) {
            message = socialNotificationContent.getMessage();
        } else {
            message = null;
        }
        normativeBannerMobParams.setInnerPushMessage(message);
        normativeBannerMobParams.getGeneralParams().put("chat_type", "non_real_time_follow");
        return normativeBannerMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromoteFollowInnerPushWidgetNB(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.c = new ALambdaS932S0100000_48(this, 232);
        this.e = new ALambdaS873S0100000_42(this, 380);
        this.d = new ALambdaS1026S0100000_42(this, 10);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.so.PromoteFollowInnerPushWidgetNB", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_PromoteFollowInnerPushWidgetNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof SocialNotificationContent)) {
            return;
        }
        setTailTextClickListener(this.d);
        SocialNotificationContent socialNotificationContent = (SocialNotificationContent) content;
        this.a = socialNotificationContent;
        this.b = Intrinsics.areEqual(socialNotificationContent.getSpecPushType(), "promote_follow_landing") ? 1 : 0;
        if (socialNotificationContent.getAvatar() != null) {
            BaseBannerViewNormative.setAvatarLeftImgRes$default(this, socialNotificationContent.getAvatar(), null, 2, null);
        } else if (socialNotificationContent.getAvatarUrl() != null) {
            BaseBannerViewNormative.setAvatarLeftImgRes$default(this, socialNotificationContent.getAvatarUrl(), (AvatarResType) null, (String) null, 6, (Object) null);
        }
        String title = socialNotificationContent.getTitle();
        if (title == null) {
            title = "";
        }
        BaseBannerViewNormative.setTitleMain$default(this, title, 0, 2, null);
        String secondTitle = socialNotificationContent.getSecondTitle();
        if (secondTitle == null) {
            secondTitle = "";
        }
        BaseBannerViewNormative.setTitleSecond$default(this, secondTitle, 0, 2, null);
        BaseBannerViewNormative.setDescriptionFirst$default(this, "", 0, 2, null);
        CharSequence description = socialNotificationContent.getDescription();
        if (description != null && description.length() != 0) {
            z = false;
            obj = null;
            BaseBannerViewNormative.setDescriptionMain$default(this, socialNotificationContent.getDescription(), true, 0, 4, null);
        } else {
            z = false;
            obj = null;
            BaseBannerViewNormative.setDescriptionMain$default(this, "", false, 0, 6, null);
        }
        String extButtonText = socialNotificationContent.getExtButtonText();
        if (extButtonText != null && extButtonText.length() != 0) {
            BaseBannerViewNormative.setTailText$default(this, extButtonText, false, SocialInteractionFollowPushBtnStyleOptExp.LIZ(), 2, obj);
        } else if (Intrinsics.areEqual(socialNotificationContent.getSpecPushType(), "promote_follow_landing")) {
            BaseBannerViewNormative.setTailText$default(this, C0FEA.LIZ(R.string.__res_0x7f114920), z, z, 6, obj);
        } else {
            BaseBannerViewNormative.setTailText$default(this, C0FEA.LIZ(R.string.__res_0x7f113fec), false, SocialInteractionFollowPushBtnStyleOptExp.LIZ(), 2, obj);
        }
    }

    public final void doAction(int i) {
        String fromUserId;
        String fromSecUid;
        String fromUserId2;
        if (i != 0) {
            if (i == 9) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC205053155k follow = platformAbility.getFollow();
                SocialNotificationContent socialNotificationContent = this.a;
                if (socialNotificationContent != null) {
                    fromUserId = socialNotificationContent.getFromUserId();
                } else {
                    fromUserId = null;
                }
                SocialNotificationContent socialNotificationContent2 = this.a;
                if (socialNotificationContent2 != null) {
                    fromSecUid = socialNotificationContent2.getFromSecUid();
                } else {
                    fromSecUid = null;
                }
                platformAbility.getRelation().LJJJJZ();
                platformAbility.getRelation().LJIL();
                follow.LIZ(fromUserId, fromSecUid, 1, 35, -1, 1, null, new C116P() { // from class: X.15OB
                    @Override // X.C116P
                    public final void LIZIZ(String str) {
                    }

                    @Override // X.C116P
                    public final void LIZ() {
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff1));
                        DuxTextView duxTextView = this.LIZ.f;
                        if (duxTextView != null) {
                            duxTextView.setText(C0FEA.LIZ(R.string.__res_0x7f113fff));
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060192));
                        }
                    }

                    @Override // X.C116P
                    public final void LIZJ() {
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff2));
                        DuxTextView duxTextView = this.LIZ.f;
                        if (duxTextView != null) {
                            duxTextView.setText(C0FEA.LIZ(R.string.__res_0x7f113ffe));
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060192));
                        }
                    }

                    @Override // X.C116P
                    public final void onFailed(Exception exc) {
                        DuxTextView duxTextView;
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff0));
                        PromoteFollowInnerPushWidgetNB promoteFollowInnerPushWidgetNB = this.LIZ;
                        Function1<View, Unit> function1 = promoteFollowInnerPushWidgetNB.c;
                        if (function1 != null && (duxTextView = promoteFollowInnerPushWidgetNB.f) != null) {
                            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView, function1);
                        }
                    }
                });
                HashMap map = new HashMap();
                map.put("follow_type", "mutual");
                map.put("enter_method", "promote_follow_inner_push");
                SocialNotificationContent socialNotificationContent3 = this.a;
                if (socialNotificationContent3 != null && (fromUserId2 = socialNotificationContent3.getFromUserId()) != null) {
                    map.put("to_user_id", fromUserId2);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow", map, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.PromoteFollowInnerPushWidgetNB", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.PromoteFollowInnerPushWidgetNB", "mobFollow", "()V", "0");
                return;
            }
            return;
        }
        BaseBannerView.dismiss$default(this, false, false, new ALambdaS190S0101000_48(this, i, 7), 3, null);
    }
}
