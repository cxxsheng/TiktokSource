package com.ss.android.ugc.aweme.shortvideo.images.thumbs.jumpalbum;

import X.C0QLQ;
import X.C0R66;
import X.C683010Qjw;
import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ImagePublishChosenResultImpl implements C0QLQ, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        this.a.finish();
    }

    public ImagePublishChosenResultImpl(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 230));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 232));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 231));
    }

    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        data.putExtra("extra_photo_page_to_publish_page", true);
        C0R66.LJI((View) this.d.getValue(), this.a).getLifecycle().addObserver(this);
        Parcelable parcelableExtra = data.getParcelableExtra("key_short_video_context");
        Intrinsics.checkNotNull(parcelableExtra);
        ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableExtra;
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) this.c.getValue(), new ViewGroup.LayoutParams(-1, -1));
        ((View) this.c.getValue()).setClickable(true);
        ((ViewGroup) this.d.getValue()).addView((View) this.c.getValue());
        C683010Qjw.LJ(parcelableArrayListExtra, new ALambdaS840S0100000_9(this, 229), new ALambdaS89S0400000_9(shortVideoContext, (ShortVideoContext) parcelableArrayListExtra, (ArrayList<MediaModel>) this, (ImagePublishChosenResultImpl) data, (Intent) 10));
    }
}
