package com.bytedance.android.livesdk.widget.crop;

import X.C071K;
import X.C1408160mdf;
import X.C1480860oWv;
import X.C1481050oXE;
import X.C21202417rP;
import X.C2295061Elh;
import X.C538000Kwd;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.widget.crop.CustomVipGiftNPCropFragment;
import com.bytedance.android.livesdk.widget.crop.PinchImageView;
import com.bytedance.android.livesdk.widget.crop.PreviewBoxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class CustomVipGiftNPCropFragment extends AbsCropFragment {
    public final boolean mCancelable;
    public Uri mOriginUri;
    public float mRadius;
    public int mRectMargin;
    public int mRectRatioType;
    public ImageView mReset;
    public Rect mWindowRect;
    public static final C1481050oXE Companion = new C1481050oXE();
    public static final int ROTATE_270 = 270;
    public static final int ROTATE_180 = 180;
    public static final int ROTATE_90 = 90;
    public static final int ROTATE_QUALITY = 50;
    public float mRectRatio = 1.66f;
    public String mRequestPage = "";
    public final int mLayoutId = R.layout.__res_0x7f0d3902;
    public final boolean needCompress = true;
    public int maxBitmapSize = 60;

    public static int com_bytedance_android_livesdk_widget_crop_CustomVipGiftNPCropFragment_1007281648_android_media_ExifInterface_getAttributeInt(ExifInterface exifInterface, String str, int i) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(1007281648);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/widget/crop/CustomVipGiftNPCropFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomVipGiftNPCropFragment";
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
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.nf3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.mReset = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            setMLoadingLayout((DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.ffp));
            DouyinLoadingLayout mLoadingLayout = getMLoadingLayout();
            if (mLoadingLayout != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mLoadingLayout, R.id.gb4)) != null) {
                textView.setText("保存中");
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, android.graphics.BitmapFactory$Options] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, android.graphics.BitmapFactory$Options] */
    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    public void initView() {
        Uri uri = this.mOriginUri;
        if (uri == null) {
            ToastUtil.centerToast(R.string.__res_0x7f11aa33);
            dismiss();
            return;
        }
        int pictureDegree = readPictureDegree(uri);
        if (getContext() == null) {
            return;
        }
        Uri uri2 = this.mOriginUri;
        ImageView imageView = null;
        if (uri2 != null) {
            C1481050oXE c1481050oXE = Companion;
            Context context = getContext();
            c1481050oXE.getClass();
            if (context != null) {
                try {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = new BitmapFactory.Options();
                    InputStream inputStreamLIZIZ = C1481050oXE.LIZIZ(context, uri2);
                    if (inputStreamLIZIZ != null) {
                        try {
                            Object obj = objectRef.element;
                            ((BitmapFactory.Options) obj).inJustDecodeBounds = true;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamLIZIZ, null, (BitmapFactory.Options) obj);
                            CloseableKt.closeFinally(inputStreamLIZIZ, null);
                        } finally {
                            th = th;
                        }
                    }
                    Object obj2 = objectRef.element;
                    int i = ((BitmapFactory.Options) obj2).outWidth;
                    int i2 = ((BitmapFactory.Options) obj2).outHeight;
                    int i3 = 1;
                    while (true) {
                        if (i / 2 < 2000 && i2 / 2 < 2000) {
                            break;
                        }
                        i /= 2;
                        i2 /= 2;
                        i3 *= 2;
                    }
                    ?? options = new BitmapFactory.Options();
                    objectRef.element = options;
                    ((BitmapFactory.Options) options).inSampleSize = i3;
                    ((BitmapFactory.Options) options).inPurgeable = true;
                    ((BitmapFactory.Options) options).inPreferredConfig = Bitmap.Config.RGB_565;
                    inputStreamLIZIZ = C1481050oXE.LIZIZ(context, uri2);
                    try {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamLIZIZ, null, (BitmapFactory.Options) objectRef.element);
                        CloseableKt.closeFinally(inputStreamLIZIZ, null);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                            setOriginalBitmap(BitmapUtils.rotateBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, pictureDegree));
                            PinchImageView mCropImage = getMCropImage();
                            if (mCropImage != null) {
                                mCropImage.setImageBitmap(getOriginalBitmap());
                            }
                            PreviewBoxView mPreviewWindow = getMPreviewWindow();
                            if (mPreviewWindow != null) {
                                mPreviewWindow.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1Elp
                                    @Override // android.view.View.OnLayoutChangeListener
                                    public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                                        Rect visibleRect;
                                        CustomVipGiftNPCropFragment customVipGiftNPCropFragment = this.a;
                                        if (customVipGiftNPCropFragment.mWindowRect == null) {
                                            PreviewBoxView mPreviewWindow2 = customVipGiftNPCropFragment.getMPreviewWindow();
                                            if (mPreviewWindow2 != null) {
                                                visibleRect = mPreviewWindow2.getVisibleRect();
                                            } else {
                                                visibleRect = null;
                                            }
                                            customVipGiftNPCropFragment.mWindowRect = visibleRect;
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
                                mPreviewWindow2.e = PreviewBoxView.ShapeType.RECTANGLE;
                                mPreviewWindow2.h = true;
                                mPreviewWindow2.l = this.mRadius;
                                mPreviewWindow2.f = this.mRectRatio;
                                mPreviewWindow2.d = this.mRectMargin;
                                mPreviewWindow2.k = 0.7f;
                            }
                            PinchImageView mCropImage2 = getMCropImage();
                            if (mCropImage2 != null) {
                                mCropImage2.setNeedScaleToMin(true);
                            }
                            TextView mCancel = getMCancel();
                            if (mCancel != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mCancel, new ACListenerS43S0100000_6(this, 307));
                            }
                            TextView mConfirm = getMConfirm();
                            if (mConfirm != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mConfirm, new ACListenerS41S0100000_3(this, ReportExperiment.MASK_REPORT));
                            }
                            ImageView imageView2 = this.mReset;
                            if (imageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mReset");
                            } else {
                                imageView = imageView2;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 308));
                            return;
                        }
                    } finally {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.w.cro2.cus10", "decbit", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th) {
                                th = th;
                                CloseableKt.closeFinally(inputStreamLIZIZ, th);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th = null;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus10", "decbit", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a3b8);
        dismiss();
    }

    public final C2295061Elh saveToFile() throws IOException {
        String absolutePath;
        File fileLJII = C1480860oWv.LJII(getActivity(), "vip_gift_pic_cache");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveVIPGiftCrop");
        sb.append(System.currentTimeMillis());
        sb.append(".png");
        File file = new File(fileLJII, StringBuilderCache.release(sb));
        try {
            File[] fileArrListFiles = fileLJII.listFiles();
            int i = 0;
            if (fileLJII.isDirectory() && fileLJII.list().length > C21202417rP.LIZ.getValue().intValue()) {
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it.hasNext()) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) it.next())) {
                        i++;
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clear Dir ");
            sb2.append(i);
            sb2.append(" files");
            ALogger.d("CustomVipGiftNPCropFragment", StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus19", "satfi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("clear Dir Error: ");
            sb3.append(e.getMessage());
            ALogger.d("CustomVipGiftNPCropFragment", StringBuilderCache.release(sb3));
        }
        Pair<Bitmap, Integer> roundCornerCroppedBitmap = getRoundCornerCroppedBitmap(getMCropImage(), getOriginalBitmap());
        Bitmap first = roundCornerCroppedBitmap.getFirst();
        String absolutePath2 = null;
        if (first == null) {
            return new C2295061Elh(null, roundCornerCroppedBitmap.getSecond().intValue());
        }
        String parent = file.getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        boolean zLIZIZ = C538000Kwd.LIZIZ(getMaxBitmapSize() * 1024, first, parent, name, getNeedCompress());
        first.recycle();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("saveToFile: ");
        if (zLIZIZ) {
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = "null";
        }
        sb4.append(absolutePath);
        ALogger.d("CustomVipGiftNPCropFragment", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("saveBitmapToSD status: ");
        sb5.append(zLIZIZ);
        sb5.append(' ');
        sb5.append(file.length());
        ALogger.d("CustomVipGiftNPCropFragment", StringBuilderCache.release(sb5));
        if (zLIZIZ) {
            absolutePath2 = file.getAbsolutePath();
        }
        return new C2295061Elh(absolutePath2, R.string.__res_0x7f11aa39);
    }

    public void setMaxBitmapSize(int i) {
        this.maxBitmapSize = i;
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

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int maxBitmapSize;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("originalUri");
            String str = "";
            if (string == null) {
                string = "";
            }
            this.mOriginUri = Uri.parse(string);
            this.mRectRatio = arguments.getFloat("rectRatio");
            this.mRectMargin = arguments.getInt("rectMargin");
            String string2 = arguments.getString("requestPage");
            if (string2 != null) {
                str = string2;
            }
            this.mRequestPage = str;
            setMaxBitmapSize(arguments.getInt("max_file_size_kb"));
            if (getMaxBitmapSize() <= 0) {
                Integer value = C1408160mdf.LIZ.getValue();
                Intrinsics.checkNotNull(value);
                maxBitmapSize = value.intValue();
            } else {
                maxBitmapSize = getMaxBitmapSize();
            }
            setMaxBitmapSize(maxBitmapSize);
        }
        float f = this.mRectRatio;
        if (f <= 0.0f) {
            f = 1.0f;
        }
        this.mRectRatio = f;
    }

    public final int readPictureDegree(Uri uri) {
        int i = 0;
        if (uri == null) {
            return 0;
        }
        try {
            Context context = getContext();
            if (context != null) {
                Companion.getClass();
                InputStream inputStreamLIZIZ = C1481050oXE.LIZIZ(context, uri);
                if (inputStreamLIZIZ != null) {
                    Throwable th = null;
                    try {
                        int iCom_bytedance_android_livesdk_widget_crop_CustomVipGiftNPCropFragment_1007281648_android_media_ExifInterface_getAttributeInt = com_bytedance_android_livesdk_widget_crop_CustomVipGiftNPCropFragment_1007281648_android_media_ExifInterface_getAttributeInt(new ExifInterface(inputStreamLIZIZ), "Orientation", 1);
                        if (iCom_bytedance_android_livesdk_widget_crop_CustomVipGiftNPCropFragment_1007281648_android_media_ExifInterface_getAttributeInt != 3) {
                            if (iCom_bytedance_android_livesdk_widget_crop_CustomVipGiftNPCropFragment_1007281648_android_media_ExifInterface_getAttributeInt != 6) {
                                if (iCom_bytedance_android_livesdk_widget_crop_CustomVipGiftNPCropFragment_1007281648_android_media_ExifInterface_getAttributeInt == 8) {
                                    i = ROTATE_270;
                                }
                            } else {
                                i = ROTATE_90;
                            }
                        } else {
                            i = ROTATE_180;
                        }
                        CloseableKt.closeFinally(inputStreamLIZIZ, null);
                        return i;
                    } finally {
                    }
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus19", "reapic1deg1", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return 0;
    }

    private final Pair<Bitmap, Integer> getRoundCornerCroppedBitmap(PinchImageView pinchImageView, Bitmap bitmap) {
        if (pinchImageView != null && bitmap != null) {
            RectF rectFLJIIIIZZ = pinchImageView.LJIIIIZZ(null);
            if (this.mWindowRect == null) {
                ALogger.d("CustomVipGiftNPCropFragment", "getCropBitmap mWindowRect is null");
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
                ALogger.i("CustomVipGiftNPCropFragment", StringBuilderCache.release(sb));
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
                ALogger.e("CustomVipGiftNPCropFragment", StringBuilderCache.release(sb2));
            }
            return new Pair<>(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Integer.valueOf(R.string.__res_0x7f11a02c));
        }
        return new Pair<>(null, -1);
    }
}
