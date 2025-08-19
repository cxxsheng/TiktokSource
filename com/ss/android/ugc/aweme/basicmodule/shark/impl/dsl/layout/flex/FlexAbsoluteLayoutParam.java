package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexAbsoluteLayoutParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FlexAbsoluteLayoutParam extends CoordinatorLayout.LayoutParams implements FlexItem {
    public static final Parcelable.Creator<FlexAbsoluteLayoutParam> CREATOR = new Parcelable.Creator<FlexAbsoluteLayoutParam>() { // from class: X.0c6n
        @Override // android.os.Parcelable.Creator
        public final FlexAbsoluteLayoutParam[] newArray(int i) {
            return new FlexAbsoluteLayoutParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FlexAbsoluteLayoutParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FlexAbsoluteLayoutParam(parcel.readInt(), parcel.readInt());
        }
    };
    public final int a;
    public final int b;
    public float c;
    public float d;
    public int e;
    public float f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getOrder() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int LJJJJLI() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final float LJLJI() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final float LJZ() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int LLFII() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final boolean LLFZ() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final float LLIIIZ() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getHeight() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMarginBottom() {
        return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMarginLeft() {
        return ((ViewGroup.MarginLayoutParams) this).leftMargin;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMarginRight() {
        return ((ViewGroup.MarginLayoutParams) this).rightMargin;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMarginTop() {
        return ((ViewGroup.MarginLayoutParams) this).topMargin;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMaxWidth() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMinHeight() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMinWidth() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getWidth() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void B(int i) {
        this.g = i;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void ax(float f) {
        this.c = f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void rU(float f) {
        this.d = f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void s6(float f) {
        this.f = f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void v(int i) {
        this.h = i;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void zI(int i) {
        this.e = i;
    }

    public FlexAbsoluteLayoutParam(int i, int i2) {
        super(i, i2);
        this.a = i;
        this.b = i2;
        this.d = 1.0f;
        this.e = -1;
        this.f = -1.0f;
        this.i = ViewCompat.MEASURED_SIZE_MASK;
        this.j = ViewCompat.MEASURED_SIZE_MASK;
    }
}
