package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui;

import X.C0XNL;
import X.C1621630sBy;
import X.C1884207Jl;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiCameraLinkerRoomTagView extends FrameLayout {
    public final ViewGroup a;
    public final TextView b;
    public final HSImageView c;
    public final View d;
    public final ViewGroup e;
    public final TextView f;
    public DataCenter g;
    public IRoom h;
    public final CompositeDisposable i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Location {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Location[] $VALUES;
        public static final Location NO_TABS_ENTRANCE;
        public static final Location PANEL;
        public static final Location TABS_ENTRANCE;

        public static EnumEntries<Location> getEntries() {
            return $ENTRIES;
        }

        public static Location[] values() {
            return (Location[]) $VALUES.clone();
        }

        static {
            Location location = new Location("TABS_ENTRANCE", 0);
            TABS_ENTRANCE = location;
            Location location2 = new Location("NO_TABS_ENTRANCE", 1);
            NO_TABS_ENTRANCE = location2;
            Location location3 = new Location("PANEL", 2);
            PANEL = location3;
            Location[] locationArr = {location, location2, location3};
            $VALUES = locationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(locationArr);
        }

        public static Location valueOf(String str) {
            return (Location) Enum.valueOf(Location.class, str);
        }

        public Location(String str, int i) {
        }
    }

    private final String getCameraDefaultText() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b2d1);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    private final int getIconMarginLeft() {
        if (PadConfigUtils.LIZJ()) {
            return UtilityKotlinExtentionsKt.LJIIJ(22);
        }
        return UtilityKotlinExtentionsKt.LJIIJ(12);
    }

    private final int getTabsEntranceWidth() {
        if (PadConfigUtils.LIZJ()) {
            return UtilityKotlinExtentionsKt.LJIIJ(108);
        }
        return UtilityKotlinExtentionsKt.LJIIJ(100);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.mul100.lin43.ui.MultiCameraLinkerRoomTagView", "com_bytedance_android_livesdk_vscore_impl_component_multicamera_linkedroom_ui_MultiCameraLinkerRoomTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Location location) {
        View view;
        int i = C1884207Jl.LIZ[location.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            TextView textView = this.b;
            if (textView != null) {
                textView.setMaxEms(4);
            }
            TextView textView2 = this.f;
            if (textView2 != null) {
                textView2.setMaxEms(4);
            }
            TextView textView3 = this.b;
            if (textView3 != null) {
                textView3.setTextSize(1, 13.0f);
            }
            TextView textView4 = this.f;
            if (textView4 != null) {
                textView4.setTextSize(1, 13.0f);
            }
            TextView textView5 = this.b;
            if (textView5 != null) {
                textView5.setTypeface(Typeface.DEFAULT_BOLD);
                return;
            }
            return;
        }
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            LayoutParamExtensionsKt.LJIIL(hSImageView, getIconMarginLeft());
        }
        LayoutParamExtensionsKt.LJIILL(this, getTabsEntranceWidth());
        TextView textView6 = this.b;
        if (textView6 != null) {
            textView6.setTextSize(1, 12.0f);
        }
        TextView textView7 = this.f;
        if (textView7 != null) {
            textView7.setTextSize(1, 12.0f);
        }
        if (!PadConfigUtils.LIZJ() && (view = this.d) != null) {
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            LayoutParamExtensionsKt.LJIILIIL(view, UtilityKotlinExtentionsKt.LJIIJ(4));
            LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(4), view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCameraLinkerRoomTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new CompositeDisposable();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d435c, this);
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cl6);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c1b);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.__res_0x7f0a0021);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s0o);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oxb);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oxe);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ow__res_0x7f0a6371);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pbm);
        if (Build.VERSION.SDK_INT > 26) {
            setFocusable(1);
        }
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.07Rg
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setContentDescription(C1883707Jg.LJI(this.a.h));
                info.setClassName("android.widget.Button");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.bytedance.ies.sdk.widgets.DataCenter r8, com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.MultiCameraLinkerRoomTagView.Location r9) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.MultiCameraLinkerRoomTagView.LIZIZ(com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.MultiCameraLinkerRoomTagView$Location):boolean");
    }
}
