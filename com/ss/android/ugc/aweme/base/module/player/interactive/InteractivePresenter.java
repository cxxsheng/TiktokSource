package com.ss.android.ugc.aweme.base.module.player.interactive;

import X.AbstractC1665450tKe;
import X.C0Z1W;
import X.C1665280tKN;
import X.C1665380tKX;
import X.C1972707hK;
import X.C227600nX;
import X.C865370XqO;
import X.InterfaceC1665460tKf;
import Y.AObjectS159S0100000_21;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchInteractionStickersWhitelistSettings;
import com.ss.android.ugc.aweme.setting.StickerContainerOptResize;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class InteractivePresenter extends SearchBasePresenter implements InterfaceC1665460tKf {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 100));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 102));
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 85);
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 86);

    /* renamed from: m, reason: collision with root package name */
    public KeepSurfaceTextureView f8645m;
    public View n;

    public final FeedInteractStickerManager d0() {
        return (FeedInteractStickerManager) this.i.getValue();
    }

    @Override // X.InterfaceC1665460tKf
    public final Function1<InteractStickerStruct, Boolean> getInteractStickerFilter() {
        if (C227600nX.LIZ) {
            return AFLambdaS379S0000000_21.get$arr$(3);
        }
        return null;
    }

    @Override // X.InterfaceC1665460tKf
    public final AbstractC1665450tKe LLJJJIL() {
        AbstractC1665450tKe abstractC1665450tKeNewInstanceInteractStickerWidget = C0Z1W.LIZ().newInstanceInteractStickerWidget();
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((WidgetManager) value).load(R.id.l3o, abstractC1665450tKeNewInstanceInteractStickerWidget);
        return abstractC1665450tKeNewInstanceInteractStickerWidget;
    }

    public final void f0() {
        Integer num;
        Integer num2;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (num = searchCardParams.i) != null) {
            int iIntValue = num.intValue();
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null && (num2 = searchCardParams2.j) != null) {
                int iIntValue2 = num2.intValue();
                View view = this.n;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = iIntValue;
                        layoutParams.height = iIntValue2;
                    } else {
                        layoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            }
        }
    }

    public final void c0() {
        Aweme aweme;
        SearchCardParams searchCardParams;
        Aweme aweme2;
        List<InteractStickerStruct> interactStickerStructs;
        FeedInteractStickerManager feedInteractStickerManagerD0 = d0();
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null) {
            aweme = searchCardParams2.f8617m;
        } else {
            aweme = null;
        }
        feedInteractStickerManagerD0.LJIIJJI(aweme);
        d0().LIZ();
        if (StickerContainerOptResize.isOpen() && (searchCardParams = this.h) != null && (aweme2 = searchCardParams.f8617m) != null && (interactStickerStructs = aweme2.getInteractStickerStructs()) != null) {
            for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
                String[] strArr = SearchInteractionStickersWhitelistSettings.LIZ;
                if (SearchInteractionStickersWhitelistSettings.LIZ(Integer.valueOf(interactStickerStruct.getType()))) {
                    if (this.n == null) {
                        d0().LJIIJ(new ALambdaS852S0100000_21(this, 101));
                        return;
                    } else {
                        f0();
                        return;
                    }
                }
            }
        }
    }

    public final void e0() {
        Integer num;
        Integer num2;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (num = searchCardParams.i) != null) {
            int iIntValue = num.intValue();
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null && (num2 = searchCardParams2.j) != null) {
                int iIntValue2 = num2.intValue();
                if (this.f8645m == null) {
                    return;
                }
                float[] fArr = new float[9];
                Matrix matrix = new Matrix();
                KeepSurfaceTextureView keepSurfaceTextureView = this.f8645m;
                if (keepSurfaceTextureView != null) {
                    keepSurfaceTextureView.getTransform(matrix);
                }
                matrix.getValues(fArr);
                float f = fArr[0];
                float f2 = fArr[4];
                float f3 = fArr[2];
                float f4 = fArr[5];
                SearchCardParams searchCardParams3 = this.h;
                String eventType = null;
                if (searchCardParams3 != null) {
                    Aweme aweme = searchCardParams3.f8617m;
                    int i = (int) (iIntValue * f);
                    int i2 = (int) (iIntValue2 * f2);
                    int i3 = (int) f3;
                    int i4 = (int) f4;
                    if (aweme != null) {
                        C1665280tKN c1665280tKN = new C1665280tKN();
                        c1665280tKN.LIZIZ = aweme.getAuthorUid();
                        SearchCardParams searchCardParams4 = this.h;
                        if (searchCardParams4 != null) {
                            eventType = searchCardParams4.getEventType();
                        }
                        c1665280tKN.LIZ = eventType;
                        c1665280tKN.LIZJ = aweme.getAid();
                        c1665280tKN.LIZLLL = C1972707hK.LIZ.LIZIZ(aweme.getRequestId());
                        d0().LJIIJJI(aweme);
                        d0().LIZLLL = new C1665380tKX(i, i2, i3, i4);
                        d0().LJ = c1665280tKN;
                        d0().LJIIIIZZ = false;
                        d0().LIZIZ();
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Aweme aweme;
        QLiveData<Pair<Integer, Integer>> qLiveData;
        QLiveData<Pair<Integer, Integer>> qLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        this.f8645m = (KeepSurfaceTextureView) getQuery().findViewByIdFromParent(R.id._0ff_res_0x7f0aac3f);
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.f2464t) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.k);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.u) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.l);
        }
        FeedInteractStickerManager feedInteractStickerManagerD0 = d0();
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        feedInteractStickerManagerD0.LJIIJJI(aweme);
        d0().LIZJ();
        c0();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void b0(Aweme data, Map dirtyFields) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        Set set = (Set) dirtyFields.get(data);
        if (set != null && set.contains("interaction_stickers")) {
            FeedInteractStickerManager feedInteractStickerManagerD0 = d0();
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams != null) {
                aweme = searchCardParams.f8617m;
            } else {
                aweme = null;
            }
            feedInteractStickerManagerD0.LJIIJJI(aweme);
            d0().LIZJ();
            c0();
        }
    }
}
