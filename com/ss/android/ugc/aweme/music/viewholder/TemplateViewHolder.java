package com.ss.android.ugc.aweme.music.viewholder;

import X.AbstractC1331620keD;
import X.C0G0D;
import X.C1325420kUD;
import X.C1332260kfF;
import X.C1332420kfV;
import X.C1334710kjC;
import X.InterfaceC1335140kjt;
import X.InterfaceC1477705jg;
import Y.ACListenerS12S1200000_28;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.music.model.template.AwemeTemplate;
import com.ss.android.ugc.aweme.music.model.template.LvTemplateAweme;
import com.ss.android.ugc.aweme.music.model.template.TemplateResponseItem;
import com.ss.android.ugc.aweme.music.model.template.UlikeMergedTemplateStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.utils.StepMobType;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TemplateViewHolder extends AbstractC1331620keD {
    public final View h;
    public final String i;
    public final String j;
    public final InterfaceC1477705jg k;
    public final Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final SmartImageView f11419m;
    public final TextView n;
    public final String o;
    public Aweme p;
    public long q;
    public int r;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
    }

    @Override // X.AbstractC1331620keD
    public final void q2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s2(UrlModel urlModel, Function1<? super C1334710kjC, Unit> function1) {
        String aid;
        if (this.q > 0) {
            C1334710kjC c1334710kjC = new C1334710kjC();
            c1334710kjC.LJFF = SystemClock.elapsedRealtime() - this.q;
            C1332260kfF c1332260kfF = new C1332260kfF();
            c1332260kfF.LIZ = this.r;
            Aweme aweme = (Aweme) this.a;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1332260kfF.LJ = aid;
            if (urlModel != null) {
                Integer width = urlModel.getWidth();
                Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                c1332260kfF.LIZIZ = width.intValue();
                Integer height = urlModel.getHeight();
                Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                c1332260kfF.LIZJ = height.intValue();
                c1332260kfF.LIZLLL = urlModel.getUri();
            }
            c1334710kjC.LJII = c1332260kfF;
            function1.invoke(c1334710kjC);
            InterfaceC1335140kjt interfaceC1335140kjtLIZIZ = C1332420kfV.LIZIZ(Integer.valueOf(this.itemView.getContext().hashCode()));
            if (interfaceC1335140kjtLIZIZ != null) {
                interfaceC1335140kjtLIZIZ.LIZ(StepMobType.COVER, c1334710kjC);
            }
            this.q = -1L;
        }
    }

    public final void r2(final Video video, boolean z) {
        List<String> urlList;
        List<String> urlList2;
        this.q = -1L;
        final UrlModel cover = video.getCover();
        this.c = false;
        String str = null;
        if (z && video.getDynamicCover() != null) {
            UrlModel dynamicCover = video.getDynamicCover();
            Intrinsics.checkNotNull(dynamicCover);
            if (dynamicCover.getUrlList() != null) {
                this.c = true;
                UrlModel dynamicCover2 = video.getDynamicCover();
                Intrinsics.checkNotNull(dynamicCover2);
                List<String> urlList3 = dynamicCover2.getUrlList();
                if (urlList3 != null) {
                    str = urlList3.get(0);
                }
                SmartImageView smartImageView = this.f11419m;
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                imageRequestBuilderNewBuilderWithSource.setRequestListener(new RequestListener() { // from class: com.ss.android.ugc.aweme.music.viewholder.TemplateViewHolder$bindCover$1$builder$1
                    @Override // com.facebook.imagepipeline.producers.ProducerListener
                    public void onProducerEvent(String str2, String str3, String str4) {
                    }

                    @Override // com.facebook.imagepipeline.producers.ProducerListener
                    public final void onProducerFinishWithCancellation(String str2, String str3, Map<String, String> map) {
                    }

                    @Override // com.facebook.imagepipeline.producers.ProducerListener
                    public final void onProducerFinishWithFailure(String str2, String str3, Throwable th, Map<String, String> map) {
                    }

                    @Override // com.facebook.imagepipeline.producers.ProducerListener
                    public final void onProducerFinishWithSuccess(String str2, String str3, Map<String, String> map) {
                    }

                    @Override // com.facebook.imagepipeline.producers.ProducerListener
                    public final void onProducerStart(String str2, String str3) {
                    }

                    @Override // com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestCancellation(String str2) {
                    }

                    @Override // com.facebook.imagepipeline.producers.ProducerListener
                    public final void onUltimateProducerReached(String str2, String str3, boolean z2) {
                    }

                    @Override // com.facebook.imagepipeline.producers.ProducerListener
                    public final boolean requiresExtraMap(String str2) {
                        return false;
                    }

                    @Override // com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestSuccess(ImageRequest imageRequest, String str2, boolean z2) {
                        Function0<Unit> function0 = this.LIZ.l;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        this.LIZ.s2(video.getDynamicCover(), AFLambdaS386S0000000_28.get$arr$(96));
                    }

                    @Override // com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z2) {
                        this.LIZ.q = SystemClock.elapsedRealtime();
                    }

                    @Override // com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestFailure(ImageRequest imageRequest, String str2, Throwable th, boolean z2) {
                        this.LIZ.s2(video.getDynamicCover(), new ALambdaS912S0100000_28(th, 295));
                    }
                });
                imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingAnimatedEnabled(true);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(smartImageView.getController());
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                smartImageView.setController(abstractDraweeControllerBuild);
                return;
            }
        }
        if (cover != null) {
            urlList = cover.getUrlList();
        } else {
            urlList = null;
        }
        if (!(!C0G0D.LIZIZ(urlList).isEmpty())) {
            return;
        }
        if (cover != null && (urlList2 = cover.getUrlList()) != null) {
            str = urlList2.get(0);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
        lightenImageRequestBuilderLoad.into(this.f11419m);
        lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: com.ss.android.ugc.aweme.music.viewholder.TemplateViewHolder$bindCover$2
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                this.LIZIZ.q = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                this.LIZIZ.s2(cover, new ALambdaS912S0100000_28(th, 296));
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                Function0<Unit> function0 = this.LIZIZ.l;
                if (function0 != null) {
                    function0.invoke();
                }
                this.LIZIZ.s2(cover, AFLambdaS386S0000000_28.get$arr$(97));
            }
        });
    }

    @Override // X.AbstractC1331620keD
    public final void p2(int i, Aweme aweme, boolean z) {
        LvTemplateAweme lvTemplateAweme;
        String uid;
        NewMvItem newMvItem;
        String uid2;
        User author;
        this.r = i;
        this.p = aweme;
        AwemeTemplate awemeTemplate = null;
        if (aweme instanceof AwemeTemplate) {
            awemeTemplate = (AwemeTemplate) aweme;
        }
        boolean z2 = true;
        String str = "";
        if (awemeTemplate != null) {
            UlikeMergedTemplateStruct template = awemeTemplate.getTemplate();
            String musicId = awemeTemplate.getMusicId();
            boolean useDynamicCover = awemeTemplate.getUseDynamicCover();
            TemplateResponseItem cutsameInfo = template.getCutsameInfo();
            if ((cutsameInfo != null && (newMvItem = cutsameInfo.toNewMvItem(template.getTemplateType(), "")) != null) || (newMvItem = template.toNewMvItem()) != null) {
                String str2 = this.i;
                if (str2 == null) {
                    str2 = "";
                }
                CutsameDataItem cutsameDataItem = newMvItem.getCutsameDataItem();
                if (cutsameDataItem == null || (author = cutsameDataItem.getAuthor()) == null || (uid2 = author.getUid()) == null) {
                    uid2 = "";
                }
                String strValueOf = String.valueOf(template.getTemplateId());
                IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
                Context context = this.h.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1325420kUD.LIZIZ(musicId, str2, uid2, "mv", strValueOf, this.o, iFamiliarVideoCutServiceLJIJJ.LJIILJJIL(context));
                r2(newMvItem.getVideo(), useDynamicCover);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS12S1200000_28(this, newMvItem, musicId, 1));
            }
            TextView textView = this.n;
            String tag = awemeTemplate.getTag();
            if (tag.length() <= 0) {
                z2 = false;
            }
            if (Boolean.valueOf(z2).booleanValue()) {
                str = tag;
            }
            textView.setText(str);
            return;
        }
        if ((aweme instanceof LvTemplateAweme) && (lvTemplateAweme = (LvTemplateAweme) aweme) != null) {
            MaterialStruct template2 = lvTemplateAweme.getTemplate();
            String musicId2 = lvTemplateAweme.getMusicId();
            boolean useDynamicCover2 = lvTemplateAweme.getUseDynamicCover();
            String str3 = this.i;
            if (str3 == null) {
                str3 = "";
            }
            User userLIZ = template2.LIZ();
            if (userLIZ == null || (uid = userLIZ.getUid()) == null) {
                uid = "";
            }
            String strLJFF = template2.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ2 = FamiliarVideoCutServiceImpl.LJIJJ();
            Context context2 = this.h.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1325420kUD.LIZIZ(musicId2, str3, uid, "jianying", strLJFF, this.o, iFamiliarVideoCutServiceLJIJJ2.LJIILJJIL(context2));
            Video videoLJIILIIL = template2.LJIILIIL();
            if (videoLJIILIIL != null) {
                r2(videoLJIILIIL, useDynamicCover2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS12S1200000_28(this, template2, musicId2, 2));
            TextView textView2 = this.n;
            String tag2 = lvTemplateAweme.getTag();
            if (tag2.length() <= 0) {
                z2 = false;
            }
            if (Boolean.valueOf(z2).booleanValue()) {
                str = tag2;
            }
            textView2.setText(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolder(View rootView, String str, InterfaceC1477705jg interfaceC1477705jg, Function0 function0) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.h = rootView;
        this.i = str;
        this.j = "single_song";
        this.k = interfaceC1477705jg;
        this.l = function0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f11419m = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kfk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.n = textView;
        this.o = "music_detail";
        this.q = -1L;
        this.r = -1;
        textView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0kfG
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.f11419m.setAttached(true);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.f11419m.setAttached(false);
            }
        });
    }
}
