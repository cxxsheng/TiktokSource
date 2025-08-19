package com.ss.android.ugc.aweme.storytab.ui.holder;

import X.C0HQ8;
import X.C1D04;
import X.C1D06;
import X.C2253121D0p;
import X.C2253271D1e;
import X.InterfaceC2253341D1l;
import Y.AConsumerS135S0100000_48;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager;
import com.ss.android.ugc.aweme.storytab.ui.StorySpinnerProgressDrawable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class SocialStoryPublishHolder extends RecyclerView.ViewHolder implements InterfaceC2253341D1l<C1D04> {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final StorySpinnerProgressDrawable d;
    public Disposable e;
    public C1D04 f;

    @Override // X.InterfaceC2253341D1l
    public final RecyclerView.ViewHolder LLZZJLIL() {
        return this;
    }

    @Override // X.InterfaceC2253341D1l
    public final void LJLJJL() {
        C2253271D1e.LIZLLL("---onDetach");
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC2253341D1l
    public final void onAttachedToWindow() {
        C2253271D1e.LIZLLL("---onAttach");
        PublishSubject<C1D06> publishSubject = StoryTabPublishManager.LIZ;
        PublishSubject<C1D06> publishSubject2 = StoryTabPublishManager.LIZ;
        final ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 469);
        this.e = publishSubject2.filter(new Predicate(aLambdaS932S0100000_48) { // from class: X.1D07
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS932S0100000_48, "function");
                this.a = aLambdaS932S0100000_48;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 470), 102), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(545), 102));
    }

    public final void h2(int i) {
        TextView textView = (TextView) this.b.getValue();
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        StorySpinnerProgressDrawable storySpinnerProgressDrawable = this.d;
        if (storySpinnerProgressDrawable != null) {
            storySpinnerProgressDrawable.LIZIZ = i;
            storySpinnerProgressDrawable.invalidateSelf();
        }
    }

    @Override // X.InterfaceC2253341D1l
    public final void LLFFF(int i, C1D04 c1d04) {
        String videoCoverPath;
        IAVPublishService iAVPublishServicePublishService;
        String coverFilePath;
        C1D04 data = c1d04;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = data;
        h2(data.LIZJ);
        PublishModel publishModel = data.LIZIZ;
        String str = "";
        if (publishModel == null || (videoCoverPath = publishModel.getVideoCoverPath()) == null) {
            videoCoverPath = "";
        }
        if (videoCoverPath.length() == 0) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAVPublishServicePublishService = orNull.publishService()) != null && (coverFilePath = iAVPublishServicePublishService.getCoverFilePath(data.LIZIZ)) != null) {
                str = coverFilePath;
            }
            videoCoverPath = str;
        }
        ImageView imageView = (ImageView) this.a.getValue();
        if (imageView != null) {
            if (videoCoverPath.length() > 0 && C0HQ8.LJIILL(videoCoverPath)) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.fromFile(new File(videoCoverPath)));
                lightenImageRequestBuilderLIZJ.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLIZJ.placeholder(R.drawable.__res_0x7f085cb0);
                lightenImageRequestBuilderLIZJ.intoImageView(imageView);
                lightenImageRequestBuilderLIZJ.display();
                return;
            }
            imageView.setImageResource(R.drawable.__res_0x7f085cb0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialStoryPublishHolder(View view, C2253121D0p socialTabContext) {
        Object objCreateFailure;
        int iIntValue;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(view, 581));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(view, 583));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(view, 582));
        StorySpinnerProgressDrawable storySpinnerProgressDrawable = new StorySpinnerProgressDrawable();
        storySpinnerProgressDrawable.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF787878"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto6.ui.hol.SocialStoryPublishHolder", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Integer num = (Integer) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        storySpinnerProgressDrawable.LJ = iIntValue;
        storySpinnerProgressDrawable.LJFF = -1;
        ImageView imageView = (ImageView) this.c.getValue();
        if (imageView != null) {
            imageView.setImageDrawable(storySpinnerProgressDrawable);
        }
        this.d = storySpinnerProgressDrawable;
    }
}
