package com.ss.android.ugc.aweme.album.api.impl;

import X.C1G59;
import X.C761940Tnx;
import Y.AFunctionS449S0100000_16;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS0S0510000_16;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniChosenForPublishPageResultImpl extends InfiniChosenResultImpl implements ByteXGenericLifecycleObserver {
    public final FragmentActivity l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8561m;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @Override // com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl
    public final Activity LJIIL() {
        return this.l;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (!this.l.isFinishing()) {
            this.l.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl, X.C0QLQ
    public final void LIZ(Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b.getLifecycle().addObserver(this);
        boolean booleanExtra = data.getBooleanExtra("has_native_next", false);
        ArrayList<String> stringArrayListExtra = data.getStringArrayListExtra("key_selected_media_path");
        List parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
        }
        if (parcelableArrayListExtra.size() == 1 && ((MediaModel) parcelableArrayListExtra.get(0)).isVideoType() && !booleanExtra) {
            CreativeStyleToastFactory.LIZJ(this.l, "暂不支持只保留一个视频");
            return;
        }
        ShortVideoContext shortVideoContext = (ShortVideoContext) data.getParcelableExtra("key_short_video_context");
        if (shortVideoContext != null) {
            InfiniChosenResultImpl.LJIILLIIL(this, parcelableArrayListExtra, shortVideoContext, null, stringArrayListExtra, data, 4);
        }
        String stringExtra = data.getStringExtra("creation_id");
        if (stringExtra == null) {
            stringExtra = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(stringExtra, "toString(...)");
        }
        LJIILIIL(stringExtra, parcelableArrayListExtra).observeOn(Schedulers.io()).map(new AFunctionS449S0100000_16((Function1) new ALambdaS141S1100000_16(this, stringExtra, 4), 2)).map(new AFunctionS449S0100000_16((Function1) new ALambdaS489S0200000_16(this, data, 25), 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<InfiniComposer>() { // from class: X.0RC7
            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                InterfaceC679930Qey interfaceC679930Qey = this.a.f;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                InterfaceC679930Qey interfaceC679930Qey2 = this.a.f;
                if (interfaceC679930Qey2 != null) {
                    interfaceC679930Qey2.T1(0);
                }
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.g = d;
            }

            @Override // io.reactivex.Observer
            public final void onNext(InfiniComposer infiniComposer) {
                InfiniComposer infiniComposer2 = infiniComposer;
                Intrinsics.checkNotNullParameter(infiniComposer2, "infiniComposer");
                InterfaceC679930Qey interfaceC679930Qey = this.a.f;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.T1(99);
                }
                InterfaceC679930Qey interfaceC679930Qey2 = this.a.f;
                if (interfaceC679930Qey2 != null) {
                    interfaceC679930Qey2.dismiss();
                }
                Intent intent = new Intent();
                intent.putExtra("infini_composer", infiniComposer2);
                C0T5T.LJ(new ALambdaS541S0200000_16(intent, this.a, 17));
                this.a.l.setResult(-1, intent);
                this.a.l.finish();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniChosenForPublishPageResultImpl(FragmentActivity activity, LifecycleOwner lifecycleOwner, long j, long j2) {
        super(activity, lifecycleOwner, null, j, j2);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.l = activity;
        this.f8561m = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(15));
    }

    @Override // com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl
    public final InfiniComposer LJ(List<MyMediaModel> selectMediaModel, Audio audio, Integer num, boolean z, Intent intent) {
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        System.currentTimeMillis();
        C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniChosenForPublishPageResultImpl buildComposer launchInfiniPageData currentThread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1G59.LJIILIIL(c761940Tnx, StringBuilderCache.release(sb));
        return CreationDslKt.infini(new ALambdaS0S0510000_16((List) selectMediaModel, (List<MyMediaModel>) this, (InfiniChosenForPublishPageResultImpl) z, (boolean) intent, (Intent) num, (Integer) audio, (Audio) 0));
    }
}
