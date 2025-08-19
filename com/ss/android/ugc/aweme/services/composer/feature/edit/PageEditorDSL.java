package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.edit.basic.BasicEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.performance.editor.PerformanceEditor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PageEditorDSL extends PageEditor implements Slab {
    public static final Parcelable.Creator<PageEditorDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PageEditorDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageEditorDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PageEditorDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageEditorDSL[] newArray(int i) {
            return new PageEditorDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PageEditorDSL() {
        super(null, null, ComponentLoadMode.DECREASE, null, null, null, null);
    }

    public final BasicEditor basic(Function1<? super PageBasicEditorDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PageBasicEditorDSL pageBasicEditorDSL = new PageBasicEditorDSL();
        init.invoke(pageBasicEditorDSL);
        setBasic(pageBasicEditorDSL);
        return pageBasicEditorDSL;
    }

    public final FeatureEditor feature(Function1<? super PageEditorFeatureDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PageEditorFeatureDSL pageEditorFeatureDSL = new PageEditorFeatureDSL();
        init.invoke(pageEditorFeatureDSL);
        setFeature(pageEditorFeatureDSL);
        return pageEditorFeatureDSL;
    }

    public final PerformanceEditor performance(Function1<? super PagePerformanceEditorCompatDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PagePerformanceEditorCompatDSL pagePerformanceEditorCompatDSL = new PagePerformanceEditorCompatDSL();
        init.invoke(pagePerformanceEditorCompatDSL);
        setPerformance(pagePerformanceEditorCompatDSL);
        return pagePerformanceEditorCompatDSL;
    }
}
