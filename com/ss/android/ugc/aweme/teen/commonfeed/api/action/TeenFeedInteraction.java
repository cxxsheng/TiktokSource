package com.ss.android.ugc.aweme.teen.commonfeed.api.action;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public abstract class TeenFeedInteraction {
    public /* synthetic */ TeenFeedInteraction(int i) {
        this();
    }

    /* loaded from: classes22.dex */
    public static final class ChangeSpeedPlay extends TeenFeedInteraction {
        public final String LIZ;
        public final String LIZIZ;
        public final Float LIZJ;
        public final String LIZLLL;

        public final String getAid() {
            return this.LIZIZ;
        }

        public final String getEnterFrom() {
            return this.LIZ;
        }

        public final Float getSpeed() {
            return this.LIZJ;
        }

        public ChangeSpeedPlay(String str, String str2, Float f, String str3) {
            super(0);
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = f;
            this.LIZLLL = str3;
        }
    }

    public static final class ClickSpeedPlayItem extends TeenFeedInteraction {
        public final Float LIZ;

        public final Float getSpeed() {
            return this.LIZ;
        }

        public ClickSpeedPlayItem(Float f) {
            super(0);
            this.LIZ = f;
        }
    }

    public static final class InitSpeedPlaySelectorView extends TeenFeedInteraction {
        public final View LIZ;

        public final View getSelectorRecyclerView() {
            return this.LIZ;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitSpeedPlaySelectorView(View selectorRecyclerView) {
            super(0);
            Intrinsics.checkNotNullParameter(selectorRecyclerView, "selectorRecyclerView");
            this.LIZ = selectorRecyclerView;
        }
    }

    public static final class OnChangeSpeedPlay extends TeenFeedInteraction {
        public final Float LIZ;

        public final Float getSpeed() {
            return this.LIZ;
        }

        public OnChangeSpeedPlay(String str, String str2, Float f) {
            super(0);
            this.LIZ = f;
        }
    }

    public static final class SwitchSpeedPlaySelector extends TeenFeedInteraction {
        public final boolean LIZ;

        public final boolean getShow() {
            return this.LIZ;
        }

        public SwitchSpeedPlaySelector(boolean z) {
            super(0);
            this.LIZ = z;
        }
    }

    public TeenFeedInteraction() {
    }
}
