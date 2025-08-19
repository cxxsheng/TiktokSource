package com.ss.android.ugc.aweme.sticker.mob;

import X.C0RQ2;
import X.C0T61;
import X.C700330RSi;
import X.C771660U8r;
import X.InterfaceC1826950xX8;
import android.os.Bundle;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class StickerTryMobHandler extends C0RQ2 {
    public final InterfaceC1826950xX8 b;
    public final Function1<Effect, String> c;
    public C700330RSi d;
    public final Lazy e;

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return true;
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.d = null;
    }

    public void LJIIIIZZ(EventMapBuilder param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public /* synthetic */ StickerTryMobHandler(InterfaceC1826950xX8 interfaceC1826950xX8) {
        this(interfaceC1826950xX8, AFLambdaS362S0000000_9.get$arr$(403));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StickerTryMobHandler(InterfaceC1826950xX8 baseMobParamsDelegate, Function1<? super Effect, String> getDiyType) {
        Intrinsics.checkNotNullParameter(baseMobParamsDelegate, "baseMobParamsDelegate");
        Intrinsics.checkNotNullParameter(getDiyType, "getDiyType");
        this.b = baseMobParamsDelegate;
        this.c = getDiyType;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(486));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi c700330RSi) {
        final boolean z;
        final String string;
        String string2;
        TemplateItem templateItem;
        Long lLIZJ;
        T template_id;
        CKGenericTemplateModel genericTemplateModel;
        Intrinsics.checkNotNullParameter(result, "result");
        final C700330RSi session = c700330RSi;
        Intrinsics.checkNotNullParameter(session, "session");
        if (Intrinsics.areEqual(session, this.d)) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = session.LIZ.getEffectId();
        T string3 = 0;
        string3 = 0;
        string3 = 0;
        if (GenericTemplateExtKt.isGenericTemplate(session.LIZ)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(session.LIZ);
            if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = 0;
            }
            objectRef.element = template_id;
        }
        Effect effect = session.LIZ;
        if (effect instanceof ImageEffect) {
            ImageEffect imageEffectLIZ = C771660U8r.LIZ(effect);
            if (imageEffectLIZ != null && (templateItem = imageEffectLIZ.getTemplateItem()) != null && (lLIZJ = templateItem.LIZJ()) != null) {
                string3 = lLIZJ.toString();
            }
            objectRef.element = string3;
        }
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence != null && charSequence.length() != 0) {
            Bundle bundle = session.LJ;
            if (bundle != null) {
                z = bundle.getBoolean("is_edit_panel", false);
            } else {
                z = false;
            }
            Bundle bundle2 = session.LJ;
            final String str = "";
            if (bundle2 == null || (string = bundle2.getString("prop_tab_name")) == null) {
                string = "";
            }
            Bundle bundle3 = session.LJ;
            if (bundle3 != null && (string2 = bundle3.getString("search_method")) != null) {
                str = string2;
            }
            final String strLJIJ = this.b.LJIJ(session);
            final Pair<String, String> pairLJJIIJ = this.b.LJJIIJ(session, strLJIJ);
            if (GenericTemplateExtKt.isTemplateTypeOfGeneric(session.LIZ)) {
                CreativeMonitorExperiment.LJII("mv_template_play", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.mob.StickerTryMobHandler$useSticker$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x01d7  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.app.event.EventMapBuilder r9) {
                        /*
                            Method dump skipped, instructions count: 744
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.mob.StickerTryMobHandler$useSticker$1.invoke(java.lang.Object):java.lang.Object");
                    }
                });
            } else {
                if (this.b.We()) {
                    return;
                }
                session = session;
                final boolean z2 = z;
                CreativeMonitorExperiment.LJFF("prop_try", C0T61.LIZLLL(this.b), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.mob.StickerTryMobHandler$useSticker$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:119:0x0286  */
                    /* JADX WARN: Removed duplicated region for block: B:131:0x02bf  */
                    /* JADX WARN: Removed duplicated region for block: B:143:0x02ec  */
                    /* JADX WARN: Removed duplicated region for block: B:145:0x02f8  */
                    /* JADX WARN: Removed duplicated region for block: B:149:0x0306  */
                    /* JADX WARN: Removed duplicated region for block: B:161:0x034f  */
                    /* JADX WARN: Removed duplicated region for block: B:170:0x036e  */
                    /* JADX WARN: Removed duplicated region for block: B:173:0x037b  */
                    /* JADX WARN: Removed duplicated region for block: B:181:0x03a1 A[LOOP:0: B:179:0x039b->B:181:0x03a1, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:182:0x03b3  */
                    /* JADX WARN: Removed duplicated region for block: B:183:0x03b5  */
                    /* JADX WARN: Removed duplicated region for block: B:185:0x03bb  */
                    /* JADX WARN: Type inference failed for: r1v51, types: [java.lang.Integer] */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.app.event.EventMapBuilder r15) {
                        /*
                            Method dump skipped, instructions count: 1133
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.mob.StickerTryMobHandler$useSticker$2.invoke(java.lang.Object):java.lang.Object");
                    }
                });
            }
            this.d = session;
        }
    }
}
