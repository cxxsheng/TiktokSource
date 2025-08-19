package com.bytedance.android.shopping.mall.homepage.tools;

import X.C1570940qsD;
import X.C584210Moy;
import X.C588900MwX;
import X.C591920N3j;
import X.C592010N3s;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.opt.MallElementResourceLoader;
import com.bytedance.android.ec.hybrid.ui.ECMallBolderViewForLynx;
import com.bytedance.android.ec.hybrid.ui.ECMarqueeViewForLynx;
import com.bytedance.ies.xelement.audiott.LynxAudioTTView;
import com.bytedance.ies.xelement.audiott.transform.ResourceLoaderTTTransformer;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallBehaviorUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(343));

    public static List LIZ(C588900MwX param) {
        List<String> listLIZLLL;
        List<String> listLIZJ;
        C591920N3j c591920N3jLIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        ArrayList arrayList = new ArrayList();
        String schema = param.LIZIZ;
        Intrinsics.checkNotNullParameter(schema, "schema");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(CommonUtilKt.behaviorBySchema(schema));
        arrayList2.add(new C1570940qsD());
        arrayList2.add(new Behavior() { // from class: X.0N3k
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECMarqueeViewForLynx(context);
            }
        });
        arrayList2.add(new Behavior() { // from class: X.0N3l
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECMallBolderViewForLynx(context);
            }
        });
        arrayList.addAll(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Lazy lazy = LIZ;
        C584210Moy c584210Moy = (C584210Moy) lazy.getValue();
        if (c584210Moy != null && (listLIZJ = c584210Moy.LIZJ()) != null && listLIZJ.contains(param.LIZ) && (c591920N3jLIZIZ = CommonUtilKt.LIZIZ()) != null) {
            arrayList3.add(c591920N3jLIZIZ);
        }
        C584210Moy c584210Moy2 = (C584210Moy) lazy.getValue();
        if (c584210Moy2 != null && (listLIZLLL = c584210Moy2.LIZLLL()) != null && listLIZLLL.contains(param.LIZ)) {
            arrayList3.add(new Behavior() { // from class: X.0qGO
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    LynxAudioTTView lynxAudioTTView = new LynxAudioTTView(context);
                    lynxAudioTTView.setDataTransformer(new ResourceLoaderTTTransformer(context, new MallElementResourceLoader()));
                    return lynxAudioTTView;
                }
            });
        }
        arrayList.addAll(arrayList3);
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C592010N3s c592010N3s = C592010N3s.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inject xElement is ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, "_", null, null, 0, null, null, 62, null));
        sb.append(", pageName: ");
        sb.append(param.LIZ);
        sb.append(", card is ");
        sb.append(param.LIZIZ);
        ECMallLogUtil.LIZLLL(c592010N3s, StringBuilderCache.release(sb));
        return arrayList;
    }
}
