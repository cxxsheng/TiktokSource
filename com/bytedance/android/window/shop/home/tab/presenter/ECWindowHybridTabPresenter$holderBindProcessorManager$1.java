package com.bytedance.android.window.shop.home.tab.presenter;

import X.C597660NPl;
import com.bytedance.android.ec.hybrid.list.ability.HolderBindProcessorManager;
import com.bytedance.android.ec.hybrid.list.ability.HolderProcessor;
import com.bytedance.android.ec.hybrid.list.ability.HolderProcessorMgr;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECWindowHybridTabPresenter$holderBindProcessorManager$1 implements HolderBindProcessorManager {
    public C597660NPl a = new C597660NPl();
    public final HolderProcessorMgr b;
    public final HolderProcessorMgr c;

    @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
    public final void release() {
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.HolderBindProcessorManager
    public final HolderProcessorMgr vh() {
        return this.c;
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.HolderBindProcessorManager
    public final HolderProcessorMgr zU() {
        return this.b;
    }

    public ECWindowHybridTabPresenter$holderBindProcessorManager$1(final ECWindowHybridTabPresenter eCWindowHybridTabPresenter) {
        HolderProcessorMgr holderProcessorMgr = new HolderProcessorMgr();
        final ECWindowHybridTabPresenter$holderBindProcessorManager$1$postProcessorMgr$1$1 eCWindowHybridTabPresenter$holderBindProcessorManager$1$postProcessorMgr$1$1 = ECWindowHybridTabPresenter$holderBindProcessorManager$1$postProcessorMgr$1$1.INSTANCE;
        holderProcessorMgr.addProcessors(new HolderProcessor(eCWindowHybridTabPresenter, eCWindowHybridTabPresenter$holderBindProcessorManager$1$postProcessorMgr$1$1) { // from class: X.0NPr
            public final Function2<C597690NPo, String, Unit> LIZ;
            public final /* synthetic */ ECWindowHybridTabPresenter LIZIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(eCWindowHybridTabPresenter$holderBindProcessorManager$1$postProcessorMgr$1$1, "renderCallback");
                this.LIZ = eCWindowHybridTabPresenter$holderBindProcessorManager$1$postProcessorMgr$1$1;
            }

            @Override // com.bytedance.android.ec.hybrid.list.ability.HolderProcessor
            public final void process(BaseViewHolder holder, ECHybridListItemVO eCHybridListItemVO, int i) {
                Object objLIZJ;
                String str;
                C0NPE c0npe;
                WindowV2ProductItemVO windowV2ProductItemVOLIZIZ;
                Map<String, String> map;
                Intrinsics.checkNotNullParameter(holder, "holder");
                String itemId = null;
                if (eCHybridListItemVO != null) {
                    objLIZJ = C0NJI.LIZJ(eCHybridListItemVO);
                } else {
                    objLIZJ = null;
                }
                if (!(objLIZJ instanceof C0NPE) || (c0npe = (C0NPE) objLIZJ) == null || (windowV2ProductItemVOLIZIZ = c0npe.LIZIZ()) == null || (map = windowV2ProductItemVOLIZIZ.q) == null || (str = map.get("request_id")) == null) {
                    str = "";
                }
                if (!StringsKt__StringsKt.isBlank(str)) {
                    WindowHybridTabViewModel windowHybridTabViewModelLLJZIJLIL = this.LIZIZ.LLJZIJLIL();
                    C605410Ni4<String> dataKey = C600270NZm.f;
                    windowHybridTabViewModelLLJZIJLIL.getClass();
                    Intrinsics.checkNotNullParameter(dataKey, "dataKey");
                    windowHybridTabViewModelLLJZIJLIL.l.LIZIZ(dataKey, str);
                }
                Function2<C597690NPo, String, Unit> function2 = this.LIZ;
                C597690NPo c597690NPoEl1 = this.LIZIZ.LLJZIJLIL().el1();
                if (eCHybridListItemVO != null) {
                    itemId = eCHybridListItemVO.getItemId();
                }
                function2.invoke(c597690NPoEl1, itemId);
            }
        });
        holderProcessorMgr.addProcessors(this.a.LJFF);
        this.b = holderProcessorMgr;
        HolderProcessorMgr holderProcessorMgr2 = new HolderProcessorMgr();
        final ECWindowHybridTabPresenter$holderBindProcessorManager$1$preProcessorMgr$1$1 eCWindowHybridTabPresenter$holderBindProcessorManager$1$preProcessorMgr$1$1 = ECWindowHybridTabPresenter$holderBindProcessorManager$1$preProcessorMgr$1$1.INSTANCE;
        holderProcessorMgr2.addProcessors(new HolderProcessor(eCWindowHybridTabPresenter, eCWindowHybridTabPresenter$holderBindProcessorManager$1$preProcessorMgr$1$1) { // from class: X.0NPr
            public final Function2<C597690NPo, String, Unit> LIZ;
            public final /* synthetic */ ECWindowHybridTabPresenter LIZIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(eCWindowHybridTabPresenter$holderBindProcessorManager$1$preProcessorMgr$1$1, "renderCallback");
                this.LIZ = eCWindowHybridTabPresenter$holderBindProcessorManager$1$preProcessorMgr$1$1;
            }

            @Override // com.bytedance.android.ec.hybrid.list.ability.HolderProcessor
            public final void process(BaseViewHolder holder, ECHybridListItemVO eCHybridListItemVO, int i) {
                Object objLIZJ;
                String str;
                C0NPE c0npe;
                WindowV2ProductItemVO windowV2ProductItemVOLIZIZ;
                Map<String, String> map;
                Intrinsics.checkNotNullParameter(holder, "holder");
                String itemId = null;
                if (eCHybridListItemVO != null) {
                    objLIZJ = C0NJI.LIZJ(eCHybridListItemVO);
                } else {
                    objLIZJ = null;
                }
                if (!(objLIZJ instanceof C0NPE) || (c0npe = (C0NPE) objLIZJ) == null || (windowV2ProductItemVOLIZIZ = c0npe.LIZIZ()) == null || (map = windowV2ProductItemVOLIZIZ.q) == null || (str = map.get("request_id")) == null) {
                    str = "";
                }
                if (!StringsKt__StringsKt.isBlank(str)) {
                    WindowHybridTabViewModel windowHybridTabViewModelLLJZIJLIL = this.LIZIZ.LLJZIJLIL();
                    C605410Ni4<String> dataKey = C600270NZm.f;
                    windowHybridTabViewModelLLJZIJLIL.getClass();
                    Intrinsics.checkNotNullParameter(dataKey, "dataKey");
                    windowHybridTabViewModelLLJZIJLIL.l.LIZIZ(dataKey, str);
                }
                Function2<C597690NPo, String, Unit> function2 = this.LIZ;
                C597690NPo c597690NPoEl1 = this.LIZIZ.LLJZIJLIL().el1();
                if (eCHybridListItemVO != null) {
                    itemId = eCHybridListItemVO.getItemId();
                }
                function2.invoke(c597690NPoEl1, itemId);
            }
        });
        holderProcessorMgr2.addProcessors(this.a.LJ);
        this.c = holderProcessorMgr2;
    }
}
