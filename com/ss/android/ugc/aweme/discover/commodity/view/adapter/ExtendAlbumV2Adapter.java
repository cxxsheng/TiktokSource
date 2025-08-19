package com.ss.android.ugc.aweme.discover.commodity.view.adapter;

import X.C1197950hAc;
import X.C1220360hkl;
import X.C1220370hkm;
import X.C679050QdY;
import X.InterfaceC1220280hkd;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS76S0201000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ExtendAlbumV2Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final float f;
    public static final float g;
    public static final float h;
    public final Context a;
    public final List<MediaModel> b;
    public InterfaceC1220280hkd c;
    public View.OnClickListener d;
    public final C679050QdY e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size() + 1;
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        float fDip2Px = UIUtils.dip2Px(appContextManager.getApplicationContext(), 12.0f);
        f = UIUtils.dip2Px(appContextManager.getApplicationContext(), 20.0f);
        float fDip2Px2 = UIUtils.dip2Px(appContextManager.getApplicationContext(), 8.0f);
        g = fDip2Px2;
        h = (UIUtils.getScreenWidth(appContextManager.getApplicationContext()) - ((fDip2Px * 2) + (fDip2Px2 * 4))) / 5;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0QdY] */
    public ExtendAlbumV2Adapter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new ArrayList();
        this.e = new BaseControllerListener<ImageInfo>() { // from class: X.0QdY
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                super.onRelease(id);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String id, Throwable throwable) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.onFailure(id, throwable);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String id, Object obj) {
                Intrinsics.checkNotNullParameter(id, "id");
                super.onIntermediateImageSet(id, obj);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = 0;
        if (i >= 0 && i < ((ArrayList) this.b).size()) {
            i2 = 1;
        }
        return i2 ^ 1;
    }

    public final void LLLLIL(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.width;
            float f2 = h;
            if (i != ((int) f2) && layoutParams.height != ((int) f2)) {
                layoutParams.width = (int) f2;
                layoutParams.height = (int) f2;
                return;
            }
            return;
        }
        float f3 = h;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams((int) f3, (int) f3));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1220360hkl) {
            MediaModel mediaModel = (MediaModel) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
            if (mediaModel == null) {
                return;
            }
            Uri uriFromFile = Uri.fromFile(new File(mediaModel.getFileLocalUriPath()));
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uriFromFile);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(this.e);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            SmartImageView smartImageView = ((C1220360hkl) holder).a;
            if (smartImageView != null) {
                smartImageView.setController(abstractDraweeControllerBuild);
            }
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1197950hAc.LIZ(1000L, itemView, new ALambdaS76S0201000_26(this, i, mediaModel, 1));
            return;
        }
        if (holder instanceof C1220370hkm) {
            View itemView2 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            C1197950hAc.LIZ(1000L, itemView2, new ALambdaS910S0100000_26(this, 46));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d2fd3, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C1220360hkl c1220360hkl = new C1220360hkl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            View itemView = c1220360hkl.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LLLLIL(itemView);
            return c1220360hkl;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d2fd2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        RecyclerView.ViewHolder viewHolder = new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0hkm
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
            }
        };
        View itemView2 = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        LLLLIL(itemView2);
        return viewHolder;
    }
}
