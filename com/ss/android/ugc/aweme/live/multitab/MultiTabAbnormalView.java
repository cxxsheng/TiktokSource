package com.ss.android.ugc.aweme.live.multitab;

import X.C0XNL;
import X.C1387105Og;
import X.InterfaceC1387005Of;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.util.LiveResourceModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.utils.LiveResourceHelper;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes23.dex */
public final class MultiTabAbnormalView extends LinearLayout {
    public ImageView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public InterfaceC1387005Of e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Abnormal {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Abnormal[] $VALUES;
        public static final Abnormal NETWORK_ERROR;
        public static final Abnormal NOT_LOGIN;
        public final String type;

        public static EnumEntries<Abnormal> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static Abnormal[] values() {
            return (Abnormal[]) $VALUES.clone();
        }

        static {
            Abnormal abnormal = new Abnormal("NETWORK_ERROR", 0, "network_error");
            NETWORK_ERROR = abnormal;
            Abnormal abnormal2 = new Abnormal("NOT_LOGIN", 1, "not_login");
            NOT_LOGIN = abnormal2;
            Abnormal[] abnormalArr = {abnormal, abnormal2};
            $VALUES = abnormalArr;
            $ENTRIES = EnumEntriesKt.enumEntries(abnormalArr);
        }

        public static Abnormal valueOf(String str) {
            return (Abnormal) Enum.valueOf(Abnormal.class, str);
        }

        public Abnormal(String str, int i, String str2) {
            this.type = str2;
        }
    }

    public final InterfaceC1387005Of getCallback() {
        return this.e;
    }

    public final void setCallback(InterfaceC1387005Of interfaceC1387005Of) {
        this.e = interfaceC1387005Of;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mul.MultiTabAbnormalView", "com_ss_android_ugc_aweme_live_multitab_MultiTabAbnormalView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Abnormal type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1387105Og.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.setImageDrawable(LIZIZ(imageView, type));
                }
                TextView textView = this.b;
                if (textView != null) {
                    textView.setText(R.string.__res_0x7f11521f);
                }
                TextView textView2 = this.c;
                if (textView2 != null) {
                    textView2.setText(R.string.__res_0x7f11521e);
                }
                TextView textView3 = this.d;
                if (textView3 != null) {
                    textView3.setText(R.string.__res_0x7f11521d);
                }
                TextView textView4 = this.d;
                if (textView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 3050));
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        ImageView imageView2 = this.a;
        if (imageView2 != null) {
            imageView2.setImageDrawable(LIZIZ(imageView2, type));
        }
        TextView textView5 = this.b;
        if (textView5 != null) {
            textView5.setText(R.string.__res_0x7f115286);
        }
        TextView textView6 = this.c;
        if (textView6 != null) {
            textView6.setText(R.string.__res_0x7f115285);
        }
        TextView textView7 = this.d;
        if (textView7 != null) {
            textView7.setText(R.string.__res_0x7f115284);
        }
        TextView textView8 = this.d;
        if (textView8 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, new ACListenerS40S0100000_2(this, 3049));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTabAbnormalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout.inflate(getContext(), R.layout.__res_0x7f0d224f, this);
        setOrientation(1);
        setGravity(1);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.button);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vuq);
    }

    public static Drawable LIZIZ(ImageView imageView, Abnormal abnormal) throws JSONException {
        int i = C1387105Og.LIZ[abnormal.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (((Boolean) LiveResourceHelper.LIZ.getValue()).booleanValue()) {
                    int iLIZ = LiveResourceHelper.LIZ(LiveResourceModel.TTLIVE_FEED_EMPTY);
                    if (iLIZ != 0) {
                        return ContextCompat.getDrawable(imageView.getContext(), iLIZ);
                    }
                    Context context = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f08186d);
                }
                Context context2 = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                return ThemeHelperKt.getNightDrawable(context2, R.drawable.__res_0x7f08186d);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (((Boolean) LiveResourceHelper.LIZ.getValue()).booleanValue()) {
            int iLIZ2 = LiveResourceHelper.LIZ(LiveResourceModel.TTLIVE_NO_NETWORK);
            if (iLIZ2 != 0) {
                return ContextCompat.getDrawable(imageView.getContext(), iLIZ2);
            }
            Context context3 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            return ThemeHelperKt.getNightDrawable(context3, R.drawable.__res_0x7f0816fe);
        }
        Context context4 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        return ThemeHelperKt.getNightDrawable(context4, R.drawable.__res_0x7f0816fe);
    }
}
