package com.ss.android.ugc.aweme.goldbooster.innerpush.view;

import X.C0IED;
import X.C0XNL;
import X.C1143200fkJ;
import X.C555440Ljf;
import X.C964440b5z;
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
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.StationLetterViewContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class StationLetterViewWidget extends BaseBannerView {
    public static final C1143200fkJ Companion = new Object() { // from class: X.0fkJ
    };
    public Function1<? super Integer, Unit> mActionListener;
    public final DmtTextView mBtnGotoBargain;
    public final RemoteImageView mIcon;
    public final View mRootView;
    public StationLetterViewContent mStationLetterViewContent;
    public int mStatusBarHeight;
    public final DmtTextView mSubTitle;
    public final DmtTextView mTitle;

    public boolean com_ss_android_ugc_aweme_goldbooster_innerpush_view_StationLetterViewWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_goldbooster_innerpush_view_StationLetterViewWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        mobShow();
    }

    private final void mobShow() {
        String activityName;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        StationLetterViewContent stationLetterViewContent = this.mStationLetterViewContent;
        String position = null;
        if (stationLetterViewContent != null) {
            activityName = stationLetterViewContent.getActivityName();
        } else {
            activityName = null;
        }
        eventMapBuilderNewBuilder.appendParam("activity_name", activityName);
        StationLetterViewContent stationLetterViewContent2 = this.mStationLetterViewContent;
        if (stationLetterViewContent2 != null) {
            position = stationLetterViewContent2.getPosition();
        }
        eventMapBuilderNewBuilder.appendParam("position", position);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fake_inner_push_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.innerpush.view.StationLetterViewWidget", "com.ss.android.ugc.aweme.goldbooster.innerpush.view.StationLetterViewWidget", "mobShow", "()V", "0");
    }

    public final void mobClick() {
        String activityName;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        StationLetterViewContent stationLetterViewContent = this.mStationLetterViewContent;
        String position = null;
        if (stationLetterViewContent != null) {
            activityName = stationLetterViewContent.getActivityName();
        } else {
            activityName = null;
        }
        eventMapBuilderNewBuilder.appendParam("activity_name", activityName);
        StationLetterViewContent stationLetterViewContent2 = this.mStationLetterViewContent;
        if (stationLetterViewContent2 != null) {
            position = stationLetterViewContent2.getPosition();
        }
        eventMapBuilderNewBuilder.appendParam("position", position);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fake_inner_push_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.innerpush.view.StationLetterViewWidget", "com.ss.android.ugc.aweme.goldbooster.innerpush.view.StationLetterViewWidget", "mobClick", "()V", "0");
    }

    public final void recordBtmInfo() {
        StationLetterViewContent stationLetterViewContent = this.mStationLetterViewContent;
        if (stationLetterViewContent != null && stationLetterViewContent.getSchema() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            startNodeInfo.setType("inner_push");
            startNodeInfo.getExtraInfo().putOpt("schema", stationLetterViewContent.getSchema());
            btmSDK.externalEvoke(startNodeInfo);
        }
    }

    public StationLetterViewWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1cbc, this);
        this.mRootView = viewInflate;
        this.mIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.station_letter_view_icon);
        this.mTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yz__res_0x7f0aa2e9);
        this.mSubTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yz9);
        this.mBtnGotoBargain = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.btn_goto_bargain);
        this.mStatusBarHeight = C0IED.LIZIZ(getContext());
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
        this.mActionListener = function1;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof StationLetterViewContent)) {
            return;
        }
        StationLetterViewContent stationLetterViewContent = (StationLetterViewContent) content;
        this.mStationLetterViewContent = stationLetterViewContent;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRootView, new ACListenerS62S0100000_25(this, 17));
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0foC
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ALog.d("StationLetterViewWidget", "onAttach");
                ViewZoomApiKt.LIZIZ(this.a, NoZoomStrategy.NO_ZOOM_ALL);
                this.a.removeOnAttachStateChangeListener(this);
            }
        });
        this.mTitle.setText(getSpannableString(stationLetterViewContent.getTitle(), stationLetterViewContent.getTitleConfig()));
        this.mSubTitle.setText(getSpannableString(stationLetterViewContent.getContentText(), stationLetterViewContent.getContentTextConfig()));
        if (!TextUtils.isEmpty(stationLetterViewContent.getBtnText())) {
            this.mBtnGotoBargain.setVisibility(0);
            this.mBtnGotoBargain.setText(stationLetterViewContent.getBtnText());
        }
        if (!TextUtils.isEmpty(stationLetterViewContent.getIconUri())) {
            this.mIcon.setVisibility(0);
            C555440Ljf c555440Ljf = new C555440Ljf(this.mIcon);
            String iconUri = stationLetterViewContent.getIconUri();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = iconUri;
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.mIcon.getContext(), R.drawable.im_ic_img_signin_defaultavatar);
            c555440Ljf.LIZ("cause_StationLetterViewWidget");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
    }

    public static boolean com_ss_android_ugc_aweme_goldbooster_innerpush_view_StationLetterViewWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(StationLetterViewWidget stationLetterViewWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(stationLetterViewWidget.com_ss_android_ugc_aweme_goldbooster_innerpush_view_StationLetterViewWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, stationLetterViewWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.inn.v.sta37", "com_ss_android_ugc_aweme_goldbooster_innerpush_view_StationLetterViewWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final SpannableStringBuilder getSpannableString(String str, Map<String, C964440b5z> map) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (str == null) {
            return new SpannableStringBuilder("");
        }
        try {
            TreeMap treeMap = new TreeMap(new Comparator() { // from class: X.02UF
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Intrinsics.compare(((Number) obj).intValue(), ((Number) obj2).intValue());
                }
            });
            if (map != null) {
                for (Map.Entry<String, C964440b5z> entry : map.entrySet()) {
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
                if (iIndexOf$default2 != -1) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("{{");
                    sb3.append((String) entry2.getKey());
                    sb3.append("}}");
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, StringBuilderCache.release(sb3), ((C964440b5z) entry2.getValue()).LIZ, false, 4, (Object) null);
                    arrayList.add(new Triple(Integer.valueOf(iIndexOf$default2), Integer.valueOf(((C964440b5z) entry2.getValue()).LIZ.length()), ((C964440b5z) entry2.getValue()).LIZIZ));
                }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strReplace$default);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Triple triple = (Triple) it2.next();
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) triple.getThird());
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.inn.v.sta37", "gspa1str", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
                }
                spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), ((Number) triple.getFirst()).intValue(), ((Number) triple.getFirst()).intValue() + ((Number) triple.getSecond()).intValue(), 33);
            }
            arrayList.clear();
            return spannableStringBuilder;
        } catch (RuntimeException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.go.inn.v.sta37", "gspa1str", "java/lang/RuntimeException", ProfileManager.VERSION);
            return new SpannableStringBuilder(str);
        }
    }
}
