package kotlin.jvm.internal;

import X.C0Z8X;
import X.C1167730gNs;
import X.C1172960gWJ;
import X.C1173420gX3;
import X.C1173450gX6;
import X.C1191140gzd;
import X.C1191840h0l;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.fragment.C2FeedFragment;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.fragment.C2FeedHomeTabFragment;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public class ALambdaS170S0101000_26 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS170S0101000_26 aLambdaS170S0101000_26) {
        return Integer.valueOf(C1191140gzd.LIZ(aLambdaS170S0101000_26.i1, (Context) aLambdaS170S0101000_26.l0, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS170S0101000_26 aLambdaS170S0101000_26) {
        View view = ((AsyncQuery) aLambdaS170S0101000_26.l0).LIZ;
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), aLambdaS170S0101000_26.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS170S0101000_26 aLambdaS170S0101000_26) {
        View view = ((AsyncQuery) aLambdaS170S0101000_26.l0).LIZ;
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), aLambdaS170S0101000_26.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS170S0101000_26 aLambdaS170S0101000_26) {
        int i = aLambdaS170S0101000_26.i1;
        if (i != 1) {
            if (i != 2) {
                Fragment fragment = ((C2ComposerImpl) aLambdaS170S0101000_26.l0).e;
                Intrinsics.checkNotNull(fragment);
                return fragment;
            }
            C2FeedHomeTabFragment c2FeedHomeTabFragment = new C2FeedHomeTabFragment();
            C2ComposerImpl composer = (C2ComposerImpl) aLambdaS170S0101000_26.l0;
            Intrinsics.checkNotNullParameter(composer, "composer");
            c2FeedHomeTabFragment.p = composer;
            return c2FeedHomeTabFragment;
        }
        C2FeedFragment c2FeedFragment = new C2FeedFragment();
        C2ComposerImpl composer2 = (C2ComposerImpl) aLambdaS170S0101000_26.l0;
        Intrinsics.checkNotNullParameter(composer2, "composer");
        c2FeedFragment.c = composer2;
        return c2FeedFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS170S0101000_26 aLambdaS170S0101000_26) {
        int i;
        VoiceSearchExperiment.AvailableSceneConfig sceneConfig;
        int i2;
        int intrinsicHeight;
        String strLIZJ;
        C1173450gX6 c1173450gX6;
        boolean textEnable;
        C1173450gX6 c1173450gX62;
        String title;
        List<String> gradientList;
        List<String> gradientDarkList;
        C1173420gX3 c1173420gX3 = new C1173420gX3(((C1172960gWJ) aLambdaS170S0101000_26.l0).LIZ.LIZLLL(), null, 0);
        C1172960gWJ c1172960gWJ = (C1172960gWJ) aLambdaS170S0101000_26.l0;
        int i3 = aLambdaS170S0101000_26.i1;
        if (c1172960gWJ.LIZJ) {
            i = 112;
        } else {
            i = 170;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iRoundToInt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.bottomToTop = i3;
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        layoutParams.horizontalBias = 1.0f;
        c1173420gX3.setId(R.id.xi2);
        SceneContextHookUtil.setViewInvokePoint(c1173420gX3, "com.ss.android.ugc.aweme.search.voice.entrance.CompositeEntrance$entranceView$2.invoke()");
        c1172960gWJ.LIZ.LJIIIZ().addView(c1173420gX3, layoutParams);
        String entranceStyle = c1172960gWJ.LIZIZ;
        if (entranceStyle == null || entranceStyle.length() == 0) {
            VoiceSearchExperiment.Config config = VoiceSearchExperiment.LIZ;
            if (config != null && (sceneConfig = config.getSceneConfig("search_keyboard")) != null) {
                entranceStyle = sceneConfig.getEntranceStyle();
            } else {
                entranceStyle = null;
            }
        }
        if (!Intrinsics.areEqual(entranceStyle, c1173420gX3.k)) {
            if (entranceStyle != null && !StringsKt__StringsKt.isBlank(entranceStyle)) {
                if (Intrinsics.areEqual(entranceStyle, "gradient_bg")) {
                    c1173420gX3.I1(c1173420gX3.a);
                    c1173420gX3.setLayerType(1, null);
                    C1167730gNs c1167730gNs = new C1167730gNs();
                    c1167730gNs.LJFF[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1173420gX3.getContext(), R.color.BGPrimary);
                    if (C0Z8X.LIZ(c1173420gX3.getContext())) {
                        AiEntranceButtonConfigExp.Config configLIZ = AiEntranceButtonConfigExp.LIZ();
                        if (configLIZ != null && (gradientDarkList = configLIZ.getGradientDarkList()) != null && gradientDarkList.size() >= 2) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(gradientDarkList, 10));
                            Iterator<T> it = gradientDarkList.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Integer.valueOf(ColorUtils.rgbaStrToArgbInt((String) it.next(), -65536)));
                            }
                            int[] bgColor = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                            Intrinsics.checkNotNullParameter(bgColor, "bgColor");
                            c1167730gNs.LJFF = bgColor;
                            c1167730gNs.LJIIIIZZ = new RectF(1.0f, 1.0f, 0.0f, 0.0f);
                        }
                    } else {
                        AiEntranceButtonConfigExp.Config configLIZ2 = AiEntranceButtonConfigExp.LIZ();
                        if (configLIZ2 != null && (gradientList = configLIZ2.getGradientList()) != null && gradientList.size() >= 2) {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(gradientList, 10));
                            Iterator<T> it2 = gradientList.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(Integer.valueOf(ColorUtils.rgbaStrToArgbInt((String) it2.next(), -65536)));
                            }
                            int[] bgColor2 = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
                            Intrinsics.checkNotNullParameter(bgColor2, "bgColor");
                            c1167730gNs.LJFF = bgColor2;
                            c1167730gNs.LJIIIIZZ = new RectF(1.0f, 1.0f, 0.0f, 0.0f);
                        }
                    }
                    c1167730gNs.LIZ = (int) (c1173420gX3.a / 2.0f);
                    c1167730gNs.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1173420gX3.getContext(), R.color.__res_0x7f0617f9);
                    c1167730gNs.LIZJ = C1173420gX3.q;
                    c1167730gNs.LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c1167730gNs.LIZ(), ContextCompat.getDrawable(c1173420gX3.getContext(), R.drawable.__res_0x7f085369)});
                    ImageView entranceBg = c1173420gX3.getEntranceBg();
                    if (entranceBg != null) {
                        entranceBg.setVisibility(8);
                    }
                    c1173420gX3.setBackground(layerDrawable);
                    int i4 = C1173420gX3.f2970m;
                    c1173420gX3.P1(i4);
                    int i5 = C1173420gX3.n;
                    c1173420gX3.T1(i5);
                    c1173420gX3.Q1(i5);
                    c1173420gX3.L1(i4, i5);
                }
                if (entranceStyle != null && Intrinsics.areEqual(entranceStyle, "gradient_bg")) {
                    ISearchAiUiService iSearchAiUiServiceLIZIZ = C1191840h0l.LIZIZ();
                    if (iSearchAiUiServiceLIZIZ != null) {
                        Context context = c1173420gX3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        strLIZJ = iSearchAiUiServiceLIZIZ.LIZJ(context);
                    } else {
                        strLIZJ = null;
                    }
                    if (AiEntranceButtonConfigExp.LIZJ) {
                        ISearchAiUiService iSearchAiUiServiceLIZIZ2 = C1191840h0l.LIZIZ();
                        if (iSearchAiUiServiceLIZIZ2 == null || (title = iSearchAiUiServiceLIZIZ2.LJ()) == null || !(!StringsKt__StringsKt.isBlank(title))) {
                            AiEntranceButtonConfigExp.Config configLIZ3 = AiEntranceButtonConfigExp.LIZ();
                            if (configLIZ3 != null) {
                                title = configLIZ3.getTitle();
                            } else {
                                title = null;
                            }
                        }
                        AiEntranceButtonConfigExp.Config configLIZ4 = AiEntranceButtonConfigExp.LIZ();
                        if (configLIZ4 != null) {
                            textEnable = configLIZ4.getTextEnable();
                        } else {
                            textEnable = false;
                        }
                        c1173450gX6 = new C1173450gX6(textEnable, title, strLIZJ, null, Integer.valueOf(R.drawable.__res_0x7f085558), null, false, null, null, null, 15, 2024);
                    } else {
                        c1173450gX6 = new C1173450gX6(false, null, strLIZJ, null, Integer.valueOf(R.drawable.__res_0x7f085558), null, false, null, null, null, null, 4074);
                        textEnable = false;
                    }
                    c1173420gX3.V1(c1173420gX3.getEntranceRight(), c1173450gX6);
                    if (textEnable) {
                        c1173450gX62 = C1173420gX3.u.get("view_key_voice_lottie_brief_txt");
                    } else {
                        c1173450gX62 = C1173420gX3.u.get("view_key_voice_lottie");
                    }
                    if (c1173450gX62 != null) {
                        c1173420gX3.V1(c1173420gX3.getEntranceLeft(), c1173450gX62);
                    }
                }
            }
            c1173420gX3.k = entranceStyle;
        }
        if (c1172960gWJ.LIZJ) {
            c1173420gX3.E1(c1173420gX3.getEntranceLeft(), false);
            c1173420gX3.E1(c1173420gX3.getEntranceLine(), false);
            ImageView entranceBg2 = c1173420gX3.getEntranceBg();
            if (entranceBg2 != null) {
                LayoutParamsExtKt.LJFF(entranceBg2, iRoundToInt);
                entranceBg2.setScaleType(ImageView.ScaleType.MATRIX);
                ViewGroup.LayoutParams layoutParams2 = entranceBg2.getLayoutParams();
                if (layoutParams2 != null) {
                    i2 = layoutParams2.height;
                } else {
                    i2 = 0;
                }
                float f = i2;
                Drawable drawable = entranceBg2.getDrawable();
                if (drawable != null) {
                    intrinsicHeight = drawable.getIntrinsicHeight();
                } else {
                    intrinsicHeight = -1;
                }
                float f2 = f / intrinsicHeight;
                Matrix matrix = new Matrix();
                matrix.postTranslate(0.0f, 0.0f);
                matrix.postScale(1.0f, f2);
                entranceBg2.setImageMatrix(matrix);
            }
        }
        c1173420gX3.setVisibility(4);
        return c1173420gX3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S0101000_26(AsyncQuery asyncQuery, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = asyncQuery;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S0101000_26(Context context, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = context;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S0101000_26(C1172960gWJ c1172960gWJ, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1172960gWJ;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S0101000_26(int i, C2ComposerImpl c2ComposerImpl, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c2ComposerImpl;
    }
}
