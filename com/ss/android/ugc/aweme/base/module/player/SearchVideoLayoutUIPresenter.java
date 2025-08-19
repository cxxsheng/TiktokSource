package com.ss.android.ugc.aweme.base.module.player;

import X.AbstractC892220Ysb;
import X.C0YHO;
import X.C0YHP;
import X.C0YYD;
import X.C10838045p;
import X.C1181120gjT;
import X.C14HI;
import X.C389501Wo;
import X.C860130Xhw;
import X.C860380XiL;
import X.C860570Xie;
import X.C864710XpK;
import X.C864720XpL;
import X.C864730XpM;
import X.C865390XqQ;
import X.C868440XvL;
import X.InterfaceC861170Xjc;
import X.InterfaceC861180Xjd;
import X.RunnableC861010XjM;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.MixVideoSizeFixForDyLite;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchVideoLayoutUIPresenter extends SearchBasePresenter implements C0YHP {
    public static final /* synthetic */ int p = 0;
    public ViewGroup i;
    public ViewOutlineProvider j;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC861170Xjc f8637m;
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 51);
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 75));
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 50);

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        InterfaceC861170Xjc interfaceC861170Xjc = this.f8637m;
        if (interfaceC861170Xjc != null) {
            interfaceC861170Xjc.LIZJ((Observer) this.n.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C0YHO.d.LIZJ(this);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<Boolean> qLiveData;
        super.X();
        C868440XvL c868440XvLLIZ = C860570Xie.LIZ(getQContext().getUiManager());
        if (c868440XvLLIZ != null && (qLiveData = c868440XvLLIZ.a) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.l);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        Map map;
        InterfaceC861170Xjc interfaceC861170Xjc = this.f8637m;
        if (interfaceC861170Xjc != null) {
            interfaceC861170Xjc.LIZLLL((Observer) this.n.getValue());
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (map = (Map) searchCardParams.H.getValue()) != null) {
            map.clear();
        }
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        c0(aweme, newConfig);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        QLiveData<InterfaceC861170Xjc> qLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            this.i = (ViewGroup) getQuery().find(R.id.lk0).viewNullable();
            ViewGroup viewGroup = this.i;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_post(viewGroup, new RunnableC861010XjM(viewGroup, this, model));
            }
        }
        C0YHO.d.LIZ(this);
        this.k = model.F;
        d0(this.i, model.f8617m);
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 != null) {
            if (SearchUiQualityNativeCardExperiment.LIZ()) {
                viewGroup2.setOutlineProvider(null);
            } else if (this.k) {
                viewGroup2.setOutlineProvider(new C10838045p(viewGroup2.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709fd)));
                viewGroup2.setClipToOutline(true);
            } else {
                viewGroup2.setOutlineProvider(new C10838045p(viewGroup2.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709fc)));
                viewGroup2.setClipToOutline(true);
            }
        }
        C868440XvL c868440XvL = (C868440XvL) getQContext().vmOfManager(C868440XvL.class);
        if (c868440XvL != null && (qLiveData = c868440XvL.b) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.o);
        }
        if (!model.k || !(!SearchIterationCodeSettings.LIZIZ("fix_search_lynx_splayer_top_margin"))) {
            C864720XpL c864720XpL = model.f8615J;
            if (c864720XpL != null) {
                C864730XpM.LJIIJ(C864710XpK.LJFF, c864720XpL.LIZIZ);
            }
            C864720XpL c864720XpL2 = model.f8615J;
            if (c864720XpL2 != null) {
                C864730XpM.LJIIJ(C864710XpK.LJFF, c864720XpL2.LIZJ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lk0);
        if (searchCardParams != null && (viewGroup = this.i) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new RunnableC861010XjM(viewGroup, this, searchCardParams));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void b0(Aweme data, Map dirtyFields) {
        Set set;
        boolean z;
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        super.b0(data, dirtyFields);
        Set set2 = (Set) dirtyFields.get(data);
        if (data.getVideo() != null) {
            Video video = data.getVideo();
            Intrinsics.checkNotNull(video);
            set = (Set) dirtyFields.get(video);
        } else {
            set = null;
        }
        if (set != null && (set.contains("width") || set.contains("height"))) {
            z = true;
        } else {
            z = false;
        }
        if ((set2 != null && set2.contains("text_extra")) || z) {
            c0(data, null);
        }
    }

    public final void c0(Aweme aweme, Configuration configuration) {
        Boolean boolValueOf;
        ViewGroup.LayoutParams layoutParams;
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        C864720XpL c864720XpL;
        Context context = getQContext().context();
        if (aweme == null) {
            return;
        }
        SearchCardParams searchCardParams = this.h;
        Integer numValueOf2 = null;
        if (searchCardParams != null) {
            boolValueOf = Boolean.valueOf(searchCardParams.k);
        } else {
            boolValueOf = null;
        }
        int[] iArrLIZ = Companion.LIZ(context, aweme, configuration, boolValueOf);
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null && (c864720XpL = searchCardParams2.f8615J) != null) {
            c864720XpL.LJIILIIL(iArrLIZ[0]);
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup != null && (layoutParams4 = viewGroup.getLayoutParams()) != null) {
            layoutParams4.width = iArrLIZ[0];
        }
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 != null && (layoutParams3 = viewGroup2.getLayoutParams()) != null) {
            layoutParams3.height = iArrLIZ[1];
        }
        ViewGroup viewGroup3 = this.i;
        if (viewGroup3 != null) {
            viewGroup3.requestLayout();
        }
        SearchCardParams searchCardParams3 = this.h;
        if (searchCardParams3 != null) {
            ViewGroup viewGroup4 = this.i;
            if (viewGroup4 != null && (layoutParams2 = viewGroup4.getLayoutParams()) != null) {
                numValueOf = Integer.valueOf(layoutParams2.width);
            } else {
                numValueOf = null;
            }
            searchCardParams3.i = numValueOf;
        }
        SearchCardParams searchCardParams4 = this.h;
        if (searchCardParams4 != null) {
            ViewGroup viewGroup5 = this.i;
            if (viewGroup5 != null && (layoutParams = viewGroup5.getLayoutParams()) != null) {
                numValueOf2 = Integer.valueOf(layoutParams.height);
            }
            searchCardParams4.j = numValueOf2;
        }
    }

    public final void d0(View view, Aweme aweme) {
        InterfaceC861170Xjc interfaceC861170Xjc;
        List<ImageUrlStruct> list;
        if (view != null && (interfaceC861170Xjc = this.f8637m) != null && aweme != null) {
            Intrinsics.checkNotNull(interfaceC861170Xjc);
            AbstractC892220Ysb abstractC892220YsbLIZ = interfaceC861170Xjc.LIZ();
            Context context = view.getContext();
            if (aweme.isMultiImage() && (list = aweme.images) != null) {
                Intrinsics.checkNotNull(list);
                float f = 1.0f;
                for (ImageUrlStruct imageUrlStruct : list) {
                    Intrinsics.checkNotNullExpressionValue(imageUrlStruct, "next(...)");
                    ImageUrlStruct imageUrlStruct2 = imageUrlStruct;
                    float f2 = (imageUrlStruct2.height * 1.0f) / imageUrlStruct2.width;
                    if (f2 > f) {
                        f = f2;
                    }
                }
            } else {
                Video video = aweme.getVideo();
                if (video != null) {
                    video.getHeight();
                    video.getWidth();
                }
            }
            InterfaceC861170Xjc interfaceC861170Xjc2 = this.f8637m;
            Intrinsics.checkNotNull(interfaceC861170Xjc2);
            InterfaceC861180Xjd interfaceC861180XjdLIZIZ = interfaceC861170Xjc2.LIZIZ();
            Intrinsics.checkNotNull(context);
            abstractC892220YsbLIZ.LIZIZ(C14HI.LIZIZ(context, null, null), context, null);
            abstractC892220YsbLIZ.LIZ(context);
            interfaceC861180XjdLIZIZ.LIZ(view);
        }
    }

    public static final class Companion {
        public static int[] LIZ(Context context, Aweme aweme, Configuration configuration, Boolean bool) {
            int iLIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return new int[]{-2, -2};
            }
            if (MixVideoSizeFixForDyLite.LIZ() && (context instanceof FragmentActivity)) {
                iLIZ = C860130Xhw.LIZ((FragmentActivity) context).Zk1(new ALambdaS546S0200000_21(context, configuration, 10));
            } else {
                iLIZ = C14HI.LIZ(context, configuration);
            }
            if (MixVideoSizeFixForDyLite.LIZ() && (context instanceof FragmentActivity)) {
                C860130Xhw.LIZ((FragmentActivity) context).Yk1(new ALambdaS546S0200000_21(context, configuration, 9));
            } else {
                C14HI.LIZLLL(context, configuration);
            }
            if (C860380XiL.LIZ()) {
                C860380XiL.LIZIZ();
                iLIZ = C860380XiL.LIZJ();
            }
            int iLIZIZ = SearchUiQualityUpgradeHelper.LIZIZ(iLIZ);
            float fDip2Px = iLIZIZ - (UIUtils.dip2Px(context, 16.0f) * 2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[calculateVideoLayoutSize] screenWidth:");
            sb.append(iLIZ);
            sb.append(" containerWidth:");
            sb.append(iLIZIZ);
            sb.append(" availableContentWidth:");
            sb.append(fDip2Px);
            sb.append("  ");
            sb.append(C0YYD.LIZ(aweme));
            C1181120gjT.LIZ("SearchVideoLayoutUIPres", StringBuilderCache.release(sb));
            return C865390XqQ.LIZ(aweme, fDip2Px);
        }
    }
}
