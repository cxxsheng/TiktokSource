package com.bytedance.dux.avatar;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DuxAvatarQueueView extends ConstraintLayout {
    public final boolean a;
    public boolean b;

    public final List<DuxAvatar> getAvatars() {
        ArrayList arrayList = new ArrayList();
        for (View view : ViewGroupKt.getChildren(this)) {
            if (view instanceof DuxAvatar) {
                arrayList.add(view);
            }
        }
        return arrayList;
    }

    public final void setAdaptLargeFont(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.b = DuxLargeFontHelper.LIZ(DuxAvatar.i, bool);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.ava.DuxAvatarQueueView", "com_bytedance_dux_avatar_DuxAvatarQueueView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAvatars(List<? extends Drawable> drawables) {
        Intrinsics.checkNotNullParameter(drawables, "drawables");
        int i = 0;
        for (Object obj : drawables.subList(0, 5)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View childAt = getChildAt(i);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.bytedance.dux.avatar.DuxAvatar");
            ((DuxAvatar) childAt).getContentImageView().setImageDrawable((Drawable) obj);
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxAvatarQueueView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = false;
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.b = DuxLargeFontHelper.LIZ(DuxAvatar.i, null);
        ViewGroup.inflate(context, R.layout.__res_0x7f0d0c3e, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f04085e});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setAdaptLargeFont(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.a = typedArrayObtainStyledAttributes.getBoolean(1, false);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void configAvatarSize(com.bytedance.dux.avatar.DuxAvatar.AvatarSize r14, int r15) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.avatar.DuxAvatarQueueView.configAvatarSize(com.bytedance.dux.avatar.DuxAvatar$AvatarSize, int):void");
    }
}
