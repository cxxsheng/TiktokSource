package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import X.C565390Lzi;
import X.C565400Lzj;
import Y.ACListenerS0S1200000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ugc.aweme.interest.album.gallery.SelectedState;
import com.bytedance.ies.ugc.aweme.interest.api.ActivityAlbumMediaTag;
import com.bytedance.ies.ugc.aweme.interest.api.MediaInfo;
import com.bytedance.ies.ugc.aweme.interest.api.PhotoInfo;
import com.bytedance.ies.ugc.aweme.interest.api.UrlStruct;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.ColorUtilsKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes6.dex */
public final class InterestPhotoViewHolder extends EzViewHolder<C565400Lzj> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 56));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 58));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 57));
    public Job d;

    public final DuxImageView h2() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxImageView) value;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewRecycled() {
        super.onViewRecycled();
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.d = null;
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestPhotoViewHolder$onBind$1", f = "InterestPhotoViewHolder.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestPhotoViewHolder$onBind$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C565400Lzj $item;
        public int label;
        public final /* synthetic */ InterestPhotoViewHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C565400Lzj c565400Lzj, InterestPhotoViewHolder interestPhotoViewHolder, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$item = c565400Lzj;
            this.this$0 = interestPhotoViewHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$item, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<SelectedState> mutableStateFlow = this.$item.LIZ;
                final InterestPhotoViewHolder interestPhotoViewHolder = this.this$0;
                FlowCollector<? super SelectedState> flowCollector = new FlowCollector() { // from class: X.0LQW
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        interestPhotoViewHolder.i2((SelectedState) obj2);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void i2(SelectedState selectedState) {
        int i = C565390Lzi.LIZ[selectedState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ViewExtensionsKt.makeGone(h2());
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ViewExtensionsKt.LJIIIIZZ(h2());
            h2().setImageResource(R.drawable.__res_0x7f08411b);
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(h2());
        h2().setImageResource(R.drawable.__res_0x7f08411a);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3536, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(C565400Lzj c565400Lzj, int i, List list) {
        String str;
        ActivityAlbumMediaTag tag;
        PhotoInfo photo;
        UrlStruct thumb;
        List<String> urlList;
        LifecycleCoroutineScope lifecycleScope;
        C565400Lzj item = c565400Lzj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        Job job = this.d;
        Job jobLaunch$default = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
        if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AnonymousClass1(item, this, null), 3, null);
        }
        this.d = jobLaunch$default;
        MediaInfo mediaInfo = item.LIZIZ;
        if (mediaInfo == null || (photo = mediaInfo.getPhoto()) == null || (thumb = photo.getThumb()) == null || (urlList = thumb.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) == null) {
            str = "";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        lightenImageRequestBuilderLoad.into((SmartImageView) value);
        lightenImageRequestBuilderLoad.callerId("interest_album");
        lightenImageRequestBuilderLoad.display();
        i2(item.LIZ.getValue());
        Object value2 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value2, new ACListenerS0S1200000_2(item, this, str, 9));
        MediaInfo mediaInfo2 = item.LIZIZ;
        if (mediaInfo2 != null && (tag = mediaInfo2.getTag()) != null && StringExtKt.isNotNullOrEmpty(tag.getText())) {
            Object value3 = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            TextView textView = (TextView) value3;
            ViewExtensionsKt.LJIIIIZZ(textView);
            textView.setText(tag.getText());
            int i2 = ColorUtilsKt.parserColorDefault(tag.getBgColor(), 0);
            int i3 = ColorUtilsKt.parserColorDefault(tag.getTextColor(), ViewCompat.MEASURED_STATE_MASK);
            textView.setBackgroundTintList(ColorStateList.valueOf(i2));
            textView.setTextColor(i3);
            return;
        }
        Object value4 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ViewExtensionsKt.makeGone((View) value4);
    }
}
