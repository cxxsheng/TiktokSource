package com.ss.android.ugc.aweme.applet.publish;

import X.C05J9;
import X.C05JA;
import X.C0GHI;
import X.C1G59;
import X.C748050TFw;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.applet.publish.AppletOriginalStrandDialog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class AppletOriginalStrandDialog extends AppCompatDialog {
    public int from;
    public String fullText;
    public DmtTextView knowView;
    public final AppCompatActivity mActivity;
    public DmtTextView mainContentView;
    public C05J9 onClickListener;
    public Function0<Unit> onSuccess;
    public String originalStandardText;
    public DmtTextView titleView;

    public static CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        return countDownTimer.start();
    }

    public final void setOnClickListener(C05J9 c05j9) {
    }

    /* renamed from: com.ss.android.ugc.aweme.applet.publish.AppletOriginalStrandDialog$1, reason: invalid class name */
    /* loaded from: classes50.dex */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.applet.publish.AppletOriginalStrandDialog$2, reason: invalid class name */
    /* loaded from: classes50.dex */
    public static final class AnonymousClass2 extends Lambda implements Function0<Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MidVideoPlanFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MidVideoPlanFrom[] $VALUES;
        public static final MidVideoPlanFrom MAIN_PUBLISH;
        public static final MidVideoPlanFrom MICRO;
        public final int value;

        public static EnumEntries<MidVideoPlanFrom> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static MidVideoPlanFrom[] values() {
            return (MidVideoPlanFrom[]) $VALUES.clone();
        }

        static {
            MidVideoPlanFrom midVideoPlanFrom = new MidVideoPlanFrom("MICRO", 0, 0);
            MICRO = midVideoPlanFrom;
            MidVideoPlanFrom midVideoPlanFrom2 = new MidVideoPlanFrom("MAIN_PUBLISH", 1, 2);
            MAIN_PUBLISH = midVideoPlanFrom2;
            MidVideoPlanFrom[] midVideoPlanFromArr = {midVideoPlanFrom, midVideoPlanFrom2};
            $VALUES = midVideoPlanFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(midVideoPlanFromArr);
        }

        public static MidVideoPlanFrom valueOf(String str) {
            return (MidVideoPlanFrom) Enum.valueOf(MidVideoPlanFrom.class, str);
        }

        public MidVideoPlanFrom(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setLayout(-1, -1);
        setContentView(R.layout.__res_0x7f0d0265);
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        window2.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.__res_0x7f08427a));
        WindowManager.LayoutParams attributes = window2.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window2.setAttributes(attributes);
        this.titleView = (DmtTextView) findViewById(R.id.v0__res_0x7f0a901a);
        this.mainContentView = (DmtTextView) findViewById(R.id.qea);
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.nxt);
        this.knowView = dmtTextView;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 1441));
        }
        DmtTextView dmtTextView2 = this.titleView;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(getContext().getString(R.string.__res_0x7f11b931));
        }
        SpannableString spannableString = new SpannableString(this.fullText);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) this.fullText, this.originalStandardText, 0, false, 6, (Object) null);
        int length = this.originalStandardText.length() + iIndexOf$default;
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mActivity, R.color.__res_0x7f0601f4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), iIndexOf$default, length, 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C05JA(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2) { // from class: X.05JB
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                C2268221DjV.LIZ().getAccountService().getCrossPlatformActivity(this.mActivity);
                this.getClass();
            }
        }, iIndexOf$default, length, 17);
        DmtTextView dmtTextView3 = this.mainContentView;
        if (dmtTextView3 != null) {
            Intrinsics.checkNotNull(dmtTextView3);
            dmtTextView3.setMovementMethod(new LinkMovementMethod());
            DmtTextView dmtTextView4 = this.mainContentView;
            Intrinsics.checkNotNull(dmtTextView4);
            dmtTextView4.setText(spannableString);
            DmtTextView dmtTextView5 = this.mainContentView;
            Intrinsics.checkNotNull(dmtTextView5);
            dmtTextView5.setHighlightColor(0);
        }
        if (MidVideoPlanFrom.MAIN_PUBLISH.getValue() == this.from) {
            DmtTextView dmtTextView6 = this.mainContentView;
            if (dmtTextView6 != null) {
                dmtTextView6.setGravity(3);
            }
            DmtTextView dmtTextView7 = this.knowView;
            if (dmtTextView7 != null) {
                dmtTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061c13));
            }
            DmtTextView dmtTextView8 = this.knowView;
            if (dmtTextView8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView8, null);
            }
            Keva keva = C748050TFw.LIZIZ;
            boolean z = keva.getBoolean("SHOW_MVP_SETTING_ORIGIN_DIALOG_COUNTDOWN_KEY", false);
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PublishKV hasShowMvpSettingOriginDialogCountdown:");
            sb.append(z);
            C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb));
            if (!z) {
                DmtTextView dmtTextView9 = this.knowView;
                if (dmtTextView9 != null) {
                    dmtTextView9.setAlpha(0.3f);
                }
                android_os_CountDownTimer_fork_by_transmit_start(new CountDownTimer() { // from class: X.05J7
                    public AsyncContext _async_context;

                    @Override // android.os.CountDownTimer
                    public final void onFinish() {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            AppletOriginalStrandDialog appletOriginalStrandDialog = this.LIZ;
                            DmtTextView dmtTextView10 = appletOriginalStrandDialog.knowView;
                            if (dmtTextView10 != null) {
                                dmtTextView10.setText(appletOriginalStrandDialog.getContext().getString(R.string.__res_0x7f11b91e));
                            }
                            AppletOriginalStrandDialog appletOriginalStrandDialog2 = this.LIZ;
                            DmtTextView dmtTextView11 = appletOriginalStrandDialog2.knowView;
                            if (dmtTextView11 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView11, new ACListenerS40S0100000_2(appletOriginalStrandDialog2, 1443));
                            }
                            DmtTextView dmtTextView12 = this.LIZ.knowView;
                            if (dmtTextView12 != null) {
                                dmtTextView12.setAlpha(1.0f);
                            }
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    {
                        super(PageSessionHandleDelay.DEFAULT, 1000L);
                    }

                    @Override // android.os.CountDownTimer
                    public final void onTick(long j) {
                        DmtTextView dmtTextView10 = this.LIZ.knowView;
                        if (dmtTextView10 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.LIZ.getContext().getString(R.string.__res_0x7f11b91e));
                            sb2.append('(');
                            sb2.append((int) Math.ceil(j / 1000.0f));
                            sb2.append("s)");
                            dmtTextView10.setText(StringBuilderCache.release(sb2));
                        }
                    }
                });
                C1G59.LIZJ(c0ghi, "PublishKV showMvpSettingOriginDialogCountdown");
                keva.storeBoolean("SHOW_MVP_SETTING_ORIGIN_DIALOG_COUNTDOWN_KEY", true);
                return;
            }
            DmtTextView dmtTextView10 = this.knowView;
            if (dmtTextView10 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView10, new ACListenerS40S0100000_2(this, 1442));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletOriginalStrandDialog(AppCompatActivity mActivity, Function0<Unit> onSuccess) {
        super(mActivity);
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        String string = getContext().getString(R.string.__res_0x7f11b92f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.originalStandardText = string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getContext().getString(R.string.__res_0x7f11b930));
        sb.append(this.originalStandardText);
        this.fullText = StringBuilderCache.release(sb);
        this.from = MidVideoPlanFrom.MICRO.getValue();
        this.mActivity = mActivity;
        this.onSuccess = onSuccess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletOriginalStrandDialog(AppCompatActivity activity, String originalStandardText, String fullText, int i, Function0<Unit> onSuccess) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(originalStandardText, "originalStandardText");
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        String string = getContext().getString(R.string.__res_0x7f11b92f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.originalStandardText = string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getContext().getString(R.string.__res_0x7f11b930));
        sb.append(this.originalStandardText);
        this.fullText = StringBuilderCache.release(sb);
        this.from = MidVideoPlanFrom.MICRO.getValue();
        this.mActivity = activity;
        this.onSuccess = onSuccess;
        this.originalStandardText = originalStandardText;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(fullText);
        sb2.append(originalStandardText);
        this.fullText = StringBuilderCache.release(sb2);
        this.from = i;
    }
}
