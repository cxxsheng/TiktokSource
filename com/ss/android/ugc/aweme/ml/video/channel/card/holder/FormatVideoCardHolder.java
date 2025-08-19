package com.ss.android.ugc.aweme.ml.video.channel.card.holder;

import X.AnonymousClass0976;
import X.C0M4N;
import X.C1BG0;
import X.C2226908hE;
import X.C2227308hI;
import X.C2330708xy;
import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.IMLChannelDebugService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.ui.MLCoverLoadWithColorImageView;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FormatVideoCardHolder extends AbsDoubleColumnHolder {
    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final String m2(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final SmartImageView getCoverView() {
        MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView = (MLCoverLoadWithColorImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c5b);
        if (mLCoverLoadWithColorImageView != null) {
            return mLCoverLoadWithColorImageView.getRealImageView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final C2226908hE q2(Aweme item) {
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(item, "item");
        ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            urlModel = chanFeedVideoStruct.smallCardUrl;
        } else {
            urlModel = null;
        }
        C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModel);
        Intrinsics.checkNotNullExpressionValue(c2226908hELIZ, "convert(...)");
        return c2226908hELIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final void r2(MLChannelStaticCardModel model, View itemView, int i) {
        ImagePiplinePriority imagePiplinePriority;
        TextView textView;
        AlbumInfoStruct albumInfoStruct;
        String str;
        TextView textView2;
        String desc;
        AlbumInfoStruct albumInfoStruct2;
        AlbumInfoStruct albumInfoStruct3;
        AlbumInfoStruct albumInfoStruct4;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Aweme aweme = model.a;
        if (aweme == null) {
            return;
        }
        k2(getCoverView(), model);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c6g);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0848db);
        if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
            imagePiplinePriority = ImagePiplinePriority.HIGH;
        } else {
            imagePiplinePriority = ImagePiplinePriority.MEDIUM;
        }
        lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        AnonymousClass0976.LIZIZ(aweme, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c6a));
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5__res_0x7f0a1895);
        String str2 = null;
        if (textView3 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5_)) != null) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (albumInfoStruct3 = lVideoBriefStruct.albumInfo) != null && albumInfoStruct3.title != null) {
                if (lVideoBriefStruct != null && (albumInfoStruct4 = lVideoBriefStruct.albumInfo) != null) {
                    desc = albumInfoStruct4.title;
                } else {
                    desc = null;
                }
            } else {
                desc = aweme.getDesc();
            }
            textView3.setText(desc);
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null) {
                str2 = albumInfoStruct2.subTitle;
            }
            textView2.setText(str2);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5__res_0x7f0a1896);
        if (textView4 != null) {
            LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
            if (lVideoBriefStruct3 != null && (albumInfoStruct = lVideoBriefStruct3.albumInfo) != null && (str = albumInfoStruct.score) != null && str.length() != 0 && Float.parseFloat(str) >= 8.0f) {
                ViewExtensionsKt.LJIIIIZZ(textView4);
                textView4.setText(str);
            } else {
                ViewExtensionsKt.makeGone(textView4);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c48);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        l2(itemView, model);
        AbsDoubleColumnHolder.v2(itemView, aweme, new ALambdaS477S0200000_4(itemView, aweme, 95));
        if (LocalTest.get().isMLChannelDebugOpen() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5__res_0x7f0a1893)) != null) {
            String json = GsonUtil.toJson(model.a.chanFeedExtra);
            if (json == null) {
                json = "";
            }
            IMLChannelDebugService mLChannelDebugService = LocalTest.get().getMLChannelDebugService();
            if (mLChannelDebugService != null && mLChannelDebugService.showBitrateInfo()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(json);
                sb.append(C2330708xy.LIZ(model.a));
                json = StringBuilderCache.release(sb);
            }
            if (json.length() == 0) {
                textView.setText(json);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(itemView, aweme, 804));
                ViewExtensionsKt.LJIIIIZZ(textView);
            } else {
                ViewExtensionsKt.makeGone(textView);
            }
        }
        if (C1BG0.LIZ()) {
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c6g), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5a)}).iterator();
            while (it.hasNext()) {
                C1BG0.LIZIZ((View) it.next());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatVideoCardHolder(View itemView, Fragment fragment, C0M4N c0m4n, IC2DisplayListener mDisplayListener) {
        super(itemView, fragment, c0m4n, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
