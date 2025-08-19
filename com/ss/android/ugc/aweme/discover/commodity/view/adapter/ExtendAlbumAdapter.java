package com.ss.android.ugc.aweme.discover.commodity.view.adapter;

import X.C1197950hAc;
import X.C1220260hkb;
import X.C1220270hkc;
import X.InterfaceC1220280hkd;
import X.InterfaceC1220290hke;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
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
import kotlin.jvm.internal.ALambdaS76S0201000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ExtendAlbumAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final int b;
    public final List<MediaModel> c;
    public InterfaceC1220280hkd d;
    public InterfaceC1220290hke e;
    public final C1220260hkb f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0hkb] */
    public ExtendAlbumAdapter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = new ArrayList();
        this.b = (UIUtils.getScreenWidth(context) - 6) / 4;
        this.f = new BaseControllerListener<ImageInfo>() { // from class: X.0hkb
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
                InterfaceC1220290hke interfaceC1220290hke = this.LIZ.e;
                if (interfaceC1220290hke != null) {
                    interfaceC1220290hke.LIZ(id);
                }
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1220270hkc c1220270hkc = (C1220270hkc) holder;
        MediaModel mediaModel = (MediaModel) ((ArrayList) this.c).get(i);
        Uri uriFromFile = Uri.fromFile(new File(mediaModel.getFileLocalUriPath()));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uriFromFile);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(this.f);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        SmartImageView smartImageView = c1220270hkc.a;
        if (smartImageView != null) {
            smartImageView.setController(abstractDraweeControllerBuild);
        }
        View itemView = c1220270hkc.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1197950hAc.LIZ(1000L, itemView, new ALambdaS76S0201000_26(this, i, mediaModel, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d2fd1, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1220270hkc c1220270hkc = new C1220270hkc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View itemView = c1220270hkc.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        if (layoutParams != null) {
            int i2 = layoutParams.width;
            int i3 = this.b;
            if (i2 != i3 && layoutParams.height != i3) {
                layoutParams.width = i3;
                layoutParams.height = i3;
            }
            return c1220270hkc;
        }
        int i4 = this.b;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, new ViewGroup.LayoutParams(i4, i4));
        return c1220270hkc;
    }
}
