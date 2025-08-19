package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import X.AbstractC881080Yad;
import X.AbstractC892640YtH;
import X.C09CR;
import X.C0CZW;
import X.C0YN4;
import X.C0Z8X;
import X.C1175330ga8;
import X.C867320XtX;
import X.C867370Xtc;
import X.C889600YoN;
import X.C889660YoT;
import X.C889670YoU;
import X.C889700YoX;
import X.C890430Ypi;
import X.C893390YuU;
import X.C893560Yul;
import X.C893960YvP;
import X.InterfaceC867350Xta;
import X.InterfaceC871420Y0j;
import X.InterfaceC886080Yih;
import X.InterfaceC886170Yiq;
import X.InterfaceC886250Yiy;
import X.InterfaceC887440Ykt;
import X.InterfaceC889010YnQ;
import X.InterfaceC889500YoD;
import X.InterfaceC889820Yoj;
import X.InterfaceC889970Yoy;
import X.InterfaceC892650YtI;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchCardStatusTriggerRefactorFirstExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardRecommendForUnQuickCardModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.dynamic.ability.mix.RecommendWordsAbility;
import com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class RecommendWordsAbility extends AbstractC892640YtH implements InterfaceC886250Yiy, InterfaceC886080Yih {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f12102m = 0;
    public boolean c;
    public SearchResultParam d;
    public StaggerRecommendWordsBlock f;
    public View g;
    public FrameLayout.LayoutParams h;
    public QUIManager i;
    public C867320XtX j;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 966));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 965));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 964));

    @Override // X.InterfaceC886250Yiy
    public final void LLLIIL() {
    }

    @Override // X.InterfaceC886250Yiy
    public final Aweme getAwemeInfo() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "recommendWords";
    }

    @Override // X.InterfaceC886250Yiy
    public final SearchResultParam LJJ() {
        return this.d;
    }

    @Override // X.InterfaceC886250Yiy
    public final boolean isAttached() {
        return this.c;
    }

    @Override // X.InterfaceC886250Yiy
    public final int LJIIZILJ() {
        return LLLLLL();
    }

    @Override // X.InterfaceC886250Yiy
    public final int getLayoutPosition() {
        return LLLLLL();
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewRecycled() {
        if (SearchCardStatusTriggerRefactorFirstExp.LIZ()) {
            DynamicTool.LIZJ(new Runnable() { // from class: X.0YoL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ISearchData iSearchData;
                    AbstractC881080Yad cardStatusContext;
                    QLiveData<C886100Yij> qLiveData;
                    IDynamicServerData iDynamicServerData;
                    QUIManager qUIManager = this.a.i;
                    if (qUIManager != null) {
                        qUIManager.unbind(StaggerCardRecommendForUnQuickCardModule.class);
                    }
                    C893960YvP c893960YvP = this.a.b;
                    Object businessData = null;
                    if (c893960YvP != null && (iDynamicServerData = c893960YvP.LIZIZ) != null) {
                        businessData = iDynamicServerData.getBusinessData();
                    }
                    if ((businessData instanceof ISearchData) && (iSearchData = (ISearchData) businessData) != null && (cardStatusContext = iSearchData.getCardStatusContext()) != null && (qLiveData = cardStatusContext.LIZ) != null) {
                        qLiveData.removeObserver((Observer) this.a.l.getValue());
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC886080Yih
    public final PopularRecommendConfig LJJJJZ() {
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        Data data;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null) {
            searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP);
        } else {
            searchDynamicPatchLIZIZ = null;
        }
        if (!(searchDynamicPatchLIZIZ instanceof DynamicCardData) || searchDynamicPatchLIZIZ == null || (data = searchDynamicPatchLIZIZ.getData()) == null) {
            return null;
        }
        return data.getPopularRecommendConfig();
    }

    @Override // X.InterfaceC886080Yih
    public final int LLLLLL() {
        Integer numLIZJ;
        int layoutPosition = LJIJI().getLayoutPosition();
        if (layoutPosition == -1) {
            C893960YvP c893960YvP = this.b;
            if (c893960YvP != null && (numLIZJ = C889660YoT.LIZJ(c893960YvP)) != null) {
                return numLIZJ.intValue();
            }
            return -1;
        }
        return layoutPosition;
    }

    @Override // X.InterfaceC886080Yih
    public final String getAlaSrc() {
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        DynamicCardData dynamicCardData;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null) {
            searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP);
        } else {
            searchDynamicPatchLIZIZ = null;
        }
        if (!(searchDynamicPatchLIZIZ instanceof DynamicCardData) || (dynamicCardData = (DynamicCardData) searchDynamicPatchLIZIZ) == null) {
            return null;
        }
        return dynamicCardData.getAlaSrc();
    }

    @Override // X.InterfaceC886080Yih
    public final String getCardIdInOut() {
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        DynamicCardData dynamicCardData;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null) {
            searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP);
        } else {
            searchDynamicPatchLIZIZ = null;
        }
        if (!(searchDynamicPatchLIZIZ instanceof DynamicCardData) || (dynamicCardData = (DynamicCardData) searchDynamicPatchLIZIZ) == null) {
            return null;
        }
        return dynamicCardData.getCardIdInOut();
    }

    @Override // X.InterfaceC886080Yih
    public final Integer getDocType() {
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        DynamicCardData dynamicCardData;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null) {
            searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP);
        } else {
            searchDynamicPatchLIZIZ = null;
        }
        if (!(searchDynamicPatchLIZIZ instanceof DynamicCardData) || (dynamicCardData = (DynamicCardData) searchDynamicPatchLIZIZ) == null) {
            return null;
        }
        return Integer.valueOf(dynamicCardData.getDocType());
    }

    public final C893560Yul LJIJI() {
        if (LJIIJ() != null) {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            Intrinsics.checkNotNull(interfaceC889820YojLJIIJ);
            InterfaceC889970Yoy interfaceC889970YoyLIZJ = interfaceC889820YojLJIIJ.LIZJ();
            Intrinsics.checkNotNull(interfaceC889970YoyLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.business.vh.GenericDynamicCard");
            return (C893560Yul) interfaceC889970YoyLIZJ;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    @Override // X.InterfaceC886080Yih
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLIIJ() {
        /*
            r6 = this;
            X.0YvP r0 = r6.b
            r5 = 0
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r4 = X.C889660YoT.LIZIZ(r0)
        L9:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData
            if (r0 == 0) goto L5f
            r3 = r4
            com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r3 = (com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData) r3
            if (r3 == 0) goto L60
            int r0 = r3.getDoubleColumnLayoutType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L1a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[isStaggerCard] type:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " dynamicPatch:"
            r1.append(r0)
            if (r4 == 0) goto L5d
            int r0 = r4.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L35:
            r1.append(r0)
            java.lang.String r0 = " dynamicCardData:"
            r1.append(r0)
            if (r3 == 0) goto L47
            int r0 = r3.hashCode()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L47:
            r1.append(r5)
            r0 = 32
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r2 == 0) goto L64
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L64
            r0 = 1
            return r0
        L5d:
            r0 = r5
            goto L35
        L5f:
            r3 = r5
        L60:
            r2 = r5
            goto L1a
        L62:
            r4 = r5
            goto L9
        L64:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.ability.mix.RecommendWordsAbility.LJJLIIJ():boolean");
    }

    @Override // X.InterfaceC886080Yih
    public final Aweme getAweme() {
        List<Aweme> awemeList;
        int iIntValue;
        int size;
        Integer num;
        Integer num2;
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP)) != null) {
            awemeList = searchDynamicPatchLIZIZ.getAwemeList();
        } else {
            awemeList = null;
        }
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        int iIntValue2 = 0;
        if (dynamicCardContextLJIIJJI != null && (num2 = (Integer) dynamicCardContextLJIIJJI.LIZ("extra_value_aweme_index")) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        if (awemeList != null) {
            size = awemeList.size();
        } else {
            size = 0;
        }
        if (iIntValue >= size || awemeList == null) {
            return null;
        }
        DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
        if (dynamicCardContextLJIIJJI2 != null && (num = (Integer) dynamicCardContextLJIIJJI2.LIZ("extra_value_aweme_index")) != null) {
            iIntValue2 = num.intValue();
        }
        return awemeList.get(iIntValue2);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef  */
    @Override // X.InterfaceC886080Yih
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C877220YMr LJJJLZIJ() {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.ability.mix.RecommendWordsAbility.LJJJLZIJ():X.0YMr");
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.f;
        if (staggerRecommendWordsBlock != null) {
            staggerRecommendWordsBlock.LJII();
        }
        this.c = true;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = false;
    }

    public static Integer LJIJJ(Object obj) {
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Long) {
            return Integer.valueOf((int) ((Number) obj).longValue());
        }
        if (obj instanceof Double) {
            return Integer.valueOf((int) ((Number) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return Integer.valueOf((int) ((Number) obj).floatValue());
        }
        return null;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(final C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            if (SearchCardStatusTriggerRefactorFirstExp.LIZ()) {
                DynamicTool.LIZJ(new Runnable() { // from class: X.0YoK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DynamicDocument dynamicDocument;
                        C893390YuU c893390YuU;
                        Fragment fragment;
                        QLiveData<C886100Yij> qLiveData;
                        ISearchData iSearchData;
                        Object businessData = cardData.LIZIZ.getBusinessData();
                        AbstractC881080Yad cardStatusContext = null;
                        if ((businessData instanceof ISearchData) && (iSearchData = (ISearchData) businessData) != null) {
                            cardStatusContext = iSearchData.getCardStatusContext();
                        }
                        DynamicCardContext dynamicCardContextLJIIJJI = this.LJIIJJI();
                        if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null && (c893390YuU = dynamicDocument.c) != null && (fragment = c893390YuU.LJIIIZ) != null) {
                            RecommendWordsAbility recommendWordsAbility = this;
                            if (cardStatusContext != null && (qLiveData = cardStatusContext.LIZ) != null) {
                                qLiveData.observe(fragment, (Observer) recommendWordsAbility.l.getValue());
                            }
                        }
                    }
                });
            }
            LJIILL(cardData, null, true);
        } else {
            StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.f;
            if (staggerRecommendWordsBlock != null) {
                staggerRecommendWordsBlock.LJI(null);
            }
        }
        this.d = (SearchResultParam) C889670YoU.LIZIZ(cardData, "search_result_params");
    }

    public final void LJIL(AnnieXLynxView annieXLynxView, C890430Ypi c890430Ypi) {
        View view = this.g;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c890430Ypi, view);
            this.g = null;
            FrameLayout.LayoutParams layoutParams = this.h;
            if (layoutParams != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(annieXLynxView, layoutParams);
            }
        }
    }

    public final void LJJI(int i, Map<?, ?> map, Map<?, ?> map2) {
        QLiveData<C867370Xtc> qLiveData;
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            C867320XtX c867320XtX = this.j;
            if (c867320XtX != null && (qLiveData = c867320XtX.a) != null) {
                qLiveData.postValue(new C867370Xtc(i, map, map2, true));
                return;
            }
            return;
        }
        StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.f;
        if (staggerRecommendWordsBlock == null) {
            return;
        }
        staggerRecommendWordsBlock.LJIIJJI(i, map, map2, true);
    }

    public final void LJIILL(C893960YvP c893960YvP, C889600YoN c889600YoN, boolean z) {
        Object businessData;
        AbstractC881080Yad cardStatusContext;
        DynamicDocument dynamicDocument;
        C893390YuU c893390YuU;
        Fragment fragment;
        ISearchData iSearchData;
        IDynamicServerData iDynamicServerData;
        SearchResultParam searchResultParam;
        SearchCardStaggerModel searchCardStaggerModel = (SearchCardStaggerModel) this.k.getValue();
        if (searchCardStaggerModel != null) {
            searchCardStaggerModel.LJI(getAweme());
        }
        FragmentActivity activity = null;
        if (searchCardStaggerModel != null) {
            if (c893960YvP != null) {
                searchResultParam = (SearchResultParam) C889670YoU.LIZIZ(c893960YvP, "search_result_params");
            } else {
                searchResultParam = null;
            }
            searchCardStaggerModel.f9458X = searchResultParam;
            searchCardStaggerModel.f9459Y = new ALambdaS852S0100000_21(this, 963);
            searchCardStaggerModel.P0 = (SearchRecomWordModel) this.e.getValue();
            searchCardStaggerModel.V0 = z;
        }
        if (c889600YoN != null) {
            if (searchCardStaggerModel != null) {
                searchCardStaggerModel.v1 = c889600YoN;
                searchCardStaggerModel.x1 = new InterfaceC867350Xta() { // from class: X.0YoQ
                    @Override // X.InterfaceC867350Xta
                    public final PopularRecommendConfig LJJJJZ() {
                        return this.LIZ.LJJJJZ();
                    }

                    @Override // X.InterfaceC867350Xta
                    public final C877220YMr LJJJLZIJ() {
                        return this.LIZ.LJJJLZIJ();
                    }

                    @Override // X.InterfaceC867350Xta
                    public final boolean LJJLIIJ() {
                        return this.LIZ.LJJLIIJ();
                    }

                    @Override // X.InterfaceC867350Xta
                    public final String getAlaSrc() {
                        return this.LIZ.getAlaSrc();
                    }

                    @Override // X.InterfaceC867350Xta
                    public final String getCardIdInOut() {
                        return this.LIZ.getCardIdInOut();
                    }

                    @Override // X.InterfaceC867350Xta
                    public final Integer getDocType() {
                        return this.LIZ.getDocType();
                    }
                };
            }
        } else if (searchCardStaggerModel != null) {
            searchCardStaggerModel.x1 = new InterfaceC867350Xta() { // from class: X.0YoQ
                @Override // X.InterfaceC867350Xta
                public final PopularRecommendConfig LJJJJZ() {
                    return this.LIZ.LJJJJZ();
                }

                @Override // X.InterfaceC867350Xta
                public final C877220YMr LJJJLZIJ() {
                    return this.LIZ.LJJJLZIJ();
                }

                @Override // X.InterfaceC867350Xta
                public final boolean LJJLIIJ() {
                    return this.LIZ.LJJLIIJ();
                }

                @Override // X.InterfaceC867350Xta
                public final String getAlaSrc() {
                    return this.LIZ.getAlaSrc();
                }

                @Override // X.InterfaceC867350Xta
                public final String getCardIdInOut() {
                    return this.LIZ.getCardIdInOut();
                }

                @Override // X.InterfaceC867350Xta
                public final Integer getDocType() {
                    return this.LIZ.getDocType();
                }
            };
        }
        if (SearchCardStatusTriggerRefactorFirstExp.LIZ()) {
            if (c893960YvP != null && (iDynamicServerData = c893960YvP.LIZIZ) != null) {
                businessData = iDynamicServerData.getBusinessData();
            } else {
                businessData = null;
            }
            if ((businessData instanceof ISearchData) && (iSearchData = (ISearchData) businessData) != null) {
                cardStatusContext = iSearchData.getCardStatusContext();
            } else {
                cardStatusContext = null;
            }
            C867320XtX c867320XtX = this.j;
            if (c867320XtX != null) {
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null && (c893390YuU = dynamicDocument.c) != null && (fragment = c893390YuU.LJIIIZ) != null) {
                    activity = fragment.getActivity();
                }
                c867320XtX.Yk1(cardStatusContext, activity);
            }
        }
        QUIManager qUIManager = this.i;
        if (qUIManager != null) {
            qUIManager.bind(StaggerCardRecommendForUnQuickCardModule.class, searchCardStaggerModel);
        }
    }

    public final void LJIILLIIL(Context context, AnnieXLynxView annieXLynxView, C890430Ypi c890430Ypi) {
        String strLIZIZ;
        this.h = new FrameLayout.LayoutParams(annieXLynxView.getLayoutParams());
        int width = annieXLynxView.getWidth();
        int height = annieXLynxView.getHeight();
        if (this.g == null) {
            ViewStub viewStub = new ViewStub(context);
            viewStub.setId(R.id.c4u);
            SceneContextHookUtil.setViewInvokePoint(viewStub, "com.ss.android.ugc.aweme.search.dynamic.ability.mix.RecommendWordsAbility.createBulletExpandView()");
            LinearLayout linearLayout = new LinearLayout(context);
            this.g = linearLayout;
            Intrinsics.checkNotNull(linearLayout, "null cannot be cast to non-null type android.widget.LinearLayout");
            linearLayout.setOrientation(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            linearLayout.addView(new View(context), new FrameLayout.LayoutParams(annieXLynxView.getWidth(), annieXLynxView.getHeight()));
            linearLayout.addView(viewStub);
            ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = (int) UIUtils.dip2Px(viewStub.getContext(), 8.0f);
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, layoutParams2);
            if (C0Z8X.LIZ(context)) {
                strLIZIZ = C889700YoX.LIZ.LIZ();
            } else {
                strLIZIZ = C889700YoX.LIZ.LIZIZ();
            }
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085455);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                drawable.mutate();
                if (strLIZIZ == null) {
                    strLIZIZ = "0";
                }
                DrawableCompat.setTint(drawable, C1175330ga8.LJ(strLIZIZ));
            } else {
                drawable = null;
            }
            linearLayout.setBackground(drawable);
        }
        ViewGroup.LayoutParams layoutParams3 = annieXLynxView.getLayoutParams();
        layoutParams3.width = width;
        layoutParams3.height = height;
        c890430Ypi.addView(this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0YoN] */
    public static void LJIJJLI(final RecommendWordsAbility recommendWordsAbility, View view, boolean z, int i) {
        final AnnieXLynxView annieXLynxViewLIZLLL;
        SearchRecomWordModel searchRecomWordModel;
        InterfaceC889010YnQ interfaceC889010YnQ;
        if ((i & 1) != 0) {
            view = recommendWordsAbility.LJIJI().itemView;
        }
        recommendWordsAbility.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        final View viewLIZIZ = C0YN4.LIZIZ(view);
        final C893560Yul c893560YulLJIJI = recommendWordsAbility.LJIJI();
        DynamicCardContext dynamicCardContextLJIIJJI = recommendWordsAbility.LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && (interfaceC889010YnQ = dynamicCardContextLJIIJJI.o) != null) {
            annieXLynxViewLIZLLL = interfaceC889010YnQ.LIZLLL();
        } else {
            annieXLynxViewLIZLLL = null;
        }
        if (viewLIZIZ instanceof C890430Ypi) {
            View view2 = recommendWordsAbility.g;
            if (view2 != null && view2.getVisibility() == 0) {
                return;
            }
            if (annieXLynxViewLIZLLL != null) {
                C890430Ypi c890430Ypi = (C890430Ypi) viewLIZIZ;
                recommendWordsAbility.LJIL(annieXLynxViewLIZLLL, c890430Ypi);
                Context context = c890430Ypi.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                recommendWordsAbility.LJIILLIIL(context, annieXLynxViewLIZLLL, c890430Ypi);
            }
            if (SearchStaggerRecommendQuickExp.LIZ()) {
                if (recommendWordsAbility.i == null && recommendWordsAbility.e.getValue() != null) {
                    QUIManager qUIManager = new QUIManager();
                    recommendWordsAbility.i = qUIManager;
                    recommendWordsAbility.j = (C867320XtX) C09CR.LIZ(qUIManager, C867320XtX.class);
                    QUIManager qUIManager2 = recommendWordsAbility.i;
                    if (qUIManager2 != null) {
                        StaggerCardRecommendForUnQuickCardModule staggerCardRecommendForUnQuickCardModule = new StaggerCardRecommendForUnQuickCardModule(viewLIZIZ);
                        Context context2 = viewLIZIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        qUIManager2.init((QUIModule) staggerCardRecommendForUnQuickCardModule, context2, true);
                    }
                }
                recommendWordsAbility.LJIILL(recommendWordsAbility.b, new InterfaceC886170Yiq() { // from class: X.0YoN
                    @Override // X.InterfaceC886170Yiq
                    public final void LIZ(int i2, boolean z2) {
                        AnnieXLynxView annieXLynxView = annieXLynxViewLIZLLL;
                        if (annieXLynxView != null) {
                            C893560Yul c893560Yul = c893560YulLJIJI;
                            RecommendWordsAbility recommendWordsAbility2 = recommendWordsAbility;
                            View view3 = viewLIZIZ;
                            if (z2 && c893560Yul.getAdapterPosition() == i2) {
                                View view4 = recommendWordsAbility2.g;
                                if (view4 == null || view4.getParent() == null) {
                                    Context context3 = annieXLynxView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                    recommendWordsAbility2.LJIILLIIL(context3, annieXLynxView, (C890430Ypi) view3);
                                    return;
                                }
                                return;
                            }
                            recommendWordsAbility2.LJIL(annieXLynxView, (C890430Ypi) view3);
                        }
                    }
                }, false);
                return;
            }
            if (recommendWordsAbility.f == null && (searchRecomWordModel = (SearchRecomWordModel) recommendWordsAbility.e.getValue()) != null) {
                recommendWordsAbility.f = new StaggerRecommendWordsBlock(viewLIZIZ, searchRecomWordModel, recommendWordsAbility);
            }
            StaggerRecommendWordsBlock staggerRecommendWordsBlock = recommendWordsAbility.f;
            if (staggerRecommendWordsBlock != null) {
                staggerRecommendWordsBlock.LJI(null);
            }
            StaggerRecommendWordsBlock staggerRecommendWordsBlock2 = recommendWordsAbility.f;
            if (staggerRecommendWordsBlock2 == null) {
                return;
            }
            staggerRecommendWordsBlock2.LJFF = new InterfaceC886170Yiq() { // from class: X.0YoO
                @Override // X.InterfaceC886170Yiq
                public final void LIZ(int i2, boolean z2) {
                    AnnieXLynxView annieXLynxView = annieXLynxViewLIZLLL;
                    if (annieXLynxView != null) {
                        C893560Yul c893560Yul = c893560YulLJIJI;
                        RecommendWordsAbility recommendWordsAbility2 = recommendWordsAbility;
                        View view3 = viewLIZIZ;
                        if (z2 && c893560Yul.getAdapterPosition() == i2) {
                            View view4 = recommendWordsAbility2.g;
                            if (view4 == null || view4.getParent() == null) {
                                Context context3 = annieXLynxView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                recommendWordsAbility2.LJIILLIIL(context3, annieXLynxView, (C890430Ypi) view3);
                                return;
                            }
                            return;
                        }
                        recommendWordsAbility2.LJIL(annieXLynxView, (C890430Ypi) view3);
                    }
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJ(RecommendWordsAbility recommendWordsAbility, Map map, Map map2, int i, C0CZW c0czw, int i2) {
        InterfaceC892650YtI interfaceC892650YtI;
        Integer numLIZJ;
        InterfaceC871420Y0j interfaceC871420Y0j;
        DynamicDocument dynamicDocument;
        JSONObject jSONObject = null;
        if ((i2 & 1) != 0) {
            map = null;
        }
        if ((i2 & 2) != 0) {
            map2 = null;
        }
        if ((i2 & 4) != 0) {
            i = 2;
        }
        if ((i2 & 8) != 0) {
            c0czw = null;
        }
        C893560Yul c893560YulLJIJI = recommendWordsAbility.LJIJI();
        if (recommendWordsAbility.LJIIJJI() != null) {
            DynamicCardContext dynamicCardContextLJIIJJI = recommendWordsAbility.LJIIJJI();
            if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null) {
                interfaceC892650YtI = dynamicDocument.d;
            } else {
                interfaceC892650YtI = null;
            }
            Intrinsics.checkNotNull(interfaceC892650YtI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.base.IHostControllerDelegate");
            InterfaceC889500YoD interfaceC889500YoD = (InterfaceC889500YoD) interfaceC892650YtI;
            C893960YvP c893960YvP = recommendWordsAbility.b;
            if (c893960YvP != null && (numLIZJ = C889660YoT.LIZJ(c893960YvP)) != null) {
                int iIntValue = numLIZJ.intValue();
                if (i != 1) {
                    if (i == 2) {
                        View itemView = c893560YulLJIJI.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        LJIJJLI(recommendWordsAbility, itemView, false, 2);
                        recommendWordsAbility.LJJI(iIntValue, map, map2);
                        return;
                    }
                    return;
                }
                InterfaceC887440Ykt interfaceC887440YktLIZJ = interfaceC889500YoD.LIZJ(iIntValue);
                if (!(interfaceC887440YktLIZJ instanceof InterfaceC871420Y0j) || (interfaceC871420Y0j = (InterfaceC871420Y0j) interfaceC887440YktLIZJ) == null) {
                    return;
                }
                PopularRecommendEvent popularRecommendEvent = PopularRecommendEvent.LYNX_REQUEST;
                if (c0czw != null) {
                    jSONObject = c0czw.LIZ;
                }
                interfaceC871420Y0j.onEvent(popularRecommendEvent, jSONObject);
                return;
            }
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }
}
