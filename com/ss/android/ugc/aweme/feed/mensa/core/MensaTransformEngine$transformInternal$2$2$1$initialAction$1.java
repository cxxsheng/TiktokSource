package com.ss.android.ugc.aweme.feed.mensa.core;

import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPriority;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes40.dex */
public final class MensaTransformEngine$transformInternal$2$2$1$initialAction$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ MensaContext $context;
    public final /* synthetic */ ScrollMentionTextView $descView;
    public final /* synthetic */ MensaTransformParent $header;
    public final /* synthetic */ List<MensaTransformParent> $invokeLayoutTransforms;
    public final /* synthetic */ Set<MensaTransformPriority> $mainQueueTransforms;
    public final /* synthetic */ MensaParams $params;
    public final /* synthetic */ boolean $reRender;
    public final /* synthetic */ MensaTransformEngine $this_transformInvokeLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MensaTransformEngine$transformInternal$2$2$1$initialAction$1(MensaTransformEngine mensaTransformEngine, MensaContext mensaContext, ScrollMentionTextView scrollMentionTextView, MensaTransformParent mensaTransformParent, Aweme aweme, Set<MensaTransformPriority> set, List<MensaTransformParent> list, MensaParams mensaParams, boolean z) {
        super(0);
        this.$this_transformInvokeLayout = mensaTransformEngine;
        this.$context = mensaContext;
        this.$descView = scrollMentionTextView;
        this.$header = mensaTransformParent;
        this.$aweme = aweme;
        this.$mainQueueTransforms = set;
        this.$invokeLayoutTransforms = list;
        this.$params = mensaParams;
        this.$reRender = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b2  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine r0 = r9.$this_transformInvokeLayout
            com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r1 = r9.$context
            r0.getClass()
            java.lang.String r0 = "initialAction"
            boolean r0 = com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine.LIZ(r1, r0)
            if (r0 != 0) goto Lee
            com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine r0 = r9.$this_transformInvokeLayout
            com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r7 = r9.$context
            com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView r5 = r9.$descView
            r0.getClass()
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r1 = r7.getMParams()
            android.text.Layout r6 = r5.getLayout()
            if (r6 != 0) goto L34
            r2 = 6
            java.lang.String r0 = "onInitialLayout layout is null"
            X.C1241470iIo.LIZJ(r7, r2, r0)
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r7.getMParams()
            android.text.SpannableStringBuilder r2 = r0.LJI
            java.lang.String r0 = "onInitialLayout"
            android.text.Layout r6 = X.C19SI.LIZ(r7, r0, r5, r2)
        L34:
            int r2 = r6.getLineCount()
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r7.getMParams()
            kotlin.Lazy r0 = r0.LJJJJLL
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams$MaxLineParams r0 = (com.ss.android.ugc.aweme.feed.mensa.model.MensaParams.MaxLineParams) r0
            int r0 = r0.LIZ
            int r8 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
            r7.setDescLayout(r6)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onInitialLayout lineCount: "
            r2.append(r0)
            int r0 = r6.getLineCount()
            r2.append(r0)
            java.lang.String r0 = ", height: "
            r2.append(r0)
            int r0 = r6.getHeight()
            r2.append(r0)
            java.lang.String r0 = ", renderCounter: "
            r2.append(r0)
            int r0 = r7.getRenderCounter()
            r2.append(r0)
            java.lang.String r0 = " realLineCount "
            r2.append(r0)
            r2.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r4 = 0
            X.C1241470iIo.LIZIZ(r7, r0, r4)
            boolean r0 = r1.LJJLIIIJILLIZJL
            if (r0 == 0) goto Lb2
            int r3 = r1.LJIJI
            if (r3 != 0) goto L8f
            int r3 = r1.LJIJ
        L8f:
            r2 = 1
            if (r3 != r8) goto L93
            r4 = 1
        L93:
            r1.LJJLIIIJILLIZJL = r4
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onInitialLayout makeStableHeightReRender noUpdateHeightBySetLines: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", recordCollapseLineCount: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1241470iIo.LIZIZ(r7, r0, r2)
            if (r4 != 0) goto Lbb
        Lb2:
            com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView r0 = X.C19RT.LIZLLL(r7)
            if (r0 == 0) goto Lbb
            r0.setLines(r8)
        Lbb:
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r1 = r7.getMParams()
            int r0 = r6.getLineCount()
            r1.LJIJ = r0
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r2 = r7.getMParams()
            int r1 = r6.getHeight()
            int r0 = r5.getPaddingTop()
            int r1 = r1 + r0
            int r0 = r5.getPaddingBottom()
            int r1 = r1 + r0
            r2.LJIILJJIL = r1
            com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine r0 = r9.$this_transformInvokeLayout
            com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r1 = r9.$context
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r9.$aweme
            java.util.Set<com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPriority> r5 = r9.$mainQueueTransforms
            java.util.List<com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent> r6 = r9.$invokeLayoutTransforms
            com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView r2 = r9.$descView
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r7 = r9.$params
            boolean r8 = r9.$reRender
            com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent r3 = r9.$header
            com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine.LJIIIIZZ(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        Lee:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine$transformInternal$2$2$1$initialAction$1.invoke():java.lang.Object");
    }
}
