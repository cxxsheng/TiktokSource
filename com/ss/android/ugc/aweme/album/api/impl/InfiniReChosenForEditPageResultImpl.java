package com.ss.android.ugc.aweme.album.api.impl;

import X.C1G59;
import X.C678300QcL;
import X.C761940Tnx;
import Y.AFunctionS449S0100000_16;
import android.app.Activity;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.api.impl.InfiniReChosenForEditPageResultImpl;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS0S0510000_16;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniReChosenForEditPageResultImpl extends InfiniChosenResultImpl {
    public final Activity l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8562m;

    @Override // com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl
    public final Activity LJIIL() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl, X.C0QLQ
    public final void LIZ(Intent data) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(data, "data");
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        List parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
        }
        if (data.getIntExtra("key_start_activity_request_code", -1) == 10101) {
            z = true;
        } else {
            z = false;
        }
        if (data.getIntExtra("key_start_activity_request_code", -1) == 10106) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && parcelableArrayListExtra.size() == 1 && ((MediaModel) parcelableArrayListExtra.get(0)).isVideoType() && !z2) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1121c8, this.l);
            CreativeMonitorExperiment.LJ("can_not_change_to_single_video");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : parcelableArrayListExtra) {
            if (((MediaModel) obj).isVideoType()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        long duration = 0;
        while (it.hasNext()) {
            duration += ((MediaModel) it.next()).getDuration();
        }
        if (duration > this.e) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 166));
            C678300QcL.LIZ(2);
            return;
        }
        ArrayList<String> stringArrayListExtra = data.getStringArrayListExtra("key_selected_media_path");
        String stringExtra = data.getStringExtra("creation_id");
        if (stringExtra == null) {
            stringExtra = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(stringExtra, "toString(...)");
        }
        ShortVideoContext shortVideoContext = (ShortVideoContext) data.getParcelableExtra("key_short_video_context");
        if (shortVideoContext != null) {
            InfiniChosenResultImpl.LJIILLIIL(this, parcelableArrayListExtra, shortVideoContext, null, stringArrayListExtra, data, 4);
        }
        LJIILIIL(stringExtra, parcelableArrayListExtra).observeOn(Schedulers.io()).map(new AFunctionS449S0100000_16((Function1) new ALambdaS141S1100000_16(this, stringExtra, 5), 4)).map(new AFunctionS449S0100000_16((Function1) new ALambdaS44S0210000_16(this, data, data.getBooleanExtra("extra_from_note", false), 0), 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<InfiniComposer>() { // from class: X.0RC5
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
                InfiniComposer t2 = infiniComposer;
                Intrinsics.checkNotNullParameter(t2, "t");
                InterfaceC679930Qey interfaceC679930Qey = this.a.f;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.T1(99);
                }
                InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                InfiniReChosenForEditPageResultImpl infiniReChosenForEditPageResultImpl = this.a;
                interfaceC753170TZoLJJIIJ.LJJI(infiniReChosenForEditPageResultImpl.l, t2, (VideoQualityParams) infiniReChosenForEditPageResultImpl.f8562m.getValue());
                InterfaceC679930Qey interfaceC679930Qey2 = this.a.f;
                if (interfaceC679930Qey2 != null) {
                    interfaceC679930Qey2.dismiss();
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniReChosenForEditPageResultImpl(Activity activity, LifecycleOwner lifecycleOwner, long j, long j2) {
        super(activity, lifecycleOwner, null, j, j2);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.l = activity;
        this.f8562m = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(16));
    }

    @Override // com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl
    public final InfiniComposer LJ(List<MyMediaModel> selectMediaModel, Audio audio, Integer num, boolean z, Intent intent) {
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        System.currentTimeMillis();
        C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniReChosenForEditPageResultImpl buildComposer launchInfiniPageData currentThread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1G59.LJIILIIL(c761940Tnx, StringBuilderCache.release(sb));
        return CreationDslKt.infini(new ALambdaS0S0510000_16((List) selectMediaModel, (List<MyMediaModel>) this, (InfiniReChosenForEditPageResultImpl) z, (boolean) intent, (Intent) num, (Integer) audio, (Audio) 1));
    }
}
