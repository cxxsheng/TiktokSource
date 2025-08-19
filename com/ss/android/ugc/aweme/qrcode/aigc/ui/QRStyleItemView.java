package com.ss.android.ugc.aweme.qrcode.aigc.ui;

import X.C0LXP;
import X.C0XNL;
import X.C511520Jv1;
import X.C548690LXc;
import X.C550120Lb5;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class QRStyleItemView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final C550120Lb5 c;
    public QRStyleItemBean d;
    public Function1<? super QRStyleItemBean, Unit> e;
    public final Lazy f;
    public C548690LXc g;
    public int h;

    public final Function1<QRStyleItemBean, Unit> getOnClickEvent() {
        return this.e;
    }

    private final DuxCheckBox getCheckBox() {
        return (DuxCheckBox) this.b.getValue();
    }

    private final View getIvDelete() {
        return (View) this.a.getValue();
    }

    private final ChangeQRStyleFragmentVM getVm() {
        return (ChangeQRStyleFragmentVM) this.f.getValue();
    }

    public final void setOnClickEvent(Function1<? super QRStyleItemBean, Unit> function1) {
        this.e = function1;
    }

    public final void LIZ(C548690LXc config) {
        ChangeQRStyleFragmentVM vm;
        MutableLiveData<Pair<String, String>> mutableLiveData;
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = config;
        LifecycleOwner lifecycleOwner = config.LIZ;
        if (lifecycleOwner != null && (vm = getVm()) != null && (mutableLiveData = vm.b) != null) {
            mutableLiveData.observe(lifecycleOwner, new C511520Jv1(new ALambdaS897S0100000_13(this, 625)));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.aig.ui.QRStyleItemView", "com_ss_android_ugc_aweme_qrcode_aigc_ui_QRStyleItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRStyleItemView(Context context) throws Resources.NotFoundException {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 673));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 672));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 674));
        this.h = -1;
        View.inflate(context, R.layout.__res_0x7f0d2c37, this);
        C550120Lb5 c550120Lb5 = new C550120Lb5((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nek), (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nmo));
        c550120Lb5.LIZJ = true;
        this.c = c550120Lb5;
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS897S0100000_13(this, 624));
        View ivDelete = getIvDelete();
        Intrinsics.checkNotNullExpressionValue(ivDelete, "<get-ivDelete>(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, ivDelete, new ALambdaS486S0200000_13(this, context, 124));
        getCheckBox().setChecked(true);
        getCheckBox().setClickable(false);
        View ivDelete2 = getIvDelete();
        Intrinsics.checkNotNullExpressionValue(ivDelete2, "<get-ivDelete>(...)");
        C0LXP.LIZIZ(ivDelete2, "删除");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6.d = r7
            r6.h = r8
            X.0Lb5 r2 = r6.c
            if (r2 == 0) goto L1c
            com.ss.android.ugc.aweme.qrcode.data.QRStyleModel r0 = r7.getStyleModel()
            com.ss.android.ugc.aweme.qrcode.experiments.QRCodeTemplateConfig r1 = r0.getTemplate()
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r7.getQRUrl()
            r2.LIZ(r1, r0)
        L1c:
            com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM r2 = r6.getVm()
            java.lang.String r3 = ""
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L88
            com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean r0 = r6.d
            if (r0 == 0) goto L86
            java.lang.String r1 = r0.getCellId()
        L2e:
            com.ss.android.ugc.aweme.qrcode.data.QRStyleModel r0 = r2.d
            if (r0 == 0) goto L38
            java.lang.String r0 = r0.getId()
            if (r0 != 0) goto L39
        L38:
            r0 = r3
        L39:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.qrcode.data.QRStyleModel r0 = r2.d
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.getId()
            if (r0 != 0) goto L4a
        L49:
            r0 = r3
        L4a:
            int r0 = r0.length()
            if (r0 <= 0) goto L88
            r2 = 1
        L51:
            r4 = 0
        L52:
            com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM r0 = r6.getVm()
            if (r0 == 0) goto L83
            boolean r5 = r0.Zk1()
            if (r5 == 0) goto L83
            if (r4 != 0) goto L83
            r0 = 1056964608(0x3f000000, float:0.5)
        L62:
            r6.setAlpha(r0)
            android.view.View r1 = r6.getIvDelete()
            java.lang.String r0 = "<get-ivDelete>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.utils.ViewExtentionKt.LIZIZ(r1, r4)
            com.bytedance.dux.widget.DuxCheckBox r1 = r6.getCheckBox()
            java.lang.String r0 = "<get-checkBox>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.utils.ViewExtentionKt.LIZIZ(r1, r2)
            if (r5 == 0) goto L9c
            r6.setContentDescription(r3)
            return
        L83:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L62
        L86:
            r1 = 0
            goto L2e
        L88:
            r2 = 0
            com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM r0 = r6.getVm()
            if (r0 == 0) goto L51
            boolean r0 = r0.Zk1()
            if (r0 == 0) goto L51
            boolean r0 = r7.isSupportDelete()
            if (r0 != r4) goto L51
            goto L52
        L9c:
            if (r2 == 0) goto Lbf
            java.lang.String r2 = "已"
        La0:
            int r0 = r6.h
            if (r0 < 0) goto La8
            java.lang.String r3 = java.lang.String.valueOf(r0)
        La8:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = "选中样式"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0LXP.LIZIZ(r6, r0)
            return
        Lbf:
            java.lang.String r2 = "未"
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.aigc.ui.QRStyleItemView.LIZIZ(com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean, int):void");
    }
}
