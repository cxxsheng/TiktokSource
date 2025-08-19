package com.ss.android.ugc.closefriends.editor.brush;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes6.dex */
public final class BrushEditViewModel extends ViewModel implements CoroutineScope {
    public final CoroutineContext a = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(415));
    public final MutableLiveData<MomentShootInfo> c = new MutableLiveData<>();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    public BrushEditViewModel() {
        new MutableLiveData();
    }
}
