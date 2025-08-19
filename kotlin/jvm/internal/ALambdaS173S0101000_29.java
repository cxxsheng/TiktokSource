package kotlin.jvm.internal;

import X.C1038703v4;
import X.C1373670lk2;
import X.C1375870lna;
import X.C528010KgW;
import X.InterfaceC1375820lnV;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import cn.everphoto.template_panel.fragment.CutSameTemplateFragment;
import cn.everphoto.template_panel.view.TemplateChangeDialog;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.brush.BrushStrokePreview;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.progressbar.ImagesProgressGroupView;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import com.ss.android.ugc.aweme.sticker.repository.internals.fetcher.EffectWithMusicDownloadListener;
import com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2;
import com.ss.android.ugc.aweme.videoquality.evaluation.model.VQEvaluationModel;
import com.ss.android.ugc.aweme.videoquality.evaluation.model.VQEvaluationPublishModel;
import com.ss.android.ugc.aweme.videoquality.evaluation.model.VQEvaluationResultModel;
import com.ss.android.ugc.aweme.videoquality.evaluation.result.VQEvaluationPublishResult;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ugc.android.editor.base.view.CircleSeekBar;
import java.io.File;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS173S0101000_29 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS173S0101000_29(InterfaceC1375820lnV interfaceC1375820lnV, InterfaceC1375820lnV<C1375870lna> interfaceC1375820lnV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1375820lnV;
        this.i1 = interfaceC1375820lnV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S0101000_29(ImagesProgressGroupView imagesProgressGroupView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = imagesProgressGroupView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S0101000_29(PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = paymentSettingConnectHistoryDialog;
        this.i1 = i;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS173S0101000_29 aLambdaS173S0101000_29) {
        ((AwemeCancelableProgressDialog) aLambdaS173S0101000_29.l0).setProgress(aLambdaS173S0101000_29.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS173S0101000_29 aLambdaS173S0101000_29) {
        ((InterfaceC1375820lnV) aLambdaS173S0101000_29.l0).onProgress(aLambdaS173S0101000_29.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS173S0101000_29 aLambdaS173S0101000_29) {
        TemplateChangeDialog templateChangeDialogWV = ((CutSameTemplateFragment) aLambdaS173S0101000_29.l0).wV();
        if (templateChangeDialogWV != null) {
            templateChangeDialogWV.setProgressWithAnimator(((aLambdaS173S0101000_29.i1 * 5) / 100) + 90);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS173S0101000_29 aLambdaS173S0101000_29) {
        View viewInflate = View.inflate((Context) aLambdaS173S0101000_29.l0, aLambdaS173S0101000_29.i1, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS173S0101000_29 aLambdaS173S0101000_29) {
        boolean z;
        if (((ImagesProgressGroupView) aLambdaS173S0101000_29.l0).e == aLambdaS173S0101000_29.i1) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS173S0101000_29 aLambdaS173S0101000_29) {
        EffectWithMusicDownloadListener effectWithMusicDownloadListener = (EffectWithMusicDownloadListener) aLambdaS173S0101000_29.l0;
        effectWithMusicDownloadListener.LIZIZ.onProgress(effectWithMusicDownloadListener.LIZ, aLambdaS173S0101000_29.i1, effectWithMusicDownloadListener.LJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS173S0101000_29 aLambdaS173S0101000_29) throws Resources.NotFoundException {
        ViewPager viewPager;
        if (aLambdaS173S0101000_29.i1 > -1 && (viewPager = (ViewPager) ((F2FFragmentV2) aLambdaS173S0101000_29.l0).u.getValue()) != null) {
            int i = aLambdaS173S0101000_29.i1;
            boolean z = true;
            if (Math.abs(i - ((F2FFragmentV2) aLambdaS173S0101000_29.l0).o) > 1) {
                z = false;
            }
            viewPager.setCurrentItem(i, z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS173S0101000_29 aLambdaS173S0101000_29) {
        VQEvaluationPublishModel publishModel;
        VQEvaluationModel vQEvaluationModel = C528010KgW.LIZ;
        if (vQEvaluationModel != null && (publishModel = vQEvaluationModel.getPublishModel()) != null) {
            VQEvaluationResultModel resultModel = publishModel.getResultModel();
            File file = new File(resultModel.getFailInfoPath());
            int i = aLambdaS173S0101000_29.i1;
            Throwable th = (Throwable) aLambdaS173S0101000_29.l0;
            VQEvaluationPublishResult.LIZ(file);
            String json = GsonProtectorUtils.toJson(CukaieManifest.LJ(), new C1038703v4(i, Log.getStackTraceString(th)));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            FilesKt__FileReadWriteKt.writeText$default(file, json, null, 2, null);
            VQEvaluationPublishResult.LIZ(new File(resultModel.getFinishTagPath()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS173S0101000_29 aLambdaS173S0101000_29) {
        View view = ((PaymentSettingConnectHistoryDialog) aLambdaS173S0101000_29.l0).paymentSettingHistoryAction;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        View view2 = ((PaymentSettingConnectHistoryDialog) aLambdaS173S0101000_29.l0).paymentSettingHistoryError;
        if (view2 != null) {
            com.ixigua.utility.UtilityKotlinExtentionsKt.setVisibilityVisible(view2);
        }
        int i = aLambdaS173S0101000_29.i1;
        if (i != -2) {
            if (i == -1) {
                DuxTextView duxTextView = ((PaymentSettingConnectHistoryDialog) aLambdaS173S0101000_29.l0).paymentSettingHistoryErrorTitle;
                if (duxTextView != null) {
                    duxTextView.setText("内容为空");
                }
                DuxTextView duxTextView2 = ((PaymentSettingConnectHistoryDialog) aLambdaS173S0101000_29.l0).paymentSettingHistoryErrorMsg;
                if (duxTextView2 != null) {
                    duxTextView2.setText("暂无可绑定的历史作品");
                }
            }
        } else {
            DuxTextView duxTextView3 = ((PaymentSettingConnectHistoryDialog) aLambdaS173S0101000_29.l0).paymentSettingHistoryErrorTitle;
            if (duxTextView3 != null) {
                duxTextView3.setText("暂无权限");
            }
            DuxTextView duxTextView4 = ((PaymentSettingConnectHistoryDialog) aLambdaS173S0101000_29.l0).paymentSettingHistoryErrorMsg;
            if (duxTextView4 != null) {
                duxTextView4.setText("未达到绑定历史作品门槛");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS173S0101000_29 aLambdaS173S0101000_29) {
        ((InfiniBrushSceneV2) aLambdaS173S0101000_29.l0).getUiActions().LJIILIIL.invoke(Integer.valueOf(aLambdaS173S0101000_29.i1));
        BrushStrokePreview brushStrokePreview = ((InfiniBrushSceneV2) aLambdaS173S0101000_29.l0).n;
        if (brushStrokePreview != null) {
            brushStrokePreview.setVisibility(0);
        }
        float f = aLambdaS173S0101000_29.i1 / 100.0f;
        InfiniBrushSceneV2 infiniBrushSceneV2 = (InfiniBrushSceneV2) aLambdaS173S0101000_29.l0;
        BrushStrokePreview brushStrokePreview2 = infiniBrushSceneV2.n;
        if (brushStrokePreview2 != null) {
            brushStrokePreview2.setRadius(((15 + (135 * f)) / 2.0f) * infiniBrushSceneV2.E);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS173S0101000_29 aLambdaS173S0101000_29) {
        int i = aLambdaS173S0101000_29.i1;
        float f = i / 100.0f;
        InfiniBrushSceneV2 infiniBrushSceneV2 = (InfiniBrushSceneV2) aLambdaS173S0101000_29.l0;
        CircleSeekBar circleSeekBar = infiniBrushSceneV2.f13201m;
        if (circleSeekBar != null) {
            circleSeekBar.setContentDescription(infiniBrushSceneV2.getString(R.string.__res_0x7f11230a, Integer.valueOf(i)));
        }
        ((InfiniBrushSceneV2) aLambdaS173S0101000_29.l0).LLJJL(Float.valueOf(f));
        BrushStrokePreview brushStrokePreview = ((InfiniBrushSceneV2) aLambdaS173S0101000_29.l0).n;
        if (brushStrokePreview != null) {
            C1373670lk2.LIZJ(brushStrokePreview);
        }
        ((InfiniBrushSceneV2) aLambdaS173S0101000_29.l0).getUiActions().LJJI.invoke(Integer.valueOf(aLambdaS173S0101000_29.i1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S0101000_29(int i, InfiniBrushSceneV2 infiniBrushSceneV2, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = infiniBrushSceneV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S0101000_29(int i, F2FFragmentV2 f2FFragmentV2, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = f2FFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S0101000_29(int i, Throwable th, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S0101000_29(InfiniBrushSceneV2 infiniBrushSceneV2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = infiniBrushSceneV2;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S0101000_29(EffectWithMusicDownloadListener effectWithMusicDownloadListener, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = effectWithMusicDownloadListener;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S0101000_29(AwemeCancelableProgressDialog awemeCancelableProgressDialog, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = awemeCancelableProgressDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S0101000_29(CutSameTemplateFragment cutSameTemplateFragment, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = cutSameTemplateFragment;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S0101000_29(Context context, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = context;
        this.i1 = i;
    }
}
