package com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum;

import X.C0LTB;
import X.C547600LSx;
import X.C547610LSy;
import X.C556930Lm4;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class GroupChatSharedAlbumBlockVM extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public String a;
    public int b = 4;
    public final Lazy c;
    public final MutableLiveData d;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
    }

    public GroupChatSharedAlbumBlockVM() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(281));
        this.c = lazy;
        this.d = (MutableLiveData) lazy.getValue();
    }

    public final void Yk1(List<C556930Lm4> list) {
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        IMExtKt.setValueSafely((MutableLiveData) this.c.getValue(), list.subList(0, Math.min(list.size(), this.b)));
    }

    @Subscribe
    public final void onMediaDelete(C547610LSy event) {
        List list;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.a) && (list = (List) ((LiveData) this.c.getValue()).getValue()) != null) {
            for (Object obj : list) {
                if (Intrinsics.areEqual(((C556930Lm4) obj).LJ(), event.LIZIZ)) {
                    if (obj == null) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupChatSharedAlbumBlockVM$loadNetwork$1(this, null), 2, null);
                    return;
                }
            }
        }
    }

    @Subscribe
    public final void onMediaRefresh(C547600LSx event) {
        List<C556930Lm4> listLJFF;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, this.a)) {
            return;
        }
        SharedAlbumEntrancePreloader sharedAlbumEntrancePreloader = SharedAlbumEntrancePreloader.LIZ;
        String convId = String.valueOf(this.a);
        C0LTB c0ltb = event.LIZIZ;
        Intrinsics.checkNotNullParameter(convId, "convId");
        if (c0ltb != null) {
            ((ConcurrentHashMap) SharedAlbumEntrancePreloader.LIZIZ.getValue()).put(convId, c0ltb);
        }
        String convId2 = String.valueOf(this.a);
        Intrinsics.checkNotNullParameter(convId2, "convId");
        C0LTB c0ltb2 = (C0LTB) ((ConcurrentHashMap) SharedAlbumEntrancePreloader.LIZIZ.getValue()).get(convId2);
        if (c0ltb2 != null) {
            listLJFF = c0ltb2.LJFF();
        } else {
            listLJFF = null;
        }
        Yk1(listLJFF);
    }
}
