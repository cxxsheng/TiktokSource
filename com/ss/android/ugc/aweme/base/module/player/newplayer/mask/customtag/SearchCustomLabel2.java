package com.ss.android.ugc.aweme.base.module.player.newplayer.mask.customtag;

import X.C0JSI;
import X.C0XNL;
import X.C1181120gjT;
import X.C888870YnC;
import X.C888880YnD;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCustomLabel2 extends AppCompatTextView {
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pl.newplayer.mas.customtag.SearchCustomLabel2", "com_ss_android_ugc_aweme_base_module_player_newplayer_mask_customtag_SearchCustomLabel2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJ(C888880YnD c888880YnD) {
        int i;
        int iLIZJ;
        int iLIZJ2;
        int i2 = 1;
        if (c888880YnD == null) {
            C1181120gjT.LIZ("SearchCustomLabel2", "[bind] customTagModel:null");
            setVisibility(8);
            setText("");
            LJIJJLI(1, 0, C888870YnC.LIZJ("#0481DB"), C888870YnC.LIZJ("#5A6AFF1A"));
            return;
        }
        setVisibility(0);
        setText(c888880YnD.LIZJ());
        String strLIZIZ = c888880YnD.LIZIZ();
        int iHashCode = strLIZIZ.hashCode();
        if (iHashCode != 108) {
            if (iHashCode != 109) {
                if (iHashCode == 115 && strLIZIZ.equals("s")) {
                    i = 0;
                }
            } else {
                strLIZIZ.equals("m");
            }
            i = 1;
        } else if (strLIZIZ.equals("l")) {
            i = 2;
        } else {
            i = 1;
        }
        String strLJ = c888880YnD.LJ();
        if (Intrinsics.areEqual(strLJ, "fill") || !Intrinsics.areEqual(strLJ, "stroke")) {
            i2 = 0;
        }
        Integer numLIZ = C0JSI.LIZ(c888880YnD.LIZLLL());
        Integer numLIZ2 = C0JSI.LIZ(c888880YnD.LIZ());
        if (numLIZ != null) {
            iLIZJ = numLIZ.intValue();
        } else {
            iLIZJ = C888870YnC.LIZJ("#0481DB");
        }
        if (numLIZ2 != null) {
            iLIZJ2 = numLIZ2.intValue();
        } else {
            iLIZJ2 = C888870YnC.LIZJ("#5A6AFF1A");
        }
        LJIJJLI(i, i2, iLIZJ, iLIZJ2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchCustomLabel2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCustomLabel2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setGravity(17);
        setHeight(-2);
        LJIJJLI(1, 0, C888870YnC.LIZJ("#0481DB"), C888870YnC.LIZJ("#5A6AFF1A"));
    }

    public final void LJIJJLI(int i, int i2, int i3, int i4) {
        LabelSizeStyle labelSizeStyle;
        Drawable drawable;
        setTextColor(i3);
        if (i != 0) {
            if (i != 2) {
                labelSizeStyle = LabelSizeStyle.MIDDLE;
            } else {
                labelSizeStyle = LabelSizeStyle.LARGE;
            }
        } else {
            labelSizeStyle = LabelSizeStyle.SMALL;
        }
        setTextSize(labelSizeStyle.getTextSize());
        setPadding(labelSizeStyle.getHorizontalPadding(), labelSizeStyle.getVerticalPadding(), labelSizeStyle.getHorizontalPadding(), labelSizeStyle.getVerticalPadding());
        setHeight(labelSizeStyle.getHeight());
        if (i2 == 0 || i2 != 1) {
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0854c4);
        } else {
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0854c2);
        }
        if (drawable != null) {
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setColor(i4);
            }
            setBackground(drawable);
        }
    }
}
