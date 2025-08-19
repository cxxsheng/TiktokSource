package com.bytedance.locallife.aweme.groupon.bizmodule.feed.view;

import X.C1111104Gc;
import android.graphics.Typeface;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes12.dex */
public final class C2TextStyleLoader$createLocalStyleProvider$1 extends Lambda implements Function2<TextView, Boolean, Unit> {
    public final /* synthetic */ boolean $enableLargeMode;
    public final /* synthetic */ boolean $isBold;
    public final /* synthetic */ int $textColor;
    public final /* synthetic */ Integer $textSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2TextStyleLoader$createLocalStyleProvider$1(int i, boolean z, Integer num, boolean z2) {
        super(2);
        this.$textColor = i;
        this.$isBold = z;
        this.$textSize = num;
        this.$enableLargeMode = z2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(TextView textView, Boolean bool) {
        TextView textView2 = textView;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(textView2, "<this>");
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), this.$textColor));
        textView2.setTypeface(Typeface.defaultFromStyle(this.$isBold ? 1 : 0));
        if (zBooleanValue && this.$textSize != null) {
            if (this.$enableLargeMode) {
                try {
                    C1111104Gc.LIZJ(textView2, DuxUnitExtensionKt.LIZ(Float.valueOf(textView2.getContext().getResources().getDimension(this.$textSize.intValue()))));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.v.C2TextStyleLoader$createLocalStyleProvider$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            } else {
                textView2.setTextSize(0, textView2.getContext().getResources().getDimension(this.$textSize.intValue()));
            }
        }
        return Unit.INSTANCE;
    }
}
