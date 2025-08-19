package com.ss.android.ugc.aweme.memories.cloudAlbum;

import X.C0GFX;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcState;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.Logger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CloudAlbumViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public final ImageView i2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final SmartImageView j2() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 175));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 177));
        this.b = lazy;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 174));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 176));
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        AppCompatTextView appCompatTextView = (AppCompatTextView) value;
        if (appCompatTextView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        }
    }

    public final void h2(final C0GFX c0gfx) {
        String str;
        String str2;
        String str3;
        String str4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudAlbumViewHolder bind data: albumName: ");
        if (c0gfx != null) {
            str = c0gfx.LJFF;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" coverInfo: path: ");
        if (c0gfx != null) {
            str2 = c0gfx.LIZIZ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(" url: ");
        if (c0gfx != null) {
            str3 = c0gfx.LIZJ;
        } else {
            str3 = null;
        }
        sb.append(str3);
        sb.append(" assetId: ");
        if (c0gfx != null) {
            str4 = c0gfx.LIZLLL;
        } else {
            str4 = null;
        }
        sb.append(str4);
        Logger.d("Tools-Client.album.ec", StringBuilderCache.release(sb));
        if (c0gfx == null) {
            return;
        }
        if (!Intrinsics.areEqual(j2().getTag(), c0gfx.LIZLLL)) {
            j2().setTag(c0gfx.LIZLLL);
            Flower.Builder builder = new Flower.Builder();
            builder.with(this.itemView.getContext());
            builder.into(j2());
            builder.placeholder(R.drawable.__res_0x7f084e84);
            ScaleType scaleType = ScaleType.CENTER;
            builder.placeholderScaleType(scaleType);
            builder.failureImage(R.drawable.__res_0x7f084e84);
            builder.failureImageScaleType(scaleType);
            builder.localPath(c0gfx.LIZIZ);
            builder.remoteUrl(c0gfx.LIZJ);
            builder.requestSize(j2().getWidth(), j2().getHeight());
            Flower flower = builder.build();
            CloudAlbumManager cloudAlbumManager = CloudAlbumManager.LIZ;
            String assetId = c0gfx.LIZLLL;
            cloudAlbumManager.getClass();
            Intrinsics.checkNotNullParameter(flower, "flower");
            Intrinsics.checkNotNullParameter(assetId, "assetId");
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS137S1100000_12(flower, assetId, 45));
        }
        if (!Intrinsics.areEqual(i2().getTag(), Long.valueOf(c0gfx.LJ))) {
            i2().setTag(Long.valueOf(c0gfx.LJ));
            CloudAlbumManager cloudAlbumManager2 = CloudAlbumManager.LIZ;
            long j = c0gfx.LJ;
            ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(this, 66);
            cloudAlbumManager2.getClass();
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS40S0100100_12(j, (long) aLambdaS941S0100000_4, (Function2<? super String, ? super EcState, Unit>) 15));
        }
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(c0gfx.LJFF);
        Object value2 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((ImageView) value2).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new DebounceOnClickListener() { // from class: com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumViewHolder$bind$1
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                IExternalService.Companion.asyncSpi(null).execute(new ALambdaS485S0200000_12(view, c0gfx, 156));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("album_id", c0gfx.LJ);
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_album", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumViewHolder", "com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumViewHolder$bind$1", "doClick", "(Landroid/view/View;)V", "0");
            }
        });
        this.itemView.setContentDescription(c0gfx.LJFF);
    }
}
