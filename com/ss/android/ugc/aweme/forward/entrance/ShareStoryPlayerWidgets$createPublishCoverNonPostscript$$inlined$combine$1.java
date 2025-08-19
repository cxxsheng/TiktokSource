package com.ss.android.ugc.aweme.forward.entrance;

import X.C1328240kYl;
import X.C540660L2f;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVTypeFaceService;
import com.ss.android.ugc.aweme.services.share_story.tasks.ImageInfo;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* loaded from: classes11.dex */
public final class ShareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1 implements Flow<String> {
    public final /* synthetic */ Flow[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Ref.ObjectRef c;
    public final /* synthetic */ Aweme d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.forward.entrance.ShareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1$3", f = "ShareStoryPlayerWidgets.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.forward.entrance.ShareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super String>, ImageInfo[], Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme$inlined;
        public final /* synthetic */ Ref.ObjectRef $coverPath$inlined;
        public final /* synthetic */ Context $ctx$inlined;
        public final /* synthetic */ int $endColor$inlined;
        public final /* synthetic */ int $layout$inlined;
        public final /* synthetic */ int $startColor$inlined;
        public /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, Context context, int i, Ref.ObjectRef objectRef, Aweme aweme, int i2, int i3) {
            super(3, continuation);
            this.$ctx$inlined = context;
            this.$layout$inlined = i;
            this.$coverPath$inlined = objectRef;
            this.$aweme$inlined = aweme;
            this.$startColor$inlined = i2;
            this.$endColor$inlined = i3;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super String> flowCollector, ImageInfo[] imageInfoArr, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.$ctx$inlined, this.$layout$inlined, this.$coverPath$inlined, this.$aweme$inlined, this.$startColor$inlined, this.$endColor$inlined);
            anonymousClass3.L$0 = flowCollector;
            anonymousClass3.L$1 = imageInfoArr;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v85, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            float f;
            String nickname;
            Typeface typefaceByFontName;
            IAVTypeFaceService iAVTypeFaceServiceTypeFaceService;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                int i2 = 0;
                ImageInfo imageInfo = ((ImageInfo[]) ((Object[]) this.L$1))[0];
                AttributeSet attributeSet = null;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.$ctx$inlined), this.$layout$inlined, null, false);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    int screenWidth = ScreenUtils.getScreenWidth(this.$ctx$inlined);
                    Video video = this.$aweme$inlined.getVideo();
                    if (video != null) {
                        int width = video.getWidth();
                        Video video2 = this.$aweme$inlined.getVideo();
                        if (video2 != null) {
                            int height = video2.getHeight();
                            if (width > height) {
                                f = 72.0f;
                            } else {
                                f = 136.0f;
                            }
                            float f2 = screenWidth;
                            float fDip2Px = f2 - UIUtils.dip2Px(f);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2zh_res_0x7f0abc10);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            }
                            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.niv);
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1qc_res_0x7f0ab455);
                            if (textView != null) {
                                User author = this.$aweme$inlined.getAuthor();
                                if (author == null || (nickname = author.getNickname()) == null || !(!StringsKt__StringsKt.isBlank(nickname))) {
                                    nickname = "";
                                }
                                textView.setText("@".concat(nickname));
                                IExternalService orNull = IExternalService.Companion.getOrNull();
                                if (orNull != null && (iAVTypeFaceServiceTypeFaceService = orNull.typeFaceService()) != null) {
                                    typefaceByFontName = iAVTypeFaceServiceTypeFaceService.getTypefaceByFontName("方正悠黑简体 510M.TTF");
                                } else {
                                    typefaceByFontName = null;
                                }
                                textView.setTypeface(typefaceByFontName);
                            }
                            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mlg);
                            if (imageView2 != null) {
                                imageView2.setVisibility(8);
                            }
                            CardView cardView = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i4l);
                            cardView.setRadius(UIUtils.dip2Px(12.0f));
                            int i3 = (int) fDip2Px;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ConstraintLayout.LayoutParams(i3, -2));
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.layout(0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredHeight());
                            float f3 = height / width;
                            if (f3 > 1.7777778f) {
                                f3 = 1.7777778f;
                            }
                            ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
                            layoutParams.width = i3;
                            layoutParams.height = (int) (f3 * fDip2Px);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cardView, layoutParams);
                            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            RadiusLayout radiusLayout = new RadiusLayout(context, attributeSet, 6, i2);
                            ImageView imageView3 = new ImageView(this.$ctx$inlined);
                            imageView3.setImageBitmap(BitmapUtils.decodeBitmap(new File(imageInfo.getPath())));
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, (int) ((fDip2Px / imageInfo.getWidth()) * imageInfo.getHeight()));
                            layoutParams2.gravity = 17;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams2);
                            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(cardView.getLayoutParams().width, cardView.getLayoutParams().height);
                            layoutParams3.gravity = 17;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(radiusLayout, layoutParams3);
                            radiusLayout.setRadius(UIUtils.dip2Px(12.0f));
                            radiusLayout.addView(imageView3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(cardView);
                            cardView.addView(radiusLayout);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.layout(0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredHeight());
                            ViewGroup viewGroupLIZ = C1328240kYl.LIZ(this.$startColor$inlined, this.$endColor$inlined, this.$ctx$inlined);
                            int i4 = (int) ((f2 / 9.0f) * 16);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLIZ, new FrameLayout.LayoutParams(screenWidth, i4));
                            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(i3, -2);
                            layoutParams4.gravity = 17;
                            viewGroupLIZ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams4);
                            viewGroupLIZ.measure(View.MeasureSpec.makeMeasureSpec(screenWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
                            viewGroupLIZ.layout(0, 0, viewGroupLIZ.getMeasuredWidth(), viewGroupLIZ.getMeasuredHeight());
                            float floatValue = ABManager.getInstance().getFloatValue(true, "creation_share_story_non_compile_cover_compress_ratio", 31744, 0.5f);
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (viewGroupLIZ.getWidth() * floatValue), (int) (viewGroupLIZ.getHeight() * floatValue), Bitmap.Config.ARGB_4444);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            canvas.scale(floatValue, floatValue);
                            viewGroupLIZ.draw(canvas);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext()).getPath());
                            sb.append("/cache/share_story");
                            File file = new File(StringBuilderCache.release(sb));
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(UUID.randomUUID());
                            sb2.append(".png");
                            File file2 = new File(file, StringBuilderCache.release(sb2));
                            if (C540660L2f.LJII((int) (floatValue * 100), Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, file2)) {
                                this.$coverPath$inlined.element = file2.getPath();
                            }
                        }
                    }
                }
                T t2 = this.$coverPath$inlined.element;
                this.label = 1;
                if (flowCollector.emit(t2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector<? super String> flowCollector, Continuation continuation) {
        Flow[] flowArr = this.a;
        Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, new ALambdaS849S0100000_18(flowArr, 16), new AnonymousClass3(null, this.b, R.layout.__res_0x7f0d1d73, this.c, this.d, this.e, this.f), continuation);
        if (objCombineInternal == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCombineInternal;
        }
        return Unit.INSTANCE;
    }

    public ShareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1(Flow[] flowArr, Context context, Ref.ObjectRef objectRef, Aweme aweme, int i, int i2) {
        this.a = flowArr;
        this.b = context;
        this.c = objectRef;
        this.d = aweme;
        this.e = i;
        this.f = i2;
    }
}
