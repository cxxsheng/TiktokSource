package com.ss.ugc.android.editor.track.fuctiontrack.video;

import X.AbstractC726050STg;
import X.C0XNL;
import X.C726000STb;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoItemView extends AbstractC726050STg {
    public boolean g;
    public boolean h;
    public float i;
    public float j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f14159m;
    public final Rect n;
    public final RectF o;
    public final Rect p;
    public final VideoLabelPainter q;
    public final DividerPainter r;
    public LabelType s;

    /* renamed from: t, reason: collision with root package name */
    public Function2<? super String, ? super Integer, Bitmap> f14160t;
    public Bitmap u;

    @Override // android.view.View
    public final boolean onSetAlpha(int i) {
        return true;
    }

    @Override // X.InterfaceC726240STz
    public final boolean LIZIZ() {
        return this.h;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public int getBgColor() {
        return this.k;
    }

    @Override // X.AbstractC726050STg
    public int getBgRadius() {
        return this.l;
    }

    @Override // X.AbstractC726050STg
    public float getClipLength() {
        return this.i;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public boolean getDrawDivider() {
        return this.g;
    }

    public final LabelType getLabelType$davinci_editor_trackpanel_release() {
        return this.s;
    }

    @Override // X.AbstractC726050STg
    public float getTimelineScale() {
        return this.j;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LabelType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LabelType[] $VALUES;
        public static final LabelType ADJUST;
        public static final LabelType BEAUTY;
        public static final LabelType FILTER;
        public static final LabelType NONE;
        public static final LabelType VIDEO_ANIM;

        public static EnumEntries<LabelType> getEntries() {
            return $ENTRIES;
        }

        public static LabelType[] values() {
            return (LabelType[]) $VALUES.clone();
        }

        static {
            LabelType labelType = new LabelType("NONE", 0);
            NONE = labelType;
            LabelType labelType2 = new LabelType("FILTER", 1);
            FILTER = labelType2;
            LabelType labelType3 = new LabelType("ADJUST", 2);
            ADJUST = labelType3;
            LabelType labelType4 = new LabelType("BEAUTY", 3);
            BEAUTY = labelType4;
            LabelType labelType5 = new LabelType("VIDEO_ANIM", 4);
            VIDEO_ANIM = labelType5;
            LabelType[] labelTypeArr = {labelType, labelType2, labelType3, labelType4, labelType5};
            $VALUES = labelTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(labelTypeArr);
        }

        public static LabelType valueOf(String str) {
            return (LabelType) Enum.valueOf(LabelType.class, str);
        }

        public LabelType(String str, int i) {
        }
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setBgColor(int i) {
        this.k = i;
    }

    @Override // X.AbstractC726050STg
    public void setBgRadius(int i) {
        this.l = i;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setClipLength(float f) {
        this.i = f;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setItemSelected(boolean z) {
        this.h = z;
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setTimelineScale(float f) {
        this.j = f;
    }

    public final void setFrameFetcher$davinci_editor_trackpanel_release(Function2<? super String, ? super Integer, Bitmap> fetcher) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        this.f14160t = fetcher;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        invalidate();
    }

    @Override // X.AbstractC726050STg, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.h) {
            LIZJ(canvas);
        }
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setDrawDivider(boolean z) {
        if (this.g != z) {
            this.g = z;
            invalidate();
        }
    }

    public final void LJFF(LabelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.s = type;
        if (this.h) {
            ViewGroup parentView = getParentView();
            if (parentView != null) {
                parentView.invalidate();
                return;
            }
            return;
        }
        invalidate();
    }

    @Override // X.AbstractC726050STg, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.fuc.vi.VideoItemView", "com_ss_ugc_android_editor_track_fuctiontrack_video_VideoItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    public void setSegment(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (Intrinsics.areEqual(slot, getNleTrackSlot())) {
            return;
        }
        setNleTrackSlot(slot);
        this.u = null;
        if (this.h) {
            ViewGroup parentView = getParentView();
            if (parentView != null) {
                parentView.invalidate();
                return;
            }
            return;
        }
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoItemView(AppCompatActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        this.j = C726000STb.LIZIZ();
        this.f14159m = new Paint();
        this.n = new Rect();
        this.o = new RectF();
        this.p = new Rect();
        this.q = new VideoLabelPainter(this);
        this.r = new DividerPainter(this);
        this.s = LabelType.NONE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c1 A[PHI: r11
      0x00c1: PHI (r11v13 android.graphics.Bitmap) = (r11v12 android.graphics.Bitmap), (r11v14 android.graphics.Bitmap), (r11v15 android.graphics.Bitmap) binds: [B:38:0x012d, B:29:0x00bf, B:25:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e3 A[SYNTHETIC] */
    @Override // X.AbstractC726050STg, X.InterfaceC726240STz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.graphics.Canvas r21) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.fuctiontrack.video.VideoItemView.LIZJ(android.graphics.Canvas):void");
    }
}
