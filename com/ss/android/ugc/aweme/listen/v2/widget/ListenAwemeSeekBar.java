package com.ss.android.ugc.aweme.listen.v2.widget;

import X.C085A;
import X.C0XNL;
import X.C23573095k;
import X.C846560X2t;
import X.InterfaceC846570X2u;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class ListenAwemeSeekBar extends AppCompatSeekBar {
    public InterfaceC846570X2u a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public Integer h;
    public Integer i;
    public float j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11002m;
    public HashMap<Integer, Rect> n;
    public Set<Integer> o;
    public final ArrayList<SeekBar.OnSeekBarChangeListener> p;
    public final Lazy q;

    public final InterfaceC846570X2u getAccessibilityUpdateListener() {
        return this.a;
    }

    private final Paint getAdChrousPaint() {
        return (Paint) this.g.getValue();
    }

    private final Path getBackgroundPath() {
        return (Path) this.b.getValue();
    }

    private final Rect getBackgroundRect() {
        return (Rect) this.c.getValue();
    }

    private final Paint getChrousPaint() {
        return (Paint) this.d.getValue();
    }

    private final C846560X2t getSeekBarListenerMangaer() {
        return (C846560X2t) this.q.getValue();
    }

    private final Paint getThumbPaint() {
        return (Paint) this.e.getValue();
    }

    private final Rect getThumbRect() {
        return (Rect) this.f.getValue();
    }

    public final void setAccessibilityUpdateListener(InterfaceC846570X2u interfaceC846570X2u) {
        this.a = interfaceC846570X2u;
    }

    public final void LIZIZ(Integer num) {
        super.onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
        if (num != null) {
            this.h = Integer.valueOf(num.intValue());
        }
    }

    public final void setAdChrousPoints(List<Integer> list) {
        Set<Integer> setEmptySet;
        if (list == null || (setEmptySet = CollectionsKt___CollectionsKt.toSet(list)) == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        this.o = setEmptySet;
        invalidate();
    }

    public final void setChrousPoints(List<Integer> progressList) {
        int i;
        ArrayList arrayList;
        Object orNull;
        Intrinsics.checkNotNullParameter(progressList, "progressList");
        HashMap map = null;
        if (!progressList.isEmpty()) {
            HashMap map2 = new HashMap();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = progressList.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int iIntValue = ((Number) next).intValue();
                if (iIntValue >= 0.0f && iIntValue <= getMax()) {
                    arrayList2.add(next);
                }
            }
            if (isLaidOut()) {
                this.l = true;
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int paddingTop = getPaddingTop();
                int paddingTop2 = getPaddingTop() + height;
                arrayList = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt((getPaddingLeft() + ((width * ((Number) it2.next()).intValue()) / getMax())) - (C085A.LIZIZ(2) / 2));
                    arrayList.add(new Rect(iRoundToInt, paddingTop, ((int) C085A.LIZIZ(2)) + iRoundToInt, paddingTop2));
                }
            } else {
                this.l = false;
                arrayList = null;
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Integer numValueOf = Integer.valueOf(((Number) next2).intValue());
                if (arrayList != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
                } else {
                    orNull = null;
                }
                map2.put(numValueOf, orNull);
                i = i2;
            }
            map = map2;
        }
        this.n = map;
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Rect bounds;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float fLIZIZ = C085A.LIZIZ(4);
        Rect backgroundRect = getBackgroundRect();
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null && (bounds = progressDrawable.getBounds()) != null) {
            int i = bounds.left;
            backgroundRect.left = i;
            backgroundRect.top = bounds.top;
            backgroundRect.right = bounds.right;
            backgroundRect.bottom = bounds.bottom;
            backgroundRect.left = i + getPaddingLeft();
            backgroundRect.top += getPaddingTop();
            backgroundRect.right += getPaddingLeft();
            backgroundRect.bottom += getPaddingTop();
            getBackgroundPath().reset();
            Path backgroundPath = getBackgroundPath();
            Rect backgroundRect2 = getBackgroundRect();
            backgroundPath.addRoundRect(new RectF(backgroundRect2.left, backgroundRect2.top, backgroundRect2.right, backgroundRect2.bottom), fLIZIZ, fLIZIZ, Path.Direction.CW);
        }
        super.onDraw(canvas);
        HashMap<Integer, Rect> map = this.n;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Integer, Rect> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            canvas.save();
            canvas.clipPath(getBackgroundPath());
            int paddingTop = getPaddingTop();
            int height = getHeight() - getPaddingBottom();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (!this.o.contains(entry2.getKey())) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            Iterator it = linkedHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                Rect rect = (Rect) ((Map.Entry) it.next()).getValue();
                if (rect != null) {
                    rect.top = paddingTop;
                    rect.bottom = height;
                    canvas.drawRect(rect, getChrousPaint());
                }
            }
            canvas.restore();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                if (this.o.contains(entry3.getKey())) {
                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                }
            }
            Iterator it2 = linkedHashMap3.entrySet().iterator();
            while (it2.hasNext()) {
                Rect rect2 = (Rect) ((Map.Entry) it2.next()).getValue();
                if (rect2 != null) {
                    if (!this.k) {
                        canvas.drawCircle(rect2.centerX(), rect2.centerY(), C23573095k.LIZIZ(2), getAdChrousPaint());
                    } else {
                        rect2.top = paddingTop;
                        rect2.bottom = height;
                        canvas.drawRect(rect2, getAdChrousPaint());
                    }
                }
            }
        }
        Rect thumbRect = getThumbRect();
        Rect bounds2 = getThumb().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds2, "getBounds(...)");
        thumbRect.left = bounds2.left;
        thumbRect.top = bounds2.top;
        thumbRect.right = bounds2.right;
        thumbRect.bottom = bounds2.bottom;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(thumbRect.width() / 2.0f);
        int iCenterX = (thumbRect.centerX() + getPaddingLeft()) - iRoundToInt;
        int iCenterY = thumbRect.centerY() + getPaddingTop();
        float f = iCenterX;
        float f2 = iCenterY;
        Integer num = this.h;
        if (num != null) {
            iRoundToInt = num.intValue();
        }
        canvas.drawCircle(f, f2, iRoundToInt, getThumbPaint());
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer num;
        if (motionEvent == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            zOnTouchEvent = super.onTouchEvent(motionEvent);
                        } else if (this.k) {
                            getSeekBarListenerMangaer().onStopTrackingTouch(this);
                            this.k = false;
                        }
                    } else if (!this.k) {
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    } else {
                        float x = motionEvent.getX() - this.j;
                        this.j = motionEvent.getX();
                        int iMin = Math.min(Math.max(0, getProgress() + ((int) ((x / getWidth()) * getMax()))), getMax());
                        setProgress(iMin);
                        getSeekBarListenerMangaer().onProgressChanged(this, iMin, true);
                        if (this.f11002m) {
                            if (this.i != null && Math.abs(r0.intValue() - iMin) >= 100 && (num = this.i) != null) {
                                int iIntValue = num.intValue();
                                int iMin2 = Math.min(iIntValue, iMin);
                                int iMax = Math.max(iIntValue, iMin);
                                HashMap<Integer, Rect> map = this.n;
                                if (map != null) {
                                    Iterator<Map.Entry<Integer, Rect>> it = map.entrySet().iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        int iIntValue2 = it.next().getKey().intValue();
                                        if (iMin2 <= iIntValue2 && iIntValue2 <= iMax) {
                                            performHapticFeedback(3);
                                            break;
                                        }
                                    }
                                }
                            }
                            this.i = Integer.valueOf(iMin);
                        }
                    }
                } else if (this.k) {
                    getSeekBarListenerMangaer().onStopTrackingTouch(this);
                    this.k = false;
                }
            } else {
                this.j = motionEvent.getX();
                this.i = Integer.valueOf(getProgress());
                this.k = true;
                getSeekBarListenerMangaer().onStartTrackingTouch(this);
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.w.ListenAwemeSeekBar", "com_ss_android_ugc_aweme_listen_v2_widget_ListenAwemeSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (this.a == null || (i != 8192 && i != 4096)) {
            return super.performAccessibilityAction(i, bundle);
        }
        if (!isEnabled()) {
            return false;
        }
        int iMax = Math.max(1, MathKt__MathJVMKt.roundToInt(getMax() / 20.0f));
        if (i == 8192) {
            iMax = -iMax;
        }
        InterfaceC846570X2u interfaceC846570X2u = this.a;
        if (interfaceC846570X2u != null) {
            interfaceC846570X2u.LJL(this, iMax);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(477));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(478));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(479));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(480));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(481));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(476));
        this.l = true;
        this.o = SetsKt__SetsKt.emptySet();
        this.p = new ArrayList<>();
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 484));
        setSplitTrack(false);
        setOnSeekBarChangeListener(getSeekBarListenerMangaer());
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (!this.l) {
            HashMap<Integer, Rect> map = this.n;
            if (map != null) {
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int paddingTop = getPaddingTop();
                int paddingTop2 = getPaddingTop() + height;
                for (Map.Entry<Integer, Rect> entry : map.entrySet()) {
                    Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                    Map.Entry<Integer, Rect> entry2 = entry;
                    if (entry2.getValue() == null) {
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt((getPaddingLeft() + ((width * entry2.getKey().intValue()) / getMax())) - (C085A.LIZIZ(2) / 2));
                        entry2.setValue(new Rect(iRoundToInt, paddingTop, ((int) C085A.LIZIZ(2)) + iRoundToInt, paddingTop2));
                    }
                }
            }
            this.l = true;
        }
    }
}
