package com.bytedance.android.shopping.feed.resourcecard.viewholder;

import X.C0D93;
import X.C0DCT;
import X.C0DE8;
import X.C0DHV;
import X.C0DIN;
import X.C0DIO;
import X.C0DIQ;
import X.C1066103zU;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.model.response.anchorv3.TopicItemInfo;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class ProductTopicVH extends JediSimpleViewHolder<C0DCT<C0DE8>> {
    public final ViewGroup a;
    public final Set<String> b;
    public final Lazy c;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void attachToWindow() {
        C0DHV c0dhvLJIIIIZZ;
        C0DIN c0dinLJIIIIZZ;
        List<TopicItemInfo> listLIZJ;
        super.attachToWindow();
        ArrayList arrayList = new ArrayList();
        C0DE8 c0de8 = (C0DE8) ((C0DCT) getItem()).LIZIZ;
        if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && (c0dinLJIIIIZZ = c0dhvLJIIIIZZ.LJIIIIZZ()) != null && (listLIZJ = c0dinLJIIIIZZ.LIZJ()) != null) {
            for (TopicItemInfo topicItemInfo : listLIZJ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(topicItemInfo.getId());
                sb.append(':');
                sb.append(topicItemInfo.getName());
                arrayList.add(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) next;
            if (i == 0) {
                sb2.append("{");
            }
            sb2.append(str);
            if (i == arrayList.size() - 1) {
                sb2.append("}");
            } else {
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i2;
        }
        if (!this.b.contains(sb2.toString())) {
            this.b.add(sb2.toString());
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context = this.a.getContext();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            feedProductEventTracker.getClass();
            C0DIQ c0diq = new C0DIQ();
            c0diq.a = string;
            C0D93.LIZJ(c0diq, context, null);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C0DCT<C0DE8> c0dct) {
        C0DHV c0dhvLJIIIIZZ;
        C0DIN c0dinLJIIIIZZ;
        List<TopicItemInfo> listLIZJ;
        C0DCT<C0DE8> item = c0dct;
        Intrinsics.checkNotNullParameter(item, "item");
        C0DE8 c0de8 = item.LIZIZ;
        if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && (c0dinLJIIIIZZ = c0dhvLJIIIIZZ.LJIIIIZZ()) != null && (listLIZJ = c0dinLJIIIIZZ.LIZJ()) != null) {
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.ProductTopicInfoView");
            C1066103zU c1066103zU = (C1066103zU) view;
            ArrayList<String> filterProductIds = ((ProductFeedViewModel) this.c.getValue()).C.LIZIZ;
            Set<String> watchList = this.b;
            AnchorV3Param anchorV3ParamAl1 = ((ProductFeedViewModel) this.c.getValue()).al1();
            c1066103zU.getClass();
            Intrinsics.checkNotNullParameter(filterProductIds, "filterProductIds");
            Intrinsics.checkNotNullParameter(watchList, "watchList");
            if (!listLIZJ.isEmpty()) {
                c1066103zU.setVisibility(0);
                C0DIO c0dio = new C0DIO(filterProductIds, anchorV3ParamAl1);
                c0dio.d = watchList;
                ((ArrayList) c0dio.c).addAll(listLIZJ);
                c0dio.notifyDataSetChanged();
                c1066103zU.a.setAdapter(c0dio);
                return;
            }
            c1066103zU.setVisibility(8);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ProductTopicVH(ViewGroup viewGroup, Set<String> watchList) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(watchList, "watchList");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new C1066103zU(context));
        this.a = viewGroup;
        this.b = watchList;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ProductFeedViewModel.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 27));
    }
}
