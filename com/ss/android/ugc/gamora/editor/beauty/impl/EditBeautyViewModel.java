package com.ss.android.ugc.gamora.editor.beauty.impl;

import X.C0GU1;
import X.C0S1H;
import X.C1393170mFU;
import X.C1393310mFi;
import X.C1393500mG1;
import X.C693740R2z;
import X.C712410RqG;
import X.C713400Rrr;
import X.C715310Ruw;
import X.InterfaceC718520S0h;
import Y.AObjectS166S0100000_29;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import com.ss.android.ugc.gamora.editor.beauty.bean.EditPageBeautyInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditBeautyViewModel extends JediViewModel<EditBeautyState> implements InterfaceC718520S0h {
    public final C713400Rrr a;
    public final C1393310mFi b;
    public final C1393500mG1 c;
    public Function0<Unit> d;

    @Override // X.InterfaceC718520S0h
    public final void Z40() {
        setState(AFLambdaS387S0000000_29.get$arr$(418));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditBeautyState(null, new C693740R2z());
    }

    @Override // X.InterfaceC718520S0h
    public final boolean Ur() {
        Map<String, Float> beautyValueMap;
        EditPageBeautyInfo editPageBeautyInfo = this.b.LIZJ;
        if (editPageBeautyInfo == null || (beautyValueMap = editPageBeautyInfo.getBeautyValueMap()) == null || beautyValueMap.isEmpty()) {
            return false;
        }
        Iterator<Map.Entry<String, Float>> it = beautyValueMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().floatValue() > 0.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC718520S0h
    public final void g71() {
        C713400Rrr c713400Rrr = this.a;
        LikeSetArrayList<BeautyComposerInfo> paths = this.c.LIZ().LJIIIZ();
        c713400Rrr.getClass();
        Intrinsics.checkNotNullParameter(paths, "paths");
        C0S1H c0s1h = c713400Rrr.LIZ;
        if (c0s1h != null) {
            C715310Ruw.LIZLLL("BtyCompMgr#deleteFilter", c0s1h, new ALambdaS901S0100000_17(paths, (List<String>) 785));
        }
        C1393310mFi c1393310mFi = this.b;
        c1393310mFi.LIZJ = null;
        c1393310mFi.LIZLLL = null;
    }

    @Override // X.InterfaceC718520S0h
    public final void LLIILII(boolean z) {
        setState(new ALambdaS37S0010000_29(true, 28));
    }

    public final void Yk1(List<BeautyComposerInfo> paths) {
        C0S1H c0s1h;
        Intrinsics.checkNotNullParameter(paths, "paths");
        C713400Rrr c713400Rrr = this.a;
        c713400Rrr.getClass();
        if (c713400Rrr.LIZIZ && (c0s1h = c713400Rrr.LIZ) != null) {
            C715310Ruw.LIZLLL("BtyCompMgr#batchAddNodes", c0s1h, new ALambdaS901S0100000_17(paths, (List<String>) 784));
        }
    }

    public final void al1(ComposerBeauty composerBeauty, float f) {
        if (C1393170mFU.LJIIIZ(composerBeauty)) {
            Iterator it = ((ArrayList) C1393170mFU.LJ(composerBeauty, this.c.LIZIZ.LIZ.LJJIIJZLJL())).iterator();
            while (it.hasNext()) {
                ((ComposerBeauty) it.next()).setSelected(false);
            }
            composerBeauty.setSelected(true);
        }
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                if (this.c.LIZIZ.LIZ.LJJII().LJ(composerBeauty, false) && C1393170mFU.LJI(composerBeauty)) {
                    Zk1(composerBeauty.getEffect().getUnzipPath(), itemsBean.getTag(), f / 100.0f);
                }
            }
        }
    }

    public final void Zk1(final String path, final String nodeTag, final float f) {
        C0S1H c0s1h;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        C713400Rrr c713400Rrr = this.a;
        c713400Rrr.getClass();
        if (c713400Rrr.LIZIZ && (c0s1h = c713400Rrr.LIZ) != null) {
            C715310Ruw.LIZLLL("BtyCompMgr#updateComposerNode", c0s1h, new Function1<C712410RqG, Unit>() { // from class: com.ss.android.ugc.gamora.editor.beauty.impl.BeautyComposerManager$updateComposerNode$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C712410RqG c712410RqG) {
                    C712410RqG editorPro = c712410RqG;
                    Intrinsics.checkNotNullParameter(editorPro, "editorPro");
                    editorPro.LJ().LJJIIZ().LIZJ(path, Float.valueOf(f), nodeTag);
                    editorPro.LJ().LJIIIIZZ();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public EditBeautyViewModel(LifecycleOwner owner, C0GU1 effectPlatform, int i, C0S1H c0s1h, EditPageBeautyInfo editPageBeautyInfo, BeautyFilterConfig beautyFilterConfig) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.a = new C713400Rrr(c0s1h);
        C1393310mFi c1393310mFi = new C1393310mFi(editPageBeautyInfo);
        this.b = c1393310mFi;
        C1393500mG1 c1393500mG1 = new C1393500mG1(effectPlatform, i, beautyFilterConfig, c1393310mFi);
        this.c = c1393500mG1;
        BeautyContext.INSTANCE.setIsInProperRegion(true);
        c1393500mG1.LIZIZ.getInitComposerNodes().safeObserve(owner, new AObjectS166S0100000_29(this, 236));
        c1393500mG1.LIZIZ.getDownloadedNodes().safeObserve(owner, new AObjectS166S0100000_29(this, 237));
    }
}
