package com.bytedance.dux.gestureguide;

import O.O;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DuxGuestureGuideLottieAnimationView extends LottieAnimationView {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes12.dex */
    public static final class FromMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FromMode[] $VALUES;
        public static final FromMode Code;
        public static final FromMode Xml;

        public static EnumEntries<FromMode> getEntries() {
            return $ENTRIES;
        }

        public static FromMode[] values() {
            return (FromMode[]) $VALUES.clone();
        }

        static {
            FromMode fromMode = new FromMode("Xml", 0);
            Xml = fromMode;
            FromMode fromMode2 = new FromMode("Code", 1);
            Code = fromMode2;
            FromMode[] fromModeArr = {fromMode, fromMode2};
            $VALUES = fromModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fromModeArr);
        }

        public static FromMode valueOf(String str) {
            return (FromMode) Enum.valueOf(FromMode.class, str);
        }

        public FromMode(String str, int i) {
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            cancelAnimation();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.ges5.dux19", "com_bytedance_dux_gestureguide_DuxGuestureGuideLottieAnimationView__onDetachedFromWindow$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.ges5.dux19", "com_bytedance_dux_gestureguide_DuxGuestureGuideLottieAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxGuestureGuideLottieAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZJ(GestureType type, FromMode fromMode) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(fromMode, "fromMode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init dux guesture type = ");
        sb.append(type.name());
        sb.append(", fromMode = ");
        sb.append(fromMode);
        ToolsExtKt.LIZ(StringBuilderCache.release(sb));
        if (type == GestureType.Dynamic) {
            return;
        }
        String animResName = type.getAnimResName();
        setImageAssetsFolder(type.getAnimImgFolderName());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("gesture/");
        sb2.append(animResName);
        setAnimation(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxGuestureGuideLottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        GestureType gestureType;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040627});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        switch (typedArrayObtainStyledAttributes.getInt(0, -1)) {
            case 1:
                gestureType = GestureType.DoubleTap;
                break;
            case 2:
                gestureType = GestureType.LongPress;
                break;
            case 3:
                gestureType = GestureType.SwipeDown;
                break;
            case 4:
                gestureType = GestureType.SwipeLeft;
                break;
            case 5:
                gestureType = GestureType.SwipeRight;
                break;
            case 6:
                gestureType = GestureType.SwipeUp;
                break;
            case 7:
                gestureType = GestureType.Tap;
                break;
            case 8:
                gestureType = GestureType.Pointer;
                break;
            default:
                gestureType = GestureType.Dynamic;
                break;
        }
        LIZJ(gestureType, FromMode.Xml);
        typedArrayObtainStyledAttributes.recycle();
    }
}
