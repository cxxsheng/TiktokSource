package com.ss.android.ugc.aweme.profile.ui;

import X.C01Z8;
import X.C0XNL;
import X.C1084570eDk;
import X.C10T0;
import X.C10W6;
import X.C1318004z1;
import X.C19348710g6;
import X.C552101ym;
import X.C566820M4v;
import Y.ACListenerS75S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.EnterpriseTransformDynamicSettings;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public class EnterpriseTransformLayout extends LinearLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f11889t = 0;
    public final List<String> a;
    public final List<String> b;
    public final List<String> c;
    public final SparseBooleanArray d;
    public final List<Integer> e;
    public User f;
    public C19348710g6 g;
    public ShapeDrawable h;
    public Activity i;
    public Aweme j;
    public OfflineInfo k;
    public final ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f11890m;
    public final View n;
    public final List<C1318004z1> o;
    public final int p;
    public AdDownloadModel q;
    public String r;
    public String s;

    /* JADX WARN: Removed duplicated region for block: B:214:0x0485 A[PHI: r1 r2 r3 r5 r36
      0x0485: PHI (r1v47 java.lang.String) = 
      (r1v46 java.lang.String)
      (r1v46 java.lang.String)
      (r1v46 java.lang.String)
      (r1v46 java.lang.String)
      (r1v46 java.lang.String)
      (r1v46 java.lang.String)
      (r1v46 java.lang.String)
      (r1v48 java.lang.String)
      (r1v49 java.lang.String)
      (r1v50 java.lang.String)
      (r1v61 java.lang.String)
      (r1v70 java.lang.String)
      (r1v71 java.lang.String)
      (r1v76 java.lang.String)
      (r1v77 java.lang.String)
      (r1v78 java.lang.String)
      (r1v79 java.lang.String)
      (r1v80 java.lang.String)
     binds: [B:308:0x09b6, B:310:0x09bc, B:315:0x09c8, B:317:0x09ce, B:331:0x0a07, B:368:0x0485, B:323:0x09f0, B:303:0x0950, B:297:0x08e9, B:296:0x08ad, B:293:0x0878, B:288:0x07c3, B:295:0x08a9, B:279:0x0742, B:278:0x070e, B:277:0x06dc, B:276:0x06a8, B:213:0x0458] A[DONT_GENERATE, DONT_INLINE]
      0x0485: PHI (r2v42 int) = 
      (r2v41 int)
      (r2v41 int)
      (r2v41 int)
      (r2v41 int)
      (r2v41 int)
      (r2v41 int)
      (r2v41 int)
      (r2v38 int)
      (r2v43 int)
      (r2v44 int)
      (r2v49 int)
      (r2v54 int)
      (r2v56 int)
      (r2v38 int)
      (r2v38 int)
      (r2v38 int)
      (r2v38 int)
      (r2v38 int)
     binds: [B:308:0x09b6, B:310:0x09bc, B:315:0x09c8, B:317:0x09ce, B:331:0x0a07, B:368:0x0485, B:323:0x09f0, B:303:0x0950, B:297:0x08e9, B:296:0x08ad, B:293:0x0878, B:288:0x07c3, B:295:0x08a9, B:279:0x0742, B:278:0x070e, B:277:0x06dc, B:276:0x06a8, B:213:0x0458] A[DONT_GENERATE, DONT_INLINE]
      0x0485: PHI (r3v33 com.bytedance.ies.dmt.ui.common.CenterImageSpan) = 
      (r3v28 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v28 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v28 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v28 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v28 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v28 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v28 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v38 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v44 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v49 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v57 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v61 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v62 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v69 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v72 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v75 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v78 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
      (r3v82 com.bytedance.ies.dmt.ui.common.CenterImageSpan)
     binds: [B:308:0x09b6, B:310:0x09bc, B:315:0x09c8, B:317:0x09ce, B:331:0x0a07, B:368:0x0485, B:323:0x09f0, B:303:0x0950, B:297:0x08e9, B:296:0x08ad, B:293:0x0878, B:288:0x07c3, B:295:0x08a9, B:279:0x0742, B:278:0x070e, B:277:0x06dc, B:276:0x06a8, B:213:0x0458] A[DONT_GENERATE, DONT_INLINE]
      0x0485: PHI (r5v30 java.lang.String) = 
      (r5v28 java.lang.String)
      (r5v28 java.lang.String)
      (r5v28 java.lang.String)
      (r5v28 java.lang.String)
      (r5v28 java.lang.String)
      (r5v28 java.lang.String)
      (r5v28 java.lang.String)
      (r5v32 java.lang.String)
      (r5v33 java.lang.String)
      (r5v34 java.lang.String)
      (r5v41 java.lang.String)
      (r5v45 java.lang.String)
      (r5v46 java.lang.String)
      (r5v52 java.lang.String)
      (r5v55 java.lang.String)
      (r5v58 java.lang.String)
      (r5v60 java.lang.String)
      (r5v61 java.lang.String)
     binds: [B:308:0x09b6, B:310:0x09bc, B:315:0x09c8, B:317:0x09ce, B:331:0x0a07, B:368:0x0485, B:323:0x09f0, B:303:0x0950, B:297:0x08e9, B:296:0x08ad, B:293:0x0878, B:288:0x07c3, B:295:0x08a9, B:279:0x0742, B:278:0x070e, B:277:0x06dc, B:276:0x06a8, B:213:0x0458] A[DONT_GENERATE, DONT_INLINE]
      0x0485: PHI (r36v3 java.lang.String) = 
      (r36v2 java.lang.String)
      (r36v2 java.lang.String)
      (r36v2 java.lang.String)
      (r36v2 java.lang.String)
      (r36v2 java.lang.String)
      (r36v2 java.lang.String)
      (r36v2 java.lang.String)
      (r36v5 java.lang.String)
      (r36v6 java.lang.String)
      (r36v7 java.lang.String)
      (r36v11 java.lang.String)
      (r36v13 java.lang.String)
      (r36v14 java.lang.String)
      (r36v16 java.lang.String)
      (r36v16 java.lang.String)
      (r36v16 java.lang.String)
      (r36v16 java.lang.String)
      (r36v16 java.lang.String)
     binds: [B:308:0x09b6, B:310:0x09bc, B:315:0x09c8, B:317:0x09ce, B:331:0x0a07, B:368:0x0485, B:323:0x09f0, B:303:0x0950, B:297:0x08e9, B:296:0x08ad, B:293:0x0878, B:288:0x07c3, B:295:0x08a9, B:279:0x0742, B:278:0x070e, B:277:0x06dc, B:276:0x06a8, B:213:0x0458] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.ss.android.ugc.aweme.profile.model.User r38, X.C19348710g6 r39, com.ss.android.ugc.aweme.feed.model.Aweme r40, java.lang.String r41, java.lang.String r42) {
        /*
            Method dump skipped, instructions count: 2804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout.LJIILL(com.ss.android.ugc.aweme.profile.model.User, X.10g6, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }

    public final boolean LJIIJJI() {
        if (this.f == null) {
            return false;
        }
        return TextUtils.equals(AccountProxyService.userService().getCurUserId(), this.f.getUid());
    }

    private CenterImageSpan getDefaultCenterImageSpan() {
        if (this.h == null) {
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            this.h = shapeDrawable;
            ProfileLargeFontModeUtil.LIZ.getClass();
            shapeDrawable.setIntrinsicWidth(ProfileLargeFontModeUtil.LJIILIIL(12));
            this.h.setIntrinsicHeight(ProfileLargeFontModeUtil.LJIILIIL(12));
            this.h.setAlpha(0);
            this.h.setBounds(0, 0, ProfileLargeFontModeUtil.LJIILIIL(12), ProfileLargeFontModeUtil.LJIILIIL(12));
        }
        return new CenterImageSpan(this.h);
    }

    private EventMapBuilder getDownloadLinkCommonParams() {
        String uid;
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        User user = this.f;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        if (C10W6.LJIL(this.f)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ(this.j));
        return eventMapBuilderNewBuilder;
    }

    private List<Integer> getSelfCannotEditLinkTypes() {
        try {
            return C01Z8.LIZIZ.LIZ.getEPlatformSettings().getSelfCannotEditLinkTypes();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ent5", "gsel2can9edlintyp3", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ArrayList arrayList = new ArrayList();
            arrayList.add(101);
            arrayList.add(102);
            return arrayList;
        }
    }

    public static String LJ(OfflineInfo offlineInfo) {
        if (TiktokSkinHelper.isNightMode()) {
            return offlineInfo.getIconUrlDark();
        }
        return offlineInfo.getIconUrlLight();
    }

    public static OfflineInfo LJIIIIZZ(AwemeRawAd awemeRawAd) {
        OfflineInfo offlineInfo = new OfflineInfo();
        offlineInfo.setOfflineInfoType(5);
        offlineInfo.setText("优惠活动");
        offlineInfo.setAction(awemeRawAd.getMicroAppUrl());
        return offlineInfo;
    }

    public static OfflineInfo LJIIIZ(AwemeRawAd awemeRawAd) {
        if (!TextUtils.isEmpty(awemeRawAd.getMicroAppUrl())) {
            return LJIIIIZZ(awemeRawAd);
        }
        if (!TextUtils.isEmpty(awemeRawAd.getWebUrl())) {
            return LJIIJ(awemeRawAd);
        }
        return null;
    }

    public static OfflineInfo LJIIJ(AwemeRawAd awemeRawAd) {
        OfflineInfo offlineInfo = new OfflineInfo();
        offlineInfo.setOfflineInfoType(1);
        offlineInfo.setText("优惠活动");
        offlineInfo.setAction(awemeRawAd.getWebUrl());
        return offlineInfo;
    }

    public static List LIZJ(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OfflineInfo offlineInfo = (OfflineInfo) it.next();
            if (offlineInfo.getOfflineInfoType() != 11 && offlineInfo.getOfflineInfoType() != 12 && offlineInfo.getOfflineInfoType() != 101) {
                arrayList.add(offlineInfo);
            }
        }
        return arrayList;
    }

    public final void LIZIZ(int i) {
        String str;
        if (!CommonAdDataBaseUtils.LJJJJL(this.j)) {
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            } else {
                str = "phone_click";
            }
        } else {
            str = "down_click";
        }
        FeedRawAdLogServiceImpl.LJLLI().onRawAdHomepageEvent(this.i, "homepage_ad", str, this.j);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ent5", "com_ss_android_ugc_aweme_profile_ui_EnterpriseTransformLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final OfflineInfo LJII(AwemeRawAd awemeRawAd) {
        String webUrl;
        OfflineInfo offlineInfo = new OfflineInfo();
        offlineInfo.setOfflineInfoType(2);
        offlineInfo.setText("立即下载");
        if (ToolUtils.isInstalledApp(this.i, awemeRawAd.getPackageName()) && !TextUtils.isEmpty(awemeRawAd.getOpenUrl())) {
            offlineInfo.setIsNeedOpen(true);
            webUrl = awemeRawAd.getOpenUrl();
        } else if (!TextUtils.isEmpty(awemeRawAd.getDownloadUrl())) {
            webUrl = awemeRawAd.getDownloadUrl();
        } else {
            webUrl = awemeRawAd.getWebUrl();
        }
        offlineInfo.setAction(webUrl);
        OfflineInfo.Content content = offlineInfo.getContent();
        if (content != null) {
            content.setNeedQueryPkgInfo(false);
        }
        return offlineInfo;
    }

    public static int LJFF(OfflineInfo offlineInfo, int i) {
        String textColorLight;
        if (!EnterpriseTransformDynamicSettings.LIZ()) {
            return i;
        }
        if (TiktokSkinHelper.isNightMode()) {
            textColorLight = offlineInfo.getTextColorDark();
        } else {
            textColorLight = offlineInfo.getTextColorLight();
        }
        if (TextUtils.isEmpty(textColorLight)) {
            return i;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColorLight);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ent5", "getCommonTextColor", "java/lang/Exception", ProfileManager.VERSION);
            PandaLog.LIZJ("EnterpriseTransformLayoutTag", "getCommonTextColor error", e);
            return i;
        }
    }

    public EnterpriseTransformLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.c = arrayList3;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(2);
        this.d = sparseBooleanArray;
        ArrayList arrayList4 = new ArrayList();
        this.e = arrayList4;
        this.k = null;
        this.p = PandaViewUtils.LJIIL(16.0f);
        setOrientation(0);
        setDividerDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084f7e));
        setShowDividers(2);
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
        sparseBooleanArray.clear();
        arrayList4.clear();
        LinearLayout.inflate(context, R.layout.__res_0x7f0d2be8, this);
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wke);
        this.f11890m = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wkg);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rjs);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS75S0100000_38(this, 29));
        }
        this.o = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(java.lang.String r15, java.lang.String r16) {
        /*
            r14 = this;
            r1 = r16
            r7 = r15
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L9d
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L9d
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r6 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r5 = 0
            if (r0 != 0) goto L5d
            java.lang.String r0 = "aweme://webview/"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto L2c
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.lang.String r0 = "url"
            java.lang.String r1 = r1.getQueryParameter(r0)
        L2c:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L5d
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.lang.String r0 = "anchor_content"
            java.lang.String r2 = r1.getQueryParameter(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L5d
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L4e
            r1.<init>(r2)     // Catch: org.json.JSONException -> L4e
            java.lang.String r0 = "id"
            java.lang.String r1 = r1.optString(r0)     // Catch: org.json.JSONException -> L4e
            goto L5e
        L4e:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pr.ui.ent5"
            java.lang.String r0 = "ggaid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L5d:
            r1 = r5
        L5e:
            java.lang.String r0 = "mp_id"
            r6.appendParam(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "official_account_homepage"
            r6.appendParam(r1, r0)
            java.lang.String r1 = "params_for_special"
            java.lang.String r0 = "game_platform"
            r6.appendParam(r1, r0)
            java.lang.String r1 = "target_app_id"
            r0 = 2210(0x8a2, float:3.097E-42)
            r6.appendParam(r1, r0)
            java.lang.String r1 = "_param_for_special"
            java.lang.String r0 = "game_station"
            r6.appendParam(r1, r0)
            com.ss.android.ugc.aweme.profile.model.User r0 = r14.f
            if (r0 == 0) goto L87
            java.lang.String r5 = r0.getUid()
        L87:
            java.lang.String r0 = "author_id"
            r6.appendParam(r0, r5)
            java.util.Map r8 = r6.builder()
            java.lang.String r9 = "com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout"
            java.lang.String r10 = "com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout"
            java.lang.String r11 = "mobGameStation"
            java.lang.String r12 = "(Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout.LJIILJJIL(java.lang.String, java.lang.String):void");
    }

    public final void LJIILIIL(String str, final String str2, boolean z) {
        final String str3;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String queryParameter = Uri.parse(str).getQueryParameter(Constants.APP_ID);
        if (LJIIJJI()) {
            str3 = "personal_homepage";
        } else {
            str3 = "others_homepage";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", queryParameter);
        eventMapBuilderNewBuilder.appendParam("author_id", this.f.getUid());
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("position", "elite");
        String str4 = Scene.COMPANY_PAGE;
        eventMapBuilderNewBuilder.appendParam(com.bytedance.scene.Scene.SCENE_SERVICE, str4);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str2);
        eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str3);
        eventMapBuilderNewBuilder.appendParam("enter_position", "elite");
        eventMapBuilderNewBuilder.appendParam("launch_from", str3);
        eventMapBuilderNewBuilder.appendParam("location", "elite");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout", "com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout", "miniAppClick", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.enterFrom(str3);
        builder.position("elite");
        builder.scene(str4);
        ExtraParams extraParamsBuild = builder.build();
        if (z) {
            MiniAppServiceProxy.inst().getService().openMiniApp(getContext(), BdpApiUtils.schemaAppendEntranceParams(str, new JSONObject(this, str2, str3) { // from class: X.0tft
                {
                    try {
                        put("_param_for_special", str2);
                        put("entrance_form", "solid_entrance");
                        put("enter_from_merge", str3);
                        put("enter_position", "elite");
                        put("author_id", this.f.getUid());
                        put("launch_from", str3);
                        put("location", "elite");
                        put(com.bytedance.scene.Scene.SCENE_SERVICE, MicroConstants.Scene.COMPANY_PAGE);
                        User user = this.f;
                        if (user != null) {
                            put("aweme_uid", C10W6.LIZLLL(user));
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.EnterpriseTransformLayout$3", "<i", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }), extraParamsBuild);
            if (CommonAdDataBaseUtils.LJJJJL(this.j)) {
                FeedRawAdLogServiceImpl.LJLLI().LIZIZ(this.i, this.j, "homepage_ad");
            }
        }
    }

    public final CenterImageSpan LIZLLL(Context context, String str, int i, int... iArr) {
        Drawable drawable;
        if (EnterpriseTransformDynamicSettings.LIZ() && !TextUtils.isEmpty(str)) {
            return getDefaultCenterImageSpan();
        }
        if (context != null && i != 0 && (drawable = ContextCompat.getDrawable(context, i)) != null) {
            if (iArr.length > 0) {
                drawable.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, iArr[0]));
            }
            ProfileLargeFontModeUtil.LIZ.getClass();
            drawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIILIIL(12), ProfileLargeFontModeUtil.LJIILIIL(12));
            return new CenterImageSpan(drawable);
        }
        return null;
    }

    public final EventMapBuilder LJI(String str, String str2, String str3, String str4) {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", this.f.getUid());
        eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        eventMapBuilderNewBuilder.appendParam("link_type", str);
        eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ(this.j));
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("relation_tag", this.f.getFollowStatus());
        eventMapBuilderNewBuilder.appendParam("ad_info", C10T0.LIZ(this.j));
        eventMapBuilderNewBuilder.appendParam("label_type", "corporate_label");
        eventMapBuilderNewBuilder.appendParam("personal_enter_page", this.r);
        eventMapBuilderNewBuilder.appendParam(C552101ym.LIZ(str3));
        if (TextUtils.equals(str, "download_link")) {
            eventMapBuilderNewBuilder.appendParam("download_link_url", str2);
        } else if (TextUtils.equals(str, "phone")) {
            HashMap mapLIZ = C566820M4v.LIZ(this.f);
            if (ProfileManager.VERSION.equals(mapLIZ.get("blue_phone_button"))) {
                eventMapBuilderNewBuilder.appendParam("module_reserve_components", "[1015]");
                eventMapBuilderNewBuilder.appendParam("clue_source_id", "1015");
                eventMapBuilderNewBuilder.appendParam("to_user_id", this.f.getUid());
                eventMapBuilderNewBuilder.appendParam("user_id", this.f.getUid());
                eventMapBuilderNewBuilder.appendParam("personal_type", (String) mapLIZ.get("personal_type"));
                return eventMapBuilderNewBuilder;
            }
        }
        return eventMapBuilderNewBuilder;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout.LJIIL(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void LIZ(com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r13, X.InterfaceC19294610Tt r14, int r15, com.ss.android.ugc.aweme.commerce.OfflineInfo r16, com.ss.android.ugc.aweme.commerce.OfflineInfo.Content r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout.LIZ(com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout, X.10Tt, int, com.ss.android.ugc.aweme.commerce.OfflineInfo, com.ss.android.ugc.aweme.commerce.OfflineInfo$Content, java.lang.String, boolean):void");
    }
}
