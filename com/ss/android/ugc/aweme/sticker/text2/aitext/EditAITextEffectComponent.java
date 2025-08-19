package com.ss.android.ugc.aweme.sticker.text2.aitext;

import X.C08VT;
import X.C0T35;
import X.C0T36;
import X.C0T3F;
import X.C1371370lgK;
import X.C1371380lgL;
import X.C1G59;
import X.C2317371Fga;
import X.C530450KkS;
import X.C680160QfL;
import X.C680170QfM;
import X.C738060SqX;
import X.C738720Srb;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC737220SpB;
import X.InterfaceC737250SpE;
import Y.AObjectS497S0100000_17;
import Y.AObjectS60S1100000_17;
import android.text.TextUtils;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.text2.aitext.EditAITextEffectComponent;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class EditAITextEffectComponent extends LogicComponent<InterfaceC737220SpB> implements InterfaceC737220SpB, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final List<AIEffectCaptionModel> b;
    public final C680160QfL c;
    public final String d;
    public final Map<String, TextStickerV2> e;
    public final Lazy f;
    public final C738720Srb g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC730710Seg s0() {
        return (InterfaceC730710Seg) this.c.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditAITextEffectComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditAITextEffectComponent.class, "readTextEffectApi", "getReadTextEffectApi()Lcom/ss/android/ugc/aweme/sticker/ReadTextEffectApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (!((Boolean) this.f.getValue()).booleanValue()) {
            return;
        }
        C0T35 c0t35LIZIZ = C0T35.LIZIZ();
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 226);
        c0t35LIZIZ.getClass();
        C0T36.LJIIIIZZ().getClass();
        if (C0T36.LJIIJ("inter-Bold.ttf") == null) {
            ThreadSafeLinkedHashMap threadSafeLinkedHashMap = C0T3F.LIZ;
            if (threadSafeLinkedHashMap.get("inter-Bold.ttf") == null) {
                if (!TextUtils.isEmpty("1136038")) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("1136038");
                    C1G59.LIZJ(C530450KkS.LIZIZ, "fetch Font via net");
                    C0T36.LJIIIIZZ().LJIJJLI(C2317371Fga.LIZ, arrayList, new AObjectS60S1100000_17(aLambdaS901S0100000_17, 12));
                    return;
                }
                return;
            }
            C1G59.LIZJ(C530450KkS.LIZIZ, "load Font directly");
            C1371370lgK.LJII((C1371380lgL) threadSafeLinkedHashMap.get("inter-Bold.ttf"), C0T3F.LIZIZ, new AObjectS497S0100000_17(aLambdaS901S0100000_17, 24));
            return;
        }
        aLambdaS901S0100000_17.invoke(Boolean.TRUE);
    }

    public static int t0(Double d) {
        if (d != null && !Intrinsics.areEqual(d, -1.0d)) {
            return (int) d.doubleValue();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Srb] */
    public EditAITextEffectComponent(ObjectContainer diContainer, List<AIEffectCaptionModel> aiEffectCaptionModelList) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(aiEffectCaptionModelList, "aiEffectCaptionModelList");
        this.a = diContainer;
        this.b = aiEffectCaptionModelList;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC737250SpE.class);
        this.d = "EditAITextEffectComponent";
        new C738060SqX();
        this.e = new LinkedHashMap();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 267));
        this.g = new C08VT() { // from class: X.0Srb
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
                InterfaceC734140SkD textStickerApi;
                ArrayList<AIEffectCaptionModel> arrayList;
                Pair pair = (Pair) obj;
                if (((LinkedHashMap) this.a.e).keySet().contains(((BaseSticker) pair.getFirst()).k) && ((Boolean) pair.getSecond()).booleanValue()) {
                    EditAITextEffectComponent editAITextEffectComponent = this.a;
                    TextStickerV2 textStickerV2 = (TextStickerV2) ((LinkedHashMap) editAITextEffectComponent.e).get(((BaseSticker) pair.getFirst()).k);
                    int iIndexOf = CollectionsKt___CollectionsKt.indexOf(((LinkedHashMap) this.a.e).keySet(), ((BaseSticker) pair.getFirst()).k);
                    if (textStickerV2 != null) {
                        textStickerV2.LLIILII().LIZIZ.clearTextStickerLabel();
                        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) editAITextEffectComponent.a.LJIILIIL(null, VideoPublishEditModel.class);
                        if (videoPublishEditModel != null && (arrayList = videoPublishEditModel.aiEffectCaptionModelList) != null && arrayList.size() > iIndexOf && iIndexOf != -1) {
                            arrayList.remove(iIndexOf);
                        }
                        InterfaceC730710Seg interfaceC730710SegS0 = editAITextEffectComponent.s0();
                        if (interfaceC730710SegS0 != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegS0.hf0()) != null && (textStickerApi = interfaceC737140Sp3Hf0.getTextStickerApi()) != null) {
                            textStickerApi.Bg(textStickerV2);
                        }
                    }
                }
            }
        };
    }
}
