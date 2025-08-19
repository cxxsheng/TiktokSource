package com.bytedance.android.livesdk.widget.crop;

import X.C071K;
import X.C1480860oWv;
import X.C1481000oX9;
import X.C1621630sBy;
import X.C2295061Elh;
import X.C538000Kwd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.event.ReleaseSensitivePermissionEvent;
import com.bytedance.android.live.effect.event.ReleaseStatus;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.crop.CustomEmojiCropFragment;
import com.bytedance.android.livesdk.widget.crop.PinchImageView;
import com.bytedance.android.livesdk.widget.crop.PreviewBoxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public class CustomEmojiCropFragment extends AbsCropFragment {
    public static final C1481000oX9 Companion = new Object() { // from class: X.0oX9
    };
    public final boolean mCancelable;
    public Uri mFileUri;
    public TextView mInstruction;
    public ImageView mRatioIv3Div1;
    public ImageView mRatioIv4Div3;
    public ConstraintLayout mRatioLayout;
    public float mRectMargin;
    public int mRectRatioType;
    public ImageView mReset;
    public Rect mWindowRect;
    public float mRectRatio = 1.0f;
    public String mRequestPage = "";
    public float mRadius = 38.0f;
    public final int mLayoutId = R.layout.__res_0x7f0d38fb;
    public final boolean needCompress = true;
    public final int maxBitmapSize = 307200;

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/widget/crop/CustomEmojiCropFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomEmojiCropFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    public boolean getMCancelable() {
        return this.mCancelable;
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    public int getMLayoutId() {
        return this.mLayoutId;
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    public int getMaxBitmapSize() {
        return this.maxBitmapSize;
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    public boolean getNeedCompress() {
        return this.needCompress;
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    public void bindOtherViewsById() {
        TextView textView;
        View mRootView = getMRootView();
        if (mRootView != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._2hn_res_0x7f0ab93c);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.mInstruction = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.nf3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.mReset = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.ve__res_0x7f0a8ca1);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.mRatioLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.ve_);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.mRatioIv4Div3 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.ve__res_0x7f0a8c9e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.mRatioIv3Div1 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            setMLoadingLayout((DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.ffp));
            DouyinLoadingLayout mLoadingLayout = getMLoadingLayout();
            if (mLoadingLayout != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mLoadingLayout, R.id.gb4)) != null) {
                textView.setText("保存中");
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
        }
    }

    public final C2295061Elh saveToFile() throws IOException {
        String absolutePath;
        File fileLJII = C1480860oWv.LJII(getActivity(), "head");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveEmojiCrop.png_");
        sb.append(System.currentTimeMillis());
        File file = new File(fileLJII, StringBuilderCache.release(sb));
        PinchImageView mCropImage = getMCropImage();
        Bitmap originalBitmap = getOriginalBitmap();
        String absolutePath2 = null;
        if (mCropImage != null && originalBitmap != null) {
            Pair<Bitmap, Integer> roundCornerCroppedBitmap = getRoundCornerCroppedBitmap(mCropImage, originalBitmap);
            Bitmap first = roundCornerCroppedBitmap.getFirst();
            if (first == null) {
                return new C2295061Elh(null, roundCornerCroppedBitmap.getSecond().intValue());
            }
            String parent = file.getParent();
            Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            boolean zLIZIZ = C538000Kwd.LIZIZ(getMaxBitmapSize(), first, parent, name, getNeedCompress());
            first.recycle();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveToFile: ");
            if (zLIZIZ) {
                absolutePath = file.getAbsolutePath();
            } else {
                absolutePath = "null";
            }
            sb2.append(absolutePath);
            ALogger.d("CustomEmojiCropFragment", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("saveBitmapToSD status: ");
            sb3.append(zLIZIZ);
            sb3.append(' ');
            sb3.append(file.length());
            ALogger.d("CustomEmojiCropFragment", StringBuilderCache.release(sb3));
            if (zLIZIZ) {
                absolutePath2 = file.getAbsolutePath();
            }
            return new C2295061Elh(absolutePath2, R.string.__res_0x7f11aa39);
        }
        return new C2295061Elh(null, R.string.__res_0x7f11aa39);
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    public void initView() {
        if (TextUtils.isEmpty(getOriginPath())) {
            ToastUtil.centerToast(R.string.__res_0x7f11aa33);
            dismiss();
            return;
        }
        int pictureDegree = BitmapUtils.readPictureDegree(getOriginPath());
        Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(getOriginPath(), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        if (bitmapFromSD == null && (this.mFileUri == null || (bitmapFromSD = BitmapUtils.decodeBitmap(C1621630sBy.LJI().getContentResolver(), this.mFileUri, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL)) == null)) {
            ToastUtil.centerToast(R.string.__res_0x7f11a3b8);
            dismiss();
            return;
        }
        setOriginalBitmap(BitmapUtils.rotateBitmap(bitmapFromSD, pictureDegree));
        PinchImageView mCropImage = getMCropImage();
        if (mCropImage != null) {
            mCropImage.setImageBitmap(getOriginalBitmap());
        }
        PreviewBoxView mPreviewWindow = getMPreviewWindow();
        if (mPreviewWindow != null) {
            mPreviewWindow.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1Elm
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    Rect visibleRect;
                    CustomEmojiCropFragment customEmojiCropFragment = this.a;
                    if (customEmojiCropFragment.mWindowRect == null) {
                        PreviewBoxView mPreviewWindow2 = customEmojiCropFragment.getMPreviewWindow();
                        if (mPreviewWindow2 != null) {
                            visibleRect = mPreviewWindow2.getVisibleRect();
                        } else {
                            visibleRect = null;
                        }
                        customEmojiCropFragment.mWindowRect = visibleRect;
                        PinchImageView mCropImage2 = this.a.getMCropImage();
                        if (mCropImage2 != null) {
                            mCropImage2.setDisplayWindowRect(this.a.mWindowRect);
                        }
                    }
                }
            });
        }
        PreviewBoxView mPreviewWindow2 = getMPreviewWindow();
        if (mPreviewWindow2 != null) {
            mPreviewWindow2.e = PreviewBoxView.ShapeType.ROUND_RECTANGLE;
            mPreviewWindow2.h = true;
            mPreviewWindow2.l = C1621630sBy.LIZIZ(this.mRadius);
            mPreviewWindow2.f = this.mRectRatio;
            mPreviewWindow2.d = (int) C1621630sBy.LIZIZ(this.mRectMargin);
            mPreviewWindow2.k = 0.7f;
        }
        PinchImageView mCropImage2 = getMCropImage();
        if (mCropImage2 != null) {
            mCropImage2.setNeedScaleToMin(true);
        }
        TextView mCancel = getMCancel();
        if (mCancel != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mCancel, new ACListenerS43S0100000_6(this, 300));
        }
        TextView mConfirm = getMConfirm();
        if (mConfirm != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mConfirm, new ACListenerS41S0100000_3(this, 238));
        }
        ImageView imageView = this.mReset;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mReset");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 301));
        ConstraintLayout constraintLayout = this.mRatioLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRatioLayout");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        TextView textView = this.mInstruction;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstruction");
            textView = null;
        }
        textView.setVisibility(8);
        ImageView imageView3 = this.mRatioIv4Div3;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRatioIv4Div3");
            imageView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 843));
        ImageView imageView4 = this.mRatioIv3Div1;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRatioIv3Div1");
            imageView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS40S0100000_2(this, 844));
        if (this.mRectRatioType == 0) {
            ImageView imageView5 = this.mRatioIv4Div3;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRatioIv4Div3");
                imageView5 = null;
            }
            imageView5.setImageResource(R.drawable.__res_0x7f086775);
            ImageView imageView6 = this.mRatioIv3Div1;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRatioIv3Div1");
            } else {
                imageView2 = imageView6;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f086774);
            return;
        }
        ImageView imageView7 = this.mRatioIv4Div3;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRatioIv4Div3");
            imageView7 = null;
        }
        imageView7.setImageResource(R.drawable.__res_0x7f086776);
        ImageView imageView8 = this.mRatioIv3Div1;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRatioIv3Div1");
        } else {
            imageView2 = imageView8;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f086773);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.End));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Window window2;
        Window window3;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null) {
            window3.setLayout(-1, -1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    private final Bitmap getRoundCornerBitmap(Bitmap bitmap) {
        float f;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        if (this.mRectRatioType == 0) {
            f = 153.0f;
        } else {
            f = 343.0f;
        }
        float width = (bitmap.getWidth() / C1621630sBy.LIZIZ(f)) * C1621630sBy.LIZIZ(this.mRadius);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor((int) 4282532418L);
        canvas.drawRoundRect(rectF, width, width, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        bitmap.recycle();
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        float f;
        float f2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("originalUrl");
            String str = "";
            if (string == null) {
                string = "";
            }
            setOriginPath(string);
            String string2 = arguments.getString("originalUri");
            if (string2 != null && (!StringsKt__StringsKt.isBlank(string2))) {
                try {
                    this.mFileUri = Uri.parse(string2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus30", "oc", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            this.mRectRatioType = arguments.getInt("rectRatioType");
            String string3 = arguments.getString("requestPage");
            if (string3 != null) {
                str = string3;
            }
            this.mRequestPage = str;
        }
        int i = this.mRectRatioType;
        if (i == 0) {
            f = 0.75f;
        } else {
            f = 0.33f;
        }
        this.mRectRatio = f;
        if (i == 0) {
            f2 = 111.0f;
        } else {
            f2 = 16.0f;
        }
        this.mRectMargin = f2;
    }

    public final void toggleRatioType(int i) {
        if (this.mRectRatioType != i) {
            this.mRectRatioType = i;
            Rect visibleRect = null;
            if (i != 0) {
                if (i == 1) {
                    ImageView imageView = this.mRatioIv4Div3;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRatioIv4Div3");
                        imageView = null;
                    }
                    imageView.setImageResource(R.drawable.__res_0x7f086776);
                    ImageView imageView2 = this.mRatioIv3Div1;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRatioIv3Div1");
                        imageView2 = null;
                    }
                    imageView2.setImageResource(R.drawable.__res_0x7f086773);
                    this.mRectRatio = 0.33f;
                    this.mRectMargin = 16.0f;
                }
            } else {
                ImageView imageView3 = this.mRatioIv4Div3;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRatioIv4Div3");
                    imageView3 = null;
                }
                imageView3.setImageResource(R.drawable.__res_0x7f086775);
                ImageView imageView4 = this.mRatioIv3Div1;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRatioIv3Div1");
                    imageView4 = null;
                }
                imageView4.setImageResource(R.drawable.__res_0x7f086774);
                this.mRectRatio = 0.75f;
                this.mRectMargin = 111.0f;
            }
            PreviewBoxView mPreviewWindow = getMPreviewWindow();
            if (mPreviewWindow != null) {
                mPreviewWindow.f = this.mRectRatio;
                mPreviewWindow.d = (int) C1621630sBy.LIZIZ(this.mRectMargin);
                mPreviewWindow.i = null;
                mPreviewWindow.LIZ();
                mPreviewWindow.invalidate();
            }
            PreviewBoxView mPreviewWindow2 = getMPreviewWindow();
            if (mPreviewWindow2 != null) {
                visibleRect = mPreviewWindow2.getVisibleRect();
            }
            this.mWindowRect = visibleRect;
            PinchImageView mCropImage = getMCropImage();
            if (mCropImage != null) {
                mCropImage.setDisplayWindowRect(this.mWindowRect);
            }
            PinchImageView mCropImage2 = getMCropImage();
            if (mCropImage2 != null) {
                mCropImage2.LJIIL();
            }
        }
    }

    private final Pair<Bitmap, Integer> getRoundCornerCroppedBitmap(PinchImageView pinchImageView, Bitmap bitmap) {
        RectF rectFLJIIIIZZ = pinchImageView.LJIIIIZZ(null);
        if (this.mWindowRect == null) {
            ALogger.d("CustomEmojiCropFragment", "getCropBitmap mWindowRect is null");
        }
        if (this.mWindowRect == null) {
            return new Pair<>(bitmap, Integer.valueOf(R.string.__res_0x7f11a02c));
        }
        float width = bitmap.getWidth() / rectFLJIIIIZZ.width();
        float height = bitmap.getHeight() / rectFLJIIIIZZ.height();
        boolean z = false;
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) ((r2.left - rectFLJIIIIZZ.left) * width), 0);
        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((int) ((r2.top - rectFLJIIIIZZ.top) * height), 0);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) (r2.width() * width), bitmap.getWidth() - iCoerceAtLeast);
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost((int) (r2.height() * height), bitmap.getHeight() - iCoerceAtLeast2);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, iCoerceAtLeast, iCoerceAtLeast2, iCoerceAtMost, iCoerceAtMost2);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        if (C538000Kwd.LIZ(iCoerceAtLeast, iCoerceAtLeast2, bitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap)) {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("crop is successful ");
            sb.append(width);
            sb.append(' ');
            sb.append(height);
            sb.append(' ');
            sb.append(iCoerceAtLeast);
            sb.append(' ');
            sb.append(iCoerceAtLeast2);
            sb.append(' ');
            sb.append(iCoerceAtMost);
            sb.append(' ');
            sb.append(iCoerceAtMost2);
            sb.append(", croppedBitmap byteCount: ");
            sb.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getByteCount());
            ALogger.i("CustomEmojiCropFragment", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iCoerceAtLeast);
            sb2.append(' ');
            sb2.append(iCoerceAtLeast2);
            sb2.append(' ');
            sb2.append(iCoerceAtMost);
            sb2.append(' ');
            sb2.append(iCoerceAtMost2);
            sb2.append(' ');
            sb2.append(bitmap.getWidth());
            sb2.append(' ');
            sb2.append(bitmap.getHeight());
            sb2.append(' ');
            sb2.append(bitmap.getConfig());
            ALogger.e("CustomEmojiCropFragment", StringBuilderCache.release(sb2));
        }
        return new Pair<>(getRoundCornerBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap), Integer.valueOf(R.string.__res_0x7f11a02c));
    }
}
