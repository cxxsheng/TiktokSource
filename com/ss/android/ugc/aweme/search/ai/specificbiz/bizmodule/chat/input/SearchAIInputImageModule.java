package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input;

import X.C0ZJD;
import X.C1201480hGJ;
import X.C1202560hI3;
import X.C1218180hhF;
import X.C515080K1v;
import X.C517580KBl;
import X.C938603ev;
import Y.ACListenerS63S0100000_26;
import Y.AContinuationS2S0100200_26;
import Y.AUListenerS197S0100000_12;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.SpinnerProgressDrawable;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiInputHotZoneExperiment;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiModuleShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.api.SearchImageUploadApi;
import com.ss.android.ugc.aweme.search.component.ui.input.state.ImageUploadStatus;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAIInputImageModule {
    public final SearchAIInputEditBar LIZ;
    public final FragmentActivity LIZIZ;
    public final FrameLayout LIZJ;
    public final ImageView LIZLLL;
    public final View LJ;
    public final ImageView LJFF;
    public final ImageView LJI;
    public C0ZJD<C1201480hGJ> LJII;
    public C1201480hGJ LJIIIIZZ;
    public final MutableLiveData<Boolean> LJIIIZ;
    public String LJIIJ;
    public final MutableLiveData<Boolean> LJIIJJI;
    public Bitmap LJIIL;
    public final LinearLayout LJIILIIL;
    public final ViewGroup LJIILJJIL;
    public final ViewGroup.LayoutParams LJIILL;
    public boolean LJIILLIIL;

    public final SearchAiViewModel LIZIZ() {
        return C517580KBl.LIZ(this.LIZIZ);
    }

    public final UrlModel LIZ() {
        List<UrlModel> listLIZ;
        C1201480hGJ c1201480hGJ = this.LJIIIIZZ;
        if (c1201480hGJ != null && (listLIZ = c1201480hGJ.LIZ()) != null) {
            return (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
        }
        return null;
    }

    public final void LIZJ() {
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3 = this.LIZ.LJJI.getLayoutParams();
        if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams3;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.topToBottom = R.id.ftk;
        }
        ViewGroup.LayoutParams layoutParams4 = this.LIZ.LJIJJLI.getLayoutParams();
        if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
            layoutParams2.topToTop = R.id.ftk;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LJIILIIL, this.LIZJ);
        ViewGroup viewGroup = this.LJIILJJIL;
        if (viewGroup != null) {
            viewGroup.addView(this.LIZJ, this.LJIILL);
        }
        this.LJIILLIIL = false;
        this.LIZ.LJJIFFI.setBackgroundResource(R.drawable.__res_0x7f085360);
        this.LIZ.LJJI.setBackgroundResource(R.drawable.__res_0x7f085381);
        this.LJIILIIL.setVisibility(8);
    }

    public final void LJ() {
        MutableLiveData<ImageUploadStatus> mutableLiveData;
        this.LJIIIIZZ = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIIIZ.setValue(Boolean.FALSE);
        SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
        if (searchAiViewModelLIZIZ != null && (mutableLiveData = searchAiViewModelLIZIZ.P) != null) {
            mutableLiveData.setValue(ImageUploadStatus.UPLOADING);
        }
        if (!NetworkUtils.isNetworkAvailable(this.LIZIZ)) {
            this.LJIIIZ.setValue(Boolean.TRUE);
            return;
        }
        this.LJI.setVisibility(0);
        SpinnerProgressDrawable spinnerProgressDrawable = new SpinnerProgressDrawable();
        this.LJI.setImageDrawable(spinnerProgressDrawable);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 90);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS197S0100000_12(spinnerProgressDrawable, 5));
        valueAnimatorOfInt.setDuration(1000L);
        valueAnimatorOfInt.start();
        this.LJII = new C0ZJD<>();
        Bitmap bitmap = this.LJIIL;
        if (bitmap != null && (!bitmap.isRecycled())) {
            ((SearchImageUploadApi) SearchApi.LJI().create(SearchImageUploadApi.class)).uploadImage(new TypedByteArray("image/jpeg", C1218180hhF.LIZJ(95, bitmap), "image"), bitmap.getWidth(), bitmap.getHeight()).continueWithTask(this.LJII).continueWithTask(new AContinuationS2S0100200_26(this, jCurrentTimeMillis, System.currentTimeMillis(), 0), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void LIZLLL(String toast) {
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        Intrinsics.checkNotNullParameter(toast, "toast");
        String enterFrom = null;
        DuxToastV2.INSTANCE.LJFF(this.LIZIZ, new DuxToastContent.DuxToastTextContent(toast), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        SearchAiModuleShowEvent searchAiModuleShowEvent = new SearchAiModuleShowEvent();
        SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
        String str = null;
        if (searchAiViewModelLIZIZ != null && (c1202560hI3 = searchAiViewModelLIZIZ.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        }
        searchAiModuleShowEvent.LJJIJIIJI(enterFrom);
        searchAiModuleShowEvent.LJLJL("toast");
        if (LIZIZ() != null) {
            str = "ai_chat";
        }
        searchAiModuleShowEvent.LJLJLJ(str);
        searchAiModuleShowEvent.LJJI("toast_content", toast);
        searchAiModuleShowEvent.post();
    }

    public SearchAIInputImageModule(View root, SearchAIInputEditBar inputEditBar, FragmentActivity activity) {
        ViewGroup viewGroup;
        AppCompatImageView appCompatImageView;
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(inputEditBar, "inputEditBar");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = inputEditBar;
        this.LIZIZ = activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.lxs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZJ = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._d_res_0x7f0a0655);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._e_res_0x7f0a0656);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._f_res_0x7f0a0657);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJFF = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._g_res_0x7f0a0658);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.LJIIIZ = mutableLiveData;
        this.LJIIJJI = new MutableLiveData<>(Boolean.FALSE);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._4z__res_0x7f0ac8ca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIILIIL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ViewParent parent = frameLayout.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        this.LJIILJJIL = viewGroup;
        this.LJIILL = frameLayout.getLayoutParams();
        if (SearchAiInputHotZoneExperiment.LIZ()) {
            IndicatorExternalsKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (int) C938603ev.LIZ(30));
            IMExtKt.setHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (int) C938603ev.LIZ(30));
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof FrameLayout) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 0);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DuxImageView) && (appCompatImageView = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    appCompatImageView.setImageResource(R.drawable.__res_0x7f0825e9);
                    ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.width = (int) C938603ev.LIZ(18);
                        layoutParams.height = (int) C938603ev.LIZ(18);
                    }
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS63S0100000_26(this, 38));
        mutableLiveData.observe(activity, new C515080K1v(new ALambdaS910S0100000_26(this, 275)));
    }
}
