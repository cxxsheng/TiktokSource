package com.bytedance.ug.sdk.luckycat.lynx.behavior;

import X.C1156620g5x;
import X.C1160410gC4;
import X.C1547290qG4;
import X.C818870Vxa;
import android.text.TextUtils;
import com.bytedance.ies.xelement.LynxAudio;
import com.bytedance.ies.xelement.LynxBounceView;
import com.bytedance.ies.xelement.LynxImpressionView;
import com.bytedance.ies.xelement.LynxScrollView;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo;
import com.bytedance.ies.xelement.banner.LynxSwiperItemView;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.ies.xelement.input.LynxInputView;
import com.bytedance.ies.xelement.overlay.LynxOverlayViewProxy;
import com.bytedance.ies.xelement.text.inlineimage.LynxInlineImageShadowNode;
import com.bytedance.ies.xelement.text.inlinetext.LynxInlineTextShadowNode;
import com.bytedance.ies.xelement.text.inlinetruncation.LynxInlineTruncationShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextUI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatCommonResourceLoader;
import com.lynx.component.svg.UISvg;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.ui.image.LynxImage;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LuckyCatCommonBehaviorCreator implements ILuckyCatBehaviorCreator {
    public static final C1547290qG4 Companion = new Object() { // from class: X.0qG4
    };

    @Override // com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator
    public List<Behavior> create(C1156620g5x c1156620g5x) {
        return getLynxBehavior(c1156620g5x);
    }

    private final List<Behavior> getLynxBehavior(final C1156620g5x c1156620g5x) {
        String str;
        List<Behavior> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0qGB
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxVideoManagerLite(lynxContext);
            }
        }, new Behavior() { // from class: X.0qGg
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxAlphaVideo(lynxContext, "x-alpha_audio");
            }
        }, new Behavior() { // from class: X.0qDy
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxAudio(lynxContext);
            }
        }, new Behavior() { // from class: X.0qE9
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxScrollView(lynxContext);
            }
        }, new Behavior() { // from class: X.0qGH
            {
                super("lottie-view");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                LynxBytedLottieView lynxBytedLottieView = new LynxBytedLottieView(lynxContext, "");
                lynxBytedLottieView.setResourceLoader(new LuckyCatCommonResourceLoader(c1156620g5x.LIZJ));
                return lynxBytedLottieView;
            }
        }, new Behavior() { // from class: X.0qG5
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxImpressionView(lynxContext);
            }
        }, new Behavior() { // from class: X.0qG8
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxBounceView(lynxContext);
            }
        }, new Behavior() { // from class: X.0qEF
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxOverlayViewProxy(lynxContext);
            }
        }, new Behavior() { // from class: X.1EhD
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxTextShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxTextUI(lynxContext);
            }
        }, new Behavior() { // from class: X.1EhK
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineTextShadowNode();
            }
        }, new Behavior() { // from class: X.0qZk
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineImageShadowNode();
            }
        }, new Behavior() { // from class: X.1EhL
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineTruncationShadowNode();
            }
        }, new Behavior() { // from class: X.0qIb
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxInputView(lynxContext);
            }
        }, new Behavior() { // from class: X.0qG2
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxSwiperView(lynxContext);
            }
        }, new Behavior() { // from class: X.0qG3
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UISvg(lynxContext);
            }
        }, new Behavior() { // from class: X.0qG1
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxSwiperItemView(lynxContext);
            }
        });
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        List<String> useHostXElements = luckyCatConfigManager.getUseHostXElements();
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "enable_use_host_xelement");
        if (!(objLJIIJ instanceof Boolean) || ((Boolean) objLJIIJ).booleanValue()) {
            if (c1156620g5x != null) {
                str = c1156620g5x.LIZJ;
            } else {
                str = null;
            }
            if (TextUtils.equals(str, "BDUG_BID") && useHostXElements != null && !useHostXElements.isEmpty()) {
                Iterator<Behavior> it = listMutableListOf.iterator();
                while (it.hasNext()) {
                    Behavior next = it.next();
                    if (useHostXElements.contains(next.getName())) {
                        it.remove();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("remove xlement: ");
                        sb.append(next.getName());
                        C1160410gC4.LIZJ("LuckyCatCommonBehaviorCreator", StringBuilderCache.release(sb));
                    }
                }
            }
        }
        List<Behavior> listCreate = LynxImage.imageBehaviorBundle().create();
        Intrinsics.checkExpressionValueIsNotNull(listCreate, "LynxImage.imageBehaviorBundle().create()");
        listMutableListOf.addAll(listCreate);
        return listMutableListOf;
    }
}
