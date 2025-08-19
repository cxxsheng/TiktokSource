package com.ss.android.ugc.aweme.infoSticker.customsticker.scene;

import O.O;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C0R1K;
import X.C1044620dBJ;
import X.C1473905j4;
import X.C1776250wDM;
import X.C1AO0;
import X.C1G59;
import X.C2268221DjV;
import X.C418520GMl;
import X.C420420GTt;
import X.C540660L2f;
import X.C542750LAg;
import X.C693630R2o;
import X.InterfaceC2183321AQd;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import Y.ACListenerS82S0100000_46;
import Y.AConsumerS133S0100000_46;
import Y.AOSubscribeS362S0200000_12;
import Y.AUListenerS228S0100000_46;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageParam;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerState;
import com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerViewModel;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutException;
import com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropImageView;
import com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropOverlayView;
import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Location;
import com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfigHelper;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.helper.SaveLocalExtendedKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS68S0100100_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__IndentKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class EditPreviewStickerSceneV2 extends Scene implements BaseJediView {
    public SmartImageView A;
    public DmtTextView B;
    public ImageView C;
    public TextView D;
    public ImageView E;
    public int F;
    public int G;
    public int H;
    public ValueAnimator H0;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f10918J;
    public int K;
    public int L;
    public ValueAnimator L0;
    public int M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public int f10919O;
    public int P;
    public EditPreviewStickerViewModel P0;
    public Location Q;
    public String R;
    public String S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final CompositeDisposable V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f10920X;

    /* renamed from: Y, reason: collision with root package name */
    public int f10921Y;
    public ValueAnimator Z;
    public final MediaModel a;
    public final Effect b;
    public boolean b1;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public boolean g1;
    public final Boolean h;
    public View i;
    public DmtTextView j;
    public ImageView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public LoadingDialog f10922m;
    public Bitmap n;
    public DmtTextView o;
    public CropImageView p;
    public long p1;
    public ImageView q;
    public ImageView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public View f10923t;
    public ImageView u;
    public final Lazy u1;
    public ImageView v;
    public final Lazy v1;
    public Bitmap w;
    public ImageView x;
    public ImageView y;
    public SmartImageView z;

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        CompositeDisposable compositeDisposable;
        super.onDestroyView();
        ((VEAlgorithm) this.u1.getValue()).destroy();
        this.V0.dispose();
        EditPreviewStickerViewModel editPreviewStickerViewModel = this.P0;
        if (editPreviewStickerViewModel != null && (compositeDisposable = editPreviewStickerViewModel.a) != null) {
            compositeDisposable.dispose();
        }
    }

    public final void LLJJJIL() {
        LoadingDialog loadingDialog = this.f10922m;
        if (loadingDialog != null) {
            Intrinsics.checkNotNull(loadingDialog);
            if (loadingDialog.isShowing()) {
                try {
                    LoadingDialog loadingDialog2 = this.f10922m;
                    if (loadingDialog2 != null) {
                        loadingDialog2.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.cus3.sce.edi5", "disloa", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.e(C1776250wDM.LIZIZ, O.C("EditPreviewStickerSceneV2.kt: dismissLoading: ", e.getMessage()));
                }
            }
        }
    }

    public final void LLL() throws Resources.NotFoundException {
        CropImageView cropImageView = this.p;
        String absolutePath = null;
        if (cropImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
            cropImageView = null;
        }
        Bitmap croppedImage = cropImageView.getCroppedImage();
        if (croppedImage != null) {
            int width = croppedImage.getWidth();
            int height = croppedImage.getHeight();
            File fileLJ = C542750LAg.LJ(croppedImage, this.f, Bitmap.CompressFormat.PNG);
            if (fileLJ != null) {
                absolutePath = fileLJ.getAbsolutePath();
            }
            if (this.U) {
                LLJZIJLIL(width, height, absolutePath);
            } else {
                LLJJIJIL(absolutePath);
            }
            this.W = true;
        }
    }

    public final void LLLIIIIL() {
        ImageView imageView = this.y;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reset");
            imageView = null;
        }
        imageView.setClickable(false);
        ImageView imageView3 = this.y;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reset");
            imageView3 = null;
        }
        imageView3.setAlpha(0.5f);
        ImageView imageView4 = this.y;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reset");
        } else {
            imageView2 = imageView4;
        }
        imageView2.setContentDescription(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f117671));
    }

    public final void LLLILZ() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inScaled = false;
        FileAdapterUtils.LIZLLL(this.R, options);
        int i = options.outWidth;
        this.F = i;
        int i2 = options.outHeight;
        this.G = i2;
        this.H = i;
        this.I = i2;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPreviewStickerSceneV2#calculateImageSize: originalImageRealWidth=");
        sb.append(this.F);
        sb.append(", originalImageRealHeight=");
        sb.append(this.G);
        C1G59.LJIILIIL(c418520GMl, StringBuilderCache.release(sb));
    }

    public final void LLJJJ() {
        ImageView imageView = this.C;
        DmtTextView dmtTextView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutLoading");
            imageView = null;
        }
        imageView.clearAnimation();
        ImageView imageView2 = this.C;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutLoading");
            imageView2 = null;
        }
        imageView2.setVisibility(8);
        TextView textView = this.D;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutLoadingText");
            textView = null;
        }
        textView.setVisibility(8);
        ImageView imageView3 = this.E;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutLoadingCircle");
            imageView3 = null;
        }
        imageView3.setVisibility(8);
        DmtTextView dmtTextView2 = this.B;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
            dmtTextView2 = null;
        }
        boolean z = false;
        dmtTextView2.setVisibility(0);
        DmtTextView dmtTextView3 = this.B;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
        } else {
            dmtTextView = dmtTextView3;
        }
        if (this.f10921Y == 2) {
            z = true;
        }
        dmtTextView.setSelected(z);
    }

    public final void LLJLLL() {
        SmartImageView smartImageView = this.z;
        SmartImageView smartImageView2 = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalView");
            smartImageView = null;
        }
        int width = smartImageView.getWidth();
        SmartImageView smartImageView3 = this.z;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalView");
        } else {
            smartImageView2 = smartImageView3;
        }
        int height = smartImageView2.getHeight();
        Bitmap bitmap = this.w;
        if (bitmap != null) {
            this.F = bitmap.getWidth();
            this.G = bitmap.getHeight();
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPreviewStickerSceneV2#getOffset: viewWidth=");
        sb.append(width);
        sb.append(", viewHeight=");
        sb.append(height);
        sb.append(", originalImageRealWidth=");
        sb.append(this.F);
        sb.append(", originalImageRealHeight=");
        sb.append(this.G);
        sb.append(", originBitmap=");
        sb.append(this.w);
        C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
        Pair pairLLJLLIL = LLJLLIL(width, height, this.F, this.G);
        this.K = ((Number) pairLLJLLIL.getFirst()).intValue();
        int iIntValue = ((Number) pairLLJLLIL.getSecond()).intValue();
        this.f10918J = iIntValue;
        int i = this.K;
        this.N = (this.H * 1.0f) / i;
        this.f10919O = (width - i) / 2;
        this.P = (height - iIntValue) / 2;
    }

    public final void LLLII() {
        this.g1 = true;
        this.U = false;
        this.f10921Y = 0;
        DmtTextView dmtTextView = this.B;
        SmartImageView smartImageView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
            dmtTextView = null;
        }
        dmtTextView.setSelected(false);
        SmartImageView smartImageView2 = this.A;
        if (smartImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
            smartImageView2 = null;
        }
        smartImageView2.setTranslationX(0.0f);
        SmartImageView smartImageView3 = this.A;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
            smartImageView3 = null;
        }
        smartImageView3.setTranslationY(0.0f);
        SmartImageView smartImageView4 = this.A;
        if (smartImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
            smartImageView4 = null;
        }
        smartImageView4.setScaleX(1.0f);
        SmartImageView smartImageView5 = this.A;
        if (smartImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
            smartImageView5 = null;
        }
        smartImageView5.setScaleY(1.0f);
        CropImageView cropImageView = this.p;
        if (cropImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
            cropImageView = null;
        }
        Bitmap croppedImage = cropImageView.getCroppedImage();
        if (croppedImage != null) {
            Bitmap.Config config = croppedImage.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            this.w = croppedImage.copy(config, false);
            SmartImageView smartImageView6 = this.z;
            if (smartImageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalView");
            } else {
                smartImageView = smartImageView6;
            }
            smartImageView.setImageBitmap(this.w);
            LLJLLL();
            LLLIILIL(false);
            LLJLIL(false);
            LLJJIJIIJIL(croppedImage, false);
        }
    }

    public final void LLJJL(String str) {
        LLLILZ();
        this.p1 = System.currentTimeMillis();
        EditPreviewStickerViewModel editPreviewStickerViewModel = this.P0;
        if (editPreviewStickerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPreviewStickerViewModel = null;
        }
        editPreviewStickerViewModel.fl1(str, this.b, (VEAlgorithm) this.u1.getValue(), (VEBachCommonImageParam) this.v1.getValue(), this.f, Integer.valueOf(this.F), Integer.valueOf(this.G), this);
        C1G59.LJIILIIL(C418520GMl.LIZIZ, "EditPreviewStickerScene#doCutoutImage");
    }

    public final void LLJJIJIL(String str) {
        if (str != null) {
            EditPreviewStickerViewModel editPreviewStickerViewModel = this.P0;
            if (editPreviewStickerViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                editPreviewStickerViewModel = null;
            }
            editPreviewStickerViewModel.el1(str, this.f);
            if (getActivity() != null) {
                Activity activity = getActivity();
                if (activity != null && activity.isFinishing()) {
                    return;
                }
                LoadingDialog loadingDialog = this.f10922m;
                if (loadingDialog == null) {
                    LoadingDialog loadingDialogShow = LoadingDialog.show(getActivity(), "正在压缩图片");
                    this.f10922m = loadingDialogShow;
                    if (loadingDialogShow != null) {
                        loadingDialogShow.setIndeterminate(false);
                    }
                    LoadingDialog loadingDialog2 = this.f10922m;
                    if (loadingDialog2 == null) {
                        return;
                    }
                    loadingDialog2.setBackground(C2268221DjV.LIZIZ().getDrawable(R.drawable.__res_0x7f080c13));
                    return;
                }
                Intrinsics.checkNotNull(loadingDialog);
                if (loadingDialog.isShowing()) {
                    return;
                }
                LoadingDialog loadingDialog3 = this.f10922m;
                if (loadingDialog3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog3);
                }
                LoadingDialog loadingDialog4 = this.f10922m;
                if (loadingDialog4 != null) {
                    loadingDialog4.setMessage("正在压缩图片");
                }
                LoadingDialog loadingDialog5 = this.f10922m;
                if (loadingDialog5 == null) {
                    return;
                }
                loadingDialog5.showLoading();
                return;
            }
            return;
        }
        C1G59.LJI(C418520GMl.LIZIZ, "Original Path is null!");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIILIL(boolean r18) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2.LLLIILIL(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLIL(final boolean r15) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2.LLJLIL(boolean):void");
    }

    public static void LLLIIL(View view, View view2) {
        view.setVisibility(0);
        view2.setVisibility(4);
    }

    public final void LLJJIJIIJIL(Bitmap bitmap, boolean z) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPreviewStickerSceneV2.kt：saveImage:bitmap.width=");
        sb.append(bitmap.getWidth());
        sb.append(", bitmap.width=");
        sb.append(bitmap.getHeight());
        sb.append('}');
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        this.f10920X = false;
        this.V0.add(Observable.create(new AOSubscribeS362S0200000_12(bitmap, this, 6)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(z, this, 11), 77), new AConsumerS133S0100000_46((Function1) AFLambdaS362S0000000_9.get$arr$(143), 77)));
    }

    public final void LLLFF(String str, CutoutException cutoutException) {
        try {
            JSONObject jSONObject = new JSONObject();
            String message = cutoutException.getMessage();
            String str2 = "";
            if (message == null) {
                message = "";
            }
            jSONObject.put("msg", message);
            jSONObject.put("errCode", cutoutException.getErrCode());
            String errMsg = cutoutException.getErrMsg();
            if (errMsg != null) {
                str2 = errMsg;
            }
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
            TerminalMonitor.monitorStatusRate("custom_sticker_imageclip_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf2.cus3.sce.edi5", "ocut1er", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CustomStickerMobHelper.LJFF(cutoutException.getErrCode(), cutoutException.getMessage(), cutoutException.getErrMsg());
        if (str != null) {
            CreativeStyleToastFactory.LIZJ(getSceneContext(), str);
        }
        this.U = false;
        this.f10921Y = 3;
        LLJJJ();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Bitmap bitmapLIZ;
        final String fileLocalUriPath;
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        Bitmap bitmapLIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.T = FileAdapterUtils.LJIIZILJ(this.a.getFileLocalUriPath(), false);
        if (TextUtils.equals(this.a.getMimeType(), "image/webp") || TextUtils.equals(this.a.getMimeType(), "image/jpeg")) {
            this.T = false;
        }
        if (this.T) {
            String fileLocalUriPath2 = this.a.getFileLocalUriPath();
            this.R = fileLocalUriPath2;
            if (fileLocalUriPath2 != null) {
                LLLILZ();
            }
            this.W = true;
            LLJZIJLIL(this.F, this.G, FileAdapterUtils.LJIIJ(this.a));
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0zv_res_0x7f0aaf8b);
        C1044620dBJ.LJJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, UIUtils.getStatusBarHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext()));
        this.f10923t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hht);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.z = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hhu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.A = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12__res_0x7f0ab65b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.B = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.muh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mt__res_0x7f0a565b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.l = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mui);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.C = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.muk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.D = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.muj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.E = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12v_res_0x7f0ab64a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.o = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vhc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.p = (CropImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vhd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.q = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ngj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.r = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m2w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.s = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_5_res_0x7f0a5905);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.u = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_6_res_0x7f0a5906);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.v = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mt__res_0x7f0a565a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.x = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nf3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.y = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        DmtTextView dmtTextView = this.B;
        EditPreviewStickerViewModel editPreviewStickerViewModel = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
            dmtTextView = null;
        }
        C1473905j4.LIZIZ(dmtTextView);
        DmtTextView dmtTextView2 = this.o;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropTv");
            dmtTextView2 = null;
        }
        C1473905j4.LIZIZ(dmtTextView2);
        View view2 = this.i;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back");
            view2 = null;
        }
        C1473905j4.LIZIZ(view2);
        DmtTextView dmtTextView3 = this.j;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("useStickerView");
            dmtTextView3 = null;
        }
        C1473905j4.LIZIZ(dmtTextView3);
        ImageView imageView = this.u;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelIv");
            imageView = null;
        }
        C1473905j4.LIZIZ(imageView);
        ImageView imageView2 = this.v;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("redoIv");
            imageView2 = null;
        }
        C1473905j4.LIZIZ(imageView2);
        ImageView imageView3 = this.s;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropFlipIV");
            imageView3 = null;
        }
        C1473905j4.LIZIZ(imageView3);
        ImageView imageView4 = this.r;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropRotateIV");
            imageView4 = null;
        }
        C1473905j4.LIZIZ(imageView4);
        ImageView imageView5 = this.u;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelIv");
            imageView5 = null;
        }
        C1473905j4.LIZIZ(imageView5);
        ImageView imageView6 = this.v;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("redoIv");
            imageView6 = null;
        }
        C1473905j4.LIZIZ(imageView6);
        CropImageView cropImageView = this.p;
        if (cropImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
            cropImageView = null;
        }
        String str = this.f;
        String str2 = this.c;
        cropImageView.a = str;
        cropImageView.b = str2;
        CropOverlayView cropOverlayView = cropImageView.f10914m;
        if (cropOverlayView != null) {
            cropOverlayView.a = str;
            cropOverlayView.b = str2;
        }
        ImageView imageView7 = this.y;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reset");
            imageView7 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView7, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1AQu
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view3) {
                EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = this.d;
                Bitmap bitmap = editPreviewStickerSceneV2.n;
                ImageView imageView8 = null;
                if (bitmap != null) {
                    CropImageView cropImageView2 = editPreviewStickerSceneV2.p;
                    if (cropImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                        cropImageView2 = null;
                    }
                    cropImageView2.LJIIL();
                    CropOverlayView cropOverlayView2 = cropImageView2.f10914m;
                    if (cropOverlayView2 != null) {
                        cropOverlayView2.setInitialCropWindowRect(null);
                    }
                    CropImageView cropImageView3 = editPreviewStickerSceneV2.p;
                    if (cropImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                        cropImageView3 = null;
                    }
                    cropImageView3.setImageBitmap(bitmap);
                    Bitmap.Config config = bitmap.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    Bitmap bitmapCopy = bitmap.copy(config, false);
                    Intrinsics.checkNotNull(bitmapCopy);
                    editPreviewStickerSceneV2.LLJJIJIIJIL(bitmapCopy, false);
                }
                this.d.LLLIIIIL();
                DmtTextView dmtTextView4 = this.d.B;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
                    dmtTextView4 = null;
                }
                dmtTextView4.setSelected(false);
                DmtTextView dmtTextView5 = this.d.B;
                if (dmtTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
                    dmtTextView5 = null;
                }
                dmtTextView5.setAlpha(0.75f);
                ImageView imageView9 = this.d.E;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutLoadingCircle");
                } else {
                    imageView8 = imageView9;
                }
                imageView8.setAlpha(0.25f);
                EditPreviewStickerSceneV2 editPreviewStickerSceneV22 = this.d;
                editPreviewStickerSceneV22.f10921Y = 0;
                CustomStickerMobHelper.LIZJ(editPreviewStickerSceneV22.f, editPreviewStickerSceneV22.c, "reset");
            }
        });
        ImageView imageView8 = this.y;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reset");
            imageView8 = null;
        }
        imageView8.setClickable(false);
        ImageView imageView9 = this.u;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelIv");
            imageView9 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView9, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1AQe
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view3) {
                InterfaceC2183321AQd interfaceC2183321AQd;
                final CropImageView cropImageView2 = this.d.p;
                if (cropImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                    cropImageView2 = null;
                }
                if (((ArrayList) cropImageView2.f).size() > 1) {
                    CustomStickerMobHelper.LIZJ(cropImageView2.a, cropImageView2.b, "backward");
                    if (cropImageView2.r == null) {
                        ImageView imageView10 = cropImageView2.k;
                        CropOverlayView cropOverlayView2 = cropImageView2.f10914m;
                        Intrinsics.checkNotNull(cropOverlayView2);
                        cropImageView2.r = new AnimationAnimationListenerC2183441AQp(imageView10, cropOverlayView2);
                    }
                    AnimationAnimationListenerC2183441AQp animationAnimationListenerC2183441AQp = cropImageView2.r;
                    if (animationAnimationListenerC2183441AQp != null) {
                        animationAnimationListenerC2183441AQp.setDuration(320L);
                        float[] fArr = cropImageView2.p;
                        Matrix matrix = cropImageView2.n;
                        CropOverlayView cropOverlayView3 = cropImageView2.f10914m;
                        Intrinsics.checkNotNull(cropOverlayView3);
                        animationAnimationListenerC2183441AQp.LIZIZ(fArr, matrix, cropOverlayView3.getCropWindowRect());
                        ((ArrayList) cropImageView2.g).add(CollectionsKt___CollectionsKt.last((List) cropImageView2.f));
                        CollectionsKt__MutableCollectionsKt.removeLast(cropImageView2.f);
                        animationAnimationListenerC2183441AQp.LIZ(((C2183351AQg) CollectionsKt___CollectionsKt.last((List) cropImageView2.f)).LIZ, ((C2183351AQg) CollectionsKt___CollectionsKt.last((List) cropImageView2.f)).LIZIZ, ((C2183351AQg) CollectionsKt___CollectionsKt.last((List) cropImageView2.f)).LIZJ);
                        cropImageView2.k.startAnimation(animationAnimationListenerC2183441AQp);
                        cropImageView2.n.set(((C2183351AQg) CollectionsKt___CollectionsKt.last((List) cropImageView2.f)).LIZIZ);
                        cropImageView2.z = ((C2183351AQg) CollectionsKt___CollectionsKt.last((List) cropImageView2.f)).LIZLLL;
                        cropImageView2.v = ((C2183351AQg) CollectionsKt___CollectionsKt.last((List) cropImageView2.f)).LJ;
                        cropImageView2.w = ((C2183351AQg) CollectionsKt___CollectionsKt.last((List) cropImageView2.f)).LJFF;
                        cropImageView2.u = ((C2183351AQg) CollectionsKt___CollectionsKt.last((List) cropImageView2.f)).LJI;
                        if (((ArrayList) cropImageView2.f).size() <= 1 && (interfaceC2183321AQd = cropImageView2.e) != null) {
                            interfaceC2183321AQd.LIZLLL(false);
                        }
                        InterfaceC2183321AQd interfaceC2183321AQd2 = cropImageView2.e;
                        if (interfaceC2183321AQd2 != null) {
                            interfaceC2183321AQd2.LJ(true);
                        }
                        cropImageView2.LJIJ();
                        cropImageView2.LJIJJLI(false);
                        cropImageView2.f10914m.LIZIZ(false);
                        cropImageView2.getHandler().postDelayed(new Runnable() { // from class: X.1AQb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                cropImageView2.f10914m.LIZIZ(true);
                            }
                        }, 320L);
                        cropImageView2.invalidate();
                    }
                }
            }
        });
        ImageView imageView10 = this.v;
        if (imageView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("redoIv");
            imageView10 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView10, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1AQf
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view3) {
                InterfaceC2183321AQd interfaceC2183321AQd;
                final CropImageView cropImageView2 = this.d.p;
                if (cropImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                    cropImageView2 = null;
                }
                if (!((ArrayList) cropImageView2.g).isEmpty()) {
                    CustomStickerMobHelper.LIZJ(cropImageView2.a, cropImageView2.b, "forward");
                    AnimationAnimationListenerC2183441AQp animationAnimationListenerC2183441AQp = cropImageView2.r;
                    if (animationAnimationListenerC2183441AQp != null) {
                        animationAnimationListenerC2183441AQp.setDuration(320L);
                        float[] fArr = cropImageView2.p;
                        Matrix matrix = cropImageView2.n;
                        CropOverlayView cropOverlayView2 = cropImageView2.f10914m;
                        Intrinsics.checkNotNull(cropOverlayView2);
                        animationAnimationListenerC2183441AQp.LIZIZ(fArr, matrix, cropOverlayView2.getCropWindowRect());
                        C2183351AQg c2183351AQg = (C2183351AQg) CollectionsKt___CollectionsKt.last((List) cropImageView2.g);
                        animationAnimationListenerC2183441AQp.LIZ(c2183351AQg.LIZ, c2183351AQg.LIZIZ, c2183351AQg.LIZJ);
                        cropImageView2.k.startAnimation(animationAnimationListenerC2183441AQp);
                        cropImageView2.n.set(c2183351AQg.LIZIZ);
                        cropImageView2.z = c2183351AQg.LIZLLL;
                        cropImageView2.v = c2183351AQg.LJ;
                        cropImageView2.w = c2183351AQg.LJFF;
                        cropImageView2.u = c2183351AQg.LJI;
                        CollectionsKt__MutableCollectionsKt.removeLast(cropImageView2.g);
                        if (((ArrayList) cropImageView2.g).isEmpty() && (interfaceC2183321AQd = cropImageView2.e) != null) {
                            interfaceC2183321AQd.LJ(false);
                        }
                        ((ArrayList) cropImageView2.f).add(c2183351AQg);
                        InterfaceC2183321AQd interfaceC2183321AQd2 = cropImageView2.e;
                        if (interfaceC2183321AQd2 != null) {
                            interfaceC2183321AQd2.LIZLLL(true);
                        }
                        cropImageView2.LJIJ();
                        cropImageView2.LJIJJLI(false);
                        cropImageView2.f10914m.LIZIZ(false);
                        cropImageView2.getHandler().postDelayed(new Runnable() { // from class: X.1AQc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                cropImageView2.f10914m.LIZIZ(true);
                            }
                        }, 320L);
                        cropImageView2.invalidate();
                    }
                }
            }
        });
        ImageView imageView11 = this.s;
        if (imageView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropFlipIV");
            imageView11 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView11, new ACListenerS82S0100000_46(this, 36));
        ImageView imageView12 = this.r;
        if (imageView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropRotateIV");
            imageView12 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView12, new ACListenerS82S0100000_46(this, 37));
        DmtTextView dmtTextView4 = this.j;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("useStickerView");
            dmtTextView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1AQs
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view3) throws Resources.NotFoundException {
                boolean z;
                EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = this.d;
                if (editPreviewStickerSceneV2.f10921Y == 1) {
                    return;
                }
                if (!editPreviewStickerSceneV2.W) {
                    CreativeStyleToastFactory.LIZJ(editPreviewStickerSceneV2.getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f1120ee));
                    return;
                }
                CustomStickerMobHelper.LIZJ(editPreviewStickerSceneV2.f, editPreviewStickerSceneV2.c, "confirm");
                EditPreviewStickerSceneV2 editPreviewStickerSceneV22 = this.d;
                String str3 = editPreviewStickerSceneV22.c;
                String str4 = editPreviewStickerSceneV22.d;
                String str5 = editPreviewStickerSceneV22.e;
                String str6 = editPreviewStickerSceneV22.f;
                if (editPreviewStickerSceneV22.U || (editPreviewStickerSceneV22.b1 && editPreviewStickerSceneV22.g1)) {
                    z = true;
                } else {
                    z = false;
                }
                CustomStickerMobHelper.LIZIZ(str3, str4, str5, z, str6, editPreviewStickerSceneV22.g, editPreviewStickerSceneV22.h);
                EditPreviewStickerSceneV2 editPreviewStickerSceneV23 = this.d;
                String absolutePath = null;
                CropImageView cropImageView2 = null;
                String absolutePath2 = null;
                if (editPreviewStickerSceneV23.V) {
                    CropImageView cropImageView3 = editPreviewStickerSceneV23.p;
                    if (cropImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                        cropImageView3 = null;
                    }
                    if (cropImageView3.c) {
                        return;
                    }
                    CropImageView cropImageView4 = this.d.p;
                    if (cropImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                        cropImageView4 = null;
                    }
                    if (cropImageView4.LJIILLIIL()) {
                        CropImageView cropImageView5 = this.d.p;
                        if (cropImageView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                        } else {
                            cropImageView2 = cropImageView5;
                        }
                        final EditPreviewStickerSceneV2 editPreviewStickerSceneV24 = this.d;
                        TimonTransmit.android_view_View_postDelayed(cropImageView2, new Runnable() { // from class: X.1AR5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Resources.NotFoundException {
                                editPreviewStickerSceneV24.LLL();
                            }
                        }, 320L);
                        return;
                    }
                    this.d.LLL();
                    return;
                }
                if (editPreviewStickerSceneV23.U) {
                    if (editPreviewStickerSceneV23.S == null) {
                        SmartImageView smartImageView = editPreviewStickerSceneV23.A;
                        if (smartImageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                            smartImageView = null;
                        }
                        Drawable drawable = smartImageView.getDrawable();
                        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                        EditPreviewStickerSceneV2 editPreviewStickerSceneV25 = this.d;
                        File fileLJ = C542750LAg.LJ(C1077180e1p.LJ(drawable, editPreviewStickerSceneV25.L, editPreviewStickerSceneV25.M, 4), this.d.f, Bitmap.CompressFormat.PNG);
                        if (fileLJ != null) {
                            absolutePath2 = fileLJ.getAbsolutePath();
                        }
                        editPreviewStickerSceneV23.S = absolutePath2;
                    }
                    EditPreviewStickerSceneV2 editPreviewStickerSceneV26 = this.d;
                    editPreviewStickerSceneV26.LLJJIJIL(editPreviewStickerSceneV26.S);
                    return;
                }
                if (editPreviewStickerSceneV23.R == null) {
                    SmartImageView smartImageView2 = editPreviewStickerSceneV23.z;
                    if (smartImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("originalView");
                        smartImageView2 = null;
                    }
                    Drawable drawable2 = smartImageView2.getDrawable();
                    Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
                    EditPreviewStickerSceneV2 editPreviewStickerSceneV27 = this.d;
                    File fileLJ2 = C542750LAg.LJ(C1077180e1p.LJ(drawable2, editPreviewStickerSceneV27.F, editPreviewStickerSceneV27.G, 4), this.d.f, Bitmap.CompressFormat.PNG);
                    if (fileLJ2 != null) {
                        absolutePath = fileLJ2.getAbsolutePath();
                    }
                    editPreviewStickerSceneV23.R = absolutePath;
                }
                EditPreviewStickerSceneV2 editPreviewStickerSceneV28 = this.d;
                editPreviewStickerSceneV28.LLJJIJIL(editPreviewStickerSceneV28.R);
            }
        });
        DmtTextView dmtTextView5 = this.B;
        if (dmtTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
            dmtTextView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1AQz
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view3) {
                long j;
                final EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = this.d;
                Runnable runnable = new Runnable() { // from class: X.1AQq
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v74, types: [com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropImageView] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        boolean z;
                        final EditPreviewStickerSceneV2 editPreviewStickerSceneV22 = editPreviewStickerSceneV2;
                        editPreviewStickerSceneV22.getClass();
                        CustomStickerMobHelper.LJ(editPreviewStickerSceneV22.c, editPreviewStickerSceneV22.d, editPreviewStickerSceneV22.e, editPreviewStickerSceneV22.f);
                        CustomStickerMobHelper.LIZJ(editPreviewStickerSceneV22.f, editPreviewStickerSceneV22.c, "cutout");
                        editPreviewStickerSceneV22.LLJLLL();
                        SmartImageView smartImageView = null;
                        if (editPreviewStickerSceneV22.V) {
                            CropImageView cropImageView2 = editPreviewStickerSceneV22.p;
                            if (cropImageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                                cropImageView2 = null;
                            }
                            if (!cropImageView2.c) {
                                if (editPreviewStickerSceneV22.f10921Y == 2) {
                                    CropImageView cropImageView3 = editPreviewStickerSceneV22.p;
                                    if (cropImageView3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                                        cropImageView3 = null;
                                    }
                                    if (cropImageView3.LJIIZILJ()) {
                                        CropImageView cropImageView4 = editPreviewStickerSceneV22.p;
                                        if (cropImageView4 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                                            cropImageView4 = null;
                                        }
                                        if (!cropImageView4.LJIILLIIL()) {
                                            editPreviewStickerSceneV22.f10921Y = 2;
                                            editPreviewStickerSceneV22.LLLIILIL(false);
                                            editPreviewStickerSceneV22.LLJLIL(false);
                                            return;
                                        }
                                    }
                                }
                                CropImageView cropImageView5 = editPreviewStickerSceneV22.p;
                                if (cropImageView5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                                    cropImageView5 = null;
                                }
                                if (cropImageView5.LJIILLIIL()) {
                                    ?? r0 = editPreviewStickerSceneV22.p;
                                    if (r0 == 0) {
                                        Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                                    } else {
                                        smartImageView = r0;
                                    }
                                    TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.1AR4
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            editPreviewStickerSceneV22.LLLII();
                                        }
                                    }, 320L);
                                    return;
                                }
                                editPreviewStickerSceneV22.LLLII();
                                return;
                            }
                            return;
                        }
                        if (editPreviewStickerSceneV22.T || (i = editPreviewStickerSceneV22.f10921Y) == 1) {
                            return;
                        }
                        if (i == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            boolean z2 = !editPreviewStickerSceneV22.U;
                            editPreviewStickerSceneV22.U = z2;
                            if (z2) {
                                DmtTextView dmtTextView6 = editPreviewStickerSceneV22.B;
                                if (dmtTextView6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
                                    dmtTextView6 = null;
                                }
                                dmtTextView6.setSelected(true);
                                SmartImageView smartImageView2 = editPreviewStickerSceneV22.A;
                                if (smartImageView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                                    smartImageView2 = null;
                                }
                                SmartImageView smartImageView3 = editPreviewStickerSceneV22.z;
                                if (smartImageView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("originalView");
                                    smartImageView3 = null;
                                }
                                EditPreviewStickerSceneV2.LLLIIL(smartImageView2, smartImageView3);
                                SmartImageView smartImageView4 = editPreviewStickerSceneV22.A;
                                if (smartImageView4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                                } else {
                                    smartImageView = smartImageView4;
                                }
                                Drawable drawable = smartImageView.getDrawable();
                                Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                                editPreviewStickerSceneV22.w = C1077180e1p.LJ(drawable, editPreviewStickerSceneV22.L, editPreviewStickerSceneV22.M, 4);
                                return;
                            }
                            DmtTextView dmtTextView7 = editPreviewStickerSceneV22.B;
                            if (dmtTextView7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
                                dmtTextView7 = null;
                            }
                            dmtTextView7.setSelected(false);
                            SmartImageView smartImageView5 = editPreviewStickerSceneV22.z;
                            if (smartImageView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("originalView");
                                smartImageView5 = null;
                            }
                            SmartImageView smartImageView6 = editPreviewStickerSceneV22.A;
                            if (smartImageView6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                                smartImageView6 = null;
                            }
                            EditPreviewStickerSceneV2.LLLIIL(smartImageView5, smartImageView6);
                            SmartImageView smartImageView7 = editPreviewStickerSceneV22.z;
                            if (smartImageView7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("originalView");
                            } else {
                                smartImageView = smartImageView7;
                            }
                            Drawable drawable2 = smartImageView.getDrawable();
                            Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
                            editPreviewStickerSceneV22.w = C1077180e1p.LJ(drawable2, editPreviewStickerSceneV22.H, editPreviewStickerSceneV22.I, 4);
                            return;
                        }
                        if (i != 3 && i != 0) {
                            return;
                        }
                        editPreviewStickerSceneV22.f10921Y = 1;
                        DmtTextView dmtTextView8 = editPreviewStickerSceneV22.B;
                        if (dmtTextView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
                            dmtTextView8 = null;
                        }
                        dmtTextView8.setVisibility(4);
                        ImageView imageView13 = editPreviewStickerSceneV22.C;
                        if (imageView13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutoutLoading");
                            imageView13 = null;
                        }
                        imageView13.setVisibility(0);
                        TextView textView = editPreviewStickerSceneV22.D;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutoutLoadingText");
                            textView = null;
                        }
                        textView.setVisibility(0);
                        ImageView imageView14 = editPreviewStickerSceneV22.E;
                        if (imageView14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutoutLoadingCircle");
                            imageView14 = null;
                        }
                        imageView14.setVisibility(0);
                        ImageView imageView15 = editPreviewStickerSceneV22.E;
                        if (imageView15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutoutLoadingCircle");
                            imageView15 = null;
                        }
                        imageView15.setAlpha(1.0f);
                        ImageView imageView16 = editPreviewStickerSceneV22.C;
                        if (imageView16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutoutLoading");
                            imageView16 = null;
                        }
                        imageView16.clearAnimation();
                        RotateAnimation rotateAnimationLIZ = SaveLocalExtendedKt.LIZ();
                        ImageView imageView17 = editPreviewStickerSceneV22.C;
                        if (imageView17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutoutLoading");
                            imageView17 = null;
                        }
                        imageView17.startAnimation(rotateAnimationLIZ);
                        if (editPreviewStickerSceneV22.f10920X) {
                            String str3 = editPreviewStickerSceneV22.R;
                            if (str3 == null) {
                                return;
                            }
                            editPreviewStickerSceneV22.LLJJL(str3);
                            return;
                        }
                        SmartImageView smartImageView8 = editPreviewStickerSceneV22.z;
                        if (smartImageView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("originalView");
                        } else {
                            smartImageView = smartImageView8;
                        }
                        Drawable drawable3 = smartImageView.getDrawable();
                        Intrinsics.checkNotNullExpressionValue(drawable3, "getDrawable(...)");
                        Bitmap bitmapLJ = C1077180e1p.LJ(drawable3, editPreviewStickerSceneV22.K, editPreviewStickerSceneV22.f10918J, 4);
                        Bitmap.Config config = bitmapLJ.getConfig();
                        if (config == null) {
                            config = Bitmap.Config.ARGB_8888;
                        }
                        Bitmap bitmapCopy = bitmapLJ.copy(config, false);
                        Intrinsics.checkNotNull(bitmapCopy);
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("EditPreviewStickerSceneV2.kt：saveImageAndCutout:bitmap.width=");
                        sb.append(bitmapCopy.getWidth());
                        sb.append(", bitmap.width=");
                        sb.append(bitmapCopy.getHeight());
                        sb.append('}');
                        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
                        editPreviewStickerSceneV22.V0.add(Observable.create(new AOSubscribeS362S0200000_12(bitmapCopy, editPreviewStickerSceneV22, 7)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(editPreviewStickerSceneV22, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), 77), new AConsumerS133S0100000_46((Function1) AFLambdaS362S0000000_9.get$arr$(144), 77)));
                    }
                };
                if (editPreviewStickerSceneV2.Z != null) {
                    j = 300;
                } else {
                    j = 0;
                }
                SceneExtensionsKt.LIZLLL(editPreviewStickerSceneV2, runnable, j);
            }
        });
        DmtTextView dmtTextView6 = this.o;
        if (dmtTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropTv");
            dmtTextView6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1AR0
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view3) {
                long j;
                final EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = this.d;
                Runnable runnable = new Runnable() { // from class: X.1AQr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        Bitmap bitmapLJ;
                        Integer numValueOf;
                        Location location;
                        EditPreviewStickerSceneV2 editPreviewStickerSceneV22 = editPreviewStickerSceneV2;
                        editPreviewStickerSceneV22.getClass();
                        CustomStickerMobHelper.LIZJ(editPreviewStickerSceneV22.f, editPreviewStickerSceneV22.c, "crop");
                        if (!editPreviewStickerSceneV22.V) {
                            boolean z2 = false;
                            if (editPreviewStickerSceneV22.f10921Y == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Integer numValueOf2 = null;
                            if (z) {
                                EditPreviewStickerViewModel editPreviewStickerViewModel2 = editPreviewStickerSceneV22.P0;
                                if (editPreviewStickerViewModel2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    editPreviewStickerViewModel2 = null;
                                }
                                editPreviewStickerViewModel2.cl1();
                            }
                            editPreviewStickerSceneV22.LLJLLL();
                            if (editPreviewStickerSceneV22.U) {
                                SmartImageView smartImageView = editPreviewStickerSceneV22.A;
                                if (smartImageView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cutoutView");
                                    smartImageView = null;
                                }
                                Drawable drawable = smartImageView.getDrawable();
                                Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                                bitmapLJ = C1077180e1p.LJ(drawable, editPreviewStickerSceneV22.L, editPreviewStickerSceneV22.M, 4);
                            } else {
                                SmartImageView smartImageView2 = editPreviewStickerSceneV22.z;
                                if (smartImageView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("originalView");
                                    smartImageView2 = null;
                                }
                                Drawable drawable2 = smartImageView2.getDrawable();
                                Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
                                bitmapLJ = C1077180e1p.LJ(drawable2, editPreviewStickerSceneV22.K, editPreviewStickerSceneV22.f10918J, 4);
                            }
                            editPreviewStickerSceneV22.w = bitmapLJ;
                            CropImageView cropImageView2 = editPreviewStickerSceneV22.p;
                            if (cropImageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                                cropImageView2 = null;
                            }
                            cropImageView2.LJIIL();
                            CropOverlayView cropOverlayView2 = cropImageView2.f10914m;
                            if (cropOverlayView2 != null) {
                                cropOverlayView2.setInitialCropWindowRect(null);
                            }
                            Bitmap bitmap = editPreviewStickerSceneV22.w;
                            if (bitmap != null) {
                                CropImageView cropImageView3 = editPreviewStickerSceneV22.p;
                                if (cropImageView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
                                    cropImageView3 = null;
                                }
                                cropImageView3.setImageBitmap(bitmap);
                            }
                            Bitmap bitmap2 = editPreviewStickerSceneV22.w;
                            if (bitmap2 != null) {
                                SmartImageView smartImageView3 = editPreviewStickerSceneV22.z;
                                if (smartImageView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("originalView");
                                    smartImageView3 = null;
                                }
                                int width = smartImageView3.getWidth();
                                SmartImageView smartImageView4 = editPreviewStickerSceneV22.z;
                                if (smartImageView4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("originalView");
                                    smartImageView4 = null;
                                }
                                Pair pairLLJLLIL = EditPreviewStickerSceneV2.LLJLLIL(width, smartImageView4.getHeight(), bitmap2.getWidth(), bitmap2.getHeight());
                                editPreviewStickerSceneV22.K = ((Number) pairLLJLLIL.getFirst()).intValue();
                                editPreviewStickerSceneV22.f10918J = ((Number) pairLLJLLIL.getSecond()).intValue();
                            }
                            if (editPreviewStickerSceneV22.U && (location = editPreviewStickerSceneV22.Q) != null) {
                                Intrinsics.checkNotNull(location);
                                editPreviewStickerSceneV22.K = location.getWidth();
                                Location location2 = editPreviewStickerSceneV22.Q;
                                Intrinsics.checkNotNull(location2);
                                editPreviewStickerSceneV22.f10918J = location2.getHeight();
                            }
                            C418520GMl c418520GMl = C418520GMl.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("EditPreviewStickerSceneV2#handleCropClickEvent: useCutout && cutoutLocation != null=");
                            if (editPreviewStickerSceneV22.U && editPreviewStickerSceneV22.Q != null) {
                                z2 = true;
                            }
                            sb.append(z2);
                            sb.append(", imageViewWidth=");
                            sb.append(editPreviewStickerSceneV22.K);
                            sb.append(", imageViewHeight=");
                            sb.append(editPreviewStickerSceneV22.f10918J);
                            sb.append(", cutoutLocation?.width=");
                            Location location3 = editPreviewStickerSceneV22.Q;
                            if (location3 != null) {
                                numValueOf = Integer.valueOf(location3.getWidth());
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            sb.append(", cutoutLocation?.height=");
                            Location location4 = editPreviewStickerSceneV22.Q;
                            if (location4 != null) {
                                numValueOf2 = Integer.valueOf(location4.getHeight());
                            }
                            sb.append(numValueOf2);
                            sb.append(", originBitmap=");
                            sb.append(editPreviewStickerSceneV22.w);
                            C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
                            editPreviewStickerSceneV22.LLJLIL(true);
                            editPreviewStickerSceneV22.b1 = editPreviewStickerSceneV22.U;
                        }
                    }
                };
                if (editPreviewStickerSceneV2.Z != null) {
                    j = 300;
                } else {
                    j = 0;
                }
                SceneExtensionsKt.LIZLLL(editPreviewStickerSceneV2, runnable, j);
            }
        });
        View view3 = this.i;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1AQy
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view4) {
                EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = this.d;
                CustomStickerMobHelper.LIZJ(editPreviewStickerSceneV2.f, editPreviewStickerSceneV2.c, "cancel");
                Activity activity = this.d.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        });
        CropImageView cropImageView2 = this.p;
        if (cropImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
            cropImageView2 = null;
        }
        cropImageView2.setOnUIChangeListener(new InterfaceC2183321AQd() { // from class: X.1AQv
            @Override // X.InterfaceC2183321AQd
            public final void LIZIZ() {
                ImageView imageView13 = this.LIZ.y;
                ImageView imageView14 = null;
                if (imageView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reset");
                    imageView13 = null;
                }
                imageView13.setClickable(true);
                ImageView imageView15 = this.LIZ.y;
                if (imageView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reset");
                    imageView15 = null;
                }
                imageView15.setAlpha(1.0f);
                ImageView imageView16 = this.LIZ.u;
                if (imageView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cancelIv");
                } else {
                    imageView14 = imageView16;
                }
                imageView14.setContentDescription(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11766d));
            }

            @Override // X.InterfaceC2183321AQd
            public final void LIZJ(boolean z) {
                ImageView imageView13 = null;
                if (z) {
                    ImageView imageView14 = this.LIZ.s;
                    if (imageView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropFlipIV");
                        imageView14 = null;
                    }
                    imageView14.setClickable(true);
                    ImageView imageView15 = this.LIZ.r;
                    if (imageView15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropRotateIV");
                    } else {
                        imageView13 = imageView15;
                    }
                    imageView13.setClickable(true);
                    return;
                }
                ImageView imageView16 = this.LIZ.s;
                if (imageView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropFlipIV");
                    imageView16 = null;
                }
                imageView16.setClickable(false);
                ImageView imageView17 = this.LIZ.r;
                if (imageView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropRotateIV");
                } else {
                    imageView13 = imageView17;
                }
                imageView13.setClickable(false);
            }

            @Override // X.InterfaceC2183321AQd
            public final void LIZLLL(boolean z) {
                ImageView imageView13 = null;
                if (z) {
                    ImageView imageView14 = this.LIZ.u;
                    if (imageView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cancelIv");
                        imageView14 = null;
                    }
                    imageView14.setAlpha(1.0f);
                    ImageView imageView15 = this.LIZ.u;
                    if (imageView15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cancelIv");
                    } else {
                        imageView13 = imageView15;
                    }
                    imageView13.setContentDescription(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f112a6e));
                    return;
                }
                ImageView imageView16 = this.LIZ.u;
                if (imageView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cancelIv");
                    imageView16 = null;
                }
                imageView16.setAlpha(0.5f);
                ImageView imageView17 = this.LIZ.u;
                if (imageView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cancelIv");
                } else {
                    imageView13 = imageView17;
                }
                imageView13.setContentDescription(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f112282));
            }

            @Override // X.InterfaceC2183321AQd
            public final void LJ(boolean z) {
                ImageView imageView13 = null;
                if (z) {
                    ImageView imageView14 = this.LIZ.v;
                    if (imageView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("redoIv");
                        imageView14 = null;
                    }
                    imageView14.setAlpha(1.0f);
                    ImageView imageView15 = this.LIZ.u;
                    if (imageView15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cancelIv");
                    } else {
                        imageView13 = imageView15;
                    }
                    imageView13.setContentDescription(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f112284));
                    return;
                }
                ImageView imageView16 = this.LIZ.v;
                if (imageView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("redoIv");
                    imageView16 = null;
                }
                imageView16.setAlpha(0.5f);
                ImageView imageView17 = this.LIZ.u;
                if (imageView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cancelIv");
                } else {
                    imageView13 = imageView17;
                }
                imageView13.setContentDescription(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f112285));
            }

            @Override // X.InterfaceC2183321AQd
            public final void LIZ(boolean z) {
                if (z) {
                    EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = this.LIZ;
                    if (editPreviewStickerSceneV2.H0 != null) {
                        return;
                    }
                    ImageView imageView13 = editPreviewStickerSceneV2.s;
                    ImageView imageView14 = null;
                    if (imageView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropFlipIV");
                        imageView13 = null;
                    }
                    imageView13.setVisibility(0);
                    ImageView imageView15 = this.LIZ.r;
                    if (imageView15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cropRotateIV");
                    } else {
                        imageView14 = imageView15;
                    }
                    imageView14.setVisibility(0);
                    this.LIZ.H0 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
                    final EditPreviewStickerSceneV2 editPreviewStickerSceneV22 = this.LIZ;
                    ValueAnimator valueAnimator = editPreviewStickerSceneV22.H0;
                    if (valueAnimator != null) {
                        valueAnimator.setRepeatCount(0);
                        valueAnimator.addUpdateListener(new AUListenerS228S0100000_46(editPreviewStickerSceneV22, 19));
                        valueAnimator.start();
                        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.1AR3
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
                                editPreviewStickerSceneV22.H0 = null;
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ValueAnimator valueAnimator2 = editPreviewStickerSceneV22.H0;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.removeAllListeners();
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                EditPreviewStickerSceneV2 editPreviewStickerSceneV23 = this.LIZ;
                if (editPreviewStickerSceneV23.L0 != null) {
                    return;
                }
                editPreviewStickerSceneV23.L0 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                final EditPreviewStickerSceneV2 editPreviewStickerSceneV24 = this.LIZ;
                ValueAnimator valueAnimator2 = editPreviewStickerSceneV24.L0;
                if (valueAnimator2 != null) {
                    valueAnimator2.setRepeatCount(0);
                    valueAnimator2.addUpdateListener(new AUListenerS228S0100000_46(editPreviewStickerSceneV24, 20));
                    valueAnimator2.start();
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.1AQx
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
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ValueAnimator valueAnimator3 = editPreviewStickerSceneV24.L0;
                            if (valueAnimator3 != null) {
                                valueAnimator3.removeAllListeners();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ImageView imageView16 = editPreviewStickerSceneV24.s;
                            if (imageView16 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cropFlipIV");
                                imageView16 = null;
                            }
                            imageView16.setVisibility(4);
                            ImageView imageView17 = editPreviewStickerSceneV24.r;
                            if (imageView17 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cropRotateIV");
                                imageView17 = null;
                            }
                            imageView17.setVisibility(4);
                            editPreviewStickerSceneV24.L0 = null;
                        }
                    });
                }
            }
        });
        this.W = true;
        int iLJ = FileMetaInfoQueryManager.LJ(7, this.a.getFileLocalUriPath());
        if (iLJ == 0) {
            String fileLocalUriPath3 = this.a.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath3, "getFileLocalUriPath(...)");
            if (TextUtils.isEmpty(fileLocalUriPath3)) {
                bitmapLIZ2 = null;
            } else {
                bitmapLIZ2 = C540660L2f.LIZ(fileLocalUriPath3, new int[]{OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H});
            }
            this.w = bitmapLIZ2;
            this.R = this.a.getFileLocalUriPath();
        } else {
            String fileLocalUriPath4 = this.a.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath4, "getFileLocalUriPath(...)");
            if (TextUtils.isEmpty(fileLocalUriPath4)) {
                bitmapLIZ = null;
            } else {
                bitmapLIZ = C540660L2f.LIZ(fileLocalUriPath4, new int[]{OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H});
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(iLJ);
            if (bitmapLIZ != null) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZ, 0, 0, bitmapLIZ.getWidth(), bitmapLIZ.getHeight(), matrix, true);
                this.w = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    Bitmap.Config config = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    Bitmap bitmapCopy = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copy(config, false);
                    if (bitmapCopy != null) {
                        LLJJIJIIJIL(bitmapCopy, true);
                    }
                }
            }
        }
        Bitmap bitmap = this.w;
        if (bitmap != null) {
            SmartImageView smartImageView = this.z;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalView");
                smartImageView = null;
            }
            smartImageView.setImageBitmap(bitmap);
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            new C420420GTt(zIsLogin);
            if (!zIsLogin) {
                DmtTextView dmtTextView7 = this.o;
                if (dmtTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropTv");
                    dmtTextView7 = null;
                }
                dmtTextView7.setVisibility(4);
                DmtTextView dmtTextView8 = this.B;
                if (dmtTextView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
                    dmtTextView8 = null;
                }
                dmtTextView8.setVisibility(4);
                ImageView imageView13 = this.k;
                if (imageView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutDot");
                    imageView13 = null;
                }
                imageView13.setVisibility(4);
            }
            if (zIsLogin) {
                DmtTextView dmtTextView9 = this.o;
                if (dmtTextView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropTv");
                    dmtTextView9 = null;
                }
                dmtTextView9.setVisibility(0);
                DmtTextView dmtTextView10 = this.B;
                if (dmtTextView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutTv");
                    dmtTextView10 = null;
                }
                dmtTextView10.setVisibility(0);
                ImageView imageView14 = this.k;
                if (imageView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutoutDot");
                    imageView14 = null;
                }
                imageView14.setVisibility(0);
            }
            Bitmap.Config config2 = bitmap.getConfig();
            if (config2 == null) {
                config2 = Bitmap.Config.ARGB_8888;
            }
            this.n = bitmap.copy(config2, false);
            this.F = bitmap.getWidth();
            int height = bitmap.getHeight();
            this.G = height;
            this.H = this.F;
            this.I = height;
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity).LIZ(EditPreviewStickerViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        EditPreviewStickerViewModel editPreviewStickerViewModel2 = (EditPreviewStickerViewModel) jediViewModelLIZ;
        this.P0 = editPreviewStickerViewModel2;
        if (editPreviewStickerViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPreviewStickerViewModel2 = null;
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, editPreviewStickerViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2$initViewModel$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditPreviewStickerState) obj).getCutoutData();
            }
        }, null, new ALambdaS982S0100000_46(this, 95), 2, null);
        EditPreviewStickerViewModel editPreviewStickerViewModel3 = this.P0;
        if (editPreviewStickerViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPreviewStickerViewModel3 = null;
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, editPreviewStickerViewModel3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2$initViewModel$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditPreviewStickerState) obj).getCutoutDataV2();
            }
        }, null, new ALambdaS982S0100000_46(this, 96), 2, null);
        EditPreviewStickerViewModel editPreviewStickerViewModel4 = this.P0;
        if (editPreviewStickerViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPreviewStickerViewModel4 = null;
        }
        subscribeEvent(editPreviewStickerViewModel4, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2$initViewModel$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditPreviewStickerState) obj).getCompressBitmapEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 97));
        EditPreviewStickerViewModel editPreviewStickerViewModel5 = this.P0;
        if (editPreviewStickerViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPreviewStickerViewModel5 = null;
        }
        subscribeEvent(editPreviewStickerViewModel5, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2$initViewModel$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditPreviewStickerState) obj).getCompressOriginalImageSuccess();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 98));
        EditPreviewStickerViewModel editPreviewStickerViewModel6 = this.P0;
        if (editPreviewStickerViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPreviewStickerViewModel6 = null;
        }
        subscribeEvent(editPreviewStickerViewModel6, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2$initViewModel$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditPreviewStickerState) obj).getCompressOriginalImageFailed();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 92));
        EditPreviewStickerViewModel editPreviewStickerViewModel7 = this.P0;
        if (editPreviewStickerViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPreviewStickerViewModel7 = null;
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, editPreviewStickerViewModel7, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2$initViewModel$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditPreviewStickerState) obj).getCutoutError();
            }
        }, null, new ALambdaS982S0100000_46(this, 93), 2, null);
        EditPreviewStickerViewModel editPreviewStickerViewModel8 = this.P0;
        if (editPreviewStickerViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPreviewStickerViewModel8 = null;
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, editPreviewStickerViewModel8, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2$initViewModel$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditPreviewStickerState) obj).getCancel();
            }
        }, null, new ALambdaS982S0100000_46(this, 94), 2, null);
        if (SaliencyCutoutConfigHelper.LIZ() && (fileLocalUriPath = this.a.getFileLocalUriPath()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            EditPreviewStickerViewModel editPreviewStickerViewModel9 = this.P0;
            if (editPreviewStickerViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                editPreviewStickerViewModel = editPreviewStickerViewModel9;
            }
            editPreviewStickerViewModel.b.setValue(2);
            final VEAlgorithm alg = (VEAlgorithm) this.u1.getValue();
            final VEBachCommonImageParam param = (VEBachCommonImageParam) this.v1.getValue();
            final String str3 = this.f;
            Intrinsics.checkNotNullParameter(alg, "alg");
            Intrinsics.checkNotNullParameter(param, "param");
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0TuQ
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Integer> emitter) throws IOException {
                    String strLIZIZ;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    String str4 = str3;
                    if (str4 != null && str4.length() != 0) {
                        strLIZIZ = C2268221DjV.LIZ().LJLL().LJ(str3).LIZLLL(DraftResourceType.STICKER).getAbsolutePath();
                    } else {
                        strLIZIZ = C542750LAg.LIZIZ();
                    }
                    FileUtils.LIZJ(strLIZIZ, false);
                    String first = C765960TuR.LIZ(fileLocalUriPath, null).getFirst();
                    VEBachCommonImageParam vEBachCommonImageParam = param;
                    vEBachCommonImageParam.path = first;
                    vEBachCommonImageParam.algorithmType = VEBachCommonImageType.VEBachAlgorithmTypeMatting;
                    String strTrimIndent = StringsKt__IndentKt.trimIndent(C0QVA.LIZ().LIZ());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C542750LAg.LIZIZ());
                    sb.append(File.separator);
                    sb.append("SaliencyCutout.json");
                    String strRelease = StringBuilderCache.release(sb);
                    File file = new File(strRelease);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    FileUtils.LIZJ(strRelease, true);
                    IOUtils.write(strRelease, strTrimIndent, true);
                    vEBachCommonImageParam.configPath = strRelease;
                    param.outDir = strLIZIZ;
                    C743850Szs c743850Szs = C743850Szs.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("path:");
                    sb2.append(param.path);
                    sb2.append(" configPath:");
                    sb2.append(param.configPath);
                    sb2.append(" outDir:");
                    sb2.append(param.outDir);
                    sb2.append(" cost=");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                    c743850Szs.LJIILIIL("SaliencyCutout", "algCreate", StringBuilderCache.release(sb2));
                    int iInit = alg.init(param);
                    alg.start();
                    emitter.onNext(Integer.valueOf(iInit));
                    emitter.onComplete();
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            this.V0.add(observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS68S0100100_46(this, jCurrentTimeMillis, 10), 77), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 77)));
        }
        CustomStickerMobHelper.LJIIIIZZ(this.f, this.c);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dcc, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJZIJLIL(int r16, int r17, java.lang.String r18) throws android.content.res.Resources.NotFoundException {
        /*
            r15 = this;
            X.0luj r0 = new X.0luj
            r0.<init>()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            boolean r0 = r15.T
            r1 = 1
            r2 = 0
            if (r0 != 0) goto Lbe
            com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropImageView r0 = r15.p
            if (r0 != 0) goto L18
            java.lang.String r0 = "cropImageView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L18:
            boolean r0 = r0.LJIIZILJ()
            if (r0 == 0) goto L22
            boolean r0 = r15.g1
            if (r0 == 0) goto Lbe
        L22:
            r12 = 1
        L23:
            r8 = r18
            if (r8 == 0) goto Lb6
            com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerInfo r6 = new com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerInfo
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r15.b
            if (r0 == 0) goto Lbb
            java.lang.String r7 = r0.getEffectId()
        L31:
            boolean r0 = r15.U
            if (r0 != 0) goto L3d
            boolean r0 = r15.b1
            if (r0 == 0) goto Lb9
            boolean r0 = r15.g1
            if (r0 == 0) goto Lb9
        L3d:
            r11 = 1
        L3e:
            java.lang.String r13 = r15.g
            com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerViewModel r0 = r15.P0
            r4 = -1
            if (r0 == 0) goto Lb7
            int r0 = r0.c
        L47:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
            r10 = r17
            r9 = r16
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
            X.0lt8 r5 = new X.0lt8
            r5.<init>()
            android.app.Application r0 = X.C2268221DjV.LIZIZ()
            android.content.res.Resources r3 = r0.getResources()
            r0 = 2131854872(0x7f118618, float:1.9343431E38)
            java.lang.String r3 = r3.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r5.LIZ = r3
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r15.b
            java.lang.String r3 = ""
            if (r0 == 0) goto L79
            java.lang.String r0 = r0.getEffectId()
            if (r0 != 0) goto L7a
        L79:
            r0 = r3
        L7a:
            r5.LIZIZ = r0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r15.b
            if (r0 == 0) goto L87
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L87
            r3 = r0
        L87:
            r5.LIZJ = r3
            r5.LIZLLL = r1
            X.C1379300lt7.LJ(r5)
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            java.lang.String r0 = "custom_sticker_image_info"
            r3.putExtra(r0, r6)
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r15.b
            boolean r0 = r1 instanceof android.os.Parcelable
            if (r0 == 0) goto L9f
            r2 = r1
        L9f:
            java.lang.String r0 = "custom_sticker"
            r3.putExtra(r0, r2)
            android.app.Activity r0 = r15.getActivity()
            if (r0 == 0) goto Lad
            r0.setResult(r4, r3)
        Lad:
            android.app.Activity r0 = r15.getActivity()
            if (r0 == 0) goto Lb6
            r0.finish()
        Lb6:
            return
        Lb7:
            r0 = -1
            goto L47
        Lb9:
            r11 = 0
            goto L3e
        Lbb:
            r7 = r2
            goto L31
        Lbe:
            r12 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2.LLJZIJLIL(int, int, java.lang.String):void");
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    public static Pair LLJLLIL(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        float f = i;
        float f2 = i2;
        float f3 = i3 / i4;
        if (f3 > f / f2) {
            i6 = (int) (f / f3);
            i5 = i;
        } else {
            i5 = (int) (f2 * f3);
            i6 = i2;
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPreviewStickerSceneV2#getDisPlayWidthHeight: viewWidth=");
        sb.append(i);
        sb.append(", viewHeight=");
        sb.append(i2);
        sb.append(", realWidth=");
        sb.append(i3);
        sb.append(", realHeight=");
        sb.append(i4);
        sb.append(", displayWidth=");
        sb.append(i5);
        sb.append(", displayHeight=");
        sb.append(i6);
        C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
        return new Pair(Integer.valueOf(i5), Integer.valueOf(i6));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    public EditPreviewStickerSceneV2(MediaModel mediaModel, Effect effect, String str, String str2, String str3, String str4, String str5, Boolean bool) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        this.a = mediaModel;
        this.b = effect;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = bool;
        this.N = 1.0f;
        this.f10920X = true;
        this.V0 = new CompositeDisposable();
        this.u1 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(125));
        this.v1 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(126));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
