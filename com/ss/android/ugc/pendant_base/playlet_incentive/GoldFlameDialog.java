package com.ss.android.ugc.pendant_base.playlet_incentive;

import O.O;
import X.C1136330fZE;
import X.C779860Ubl;
import X.InterfaceC1133180fU9;
import Y.ATListenerS631S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.amap.api.col.s.cj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class GoldFlameDialog extends DialogFragment {
    public static final C1136330fZE Companion = new Object() { // from class: X.0fZE
    };
    public LottieAnimationView animationView;
    public Function0<Unit> dismissCallback;
    public JSONObject flyToAvatarJsonObject;
    public Function0<Unit> onAnimationEnd;
    public float startX;
    public final float lottieDesignWidth = 1125.0f;
    public final float lottieDesignHeight = 2436.0f;
    public final int swipeThreshold = 100;
    public String jsonPath = "playlet_guide.json";
    public String imagePath = "playlet_guide/";
    public float bitmapScaleFactor = 1.0f;
    public float designDensity = 3.0f;
    public float screenDensityFactor = 1.0f;
    public final String TAG = "GoldFlameDialog";

    public final JSONObject getFlyToAvatarJsonObject() {
        return this.flyToAvatarJsonObject;
    }

    public final Function0<Unit> getOnAnimationEnd() {
        return this.onAnimationEnd;
    }

    private final void handleMissingAsset() {
        C779860Ubl.LIZJ(this.TAG, "handleMissingAssetd");
        safeDismiss();
    }

    private final void calculateDensityFactors() {
        this.screenDensityFactor = getResources().getDisplayMetrics().density / this.designDensity;
        this.bitmapScaleFactor = r2.widthPixels / this.lottieDesignWidth;
    }

    private final int getRealStatusBarHeight() {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0) {
            return 0;
        }
        return Math.max(getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier), 0);
    }

    private final boolean isFullscreen() {
        Window window;
        WindowManager.LayoutParams attributes;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null || (attributes = window.getAttributes()) == null || (attributes.flags & 1024) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        LottieAnimationView lottieAnimationView = this.animationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setImageAssetsFolder(null);
            lottieAnimationView.setImageAssetDelegate(null);
        }
        this.animationView = null;
        super.onDestroyView();
    }

    public final void playPendantIconAnimation() {
        InterfaceC1133180fU9 interfaceC1133180fU9 = (InterfaceC1133180fU9) GoldPendantService.INSTANCE.query(InterfaceC1133180fU9.class);
        if (interfaceC1133180fU9 != null) {
            interfaceC1133180fU9.LJJIIJZLJL(new ALambdaS909S0100000_25(this, 304));
        }
    }

    private final PointF getPendantPosition() {
        IPendantConfig iPendantConfigLIZ = PendantConfigImpl.LIZ();
        float centerX = iPendantConfigLIZ.getCenterX();
        float centerY = iPendantConfigLIZ.getCenterY();
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPendantPosition ");
        sb.append(new PointF(centerX, centerY));
        C779860Ubl.LIZJ(str, StringBuilderCache.release(sb));
        return new PointF(centerX, centerY);
    }

    public final void safeDismiss() {
        if (isAdded() && !isStateSaved() && !requireActivity().isFinishing()) {
            try {
                dismiss();
                Function0<Unit> function0 = this.dismissCallback;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla128.GoldFlameDialog", "safdis", "java/lang/IllegalStateException", ProfileManager.VERSION);
                dismissAllowingStateLoss();
                Function0<Unit> function02 = this.dismissCallback;
                if (function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
            }
        }
        C779860Ubl.LIZLLL(this.TAG, "Attempted to dismiss in invalid state");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        try {
            if (isAdded() && !requireActivity().isFinishing() && !isRemoving() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 17;
                attributes.width = -1;
                attributes.height = -1;
                window.setAttributes(attributes);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 16);
                window.setDimAmount(0.0f);
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla128.GoldFlameDialog", "ost", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            C779860Ubl.LIZIZ(this.TAG, O.C("Window already detached: ", e.getMessage()));
            safeDismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v9 */
    private final JSONObject updateGoldFlyJSON() {
        JSONArray jSONArray;
        BufferedReader bufferedReader;
        String text;
        AssetManager assets;
        InputStream inputStreamOpen;
        try {
            if (this.flyToAvatarJsonObject == null) {
                Context context = getContext();
                JSONObject jSONObject = null;
                if (context != null && (assets = context.getAssets()) != null && (inputStreamOpen = assets.open(this.jsonPath)) != null) {
                    Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
                    if (inputStreamReader instanceof BufferedReader) {
                        bufferedReader = (BufferedReader) inputStreamReader;
                    } else {
                        bufferedReader = new BufferedReader(inputStreamReader, 8192);
                    }
                } else {
                    bufferedReader = null;
                }
                if (bufferedReader != null) {
                    try {
                        text = TextStreamsKt.readText(bufferedReader);
                    } finally {
                        th = th;
                    }
                } else {
                    text = null;
                }
                CloseableKt.closeFinally(bufferedReader, null);
                if (text != null) {
                    jSONObject = new JSONObject(text);
                }
                this.flyToAvatarJsonObject = jSONObject;
            }
            JSONObject jSONObject2 = this.flyToAvatarJsonObject;
            if (jSONObject2 != null && (jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "layers")) != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                    if (Intrinsics.areEqual(JSONObjectProtectorUtils.getString(jSONObject3, "nm"), "金币动画")) {
                        JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(JSONArrayProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(jSONObject3, "ks"), "p"), cj.k), 1), "e");
                        PointF pendantPosition = getPendantPosition();
                        Pair<Float, Float> pairConvertToLottieCoord = convertToLottieCoord(pendantPosition.x, pendantPosition.y);
                        jSONArray2.put(1, pairConvertToLottieCoord.getSecond());
                        jSONArray2.put(0, pairConvertToLottieCoord.getFirst());
                    }
                }
            }
            return this.flyToAvatarJsonObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla128.GoldFlameDialog", "updateGoldFlyJSON", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C779860Ubl.LIZIZ(this.TAG, thM1869exceptionOrNullimpl.getLocalizedMessage());
            }
            return new JSONObject();
        }
    }

    public final void setFlyToAvatarJsonObject(JSONObject jSONObject) {
        this.flyToAvatarJsonObject = jSONObject;
    }

    public final void setOnAnimationEnd(Function0<Unit> function0) {
        this.onAnimationEnd = function0;
    }

    private final boolean isAssetExist(String str) throws IOException {
        try {
            requireContext().getAssets().open(str).close();
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla128.GoldFlameDialog", "isAssetExist", "java/io/IOException", ProfileManager.VERSION);
            return false;
        }
    }

    private final void setupLottieConfiguration(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setRepeatCount(0);
        lottieAnimationView.setRepeatMode(1);
        lottieAnimationView.enableMergePathsForKitKatAndAbove(true);
        lottieAnimationView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0fbT
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> onAnimationEnd = this.a.getOnAnimationEnd();
                if (onAnimationEnd != null) {
                    onAnimationEnd.invoke();
                }
                this.a.safeDismiss();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C779860Ubl.LIZJ(this.a.TAG, "onAnimationStart");
                this.a.playPendantIconAnimation();
            }
        });
    }

    public final int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public final int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    private final void loadComposition(final LottieAnimationView lottieAnimationView) {
        if (!isAssetExist(this.jsonPath)) {
            handleMissingAsset();
            return;
        }
        JSONObject jSONObjectUpdateGoldFlyJSON = updateGoldFlyJSON();
        if (jSONObjectUpdateGoldFlyJSON != null) {
            LottieCompositionFactory.fromJsonString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectUpdateGoldFlyJSON), null).addListener(new LottieListener() { // from class: X.0fbS
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieComposition lottieComposition = (LottieComposition) obj;
                    if (lottieComposition != null) {
                        LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                        lottieAnimationView2.setImageAssetsFolder(this.imagePath);
                        lottieAnimationView2.setComposition(lottieComposition);
                        lottieAnimationView2.playAnimation();
                        return;
                    }
                    C779860Ubl.LIZIZ(this.TAG, "loadComposition Failed");
                }
            });
        } else {
            handleMissingAsset();
        }
    }

    public final AnimatorSet createScaleAnimation(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        Float fValueOf = Float.valueOf(1.0f);
        Pair<Float, Float> pair = TuplesKt.to(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(1.2f);
        Pair<Float, Float> pair2 = TuplesKt.to(fValueOf2, fValueOf2);
        Float fValueOf3 = Float.valueOf(0.9f);
        Pair<Float, Float> pair3 = TuplesKt.to(fValueOf3, fValueOf3);
        Float fValueOf4 = Float.valueOf(1.05f);
        animatorSet.playSequentially(createScaleAnimator(view, pair, TuplesKt.to(fValueOf2, fValueOf2), 100L, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f)), createScaleAnimator(view, pair2, TuplesKt.to(fValueOf3, fValueOf3), 100L, new PathInterpolator(0.33f, 0.0f, 0.83f, 1.0f)), createScaleAnimator(view, TuplesKt.to(fValueOf3, fValueOf3), TuplesKt.to(fValueOf2, fValueOf2), 100L, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f)), createScaleAnimator(view, TuplesKt.to(fValueOf2, fValueOf2), TuplesKt.to(fValueOf3, fValueOf3), 100L, new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f)), createScaleAnimator(view, pair3, TuplesKt.to(fValueOf4, fValueOf4), 100L, new PathInterpolator(0.17f, 0.0f, 0.67f, 1.0f)), createScaleAnimator(view, TuplesKt.to(fValueOf4, fValueOf4), TuplesKt.to(fValueOf, fValueOf), 100L, new PathInterpolator(0.17f, 0.0f, 0.83f, 1.0f)));
        animatorSet.setStartDelay(2383L);
        return animatorSet;
    }

    private final Pair<Float, Float> convertToLottieCoord(float f, float f2) {
        if (!isFullscreen()) {
            f2 -= getRealStatusBarHeight();
        }
        return new Pair<>(Float.valueOf(f / this.bitmapScaleFactor), Float.valueOf(f2 / this.bitmapScaleFactor));
    }

    public final void forEach(JSONArray jSONArray, Function1<? super JSONObject, Unit> action) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            action.invoke(jSONObject);
        }
    }

    public final void updateLottieData(String imagePath, String jsonPath, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
        this.imagePath = imagePath;
        this.jsonPath = jsonPath;
        this.dismissCallback = function0;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View view = getView();
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS631S0100000_25(this, 2));
        }
        LottieAnimationView lottieAnimationView = new LottieAnimationView(requireContext());
        this.animationView = lottieAnimationView;
        calculateDensityFactors();
        setupLottieConfiguration(lottieAnimationView);
        loadComposition(lottieAnimationView);
        lottieAnimationView.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        lottieAnimationView.setElevation(0.0f);
        lottieAnimationView.setTranslationZ(0.0f);
        return lottieAnimationView;
    }

    private final AnimatorSet createScaleAnimator(View view, Pair<Float, Float> pair, Pair<Float, Float> pair2, long j, Interpolator interpolator) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, pair.getFirst().floatValue(), pair2.getFirst().floatValue()), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, pair.getSecond().floatValue(), pair2.getSecond().floatValue()));
        animatorSet.setDuration(j);
        animatorSet.setInterpolator(interpolator);
        return animatorSet;
    }
}
