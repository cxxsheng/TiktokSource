package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C098S;
import X.C0LRZ;
import X.C0M64;
import X.C10JL;
import X.C546820LPx;
import X.InterfaceC410620Fwf;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class FavTabVideoManageViewModel extends ViewModel implements C10JL, InterfaceC410620Fwf {
    public final C0M64 a;
    public final C0M64 b;
    public FavAwemeModel c;

    @Override // X.C10JL
    public final Aweme G4() {
        return null;
    }

    @Override // X.C10JL
    public final int P8() {
        return 0;
    }

    @Override // X.C10JL
    public final C0M64 Mz0() {
        return this.b;
    }

    public FavTabVideoManageViewModel() {
        C0M64 c0m64 = new C0M64();
        this.a = c0m64;
        this.b = c0m64;
    }

    @Override // X.C10JL
    public final List<Aweme> getItems() {
        List<Aweme> items;
        FavAwemeModel favAwemeModel = this.c;
        if (favAwemeModel == null || (items = favAwemeModel.getItems()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return items;
    }

    @Override // X.C10JL
    public final void onDestroy() {
        this.a.setValue(null);
        FavAwemeModel favAwemeModel = this.c;
        if (favAwemeModel != null) {
            favAwemeModel.clearNotifyListener(this);
        }
        this.c = null;
    }

    @Override // X.C10JL
    public final boolean hasMore() {
        Boolean boolValueOf;
        FavAwemeModel favAwemeModel = this.c;
        if (favAwemeModel != null) {
            boolValueOf = Boolean.valueOf(favAwemeModel.isHasMore());
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // X.C10JL
    public final void LJJIIJZLJL() {
        FavAwemeModel favAwemeModel = this.c;
        if (favAwemeModel != null && !favAwemeModel.isLoading()) {
            favAwemeModel.sendRequest(1);
            this.a.setValue(new C0LRZ(LoadStatus.LOADING, favAwemeModel.getItems(), 12));
        }
    }

    @Override // X.C10JL
    public final void loadMore() {
        FavAwemeModel favAwemeModel = this.c;
        if (favAwemeModel != null && !favAwemeModel.isLoading()) {
            favAwemeModel.sendRequest(4);
            this.a.setValue(new C0LRZ(LoadStatus.LOADING_MORE, favAwemeModel.getItems(), 12));
        }
    }

    @Override // X.InterfaceC410620Fwf
    public final void onSuccess() {
        C0LRZ c0lrz;
        FavAwemeModel favAwemeModel = this.c;
        if (favAwemeModel == null) {
            return;
        }
        int listQueryType = favAwemeModel.getListQueryType();
        if (listQueryType != 1) {
            if (listQueryType != 4) {
                c0lrz = new C0LRZ(LoadStatus.DEFAULT, favAwemeModel.getItems(), 12);
            } else {
                c0lrz = new C0LRZ(LoadStatus.LOADING_MORE_SUCCESS, favAwemeModel.getItems(), 12);
            }
        } else if (favAwemeModel.isDataEmpty()) {
            c0lrz = new C0LRZ(LoadStatus.EMPTY, favAwemeModel.getItems(), 12);
        } else {
            c0lrz = new C0LRZ(LoadStatus.SUCCESS, favAwemeModel.getItems(), 12);
        }
        this.a.setValue(c0lrz);
    }

    @Override // X.C10JL
    public final void aH(List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        FavAwemeModel favAwemeModel = this.c;
        if (favAwemeModel == null) {
            return;
        }
        this.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE, null, 14));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain().plus(new C546820LPx(CoroutineExceptionHandler.Key, this, data)), null, new FavTabVideoManageViewModel$deleteData$2(this, favAwemeModel, data, null), 2, null);
    }

    @Override // X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        C0LRZ c0lrz;
        FavAwemeModel favAwemeModel = this.c;
        if (favAwemeModel == null) {
            return;
        }
        int listQueryType = favAwemeModel.getListQueryType();
        if (listQueryType != 1) {
            if (listQueryType != 4) {
                c0lrz = new C0LRZ(LoadStatus.DEFAULT, favAwemeModel.getItems(), 12);
            } else {
                c0lrz = new C0LRZ(LoadStatus.LOADING_MORE_FAILED, favAwemeModel.getItems(), 12);
            }
        } else if (favAwemeModel.isDataEmpty()) {
            c0lrz = new C0LRZ(LoadStatus.EMPTY, favAwemeModel.getItems(), 12);
        } else {
            c0lrz = new C0LRZ(LoadStatus.FAILED, favAwemeModel.getItems(), 12);
        }
        this.a.setValue(c0lrz);
    }
}
