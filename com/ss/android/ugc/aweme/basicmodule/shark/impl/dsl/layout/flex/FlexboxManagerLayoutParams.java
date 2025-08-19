package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex;

import X.C1920710zyM;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxManagerLayoutParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FlexboxManagerLayoutParams extends RecyclerView.LayoutParams implements FlexItem {
    public static final C1920710zyM CREATOR = new Parcelable.Creator<FlexboxManagerLayoutParams>() { // from class: X.0zyM
        @Override // android.os.Parcelable.Creator
        public final FlexboxManagerLayoutParams[] newArray(int i) {
            return new FlexboxManagerLayoutParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FlexboxManagerLayoutParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FlexboxManagerLayoutParams(parcel);
        }
    };
    public float a;
    public float b;
    public int c;
    public float d;
    public int e;
    public int f;
    public final int g;
    public final int h;
    public final boolean i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getOrder() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int LJJJJLI() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final float LJLJI() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final float LJZ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int LLFII() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final boolean LLFZ() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final float LLIIIZ() {
        return this.b;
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
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMinHeight() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getMinWidth() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final int getWidth() {
        return ((ViewGroup.MarginLayoutParams) this).width;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void B(int i) {
        this.e = i;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void ax(float f) {
        this.a = f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void rU(float f) {
        this.b = f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void s6(float f) {
        this.d = f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void v(int i) {
        this.f = i;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem
    public final void zI(int i) {
        this.c = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexboxManagerLayoutParams(Parcel inStream) {
        boolean z;
        super(-2, -2);
        Intrinsics.checkNotNullParameter(inStream, "inStream");
        this.c = -1;
        this.d = -1.0f;
        this.g = ViewCompat.MEASURED_SIZE_MASK;
        this.h = ViewCompat.MEASURED_SIZE_MASK;
        this.a = inStream.readFloat();
        this.b = inStream.readFloat();
        this.c = inStream.readInt();
        this.d = inStream.readFloat();
        this.e = inStream.readInt();
        this.f = inStream.readInt();
        this.g = inStream.readInt();
        this.h = inStream.readInt();
        if (inStream.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        ((ViewGroup.MarginLayoutParams) this).bottomMargin = inStream.readInt();
        ((ViewGroup.MarginLayoutParams) this).leftMargin = inStream.readInt();
        ((ViewGroup.MarginLayoutParams) this).rightMargin = inStream.readInt();
        ((ViewGroup.MarginLayoutParams) this).topMargin = inStream.readInt();
        ((ViewGroup.MarginLayoutParams) this).height = inStream.readInt();
        ((ViewGroup.MarginLayoutParams) this).width = inStream.readInt();
    }

    public FlexboxManagerLayoutParams(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = -1;
        this.d = -1.0f;
        this.g = ViewCompat.MEASURED_SIZE_MASK;
        this.h = ViewCompat.MEASURED_SIZE_MASK;
    }

    public FlexboxManagerLayoutParams(int i, int i2) {
        super(i, i2);
        this.c = -1;
        this.d = -1.0f;
        this.g = ViewCompat.MEASURED_SIZE_MASK;
        this.h = ViewCompat.MEASURED_SIZE_MASK;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.a);
        dest.writeFloat(this.b);
        dest.writeInt(this.c);
        dest.writeFloat(this.d);
        dest.writeInt(this.e);
        dest.writeInt(this.f);
        dest.writeInt(this.g);
        dest.writeInt(this.h);
        dest.writeByte(this.i ? (byte) 1 : (byte) 0);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        dest.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }
}
