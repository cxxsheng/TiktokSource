package com.ss.ugc.android.editor.components.album.viewmodel;

import X.C568720MCd;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.ugc.android.editor.components.album.data.model.LocalMediaCategory;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes6.dex */
public final class MaterialDataViewModel extends ViewModel implements CoroutineScope, ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final LocalMediaCategory.Type b;
    public final C568720MCd c;
    public final CompletableJob d;
    public boolean e;
    public final MutableLiveData<List<MediaItem>> f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d.plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public final void Yk1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new MaterialDataViewModel$requestData$1(this, context, null), 3, null);
    }

    public MaterialDataViewModel(LifecycleOwner lifecycleOwner, LocalMediaCategory.Type type, C568720MCd materialDataRepository) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(materialDataRepository, "materialDataRepository");
        this.a = lifecycleOwner;
        this.b = type;
        this.c = materialDataRepository;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.d = completableJobSupervisorJob$default;
        this.f = new MutableLiveData<>();
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            if (!this.e) {
                this.e = true;
                Job.DefaultImpls.cancel$default((Job) completableJobSupervisorJob$default, (CancellationException) null, 1, (Object) null);
                onCleared();
                return;
            }
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
