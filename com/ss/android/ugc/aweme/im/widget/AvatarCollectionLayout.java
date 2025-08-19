package com.ss.android.ugc.aweme.im.widget;

import X.C0XNL;
import X.C569610MFo;
import X.C671560QFr;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AvatarCollectionLayout extends FrameLayout {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.AvatarCollectionLayout", "com_ss_android_ugc_aweme_im_widget_AvatarCollectionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarCollectionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(List<? extends IMUser> list, C569610MFo config) {
        int size;
        UrlModel displayAvatar;
        Intrinsics.checkNotNullParameter(config, "config");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (list != null && !list.isEmpty()) {
            int size2 = config.LIZLLL;
            if (list.size() > size2) {
                size = list.size() - size2;
            } else {
                size2 = list.size();
                size = -1;
            }
            int i = 0;
            for (int i2 = 0; i2 < size2; i2++) {
                C671560QFr c671560QFr = new C671560QFr(getContext());
                int i3 = config.LIZ;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i3);
                layoutParams.leftMargin = config.LIZIZ * i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c671560QFr, layoutParams);
                if (i2 == size2 - 1) {
                    c671560QFr.f2014t = false;
                    if (size > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('+');
                        sb.append(size);
                        String text = StringBuilderCache.release(sb);
                        float f = config.LJ;
                        int i4 = config.LJFF;
                        int i5 = config.LJI;
                        Intrinsics.checkNotNullParameter(text, "text");
                        c671560QFr.x = text;
                        c671560QFr.y = f;
                        c671560QFr.z = i4;
                        c671560QFr.A = i5;
                    }
                } else {
                    float f2 = config.LIZIZ;
                    float f3 = (config.LIZ / 2) + config.LIZJ;
                    c671560QFr.f2014t = true;
                    c671560QFr.u = f2;
                    c671560QFr.v = 0.0f;
                    c671560QFr.w = f3;
                    c671560QFr.postInvalidate();
                }
                IMUser iMUser = list.get(i2);
                if (iMUser != null) {
                    displayAvatar = iMUser.getDisplayAvatar();
                } else {
                    displayAvatar = null;
                }
                ImFrescoHelper.LIZ(c671560QFr, displayAvatar, "ImFrescoHelper.bindAvatar1");
                addView(c671560QFr);
                i++;
            }
        }
    }
}
