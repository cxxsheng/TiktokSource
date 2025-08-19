package com.ss.android.ugc.aweme.searcharticle.detail.vm;

import X.C2177108Yc;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* loaded from: classes20.dex */
public final class ArticleDetailLynxVM extends ViewModel {
    public final ConcurrentHashMap<Integer, AnnieXLynxModel> a = new ConcurrentHashMap<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
    }

    public final Map<String, Object> Yk1(Activity activity) {
        DuxWindowAdaptManager.INSTANCE.getClass();
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("isInMultiWindowMode", Boolean.valueOf(DuxWindowAdaptManager.LJIILLIIL(activity))));
        Map<String, Object> pageGlobalPropsByActivity = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(activity);
        if (pageGlobalPropsByActivity != null) {
            mapMutableMapOf.putAll(pageGlobalPropsByActivity);
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.anniex.model.AnnieXLynxModel Zk1(X.C2177108Yc r50) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.searcharticle.detail.vm.ArticleDetailLynxVM.Zk1(X.08Yc):com.bytedance.android.anniex.model.AnnieXLynxModel");
    }

    public final void al1(Context context, C2177108Yc c2177108Yc) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (c2177108Yc == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), HandlerDispatcherKt.from$default(QExecutor.INSTANCE.LIZIZ(), null, 1, null), null, new ArticleDetailLynxVM$preloadLynxModel$1(context, c2177108Yc, this, null), 2, null);
    }
}
