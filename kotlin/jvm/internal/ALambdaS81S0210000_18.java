package kotlin.jvm.internal;

import X.AbstractC2401761ItP;
import X.C2306291F9c;
import X.C750150TNy;
import X.C760580Tll;
import X.InterfaceC761440Tn9;
import X.InterfaceC771110U6o;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIEditConflictExtra;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishFailBannerView;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideEffectComponent;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS81S0210000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS81S0210000_18 aLambdaS81S0210000_18) {
        ((InfiniWindowsPreviewComponent) aLambdaS81S0210000_18.l1).U.setValue(TuplesKt.to((AbstractC2401761ItP) aLambdaS81S0210000_18.l0, Boolean.valueOf(aLambdaS81S0210000_18.z2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS81S0210000_18 aLambdaS81S0210000_18) {
        ((InfiniWindowsPreviewComponent) aLambdaS81S0210000_18.l1).V.setValue(TuplesKt.to((AbstractC2401761ItP) aLambdaS81S0210000_18.l0, Boolean.valueOf(aLambdaS81S0210000_18.z2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS81S0210000_18 aLambdaS81S0210000_18) {
        boolean z;
        if (((!((VideoPublishEditModel) aLambdaS81S0210000_18.l1).getEditImportModel().getFromCut() && ((VideoPublishEditModel) aLambdaS81S0210000_18.l1).isMultiVideoEdit()) || ((VideoPublishEditModel) aLambdaS81S0210000_18.l1).isKtvMode()) && !aLambdaS81S0210000_18.z2 && !AwemeDraftExtension.LJIILL((AwemeDraft) aLambdaS81S0210000_18.l0)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS81S0210000_18 aLambdaS81S0210000_18) {
        C750150TNy c750150TNyLJJJJI;
        if (aLambdaS81S0210000_18.z2 && (((c750150TNyLJJJJI = ((AwemeDraft) aLambdaS81S0210000_18.l0).LJJJJI()) != null && c750150TNyLJJJJI.LJJLIIIIJ()) || ((Number) AwemeDraftExtension.LJFF(6, (AwemeDraft) aLambdaS81S0210000_18.l0).getFirst()).intValue() == 0)) {
            ((PublishFailBannerView) aLambdaS81S0210000_18.l1).LJIIJ.setVisibility(0);
        } else {
            ((PublishFailBannerView) aLambdaS81S0210000_18.l1).LJIIJ.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS81S0210000_18 r1) {
        /*
            java.lang.Object r0 = r1.l0
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r0
            boolean r0 = r0.LLJJIJIIJIL()
            if (r0 == 0) goto L40
            java.lang.Object r0 = r1.l0
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r0
            boolean r0 = com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LJIILLIIL(r0)
            if (r0 != 0) goto L18
            boolean r0 = r1.z2
            if (r0 == 0) goto L40
        L18:
            java.lang.Object r0 = r1.l1
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r0
            X.0TNy r0 = r0.LJJJJI()
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData r0 = r0.LJIILIIL()
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra r0 = r0.getExtra()
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.getCustomLayout()
        L32:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L40
            r0 = 1
        L39:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L3e:
            r0 = 0
            goto L32
        L40:
            r0 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS81S0210000_18.invoke$2(kotlin.jvm.internal.ALambdaS81S0210000_18):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS81S0210000_18 aLambdaS81S0210000_18) {
        if (GenericTemplateExtKt.isGenericTemplate(C2306291F9c.LIZ((SlipEffect) aLambdaS81S0210000_18.l0))) {
            InterfaceC771110U6o interfaceC771110U6oN0 = ((InfiniSlideEffectComponent) aLambdaS81S0210000_18.l1).N0();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((InfiniSlideEffectComponent) aLambdaS81S0210000_18.l1).g2);
            sb.append(" applyEffect");
            interfaceC771110U6oN0.hI(StringBuilderCache.release(sb), false);
        } else {
            InterfaceC771110U6o interfaceC771110U6oN02 = ((InfiniSlideEffectComponent) aLambdaS81S0210000_18.l1).N0();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((InfiniSlideEffectComponent) aLambdaS81S0210000_18.l1).g2);
            sb2.append(" applyEffect");
            interfaceC771110U6oN02.hI(StringBuilderCache.release(sb2), true);
            if (C760580Tll.LJII(((InfiniSlideEffectComponent) aLambdaS81S0210000_18.l1).x0().r5()) || C760580Tll.LJ(((InfiniSlideEffectComponent) aLambdaS81S0210000_18.l1).x0().r5())) {
                ((InfiniSlideEffectComponent) aLambdaS81S0210000_18.l1).N0().J00();
            }
        }
        InfiniSlideEffectComponent infiniSlideEffectComponent = (InfiniSlideEffectComponent) aLambdaS81S0210000_18.l1;
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) infiniSlideEffectComponent.d.getValue(infiniSlideEffectComponent, BaseSlideLogicComponent.f13307t[2]);
        if (interfaceC761440Tn9 != null) {
            interfaceC761440Tn9.VU0(!aLambdaS81S0210000_18.z2, ((InfiniSlideEffectComponent) aLambdaS81S0210000_18.l1).x0().r5(), new InfiniAIEditConflictData(InfiniAIEditConflictType.TEMPLATE, new AIEditConflictExtra("特效")));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0210000_18(AwemeDraft awemeDraft, boolean z, AwemeDraft awemeDraft2, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeDraft;
        this.z2 = z;
        this.l1 = awemeDraft2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0210000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, AbstractC2401761ItP abstractC2401761ItP, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniWindowsPreviewComponent;
        this.l0 = abstractC2401761ItP;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0210000_18(SlipEffect slipEffect, InfiniSlideEffectComponent infiniSlideEffectComponent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = slipEffect;
        this.l1 = infiniSlideEffectComponent;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0210000_18(VideoPublishEditModel videoPublishEditModel, boolean z, AwemeDraft awemeDraft, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.z2 = z;
        this.l0 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0210000_18(boolean z, AwemeDraft awemeDraft, PublishFailBannerView publishFailBannerView, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = awemeDraft;
        this.l1 = publishFailBannerView;
    }
}
