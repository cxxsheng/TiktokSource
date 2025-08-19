package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.C0XNL;
import X.C1832800xgZ;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PublicGroupCreatePage extends RelativeLayout {
    public FrameLayout a;
    public LinearLayout b;
    public LinearLayout c;
    public ScrollView d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AddPositionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AddPositionType[] $VALUES;
        public static final AddPositionType BOTTOM;
        public static final AddPositionType CONTENT;
        public static final AddPositionType DEFAULT;
        public static final AddPositionType TITLE;
        public final int value;

        public static EnumEntries<AddPositionType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static AddPositionType[] values() {
            return (AddPositionType[]) $VALUES.clone();
        }

        static {
            AddPositionType addPositionType = new AddPositionType("DEFAULT", 0, 0);
            DEFAULT = addPositionType;
            AddPositionType addPositionType2 = new AddPositionType("TITLE", 1, 1);
            TITLE = addPositionType2;
            AddPositionType addPositionType3 = new AddPositionType("BOTTOM", 2, 2);
            BOTTOM = addPositionType3;
            AddPositionType addPositionType4 = new AddPositionType("CONTENT", 3, 3);
            CONTENT = addPositionType4;
            AddPositionType[] addPositionTypeArr = {addPositionType, addPositionType2, addPositionType3, addPositionType4};
            $VALUES = addPositionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(addPositionTypeArr);
        }

        public static AddPositionType valueOf(String str) {
            return (AddPositionType) Enum.valueOf(AddPositionType.class, str);
        }

        public AddPositionType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final ViewGroup getBottomContent() {
        return this.b;
    }

    public final ScrollView getContentView() {
        return this.d;
    }

    public final LinearLayout getInnerContentView() {
        return this.c;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.publc.PublicGroupCreatePage", "com_ss_android_ugc_aweme_im_group_impl_business_create_publc_PublicGroupCreatePage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicGroupCreatePage(Context context) throws Throwable {
        LinearLayout linearLayout;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d16a1, this, true);
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0n7_res_0x7f0aad9f);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ods);
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b6r);
        this.d = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qd_);
        Context context2 = getContext();
        if (context2 != null && (linearLayout = this.b) != null) {
            linearLayout.setBackgroundColor(ResourcesCompat.getColor(context2.getResources(), R.color.__res_0x7f060004, context2.getTheme()));
        }
        setBackgroundColor(ResourcesCompat.getColor(context.getResources(), R.color.__res_0x7f060004, context.getTheme()));
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        ViewGroup.LayoutParams layoutParams2;
        LinearLayout linearLayout;
        if (layoutParams == null) {
            if (view != null) {
                layoutParams2 = view.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
        } else {
            layoutParams2 = layoutParams;
        }
        if (layoutParams2 instanceof C1832800xgZ) {
            C1832800xgZ params = (C1832800xgZ) layoutParams2;
            Intrinsics.checkNotNullParameter(params, "params");
            int i2 = params.LIZ;
            if (i2 == AddPositionType.DEFAULT.getValue()) {
                addView(view, params);
                return;
            }
            if (i2 == AddPositionType.TITLE.getValue()) {
                FrameLayout frameLayout = this.a;
                if (frameLayout == null) {
                    return;
                }
                frameLayout.addView(view, params);
                return;
            }
            if (i2 == AddPositionType.CONTENT.getValue()) {
                LinearLayout linearLayout2 = this.c;
                if (linearLayout2 == null) {
                    return;
                }
                linearLayout2.addView(view, params);
                return;
            }
            if (i2 != AddPositionType.BOTTOM.getValue() || (linearLayout = this.b) == null) {
                return;
            }
            linearLayout.addView(view, params);
            return;
        }
        addViewInLayout(view, i, layoutParams);
    }
}
