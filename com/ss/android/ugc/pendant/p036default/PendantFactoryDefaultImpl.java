package com.ss.android.ugc.pendant.p036default;

import X.C1129430fO6;
import X.InterfaceC1129490fOC;
import X.InterfaceC929120aB1;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.config.PendantState;
import java.util.Set;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantFactoryDefaultImpl implements IPendantFactory {
    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final IPendant LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final IVideoPendant LIZIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final InterfaceC929120aB1 LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final InterfaceC1129490fOC LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final void LJI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final Set<IPendant> LJFF() {
        return SetsKt__SetsKt.emptySet();
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final IPendant LIZLLL(C1129430fO6 pipelineConfig, String key) {
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        Intrinsics.checkNotNullParameter(key, "key");
        return new IPendant() { // from class: X.0fLF
            @Override // com.ss.android.ugc.pendant.IPendant
            public final void enableCountDownWhenHide(boolean z) {
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final String getCurFromPage() {
                return "";
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final String getCurShowScene() {
                return "";
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void mobPendantVisible(boolean z, String pageName, Activity activity) {
                Intrinsics.checkNotNullParameter(pageName, "pageName");
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void setPendantGray(boolean z) {
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void tryHideArrowAndShowPendant() {
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void tryHidePendantAndShowArrow() {
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void tryStartPendantCount() {
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void updateFromPage(String fromPage) {
                Intrinsics.checkNotNullParameter(fromPage, "fromPage");
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void updateShowScene(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void updateTotalCountByProp(long j, float f) {
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void release() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void startPendantCount() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void stopPendantCount() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void updateCoolDownTimeStamp(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void updateProgress(float f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void updateText(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void updateTotalCount(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void createView(ViewGroup rootView, Function2<? super ViewGroup, ? super View, Unit> function2) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void hidePendant(boolean z, boolean z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void showPendant(boolean z, boolean z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.pendant.IPendant
            public final void updatePendantState(PendantState state, boolean z) {
                Intrinsics.checkNotNullParameter(state, "state");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }
        };
    }
}
