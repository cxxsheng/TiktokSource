package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.C1721670unK;
import X.C1721720unP;
import X.C1721860und;
import X.InterfaceC1893170zFw;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes29.dex */
public abstract class BaseActionbarViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final View b;
    public final Lazy c;
    public C1721670unK d;
    public SessionInfo e;

    public int j2() {
        return 0;
    }

    public void l2() {
    }

    public void h2(C1721670unK data, String barShowType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(barShowType, "barShowType");
        this.d = data;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseActionbarViewHolder(View parentView, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = parentView;
        this.b = view;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, BalanceExecutionNormalLow.ID));
    }

    public static void k2(final C1721670unK data, final SmartImageView imageView) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (data.LJIIIIZZ instanceof C1721860und) {
            float f = 24;
            IMExtKt.setHeight(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ViewExtensionKt.LJIIIIZZ(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        UrlModel urlModel = data.LJFF;
        int i = R.drawable.im_action_bar_item_place;
        if (urlModel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ActionbarExtView iconUrl ");
            sb.append(urlModel.getUri());
            sb.append(' ');
            IMLog.LIZ(StringBuilderCache.release(sb));
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(imageView);
            frescoLoadParams.setUrlModel(urlModel);
            frescoLoadParams.setCallerId("ActionbarButtonViewHolder");
            int i2 = data.LJ;
            if (i2 > 0) {
                i = i2;
            }
            Drawable drawable = ContextCompat.getDrawable(imageView.getContext(), i);
            if (drawable != null) {
                frescoLoadParams.LJJIIJ = drawable;
                frescoLoadParams.LJJIIZ = drawable;
            }
            C1721720unP c1721720unP = data.LJJIFFI;
            if (c1721720unP != null && c1721720unP.LIZ > -1 && c1721720unP.LIZIZ > -1 && c1721720unP.LIZJ > 0 && c1721720unP.LIZLLL > 0) {
                final int i3 = c1721720unP.LIZ;
                final int i4 = c1721720unP.LIZIZ;
                final int i5 = c1721720unP.LIZJ;
                final int i6 = c1721720unP.LIZLLL;
                frescoLoadParams.setPostprocessor(new BasePostprocessor(i3, i4, i5, i6) { // from class: X.0wDj
                    public final int LIZ;
                    public final int LIZIZ;
                    public final int LIZJ;
                    public final int LIZLLL;

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                        if (bitmap != null && platformBitmapFactory != null) {
                            CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(bitmap, this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
                            try {
                                CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                                Intrinsics.checkNotNull(closeableReferenceCloneOrNull);
                                return closeableReferenceCloneOrNull;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.uti.cut22", "pr", "java/lang/Exception", ProfileManager.VERSION);
                            } finally {
                                CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                            }
                        }
                        CloseableReference<Bitmap> closeableReferenceProcess = super.process(bitmap, platformBitmapFactory);
                        Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess, "process(...)");
                        return closeableReferenceProcess;
                    }

                    {
                        this.LIZ = i3;
                        this.LIZIZ = i4;
                        this.LIZJ = i5;
                        this.LIZLLL = i6;
                    }
                });
            }
            frescoLoadParams.LJIIL = new InterfaceC1893170zFw() { // from class: X.0unO
                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                }

                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                }

                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    if (data.LJ <= 0) {
                        imageView.setVisibility(8);
                    }
                }
            };
            imageView.setVisibility(0);
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        if (data.LJ != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(data.LJ);
        } else {
            imageView.setImageResource(R.drawable.im_action_bar_item_place);
            imageView.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.graphics.drawable.Drawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i2(final X.C1721670unK r6, final java.lang.String r7, final com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r8, java.lang.Boolean r9) {
        /*
            r5 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "barShowType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.h2(r6, r7)
            r5.e = r8
            android.view.View r1 = r5.b
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder$bind$1 r0 = new com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder$bind$1
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJIILJJIL()
            r3 = 1
            if (r0 == 0) goto Lcb
            r5.l2()
            r0 = 1
        L24:
            r4 = 0
            if (r0 == 0) goto Lbc
            android.view.View r0 = r5.b
            android.content.Context r1 = r0.getContext()
            int r0 = r5.j2()
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            if (r0 == 0) goto Lba
            android.graphics.drawable.Drawable r2 = r0.mutate()
        L3b:
            boolean r0 = r2 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto Lbc
            android.graphics.drawable.GradientDrawable r2 = (android.graphics.drawable.GradientDrawable) r2
            if (r2 == 0) goto Lbc
            X.0uqY r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJIILLIIL()
            X.0uqc r0 = r0.LIZIZ()
            X.0uoV r0 = r0.LIZ()
            int r0 = r0.LIZ()
            r2.setColor(r0)
        L56:
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJFF()
            if (r0 == 0) goto L73
            if (r2 == 0) goto Lb8
            android.graphics.drawable.Drawable r1 = r2.mutate()
        L62:
            boolean r0 = r1 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto L72
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1
            if (r1 == 0) goto L72
            float r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJIIL()
            r1.setCornerRadius(r0)
            r4 = r1
        L72:
            r2 = r4
        L73:
            android.view.View r0 = r5.b
            r0.setBackground(r2)
            if (r8 == 0) goto Lb7
            boolean r0 = r8.getFromHalfScreen()
            if (r0 == r3) goto Lb7
            android.view.View r0 = r5.b
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            android.graphics.drawable.Drawable r3 = r0.mutate()
            java.lang.String r0 = "mutate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 == 0) goto Le2
            boolean r0 = r2 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto Lce
            java.lang.String r0 = "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            android.graphics.drawable.GradientDrawable r3 = (android.graphics.drawable.GradientDrawable) r3
            android.view.View r0 = r5.b
            android.content.Context r1 = r0.getContext()
            r0 = 2131103408(0x7f060eb0, float:1.7819281E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r3.setColor(r0)
            android.view.View r0 = r5.b
            r0.setBackground(r2)
        Lb7:
            return
        Lb8:
            r1 = r4
            goto L62
        Lba:
            r2 = r4
            goto L3b
        Lbc:
            android.view.View r0 = r5.b
            android.content.Context r1 = r0.getContext()
            int r0 = r5.j2()
            android.graphics.drawable.Drawable r2 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            goto L56
        Lcb:
            r0 = 0
            goto L24
        Lce:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "??ylq drawable = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            return
        Le2:
            android.view.View r0 = r5.b
            r0.setBackground(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder.i2(X.0unK, java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, java.lang.Boolean):void");
    }
}
