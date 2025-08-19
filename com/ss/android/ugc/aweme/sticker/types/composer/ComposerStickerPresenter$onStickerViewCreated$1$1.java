package com.ss.android.ugc.aweme.sticker.types.composer;

import X.C1828700xZx;
import X.InterfaceC1762070vqU;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.sticker.types.composer.ComposerStickerPresenter;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.ComposerNode;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes31.dex */
public /* synthetic */ class ComposerStickerPresenter$onStickerViewCreated$1$1 extends FunctionReferenceImpl implements Function1<ComposerNode, Unit> {
    public ComposerStickerPresenter$onStickerViewCreated$1$1(Object obj) {
        super(1, obj, ComposerStickerPresenter.class, "doOnClick", "doOnClick(Lcom/ss/android/ugc/effectmanager/effect/model/ComposerNode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ComposerNode composerNode) {
        invoke2(composerNode);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final ComposerNode p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        final ComposerStickerPresenter composerStickerPresenter = (ComposerStickerPresenter) this.receiver;
        if (composerStickerPresenter.i.contains(p0)) {
            composerStickerPresenter.i.remove(p0);
            InterfaceC1762070vqU interfaceC1762070vqU = composerStickerPresenter.f;
            C1828700xZx c1828700xZx = composerStickerPresenter.i;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(c1828700xZx, 10));
            Iterator<ComposerNode> it = c1828700xZx.iterator();
            while (it.hasNext()) {
                ComposerNode next = it.next();
                String unzipPath = next.effect.getUnzipPath();
                Intrinsics.checkNotNull(unzipPath);
                String extra = next.effect.getExtra();
                if (extra == null) {
                    extra = "";
                }
                arrayList.add(new ComposerInfo(unzipPath, extra, null, null, 12));
            }
            interfaceC1762070vqU.setNodesByType(arrayList, 20000);
            return;
        }
        if (StringsKt__StringsJVMKt.equals(p0.UI_name, "clear", true)) {
            composerStickerPresenter.clear();
            composerStickerPresenter.f.LJJL();
        } else {
            composerStickerPresenter.e.fetchEffect(p0.effect, new IFetchEffectListener() { // from class: X.0xZv
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    InterfaceC1827660xYH value;
                    Effect effect2 = effect;
                    composerStickerPresenter.i.add(p0);
                    ComposerStickerPresenter composerStickerPresenter2 = composerStickerPresenter;
                    InterfaceC1762070vqU interfaceC1762070vqU2 = composerStickerPresenter2.f;
                    C1828700xZx c1828700xZx2 = composerStickerPresenter2.i;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(c1828700xZx2, 10));
                    Iterator<ComposerNode> it2 = c1828700xZx2.iterator();
                    while (it2.hasNext()) {
                        ComposerNode next2 = it2.next();
                        String unzipPath2 = next2.effect.getUnzipPath();
                        Intrinsics.checkNotNull(unzipPath2);
                        String extra2 = next2.effect.getExtra();
                        if (extra2 == null) {
                            extra2 = "";
                        }
                        arrayList2.add(new ComposerInfo(unzipPath2, extra2, null, null, 12));
                    }
                    interfaceC1762070vqU2.setNodesByType(arrayList2, 20000);
                    InterfaceC1773750w9K interfaceC1773750w9KBeginComposerTransition = composerStickerPresenter.f.beginComposerTransition();
                    Intrinsics.checkNotNull(effect2);
                    String unzipPath3 = effect2.getUnzipPath();
                    Intrinsics.checkNotNull(unzipPath3);
                    String tag_name = p0.tag_name;
                    Intrinsics.checkNotNullExpressionValue(tag_name, "tag_name");
                    ComposerStickerPresenter composerStickerPresenter3 = composerStickerPresenter;
                    float f = p0.default_value;
                    composerStickerPresenter3.getClass();
                    interfaceC1773750w9KBeginComposerTransition.LIZ(unzipPath3, f / 100.0f, tag_name).commit();
                    Lazy<? extends InterfaceC1827660xYH> lazy = composerStickerPresenter.k;
                    if (lazy != null && (value = lazy.getValue()) != null) {
                        ComposerNode composerNode = p0;
                        ComposerStickerPresenter composerStickerPresenter4 = composerStickerPresenter;
                        composerStickerPresenter4.getClass();
                        value.LIZ(composerNode, new ALambdaS509S0200000_36(composerStickerPresenter4, composerNode, 89));
                    }
                }
            });
        }
    }
}
