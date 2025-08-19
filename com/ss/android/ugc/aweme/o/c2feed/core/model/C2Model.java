package com.ss.android.ugc.aweme.o.c2feed.core.model;

import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public interface C2Model {
    boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2);

    boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2);

    C2FeedPayloads changePayload(C2Model c2Model);

    public static final class DefaultImpls {
        public static C2FeedPayloads changePayload(C2Model c2Model, C2Model customUIState) {
            Intrinsics.checkNotNullParameter(customUIState, "customUIState");
            return null;
        }

        public static boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2, C2Model c2Model3) {
            return c2Model.areItemsTheSame(c2Model2, c2Model3);
        }
    }
}
