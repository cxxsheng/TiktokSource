package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import X.AbstractC1390720mBX;
import X.C1350050l7w;
import X.C1776660wE1;
import X.C2301031EvK;
import X.C2301161EvX;
import X.C2301191Eva;
import X.C707340Ri5;
import X.C707350Ri6;
import X.C707360Ri7;
import X.InterfaceC707370Ri8;
import android.R;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.panel.StickerIconOptiConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.CutBasePostprocessor;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.util.NoteTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFresco;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SlideSlipViewHolderV2 extends RecyclerView.ViewHolder {
    public final C2301191Eva a;
    public final InterfaceC707370Ri8 b;
    public final Function0<AbstractC1390720mBX> c;
    public final Lazy d;
    public final Lazy e;

    public final SimpleDraweeView h2() {
        return (SimpleDraweeView) this.d.getValue();
    }

    public final void i2(TemplateItem templateItem) {
        C1350050l7w c1350050l7wLIZ;
        String strLJI;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        if (templateItem != null && (c1350050l7wLIZ = templateItem.LIZ()) != null && ((strLJI = c1350050l7wLIZ.LJI()) != null || (strLJI = c1350050l7wLIZ.LJ()) != null || (strLJI = c1350050l7wLIZ.LIZLLL()) != null || (strLJI = c1350050l7wLIZ.LIZJ()) != null || (strLJI = c1350050l7wLIZ.LJFF()) != null || (strLJI = c1350050l7wLIZ.LIZIZ()) != null || (strLJI = c1350050l7wLIZ.LIZ()) != null)) {
            SimpleDraweeView simpleDraweeViewH2 = h2();
            Uri uri = Uri.parse(strLJI);
            CutBasePostprocessor cutBasePostprocessor = new CutBasePostprocessor();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
            C707350Ri6 c707350Ri6 = new C707350Ri6(this.b);
            C707360Ri7 c707360Ri7LIZ = C707340Ri5.LIZ();
            Function0<AbstractC1390720mBX> function0 = this.c;
            if (function0 != null && (abstractC1390720mBXInvoke = function0.invoke()) != null) {
                abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "template_item"));
            } else {
                abstractC1390720mBXInvoke = null;
            }
            AVFrescoHelper.bindImage(simpleDraweeViewH2, uri, -1, -1, cutBasePostprocessor, config, c707350Ri6, c707360Ri7LIZ, abstractC1390720mBXInvoke);
            return;
        }
        h2().setActualImageResource(R.color.transparent);
    }

    public final void j2(GenericTemplate genericTemplate) {
        String url;
        boolean z;
        CKGenericTemplateModel genericTemplateModel;
        HashMap<String, CKGenericTemplateCover> cover_map;
        CKGenericTemplateCover cKGenericTemplateCover;
        Postprocessor c1776660wE1;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        C2301161EvX c2301161EvX;
        Function0<Boolean> function0;
        C2301031EvK c2301031EvK;
        Function0<Boolean> function02;
        HashMap<String, CKGenericTemplateCover> cover_map2;
        CKGenericTemplateCover cKGenericTemplateCover2;
        if (genericTemplate != null) {
            CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel2 != null && (cover_map2 = genericTemplateModel2.getCover_map()) != null && (cKGenericTemplateCover2 = cover_map2.get("icon")) != null) {
                url = cKGenericTemplateCover2.getUrl();
            } else {
                url = null;
            }
            if (url == null || url.length() == 0 || (c2301161EvX = this.a.LIZLLL) == null || (function0 = c2301161EvX.LJ) == null || !function0.invoke().booleanValue() || ((c2301031EvK = this.a.LIZLLL.LJIILIIL) != null && (function02 = c2301031EvK.LIZ) != null && function02.invoke().booleanValue())) {
                z = false;
                if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (cover_map = genericTemplateModel.getCover_map()) != null && (cKGenericTemplateCover = cover_map.get("cover")) != null) {
                    url = cKGenericTemplateCover.getUrl();
                }
            } else {
                z = true;
            }
            if (url != null) {
                SimpleDraweeView simpleDraweeViewH2 = h2();
                Uri uri = Uri.parse(url);
                int i = (int) (-1.0f);
                if ((genericTemplate != null && GenericTemplateExtKt.isEffectTypeOfGenericTemplate(genericTemplate)) || z) {
                    c1776660wE1 = new CutBasePostprocessor();
                } else {
                    c1776660wE1 = new C1776660wE1();
                }
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
                C707350Ri6 c707350Ri6 = new C707350Ri6(this.b);
                C707360Ri7 c707360Ri7LIZ = C707340Ri5.LIZ();
                Function0<AbstractC1390720mBX> function03 = this.c;
                if (function03 != null && (abstractC1390720mBXInvoke = function03.invoke()) != null) {
                    abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "generic_template"));
                } else {
                    abstractC1390720mBXInvoke = null;
                }
                AVFrescoHelper.bindImage(simpleDraweeViewH2, uri, i, i, c1776660wE1, config, c707350Ri6, c707360Ri7LIZ, abstractC1390720mBXInvoke);
                return;
            }
        }
        h2().setActualImageResource(R.color.transparent);
    }

    public final void k2(Effect effect, boolean z) {
        StickerIconOptiConfig stickerIconOptiConfigInvoke;
        boolean z2;
        CutBasePostprocessor cutBasePostprocessor;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        AbstractC1390720mBX abstractC1390720mBXInvoke2;
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIconUrl().getUrlList());
        if (str != null) {
            Function0<StickerIconOptiConfig> function0 = this.a.LIZIZ.LJIJ;
            AbstractC1390720mBX abstractC1390720mBX = null;
            if (function0 != null) {
                stickerIconOptiConfigInvoke = function0.invoke();
            } else {
                stickerIconOptiConfigInvoke = null;
            }
            if (stickerIconOptiConfigInvoke != null && stickerIconOptiConfigInvoke.getEnable()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                SimpleDraweeView simpleDraweeViewH2 = h2();
                Intrinsics.checkNotNullExpressionValue(simpleDraweeViewH2, "<get-ivIcon>(...)");
                AVFresco.FrescoConfig frescoConfig = new AVFresco.FrescoConfig(simpleDraweeViewH2);
                frescoConfig.url(str);
                frescoConfig.requestListener(C707340Ri5.LIZ());
                frescoConfig.controllerListener(new C707350Ri6(this.b));
                if (!NoteTemplateExtKt.isNoteTemplate(effect) && z) {
                    frescoConfig.postprocessor(new CutBasePostprocessor());
                }
                if (stickerIconOptiConfigInvoke.LIZIZ()) {
                    frescoConfig.config(Bitmap.Config.RGB_565);
                } else {
                    frescoConfig.config(Bitmap.Config.ARGB_8888);
                }
                if (stickerIconOptiConfigInvoke.LIZ()) {
                    frescoConfig.autoPlay(true);
                }
                frescoConfig.LJIIIZ = this.a.LIZ.LJIILL;
                AVFresco aVFresco = AVFresco.INSTANCE;
                Function0<AbstractC1390720mBX> function02 = this.c;
                if (function02 != null && (abstractC1390720mBXInvoke2 = function02.invoke()) != null) {
                    abstractC1390720mBXInvoke2.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "effect_opt"));
                    abstractC1390720mBX = abstractC1390720mBXInvoke2;
                }
                aVFresco.getClass();
                AVFresco.LIZ(frescoConfig, abstractC1390720mBX);
                return;
            }
            SimpleDraweeView simpleDraweeViewH22 = h2();
            Uri uri = Uri.parse(str);
            boolean z3 = this.a.LIZ.LJIILL;
            if (z) {
                cutBasePostprocessor = new CutBasePostprocessor();
            } else {
                cutBasePostprocessor = null;
            }
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
            C707350Ri6 c707350Ri6 = new C707350Ri6(this.b);
            C707360Ri7 c707360Ri7LIZ = C707340Ri5.LIZ();
            Function0<AbstractC1390720mBX> function03 = this.c;
            if (function03 != null && (abstractC1390720mBXInvoke = function03.invoke()) != null) {
                abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "effect"));
            } else {
                abstractC1390720mBXInvoke = null;
            }
            AVFrescoHelper.bindImage(simpleDraweeViewH22, uri, -1, -1, z3, cutBasePostprocessor, config, c707350Ri6, c707360Ri7LIZ, abstractC1390720mBXInvoke);
            return;
        }
        h2().setActualImageResource(R.color.transparent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SlideSlipViewHolderV2(View itemView, C2301191Eva slideConfig, InterfaceC707370Ri8 interfaceC707370Ri8, Function0<? extends AbstractC1390720mBX> function0) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        this.a = slideConfig;
        this.b = interfaceC707370Ri8;
        this.c = function0;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(itemView, 298));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(itemView, 211));
    }
}
