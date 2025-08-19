package com.ss.android.ugc.gamora.editor.sticker.panel.ui;

import X.AbstractC1379830lty;
import X.AbstractC779980Ubx;
import X.C0X0R;
import X.C1373670lk2;
import X.C1379050lsi;
import X.C1379220lsz;
import X.C1379260lt3;
import X.C1379790ltu;
import X.C1380130luS;
import X.C1380690lvM;
import X.C1395270mIs;
import X.C2268221DjV;
import X.C418520GMl;
import X.C690550Qw6;
import X.C739490Ssq;
import X.C739500Ssr;
import X.C908380ZdZ;
import X.InterfaceC1379250lt2;
import X.InterfaceC1379550ltW;
import X.InterfaceC1379660lth;
import X.InterfaceC1379800ltv;
import X.InterfaceC1380260luf;
import X.InterfaceC1892800zFL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.recyclerview.LoadMoreRecyclerViewAdapter;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.frescomonitor.AmeInfoStickerCoverUseFrescoSwitch;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerEffectExtra;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.InfoStickerRecyclerViewAdapter;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS5S1301000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS9S0501000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public final class InfoStickerRecyclerViewAdapter extends LoadMoreRecyclerViewAdapter {
    public final List<InfoStickerEffect> a;
    public final C1379050lsi b;
    public final InterfaceC1379550ltW c;
    public final InterfaceC1379250lt2 d;
    public final InterfaceC1379660lth e;
    public final InterfaceC1379800ltv f;
    public final boolean g;
    public final C1379260lt3 h;
    public final InterfaceC1380260luf i;
    public final Drawable j;
    public final List<InfoStickerEffect> k;

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.k).size();
    }

    public final class FunctionalInfoStickerViewHolder extends AbstractC1379830lty {
        public final View a;
        public final SmartImageView b;
        public final TextView c;
        public final SmartImageView d;
        public final StickerCircleProgressView e;
        public final View f;
        public final Lazy g;
        public boolean h;
        public final /* synthetic */ InfoStickerRecyclerViewAdapter i;

        public final void i2() {
            if (!AccountProxyService.get().userService().isLogin() || this.h || !C908380ZdZ.LIZ(this.a)) {
                return;
            }
            if (this.i.d.LJJ() == null) {
                this.i.d.LJIILIIL();
            }
            String strLJJ = this.i.d.LJJ();
            if (strLJJ != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLJJ);
                lightenImageRequestBuilderLoad.into(this.d);
                lightenImageRequestBuilderLoad.LJJJJJ = (C1380130luS) this.g.getValue();
                lightenImageRequestBuilderLoad.display();
                this.d.setVisibility(0);
                this.f.setVisibility(0);
            } else {
                this.d.setVisibility(8);
                this.f.setVisibility(8);
            }
            this.h = true;
        }

        public final void k2(int i) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
            lightenImageRequestBuilderLoad.resize((int) UIUtils.dip2Px(26.0f), (int) UIUtils.dip2Px(26.0f));
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.LJJJJJ = (C1380130luS) this.g.getValue();
            lightenImageRequestBuilderLoad.display();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FunctionalInfoStickerViewHolder(InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.i = infoStickerRecyclerViewAdapter;
            this.a = view;
            this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4g);
            this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4w);
            this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y25);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kf__res_0x7f0a4712);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.e = (StickerCircleProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4u);
            this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(infoStickerRecyclerViewAdapter, this, 130));
        }

        @Override // X.AbstractC1379830lty
        public final void h2(InfoStickerEffect effect, int i) {
            InfoStickerEffectExtra infoStickerEffectExtra;
            String extra;
            Intrinsics.checkNotNullParameter(effect, "effect");
            Effect effectLIZ = C1379790ltu.LIZ(effect);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            try {
                Integer source = effect.getSource();
                if (source != null && source.intValue() == 2) {
                    extra = effect.getSticker().getExtra();
                } else {
                    extra = effect.getLoki_effect().getExtra();
                }
                infoStickerEffectExtra = (InfoStickerEffectExtra) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(extra, InfoStickerEffectExtra.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.ui.inf74", "bivhol", "java/lang/Exception", ProfileManager.VERSION);
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Parse effect extra failed, e: ");
                sb.append(e.getMessage());
                ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
                infoStickerEffectExtra = null;
            }
            if (C739500Ssr.LIZLLL(effectLIZ)) {
                j2(infoStickerEffectExtra, effect, R.drawable.__res_0x7f0832f1);
                l2(infoStickerEffectExtra, effect, "导入");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                C1395270mIs.LIZJ(0L, new ALambdaS860S0100000_29(this, 1223));
                objectRef.element = "custom";
            } else if (C739500Ssr.LJIIIZ(effectLIZ)) {
                j2(infoStickerEffectExtra, effect, R.drawable.__res_0x7f0833ad);
                l2(infoStickerEffectExtra, effect, "歌词");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "lyric";
            } else if (C739500Ssr.LJIILJJIL(effectLIZ)) {
                j2(infoStickerEffectExtra, effect, R.drawable.__res_0x7f0833e8);
                l2(infoStickerEffectExtra, effect, "位置");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "poi";
            } else if (C739500Ssr.LJIIJJI(effectLIZ)) {
                j2(infoStickerEffectExtra, effect, R.drawable.__res_0x7f0833c3);
                l2(infoStickerEffectExtra, effect, "朋友");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "at";
            } else if (C739500Ssr.LJII(effectLIZ)) {
                j2(infoStickerEffectExtra, effect, R.drawable.__res_0x7f083353);
                l2(infoStickerEffectExtra, effect, "话题");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "hashtag";
            } else if (C739500Ssr.LJIIJ(effectLIZ)) {
                j2(infoStickerEffectExtra, effect, R.drawable.__res_0x7f0833af);
                l2(infoStickerEffectExtra, effect, "放大");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "zoom_in";
            } else if (C739500Ssr.LJIILLIIL(effectLIZ)) {
                j2(infoStickerEffectExtra, effect, R.drawable.__res_0x7f08341f);
                l2(infoStickerEffectExtra, effect, "搜索");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "search";
            } else if (C739500Ssr.LJFF(effectLIZ)) {
                j2(infoStickerEffectExtra, effect, R.drawable.__res_0x7f08333d);
                l2(infoStickerEffectExtra, effect, C690550Qw6.LIZ().LIZJ());
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "flash_mob";
            }
            View view = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) this.c.getText());
            sb2.append(this.a.getResources().getString(R.string.__res_0x7f1185e8));
            view.setContentDescription(StringBuilderCache.release(sb2));
            C1373670lk2.LJ(this.a, 300, new ALambdaS9S0501000_29(this.i, (InfoStickerRecyclerViewAdapter) objectRef, (Ref.ObjectRef<String>) i, (int) effect, (InfoStickerEffect) effectLIZ, (Effect) this, (FunctionalInfoStickerViewHolder) 2));
        }

        public final void l2(InfoStickerEffectExtra infoStickerEffectExtra, InfoStickerEffect infoStickerEffect, String str) {
            if (infoStickerEffectExtra != null) {
                if (infoStickerEffectExtra.getStickerType() == 2) {
                    TextView textView = this.c;
                    String name = infoStickerEffect.getName();
                    if (name != null && name.length() != 0) {
                        str = infoStickerEffect.getName();
                    }
                    textView.setText(str);
                    return;
                }
                TextView textView2 = this.c;
                String functionalName = infoStickerEffectExtra.getFunctionalName();
                if (functionalName != null && functionalName.length() != 0) {
                    str = infoStickerEffectExtra.getFunctionalName();
                }
                textView2.setText(str);
                return;
            }
            this.c.setText(str);
        }

        public final void j2(InfoStickerEffectExtra infoStickerEffectExtra, InfoStickerEffect infoStickerEffect, int i) {
            List<String> url_list;
            String str;
            if (infoStickerEffectExtra != null) {
                if (infoStickerEffectExtra.getStickerType() == 2) {
                    UrlModel iconUrl = infoStickerEffect.getIconUrl();
                    if (iconUrl != null && (url_list = iconUrl.getUrl_list()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(url_list, 0)) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                        lightenImageRequestBuilderLoad.into(this.b);
                        lightenImageRequestBuilderLoad.LJJJJJ = (C1380130luS) this.g.getValue();
                        lightenImageRequestBuilderLoad.display();
                        return;
                    }
                    k2(i);
                    return;
                }
                String functionalIconUrl = infoStickerEffectExtra.getFunctionalIconUrl();
                if (functionalIconUrl != null && functionalIconUrl.length() > 0) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) infoStickerEffectExtra.getFunctionalIconUrl());
                    lightenImageRequestBuilderLoad2.into(this.b);
                    lightenImageRequestBuilderLoad2.LJJJJJ = (C1380130luS) this.g.getValue();
                    lightenImageRequestBuilderLoad2.display();
                    return;
                }
                k2(i);
                return;
            }
            k2(i);
        }
    }

    public final String LLLLIL(int i) {
        InfoStickerEffect infoStickerEffect;
        if (i >= 0 && i < this.a.size() && (infoStickerEffect = this.a.get(i)) != null) {
            return C739500Ssr.LIZJ(C1379790ltu.LIZ(infoStickerEffect));
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        InfoStickerEffect infoStickerEffect = (InfoStickerEffect) ((ArrayList) this.k).get(i);
        Intrinsics.checkNotNullParameter(infoStickerEffect, "<this>");
        if (C739490Ssq.LIZIZ(C1379790ltu.LIZ(infoStickerEffect))) {
            return 1;
        }
        return 0;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof AbstractC1379830lty) {
            ((AbstractC1379830lty) viewHolder).h2((InfoStickerEffect) ((ArrayList) this.k).get(i), i);
            this.i.LIZ(viewHolder, i);
        }
    }

    public final class DefaultInfoStickerViewHolder extends AbstractC1379830lty {
        public final View a;
        public final SmartImageView b;
        public final StickerCircleProgressView c;
        public final int d;
        public final /* synthetic */ InfoStickerRecyclerViewAdapter e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DefaultInfoStickerViewHolder(InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.e = infoStickerRecyclerViewAdapter;
            this.a = view;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y3i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kf__res_0x7f0a4712);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.c = (StickerCircleProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.d = (int) UIUtils.dip2Px(context, 13.0f);
        }

        @Override // X.AbstractC1379830lty
        public final void h2(InfoStickerEffect effect, int i) {
            List<String> url_list;
            final String url;
            Intrinsics.checkNotNullParameter(effect, "effect");
            View view = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(effect.getName());
            sb.append(this.a.getResources().getString(R.string.__res_0x7f1185e8));
            view.setContentDescription(StringBuilderCache.release(sb));
            if (this.e.g) {
                SmartImageView smartImageView = this.b;
                int i2 = this.d;
                smartImageView.setPadding(i2, i2, i2, i2);
            } else {
                this.b.setPadding(0, 0, 0, 0);
            }
            Integer source = effect.getSource();
            if (source != null && source.intValue() == 2) {
                ProviderEffect.StickerBean thumbnailSticker = effect.getThumbnailSticker();
                if (thumbnailSticker != null) {
                    url = thumbnailSticker.getUrl();
                } else {
                    return;
                }
            } else {
                UrlModel iconUrl = effect.getIconUrl();
                if (iconUrl == null || (url_list = iconUrl.getUrl_list()) == null) {
                    return;
                } else {
                    url = (String) CollectionsKt___CollectionsKt.getOrNull(url_list, 0);
                }
            }
            if (url != null && url.length() != 0) {
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = System.currentTimeMillis();
                if (((Boolean) AmeInfoStickerCoverUseFrescoSwitch.LIZ.getValue()).booleanValue()) {
                    C1380690lvM c1380690lvM = new C1380690lvM();
                    if (c1380690lvM.LJI) {
                        c1380690lvM.LIZJ();
                    }
                    GenericDraweeHierarchy hierarchy = this.b.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setPlaceholderImage(this.e.j);
                        hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    }
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.b.getController());
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(url));
                    final InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter = this.e;
                    imageRequestBuilderNewBuilderWithSource.setRequestListener(new AbstractC779980Ubx() { // from class: X.0luF
                        @Override // X.AbstractC779980Ubx, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                            InterfaceC1380260luf interfaceC1380260luf = infoStickerRecyclerViewAdapter.i;
                            InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder defaultInfoStickerViewHolder = this;
                            interfaceC1380260luf.LIZIZ(defaultInfoStickerViewHolder.getAdapterPosition(), defaultInfoStickerViewHolder);
                            C1379300lt7.LIZLLL(Long.valueOf(System.currentTimeMillis() - longRef.element), true, url, "");
                        }

                        @Override // X.AbstractC779980Ubx, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
                            longRef.element = System.currentTimeMillis();
                        }

                        @Override // X.AbstractC779980Ubx, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                            String message;
                            String str2 = url;
                            Long lValueOf = Long.valueOf(System.currentTimeMillis() - longRef.element);
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            C1379300lt7.LIZLLL(lValueOf, false, str2, message);
                        }
                    });
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
                    if (c1380690lvM.LJI) {
                        c1380690lvM.LIZIZ();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) c1380690lvM);
                    }
                    this.b.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
                    lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad.into(this.b);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                    final InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter2 = this.e;
                    lightenImageRequestBuilderLoad.LJIIZILJ = infoStickerRecyclerViewAdapter2.j;
                    lightenImageRequestBuilderLoad.LJJJJJ = new InterfaceC1892800zFL() { // from class: X.0lu4
                        @Override // X.InterfaceC1892800zFL
                        public final void onRequestCancellation(String str) {
                        }

                        @Override // X.InterfaceC1892800zFL
                        public final void onUltimateProducerReached(String str, String str2, boolean z) {
                        }

                        @Override // X.InterfaceC1892800zFL
                        public final void onRequestSuccess(Uri uri, C1892360zEd c1892360zEd, String str, boolean z) {
                            InterfaceC1380260luf interfaceC1380260luf = infoStickerRecyclerViewAdapter2.i;
                            InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder defaultInfoStickerViewHolder = this;
                            interfaceC1380260luf.LIZIZ(defaultInfoStickerViewHolder.getAdapterPosition(), defaultInfoStickerViewHolder);
                            C1379300lt7.LIZLLL(Long.valueOf(System.currentTimeMillis() - longRef.element), true, url, "");
                        }

                        @Override // X.InterfaceC1892800zFL
                        public final void onRequestStart(Uri uri, C1892360zEd c1892360zEd, Object obj, String str, boolean z) {
                            longRef.element = System.currentTimeMillis();
                        }

                        @Override // X.InterfaceC1892800zFL
                        public final void onRequestFailure(Uri uri, C1892360zEd c1892360zEd, String str, Throwable th, boolean z) {
                            String message;
                            String str2 = url;
                            Long lValueOf = Long.valueOf(System.currentTimeMillis() - longRef.element);
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            C1379300lt7.LIZLLL(lValueOf, false, str2, message);
                        }
                    };
                    lightenImageRequestBuilderLoad.display();
                }
                C1373670lk2.LJ(this.a, 300, new ALambdaS5S1301000_29(this, effect, i, url, this.e, 1));
            }
        }
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e04, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new FunctionalInfoStickerViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new DefaultInfoStickerViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    public InfoStickerRecyclerViewAdapter(List list, Resources resources, C1379050lsi c1379050lsi, InterfaceC1379550ltW datas, InterfaceC1379250lt2 repository, InterfaceC1379660lth actions, InterfaceC1379800ltv stickerClickListener, boolean z, C1379260lt3 pageInfo, C1379220lsz eventListener) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(datas, "datas");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(stickerClickListener, "stickerClickListener");
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.a = list;
        this.b = c1379050lsi;
        this.c = datas;
        this.d = repository;
        this.e = actions;
        this.f = stickerClickListener;
        this.g = z;
        this.h = pageInfo;
        this.i = eventListener;
        this.j = C0X0R.LJ(resources.getDrawable(R.drawable.__res_0x7f0840d4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061c27));
        UIUtils.dip2Px(CukaieManifest.LIZ(), 1.0f);
        UIUtils.dip2Px(CukaieManifest.LIZ(), 3.0f);
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        arrayList.addAll(list);
    }
}
