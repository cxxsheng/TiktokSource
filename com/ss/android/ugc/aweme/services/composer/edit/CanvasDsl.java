package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.creation.base.Segment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CanvasDsl extends CanvasCompat implements Slab {
    public static final Parcelable.Creator<CanvasDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<CanvasDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CanvasDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CanvasDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CanvasDsl[] newArray(int i) {
            return new CanvasDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.CanvasCompat, com.ss.ugc.aweme.canvas.Canvas, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final CanvasBackground background(Function1<? super CanvasBackground, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CanvasBackground canvasBackground = new CanvasBackground(null, null, null);
        init.invoke(canvasBackground);
        setBackground(canvasBackground);
        return canvasBackground;
    }

    public final GestureSupport gesture(Function1<? super GestureSupport, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        GestureSupport gestureSupport = new GestureSupport(true, true, true, true, 1, null, null);
        init.invoke(gestureSupport);
        setGestureSupport(gestureSupport);
        return gestureSupport;
    }

    public final InteractInfo interactInfo(Function1<? super InteractInfo, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InteractInfo interactInfo = new InteractInfo();
        init.invoke(interactInfo);
        setInteractInfo(interactInfo);
        return interactInfo;
    }

    public final Segment segment(Function1<? super Segment, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Segment segment = new Segment("", null, null);
        init.invoke(segment);
        getSegments().add(segment);
        return segment;
    }

    public final CanvasNewStyleConfig newStyleConfig(Function1<? super CanvasNewStyleConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CanvasNewStyleConfig canvasNewStyleConfig = new CanvasNewStyleConfig("", "", false, null, new CanvasNewStyleInputParam("", ""), 1.0f, 0.0f, 0, 0, UserPublishActiveness.INVALID_VALUE, 0, 0);
        init.invoke(canvasNewStyleConfig);
        setNewStyleConfig(canvasNewStyleConfig);
        return canvasNewStyleConfig;
    }
}
