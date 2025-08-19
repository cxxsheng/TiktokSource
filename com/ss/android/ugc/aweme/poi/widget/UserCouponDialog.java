package com.ss.android.ugc.aweme.poi.widget;

import X.C041T;
import X.C1002310c54;
import X.C16A8;
import X.C297830Bf8;
import X.C556160Lkp;
import X.C787680UoN;
import X.C817970Vw8;
import Y.ACListenerS43S0100000_6;
import Y.AContinuationS693S0100000_49;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.feed.widget.price.PriceView;
import com.ss.android.ugc.aweme.poi.api.UserCouponApi;
import com.ss.android.ugc.aweme.poi.model.InStoreButton;
import com.ss.android.ugc.aweme.poi.model.InStoreCoupon;
import com.ss.android.ugc.aweme.poi.model.InStoreCouponMerchantUserInfo;
import com.ss.android.ugc.aweme.poi.model.InStoreCouponPage;
import com.ss.android.ugc.aweme.poi.model.UserCouponGetResponse;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.ALambdaS76S1000000_25;
import kotlin.jvm.internal.ALambdaS98S1000000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class UserCouponDialog extends AppCompatDialog {
    public static final C297830Bf8 Companion = new C297830Bf8();
    public long activityId;
    public boolean alreadyFollow;
    public boolean commitFailedHappen;
    public InStoreCouponPage currentCouponPage;
    public String extraInfo;
    public boolean intoSecondScene;
    public Map<String, String> lifeScanLogMap;
    public String materialId;
    public String materialPoiId;
    public String pageType;
    public long toUserId;
    public DuxButton userAcceptTitle;
    public CircleImageView userAvatar;
    public SmartImageView userBackground;
    public CircleImageView userCheckMarker;
    public SmartImageView userCouponBackground;
    public DmtTextView userCouponPriceSubtitle;
    public PriceView userCouponPriceTitle;
    public DmtTextView userCouponSubtitle;
    public DmtTextView userCouponTitle;
    public DuxButton userDeclineTitle;
    public DmtTextView userNickName;
    public DmtTextView userTitle;

    public final DuxButton getUserAcceptTitle() {
        return this.userAcceptTitle;
    }

    public final CircleImageView getUserAvatar() {
        return this.userAvatar;
    }

    public final SmartImageView getUserBackground() {
        return this.userBackground;
    }

    public final CircleImageView getUserCheckMarker() {
        return this.userCheckMarker;
    }

    public final SmartImageView getUserCouponBackground() {
        return this.userCouponBackground;
    }

    public final DmtTextView getUserCouponPriceSubtitle() {
        return this.userCouponPriceSubtitle;
    }

    public final PriceView getUserCouponPriceTitle() {
        return this.userCouponPriceTitle;
    }

    public final DmtTextView getUserCouponSubtitle() {
        return this.userCouponSubtitle;
    }

    public final DmtTextView getUserCouponTitle() {
        return this.userCouponTitle;
    }

    public final DuxButton getUserDeclineTitle() {
        return this.userDeclineTitle;
    }

    public final DmtTextView getUserNickName() {
        return this.userNickName;
    }

    public final DmtTextView getUserTitle() {
        return this.userTitle;
    }

    public final void followGetCoupon() {
        DuxButton duxButton = this.userAcceptTitle;
        if (duxButton != null) {
            duxButton.startLoading();
        }
        UserCouponApi.API api = UserCouponApi.LIZ;
        long j = this.activityId;
        long j2 = this.toUserId;
        String str = this.materialId;
        String str2 = this.extraInfo;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        UserCouponApi.API api2 = UserCouponApi.LIZ;
        if (str != null) {
            str3 = str;
        }
        api2.commitUserProfileCoupon(j, j2, str3, str2).continueWith(new AContinuationS693S0100000_49(this, 6), Task.UI_THREAD_EXECUTOR);
    }

    private final void initView() {
        this.userBackground = (SmartImageView) findViewById(R.id._3z__res_0x7f0ac27f);
        this.userAvatar = (CircleImageView) findViewById(R.id.user_avatar);
        this.userNickName = (DmtTextView) findViewById(R.id._32s_res_0x7f0ac2e5);
        this.userTitle = (DmtTextView) findViewById(R.id._32__res_0x7f0ac2f8);
        this.userCouponBackground = (SmartImageView) findViewById(R.id._30l_res_0x7f0ac28e);
        this.userCouponPriceTitle = (PriceView) findViewById(R.id._30n_res_0x7f0ac290);
        this.userCouponPriceSubtitle = (DmtTextView) findViewById(R.id._30m_res_0x7f0ac28f);
        this.userCouponTitle = (DmtTextView) findViewById(R.id._30p_res_0x7f0ac292);
        this.userCouponSubtitle = (DmtTextView) findViewById(R.id._30o_res_0x7f0ac291);
        this.userAcceptTitle = (DuxButton) findViewById(R.id._3zo_res_0x7f0ac268);
        this.userDeclineTitle = (DuxButton) findViewById(R.id._30q_res_0x7f0ac293);
        this.userCheckMarker = (CircleImageView) findViewById(R.id._30h_res_0x7f0ac28a);
        DuxButton duxButton = this.userAcceptTitle;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS43S0100000_6(this, 548));
        }
        DuxButton duxButton2 = this.userDeclineTitle;
        if (duxButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS43S0100000_6(this, 549));
        }
    }

    public final void setUserAcceptTitle(DuxButton duxButton) {
        this.userAcceptTitle = duxButton;
    }

    public final void setUserAvatar(CircleImageView circleImageView) {
        this.userAvatar = circleImageView;
    }

    public final void setUserBackground(SmartImageView smartImageView) {
        this.userBackground = smartImageView;
    }

    public final void setUserCheckMarker(CircleImageView circleImageView) {
        this.userCheckMarker = circleImageView;
    }

    public final void setUserCouponBackground(SmartImageView smartImageView) {
        this.userCouponBackground = smartImageView;
    }

    public final void setUserCouponPriceSubtitle(DmtTextView dmtTextView) {
        this.userCouponPriceSubtitle = dmtTextView;
    }

    public final void setUserCouponPriceTitle(PriceView priceView) {
        this.userCouponPriceTitle = priceView;
    }

    public final void setUserCouponSubtitle(DmtTextView dmtTextView) {
        this.userCouponSubtitle = dmtTextView;
    }

    public final void setUserCouponTitle(DmtTextView dmtTextView) {
        this.userCouponTitle = dmtTextView;
    }

    public final void setUserDeclineTitle(DuxButton duxButton) {
        this.userDeclineTitle = duxButton;
    }

    public final void setUserNickName(DmtTextView dmtTextView) {
        this.userNickName = dmtTextView;
    }

    public final void setUserTitle(DmtTextView dmtTextView) {
        this.userTitle = dmtTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserCouponDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setContentView(R.layout.__res_0x7f0d0bb9);
        setCanceledOnTouchOutside(true);
        initView();
    }

    public final void fillPage(final InStoreCouponPage inStoreCouponPage) {
        String title;
        InStoreButton decline;
        String title2;
        InStoreButton accept;
        InStoreCoupon coupon;
        String subtitle;
        String title3;
        InStoreCoupon coupon2;
        String price_subtitle;
        InStoreCoupon coupon3;
        String title4;
        String nick_name;
        InStoreCouponMerchantUserInfo merchant_user_info;
        UrlModel urlModelLIZIZ;
        InStoreCouponMerchantUserInfo merchant_user_info2;
        UrlStruct avatar;
        this.currentCouponPage = inStoreCouponPage;
        try {
            CircleImageView circleImageView = this.userAvatar;
            if (inStoreCouponPage != null && (merchant_user_info2 = inStoreCouponPage.getMerchant_user_info()) != null && (avatar = merchant_user_info2.getAvatar()) != null) {
                urlModelLIZIZ = C16A8.LIZIZ(avatar);
            } else {
                urlModelLIZIZ = null;
            }
            FrescoHelper.LJIIJJI(urlModelLIZIZ, circleImageView);
            FrescoHelper.bindImage(this.userBackground, "https://lf3-static.bytednsdoc.com/obj/eden-cn/zljybvzly_lcpahu_lmps_shjvs/ljhwZthlaukjlkulzlp/img/common/social/user_profile_bg.png");
            setBitmapFromCDN(this.userCouponBackground, "social/user_profile_coupon_bg.png");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.w.use29", "fil1pag", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("UserCouponDialog", e.getMessage());
        }
        DmtTextView dmtTextView = this.userNickName;
        String str = "";
        if (dmtTextView != null) {
            if (inStoreCouponPage == null || (merchant_user_info = inStoreCouponPage.getMerchant_user_info()) == null || (nick_name = merchant_user_info.getNick_name()) == null) {
                nick_name = "";
            }
            dmtTextView.setText(nick_name);
        }
        DmtTextView dmtTextView2 = this.userTitle;
        if (dmtTextView2 != null) {
            if (inStoreCouponPage == null || (title4 = inStoreCouponPage.getTitle()) == null) {
                title4 = "";
            }
            dmtTextView2.setText(title4);
        }
        PriceView priceView = this.userCouponPriceTitle;
        if (priceView != null) {
            TimonTransmit.android_view_View_post(priceView, new Runnable() { // from class: com.ss.android.ugc.aweme.poi.widget.UserCouponDialog.fillPage.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String price_title;
                    InStoreCoupon coupon4;
                    InStoreCouponPage inStoreCouponPage2 = inStoreCouponPage;
                    if (inStoreCouponPage2 != null && (coupon4 = inStoreCouponPage2.getCoupon()) != null) {
                        price_title = coupon4.getPrice_title();
                    } else {
                        price_title = null;
                    }
                    UserCouponDialog userCouponDialog = this;
                    if (price_title == null) {
                        price_title = "0";
                    }
                    if (price_title.length() >= 4) {
                        if (price_title.length() >= 5) {
                            PriceView userCouponPriceTitle = userCouponDialog.getUserCouponPriceTitle();
                            if (userCouponPriceTitle != null) {
                                userCouponPriceTitle.setTextSize(18.0f);
                            }
                        } else {
                            PriceView userCouponPriceTitle2 = userCouponDialog.getUserCouponPriceTitle();
                            if (userCouponPriceTitle2 != null) {
                                userCouponPriceTitle2.setTextSize(22.0f);
                            }
                        }
                    } else {
                        PriceView userCouponPriceTitle3 = userCouponDialog.getUserCouponPriceTitle();
                        if (userCouponPriceTitle3 != null) {
                            userCouponPriceTitle3.setTextSize(26.0f);
                        }
                    }
                    PriceView userCouponPriceTitle4 = userCouponDialog.getUserCouponPriceTitle();
                    if (userCouponPriceTitle4 != null) {
                        userCouponPriceTitle4.updatePrice(new ALambdaS98S1000000_49(price_title, 5));
                    }
                }
            });
        }
        DmtTextView dmtTextView3 = this.userCouponPriceSubtitle;
        if (dmtTextView3 != null) {
            if (inStoreCouponPage == null || (coupon3 = inStoreCouponPage.getCoupon()) == null || (price_subtitle = coupon3.getPrice_subtitle()) == null) {
                price_subtitle = "";
            }
            dmtTextView3.setText(price_subtitle);
        }
        DmtTextView dmtTextView4 = this.userCouponTitle;
        if (dmtTextView4 != null) {
            if (inStoreCouponPage == null || (coupon2 = inStoreCouponPage.getCoupon()) == null || (title3 = coupon2.getTitle()) == null) {
                title3 = "";
            }
            dmtTextView4.setText(title3);
        }
        DmtTextView dmtTextView5 = this.userCouponSubtitle;
        if (dmtTextView5 != null) {
            if (inStoreCouponPage != null && (coupon = inStoreCouponPage.getCoupon()) != null && (subtitle = coupon.getSubtitle()) != null) {
                str = subtitle;
            }
            dmtTextView5.setText(str);
        }
        DuxButton duxButton = this.userAcceptTitle;
        if (duxButton != null) {
            if (inStoreCouponPage == null || (accept = inStoreCouponPage.getAccept()) == null || (title2 = accept.getTitle()) == null) {
                title2 = "关注并领券";
            }
            duxButton.setText(title2);
        }
        DuxButton duxButton2 = this.userDeclineTitle;
        if (duxButton2 != null) {
            if (inStoreCouponPage == null || (decline = inStoreCouponPage.getDecline()) == null || (title = decline.getTitle()) == null) {
                title = "稍后再说";
            }
            duxButton2.setText(title);
        }
        if (this.intoSecondScene) {
            CircleImageView circleImageView2 = this.userCheckMarker;
            if (circleImageView2 != null) {
                circleImageView2.setVisibility(0);
                return;
            }
            return;
        }
        CircleImageView circleImageView3 = this.userCheckMarker;
        if (circleImageView3 == null) {
            return;
        }
        circleImageView3.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setBitmapFromCDN(View view, String str) {
        C817970Vw8 c817970Vw8LIZ = new C787680UoN(str, false).LIZ();
        final ALambdaS107S1200000_25 aLambdaS107S1200000_25 = new ALambdaS107S1200000_25(this, str, view, 8);
        final ALambdaS76S1000000_25 aLambdaS76S1000000_25 = new ALambdaS76S1000000_25(str, 5);
        LightenImageRequestBuilder lightenImageRequestBuilderLIZ = c817970Vw8LIZ.LIZ();
        final Function0 function0 = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        lightenImageRequestBuilderLIZ.loadBitmap(new ImageLoadListener() { // from class: X.04GO
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                Function1<Throwable, Unit> function1 = aLambdaS76S1000000_25;
                if (function1 != null) {
                    function1.invoke(th);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                Function1<Bitmap, Unit> function1 = aLambdaS107S1200000_25;
                if (function1 != null) {
                    function1.invoke(bitmap);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
                Function1<Float, Unit> function1 = objArr;
                if (function1 != null) {
                    function1.invoke(Float.valueOf(f));
                }
            }
        });
    }

    private final EventMapBuilder buildCommonParams(InStoreCouponPage inStoreCouponPage, boolean z) {
        long jLongValue;
        Long merchant_id;
        InStoreCoupon coupon;
        InStoreCouponMerchantUserInfo merchant_user_info;
        InStoreCouponMerchantUserInfo merchant_user_info2;
        Long user_id;
        long jLongValue2;
        InStoreCouponMerchantUserInfo merchant_user_info3;
        Long user_id2;
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (inStoreCouponPage != null && (merchant_user_info3 = inStoreCouponPage.getMerchant_user_info()) != null && (user_id2 = merchant_user_info3.getUser_id()) != null) {
                jLongValue2 = user_id2.longValue();
            } else {
                jLongValue2 = this.toUserId;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", jLongValue2);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            return eventMapBuilderNewBuilder;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (inStoreCouponPage != null && (merchant_user_info2 = inStoreCouponPage.getMerchant_user_info()) != null && (user_id = merchant_user_info2.getUser_id()) != null) {
            jLongValue = user_id.longValue();
        } else {
            jLongValue = this.toUserId;
        }
        eventMapBuilderNewBuilder2.appendParam("to_user_id", jLongValue);
        Long coupon_id = null;
        if (inStoreCouponPage != null && (merchant_user_info = inStoreCouponPage.getMerchant_user_info()) != null) {
            merchant_id = merchant_user_info.getMerchant_id();
        } else {
            merchant_id = null;
        }
        eventMapBuilderNewBuilder2.appendParam("to_merchant_id", merchant_id);
        if (inStoreCouponPage != null && (coupon = inStoreCouponPage.getCoupon()) != null) {
            coupon_id = coupon.getCoupon_id();
        }
        eventMapBuilderNewBuilder2.appendParam("to_coupon_id", coupon_id);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
        return eventMapBuilderNewBuilder2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069 A[PHI: r3
      0x0069: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:17:0x0064, B:5:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void postClickEvent(com.ss.android.ugc.aweme.poi.model.InStoreCouponPage r7, boolean r8) {
        /*
            r6 = this;
            boolean r0 = r6.intoSecondScene
            if (r0 == 0) goto L62
            java.lang.String r3 = "life_follow_get_coupon_success_panel_click"
            if (r8 == 0) goto L69
            java.lang.String r5 = "click_use"
        La:
            r2 = 0
            r1 = 0
            r0 = 2
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = buildCommonParams$default(r6, r7, r1, r0, r2)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "others_homepage"
            r4.appendParam(r1, r0)
            java.lang.String r0 = "enter_method"
            r4.appendParam(r0, r5)
            java.lang.String r1 = "material_id"
            java.lang.String r0 = r6.materialId
            r4.appendParam(r1, r0)
            java.lang.String r1 = "material_poi_id"
            java.lang.String r0 = r6.materialPoiId
            r4.appendParam(r1, r0)
            java.lang.String r0 = r6.pageType
            boolean r0 = X.C041T.LIZ(r0)
            if (r0 == 0) goto L3a
            java.lang.String r1 = "page_type"
            java.lang.String r0 = r6.pageType
            r4.appendParam(r1, r0)
        L3a:
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.lifeScanLogMap
            if (r0 == 0) goto L6c
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L46:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r4.appendParam(r1, r0)
            goto L46
        L62:
            java.lang.String r3 = "life_follow_get_coupon_panel_click"
            if (r8 == 0) goto L69
            java.lang.String r5 = "click_get_coupon"
            goto La
        L69:
            java.lang.String r5 = "click_later"
            goto La
        L6c:
            java.util.Map r1 = r4.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.C1002310c54.LIZJ(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.widget.UserCouponDialog.postClickEvent(com.ss.android.ugc.aweme.poi.model.InStoreCouponPage, boolean):void");
    }

    public final void syncFollowStatus(InStoreCouponPage inStoreCouponPage, boolean z) {
        int i;
        String strValueOf = String.valueOf(this.toUserId);
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        C556160Lkp.LIZ.LJJII(new FollowStatus(strValueOf, i));
        if (!this.alreadyFollow) {
            EventMapBuilder eventMapBuilderBuildCommonParams = buildCommonParams(inStoreCouponPage, true);
            eventMapBuilderBuildCommonParams.appendParam("enter_from", "others_homepage");
            eventMapBuilderBuildCommonParams.appendParam("enter_method", "click_get_coupon_panel");
            eventMapBuilderBuildCommonParams.appendParam("material_id", this.materialId);
            eventMapBuilderBuildCommonParams.appendParam("material_poi_id", this.materialPoiId);
            if (C041T.LIZ(this.pageType)) {
                eventMapBuilderBuildCommonParams.appendParam("page_type", this.pageType);
            }
            Map<String, String> map = this.lifeScanLogMap;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    eventMapBuilderBuildCommonParams.appendParam(entry.getKey(), entry.getValue());
                }
            }
            Map<String, String> mapBuilder = eventMapBuilderBuildCommonParams.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("follow", mapBuilder);
        }
    }

    public static /* synthetic */ EventMapBuilder buildCommonParams$default(UserCouponDialog userCouponDialog, InStoreCouponPage inStoreCouponPage, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return userCouponDialog.buildCommonParams(inStoreCouponPage, z);
    }

    public final void updateView(UserCouponGetResponse userCouponGetResponse, long j, long j2, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(userCouponGetResponse, "userCouponGetResponse");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("更新视图");
        sb.append(Json.INSTANCE.object2json(userCouponGetResponse));
        ALog.d("UserCouponDialog", StringBuilderCache.release(sb));
        this.activityId = j;
        this.toUserId = j2;
        this.materialId = str;
        this.materialPoiId = str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str3 != null && str3.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str3);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    String strOptString = jSONObject.optString(next);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    linkedHashMap.put(next, strOptString);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.w.use29", "uv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.lifeScanLogMap = linkedHashMap;
        this.extraInfo = str4;
        this.pageType = str5;
        fillPage(userCouponGetResponse.LJJLIIIJLJLI());
        if (!userCouponGetResponse.LJJLIIIJLLLLLLLZ()) {
            this.alreadyFollow = false;
            EventMapBuilder eventMapBuilderBuildCommonParams$default = buildCommonParams$default(this, userCouponGetResponse.LJJLIIIJLJLI(), false, 2, null);
            eventMapBuilderBuildCommonParams$default.appendParam("enter_from", "others_homepage");
            eventMapBuilderBuildCommonParams$default.appendParam("enter_method", "scan_follow_coupon_code");
            eventMapBuilderBuildCommonParams$default.appendParam("material_id", str);
            eventMapBuilderBuildCommonParams$default.appendParam("material_poi_id", str2);
            if (C041T.LIZ(str5)) {
                eventMapBuilderBuildCommonParams$default.appendParam("page_type", str5);
            }
            Map<String, String> map = this.lifeScanLogMap;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    eventMapBuilderBuildCommonParams$default.appendParam(entry.getKey(), entry.getValue());
                }
            }
            Map<String, String> mapBuilder = eventMapBuilderBuildCommonParams$default.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("life_follow_get_coupon_panel_show", mapBuilder);
            return;
        }
        this.alreadyFollow = true;
        followGetCoupon();
    }
}
