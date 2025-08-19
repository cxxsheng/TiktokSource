package com.ss.android.ugc.aweme.trends.viewModel;

import X.C19902612nF;
import X.C19902712nG;
import Y.AConsumerS127S0100000_40;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.dsp.ILunaApiService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes36.dex */
public final class TrendsDetailAppendPlaylistViewModel extends ViewModel {
    public Disposable a;
    public String b;
    public String c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData e;
    public final MutableLiveData<String> f;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        EventBusWrapper.unregister(this);
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public TrendsDetailAppendPlaylistViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
        this.f = new MutableLiveData<>();
    }

    public final void Yk1() {
        String str = this.b;
        if (str != null && str.length() > 0) {
            Disposable disposableSubscribe = null;
            if (1 != 0) {
                this.d.setValue(Boolean.TRUE);
                ILunaApiService iLunaApiService = (ILunaApiService) ServiceManagerExt.getOrNull(ILunaApiService.class);
                if (iLunaApiService != null) {
                    disposableSubscribe = RxExtKt.io2main(iLunaApiService.LIZ(CollectionsKt__CollectionsJVMKt.listOf(str))).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 220), 74), new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 221), 74));
                }
                this.a = disposableSubscribe;
            }
        }
    }

    public final void Zk1(boolean z) {
        String str;
        String str2 = this.b;
        if (str2 != null && str2.length() > 0 && 1 != 0 && (str = this.c) != null && str.length() > 0) {
            if (z) {
                EventBusWrapper.post(new C19902612nF(str, CollectionsKt__CollectionsJVMKt.listOf(str2)));
            } else {
                EventBusWrapper.post(new C19902712nG(str, CollectionsKt__CollectionsJVMKt.listOf(str2)));
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSongAddedToPlaylist(C19902612nF event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        String str2 = this.c;
        if (str2 != null && Intrinsics.areEqual(event.LIZ, str2) && (str = this.b) != null && CollectionsKt___CollectionsKt.contains(event.LIZIZ, str)) {
            this.d.postValue(Boolean.TRUE);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSongRemovedFromPlaylist(C19902712nG event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        String str2 = this.c;
        if (str2 != null && Intrinsics.areEqual(event.LIZ, str2) && (str = this.b) != null && CollectionsKt___CollectionsKt.contains(event.LIZIZ, str)) {
            this.d.postValue(Boolean.FALSE);
        }
    }
}
