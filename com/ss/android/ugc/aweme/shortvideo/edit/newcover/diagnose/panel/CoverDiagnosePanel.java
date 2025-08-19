package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel;

import X.C1228704kc;
import X.C617950O5m;
import Y.ACListenerS0S0310000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.CoverClipParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes44.dex */
public final class CoverDiagnosePanel {
    public static DuxBasicPanel LIZ;
    public static LifecycleCoroutineScope LIZIZ;
    public static CoverClipParams LIZLLL;
    public static Function0<Unit> LJFF;
    public static Pair<String, C617950O5m> LJI;
    public static final GenerateCoverDiagnoseWithHelper LIZJ = new GenerateCoverDiagnoseWithHelper();
    public static String LJ = "";
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(593));

    public static void LIZ(Context context, Function0 clickDiagnosis) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickDiagnosis, "clickDiagnosis");
        Lazy lazy = LJII;
        if (((Keva) lazy.getValue()).getBoolean("has_showed_diagnosis_guide", false)) {
            return;
        }
        CoverDiagnosisGuideDialog coverDiagnosisGuideDialog = new CoverDiagnosisGuideDialog();
        C1228704kc c1228704kc = new C1228704kc(context, null, 0);
        c1228704kc.setCloseFunc(new ALambdaS879S0100000_48(coverDiagnosisGuideDialog, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        c1228704kc.setToDiagnosisFunc(new ALambdaS573S0200000_48(coverDiagnosisGuideDialog, (CoverDiagnosisGuideDialog) clickDiagnosis, (Function0<Unit>) 85));
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.content(c1228704kc);
        coverDiagnosisGuideDialog.setPanelConfig(builder);
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (!fragmentActivity.getSupportFragmentManager().isStateSaved()) {
                coverDiagnosisGuideDialog.show(fragmentActivity.getSupportFragmentManager(), "CoverDiagnosePanel");
                CreativeMonitorExperiment.LJ("cover_detect_guide_popup_show");
                ((Keva) lazy.getValue()).storeBoolean("has_showed_diagnosis_guide", true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(Context context, Aweme aweme, Long l, boolean z, final String str, Long l2, String str2, String str3, boolean z2, Function0 function0, Function0 function02, int i) {
        long jLongValue;
        LifecycleCoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner;
        AFLambdaS346S0000000_48 onDialogShowed = function02;
        String str4 = str2;
        Long l3 = l2;
        AFLambdaS346S0000000_48 callback = function0;
        boolean z3 = z2;
        final Long l4 = l;
        if ((i & 4) != 0) {
            l4 = null;
        }
        if ((i & 32) != 0) {
            l3 = 0L;
        }
        String pageName = "";
        if ((i & 64) != 0) {
            str4 = "";
        }
        if ((i & 128) == 0) {
            pageName = str3;
        }
        if ((i & 256) != 0) {
            z3 = false;
        }
        if ((i & 512) != 0) {
            callback = AFLambdaS346S0000000_48.get$arr$(594);
        }
        if ((i & 1024) != 0) {
            onDialogShowed = AFLambdaS346S0000000_48.get$arr$(595);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onDialogShowed, "onDialogShowed");
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
        String string = context.getString(R.string.__res_0x7f111fa7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, string, null, Boolean.TRUE, 2, null);
        basicPanelDefaultHeader.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F0F6FF"));
        basicPanelDefaultHeader.setForceSupportSwipeToClose(false);
        basicPanelDefaultHeader.setTitleSize(17.0f, 1);
        basicPanelDefaultHeader.setTitleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060287));
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS0S0310000_2(callback, context, z, l4, 3));
        LifecycleCoroutineScope lifecycleCoroutineScope = LIZIZ;
        if (l4 != null) {
            jLongValue = l4.longValue();
        } else {
            jLongValue = 0;
        }
        final CoverDiagnosePanelContentView coverDiagnosePanelContentView = new CoverDiagnosePanelContentView(context, lifecycleCoroutineScope, z, str, aweme, jLongValue, l3, str4, z3, pageName, LJFF, basicPanelDefaultHeader);
        CoverClipParams coverClipParams = LIZLLL;
        String coverPath = LJ;
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        coverDiagnosePanelContentView.r = coverClipParams;
        coverDiagnosePanelContentView.s = coverPath;
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.header(basicPanelDefaultHeader);
        builder.content(coverDiagnosePanelContentView);
        builder.maxPanelHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 534, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.adaptNavBarColor(true, null);
        DuxBasicPanel duxBasicPanelBuild = builder.build();
        LIZ = duxBasicPanelBuild;
        duxBasicPanelBuild.setOnDismissListener(new DialogInterface.OnDismissListener(str, l4) { // from class: X.08Us
            public final /* synthetic */ String b;

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.a.L1("close", this.b);
            }
        });
        if (context instanceof FragmentActivity) {
            if (!NetworkStateManager.getInstance().LIZ()) {
                CreativeStyleToastFactory.LIZJ(context, "加载失败，请重试");
                return;
            }
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
                lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
            } else {
                lifecycleScope = null;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (lifecycleScope != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new CoverDiagnosePanel$showCoverDiagnosePanel$4(aweme, z, context, objectRef, duxBasicPanelBuild, onDialogShowed, l4, null), 3, null);
            }
        }
    }
}
