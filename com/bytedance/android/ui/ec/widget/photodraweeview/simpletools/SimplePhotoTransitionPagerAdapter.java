package com.bytedance.android.ui.ec.widget.photodraweeview.simpletools;

import X.C0DTZ;
import X.C343790DTa;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SimplePhotoTransitionPagerAdapter extends TransitionPagerAdapter<C0DTZ> {
    public static final C343790DTa Companion = new Object() { // from class: X.0DTa
    };
    public List<String> urls;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 1;
    }

    public final List<String> getUrls() {
        return this.urls;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.urls;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setUrls(List<String> list) {
        this.urls = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public C0DTZ onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C0DTZ(new TransitionPhotoDraweeView(context, null, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(C0DTZ holder, int i) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TransitionPhotoDraweeView transitionPhotoDraweeView = holder.a;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        List<String> list = this.urls;
        if (list != null) {
            str = list.get(i);
        } else {
            str = null;
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
        transitionPhotoDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }
}
