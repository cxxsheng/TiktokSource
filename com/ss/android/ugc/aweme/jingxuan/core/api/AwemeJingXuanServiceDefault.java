package com.ss.android.ugc.aweme.jingxuan.core.api;

import X.C1090760eNj;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.jingxuan.core.api.praise.JXPraiseTriggerScene;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JingxuanAnchorReeditExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class AwemeJingXuanServiceDefault implements IAwemeJingxuanService {
    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LJII(JXPraiseTriggerScene scene, String enterFrom, String groupId, String authorId) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LJIIJ(String step) {
        Intrinsics.checkNotNullParameter(step, "step");
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final void LJIILJJIL(JXPraiseTriggerScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public void onEvent(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final Map<String, Long> LJ() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final C1090760eNj LJIIL() {
        return new C1090760eNj(0);
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final List<QUIModule> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new QUIModule() { // from class: com.ss.android.ugc.aweme.jingxuan.core.api.AwemeJingXuanServiceDefault$getEmptyQUIModule$1
            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final String moduleName() {
                return "AwemeJingXuanServiceDefault$getEmptyQUIModule$1";
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final QIPresenter presenter() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final int visibility(QModel qModel) {
                return 8;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final View onCreateView(Context context, ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new View(context);
            }
        });
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService
    public final boolean LJIILL() {
        Lazy lazy = JingxuanAnchorReeditExp.LIZ;
        return ((Boolean) JingxuanAnchorReeditExp.LIZ.getValue()).booleanValue();
    }
}
