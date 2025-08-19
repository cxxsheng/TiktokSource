package com.ss.android.ugc.aweme.enterprise.messagecard.service;

import X.AbstractC1707290uQ8;
import X.AbstractC1711520uWx;
import X.C1704870uME;
import X.C1750050vX6;
import X.C1881060ywP;
import Y.ACListenerS14S0300000_13;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.video.enterchat.CoverUrl;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.connection.EnterpriseConnectionView;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.contentevaluation.EnterpriseContentEvaluationView;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.custominfoinput.EnterpriseCustomInformationInputView;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth.EnterprisePhoneVerificationView;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.servicerating.EnterpriseServiceRatingView;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import defpackage.v2;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class EnterpriseMessageCardServiceImpl implements IEnterpriseMessageCardService {
    public static volatile EnterpriseMessageCardServiceImpl LIZ;

    public static EnterpriseMessageCardServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (EnterpriseMessageCardServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new EnterpriseMessageCardServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.service.IEnterpriseMessageCardService
    public final AbstractC1707290uQ8 LIZ(EnterpriseMessageCardType messageCardType, final Context context) {
        AbstractC1707290uQ8 enterpriseContentEvaluationView;
        Intrinsics.checkNotNullParameter(messageCardType, "messageCardType");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (C1704870uME.LIZ[messageCardType.ordinal()]) {
            case 1:
                enterpriseContentEvaluationView = new EnterpriseContentEvaluationView(context);
                break;
            case 2:
                enterpriseContentEvaluationView = new EnterpriseServiceRatingView(context);
                break;
            case 3:
                enterpriseContentEvaluationView = new EnterpriseCustomInformationInputView(context);
                break;
            case 4:
                enterpriseContentEvaluationView = new EnterprisePhoneVerificationView(context);
                break;
            case 5:
                enterpriseContentEvaluationView = new AbstractC1711520uWx(context) { // from class: X.0vX4
                    @Override // X.AbstractC1711520uWx
                    public int getLayoutRes() {
                        return R.layout.__res_0x7f0d0fa9;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1711520uWx, X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.ly.cus26.ent82", "com_ss_android_ugc_aweme_enterprise_messagecard_view_lynx_customized_EnterpriseCustomizedCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // X.AbstractC1707290uQ8
                    public final void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) throws JSONException {
                        BulletContainerView bulletView;
                        String imLynxCardUrl;
                        String str;
                        String str2;
                        String string;
                        String string2;
                        String string3;
                        C1724980usf c1724980usf;
                        C1724980usf c1724980usf2;
                        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
                        if (abstractC575740MbJ != null && (bulletView = getBulletView()) != null) {
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            try {
                                imLynxCardUrl = C01Z8.LIZIZ.LIZ.getAwemeFeElite().getImLynxCardUrl();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.ly.cus26.ent83", "gcarur", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            if (imLynxCardUrl == null || imLynxCardUrl.length() == 0) {
                                imLynxCardUrl = "aweme://lynxview/?channel=mp_lynx_business_im_card&bundle=template.js&group=mp_lynx_business_im_card&fallback_url=https%3A%2F%2Fapi.amemv.com%2Finsights%2Flynx%2Fim_card";
                            }
                            Uri uriOldToNew = BulletUriBuilder.oldToNew(imLynxCardUrl);
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if ((abstractC575740MbJ instanceof C1724980usf) && (c1724980usf2 = (C1724980usf) abstractC575740MbJ) != null) {
                                    str = c1724980usf2.LIZ;
                                } else {
                                    str = null;
                                }
                                jSONObject.put("templates", str);
                                if ((abstractC575740MbJ instanceof C1724980usf) && (c1724980usf = (C1724980usf) abstractC575740MbJ) != null) {
                                    str2 = c1724980usf.LIZIZ;
                                } else {
                                    str2 = null;
                                }
                                jSONObject.put("card_id", str2);
                                jSONObject.put("sec_from_uid", AccountProxyService.userService().getCurSecUserId());
                                String str3 = "";
                                if (message == null || (string = Long.valueOf(message.getConversationShortId()).toString()) == null) {
                                    string = "";
                                }
                                jSONObject.put("conv_short_id", string);
                                if (message == null || (string2 = Long.valueOf(message.getMsgId()).toString()) == null) {
                                    string2 = "";
                                }
                                jSONObject.put("message_id", string2);
                                if (message != null && (string3 = Long.valueOf(message.getSender()).toString()) != null) {
                                    str3 = string3;
                                }
                                jSONObject.put("to_uid", str3);
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.mes2.v.ly.cus26.ent82", "gind", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("initial_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            bulletView.loadUri(uriOldToNew, bundle2, getBulletLoadLifecycle());
                        }
                    }
                };
                break;
            case 6:
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.mes2.v.ly.fix1.ent39", "isena2", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (SettingsManager.getInstance().getBooleanValue("enterprise_message_lynx_card_cache", false)) {
                    enterpriseContentEvaluationView = new C1750050vX6(context);
                    break;
                } else {
                    enterpriseContentEvaluationView = new AbstractC1711520uWx(context) { // from class: X.0vX5
                        @Override // X.AbstractC1711520uWx
                        public int getLayoutRes() {
                            return R.layout.__res_0x7f0d0faa;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // X.AbstractC1711520uWx, X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.ly.fix1.ent59", "com_ss_android_ugc_aweme_enterprise_messagecard_view_lynx_fixedheight_EnterpriseCustomizedCardWithFixedHeightView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        @Override // X.AbstractC1707290uQ8
                        public final void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) throws JSONException {
                            String cardUrl;
                            String string;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            IMAdLog iMAdLog;
                            Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
                            if (abstractC575740MbJ != null) {
                                C579550MhS c579550MhS = null;
                                try {
                                    cardUrl = C01Z8.LIZIZ.LIZ.getAwemeFeElite().getImLynxTemplateCardUrl();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.ly.fix1.ent37", "gcarur", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    cardUrl = null;
                                }
                                boolean z = true;
                                int i2 = 0;
                                if (cardUrl == null || cardUrl.length() == 0) {
                                    cardUrl = "aweme://lynxview/?hide_nav_bar=1&channel=mp_lynx_im_template_page&bundle=template.js&dynamic=2";
                                }
                                if (bundle == null || !bundle.getBoolean("is_single_session_info")) {
                                    z = false;
                                }
                                if (z) {
                                    Serializable serializable = bundle.getSerializable("im_ad_log");
                                    if (serializable instanceof IMAdLog) {
                                        iMAdLog = (IMAdLog) serializable;
                                    } else {
                                        iMAdLog = null;
                                    }
                                    Intrinsics.checkNotNullParameter(cardUrl, "cardUrl");
                                    if (iMAdLog != null) {
                                        cardUrl = Uri.parse(cardUrl).buildUpon().appendQueryParameter("cid", iMAdLog.getCreativeId()).appendQueryParameter("log_extra", iMAdLog.getLogExtra()).build().toString();
                                        Intrinsics.checkNotNullExpressionValue(cardUrl, "toString(...)");
                                    }
                                }
                                BulletContainerView bulletView = getBulletView();
                                if (bulletView != null) {
                                    Uri uriOldToNew = BulletUriBuilder.oldToNew(cardUrl);
                                    if (message != null) {
                                        try {
                                            JSONObject jSONObject = new JSONObject(message.getContent());
                                            Map<String, String> ext = message.getExt();
                                            Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                                            JSONObject jSONObject2 = new JSONObject(MapsKt__MapsKt.toMap(ext));
                                            jSONObject2.put(Scene.SCENE_SERVICE, "im");
                                            if (bundle != null) {
                                                string = bundle.getString("follow_status");
                                            } else {
                                                string = null;
                                            }
                                            jSONObject2.put("relation_tag", string);
                                            jSONObject.put("ext", jSONObject2);
                                            jSONObject.put("server_message_id", String.valueOf(message.getMsgId()));
                                            String conversationId = message.getConversationId();
                                            conversationId.toString();
                                            jSONObject.put("conversation_id", conversationId);
                                            jSONObject.put("conversation_short_id", String.valueOf(message.getConversationShortId()));
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put("from_uid", String.valueOf(message.getSender()));
                                            jSONObject3.put("to_uid", String.valueOf(C1754620veT.LJ(message.getConversationId())));
                                            jSONObject3.put("component_type", message.getExt().get("saiyan_component_type"));
                                            jSONObject3.put("component_id", message.getExt().get("saiyan_component_id"));
                                            jSONObject.put("log_extra", jSONObject3);
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.mes2.v.ly.fix1.ent59", "gd", "java/lang/Exception", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                        }
                                    } else {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("initial_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    bulletView.loadUri(uriOldToNew, bundle2, getBulletLoadLifecycle());
                                    ViewGroup.LayoutParams layoutParams = bulletView.getLayoutParams();
                                    if (layoutParams != null) {
                                        if (abstractC575740MbJ instanceof C579550MhS) {
                                            c579550MhS = (C579550MhS) abstractC575740MbJ;
                                        }
                                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                        if (c579550MhS != null) {
                                            i2 = c579550MhS.LIZ;
                                        }
                                        layoutParams.height = (int) UIUtils.dip2Px(applicationContext, i2);
                                    }
                                }
                            }
                        }
                    };
                    break;
                }
            case 7:
                enterpriseContentEvaluationView = new AbstractC1707290uQ8(context) { // from class: X.0uWu
                    public RemoteImageView b;
                    public DmtTextView c;
                    public DmtTextView d;
                    public long e;
                    public long f;
                    public boolean g;

                    private final int getLayoutRes() {
                        return R.layout.__res_0x7f0d0fc0;
                    }

                    @Override // X.AbstractC1707290uQ8
                    public final void D1() throws Throwable {
                        GenericDraweeHierarchy hierarchy;
                        this.g = true;
                        this.e = System.currentTimeMillis();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getLayoutRes(), this, true);
                        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tc8);
                        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6);
                        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fw7);
                        RemoteImageView remoteImageView = this.b;
                        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(getResources().getDimensionPixelSize(R.dimen.__res_0x7f07032e)));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.vi.ent50.ent51", "com_ss_android_ugc_aweme_enterprise_messagecard_view_video_enterchat_EnterChatFromVideoCommentLinkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // X.AbstractC1707290uQ8
                    public final void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) {
                        String uri;
                        List<String> urlList;
                        C1711500uWv c1711500uWv;
                        ViewGroup.LayoutParams layoutParams;
                        ConstraintLayout.LayoutParams layoutParams2;
                        String str;
                        String str2;
                        C1711500uWv c1711500uWv2;
                        C1711500uWv c1711500uWv3;
                        CoverUrl coverUrl;
                        C1711500uWv c1711500uWv4;
                        CoverUrl coverUrl2;
                        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
                        UrlModel urlModel = new UrlModel();
                        boolean z = abstractC575740MbJ instanceof C1711500uWv;
                        String cardName = null;
                        if (z && (c1711500uWv4 = (C1711500uWv) abstractC575740MbJ) != null && (coverUrl2 = c1711500uWv4.LIZ) != null) {
                            uri = coverUrl2.getUri();
                        } else {
                            uri = null;
                        }
                        urlModel.setUri(uri);
                        if (z && (c1711500uWv3 = (C1711500uWv) abstractC575740MbJ) != null && (coverUrl = c1711500uWv3.LIZ) != null) {
                            urlList = coverUrl.getUrlList();
                        } else {
                            urlList = null;
                        }
                        urlModel.setUrlList(urlList);
                        FrescoHelper.LJIIJJI(urlModel, this.b);
                        DmtTextView dmtTextView = this.c;
                        if (dmtTextView != null) {
                            dmtTextView.setText(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112bbe));
                        }
                        DmtTextView dmtTextView2 = this.d;
                        if (dmtTextView2 != null) {
                            if (z && (c1711500uWv2 = (C1711500uWv) abstractC575740MbJ) != null) {
                                str2 = c1711500uWv2.LIZJ;
                            } else {
                                str2 = null;
                            }
                            dmtTextView2.setText(str2);
                        }
                        if (z) {
                            c1711500uWv = (C1711500uWv) abstractC575740MbJ;
                        } else {
                            c1711500uWv = null;
                        }
                        if (c1711500uWv != null && (str = c1711500uWv.LIZJ) != null && str.length() > 0) {
                            DmtTextView dmtTextView3 = this.d;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setText(str);
                            }
                        } else {
                            DmtTextView dmtTextView4 = this.c;
                            if (dmtTextView4 != null) {
                                layoutParams = dmtTextView4.getLayoutParams();
                            } else {
                                layoutParams = null;
                            }
                            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                                layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                                if (layoutParams2 != null) {
                                    layoutParams2.bottomToBottom = 0;
                                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                                }
                            } else {
                                layoutParams2 = null;
                            }
                            DmtTextView dmtTextView5 = this.c;
                            if (dmtTextView5 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView5, layoutParams2);
                            }
                            DmtTextView dmtTextView6 = this.d;
                            if (dmtTextView6 != null) {
                                dmtTextView6.setVisibility(8);
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(this, abstractC575740MbJ, 5));
                        if (this.g) {
                            this.f = System.currentTimeMillis();
                            EnterpriseMessageCardType messageCardType2 = getMessageCardType();
                            if (messageCardType2 != null) {
                                cardName = messageCardType2.getCardName();
                            }
                            C951910alm.LIZ(1, Long.valueOf(this.f - this.e), "native", cardName);
                            this.g = false;
                        }
                    }
                };
                break;
            case 8:
                enterpriseContentEvaluationView = new C1881060ywP(context);
                break;
            case 9:
                enterpriseContentEvaluationView = new AbstractC1707290uQ8(context) { // from class: X.0MbK
                    public Map<Integer, View> b;
                    public long c;
                    public long d;
                    public boolean e;
                    public final String f;

                    @Override // X.AbstractC1707290uQ8
                    public final void D1() throws Throwable {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0fb4, this, true);
                        this.e = true;
                        this.c = System.currentTimeMillis();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.b = new LinkedHashMap();
                        this.f = "im_big_image_card";
                    }

                    public final View H1(int i) {
                        if (this.b == null) {
                            this.b = new LinkedHashMap();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            } else {
                                return null;
                            }
                        }
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    public final void I1(boolean z) {
                        if (this.e) {
                            this.d = System.currentTimeMillis();
                            C951910alm.LIZ(Integer.valueOf(z ? 1 : 0), Long.valueOf(this.d - this.c), "lynx", this.f);
                            this.e = false;
                        }
                    }

                    @Override // X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.ima.EnterpriseImageCardView", "com_ss_android_ugc_aweme_enterprise_messagecard_view_image_EnterpriseImageCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // X.AbstractC1707290uQ8
                    public final void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) {
                        C575730MbI c575730MbI;
                        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
                        if ((abstractC575740MbJ instanceof C575730MbI) && (c575730MbI = (C575730MbI) abstractC575740MbJ) != null) {
                            ((TextView) H1(R.id._2qm_res_0x7f0abaaa)).setText(c575730MbI.LIZ);
                            FrescoHelper.bindImage((RemoteImageView) H1(R.id.mg__res_0x7f0a544d), c575730MbI.LIZIZ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(H1(R.id.dms), new ACListenerS14S0300000_13(this, c575730MbI, enterpriseMessageCardAction, 29));
                            I1(true);
                            return;
                        }
                        I1(false);
                    }
                };
                break;
            case 10:
                enterpriseContentEvaluationView = new EnterpriseConnectionView(context);
                break;
            default:
                return null;
        }
        enterpriseContentEvaluationView.setMessageCardType(messageCardType);
        return enterpriseContentEvaluationView;
    }
}
