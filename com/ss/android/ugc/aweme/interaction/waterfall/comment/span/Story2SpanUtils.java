package com.ss.android.ugc.aweme.interaction.waterfall.comment.span;

import X.AbstractC1069170dou;
import X.C1060110daI;
import X.C1078470e3u;
import android.text.SpannableString;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.interaction.waterfall.exp.StoryFeedClickableNameSettings;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Story2SpanUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static SpannableString LIZ(TextView view, C1060110daI user, C1078470e3u c1078470e3u) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(user.LIZLLL)) {
            str = user.LIZLLL;
        } else {
            str = user.LIZJ;
        }
        SpannableString spannableString = new SpannableString(str);
        final WeakReference weakReference = new WeakReference(view);
        final ALambdaS298S0300000_24 aLambdaS298S0300000_24 = new ALambdaS298S0300000_24(view, user, c1078470e3u, 28);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC1069170dou(weakReference, aLambdaS298S0300000_24) { // from class: X.0dqR
            public final Boolean e;
            public final C1070130dqS f;

            /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void updateDrawState(android.text.TextPaint r3) {
                /*
                    r2 = this;
                    java.lang.String r0 = "ds"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    boolean r1 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
                    boolean r0 = r2.c
                    if (r0 == 0) goto L4c
                    if (r1 == 0) goto L3d
                    X.0dqS r0 = r2.f
                    if (r0 == 0) goto L26
                    X.0dqT r0 = r0.LIZIZ()
                    if (r0 == 0) goto L26
                    java.lang.String r0 = r0.LIZ()
                L1d:
                    if (r0 == 0) goto L26
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
                    r3.setColor(r0)
                L26:
                    java.lang.Boolean r0 = r2.e
                    if (r0 == 0) goto L38
                    r0.booleanValue()
                    android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL_AND_STROKE
                    r3.setStyle(r0)
                    r0 = 1065437102(0x3f8147ae, float:1.01)
                    r3.setStrokeWidth(r0)
                L38:
                    r0 = 0
                    r3.setUnderlineText(r0)
                    return
                L3d:
                    X.0dqS r0 = r2.f
                    if (r0 == 0) goto L26
                    X.0dqT r0 = r0.LIZIZ()
                    if (r0 == 0) goto L26
                    java.lang.String r0 = r0.LIZIZ()
                    goto L1d
                L4c:
                    if (r1 == 0) goto L5d
                    X.0dqS r0 = r2.f
                    if (r0 == 0) goto L26
                    X.0dqT r0 = r0.LIZ()
                    if (r0 == 0) goto L26
                    java.lang.String r0 = r0.LIZ()
                    goto L1d
                L5d:
                    X.0dqS r0 = r2.f
                    if (r0 == 0) goto L26
                    X.0dqT r0 = r0.LIZ()
                    if (r0 == 0) goto L26
                    java.lang.String r0 = r0.LIZIZ()
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1070120dqR.updateDrawState(android.text.TextPaint):void");
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS298S0300000_24, "onClick");
                this.e = Boolean.TRUE;
                StoryFeedClickableNameSettings.LIZ.getClass();
                this.f = (C1070130dqS) StoryFeedClickableNameSettings.LIZJ.getValue();
            }
        }, 0, spannableString.length(), 17);
        return spannableString;
    }
}
