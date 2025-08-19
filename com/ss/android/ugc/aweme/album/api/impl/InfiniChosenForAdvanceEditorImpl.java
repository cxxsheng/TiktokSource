package com.ss.android.ugc.aweme.album.api.impl;

import Y.AFunctionS449S0100000_16;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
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
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniChosenForAdvanceEditorImpl extends InfiniChosenResultImpl implements ByteXGenericLifecycleObserver {
    public final FragmentActivity l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8560m;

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
        ArrayList<String> stringArrayListExtra = data.getStringArrayListExtra("key_selected_media_path");
        List parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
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
        LJIILIIL(stringExtra, parcelableArrayListExtra).map(new AFunctionS449S0100000_16((Function1) new ALambdaS489S0200000_16(this, data, 23), 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<InfiniComposer>() { // from class: X.0RC3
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
                C0T5T.LJ(new ALambdaS541S0200000_16(intent, this.a, 16));
                this.a.l.setResult(-1, intent);
                this.a.l.finish();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniChosenForAdvanceEditorImpl(FragmentActivity activity, LifecycleOwner lifecycleOwner, long j, long j2) {
        super(activity, lifecycleOwner, null, j, j2);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.l = activity;
        this.f8560m = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(14));
    }
}
