package com.bytedance.android.livesdk.widget.crop;

import X.C071K;
import X.C1408160mdf;
import X.C1480860oWv;
import X.C1481030oXC;
import X.C21202417rP;
import X.C2295061Elh;
import X.C538000Kwd;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.bytedance.android.livesdk.widget.crop.CustomVipGiftCropFragment;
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
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class CustomVipGiftCropFragment extends AbsCropFragment {
    public static final C1481030oXC Companion = new C1481030oXC();
    public final boolean mCancelable;
    public float mRadius;
    public int mRectMargin;
    public int mRectRatioType;
    public ImageView mReset;
    public Rect mWindowRect;
    public float mRectRatio = 1.66f;
    public String mRequestPage = "";
    public final int mLayoutId = R.layout.__res_0x7f0d3902;
    public final boolean needCompress = true;
    public int maxBitmapSize = 60;

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/widget/crop/CustomVipGiftCropFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomVipGiftCropFragment";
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

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    public void initView() {
        if (TextUtils.isEmpty(getOriginPath())) {
            ToastUtil.centerToast(R.string.__res_0x7f11aa33);
            dismiss();
            return;
        }
        int pictureDegree = BitmapUtils.readPictureDegree(getOriginPath());
        Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(getOriginPath(), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        if (bitmapFromSD == null) {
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
            mPreviewWindow.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1Elo
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    Rect visibleRect;
                    CustomVipGiftCropFragment customVipGiftCropFragment = this.a;
                    if (customVipGiftCropFragment.mWindowRect == null) {
                        PreviewBoxView mPreviewWindow2 = customVipGiftCropFragment.getMPreviewWindow();
                        if (mPreviewWindow2 != null) {
                            visibleRect = mPreviewWindow2.getVisibleRect();
                        } else {
                            visibleRect = null;
                        }
                        customVipGiftCropFragment.mWindowRect = visibleRect;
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mCancel, new ACListenerS43S0100000_6(this, 305));
        }
        TextView mConfirm = getMConfirm();
        if (mConfirm != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mConfirm, new ACListenerS41S0100000_3(this, 239));
        }
        ImageView imageView = this.mReset;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mReset");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 306));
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
            ALogger.d("CustomVipGiftCropFragment", StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus43", "satfi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("clear Dir Error: ");
            sb3.append(e.getMessage());
            ALogger.d("CustomVipGiftCropFragment", StringBuilderCache.release(sb3));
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
        ALogger.d("CustomVipGiftCropFragment", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("saveBitmapToSD status: ");
        sb5.append(zLIZIZ);
        sb5.append(' ');
        sb5.append(file.length());
        ALogger.d("CustomVipGiftCropFragment", StringBuilderCache.release(sb5));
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
            String string = arguments.getString("originalUrl");
            String str = "";
            if (string == null) {
                string = "";
            }
            setOriginPath(string);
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

    private final Pair<Bitmap, Integer> getRoundCornerCroppedBitmap(PinchImageView pinchImageView, Bitmap bitmap) {
        if (pinchImageView != null && bitmap != null) {
            RectF rectFLJIIIIZZ = pinchImageView.LJIIIIZZ(null);
            if (this.mWindowRect == null) {
                ALogger.d("CustomVipGiftCropFragment", "getCropBitmap mWindowRect is null");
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
                ALogger.i("CustomVipGiftCropFragment", StringBuilderCache.release(sb));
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
                ALogger.e("CustomVipGiftCropFragment", StringBuilderCache.release(sb2));
            }
            return new Pair<>(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Integer.valueOf(R.string.__res_0x7f11a02c));
        }
        return new Pair<>(null, -1);
    }
}
