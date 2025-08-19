package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex;

import X.C1920360zxn;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class FlexboxLayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
    public static final C1920360zxn CREATOR = new Parcelable.Creator<FlexboxLayoutParams>() { // from class: X.0zxn
        @Override // android.os.Parcelable.Creator
        public final FlexboxLayoutParams[] newArray(int i) {
            if (i <= 0) {
                i = 0;
            }
            return new FlexboxLayoutParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FlexboxLayoutParams createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new FlexboxLayoutParams(source);
        }
    };
    public final int a;
    public float b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public int h;
    public final int i;
    public final boolean j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int LJJJJLI() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final float LJLJI() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final float LJZ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int LLFII() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final boolean LLFZ() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final float LLIIIZ() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getHeight() {
        return ((ViewGroup.MarginLayoutParams) this).height;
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
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMinHeight() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMinWidth() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getOrder() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getWidth() {
        return ((ViewGroup.MarginLayoutParams) this).width;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void B(int i) {
        this.f = i;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void ax(float f) {
        this.b = f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void rU(float f) {
        this.c = f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void s6(float f) {
        this.e = f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void v(int i) {
        this.g = i;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void zI(int i) {
        this.d = i;
    }

    public FlexboxLayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.a = 1;
        this.d = -1;
        this.e = -1.0f;
        this.f = -1;
        this.g = -1;
        this.h = ViewCompat.MEASURED_SIZE_MASK;
        this.i = ViewCompat.MEASURED_SIZE_MASK;
    }

    public FlexboxLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 1;
        this.d = -1;
        this.e = -1.0f;
        this.f = -1;
        this.g = -1;
        this.h = ViewCompat.MEASURED_SIZE_MASK;
        this.i = ViewCompat.MEASURED_SIZE_MASK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexboxLayoutParams(FlexboxLayoutParams source) {
        super((ViewGroup.MarginLayoutParams) source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.a = 1;
        this.d = -1;
        this.e = -1.0f;
        this.f = -1;
        this.g = -1;
        this.h = ViewCompat.MEASURED_SIZE_MASK;
        this.i = ViewCompat.MEASURED_SIZE_MASK;
        this.a = source.a;
        this.b = source.b;
        this.c = source.c;
        this.d = source.d;
        this.e = source.e;
        this.f = source.f;
        this.g = source.g;
        this.h = source.h;
        this.i = source.i;
        this.j = source.j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexboxLayoutParams(Parcel inStream) {
        super(0, 0);
        Intrinsics.checkNotNullParameter(inStream, "inStream");
        this.a = 1;
        this.d = -1;
        this.e = -1.0f;
        this.f = -1;
        this.g = -1;
        this.h = ViewCompat.MEASURED_SIZE_MASK;
        this.i = ViewCompat.MEASURED_SIZE_MASK;
        this.a = inStream.readInt();
        this.b = inStream.readFloat();
        this.c = inStream.readFloat();
        this.d = inStream.readInt();
        this.e = inStream.readFloat();
        this.f = inStream.readInt();
        this.g = inStream.readInt();
        this.h = inStream.readInt();
        this.i = inStream.readInt();
        this.j = inStream.readByte() != 0;
        ((ViewGroup.MarginLayoutParams) this).bottomMargin = inStream.readInt();
        ((ViewGroup.MarginLayoutParams) this).leftMargin = inStream.readInt();
        ((ViewGroup.MarginLayoutParams) this).rightMargin = inStream.readInt();
        ((ViewGroup.MarginLayoutParams) this).topMargin = inStream.readInt();
        ((ViewGroup.MarginLayoutParams) this).height = inStream.readInt();
        ((ViewGroup.MarginLayoutParams) this).width = inStream.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeFloat(this.b);
        dest.writeFloat(this.c);
        dest.writeInt(this.d);
        dest.writeFloat(this.e);
        dest.writeInt(this.f);
        dest.writeInt(this.g);
        dest.writeInt(this.h);
        dest.writeInt(this.i);
        dest.writeByte(this.j ? (byte) 1 : (byte) 0);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }

    public FlexboxLayoutParams(int i, int i2) {
        super(new ViewGroup.LayoutParams(i, i2));
        this.a = 1;
        this.d = -1;
        this.e = -1.0f;
        this.f = -1;
        this.g = -1;
        this.h = ViewCompat.MEASURED_SIZE_MASK;
        this.i = ViewCompat.MEASURED_SIZE_MASK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexboxLayoutParams(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1;
        this.d = -1;
        this.e = -1.0f;
        this.f = -1;
        this.g = -1;
        this.h = ViewCompat.MEASURED_SIZE_MASK;
        this.i = ViewCompat.MEASURED_SIZE_MASK;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0407d7, R.attr.__res_0x7f0407f7, R.attr.__res_0x7f0407f8, R.attr.__res_0x7f0407f9, R.attr.__res_0x7f0407fa, R.attr.__res_0x7f0407fe, R.attr.__res_0x7f0407ff, R.attr.__res_0x7f040800, R.attr.__res_0x7f040801, R.attr.__res_0x7f040804, R.attr.__res_0x7f040813, R.attr.__res_0x7f040814});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getInt(9, 1);
        this.b = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        this.c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        this.d = typedArrayObtainStyledAttributes.getInt(0, -1);
        this.e = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, ViewCompat.MEASURED_SIZE_MASK);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, ViewCompat.MEASURED_SIZE_MASK);
        this.j = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
