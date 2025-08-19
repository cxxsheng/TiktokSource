package com.ss.android.ugc.aweme.praisedialog;

import X.C085A;
import X.C0XDN;
import X.C1146890fqG;
import X.C1147880frr;
import X.C1892540zEv;
import X.InterfaceC1146880fqF;
import Y.AConsumerS112S0100000_25;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.MaxSizeList;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import io.reactivex.Observable;
import java.io.File;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PraiseDialog extends DialogFragment {
    public static final C1146890fqG Companion = new Object() { // from class: X.0fqG
    };
    public ConstraintLayout closeBtn;
    public ConstraintLayout feedBackBtn;
    public SmartImageView header;
    public InterfaceC1146880fqF mPraiseDialogCallback;
    public ConstraintLayout marketBtn;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        InterfaceC1146880fqF interfaceC1146880fqF = this.mPraiseDialogCallback;
        if (interfaceC1146880fqF != null) {
            interfaceC1146880fqF.onDialogDismiss();
        }
        super.onDestroyView();
    }

    private final void loadHeaderRes() {
        final String str = "aweme_ug_localres_upload";
        final String str2 = "gold_booster_praise_dialog_header.png";
        MaxSizeList<String> maxSizeList = C1147880frr.LIZ;
        C1147880frr.LIZJ("aweme_ug_localres_upload", "gold_booster_praise_dialog_header.png", C1147880frr.LIZ("aweme_ug_localres_upload", "gold_booster_praise_dialog_header.png"), null, new Function2<String, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.praisedialog.PraiseDialog.loadHeaderRes.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str3, Integer num) {
                String str4 = str3;
                num.intValue();
                if (str4 != null && str4.length() != 0) {
                    try {
                        File file = new File(str4);
                        SmartImageView smartImageView = this.header;
                        if (smartImageView != null) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(file);
                            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                            CircleOptions.Builder builder = new CircleOptions.Builder();
                            builder.LJFF = new C1892540zEv(C085A.LIZIZ(16), C085A.LIZIZ(16), 0.0f, 0.0f);
                            lightenImageRequestBuilderLoad.circle(builder.build());
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pra5.PraiseDialog$loadHeaderRes$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        C0XDN.LIZ(str, str2, ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                    }
                } else {
                    C0XDN.LIZ(str, str2, "filePath NullOrEmpty");
                }
                return Unit.INSTANCE;
            }
        }, 24);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout((int) C085A.LIZIZ(280), (int) C085A.LIZIZ(308));
        }
    }

    private final void initView() {
        Observable<Unit> observableThrottleClick;
        Observable<Unit> observableThrottleClick2;
        Observable<Unit> observableThrottleClick3;
        ConstraintLayout constraintLayout = this.closeBtn;
        if (constraintLayout != null && (observableThrottleClick3 = ViewKt.throttleClick(constraintLayout, 1024L)) != null) {
            observableThrottleClick3.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 165), 96));
        }
        ConstraintLayout constraintLayout2 = this.feedBackBtn;
        if (constraintLayout2 != null && (observableThrottleClick2 = ViewKt.throttleClick(constraintLayout2, 1024L)) != null) {
            observableThrottleClick2.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 166), 96));
        }
        ConstraintLayout constraintLayout3 = this.marketBtn;
        if (constraintLayout3 != null && (observableThrottleClick = ViewKt.throttleClick(constraintLayout3, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 167), 96));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            iGoldBoosterServiceLIZ.sendPraiseDialogCallbackEvent(2, null);
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        this.header = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uel);
        this.closeBtn = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uej);
        this.feedBackBtn = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bmr);
        this.marketBtn = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ciw);
        InterfaceC1146880fqF interfaceC1146880fqF = this.mPraiseDialogCallback;
        if (interfaceC1146880fqF != null) {
            interfaceC1146880fqF.onDialogShow();
        }
        initView();
        loadHeaderRes();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
        /*
            r3 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.app.Dialog r0 = r3.getDialog()
            r2 = 0
            if (r0 == 0) goto L1a
            android.view.Window r1 = r0.getWindow()
            if (r1 == 0) goto L1a
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            r1.setBackgroundDrawable(r0)
        L1a:
            X.0fkC r0 = X.C1143130fkC.LIZ
            if (r0 != 0) goto L34
            X.0fkC r0 = new X.0fkC
            r0.<init>()
            X.C1143130fkC.LIZ = r0
            X.0fkC r0 = X.C1143130fkC.LIZ
            if (r0 != 0) goto L34
            r0 = 0
        L2a:
            r3.mPraiseDialogCallback = r0
            r0 = 2131563640(0x7f0d1478, float:1.8752743E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r4, r0, r5, r2)
            return r0
        L34:
            X.0fqF r0 = X.C1143130fkC.LIZIZ
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.praisedialog.PraiseDialog.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
