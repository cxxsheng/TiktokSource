package com.bytedance.android.livesdk.widget.crop;

import X.C071K;
import X.C08LU;
import X.C1451800nm3;
import X.C1480860oWv;
import X.C2295061Elh;
import X.C538000Kwd;
import X.InterfaceC2295071Eli;
import Y.ACListenerS43S0100000_6;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.event.ReleaseSensitivePermissionEvent;
import com.bytedance.android.live.effect.event.ReleaseStatus;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.crop.CustomCoverCropFragment;
import com.bytedance.android.livesdk.widget.crop.PinchImageView;
import com.bytedance.android.livesdk.widget.crop.PreviewBoxView;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class CustomCoverCropFragment extends AbsCropFragment {
    public static final C1451800nm3 Companion = new C1451800nm3();
    public boolean isOval;
    public VideoView mCoverVideo;
    public int mRectMargin;
    public boolean mReturnFlag;
    public TextView mTitleText;
    public Rect mWindowRect;
    public final int maxBitmapSize;
    public final boolean needCompress;
    public Uri originalUri;
    public String mEnterFrom = "";
    public int mMinCropWidth = 750;
    public int mMinCropHeight = 750;
    public float mRectRatio = 1.0f;
    public final boolean mCancelable = true;
    public final int mLayoutId = R.layout.__res_0x7f0d38fa;

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/widget/crop/CustomCoverCropFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomCoverCropFragment";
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
            this.mCoverVideo = (VideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._0_m_res_0x7f0ab13a);
            this.mTitleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._3fi_res_0x7f0abf36);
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
        System.currentTimeMillis();
        File fileLJII = C1480860oWv.LJII(getActivity(), "head");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveCoverCrop.png_");
        sb.append(System.currentTimeMillis());
        File file = new File(fileLJII, StringBuilderCache.release(sb));
        Pair<Bitmap, Integer> cropBitmap = getCropBitmap(getMCropImage(), getOriginalBitmap());
        Bitmap first = cropBitmap.getFirst();
        String absolutePath2 = null;
        if (first == null) {
            return new C2295061Elh(null, cropBitmap.getSecond().intValue());
        }
        String parent = file.getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        boolean zLIZIZ = C538000Kwd.LIZIZ(getMaxBitmapSize(), first, parent, name, getNeedCompress());
        first.recycle();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("saveToFile:");
        if (zLIZIZ) {
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = "null";
        }
        sb2.append(absolutePath);
        ALogger.d("CropFragment", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("saveBitmapToSD status: ");
        sb3.append(zLIZIZ);
        sb3.append(' ');
        sb3.append(file.length());
        ALogger.d("CropFragment", StringBuilderCache.release(sb3));
        System.currentTimeMillis();
        if (zLIZIZ) {
            absolutePath2 = file.getAbsolutePath();
        }
        return new C2295061Elh(absolutePath2, R.string.__res_0x7f11aa39);
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    public void initView() throws IOException {
        PreviewBoxView.ShapeType shapeType;
        ContentResolver contentResolver;
        Integer numValueOf = null;
        if (this.originalUri != null) {
            Context context = getContext();
            if (context != null) {
                contentResolver = context.getContentResolver();
            } else {
                contentResolver = null;
            }
            Bitmap bitmapDecodeBitmap = BitmapUtils.decodeBitmap(contentResolver, this.originalUri, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            if (bitmapDecodeBitmap == null) {
                ToastUtil.centerToast(R.string.__res_0x7f11a3b8);
                dismiss();
                return;
            }
            setOriginalBitmap(BitmapUtils.rotateBitmap(bitmapDecodeBitmap, C1480860oWv.LJ(bitmapDecodeBitmap)));
            PinchImageView mCropImage = getMCropImage();
            if (mCropImage != null) {
                mCropImage.setImageBitmap(getOriginalBitmap());
            }
            PinchImageView mCropImage2 = getMCropImage();
            if (mCropImage2 != null) {
                mCropImage2.setVisibility(0);
            }
            VideoView videoView = this.mCoverVideo;
            if (videoView != null) {
                videoView.setVisibility(8);
            }
        } else {
            if (TextUtils.isEmpty(getOriginPath())) {
                ToastUtil.centerToast(R.string.__res_0x7f11aa33);
                dismiss();
                return;
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) getOriginPath(), new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 2 && Intrinsics.areEqual(listSplit$default.get(1), "mp4")) {
                previewCoverVideo(getOriginPath());
            } else {
                System.currentTimeMillis();
                int pictureDegree = BitmapUtils.readPictureDegree(getOriginPath());
                Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(getOriginPath(), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                if (bitmapFromSD == null) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a3b8);
                    dismiss();
                    return;
                }
                System.currentTimeMillis();
                setOriginalBitmap(BitmapUtils.rotateBitmap(bitmapFromSD, pictureDegree));
                PinchImageView mCropImage3 = getMCropImage();
                if (mCropImage3 != null) {
                    mCropImage3.setImageBitmap(getOriginalBitmap());
                }
                PinchImageView mCropImage4 = getMCropImage();
                if (mCropImage4 != null) {
                    mCropImage4.setVisibility(0);
                }
                VideoView videoView2 = this.mCoverVideo;
                if (videoView2 != null) {
                    videoView2.setVisibility(8);
                }
            }
        }
        StringBuilder sb = new StringBuilder("original bitmap byteCount:");
        Bitmap originalBitmap = getOriginalBitmap();
        if (originalBitmap != null) {
            numValueOf = Integer.valueOf(originalBitmap.getByteCount());
        }
        sb.append(numValueOf);
        ALogger.i("CropFragment", sb.toString());
        PreviewBoxView mPreviewWindow = getMPreviewWindow();
        if (mPreviewWindow != null) {
            mPreviewWindow.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1Ell
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    Rect visibleRect;
                    CustomCoverCropFragment customCoverCropFragment = this.a;
                    if (customCoverCropFragment.mWindowRect == null) {
                        PreviewBoxView mPreviewWindow2 = customCoverCropFragment.getMPreviewWindow();
                        if (mPreviewWindow2 != null) {
                            visibleRect = mPreviewWindow2.getVisibleRect();
                        } else {
                            visibleRect = null;
                        }
                        customCoverCropFragment.mWindowRect = visibleRect;
                        PinchImageView mCropImage5 = this.a.getMCropImage();
                        if (mCropImage5 != null) {
                            mCropImage5.setDisplayWindowRect(this.a.mWindowRect);
                        }
                    }
                }
            });
        }
        SwitchModeFrameLayout mCropContainer = getMCropContainer();
        if (mCropContainer != null) {
            mCropContainer.setInterceptor(new C08LU() { // from class: X.1CIu
                @Override // X.C08LU, X.C08LT
                public void onInterceptTouchEvent(MotionEvent motionEvent) {
                    Rect visibleRect;
                    if (motionEvent != null) {
                        if (motionEvent.getAction() == 0) {
                            PreviewBoxView mPreviewWindow2 = this.LIZ.getMPreviewWindow();
                            if (mPreviewWindow2 != null) {
                                ValueAnimator valueAnimator = mPreviewWindow2.c;
                                if (valueAnimator != null && valueAnimator.isStarted()) {
                                    mPreviewWindow2.c.cancel();
                                }
                                if (Math.abs(mPreviewWindow2.j - 0.7f) >= Float.MIN_NORMAL) {
                                    mPreviewWindow2.j = 0.7f;
                                    mPreviewWindow2.setAlpha(0.7f);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (motionEvent.getAction() != 1) {
                            return;
                        }
                        CustomCoverCropFragment customCoverCropFragment = this.LIZ;
                        if (customCoverCropFragment.mWindowRect == null) {
                            PreviewBoxView mPreviewWindow3 = customCoverCropFragment.getMPreviewWindow();
                            if (mPreviewWindow3 != null) {
                                visibleRect = mPreviewWindow3.getVisibleRect();
                            } else {
                                visibleRect = null;
                            }
                            customCoverCropFragment.mWindowRect = visibleRect;
                        }
                        PreviewBoxView mPreviewWindow4 = this.LIZ.getMPreviewWindow();
                        if (mPreviewWindow4 == null) {
                            return;
                        }
                        mPreviewWindow4.LIZIZ();
                    }
                }
            });
        }
        if (this.mMinCropWidth == 0) {
            this.mMinCropWidth = 250;
        }
        if (this.mMinCropHeight == 0) {
            this.mMinCropHeight = 250;
        }
        TextView textView = this.mTitleText;
        if (textView != null) {
            textView.setText("封面最小尺寸要求为" + this.mMinCropWidth + " x " + this.mMinCropHeight);
        }
        PreviewBoxView mPreviewWindow2 = getMPreviewWindow();
        if (mPreviewWindow2 != null) {
            if (this.isOval) {
                shapeType = PreviewBoxView.ShapeType.OVAL;
            } else {
                shapeType = PreviewBoxView.ShapeType.RECTANGLE;
            }
            mPreviewWindow2.e = shapeType;
            mPreviewWindow2.f = this.mRectRatio;
            mPreviewWindow2.d = this.mRectMargin;
        }
        TextView mCancel = getMCancel();
        if (mCancel != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mCancel, new ACListenerS43S0100000_6(this, 298));
        }
        TextView mConfirm = getMConfirm();
        if (mConfirm != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mConfirm, new ACListenerS43S0100000_6(this, 299));
        }
        final PreviewBoxView mPreviewWindow3 = getMPreviewWindow();
        if (mPreviewWindow3 != null) {
            TimonTransmit.android_view_View_postDelayed(mPreviewWindow3, new Runnable() { // from class: X.1CIt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    mPreviewWindow3.LIZIZ();
                }
            }, 1000L);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        InterfaceC2295071Eli mCropCallback = getMCropCallback();
        if (mCropCallback != null) {
            mCropCallback.LIZ(this.mReturnFlag);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.End));
    }

    private final void previewCoverVideo(String str) {
        if (this.mCoverVideo == null) {
            return;
        }
        PinchImageView mCropImage = getMCropImage();
        if (mCropImage != null) {
            mCropImage.setVisibility(8);
        }
        VideoView videoView = this.mCoverVideo;
        Intrinsics.checkNotNull(videoView);
        videoView.setVisibility(0);
        VideoView videoView2 = this.mCoverVideo;
        Intrinsics.checkNotNull(videoView2);
        videoView2.setVideoPath(str);
        VideoView videoView3 = this.mCoverVideo;
        Intrinsics.checkNotNull(videoView3);
        videoView3.setMediaController(new MediaController(getActivity()));
        VideoView videoView4 = this.mCoverVideo;
        Intrinsics.checkNotNull(videoView4);
        videoView4.start();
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
            window.setStatusBarColor(0);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("originalUrl");
            String str = "";
            if (string == null) {
                string = "";
            }
            setOriginPath(string);
            this.isOval = arguments.getBoolean("isOval");
            this.mRectRatio = arguments.getFloat("rectRatio");
            this.mRectMargin = arguments.getInt("rectMargin");
            this.mMinCropWidth = arguments.getInt("minImageWidth");
            this.mMinCropHeight = arguments.getInt("minImageHeight");
            String string2 = arguments.getString("enterFrom");
            if (string2 != null) {
                str = string2;
            }
            this.mEnterFrom = str;
            String string3 = arguments.getString("originalUri");
            if (string3 != null) {
                this.originalUri = Uri.parse(string3);
            }
        }
    }

    private final Pair<Bitmap, Integer> getCropBitmap(PinchImageView pinchImageView, Bitmap bitmap) {
        if (pinchImageView != null && bitmap != null) {
            RectF rectFLJIIIIZZ = pinchImageView.LJIIIIZZ(null);
            if (this.mWindowRect == null) {
                ALogger.d("CropFragment", "getCropBitmap mWindowRect is null");
            }
            if (this.mWindowRect == null) {
                return new Pair<>(bitmap, Integer.valueOf(R.string.__res_0x7f11a02c));
            }
            float width = bitmap.getWidth() / rectFLJIIIIZZ.width();
            float height = bitmap.getHeight() / rectFLJIIIIZZ.height();
            boolean z = false;
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) ((r3.left - rectFLJIIIIZZ.left) * width), 0);
            int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((int) ((r3.top - rectFLJIIIIZZ.top) * height), 0);
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) (r3.width() * width), bitmap.getWidth() - iCoerceAtLeast);
            int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost((int) (r3.height() * height), bitmap.getHeight() - iCoerceAtLeast2);
            if (iCoerceAtMost >= this.mMinCropWidth && iCoerceAtMost2 >= this.mMinCropHeight) {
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
                    sb.append(",croppedBitmap byteCount:");
                    sb.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getByteCount());
                    ALogger.i("CropFragment", StringBuilderCache.release(sb));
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
                    ALogger.e("CropFragment", StringBuilderCache.release(sb2));
                }
                return new Pair<>(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Integer.valueOf(R.string.__res_0x7f11a02c));
            }
            if (iCoerceAtLeast != 0 && iCoerceAtLeast2 != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("whole image too small w=");
                sb3.append(iCoerceAtMost);
                sb3.append(",h=");
                sb3.append(iCoerceAtMost2);
                ALogger.w("CropFragment", StringBuilderCache.release(sb3));
                return new Pair<>(null, Integer.valueOf(R.string.__res_0x7f11aa3c));
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("crop image too small :minWidth=");
            sb4.append(this.mMinCropWidth);
            sb4.append(",minHeight=");
            sb4.append(this.mMinCropHeight);
            sb4.append(",w=");
            sb4.append(iCoerceAtMost);
            sb4.append(",h=");
            sb4.append(iCoerceAtMost2);
            ALogger.w("CropFragment", StringBuilderCache.release(sb4));
            this.mReturnFlag = true;
            return new Pair<>(null, Integer.valueOf(R.string.__res_0x7f11aa3d));
        }
        return new Pair<>(null, -1);
    }
}
