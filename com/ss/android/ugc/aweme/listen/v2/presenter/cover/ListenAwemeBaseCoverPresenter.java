package com.ss.android.ugc.aweme.listen.v2.presenter.cover;

import X.C1275970jCS;
import X.C20140813kZ;
import X.C565650M0i;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.RoundImageView;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes22.dex */
public class ListenAwemeBaseCoverPresenter extends ListenAwemeBasePresenter implements CoroutineScope {
    public RoundImageView i;
    public DuxImageView j;
    public final ListenAwemeBaseCoverPresenter$imageListener$1 k;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        Job job = JobKt.getJob(getCoroutineContext());
        if (job.isActive()) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.listen.v2.presenter.cover.ListenAwemeBaseCoverPresenter$imageListener$1] */
    public ListenAwemeBaseCoverPresenter(Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        this.k = new ImageLoadListener() { // from class: com.ss.android.ugc.aweme.listen.v2.presenter.cover.ListenAwemeBaseCoverPresenter$imageListener$1
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f2) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                RoundImageView roundImageView;
                C1275970jCS.LIZ(bitmap);
                if (bitmap != null && (roundImageView = this.a.i) != null && roundImageView.isAttachedToWindow()) {
                    RoundImageView roundImageView2 = this.a.i;
                    if (roundImageView2 != null) {
                        roundImageView2.setImageBitmap(bitmap);
                    }
                    ListenAwemeBaseCoverPresenter listenAwemeBaseCoverPresenter = this.a;
                    DuxImageView duxImageView = listenAwemeBaseCoverPresenter.j;
                    if (duxImageView == null) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(listenAwemeBaseCoverPresenter, null, null, new ListenAwemeBaseCoverPresenter$imageListener$1$onCompleted$1(bitmap, duxImageView, null), 3, null);
                }
            }
        };
    }

    public final void e0(View view) {
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight());
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null) {
            float f = listenAwemeFragmentVMU.k;
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public void d0(C20140813kZ c20140813kZ) {
        int height;
        int iRoundToInt;
        View viewViewNullable;
        View viewViewNullable2;
        View viewViewNullable3;
        View viewViewNullable4;
        View viewViewNullable5;
        View viewViewNullable6;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n3__res_0x7f0a5e39);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (ListenAwemeABKt.LIZ()) {
                if (PadCommonServiceImpl.LIZJ().isPad()) {
                    int height2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                    int iMin = Math.min(((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 320, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * 4) / 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels / 2);
                    if (iMin < height2) {
                        int iLIZ = DuxUnitExtensionKt.LIZ(Integer.valueOf(height2 - iMin));
                        Query queryFind = getQuery().find(R.id._3_1_res_0x7f0ac430);
                        if (queryFind != null && (viewViewNullable6 = queryFind.viewNullable()) != null) {
                            ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable6, null, Integer.valueOf((iLIZ / 4) + 84));
                        }
                        Query queryFind2 = getQuery().find(R.id._3_2_res_0x7f0ac431);
                        if (queryFind2 != null && (viewViewNullable5 = queryFind2.viewNullable()) != null) {
                            ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable5, null, Integer.valueOf((iLIZ / 4) + 40));
                        }
                        Query queryFind3 = getQuery().find(R.id._3_3_res_0x7f0ac432);
                        if (queryFind3 != null && (viewViewNullable4 = queryFind3.viewNullable()) != null) {
                            ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable4, null, Integer.valueOf((iLIZ / 2) + 80));
                        }
                    }
                } else if (!C565650M0i.LIZIZ() && (iRoundToInt = ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BalanceExecutionNormalLow.ID, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * 4) / 3) < (height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight())) {
                    int iLIZ2 = DuxUnitExtensionKt.LIZ(Integer.valueOf(height - iRoundToInt));
                    Query queryFind4 = getQuery().find(R.id._3_1_res_0x7f0ac430);
                    if (queryFind4 != null && (viewViewNullable3 = queryFind4.viewNullable()) != null) {
                        ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable3, null, Integer.valueOf((iLIZ2 / 4) + 60));
                    }
                    Query queryFind5 = getQuery().find(R.id._3_2_res_0x7f0ac431);
                    if (queryFind5 != null && (viewViewNullable2 = queryFind5.viewNullable()) != null) {
                        ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable2, null, Integer.valueOf((iLIZ2 / 4) + 16));
                    }
                    Query queryFind6 = getQuery().find(R.id._3_3_res_0x7f0ac432);
                    if (queryFind6 != null && (viewViewNullable = queryFind6.viewNullable()) != null) {
                        ListenAwemeCommonExtKt.LJIIIIZZ(viewViewNullable, null, Integer.valueOf((iLIZ2 / 2) + 32));
                    }
                }
                e0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0l6t
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.a.e0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                });
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b7, code lost:
    
        if (r0 == null) goto L84;
     */
    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z(X.C20140813kZ r10) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.presenter.cover.ListenAwemeBaseCoverPresenter.Z(X.13kZ):void");
    }
}
