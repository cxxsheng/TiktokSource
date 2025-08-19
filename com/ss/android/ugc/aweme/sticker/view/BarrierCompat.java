package com.ss.android.ugc.aweme.sticker.view;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class BarrierCompat extends Barrier {
    public String i;

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setReferencedIds(new int[0]);
        String str = this.i;
        if (str != null) {
            setIds(str);
        }
    }

    private final void setIds(String str) {
        int i = 0;
        while (true) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ',', i, false, 4, (Object) null);
            if (iIndexOf$default == -1) {
                String strSubstring = str.substring(i);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                LIZ(strSubstring);
                return;
            } else {
                String strSubstring2 = str.substring(i, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                LIZ(strSubstring2);
                i = iIndexOf$default + 1;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.Barrier, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.bar11", "com_ss_android_ugc_aweme_sticker_view_BarrierCompat_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void LIZ(String str) {
        ViewGroup viewGroup;
        Resources resources;
        ViewParent parent = getParent();
        if (parent instanceof ConstraintLayout) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        String string = StringsKt__StringsKt.trim((CharSequence) str).toString();
        if (viewGroup != null && (resources = getResources()) != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                int id = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i).getId();
                if (id != -1) {
                    try {
                        if (Intrinsics.areEqual(string, resources.getResourceEntryName(id))) {
                            if (id != 0) {
                                setTag(id, null);
                                return;
                            }
                            return;
                        }
                    } catch (Resources.NotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.bar11", "finid", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.Barrier, androidx.constraintlayout.widget.ConstraintHelper
    public final void LIZIZ(AttributeSet attributeSet) {
        super.LIZIZ(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.orientation, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, com.ss.android.ugc.aweme.R.attr.barrierDirection, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401a7, com.ss.android.ugc.aweme.R.attr.constraint_referenced_ids, com.ss.android.ugc.aweme.R.attr.__res_0x7f04031d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040426, com.ss.android.ugc.aweme.R.attr.__res_0x7f040603, com.ss.android.ugc.aweme.R.attr.__res_0x7f040613, com.ss.android.ugc.aweme.R.attr.__res_0x7f040619, com.ss.android.ugc.aweme.R.attr.__res_0x7f040622, com.ss.android.ugc.aweme.R.attr.__res_0x7f040624, com.ss.android.ugc.aweme.R.attr.__res_0x7f04063a, com.ss.android.ugc.aweme.R.attr.layout_constrainedWidth, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toTopOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040667, com.ss.android.ugc.aweme.R.attr.__res_0x7f040668, com.ss.android.ugc.aweme.R.attr.layout_constraintEnd_toEndOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066a, com.ss.android.ugc.aweme.R.attr.layout_constraintGuide_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040671, com.ss.android.ugc.aweme.R.attr.__res_0x7f040672, com.ss.android.ugc.aweme.R.attr.layout_constraintHorizontal_chainStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040674, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toRightOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toRightOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067b, com.ss.android.ugc.aweme.R.attr.layout_constraintStart_toStartOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toTopOf, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_bias, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_chainStyle, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_default, com.ss.android.ugc.aweme.R.attr.__res_0x7f040685, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f040697, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069e, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a1, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406b1, com.ss.android.ugc.aweme.R.attr.__res_0x7f040777, com.ss.android.ugc.aweme.R.attr.__res_0x7f040778, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ea, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040803});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 7) {
                    this.i = typedArrayObtainStyledAttributes.getString(index);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarrierCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
