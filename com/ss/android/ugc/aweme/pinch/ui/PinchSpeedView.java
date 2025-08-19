package com.ss.android.ugc.aweme.pinch.ui;

import X.C0QX3;
import X.C0XNL;
import X.C1240960iHz;
import X.C1656390t62;
import X.C1658820t9x;
import X.C1664560tJD;
import X.C1669410tR2;
import X.C1669500tRB;
import X.ViewOnTouchListenerC2204408db;
import Y.ACListenerS6S0110000_2;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.service.IVideoSpeedService;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.pinch.bgplay.PinchBgPlayAudioManager;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class PinchSpeedView extends AppCompatImageView {
    public static final /* synthetic */ int g = 0;
    public final IVideoSpeedService a;
    public final List<Float> b;
    public final List<Integer> c;
    public int d;
    public String e;
    public Aweme f;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    private final CharSequence getCurrentSpeedContent() {
        Context context;
        int i = this.d;
        if (i < 0 || i >= this.b.size() || (context = getContext()) == null) {
            return null;
        }
        return context.getString(R.string.__res_0x7f112cc0, String.valueOf(this.b.get(this.d).floatValue()));
    }

    public final int getDrawableResourceId() {
        int i = this.d;
        if (i >= 0 && i < this.c.size()) {
            return this.c.get(this.d).intValue();
        }
        return this.a.LJ(true);
    }

    public final void LJ() {
        String string = null;
        if (!isClickable()) {
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f112ccc);
            }
            setContentDescription(string);
            return;
        }
        int i = this.d;
        if (i >= 0 && i < this.b.size()) {
            Context context2 = getContext();
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f112ccd, String.valueOf(this.b.get(this.d).floatValue()));
            }
            setContentDescription(string);
        }
    }

    public final void LJIIIIZZ() {
        String aid;
        String str;
        Video video;
        int duration;
        User author;
        CharSequence currentSpeedContent;
        FragmentActivity fragmentActivity;
        String aid2;
        String aid3;
        int i;
        int i2 = this.d + 1;
        this.d = i2;
        if (i2 >= this.b.size()) {
            this.d = 0;
        }
        setImageResource(getDrawableResourceId());
        Context context = getContext();
        String uid = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Pinch change speed, ");
            sb.append(this.b.get(this.d).floatValue());
            ALog.i("ActionsViewModel", StringBuilderCache.release(sb));
            C1240960iHz c1240960iHz = C1240960iHz.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pinch change speed: ");
            Aweme aweme = this.f;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            sb2.append(aid2);
            sb2.append(", ");
            sb2.append(this.e);
            sb2.append(", ");
            sb2.append(this.b.get(this.d).floatValue());
            c1240960iHz.i("PinchSpeedView", StringBuilderCache.release(sb2));
            NextLiveData<Triple<String, String, Float>> nextLiveData = ((C1656390t62) ViewModelProviders.of(fragmentActivity).get(C1656390t62.class)).a;
            Aweme aweme2 = this.f;
            if (aweme2 != null) {
                aid3 = aweme2.getAid();
            } else {
                aid3 = null;
            }
            nextLiveData.setValue(new Triple<>(aid3, this.e, this.b.get(this.d)));
            PinchBgPlayAudioManager pinchBgPlayAudioManager = C1664560tJD.LIZ;
            if (pinchBgPlayAudioManager.LJIIIIZZ()) {
                i = 3;
            } else {
                i = 2;
            }
            pinchBgPlayAudioManager.LJIJ(this.b.get(this.d).floatValue(), i);
        }
        LJ();
        if (C0QX3.LIZ(getContext()) && (currentSpeedContent = getCurrentSpeedContent()) != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                setAccessibilityPaneTitle(currentSpeedContent);
            } else {
                announceForAccessibility(currentSpeedContent);
            }
        }
        JSONObject jSONObject = new JSONObject();
        String str2 = this.e;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("enter_from", str2);
        Aweme aweme3 = this.f;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("group_id", aid);
        Aweme aweme4 = this.f;
        if (aweme4 != null && (author = aweme4.getAuthor()) != null) {
            uid = author.getUid();
        }
        jSONObject.put("author_id", uid);
        jSONObject.put("enter_method", "pinch_zoom");
        jSONObject.put("to_status", String.valueOf(this.b.get(this.d).floatValue()));
        jSONObject.put("content_type", C1658820t9x.LIZ(this.f));
        Aweme aweme5 = this.f;
        if (aweme5 != null && aweme5.isStory()) {
            str3 = "fast_video";
        }
        jSONObject.put("fast_type", str3);
        C1669410tR2 c1669410tR2 = C1669410tR2.LIZIZ;
        String strLJIIJ = c1669410tR2.LJIIJ(this.f, this.e);
        if (strLJIIJ != null) {
            jSONObject.put("ad_type", strLJIIJ);
        }
        if (FeedPinchService.INSTANCE.isPinchStableView(getContext(), this.e)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("pinch_zoom", str);
        Aweme aweme6 = this.f;
        if (aweme6 != null && (video = aweme6.getVideo()) != null && (duration = video.getDuration()) > 0) {
            jSONObject.put("item_duration", duration / 1000);
        }
        MusicCardExtKt.LIZ(jSONObject, this.f);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode", jSONObject, "com.ss.android.ugc.aweme.pinch.ui.PinchSpeedView", "com.ss.android.ugc.aweme.pinch.ui.PinchSpeedView", "switchSpeed", "()V", "0");
        c1669410tR2.LJIILLIIL("pinch_zoom");
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.PinchSpeedView", "com_ss_android_ugc_aweme_pinch_ui_PinchSpeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PinchSpeedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchSpeedView(Context context, AttributeSet attributeSet, int i) {
        FragmentActivity fragmentActivity;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        IVideoSpeedService iVideoSpeedServiceLJIIL = VideoSpeedService.LJIIL();
        this.a = iVideoSpeedServiceLJIIL;
        this.b = iVideoSpeedServiceLJIIL.LIZ();
        this.c = iVideoSpeedServiceLJIIL.LJIIJJI();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            ((C1656390t62) ViewModelProviders.of(fragmentActivity).get(C1656390t62.class)).a.observe(fragmentActivity, new AObjectS162S0100000_24(this, 122));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
    }

    public final void LIZJ(float f, Aweme aweme, String str, boolean z) {
        int iIndexOf = this.b.indexOf(Float.valueOf(f));
        this.f = aweme;
        this.e = str;
        if (C1669500tRB.LIZJ(aweme, str) && iIndexOf >= 0 && iIndexOf < this.b.size()) {
            this.d = iIndexOf;
            setClickable(true);
            setAlpha(1.0f);
            setImageResource(getDrawableResourceId());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS6S0110000_2(this, z, 23));
            LJ();
            return;
        }
        setAlpha(0.5f);
        setClickable(false);
        setImageResource(this.a.LJ(true));
        LJ();
    }
}
