package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbar;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbarUIConfig;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FeatureCameraToolbarDSL extends FeatureCameraToolbar implements Slab {
    public static final Parcelable.Creator<FeatureCameraToolbarDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeatureCameraToolbarDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraToolbarDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureCameraToolbarDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraToolbarDSL[] newArray(int i) {
            return new FeatureCameraToolbarDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbar, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbar, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeatureCameraToolbarDSL() {
        super(null, null, null, null, null, null, null, new ArrayList(), new ArrayList());
    }

    public final FeatureCameraToolbarUIConfig configUI(Function1<? super ToolbarConfigUIDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ToolbarConfigUIDSL toolbarConfigUIDSL = new ToolbarConfigUIDSL();
        init.invoke(toolbarConfigUIDSL);
        getConfigUI().add(toolbarConfigUIDSL);
        return toolbarConfigUIDSL;
    }

    public final ToolbarPrompt prompt(Function1<? super ToolbarPromptDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ToolbarPromptDSL toolbarPromptDSL = new ToolbarPromptDSL();
        init.invoke(toolbarPromptDSL);
        getPrompts().add(toolbarPromptDSL);
        return toolbarPromptDSL;
    }
}
