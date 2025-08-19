package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base;

import X.C874120YAt;
import X.InterfaceC887510Yl0;
import android.view.View;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public abstract class BaseAiWrapContentCard<T> extends AbstractCachalotCard<T> {
    public int e;
    public final boolean f;
    public final Lazy g;
    public final Lazy h;

    public abstract View LJJLIIIJJIZ();

    public boolean LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return (View) this.h.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAiWrapContentCard(CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21((BaseAiWrapContentCard) this, context, (CachalotContext) 69));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(context, (CachalotContext) this, 70));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onBindData(T t2, JSONObject jSONObject) {
        TextView textView;
        String cardType;
        String str;
        this.e++;
        if (SearchTool.LJIIJJI() && LJJLIIIJLLLLLLLZ() && (textView = (TextView) this.g.getValue()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
            sb.append(' ');
            RenderCombinedType renderCombinedType = getRenderCombinedType();
            if (renderCombinedType != null) {
                cardType = renderCombinedType.getCardType();
            } else {
                cardType = null;
            }
            sb.append(cardType);
            sb.append(" [");
            if (this.e > 1) {
                str = "reuse";
            } else {
                str = "newCard";
            }
            sb.append(str);
            sb.append(']');
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.ItemEffectiveExposureListener
    public final void onEffectiveShowByHeight(float f, int i) {
        super.onEffectiveShowByHeight(f, i);
        C874120YAt c874120YAt = (C874120YAt) getContext().LIZLLL(C874120YAt.class);
        if (c874120YAt != null) {
            List<IModule> listLIZIZ = c874120YAt.LIZIZ();
            ArrayList arrayList = new ArrayList();
            for (T t2 : listLIZIZ) {
                if (t2 instanceof InterfaceC887510Yl0) {
                    arrayList.add(t2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC887510Yl0 interfaceC887510Yl0 = (InterfaceC887510Yl0) it.next();
                getBindPosition();
                interfaceC887510Yl0.LIZ();
            }
        }
    }
}
