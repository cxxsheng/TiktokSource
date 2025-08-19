package com.google.android.flexbox;

import X.C0XNL;
import X.C2289861EdJ;
import X.C2289871EdK;
import X.C2289891EdM;
import X.C2289931EdQ;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.flexbox.FlexboxLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes46.dex */
public class FlexboxLayout extends ViewGroup implements FlexContainer {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public Drawable g;
    public Drawable h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int[] f8170m;
    public SparseIntArray n;
    public final C2289861EdJ o;
    public List<C2289871EdK> p;
    public final C2289931EdQ q;

    @Override // com.google.android.flexbox.FlexContainer
    public final int getDecorationLengthCrossAxis(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final void updateViewCache(int i, View view) {
    }

    /* loaded from: classes43.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: X.1CMA
            @Override // android.os.Parcelable.Creator
            public final FlexboxLayout.LayoutParams[] newArray(int i) {
                return new FlexboxLayout.LayoutParams[i];
            }

            @Override // android.os.Parcelable.Creator
            public final FlexboxLayout.LayoutParams createFromParcel(Parcel parcel) {
                return new FlexboxLayout.LayoutParams(parcel);
            }
        };
        public final int a;
        public final float b;
        public final float c;
        public int d;
        public final float e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public boolean j;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int LJJJJLI() {
            return this.i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float LJLJI() {
            return this.e;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float LJZ() {
            return this.b;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int LLFII() {
            return this.d;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final boolean LLFZ() {
            return this.j;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float LLIIIZ() {
            return this.c;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMaxWidth() {
            return this.h;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMinHeight() {
            return this.g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMinWidth() {
            return this.f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getOrder() {
            return this.a;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 1;
            this.c = 1.0f;
            this.d = -1;
            this.e = -1.0f;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
            this.i = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = 1;
            this.c = 1.0f;
            this.d = -1;
            this.e = -1.0f;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
            this.i = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(Parcel parcel) {
            super(0, 0);
            this.a = 1;
            this.c = 1.0f;
            this.d = -1;
            this.e = -1.0f;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
            this.i = ViewCompat.MEASURED_SIZE_MASK;
            this.a = parcel.readInt();
            this.b = parcel.readFloat();
            this.c = parcel.readFloat();
            this.d = parcel.readInt();
            this.e = parcel.readFloat();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readInt();
            this.i = parcel.readInt();
            this.j = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.a = 1;
            this.c = 1.0f;
            this.d = -1;
            this.e = -1.0f;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
            this.i = ViewCompat.MEASURED_SIZE_MASK;
            this.a = layoutParams.a;
            this.b = layoutParams.b;
            this.c = layoutParams.c;
            this.d = layoutParams.d;
            this.e = layoutParams.e;
            this.f = layoutParams.f;
            this.g = layoutParams.g;
            this.h = layoutParams.h;
            this.i = layoutParams.i;
            this.j = layoutParams.j;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeFloat(this.b);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d);
            parcel.writeFloat(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 1;
            this.c = 1.0f;
            this.d = -1;
            this.e = -1.0f;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
            this.i = ViewCompat.MEASURED_SIZE_MASK;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0407d7, R.attr.__res_0x7f0407f7, R.attr.__res_0x7f0407f8, R.attr.__res_0x7f0407f9, R.attr.__res_0x7f0407fa, R.attr.__res_0x7f0407fe, R.attr.__res_0x7f0407ff, R.attr.__res_0x7f040800, R.attr.__res_0x7f040801, R.attr.__res_0x7f040804, R.attr.__res_0x7f040813, R.attr.__res_0x7f040814});
            this.a = typedArrayObtainStyledAttributes.getInt(9, 1);
            this.b = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
            this.c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            this.d = typedArrayObtainStyledAttributes.getInt(0, -1);
            this.e = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
            this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
            this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, ViewCompat.MEASURED_SIZE_MASK);
            this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, ViewCompat.MEASURED_SIZE_MASK);
            this.j = typedArrayObtainStyledAttributes.getBoolean(11, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.a = 1;
            this.b = 0.0f;
            this.c = 1.0f;
            this.d = -1;
            this.e = -1.0f;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
            this.i = ViewCompat.MEASURED_SIZE_MASK;
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignContent() {
        return this.e;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignItems() {
        return this.d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.h;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexDirection() {
        return this.a;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<C2289871EdK> getFlexLinesInternal() {
        return this.p;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexWrap() {
        return this.b;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getJustifyContent() {
        return this.c;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getMaxLine() {
        return this.f;
    }

    public int getShowDividerHorizontal() {
        return this.i;
    }

    public int getShowDividerVertical() {
        return this.j;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexItemCount() {
        return getChildCount();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final boolean isMainAxisDirectionHorizontal() {
        int i = this.a;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getLargestMainSize() {
        Iterator<C2289871EdK> it = this.p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().LJ);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<C2289871EdK> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.p.size());
        for (C2289871EdK c2289871EdK : this.p) {
            if (c2289871EdK.LJII - c2289871EdK.LJIIIIZZ != 0) {
                arrayList.add(c2289871EdK);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getSumOfCrossSize() {
        int i;
        int i2;
        int size = this.p.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            C2289871EdK c2289871EdK = this.p.get(i4);
            if (LJI(i4)) {
                if (isMainAxisDirectionHorizontal()) {
                    i2 = this.k;
                } else {
                    i2 = this.l;
                }
                i3 += i2;
            }
            if (LJII(i4)) {
                if (isMainAxisDirectionHorizontal()) {
                    i = this.k;
                } else {
                    i = this.l;
                }
                i3 += i;
            }
            i3 += c2289871EdK.LJI;
        }
        return i3;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexLines(List<C2289871EdK> list) {
        this.p = list;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final View getFlexItemAt(int i) {
        return getChildAt(i);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final View getReorderedFlexItemAt(int i) {
        return LJ(i);
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public final View LJ(int i) {
        if (i >= 0) {
            int[] iArr = this.f8170m;
            if (i < iArr.length) {
                return getChildAt(iArr[i]);
            }
            return null;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignContent(int i) {
        if (this.e != i) {
            this.e = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignItems(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexDirection(int i) {
        if (this.a != i) {
            this.a = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexWrap(int i) {
        if (this.b != i) {
            this.b = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setJustifyContent(int i) {
        if (this.c != i) {
            this.c = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setMaxLine(int i) {
        if (this.f != i) {
            this.f = i;
            requestLayout();
        }
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.i) {
            this.i = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.j) {
            this.j = i;
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    public final boolean LJII(int i) {
        if (i < 0 || i >= this.p.size()) {
            return false;
        }
        for (int i2 = i + 1; i2 < this.p.size(); i2++) {
            C2289871EdK c2289871EdK = this.p.get(i2);
            if (c2289871EdK.LJII - c2289871EdK.LJIIIIZZ > 0) {
                return false;
            }
        }
        if (isMainAxisDirectionHorizontal()) {
            if ((this.i & 4) == 0) {
                return false;
            }
            return true;
        }
        if ((this.j & 4) == 0) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final void onNewFlexLineAdded(C2289871EdK c2289871EdK) {
        if (isMainAxisDirectionHorizontal()) {
            if ((this.j & 4) > 0) {
                int i = c2289871EdK.LJ;
                int i2 = this.l;
                c2289871EdK.LJ = i + i2;
                c2289871EdK.LJFF += i2;
                return;
            }
            return;
        }
        if ((this.i & 4) <= 0) {
            return;
        }
        int i3 = c2289871EdK.LJ;
        int i4 = this.k;
        c2289871EdK.LJ = i3 + i4;
        c2289871EdK.LJFF += i4;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.g) {
            return;
        }
        this.g = drawable;
        if (drawable != null) {
            this.k = drawable.getIntrinsicHeight();
        } else {
            this.k = 0;
        }
        if (this.g == null && this.h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.h) {
            return;
        }
        this.h = drawable;
        if (drawable != null) {
            this.l = drawable.getIntrinsicWidth();
        } else {
            this.l = 0;
        }
        if (this.g == null && this.h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public final boolean LJI(int i) {
        if (i >= 0 && i < this.p.size()) {
            for (int i2 = 0; i2 < i; i2++) {
                C2289871EdK c2289871EdK = this.p.get(i2);
                if (c2289871EdK.LJII - c2289871EdK.LJIIIIZZ > 0) {
                    if (isMainAxisDirectionHorizontal()) {
                        if ((this.i & 2) == 0) {
                            return false;
                        }
                        return true;
                    }
                    if ((this.j & 2) != 0) {
                        return true;
                    }
                }
            }
            if (isMainAxisDirectionHorizontal()) {
                if ((this.i & 1) == 0) {
                    return false;
                }
                return true;
            }
            if ((this.j & 1) == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        if (this.h == null && this.g == null) {
            return;
        }
        if (this.i == 0 && this.j == 0) {
            return;
        }
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i = this.a;
        boolean z3 = false;
        boolean z4 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (layoutDirection == 1) {
                            z3 = true;
                        }
                        if (this.b == 2) {
                            z3 = !z3;
                        }
                        LIZIZ(canvas, z3, true);
                        return;
                    }
                    return;
                }
                if (layoutDirection != 1) {
                    z4 = false;
                }
                if (this.b == 2) {
                    z4 = !z4;
                }
                LIZIZ(canvas, z4, false);
                return;
            }
            if (layoutDirection != 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.b == 2) {
                z3 = true;
            }
            LIZ(canvas, z2, z3);
            return;
        }
        if (layoutDirection == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.b == 2) {
            z3 = true;
        }
        LIZ(canvas, z, z3);
    }

    public final boolean LJFF(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewLJ = LJ(i - i3);
            if (viewLJ != null && viewLJ.getVisibility() != 8) {
                if (isMainAxisDirectionHorizontal()) {
                    if ((this.j & 2) != 0) {
                        return true;
                    }
                    return false;
                }
                if ((this.i & 2) != 0) {
                    return true;
                }
                return false;
            }
        }
        if (isMainAxisDirectionHorizontal()) {
            if ((this.j & 1) != 0) {
                return true;
            }
            return false;
        }
        if ((this.i & 1) != 0) {
            return true;
        }
        return false;
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f = -1;
        this.o = new C2289861EdJ(this);
        this.p = new ArrayList();
        this.q = new C2289931EdQ();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040119, R.attr.__res_0x7f04011a, R.attr.__res_0x7f0404bd, R.attr.__res_0x7f0404ff, R.attr.__res_0x7f040500, R.attr.__res_0x7f040501, R.attr.__res_0x7f0405d6, R.attr.__res_0x7f040610, R.attr.__res_0x7f0408dd, R.attr.__res_0x7f040c3e, R.attr.__res_0x7f040c3f, R.attr.__res_0x7f040c40}, 0, 0);
        this.a = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.b = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(1, 4);
        this.e = typedArrayObtainStyledAttributes.getInt(0, 5);
        this.f = typedArrayObtainStyledAttributes.getInt(8, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(3);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(4);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(5);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i = typedArrayObtainStyledAttributes.getInt(9, 0);
        if (i != 0) {
            this.j = i;
            this.i = i;
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(11, 0);
        if (i2 != 0) {
            this.j = i2;
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (i3 != 0) {
            this.i = i3;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.n == null) {
            this.n = new SparseIntArray(getChildCount());
        }
        C2289861EdJ c2289861EdJ = this.o;
        SparseIntArray sparseIntArray = this.n;
        int flexItemCount = c2289861EdJ.LIZ.getFlexItemCount();
        if (sparseIntArray.size() == flexItemCount) {
            for (int i3 = 0; i3 < flexItemCount; i3++) {
                View flexItemAt = c2289861EdJ.LIZ.getFlexItemAt(i3);
                if (flexItemAt != null && ((FlexItem) flexItemAt.getLayoutParams()).getOrder() != sparseIntArray.get(i3)) {
                    C2289861EdJ c2289861EdJ2 = this.o;
                    SparseIntArray sparseIntArray2 = this.n;
                    int flexItemCount2 = c2289861EdJ2.LIZ.getFlexItemCount();
                    this.f8170m = C2289861EdJ.LJIIZILJ(flexItemCount2, c2289861EdJ2.LJFF(flexItemCount2), sparseIntArray2);
                    break;
                }
            }
        } else {
            C2289861EdJ c2289861EdJ22 = this.o;
            SparseIntArray sparseIntArray22 = this.n;
            int flexItemCount22 = c2289861EdJ22.LIZ.getFlexItemCount();
            this.f8170m = C2289861EdJ.LJIIZILJ(flexItemCount22, c2289861EdJ22.LJFF(flexItemCount22), sparseIntArray22);
            break;
        }
        int i4 = this.a;
        if (i4 != 0 && i4 != 1) {
            if (i4 != 2 && i4 != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid value for the flex direction is set: ");
                sb.append(this.a);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            this.p.clear();
            C2289931EdQ c2289931EdQ = this.q;
            c2289931EdQ.LIZ = null;
            c2289931EdQ.LIZIZ = 0;
            this.o.LIZIZ(c2289931EdQ, i2, i, UserPublishActiveness.INVALID_VALUE, 0, -1, null);
            this.p = this.q.LIZ;
            this.o.LJII(i, i2, 0);
            this.o.LJI(i, i2, getPaddingLeft() + getPaddingRight());
            this.o.LJIJJ(0);
            LJIIJ(this.a, i, i2, this.q.LIZIZ);
            return;
        }
        this.p.clear();
        C2289931EdQ c2289931EdQ2 = this.q;
        c2289931EdQ2.LIZ = null;
        c2289931EdQ2.LIZIZ = 0;
        this.o.LIZIZ(c2289931EdQ2, i, i2, UserPublishActiveness.INVALID_VALUE, 0, -1, null);
        this.p = this.q.LIZ;
        this.o.LJII(i, i2, 0);
        if (this.d == 3) {
            for (C2289871EdK c2289871EdK : this.p) {
                int iMax = Integer.MIN_VALUE;
                for (int i5 = 0; i5 < c2289871EdK.LJII; i5++) {
                    View viewLJ = LJ(c2289871EdK.LJIILJJIL + i5);
                    if (viewLJ != null && viewLJ.getVisibility() != 8) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewLJ.getLayoutParams();
                        if (this.b != 2) {
                            iMax = Math.max(iMax, viewLJ.getMeasuredHeight() + Math.max(c2289871EdK.LJIIJJI - viewLJ.getBaseline(), marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin);
                        } else {
                            iMax = Math.max(iMax, viewLJ.getMeasuredHeight() + marginLayoutParams.topMargin + Math.max((c2289871EdK.LJIIJJI - viewLJ.getMeasuredHeight()) + viewLJ.getBaseline(), marginLayoutParams.bottomMargin));
                        }
                    }
                }
                c2289871EdK.LJI = iMax;
            }
        }
        this.o.LJI(i, i2, getPaddingTop() + getPaddingBottom());
        this.o.LJIJJ(0);
        LJIIJ(this.a, i, i2, this.q.LIZIZ);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getDecorationLengthMainAxis(View view, int i, int i2) {
        int i3;
        int i4 = 0;
        if (isMainAxisDirectionHorizontal()) {
            if (LJFF(i, i2)) {
                i4 = 0 + this.l;
            }
            if ((this.j & 4) > 0) {
                i3 = this.l;
            } else {
                return i4;
            }
        } else {
            if (LJFF(i, i2)) {
                i4 = 0 + this.k;
            }
            if ((this.i & 4) <= 0) {
                return i4;
            }
            i3 = this.k;
        }
        return i4 + i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.n == null) {
            this.n = new SparseIntArray(getChildCount());
        }
        C2289861EdJ c2289861EdJ = this.o;
        SparseIntArray sparseIntArray = this.n;
        int flexItemCount = c2289861EdJ.LIZ.getFlexItemCount();
        List<C2289891EdM> listLJFF = c2289861EdJ.LJFF(flexItemCount);
        C2289891EdM c2289891EdM = new C2289891EdM();
        if (view != null && (layoutParams instanceof FlexItem)) {
            c2289891EdM.b = ((FlexItem) layoutParams).getOrder();
        } else {
            c2289891EdM.b = 1;
        }
        if (i != -1 && i != flexItemCount && i < c2289861EdJ.LIZ.getFlexItemCount()) {
            c2289891EdM.a = i;
            for (int i2 = i; i2 < flexItemCount; i2++) {
                ((C2289891EdM) ((ArrayList) listLJFF).get(i2)).a++;
            }
        } else {
            c2289891EdM.a = flexItemCount;
        }
        ((ArrayList) listLJFF).add(c2289891EdM);
        this.f8170m = C2289861EdJ.LJIIZILJ(flexItemCount + 1, listLJFF, sparseIntArray);
        super.addView(view, i, layoutParams);
    }

    public final void LIZ(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.p.size();
        for (int i3 = 0; i3 < size; i3++) {
            C2289871EdK c2289871EdK = this.p.get(i3);
            for (int i4 = 0; i4 < c2289871EdK.LJII; i4++) {
                int i5 = c2289871EdK.LJIILJJIL + i4;
                View viewLJ = LJ(i5);
                if (viewLJ != null && viewLJ.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewLJ.getLayoutParams();
                    if (LJFF(i5, i4)) {
                        if (z) {
                            left = viewLJ.getRight() + marginLayoutParams.rightMargin;
                        } else {
                            left = (viewLJ.getLeft() - marginLayoutParams.leftMargin) - this.l;
                        }
                        LIZLLL(canvas, left, c2289871EdK.LIZIZ, c2289871EdK.LJI);
                    }
                    if (i4 == c2289871EdK.LJII - 1 && (this.j & 4) > 0) {
                        if (z) {
                            right = (viewLJ.getLeft() - marginLayoutParams.leftMargin) - this.l;
                        } else {
                            right = viewLJ.getRight() + marginLayoutParams.rightMargin;
                        }
                        LIZLLL(canvas, right, c2289871EdK.LIZIZ, c2289871EdK.LJI);
                    }
                }
            }
            if (LJI(i3)) {
                if (z2) {
                    i2 = c2289871EdK.LIZLLL;
                } else {
                    i2 = c2289871EdK.LIZIZ - this.k;
                }
                LIZJ(canvas, paddingLeft, i2, iMax);
            }
            if (LJII(i3) && (this.i & 4) > 0) {
                if (z2) {
                    i = c2289871EdK.LIZIZ - this.k;
                } else {
                    i = c2289871EdK.LIZLLL;
                }
                LIZJ(canvas, paddingLeft, i, iMax);
            }
        }
    }

    public final void LIZIZ(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.p.size();
        for (int i3 = 0; i3 < size; i3++) {
            C2289871EdK c2289871EdK = this.p.get(i3);
            for (int i4 = 0; i4 < c2289871EdK.LJII; i4++) {
                int i5 = c2289871EdK.LJIILJJIL + i4;
                View viewLJ = LJ(i5);
                if (viewLJ != null && viewLJ.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewLJ.getLayoutParams();
                    if (LJFF(i5, i4)) {
                        if (z2) {
                            top = viewLJ.getBottom() + marginLayoutParams.bottomMargin;
                        } else {
                            top = (viewLJ.getTop() - marginLayoutParams.topMargin) - this.k;
                        }
                        LIZJ(canvas, c2289871EdK.LIZ, top, c2289871EdK.LJI);
                    }
                    if (i4 == c2289871EdK.LJII - 1 && (this.i & 4) > 0) {
                        if (z2) {
                            bottom = (viewLJ.getTop() - marginLayoutParams.topMargin) - this.k;
                        } else {
                            bottom = viewLJ.getBottom() + marginLayoutParams.bottomMargin;
                        }
                        LIZJ(canvas, c2289871EdK.LIZ, bottom, c2289871EdK.LJI);
                    }
                }
            }
            if (LJI(i3)) {
                if (z) {
                    i2 = c2289871EdK.LIZJ;
                } else {
                    i2 = c2289871EdK.LIZ - this.l;
                }
                LIZLLL(canvas, i2, paddingTop, iMax);
            }
            if (LJII(i3) && (this.j & 4) > 0) {
                if (z) {
                    i = c2289871EdK.LIZ - this.l;
                } else {
                    i = c2289871EdK.LIZJ;
                }
                LIZLLL(canvas, i, paddingTop, iMax);
            }
        }
    }

    public final void LIZJ(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.k + i2);
        this.g.draw(canvas);
    }

    public final void LIZLLL(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.l + i, i3 + i2);
        this.h.draw(canvas);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final void onNewFlexItemAdded(View view, int i, int i2, C2289871EdK c2289871EdK) {
        if (LJFF(i, i2)) {
            if (isMainAxisDirectionHorizontal()) {
                int i3 = c2289871EdK.LJ;
                int i4 = this.l;
                c2289871EdK.LJ = i3 + i4;
                c2289871EdK.LJFF += i4;
                return;
            }
            int i5 = c2289871EdK.LJ;
            int i6 = this.k;
            c2289871EdK.LJ = i5 + i6;
            c2289871EdK.LJFF += i6;
        }
    }

    public final void LJIIJ(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i != 0 && i != 1) {
            if (i != 2 && i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid flex direction: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        } else {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824) {
                    if (size < largestMainSize) {
                        i4 = View.combineMeasuredStates(i4, ViewCompat.MEASURED_STATE_TOO_SMALL);
                    }
                    iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Unknown width mode is set: ");
                    sb2.append(mode);
                    throw new IllegalStateException(StringBuilderCache.release(sb2));
                }
            } else {
                iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
            }
        } else {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, ViewCompat.MEASURED_STATE_TOO_SMALL);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                if (mode2 == 1073741824) {
                    if (size2 < sumOfCrossSize) {
                        i4 = View.combineMeasuredStates(i4, 256);
                    }
                    iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Unknown height mode is set: ");
                    sb3.append(mode2);
                    throw new IllegalStateException(StringBuilderCache.release(sb3));
                }
            } else {
                iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
            }
        } else {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        boolean z3;
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i5 = this.a;
        boolean z4 = false;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        if (layoutDirection == 1) {
                            z4 = true;
                        }
                        if (this.b == 2) {
                            z4 = !z4;
                        }
                        LJIIIZ(i, i2, i3, i4, z4, true);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid flex direction is set: ");
                    sb.append(this.a);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                if (layoutDirection == 1) {
                    z4 = true;
                }
                if (this.b == 2) {
                    z4 = !z4;
                }
                LJIIIZ(i, i2, i3, i4, z4, false);
                return;
            }
            if (layoutDirection != 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            LJIIIIZZ(i, i2, i3, i4, z3);
            return;
        }
        if (layoutDirection == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJIIIIZZ(i, i2, i3, i4, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r30, int r31, int r32, int r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.LJIIIIZZ(int, int, int, int, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(int r31, int r32, int r33, int r34, boolean r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.LJIIIZ(int, int, int, int, boolean, boolean):void");
    }
}
