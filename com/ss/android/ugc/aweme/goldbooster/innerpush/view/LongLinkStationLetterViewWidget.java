package com.ss.android.ugc.aweme.goldbooster.innerpush.view;

import X.C0XNL;
import X.C1143190fkI;
import X.C555440Ljf;
import X.C559630LqQ;
import Y.ACListenerS62S0100000_25;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LogEventInfo;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkStationLetterTextConfig;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkStationLetterViewContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LongLinkStationLetterViewWidget extends BaseBannerView {
    public static final C1143190fkI Companion = new Object() { // from class: X.0fkI
    };
    public Function1<? super Integer, Unit> mActionListener;
    public final DmtTextView mBtnGotoBargain;
    public final RemoteImageView mIcon;
    public final View mRootView;
    public LongLinkStationLetterViewContent mStationLetterViewContent;
    public int mStatusBarHeight;
    public final DmtTextView mSubTitle;
    public final DmtTextView mTitle;

    public boolean com_ss_android_ugc_aweme_goldbooster_innerpush_view_LongLinkStationLetterViewWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_goldbooster_innerpush_view_LongLinkStationLetterViewWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        mobShow();
    }

    private final void mobClose() {
        String closeEventName;
        LogEventInfo logEventInfo;
        LongLinkStationLetterViewContent longLinkStationLetterViewContent = this.mStationLetterViewContent;
        if (longLinkStationLetterViewContent != null && (logEventInfo = longLinkStationLetterViewContent.getLogEventInfo()) != null) {
            closeEventName = logEventInfo.getCloseEventName();
        } else {
            closeEventName = null;
        }
        mocEvent(closeEventName);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    private final void mobShow() {
        String showEventName;
        LogEventInfo logEventInfo;
        LongLinkStationLetterViewContent longLinkStationLetterViewContent = this.mStationLetterViewContent;
        if (longLinkStationLetterViewContent != null && (logEventInfo = longLinkStationLetterViewContent.getLogEventInfo()) != null) {
            showEventName = logEventInfo.getShowEventName();
        } else {
            showEventName = null;
        }
        mocEvent(showEventName);
        logInAppPushEvent("show");
        mobInnerPushShow();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public final void mobClick() {
        String clickEventName;
        LogEventInfo logEventInfo;
        LongLinkStationLetterViewContent longLinkStationLetterViewContent = this.mStationLetterViewContent;
        if (longLinkStationLetterViewContent != null && (logEventInfo = longLinkStationLetterViewContent.getLogEventInfo()) != null) {
            clickEventName = logEventInfo.getClickEventName();
        } else {
            clickEventName = null;
        }
        mocEvent(clickEventName);
        logInAppPushEvent("click");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void recordBtmInfo() {
        LongLinkStationLetterViewContent longLinkStationLetterViewContent = this.mStationLetterViewContent;
        if (longLinkStationLetterViewContent != null && longLinkStationLetterViewContent.getSchema() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            startNodeInfo.setType("inner_push");
            startNodeInfo.getExtraInfo().putOpt("schema", longLinkStationLetterViewContent.getSchema());
            btmSDK.externalEvoke(startNodeInfo);
        }
    }

    public LongLinkStationLetterViewWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1cbc, this);
        this.mRootView = viewInflate;
        this.mIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.station_letter_view_icon);
        this.mTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yz__res_0x7f0aa2e9);
        this.mSubTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yz9);
        this.mBtnGotoBargain = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.btn_goto_bargain);
        this.mStatusBarHeight = UIUtils.getStatusBarHeight(getContext());
    }

    private final void mobInnerPushShow() {
        int syncType;
        String activityName;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        int i = 0;
        eventMapBuilderNewBuilder.appendParam("msg_type", 0);
        LongLinkStationLetterViewContent longLinkStationLetterViewContent = this.mStationLetterViewContent;
        if (longLinkStationLetterViewContent != null) {
            syncType = longLinkStationLetterViewContent.getSyncType();
        } else {
            syncType = 0;
        }
        eventMapBuilderNewBuilder.appendParam("sync_type", syncType);
        LongLinkStationLetterViewContent longLinkStationLetterViewContent2 = this.mStationLetterViewContent;
        if (longLinkStationLetterViewContent2 != null && longLinkStationLetterViewContent2.getUserPsortParams()) {
            i = 1;
        }
        eventMapBuilderNewBuilder.appendParam("use_psort_params", i);
        LongLinkStationLetterViewContent longLinkStationLetterViewContent3 = this.mStationLetterViewContent;
        if (longLinkStationLetterViewContent3 == null || (activityName = longLinkStationLetterViewContent3.getActivityName()) == null) {
            activityName = "";
        }
        eventMapBuilderNewBuilder.appendParam("activity_name", activityName);
        eventMapBuilderNewBuilder.appendParam("stage", "show_success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_inner_push_show_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.innerpush.view.LongLinkStationLetterViewWidget", "com.ss.android.ugc.aweme.goldbooster.innerpush.view.LongLinkStationLetterViewWidget", "mobInnerPushShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
        this.mActionListener = function1;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        mobClose();
        if (z) {
            logInAppPushEvent("slide_up");
        }
    }

    private final void mocEvent(String str) {
        String string;
        LogEventInfo logEventInfo;
        JsonElement extra;
        LongLinkStationLetterViewContent longLinkStationLetterViewContent = this.mStationLetterViewContent;
        if (longLinkStationLetterViewContent != null && (logEventInfo = longLinkStationLetterViewContent.getLogEventInfo()) != null && (extra = logEventInfo.getExtra()) != null) {
            string = extra.toString();
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, new JSONObject(string), "com.ss.android.ugc.aweme.goldbooster.innerpush.view.LongLinkStationLetterViewWidget", "com.ss.android.ugc.aweme.goldbooster.innerpush.view.LongLinkStationLetterViewWidget", "mocEvent", "(Ljava/lang/String;)V", "0");
        } else {
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, new JSONObject(), "com.ss.android.ugc.aweme.goldbooster.innerpush.view.LongLinkStationLetterViewWidget", "com.ss.android.ugc.aweme.goldbooster.innerpush.view.LongLinkStationLetterViewWidget", "mocEvent", "(Ljava/lang/String;)V", "0");
        }
    }

    private final void logInAppPushEvent(String str) {
        String activityName;
        String businessType;
        long jLongValue;
        InnerPushMessage message;
        Long duration;
        InnerPushMessage message2;
        try {
            InnerPushMobParams innerPushMobParams = new InnerPushMobParams(str, new LinkedHashMap(), "");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LongLinkStationLetterViewContent longLinkStationLetterViewContent = this.mStationLetterViewContent;
            if (longLinkStationLetterViewContent == null || (activityName = longLinkStationLetterViewContent.getActivityName()) == null) {
                activityName = "";
            }
            linkedHashMap.put("chat_type", activityName);
            LongLinkStationLetterViewContent longLinkStationLetterViewContent2 = this.mStationLetterViewContent;
            if (longLinkStationLetterViewContent2 == null || (message2 = longLinkStationLetterViewContent2.getMessage()) == null || (businessType = message2.getBusinessType()) == null) {
                businessType = "gold_task";
            }
            linkedHashMap.put("push_type", businessType);
            LongLinkStationLetterViewContent longLinkStationLetterViewContent3 = this.mStationLetterViewContent;
            if (longLinkStationLetterViewContent3 != null && (duration = longLinkStationLetterViewContent3.getDuration()) != null) {
                jLongValue = duration.longValue();
            } else {
                jLongValue = 5000;
            }
            linkedHashMap.put("duration", String.valueOf(jLongValue));
            innerPushMobParams.setExtra(linkedHashMap);
            IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
            if (iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin != null) {
                LongLinkStationLetterViewContent longLinkStationLetterViewContent4 = this.mStationLetterViewContent;
                if (longLinkStationLetterViewContent4 != null) {
                    message = longLinkStationLetterViewContent4.getMessage();
                } else {
                    message = null;
                }
                iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.logInnerPush(innerPushMobParams, message);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.inn.v.lon13", "linapppuse", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" logInAppPushEvent error: ");
            sb.append(th.getMessage());
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof LongLinkStationLetterViewContent)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("title:");
        LongLinkStationLetterViewContent longLinkStationLetterViewContent = (LongLinkStationLetterViewContent) content;
        sb.append(longLinkStationLetterViewContent.getTitle());
        sb.append(" content:");
        sb.append(longLinkStationLetterViewContent.getContentText());
        sb.append(" icon:");
        sb.append(longLinkStationLetterViewContent.getIconUri());
        sb.append(" schema:");
        sb.append(longLinkStationLetterViewContent.getSchema());
        IMLog.i(StringBuilderCache.release(sb));
        this.mStationLetterViewContent = longLinkStationLetterViewContent;
        Integer style = longLinkStationLetterViewContent.getStyle();
        if (style != null && style.intValue() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRootView, new ACListenerS62S0100000_25(this, 16));
            addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0foB
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    ALog.d("LongLinkStationLetterViewWidget", "onAttach");
                    ViewZoomApiKt.LIZIZ(this.a, NoZoomStrategy.NO_ZOOM_ALL);
                    this.a.removeOnAttachStateChangeListener(this);
                }
            });
            this.mTitle.setText(getSpannableString(longLinkStationLetterViewContent.getTitle(), longLinkStationLetterViewContent.getTitleConfig()));
            this.mSubTitle.setText(getSpannableString(longLinkStationLetterViewContent.getContentText(), longLinkStationLetterViewContent.getContentTextConfig()));
            if (!TextUtils.isEmpty(longLinkStationLetterViewContent.getBtnText())) {
                this.mBtnGotoBargain.setVisibility(0);
                this.mBtnGotoBargain.setText(longLinkStationLetterViewContent.getBtnText());
            }
            if (!TextUtils.isEmpty(longLinkStationLetterViewContent.getIconUri())) {
                this.mIcon.setVisibility(0);
                C555440Ljf c555440Ljf = new C555440Ljf(this.mIcon);
                String iconUri = longLinkStationLetterViewContent.getIconUri();
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = iconUri;
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.mIcon.getContext(), R.drawable.im_ic_img_signin_defaultavatar);
                c555440Ljf.LIZ("cause_LongLinkStationLetterViewWidget");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            }
        }
    }

    public static boolean com_ss_android_ugc_aweme_goldbooster_innerpush_view_LongLinkStationLetterViewWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LongLinkStationLetterViewWidget longLinkStationLetterViewWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(longLinkStationLetterViewWidget.com_ss_android_ugc_aweme_goldbooster_innerpush_view_LongLinkStationLetterViewWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, longLinkStationLetterViewWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.inn.v.lon13", "com_ss_android_ugc_aweme_goldbooster_innerpush_view_LongLinkStationLetterViewWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final SpannableStringBuilder getSpannableString(String str, Map<String, LongLinkStationLetterTextConfig> map) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String value;
        if (str == null) {
            return new SpannableStringBuilder("");
        }
        try {
            TreeMap treeMap = new TreeMap(new Comparator() { // from class: X.02UE
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Intrinsics.compare(((Number) obj).intValue(), ((Number) obj2).intValue());
                }
            });
            if (map != null) {
                for (Map.Entry<String, LongLinkStationLetterTextConfig> entry : map.entrySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{{");
                    sb.append(entry.getKey());
                    sb.append("}}");
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, StringBuilderCache.release(sb), 0, false, 6, (Object) null);
                    if (iIndexOf$default != -1) {
                        treeMap.put(Integer.valueOf(iIndexOf$default), entry);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = treeMap.entrySet().iterator();
            String strReplace$default = str;
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ((Map.Entry) it.next()).getValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("{{");
                sb2.append((String) entry2.getKey());
                sb2.append("}}");
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, StringBuilderCache.release(sb2), 0, false, 6, (Object) null);
                if (iIndexOf$default2 != -1 && (value = ((LongLinkStationLetterTextConfig) entry2.getValue()).getValue()) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("{{");
                    sb3.append((String) entry2.getKey());
                    sb3.append("}}");
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, StringBuilderCache.release(sb3), value, false, 4, (Object) null);
                    String color = ((LongLinkStationLetterTextConfig) entry2.getValue()).getColor();
                    if (color != null) {
                        arrayList.add(new Triple(Integer.valueOf(iIndexOf$default2), Integer.valueOf(value.length()), color));
                    }
                }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strReplace$default);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Triple triple = (Triple) it2.next();
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) triple.getThird());
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.inn.v.lon13", "gspa1str", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
                }
                spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), ((Number) triple.getFirst()).intValue(), ((Number) triple.getFirst()).intValue() + ((Number) triple.getSecond()).intValue(), 33);
            }
            arrayList.clear();
            return spannableStringBuilder;
        } catch (RuntimeException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.go.inn.v.lon13", "gspa1str", "java/lang/RuntimeException", ProfileManager.VERSION);
            return new SpannableStringBuilder(str);
        }
    }
}
