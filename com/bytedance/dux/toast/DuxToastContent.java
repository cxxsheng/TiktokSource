package com.bytedance.dux.toast;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class DuxToastContent {
    public /* synthetic */ DuxToastContent(int i) {
        this();
    }

    public static final class DuxToastCustomContent extends DuxToastContent {
        public final View LIZ;

        public final View getView() {
            return this.LIZ;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DuxToastCustomContent(View view) {
            super(0);
            Intrinsics.checkNotNullParameter(view, "view");
            this.LIZ = view;
        }
    }

    public DuxToastContent() {
    }

    public static final class DuxToastTextContent extends DuxToastContent {
        public final String LIZ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DuxToastTextContent(String text) {
            super(0);
            Intrinsics.checkNotNullParameter(text, "text");
            this.LIZ = text;
        }
    }

    public static final class DuxToastTextAndLeftImageContent extends DuxToastContent {
        public final String LIZ;
        public final Drawable LIZIZ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DuxToastTextAndLeftImageContent(String text, Drawable leftDrawable) {
            super(0);
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(leftDrawable, "leftDrawable");
            this.LIZ = text;
            this.LIZIZ = leftDrawable;
        }
    }

    public static final class DuxToastTextAndTopImageContent extends DuxToastContent {
        public final String LIZ;
        public final Drawable LIZIZ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DuxToastTextAndTopImageContent(String text, Drawable topDrawable) {
            super(0);
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(topDrawable, "topDrawable");
            this.LIZ = text;
            this.LIZIZ = topDrawable;
        }
    }

    public static final class DuxToastTextAndTopLeftImageContent extends DuxToastContent {
        public final String LIZ;
        public final Drawable LIZIZ;
        public final Drawable LIZJ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DuxToastTextAndTopLeftImageContent(String text, Drawable leftDrawable, Drawable topDrawable) {
            super(0);
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(leftDrawable, "leftDrawable");
            Intrinsics.checkNotNullParameter(topDrawable, "topDrawable");
            this.LIZ = text;
            this.LIZIZ = leftDrawable;
            this.LIZJ = topDrawable;
        }
    }
}
