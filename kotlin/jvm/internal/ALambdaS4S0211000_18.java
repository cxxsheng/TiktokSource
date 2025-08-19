package kotlin.jvm.internal;

import X.C1879630yu6;
import X.C1G59;
import X.C424860GeX;
import X.C703520Rbv;
import X.C761940Tnx;
import X.InterfaceC760980TmP;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.infini.clipbuilder.DefaultClipComposerBuilderCreator;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS4S0211000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0211000_18 aLambdaS4S0211000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("frame_zip_duration", ((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).getImageUrlDuration());
        ((InfiniSlideSlipBottomStickerComponent) aLambdaS4S0211000_18.l1).getClass();
        creativeMobEvent.appendParam("materials_feature_duration", 0L);
        creativeMobEvent.appendParam("get_materials_feature", Boolean.valueOf(((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).getGetMaterialsFeature()));
        creativeMobEvent.appendParam("total_duration", System.currentTimeMillis() - ((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).getStartFetchTime());
        if (((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).getFetchDefaultEffect()) {
            str = "effect";
        } else {
            str = ((InfiniSlideSlipBottomStickerComponent) aLambdaS4S0211000_18.l1).y4;
        }
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str);
        creativeMobEvent.appendParam("is_default", Boolean.valueOf(((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).isFirstRequest()));
        creativeMobEvent.appendParam("success", aLambdaS4S0211000_18.z2 ? 1 : 0);
        creativeMobEvent.appendParam("count", aLambdaS4S0211000_18.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0211000_18 aLambdaS4S0211000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("frame_zip_duration", ((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).getImageUrlDuration());
        creativeMobEvent.appendParam("get_materials_feature", Boolean.valueOf(((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).getGetMaterialsFeature()));
        creativeMobEvent.appendParam("total_duration", System.currentTimeMillis() - ((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).getStartFetchTime());
        if (((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).getFetchDefaultEffect()) {
            str = "effect";
        } else {
            str = ((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).LJIIJ;
            if (str == null) {
                str = (String) ((InfiniSlideGenericTemplateComponent) aLambdaS4S0211000_18.l1).p2.getValue();
            }
        }
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str);
        creativeMobEvent.appendParam("is_default", Boolean.valueOf(((GenericTemplateFetcherRequest) aLambdaS4S0211000_18.l0).isFirstRequest()));
        creativeMobEvent.appendParam("success", aLambdaS4S0211000_18.z2 ? 1 : 0);
        creativeMobEvent.appendParam("count", aLambdaS4S0211000_18.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0211000_18 aLambdaS4S0211000_18, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        List list = (List) aLambdaS4S0211000_18.l1;
        boolean z = aLambdaS4S0211000_18.z2;
        C424860GeX c424860GeX = (C424860GeX) aLambdaS4S0211000_18.l0;
        int i = aLambdaS4S0211000_18.i3;
        int i2 = 0;
        for (Object obj2 : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C703520Rbv c703520Rbv = new C703520Rbv(i2, (C1879630yu6) obj2, z, list.size(), false, false, c424860GeX, Integer.valueOf(i), null);
            InterfaceC760980TmP interfaceC760980TmPLIZ = DefaultClipComposerBuilderCreator.LIZ(c703520Rbv);
            C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("context:");
            sb.append(c703520Rbv);
            sb.append(" builder:");
            sb.append(interfaceC760980TmPLIZ.getID());
            C1G59.LJIILIIL(c761940Tnx, StringBuilderCache.release(sb));
            Iterator<T> it = interfaceC760980TmPLIZ.LIZ(c703520Rbv).iterator();
            while (it.hasNext()) {
                pack.addClip((ClipComposer) it.next());
            }
            i2 = i3;
        }
        pack.setType(InfiniPackMode.MULTI);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0211000_18(GenericTemplateFetcherRequest genericTemplateFetcherRequest, InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, boolean z, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = genericTemplateFetcherRequest;
        this.l1 = infiniSlideSlipBottomStickerComponent;
        this.z2 = z;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0211000_18(GenericTemplateFetcherRequest genericTemplateFetcherRequest, InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent, boolean z, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = genericTemplateFetcherRequest;
        this.l1 = infiniSlideGenericTemplateComponent;
        this.z2 = z;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0211000_18(List list, List<? extends C1879630yu6> list2, boolean z, C424860GeX c424860GeX, int i) {
        super(1);
        this.$t = i;
        this.l1 = list;
        this.z2 = list2;
        this.l0 = z;
        this.i3 = c424860GeX;
    }
}
