package com.ss.android.ugc.aweme.feed.tag.template.view;

import X.C14FX;
import X.C14FZ;
import X.C1674160tYh;
import X.C1900080zR5;
import X.C20274414Ep;
import X.C20276014Ff;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.StaticLabelInfo;
import java.util.List;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes36.dex */
public final class TemplateTagViewFactory {
    public static final /* synthetic */ int LIZ = 0;

    public static TemplateTagView LIZ(C20274414Ep c20274414Ep, StaticLabelInfo staticLabelInfo) {
        boolean z;
        List<LabelContainer> list = staticLabelInfo.containers;
        boolean z2 = false;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1900080zR5.LIZJ("TemplateTagViewFactory", "produceTemplateStaticTag: containerDataList is null or empty");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("produceTemplateStaticTag: ");
        sb.append(staticLabelInfo);
        C1900080zR5.LIZ("TemplateTagViewFactory", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)), false);
        TemplateTagView templateTagView = new TemplateTagView(c20274414Ep.LIZ, null, 0);
        templateTagView.setOrientation(0);
        templateTagView.setGravity(16);
        templateTagView.a = staticLabelInfo;
        List listLIZIZ = C14FX.LIZIZ(c20274414Ep, staticLabelInfo);
        for (LabelContainer labelContainer : list) {
            Intrinsics.checkNotNull(labelContainer);
            if (!C20276014Ff.LIZLLL(labelContainer)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("produceTemplateStaticTag: verify data failed ");
                sb2.append(staticLabelInfo.containers);
                C1900080zR5.LIZJ("TemplateTagViewFactory", StringBuilderCache.release(sb2));
            } else {
                C1674160tYh.LIZ(templateTagView, labelContainer, new ALambdaS263S0300000_40(labelContainer, (LabelContainer) listLIZIZ, (List<? extends C14FZ>) templateTagView, (TemplateTagView) 13));
                z2 = true;
            }
        }
        if (!z2) {
            return null;
        }
        return templateTagView;
    }
}
