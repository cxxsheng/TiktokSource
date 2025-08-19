package kotlin.jvm.internal;

import X.AbstractC2395501IjJ;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.aweme.fluent.view.viewgroup.FluentAbsoluteLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentFrameLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentGridLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentLinearLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentListView;
import com.bytedance.aweme.fluent.view.viewgroup.FluentRadioGroup;
import com.bytedance.aweme.fluent.view.viewgroup.FluentScrollView;
import com.bytedance.aweme.fluent.view.viewgroup.FluentSearchView;
import com.bytedance.aweme.fluent.view.viewgroup.FluentTableLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentViewGroup;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.mediapublic.DefaultNLESingleEditorPlayer;
import com.bytedance.ies.nleeditor.NLE;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS76S0301000_53 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(FluentAbsoluteLayout fluentAbsoluteLayout, View view, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fluentAbsoluteLayout;
        this.l0 = view;
        this.i3 = i;
        this.l1 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(FluentGridLayout fluentGridLayout, View view, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fluentGridLayout;
        this.l0 = view;
        this.i3 = i;
        this.l1 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayer, INLEPurePlayer iNLEPurePlayer, INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = defaultNLESingleEditorPlayer;
        this.l0 = iNLEPurePlayer;
        this.l1 = iNLEMultiEditorDataSourceAdapter;
        this.i3 = i;
    }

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
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        super/*android.widget.AbsoluteLayout*/.addView((View) aLambdaS76S0301000_53.l0, aLambdaS76S0301000_53.i3, (ViewGroup.LayoutParams) aLambdaS76S0301000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        super/*android.widget.FrameLayout*/.addView((View) aLambdaS76S0301000_53.l0, aLambdaS76S0301000_53.i3, (ViewGroup.LayoutParams) aLambdaS76S0301000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        super/*android.widget.GridLayout*/.addView((View) aLambdaS76S0301000_53.l0, aLambdaS76S0301000_53.i3, (ViewGroup.LayoutParams) aLambdaS76S0301000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        super/*android.widget.LinearLayout*/.addView((View) aLambdaS76S0301000_53.l0, aLambdaS76S0301000_53.i3, (ViewGroup.LayoutParams) aLambdaS76S0301000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        super/*android.widget.ListView*/.addView((View) aLambdaS76S0301000_53.l0, aLambdaS76S0301000_53.i3, (ViewGroup.LayoutParams) aLambdaS76S0301000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        super/*android.widget.RadioGroup*/.addView((View) aLambdaS76S0301000_53.l0, aLambdaS76S0301000_53.i3, (ViewGroup.LayoutParams) aLambdaS76S0301000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        super/*android.widget.ScrollView*/.addView((View) aLambdaS76S0301000_53.l0, aLambdaS76S0301000_53.i3, (ViewGroup.LayoutParams) aLambdaS76S0301000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        super/*android.widget.SearchView*/.addView((View) aLambdaS76S0301000_53.l0, aLambdaS76S0301000_53.i3, (ViewGroup.LayoutParams) aLambdaS76S0301000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        super/*android.widget.TableLayout*/.addView((View) aLambdaS76S0301000_53.l0, aLambdaS76S0301000_53.i3, (ViewGroup.LayoutParams) aLambdaS76S0301000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        super/*android.view.ViewGroup*/.addView((View) aLambdaS76S0301000_53.l0, aLambdaS76S0301000_53.i3, (ViewGroup.LayoutParams) aLambdaS76S0301000_53.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS76S0301000_53 aLambdaS76S0301000_53) {
        INLEMultiEditorMediaSession iNLEMultiEditorMediaSession;
        INLEMediaSession iNLEMediaSessionLJIIIZ;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLE nle = NLE.LIZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: single ins loop all, go next player");
        }
        AbstractC2395501IjJ abstractC2395501IjJ = ((DefaultNLESingleEditorPlayer) aLambdaS76S0301000_53.l2).LIZJ;
        if (abstractC2395501IjJ != null && abstractC2395501IjJ.LIZIZ() == 1) {
            ((INLEPurePlayer) aLambdaS76S0301000_53.l0).seekTime(0L);
            ((INLEPurePlayer) aLambdaS76S0301000_53.l0).play();
        } else {
            INLEMultiEditorInfoListener iNLEMultiEditorInfoListener = ((DefaultNLESingleEditorPlayer) aLambdaS76S0301000_53.l2).LIZLLL;
            if (iNLEMultiEditorInfoListener != null) {
                iNLEMultiEditorInfoListener.LIZIZ(0, (INLEPurePlayer) aLambdaS76S0301000_53.l0, true);
            }
            DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayer = (DefaultNLESingleEditorPlayer) aLambdaS76S0301000_53.l2;
            INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = (INLEMultiEditorDataSourceAdapter) aLambdaS76S0301000_53.l1;
            int i = aLambdaS76S0301000_53.i3;
            defaultNLESingleEditorPlayer.getClass();
            int i2 = i + 1;
            if (i2 >= iNLEMultiEditorDataSourceAdapter.LIZIZ()) {
                i2 = 0;
            }
            NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
            if (nLELoggerListener2 != null) {
                nLELoggerListener2.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("single ins go next ", Integer.valueOf(i2)));
            }
            ((DefaultNLESingleEditorPlayer) aLambdaS76S0301000_53.l2).LIZIZ.set(i2);
            DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayer2 = (DefaultNLESingleEditorPlayer) aLambdaS76S0301000_53.l2;
            defaultNLESingleEditorPlayer2.LJIIJJI(defaultNLESingleEditorPlayer2.LIZJ, i2, true);
            AbstractC2395501IjJ abstractC2395501IjJ2 = ((DefaultNLESingleEditorPlayer) aLambdaS76S0301000_53.l2).LIZJ;
            if (abstractC2395501IjJ2 != null && (iNLEMultiEditorMediaSession = abstractC2395501IjJ2.LIZJ) != null && (iNLEMediaSessionLJIIIZ = iNLEMultiEditorMediaSession.LJIIIZ(0)) != null && (iNLEPlayerLJIIIIZZ = iNLEMediaSessionLJIIIZ.LJIIIIZZ()) != null) {
                iNLEPlayerLJIIIIZZ.play();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(FluentTableLayout fluentTableLayout, View view, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fluentTableLayout;
        this.l0 = view;
        this.i3 = i;
        this.l1 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(FluentScrollView fluentScrollView, View view, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fluentScrollView;
        this.l0 = view;
        this.i3 = i;
        this.l1 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(FluentListView fluentListView, View view, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fluentListView;
        this.l0 = view;
        this.i3 = i;
        this.l1 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(FluentSearchView fluentSearchView, View view, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fluentSearchView;
        this.l0 = view;
        this.i3 = i;
        this.l1 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(FluentRadioGroup fluentRadioGroup, View view, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fluentRadioGroup;
        this.l0 = view;
        this.i3 = i;
        this.l1 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(FluentFrameLayout fluentFrameLayout, View view, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fluentFrameLayout;
        this.l0 = view;
        this.i3 = i;
        this.l1 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(FluentLinearLayout fluentLinearLayout, View view, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fluentLinearLayout;
        this.l0 = view;
        this.i3 = i;
        this.l1 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0301000_53(FluentViewGroup fluentViewGroup, View view, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fluentViewGroup;
        this.l0 = view;
        this.i3 = i;
        this.l1 = layoutParams;
    }
}
