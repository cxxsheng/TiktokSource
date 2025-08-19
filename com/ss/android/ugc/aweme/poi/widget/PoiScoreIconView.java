package com.ss.android.ugc.aweme.poi.widget;

import X.C0XNL;
import X.C1899250zPk;
import X.C2227308hI;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.feed.ScoreLevelImg;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiScoreIconView extends LinearLayout {
    public boolean a;
    public float b;
    public ScoreLevelImg c;
    public int d;
    public int e;
    public final AtomicInteger f;
    public final AtomicBoolean g;
    public Function0<Unit> h;
    public boolean i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Icon {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Icon[] $VALUES;
        public static final Icon FULL;
        public static final Icon HALF;
        public static final Icon NONE;

        public static EnumEntries<Icon> getEntries() {
            return $ENTRIES;
        }

        public static Icon[] values() {
            return (Icon[]) $VALUES.clone();
        }

        static {
            Icon icon = new Icon("NONE", 0);
            NONE = icon;
            Icon icon2 = new Icon("HALF", 1);
            HALF = icon2;
            Icon icon3 = new Icon("FULL", 2);
            FULL = icon3;
            Icon[] iconArr = {icon, icon2, icon3};
            $VALUES = iconArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iconArr);
        }

        public static Icon valueOf(String str) {
            return (Icon) Enum.valueOf(Icon.class, str);
        }

        public Icon(String str, int i) {
        }
    }

    public final void LIZIZ() {
        if (!this.g.get() && this.f.incrementAndGet() == 5) {
            this.g.set(true);
            Function0<Unit> function0 = this.h;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void setItemHeight(int i) {
        this.e = i;
    }

    public final void setItemWidth(int i) {
        this.d = i;
    }

    public final void setScore(float f) {
        this.b = f;
    }

    public final void setImg(ScoreLevelImg scoreLevelImg) {
        if (scoreLevelImg == null) {
            return;
        }
        this.c = scoreLevelImg;
    }

    public final void setOnViewReadyListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.w.PoiScoreIconView", "com_ss_android_ugc_aweme_poi_widget_PoiScoreIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final SmartImageView LIZ(Icon icon) {
        String str;
        int i = C1899250zPk.LIZ[icon.ordinal()];
        UrlModel none = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ScoreLevelImg scoreLevelImg = this.c;
                    if (scoreLevelImg != null) {
                        none = scoreLevelImg.getFull();
                    }
                    str = "poi_ugc_score_ic_solid";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                ScoreLevelImg scoreLevelImg2 = this.c;
                if (scoreLevelImg2 != null) {
                    none = scoreLevelImg2.getHalf();
                }
                str = "poi_ugc_score_ic_half";
            }
        } else {
            ScoreLevelImg scoreLevelImg3 = this.c;
            if (scoreLevelImg3 != null) {
                none = scoreLevelImg3.getNone();
            }
            str = "poi_ugc_score_ic_hollow";
        }
        SmartImageView smartImageView = new SmartImageView(getContext());
        smartImageView.setTag(icon);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new LinearLayout.LayoutParams(this.d, this.e));
        if (none != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(none));
            lightenImageRequestBuilderLoad.with(smartImageView.getContext());
            lightenImageRequestBuilderLoad.callerId(str);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0zPi
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    this.LIZIZ.LIZIZ();
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    this.LIZIZ.LIZIZ();
                }
            });
        }
        return smartImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiScoreIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new AtomicInteger(0);
        this.g = new AtomicBoolean(false);
    }
}
