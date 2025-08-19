package com.ss.android.ugc.aweme.face2face.shake;

import X.C0XNL;
import X.C1150060fvN;
import X.C2245121CnL;
import android.app.Activity;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.experiment.Face2FaceShakeAddFriendWidgetDesc;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FamiliarShakeBanner extends BaseBannerViewNormative implements ByteXGenericLifecycleObserver {
    public final String a;
    public final Function0<Unit> b;
    public final Lazy c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onActivityStop();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.b;
    }

    public final JSONObject getHlgData() {
        return (JSONObject) this.c.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onActivityStop() {
        BaseBannerView.dismiss$default(this, false, false, null, 7, null);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        Object systemService;
        super.onWindowShow();
        long[] jArr = {100, 300, 200, 300};
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            systemService = currentActivity.getSystemService("vibrator");
        } else {
            systemService = null;
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator = (Vibrator) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            vibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
        } else {
            vibrator.vibrate(jArr, -1);
        }
        CrashlyticsWrapper.log("Shake_A_Shake push is showing");
        EventBusWrapper.post(new C2245121CnL());
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        if (getHlgData() != null) {
            normativeBannerMobParams.getClickParams().put("chat_type", "shake_pitaya24_face2face");
        } else {
            normativeBannerMobParams.getClickParams().put("chat_type", "shake_to_find_friends");
        }
        if (C1150060fvN.LIZ() != null) {
            normativeBannerMobParams.getShowParams().put("chat_type", "shake_pitaya24_face2face");
        } else {
            normativeBannerMobParams.getShowParams().put("chat_type", "shake_to_find_friends");
        }
        normativeBannerMobParams.getGeneralParams().put("activity_name", "");
        normativeBannerMobParams.getGeneralParams().put("params_for_activity", "ug_activity");
        return normativeBannerMobParams;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.sha16.FamiliarShakeBanner", "com_ss_android_ugc_aweme_face2face_shake_FamiliarShakeBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.onWindowDismiss(z);
        EventBusWrapper.post(new C2245121CnL());
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        String strOptString;
        String string;
        Object obj;
        Intrinsics.checkNotNullParameter(content, "content");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "face_to_face");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_video_share_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeBanner", "com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeBanner", "bindBannerContent", "(Lcom/ss/android/ugc/aweme/innerpush/api/banner/BannerInfo;)V", "0");
        JSONObject hlgData = getHlgData();
        if (hlgData == null || (strOptString = hlgData.optString(MiPushMessage.KEY_TITLE, "面对面建群得红包")) == null) {
            strOptString = "面对面抖一抖";
        }
        JSONObject hlgData2 = getHlgData();
        String str = "";
        if (hlgData2 == null || (string = hlgData2.optString("sub_title", "必得红包 最高88元")) == null) {
            string = "";
        }
        if (StringsKt__StringsKt.isBlank(string)) {
            Face2FaceShakeAddFriendWidgetDesc.LIZ.getClass();
            String str2 = (String) Face2FaceShakeAddFriendWidgetDesc.LIZIZ.getValue();
            if (str2 != null) {
                str = str2;
            }
            string = str;
        }
        if (StringsKt__StringsKt.isBlank(string)) {
            string = ResUtilKt.getString(R.string.__res_0x7f112e93);
        }
        ResUtilKt.getString(R.string.__res_0x7f112e91);
        JSONObject hlgData3 = getHlgData();
        if (hlgData3 != null) {
            String strOptString2 = hlgData3.optString("icon");
            if (strOptString2 != null && strOptString2.length() != 0) {
                obj = null;
                BaseBannerViewNormative.setAvatarLeftImgRes$default(this, strOptString2, (AvatarResType) null, (String) null, 6, (Object) null);
            } else {
                obj = null;
                BaseBannerViewNormative.setAvatarLeftImgRes$default(this, R.drawable.__res_0x7f0817ba, (AvatarResType) null, (String) null, 6, (Object) null);
            }
        } else {
            obj = null;
            BaseBannerViewNormative.setAvatarLeftImgRes$default(this, R.raw.f2f_v2_in_app_push_icon, AvatarResType.LOTTIE, (String) null, 4, (Object) null);
        }
        setAvatarStyle("square_48");
        BaseBannerViewNormative.setTitleMain$default(this, strOptString, 0, 2, obj);
        BaseBannerViewNormative.setDescriptionFirst$default(this, string, 0, 2, obj);
        setTailArrow(true);
        setTailTextClickListener(new ALambdaS1030S0100000_48(this, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarShakeBanner(FamiliarShakeAction handler, String enterFrom) {
        super(handler);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = enterFrom;
        this.b = new ALambdaS879S0100000_48(this, 97);
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS327S0000000_29.get$arr$(279));
    }
}
