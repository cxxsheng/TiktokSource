package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.ui;

import X.C0X2J;
import X.C0XNL;
import X.C1692760u2h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectCityMob;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectNearbyActivity;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class NearbyCityPageSideBar extends View {
    public final List<String> a;
    public final int b;
    public final TextPaint c;
    public final int d;
    public final int e;
    public final int f;
    public C0X2J g;

    public final C0X2J getOnSelectListener() {
        return this.g;
    }

    public final void setOnSelectListener(C0X2J c0x2j) {
        this.g = c0x2j;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.f + this.b;
        List<String> list = this.a;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("items");
            list = null;
        }
        for (String str : list) {
            float width = getWidth() - ((int) UIUtils.dip2Px(getContext(), 15.0f));
            TextPaint textPaint = this.c;
            if (textPaint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                textPaint = null;
            }
            float fMeasureText = width + (textPaint.measureText(str) / 2);
            TextPaint textPaint2 = this.c;
            if (textPaint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                textPaint2 = null;
            }
            float f2 = f - textPaint2.getFontMetrics().bottom;
            TextPaint textPaint3 = this.c;
            if (textPaint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                textPaint3 = null;
            }
            canvas.drawText(str, fMeasureText, f2, textPaint3);
            f += this.f + this.b;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        List<String> list = null;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 2)) {
            int y = (int) (motionEvent.getY() / (this.f + this.b));
            List<String> list2 = this.a;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("items");
                list2 = null;
            }
            if (y < list2.size() && y >= 0) {
                C0X2J c0x2j = this.g;
                if (c0x2j != null) {
                    List<String> list3 = this.a;
                    if (list3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("items");
                    } else {
                        list = list3;
                    }
                    String str = list.get(y);
                    SelectNearbyActivity selectNearbyActivity = (SelectNearbyActivity) c0x2j;
                    if (selectNearbyActivity.j.a != null) {
                        if ("▲".equals(str)) {
                            ((LinearLayoutManager) selectNearbyActivity.a.getLayoutManager()).scrollToPositionWithOffset(0, 0);
                            SelectCityMob selectCityMob = selectNearbyActivity.E;
                            if (selectCityMob != null) {
                                selectCityMob.LIZ(SelectCityMob.ClickPosition.BACK_TO_TOP);
                            }
                        } else {
                            int i = 0;
                            while (true) {
                                if (i >= selectNearbyActivity.j.a.getAll().size()) {
                                    break;
                                }
                                if (TextUtils.equals(String.valueOf(selectNearbyActivity.j.a.getAll().get(i).getCnPinyin().charAt(0)), str)) {
                                    ((LinearLayoutManager) selectNearbyActivity.a.getLayoutManager()).scrollToPositionWithOffset(i + 1, 0);
                                    SelectCityMob selectCityMob2 = selectNearbyActivity.E;
                                    if (selectCityMob2 != null) {
                                        selectCityMob2.LIZ(SelectCityMob.ClickPosition.ALPHABETICAL_NAVIGATION);
                                    }
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                }
                zOnTouchEvent = true;
            } else {
                zOnTouchEvent = false;
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ui.NearbyCityPageSideBar", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_ui_NearbyCityPageSideBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.d, this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyCityPageSideBar(Context context, AttributeSet attributeSet) {
        List<String> listEmptyList;
        List<String> list;
        List<String> list2;
        List<String> list3;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040795, R.attr.__res_0x7f040d82, R.attr.__res_0x7f040da9, R.attr.__res_0x7f040db5});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, UIUtils.dip2Px(context, 10.0f));
        int color = typedArrayObtainStyledAttributes.getColor(2, ViewCompat.MEASURED_STATE_MASK);
        String string = typedArrayObtainStyledAttributes.getString(1);
        int iRint = (int) Math.rint(typedArrayObtainStyledAttributes.getDimension(0, 0.0f) + 0.5d);
        this.b = iRint;
        typedArrayObtainStyledAttributes.recycle();
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(color);
        textPaint.setTextSize(dimension);
        synchronized (C1692760u2h.LIZ()) {
        }
        List<String> list4 = null;
        textPaint.setTypeface(null);
        textPaint.setTextAlign(Paint.Align.RIGHT);
        this.c = textPaint;
        if (string != null && string.length() != 0) {
            listEmptyList = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"|"}, false, 0, 6, (Object) null);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.a = listEmptyList;
        if (listEmptyList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("items");
            list = null;
        } else {
            list = listEmptyList;
        }
        if (!list.isEmpty()) {
            if (listEmptyList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("items");
                list2 = null;
            } else {
                list2 = listEmptyList;
            }
            this.d = ((int) textPaint.measureText(list2.get(0))) + ((int) UIUtils.dip2Px(context, 20.0f));
            int i = ((int) (textPaint.getFontMetrics().descent - textPaint.getFontMetrics().ascent)) + 1;
            this.f = i;
            if (listEmptyList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("items");
                list3 = null;
            } else {
                list3 = listEmptyList;
            }
            int size = i * list3.size();
            if (listEmptyList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("items");
            } else {
                list4 = listEmptyList;
            }
            this.e = size + (iRint * list4.size());
        }
    }
}
