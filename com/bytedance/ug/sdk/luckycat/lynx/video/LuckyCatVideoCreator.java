package com.bytedance.ug.sdk.luckycat.lynx.video;

import X.C1156620g5x;
import X.C1160410gC4;
import com.bytedance.ies.xelement.XElementConfigLite;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator;
import com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatVideoManager;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class LuckyCatVideoCreator implements ILuckyCatBehaviorCreator {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final String TAG = "LuckyCatVideoCreator";
    public final Lazy xElementConfigLite$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(216));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyCatVideoCreator.class), "xElementConfigLite", "getXElementConfigLite()Lcom/bytedance/ug/sdk/luckycat/lynx/video/LuckyCatInitializer;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final LuckyCatInitializer getXElementConfigLite() {
        Lazy lazy = this.xElementConfigLite$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (LuckyCatInitializer) lazy.getValue();
    }

    public final void lazyInit() {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config ");
        XElementConfigLite xElementConfigLite = getXElementConfigLite().LIZ;
        if (xElementConfigLite == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localConfig");
        }
        sb.append(xElementConfigLite);
        C1160410gC4.LIZ(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator
    public List<Behavior> create(C1156620g5x c1156620g5x) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Behavior[]{new Behavior() { // from class: X.0qYu
            {
                super("x-video-tiger");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                this.LIZ.lazyInit();
                C1160410gC4.LIZJ(this.LIZ.TAG, "LuckyCatVideoManager");
                return new LuckyCatVideoManager(lynxContext);
            }
        }, new Behavior() { // from class: X.0qYt
            {
                super("x-video-flower");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                this.LIZ.lazyInit();
                C1160410gC4.LIZJ(this.LIZ.TAG, "LuckyCatVideoManager");
                return new LuckyCatVideoManager(lynxContext);
            }
        }});
    }
}
