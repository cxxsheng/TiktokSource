package com.ss.android.ugc.aweme.im.service.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class ChooseMode {
    public final int LIZ;

    public static final class Button extends ChooseMode {
        public final String LIZIZ;

        public Button() {
            this("分享");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Button(String text) {
            super(0);
            Intrinsics.checkNotNullParameter(text, "text");
            this.LIZIZ = text;
        }
    }

    public ChooseMode(int i) {
        this.LIZ = i;
    }
}
