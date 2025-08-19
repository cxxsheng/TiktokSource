package com.ss.android.ugc.aweme.search.dynamic.business;

import X.AbstractC892220Ysb;
import X.C0YHP;
import X.C1181120gjT;
import X.C1211300hW9;
import X.C14HI;
import X.C860140Xhx;
import X.C860160Xhz;
import X.C883510YeY;
import X.C887530Yl2;
import X.C889660YoT;
import X.C889670YoU;
import X.C892310Ysk;
import X.C892360Ysp;
import X.C893960YvP;
import X.C896300YzB;
import X.C899050Z8q;
import X.C901003Xh;
import X.C938603ev;
import X.InterfaceC861170Xjc;
import X.InterfaceC893460Yub;
import android.content.Context;
import android.content.res.Configuration;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.absettings.DynamicCardMarginRefactorAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchMarginHorizontalAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchPaddingHorizontalAB;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public class GenericCardLayoutProvider extends C892360Ysp implements C0YHP, InterfaceC893460Yub {
    public final Context b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final FragmentActivity f;
    public final Lazy g;

    public void LJIIJ(DynamicCardEngine cardEngine, int i, int i2) {
        Intrinsics.checkNotNullParameter(cardEngine, "cardEngine");
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
    }

    public int LJI(DynamicCardContext cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Boolean boolLIZIZ = C892310Ysk.LIZIZ(cardContext);
        if (boolLIZIZ != null && !boolLIZIZ.booleanValue()) {
            return -2;
        }
        if (this.f != null) {
            return LJII(cardContext, null);
        }
        return -1;
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Iterator<Object> it = this.a.LIZJ().iterator();
        while (it.hasNext()) {
            LIZLLL(it.next(), newConfig);
        }
    }

    @Override // X.C892360Ysp, X.InterfaceC893320YuN
    public int LIZIZ(DynamicCardContext cardContext) {
        float screenWidth;
        AbstractC892220Ysb abstractC892220YsbLIZ;
        AbstractC892220Ysb abstractC892220YsbLIZ2;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        if (this.c && C1211300hW9.LJ(cardContext.a)) {
            int iPx2dp = UnitUtils.px2dp(C896300YzB.LIZ);
            InterfaceC861170Xjc interfaceC861170XjcLIZ = C892310Ysk.LIZ(cardContext);
            if (interfaceC861170XjcLIZ != null && (abstractC892220YsbLIZ2 = interfaceC861170XjcLIZ.LIZ()) != null && abstractC892220YsbLIZ2.LIZIZ == 2) {
                return (iPx2dp - ((int) abstractC892220YsbLIZ2.LIZJ)) / 2;
            }
            return iPx2dp;
        }
        InterfaceC861170Xjc interfaceC861170XjcLIZ2 = C892310Ysk.LIZ(cardContext);
        if (interfaceC861170XjcLIZ2 != null && (abstractC892220YsbLIZ = interfaceC861170XjcLIZ2.LIZ()) != null) {
            screenWidth = abstractC892220YsbLIZ.LIZIZ(LJII(cardContext, null), cardContext.a, null);
        } else {
            screenWidth = UIUtils.getScreenWidth(cardContext.a);
        }
        return SearchTools.LJJ(screenWidth);
    }

    public boolean LJIIIZ(C893960YvP cardData) {
        boolean z;
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        if (ABManager.getInstance().getIntValue(true, "search_double_column_lynx_card_width_fix", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DynamicCardData dynamicCardDataLIZ = C889660YoT.LIZ(cardData);
            if (dynamicCardDataLIZ != null && dynamicCardDataLIZ.getLayoutType() == 2) {
                return true;
            }
            return false;
        }
        MultiColumnViewModel multiColumnViewModel = (MultiColumnViewModel) this.g.getValue();
        if (multiColumnViewModel != null && (nextLiveDataFl1 = multiColumnViewModel.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null && value.LIZ == 2) {
            return true;
        }
        return false;
    }

    public boolean LJIIJJI(DynamicCardEngine dynamicCardEngine) {
        String schema;
        C893960YvP c893960YvP;
        DynamicPatch dynamicPatch;
        if ((!SearchIterationCodeSettings.LIZIZ("fix_pad_1")) && C1211300hW9.LIZLLL()) {
            Boolean boolValueOf = null;
            if (dynamicCardEngine != null && (c893960YvP = dynamicCardEngine.c) != null && (dynamicPatch = (DynamicPatch) C889670YoU.LIZ(c893960YvP)) != null) {
                schema = dynamicPatch.getSchema();
                if (schema != null) {
                    boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "adapt_dynamic_size", false, 2, (Object) null));
                }
            } else {
                schema = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[pad1fix] schemaOk:");
            sb.append(boolValueOf);
            sb.append(" schema:");
            sb.append(schema);
            C1181120gjT.LIZ("GenericCardLayoutProvid", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    public int LJIIIIZZ(C893960YvP cardData) {
        SearchCardUiInfo uiInfo;
        int i;
        Map<String, ? extends Object> map;
        float fLIZ;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Context context = this.b;
        DynamicCardData dynamicCardData = (DynamicCardData) C889670YoU.LIZ(cardData);
        Object obj = null;
        if (dynamicCardData != null) {
            uiInfo = dynamicCardData.getUiInfo();
        } else {
            uiInfo = null;
        }
        if (C889670YoU.LIZIZ(cardData, "searchBgConfig") != null && uiInfo != null && uiInfo.isInRectangleBackground() == 1) {
            if ((!SearchIterationCodeSettings.LIZIZ("fix_lynx_card_width_margin")) && DoubleColumnExperienceOptimize.LIZJ()) {
                fLIZ = C901003Xh.LIZ(4.0f);
            } else {
                fLIZ = C938603ev.LIZ(8);
            }
            i = (int) fLIZ;
        } else {
            i = 0;
        }
        float fFloatValue = 0.0f;
        if (SearchUiQualityUpgradeHelper.LIZLLL(dynamicCardData) && SearchUiQualityUpgradeHelper.LJI(context, uiInfo) && DoubleColumnExperienceOptimize.LIZJ()) {
            if (SearchMarginHorizontalAB.LIZ()) {
                if (((Boolean) SearchPaddingHorizontalAB.LIZ.getValue()).booleanValue() && (map = cardData.LJ) != null) {
                    Object obj2 = map.get("render_padding_start");
                    if (obj2 instanceof Float) {
                        obj = obj2;
                    }
                    Float f = (Float) obj;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    }
                }
                return ((int) C938603ev.LIZ(C887530Yl2.LIZJ(uiInfo))) + ((int) fFloatValue);
            }
            return (int) C901003Xh.LIZ(4.0f);
        }
        if ((!(!SearchIterationCodeSettings.LIZIZ("fix_search_lynx_card_margin")) || !NewHubbleHomePageSearchPlan.LIZ()) && (dynamicCardData == null || !dynamicCardData.isFromAI())) {
            return i;
        }
        Map<String, ? extends Object> map2 = cardData.LJ;
        if (map2 != null) {
            Object obj3 = map2.get("render_container_gap");
            if (obj3 instanceof Float) {
                obj = obj3;
            }
            Float f2 = (Float) obj;
            if (f2 != null) {
                fFloatValue = f2.floatValue();
            }
        }
        return (int) (fFloatValue / 2.0d);
    }

    public void LIZLLL(Object obj, Configuration newConfig) {
        DynamicCardEngine dynamicCardEngine;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if ((obj instanceof DynamicCardEngine) && (dynamicCardEngine = (DynamicCardEngine) obj) != null) {
            LJIIL(dynamicCardEngine, newConfig.screenWidthDp);
        }
    }

    public int LJII(DynamicCardContext cardContext, Integer num) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        return C14HI.LIZIZ(cardContext.a, num, new ALambdaS494S0200000_21(cardContext, this, 55));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericCardLayoutProvider(Context context, DynamicDocument document) {
        super(document);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(document, "document");
        this.b = context;
        ((List) document.k.getValue()).add(new WeakReference(this));
        ((List) document.f12105m.getValue()).add(this);
        this.c = C899050Z8q.LIZ;
        this.d = C860140Xhx.LIZ();
        this.e = MixMultiColumnExperiment.LIZIZ;
        Lazy lazy = SearchTools.LIZ;
        this.f = SearchTools.LJIIIIZZ(context);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 969));
    }

    public final int LJ(DynamicCardEngine cardEngine, int i) {
        AbstractC892220Ysb abstractC892220YsbLIZ;
        DynamicCardData dynamicCardDataLIZ;
        SearchCardUiInfo uiInfo;
        Intrinsics.checkNotNullParameter(cardEngine, "cardEngine");
        int iLJII = LJII(cardEngine.a, Integer.valueOf(SearchDensityTool.LIZ(i)));
        C893960YvP c893960YvP = cardEngine.c;
        int iLIZIZ = 0;
        Integer numValueOf = null;
        if (((Boolean) DynamicCardMarginRefactorAB.LIZ.getValue()).booleanValue() && c893960YvP != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) != null && (uiInfo = dynamicCardDataLIZ.getUiInfo()) != null && uiInfo.getMarginStart() != null && c893960YvP != null) {
            numValueOf = Integer.valueOf(LJIIIIZZ(c893960YvP));
        }
        InterfaceC861170Xjc interfaceC861170XjcLIZ = C892310Ysk.LIZ(cardEngine.a);
        if (interfaceC861170XjcLIZ == null || (abstractC892220YsbLIZ = interfaceC861170XjcLIZ.LIZ()) == null || (iLIZIZ = (int) abstractC892220YsbLIZ.LIZIZ(iLJII, this.b, numValueOf)) <= 0) {
            if (c893960YvP != null) {
                return (iLJII - LJIIIIZZ(c893960YvP)) - LJIIIIZZ(c893960YvP);
            }
            return iLIZIZ;
        }
        return iLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int LJFF(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r6, X.C893960YvP r7) {
        /*
            r5 = this;
            java.lang.String r0 = "cardContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "cardData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0Xjc r0 = X.C892310Ysk.LIZ(r6)
            r4 = 0
            if (r0 == 0) goto L3b
            X.0Ysb r1 = r0.LIZ()
        L15:
            java.lang.Boolean r0 = X.C892310Ysk.LIZIZ(r6)
            if (r0 == 0) goto L39
            boolean r3 = r0.booleanValue()
        L1f:
            int r2 = r5.LJIIIIZZ(r7)
            boolean r0 = r5.d
            if (r0 == 0) goto L3d
            boolean r0 = r1 instanceof X.C892170YsW
            if (r0 == 0) goto L3d
            android.content.Context r0 = r5.b
            int r1 = r1.LIZJ(r0)
            if (r3 == 0) goto L38
            if (r1 <= 0) goto L38
            int r0 = r2 * 2
            int r1 = r1 - r0
        L38:
            return r1
        L39:
            r3 = 1
            goto L1f
        L3b:
            r1 = r4
            goto L15
        L3d:
            boolean r0 = r5.e
            if (r0 == 0) goto L5c
            boolean r0 = r5.LJIIIZ(r7)
            if (r0 == 0) goto L61
            if (r3 == 0) goto L68
            if (r1 == 0) goto L57
            android.content.Context r0 = r5.b
            int r1 = r1.LIZJ(r0)
        L51:
            if (r1 <= 0) goto L56
            int r0 = r2 * 2
            int r1 = r1 - r0
        L56:
            return r1
        L57:
            int r1 = r5.LJII(r6, r4)
            goto L51
        L5c:
            int r1 = r5.LJI(r6)
            goto L65
        L61:
            int r1 = r5.LJI(r6)
        L65:
            if (r3 == 0) goto L56
            goto L51
        L68:
            int r1 = r5.LJI(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider.LJFF(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext, X.0YvP):int");
    }

    public final void LJIIL(DynamicCardEngine cardEngine, int i) {
        int iLJ;
        DynamicPatch dynamicPatch;
        String schema;
        AnnieXLynxView annieXLynxView;
        Intrinsics.checkNotNullParameter(cardEngine, "cardEngine");
        if ((!C899050Z8q.LIZ || C860160Xhz.LIZ) && (iLJ = LJ(cardEngine, i)) > 0) {
            C893960YvP c893960YvP = cardEngine.c;
            if (c893960YvP != null && (dynamicPatch = (DynamicPatch) C889670YoU.LIZ(c893960YvP)) != null && (schema = dynamicPatch.getSchema()) != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "need_containerwidth_update", false, 2, (Object) null) && (annieXLynxView = cardEngine.e) != null) {
                annieXLynxView.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("containerWidth", Integer.valueOf(SearchDensityTool.LIZJ(iLJ)))));
            }
            ViewGroup.LayoutParams layoutParams = cardEngine.LJII().getLayoutParams();
            if (layoutParams != null) {
                Boolean boolLIZIZ = C892310Ysk.LIZIZ(cardEngine.a);
                if (boolLIZIZ == null || boolLIZIZ.booleanValue()) {
                    layoutParams.width = iLJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cardEngine.LJII(), layoutParams);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, com.bytedance.common.profilesdk.ProfileManager.VERSION) != false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d5 A[PHI: r5
      0x00d5: PHI (r5v2 int) = (r5v1 int), (r5v6 int) binds: [B:52:0x00d1, B:7:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // X.C892360Ysp, X.InterfaceC893320YuN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<java.lang.Integer, java.lang.Integer> LIZJ(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r8, X.C893960YvP r9) {
        /*
            r7 = this;
            java.lang.String r0 = "cardContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "cardData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r6 = X.C889660YoT.LIZIZ(r9)
            boolean r0 = X.C1211300hW9.LIZLLL()
            r4 = 32
            java.lang.String r3 = "questionnaire_info"
            r2 = 0
            if (r0 == 0) goto L99
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment.LIZ()
            if (r0 == 0) goto L99
        L1f:
            r5 = -1
        L20:
            if (r6 != 0) goto Ld5
            r1 = r2
        L23:
            java.lang.String r0 = "related_word"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.discover.model.Data r0 = r6.getData()
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.discover.model.RsExtraInfo r0 = r0.getRsExtraInfo()
            if (r0 == 0) goto L64
            java.lang.String r1 = r0.getHideWords()
        L3b:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L92
        L43:
            r3 = 0
        L44:
            com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument r0 = r8.c
            X.0YuU r0 = r0.c
            java.lang.Integer r1 = r0.LJIJI
            if (r1 == 0) goto L56
            int r0 = r1.intValue()
            if (r0 <= 0) goto L56
            int r5 = r1.intValue()
        L56:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.<init>(r1, r0)
            return r2
        L64:
            r1 = r2
            goto L3b
        L66:
            if (r6 != 0) goto L92
            r0 = r2
        L69:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L97
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "GenericCardLayoutProvider.getWidthHeight: dynamicPatch?.height="
            r1.append(r0)
            if (r6 == 0) goto L82
            int r0 = r6.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L82:
            r1.append(r2)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r6 == 0) goto L43
            int r3 = r6.getHeight()
            goto L44
        L92:
            java.lang.String r0 = r6.getCardTypeName()
            goto L69
        L97:
            r3 = -2
            goto L44
        L99:
            if (r6 == 0) goto Ldf
            java.lang.String r1 = r6.getCardTypeName()
        L9f:
            java.lang.String r0 = "douyin_feelgood_choice_v3"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L1f
            if (r6 == 0) goto Ldd
            java.lang.String r0 = r6.getCardTypeName()
        Lad:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto Le1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "GenericCardLayoutProvider.getWidthHeight: dynamicPatch?.width="
            r1.append(r0)
            if (r6 == 0) goto Ldb
            int r0 = r6.getWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Lc6:
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r6 == 0) goto L1f
            int r5 = r6.getWidth()
        Ld5:
            java.lang.String r1 = r6.getCardTypeName()
            goto L23
        Ldb:
            r0 = r2
            goto Lc6
        Ldd:
            r0 = r2
            goto Lad
        Ldf:
            r1 = r2
            goto L9f
        Le1:
            boolean r0 = r7.c
            if (r0 == 0) goto Lf3
            if (r6 == 0) goto Lf9
            java.lang.String r1 = r6.getParentComponentType()
        Leb:
            java.lang.String r0 = "search-horizontal"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1f
        Lf3:
            int r5 = r7.LJFF(r8, r9)
            goto L20
        Lf9:
            r1 = r2
            goto Leb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider.LIZJ(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext, X.0YvP):kotlin.Pair");
    }

    @Override // X.InterfaceC893460Yub
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        DynamicCardEngine dynamicCardEngine;
        Iterator<Object> it = this.a.LIZJ().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof DynamicCardEngine) && (dynamicCardEngine = (DynamicCardEngine) next) != null) {
                LJIIJ(dynamicCardEngine, i, i3);
            }
        }
    }
}
