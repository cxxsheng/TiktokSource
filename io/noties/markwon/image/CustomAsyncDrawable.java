package io.noties.markwon.image;

import android.graphics.drawable.Drawable;
import com.larus.business.markdown.api.model.ImageSpanStatus;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CustomAsyncDrawable extends AsyncDrawable {
    public final void setImageStatus(ImageSpanStatus imageSpanStatus) {
        Intrinsics.checkNotNullParameter(imageSpanStatus, "<set-?>");
    }

    @Override // io.noties.markwon.image.AsyncDrawable
    public final void setPlaceholderResult(Drawable placeholder) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        super.setPlaceholderResult(placeholder);
        this.waitingForDimensions = true;
    }
}
