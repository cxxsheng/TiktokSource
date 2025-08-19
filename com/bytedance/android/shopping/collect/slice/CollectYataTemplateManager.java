package com.bytedance.android.shopping.collect.slice;

import X.C357350Dsw;
import X.C357360Dsx;
import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectYataTemplateManager {
    public static C357350Dsw LIZ;
    public static C357350Dsw LIZIZ;
    public static final C357360Dsx LIZJ = new C357360Dsx(AFLambdaS303S0000000_7.get$arr$(358), AFLambdaS303S0000000_7.get$arr$(359), AFLambdaS359S0000000_7.get$arr$(159), AFLambdaS359S0000000_7.get$arr$(BalanceExecutionNormalLow.ID));
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);

    public static void LIZ() {
        if (!LIZLLL.compareAndSet(false, true)) {
            return;
        }
        SliceRender.INSTANCE.registerCustomElement("ECCollectSlideContainer", AFLambdaS359S0000000_7.get$arr$(161));
        SliceRender.LIZLLL("yata_collects", CollectionsKt__CollectionsKt.listOf((Object[]) new BaseSlcPoolCreator[]{new BaseSlcPoolCreator() { // from class: X.0Dsm
            @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final boolean canPreCreate() {
                return true;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final String getElementType() {
                return "View";
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final float threshold() {
                return 0.2f;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final int poolSize() {
                int i = C357330Dsu.LIZ;
                return ECSettingKeys.getEC_COLLECT_PAGE_CONFIG().LIZJ();
            }
        }, new BaseSlcPoolCreator() { // from class: X.0Dso
            @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final boolean canPreCreate() {
                return true;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final String getElementType() {
                return "Image";
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final float threshold() {
                return 0.2f;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final int poolSize() {
                int i = C357330Dsu.LIZ;
                return ECSettingKeys.getEC_COLLECT_PAGE_CONFIG().LIZIZ();
            }
        }, new BaseSlcPoolCreator() { // from class: X.0CTQ
            @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final boolean canPreCreate() {
                return true;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final String getElementType() {
                return "Text";
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
            public final float threshold() {
                return 0.2f;
            }
        }}));
    }

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "yata_collects", "ecom_collect_card_template", C599240NVn.LIZIZ(context), AFLambdaS303S0000000_7.get$arr$(360), null, 16, null);
    }
}
